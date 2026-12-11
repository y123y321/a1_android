package com.videolibrary.activity;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.bumptech.glide.Glide;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.config.HnConstants;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnSpacesGridDecoration;
import com.hn.library.utils.HnToastUtils;
import com.reslibrarytwo.bean.HnMediaFileInfo;
import com.reslibrarytwo.event.EventBusBean;
import com.videolibrary.R;
import com.videolibrary.util.HnGetAllVideoBiz;
import com.videolibrary.util.HnVideoTimeUtils;

import org.greenrobot.eventbus.EventBus;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

/**
 * Copyright (C) 2016,  All rights reserved.
 * 类描述：选择视频
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */
@Route(path = "/videoImLibrary/HnChooseVideoActivity", group = "videoImLibrary")
public class HnChooseVideoActivity extends BaseActivity {

    public static final String SendVideo = "SendVideo";
    public static final String CommunityVideo = "CommunityVideo";

    private RecyclerView mRecycler;
    private CommRecyclerAdapter mAdapter;

    private List<HnMediaFileInfo> mData = new ArrayList<>();
    private int mSelectPositon = -1;
    private HnLoadingLayout mLoadingLayout;


    private HnGetAllVideoBiz mVideoBiz;
    private HandlerThread mHandlerThread;
    private Handler mHandler;


    public static void luncher(Activity activity, String type) {
        activity.startActivity(new Intent(activity, HnChooseVideoActivity.class).putExtra("type", type));
    }

    @SuppressLint("HandlerLeak")
    private Handler mMainHandler = new Handler() {
        @Override
        public void handleMessage(Message msg) {
            if (isFinishing()) return;
            if (mLoadingLayout != null)
                mLoadingLayout.setStatus(HnLoadingLayout.Success);
            ArrayList<HnMediaFileInfo> fileInfoArrayList = (ArrayList<HnMediaFileInfo>) msg.obj;
            mData.addAll(fileInfoArrayList);
            mAdapter.notifyDataSetChanged();
            setEmpty("没有找到视频哦~");
        }
    };

