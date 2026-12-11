package com.yuyin.live.room.music;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.base.adapter.OnItemClickListener;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.permission.HnCheckPermissionUtil;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.orhanobut.hawk.Hawk;
import com.reslibrarytwo.bean.HnMediaFileInfo;
import com.videolibrary.util.HnGetAllVideoBiz;
import com.yanzhenjie.permission.runtime.Permission;
import com.yuyin.live.R;
import com.yuyin.live.room.TtRoomConstans;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;


/**
 * 类描述：选择背景音乐
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnRoomAddMusicActivity extends BaseActivity {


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
        return R.layout.dialog_room_music_add;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setShowBack(true);
        setTitle(R.string.add_music);

        mMusiciInstance = HnGetAllVideoBiz.getInstance(this);
        mRecycler.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        mRecycler.setHasFixedSize(true);
        mHnLoadingLayout.setEmptyText("沒有查找到本地音乐哦~");

        mHandlerThread = new HandlerThread("LoadList");
        mHandlerThread.start();
        mHandler = new Handler(mHandlerThread.getLooper());

        initAdapter();
        addData.clear();
        if (Hawk.get(TtRoomConstans.MUSIC_DATA) != null)
            addData.addAll(Hawk.get(TtRoomConstans.MUSIC_DATA));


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
                if (mData.get(position).isSelected()) {
                    holder.getView(R.id.mTvAdd).setSelected(true);
                    holder.setTextViewText(R.id.mTvAdd, "已添加");
                } else {
                    holder.getView(R.id.mTvAdd).setSelected(false);
                    holder.setTextViewText(R.id.mTvAdd, "添加");
                }
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_room_music_add;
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
    protected void onDestroy() {
        super.onDestroy();
        if (mHandlerThread != null) {
            mHandlerThread.getLooper().quit();
            mHandlerThread.quit();
        }
    }
}

