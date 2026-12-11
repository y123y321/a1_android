package com.yuyin.live.ui.music;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.base.adapter.OnItemClickListener;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.permission.HnCheckPermissionUtil;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnToastUtils;
import com.orhanobut.hawk.Hawk;
import com.reslibrarytwo.bean.HnMediaFileInfo;
import com.videolibrary.util.HnGetAllVideoBiz;
import com.yanzhenjie.permission.runtime.Permission;
import com.yuyin.live.R;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.room.music.HnMusicAddBus;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;


/**
 * 添加本地音乐
 */

public class HnAddLocalMusicActivity extends BaseActivity {

    @BindView(R.id.tvAdd)
    TextView tvAdd;
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mHnLoadingLayout)
    HnLoadingLayout mHnLoadingLayout;
    private CommRecyclerAdapter mAdapter;

    private List<HnMediaFileInfo> mData = new ArrayList<>();
    private HnGetAllVideoBiz mMusiciInstance;

    private HandlerThread mHandlerThread;
    private Handler mHandler;

    private List<HnMediaFileInfo> addData = new ArrayList<>();

    @Override
    public int getContentViewId() {
        return R.layout.activity_add_local_music;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        if (!EventBus.getDefault().isRegistered(this)){
            EventBus.getDefault().register(this);
        }

        setShowBack(true);
        setSwipeBackEnable(false);
        setTitle("添加本地音乐");
        setShowSubTitle(true);
        if (mSubtitle != null){
            mSubtitle.setText("扫描本地");
            mSubtitle.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    //FTP弹窗
//                    HnMusicSetFtpDialog.newInstance()
//                            .show(getSupportFragmentManager(),"setFtpDialog");
                    initData();
                }
            });
        }

        mMusiciInstance = HnGetAllVideoBiz.getInstance(this);
        mRecycler.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        mRecycler.setHasFixedSize(true);
        mHnLoadingLayout.setEmptyText("沒有查找到本地音乐哦~");

        mHandlerThread = new HandlerThread("LoadList");
        mHandlerThread.start();
        mHandler = new Handler(mHandlerThread.getLooper());

        initAdapter();
        addData.clear();
        if (Hawk.get(TtRoomConstans.MUSIC_DATA) != null){
            addData.addAll(Hawk.get(TtRoomConstans.MUSIC_DATA));
        }

        tvAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (addData == null) return;
                if (addData.size() <= 0) return;
                finish();
            }
        });

        checkAddBtnStatus();
    }

    private void checkAddBtnStatus(){
        if (addData == null) return;
        if (addData.size() <= 0){
            tvAdd.setBackground(ContextCompat.getDrawable(this,R.drawable.bg_btn_unselect));
        }else {
            tvAdd.setBackground(ContextCompat.getDrawable(this,R.drawable.bg_btn_select));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public synchronized void addMusic(HnMusicEventBusBean event) {
        if (event != null){
            if ((event.getFileName().toLowerCase().endsWith(".mp3")) || (event.getFileName().toLowerCase().endsWith(".flac"))){
                HnMediaFileInfo info = HnGetAllVideoBiz.getInstance(this).getMediaFileInfoByPath(this, event.getPath());
                if (info == null){
                    HnToastUtils.showCenterToast("获取音乐信息失败");
                }else {
                    info.setSelected(false);
                    mData.add(info);
//                    getMusicPlayer().addMusicsToCurrentPlaylist(info);
//                    Hawk.put(TtRoomConstans.MUSIC_DATA, getMusicPlayer().getPlayList());
                    HnToastUtils.showCenterToast("完成下载：" + event.getFileName());
                    if (mAdapter != null){
                        mAdapter.notifyDataSetChanged();
                    }
                }
            }else {
                HnLogUtils.e(event.getPath() + " 不是音乐类型");
            }
        }
    }

    @Override
    public void getInitData() {
        initData();
    }


    @SuppressLint("HandlerLeak")
    private Handler mMainHandler = new Handler() {
        @Override
        public void handleMessage(Message msg) {
            if (isFinishing()) return;
            if (mHnLoadingLayout != null)
                mHnLoadingLayout.setStatus(HnLoadingLayout.Success);
            mData.clear();
            mData.addAll(mMusiciInstance.getAllMusic());

            if (addData != null) {
                for (HnMediaFileInfo info : addData) {
                    for (int i = 0; i < mData.size(); i++) {
                        if (info.getFileId() == mData.get(i).getFileId())
                            mData.get(i).setSelected(true);
                    }
                }
            }

            mAdapter.notifyDataSetChanged();
            setEmpty();

        }
    };

    private void setEmpty() {
        if (isFinishing() || mHnLoadingLayout == null) return;
        if (mData.size() < 1) {
            mHnLoadingLayout.setStatus(HnLoadingLayout.Empty);
        } else {
            mHnLoadingLayout.setStatus(HnLoadingLayout.Success);
        }
    }

    private void initAdapter() {

        mAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mData.size()) return;
                holder.setTextViewText(R.id.mTvNameItem, mData.get(position).getFileName());
                ImageView ivCheck = holder.getView(R.id.ivCheck);
                if (mData.get(position).isSelected()) {
                    ivCheck.setImageDrawable(ContextCompat.getDrawable(HnAddLocalMusicActivity.this,R.drawable.icon_checked_grenn));
                } else {
                    ivCheck.setImageDrawable(ContextCompat.getDrawable(HnAddLocalMusicActivity.this,R.drawable.icon_unchecked_grenn));
                }
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_room_music_add_local;
            }

            @Override
            public int getItemCount() {
                return mData.size();
            }
        };
        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                if (position >= mData.size()) return;
                if (!mData.get(position).isSelected()) {
                    addData.add(mData.get(position));
                    mData.get(position).setSelected(true);
                    mAdapter.notifyItemChanged(position);
                    EventBus.getDefault().post(new HnMusicAddBus(mData.get(position), true));
                } else {
                    addData.remove(mData.get(position));
                    mData.get(position).setSelected(false);
                    mAdapter.notifyItemChanged(position);
                    EventBus.getDefault().post(new HnMusicAddBus(mData.get(position), false));
                }
                checkAddBtnStatus();
            }
        });
        mRecycler.setAdapter(mAdapter);
    }

    private void initData() {
        HnCheckPermissionUtil.getInstance().setOnCheckPermissionListener(new HnCheckPermissionUtil.OnCheckPermissionListener() {
            @Override
            public void onGranted() {
                if (mHandler != null) mHandler.post(new Runnable() {
                    @Override
                    public void run() {
                        if (isFinishing()) return;
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                if (mHnLoadingLayout != null)
                                    mHnLoadingLayout.setStatus(HnLoadingLayout.Loading);
                            }
                        });
                        ArrayList<HnMediaFileInfo> fileInfoArrayList = mMusiciInstance.getAllVideo();
                        Message msg = new Message();
                        msg.obj = fileInfoArrayList;
                        mMainHandler.sendMessage(msg);
                    }
                });
            }

            @Override
            public void onDenied(String message) {
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        if (mHnLoadingLayout != null)
                            mHnLoadingLayout.setStatus(HnLoadingLayout.Empty);
                    }
                });
            }

            @Override
            public void rationale(boolean go) {

            }
        }).checkPermission(this, Permission.Group.STORAGE);

    }

    @Override
    protected void onStop() {
        super.onStop();
        EventBus.getDefault().post(new HnMusicEventBusBean(true,"",""));
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
        if (mHandlerThread != null) {
            mHandlerThread.getLooper().quit();
            mHandlerThread.quit();
        }
    }
}