    @Override
    public int getContentViewId() {
        return R.layout.activity_choose_video;
    }


    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setTitle(R.string.all_video_file);
        setShowBack(true);
        setShowSubTitle(true);
        mSubtitle.setText(R.string.sure);
        mSubtitle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (mSelectPositon == -1) {
                   HnToastUtils.showCenterToast(  "请选择视频");
                    return;
                } else {
                    doSelect(mSelectPositon);
                }
            }
        });


        mVideoBiz = HnGetAllVideoBiz.getInstance(this);
        mHandlerThread = new HandlerThread("LoadList");
        mHandlerThread.start();
        mHandler = new Handler(mHandlerThread.getLooper());

        initView();
        loadVideoList();
    }


    private void initView() {
        mLoadingLayout = findViewById(R.id.mHnLoadingLayout);
        mLoadingLayout.setStatus(HnLoadingLayout.Loading);
        //错误重新加载
        mLoadingLayout.setOnReloadListener(new HnLoadingLayout.OnReloadListener() {
            @Override
            public void onReload(View v) {
                mLoadingLayout.setStatus(HnLoadingLayout.Loading);
                loadVideoList();
            }
        });

        mRecycler = findViewById(R.id.mRecycler);
        mRecycler.setLayoutManager(new GridLayoutManager(this, 3));
        mRecycler.setHasFixedSize(true);
        mRecycler.addItemDecoration(new HnSpacesGridDecoration(8,false,3));
        mAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, final int position) {
                final HnMediaFileInfo fileInfo = mData.get(position);

                final ImageView mIvSelect = holder.getView(R.id.mIvSelect);
                ((TextView) holder.getView(R.id.mTvTime)).setText(HnVideoTimeUtils.formattedTime(fileInfo.getDuration() / 1000));
                Glide.with(HnChooseVideoActivity.this).load(Uri.fromFile(new File(fileInfo.getFilePath()))).dontAnimate().placeholder(R.drawable.icon_def_place_one).into((ImageView) holder.getView(R.id.mIvImg));
                if (fileInfo.isSelected())
                    mIvSelect.setImageResource(R.drawable.xiangc_xuanz);
                else {
                    mIvSelect.setImageResource(R.drawable.xiangc);
                }
                holder.getView(R.id.mIvImg).setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if (mSelectPositon != -1) {
                            mData.get(mSelectPositon).setSelected(false);
                        }
                        notifyItemChanged(mSelectPositon);
                        fileInfo.setSelected(true);
                        mSelectPositon = position;
                        notifyItemChanged(position);
                    }
                });
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_choose_video;
            }

            @Override
            public int getItemCount() {
                return mData.size();
            }
        };
        mRecycler.setAdapter(mAdapter);
    }

    @Override
    public void getInitData() {

    }


    private void loadVideoList() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED) {
            mHandler.post(new Runnable() {
                @Override
                public void run() {
                    ArrayList<HnMediaFileInfo> fileInfoArrayList = mVideoBiz.getAllVideo();
                    Message msg = new Message();
                    msg.obj = fileInfoArrayList;
                    mMainHandler.sendMessage(msg);
                }
            });
        } else {
            if (Build.VERSION.SDK_INT >= 23) {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, 1);
            }
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        if (grantResults != null && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            loadVideoList();
        }
    }


    private void doSelect(int position) {
        HnMediaFileInfo fileInfo = mData.get(position);
        if (fileInfo == null) {
           HnToastUtils.showCenterToast( "选择的文件不存在");
            return;
        }
        if (isVideoDamaged(fileInfo)) {
           HnToastUtils.showCenterToast( "该视频文件已经损坏");
            return;
        }
        File file = new File(fileInfo.getFilePath());
        if (!file.exists()) {
           HnToastUtils.showCenterToast( "选择的文件不存在");
            return;
        }

        if (fileInfo.getDuration() < (5 * 1000)) {
           HnToastUtils.showCenterToast( "请选择大于5秒的视频");
            return;
        }
        if (SendVideo.equals(getIntent().getStringExtra("type"))) {
            if (fileInfo.getDuration() >= (60 * 1000)) {
               HnToastUtils.showCenterToast( "请选择小于60秒的视频");
                return;
            }
            EventBus.getDefault().post(new EventBusBean(0, HnConstants.EventBus.ChooseVideoSendMessage, fileInfo.getFilePath()));
            finish();
        }else if (CommunityVideo.equals(getIntent().getStringExtra("type"))) {
            if (fileInfo.getDuration() >= (60 * 1000)) {
               HnToastUtils.showCenterToast( "请选择小于60秒的视频");
                return;
            }
            EventBus.getDefault().post(new EventBusBean(0, HnConstants.EventBus.Community_Publish_ChooseVideo, fileInfo.getFilePath()));
            finish();
        }


    }

    /**
     * 检测视频是否损坏
     *
     * @param info
     * @return
     */
    private boolean isVideoDamaged(HnMediaFileInfo info) {
        try {
            //数据库获取到的时间为0，使用Retriever再次确认是否损坏
            MediaMetadataRetriever retriever = new MediaMetadataRetriever();
            retriever.setDataSource(info.getFilePath());
            String duration = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_DURATION);
            if (TextUtils.isEmpty(duration))
                return true;
            return Integer.valueOf(duration) == 0;
        } catch (Exception e) {
            return true;//无法正常打开，也是错误
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        Glide.with(this).pauseRequests();
    }

    @Override
    protected void onResume() {
        super.onResume();
        Glide.with(this).resumeRequests();
    }

    @Override
    protected void onDestroy() {
        if (mHandlerThread != null) {
            mHandlerThread.getLooper().quit();
            mHandlerThread.quit();
        }
        super.onDestroy();
    }

    protected void setEmpty(String content) {
        if (mAdapter == null) return;
        if (mAdapter.getItemCount() < 1) {
            mLoadingLayout.setStatus(HnLoadingLayout.Empty);
            mLoadingLayout.setEmptyText(content);
        } else {
            mLoadingLayout.setStatus(HnLoadingLayout.Success);
        }
    }

}
