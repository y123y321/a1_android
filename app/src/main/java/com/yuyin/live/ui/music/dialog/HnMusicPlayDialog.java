package com.yuyin.live.ui.music.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.hn.library.base.BaseActivity;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.writelog.HnWriteLogSDCard;
import com.orhanobut.hawk.Hawk;
import com.reslibrarytwo.bean.HnMediaFileInfo;
import com.yuyin.live.R;
import com.yuyin.live.ui.music.HnAddLocalMusicActivity;
import com.yuyin.live.ui.music.adapter.HnMusicPlayAdapter;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.room.TtZegoInit;
import com.yuyin.live.room.music.HnMusicAddBus;
import com.yuyin.live.room.music.HnMusicPlayBus;
import com.yuyin.live.room.music.util.ZegoMusicPlayCallback;
import com.yuyin.live.room.music.util.ZegoMusicPlayContans;
import com.yuyin.live.room.music.util.ZegoMusicPlayer;
import com.yuyin.live.room.music.util.ZegoResultCode;

import im.zego.zegoexpress.ZegoExpressEngine;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.io.File;


/**
 * 播放音乐
 */

public class HnMusicPlayDialog extends AppCompatDialogFragment implements ZegoMusicPlayCallback {

    private final String TAG = HnMusicPlayDialog.class.getSimpleName();

    private BaseActivity mActivity;
    private static HnMusicPlayDialog dialog;


    private TextView tvAddMusic, tvTotalCount;
    private ImageView ivVoiceSet, mIvMusicModel, ivLast, ivPlay, ivNext;

    private RecyclerView rvMusic;
    private HnMusicPlayAdapter mAdapter;
    private ZegoMusicPlayer mMusicPlayer;
    private View mEmptyLayout;


    public static HnMusicPlayDialog newInstance() {
        if (dialog == null) {
            dialog = new HnMusicPlayDialog();
        }
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        mActivity = (BaseActivity) getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        View view = View.inflate(mActivity, R.layout.dialog_music_play, null);
        tvAddMusic = view.findViewById(R.id.tvAddMusic);
        rvMusic = view.findViewById(R.id.rvMusic);
        tvTotalCount = view.findViewById(R.id.tvTotalCount);
        ivVoiceSet = view.findViewById(R.id.ivVoiceSet);
        mIvMusicModel = view.findViewById(R.id.mIvMusicModel);
        ivLast = view.findViewById(R.id.ivLast);
        ivPlay = view.findViewById(R.id.ivPlay);
        ivNext = view.findViewById(R.id.ivNext);
        getMusicPlayer().addMusicPlayCallback(this);

        tvTotalCount.setText("共" + getMusicPlayer().getPlayList().size() + "首");

        setPlayModel(HnPrefUtils.getString(TtRoomConstans.MUSIC_PLAY_MODEL, TtRoomConstans.MUSIC_PLAY_MODEL_LIST));
        ivPlay.setImageResource(getMusicPlayer().isPlaying() ? R.drawable.icon_pause : R.drawable.icon_play);

        initEmptyView();
        initListener();
        initMusicRv();

        if (getMusicPlayer().isPlaying()){
            for (HnMediaFileInfo info : getMusicPlayer().getPlayList()){
                if (getMusicPlayer().getCurrentResource() != null){
                    if (getMusicPlayer().getCurrentResource().getFilePath().equals(info.getFilePath())){
                        info.setMusicState(1);
                        info.setSelected(true);
                        continue;
                    }
                }
                info.setMusicState(0);
                info.setSelected(false);
            }
            if (getMusicPlayer().getCurrentPosition() >= 0
                    && getMusicPlayer().getCurrentPosition() < mAdapter.getData().size()){
                rvMusic.smoothScrollToPosition(getMusicPlayer().getCurrentPosition());
            }
        }else {
            for (HnMediaFileInfo info : getMusicPlayer().getPlayList()){
                if (info.getMusicState() == 2) continue;
                info.setMusicState(0);
                info.setSelected(false);
            }
        }

        return initDialog(view);
    }

    private void initListener() {
        tvAddMusic.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mActivity.openActivity(HnAddLocalMusicActivity.class);
            }
        });
        ivVoiceSet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int anInt = HnPrefUtils.getInt(TtRoomConstans.MUSIC_SOUND_INDEX, 50);
                int bnInt = HnPrefUtils.getInt(TtRoomConstans.MUSIC_SOUND, 50);
                HnMusicVoiceDialog.newInstance(anInt, bnInt)
                        .setOnSeekChangeListener(new HnMusicVoiceDialog.OnSeekChangeListener() {
                            @Override
                            public void onMusicVoiceSet(float value) {
                                try {
                                    getMusicPlayer().setMusicVolume((int) value*2);
                                    HnPrefUtils.setInt(TtRoomConstans.MUSIC_SOUND_INDEX, (int) value);
                                }catch (Exception e){}
                            }

                            @Override
                            public void onUserVoiceSet(float value) {
                                try {
                                    ZegoExpressEngine engine = TtZegoInit.getInstance().getZegoAudioRoom();
                                    if (engine != null) {
                                        engine.setCaptureVolume((int) value*2);
                                    }
                                    HnPrefUtils.setInt(TtRoomConstans.MUSIC_SOUND, (int) value);
                                }catch (Exception e){}
                            }
                        })
                        .show(getChildFragmentManager(), "voiceSetDialog");
            }
        });
        mIvMusicModel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (TtRoomConstans.MUSIC_PLAY_MODEL_ONE.equals(HnPrefUtils.getString(TtRoomConstans.MUSIC_PLAY_MODEL, TtRoomConstans.MUSIC_PLAY_MODEL_LIST))) {
                    setPlayModel(TtRoomConstans.MUSIC_PLAY_MODEL_LIST);
                } else if (TtRoomConstans.MUSIC_PLAY_MODEL_LIST.equals(HnPrefUtils.getString(TtRoomConstans.MUSIC_PLAY_MODEL, TtRoomConstans.MUSIC_PLAY_MODEL_LIST))) {
                    setPlayModel(TtRoomConstans.MUSIC_PLAY_MODEL_RANDOM);
                } else {
                    setPlayModel(TtRoomConstans.MUSIC_PLAY_MODEL_ONE);
                }
            }
        });
        ivLast.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                HnMediaFileInfo hnMediaFileInfo = getMusicPlayer().getCurrentResource();
                if (hnMediaFileInfo == null) return;
                if (getMusicPlayer().getPlayList().size() > 0) {
                    hnMediaFileInfo.setSelected(false);
                    hnMediaFileInfo.setMusicState(0);
                    getMusicPlayer().playPreviousMusic();
                    getMusicPlayer().getCurrentResource().setSelected(true);
                    getMusicPlayer().getCurrentResource().setMusicState(1);
                    if (mAdapter != null) {
                        mAdapter.notifyDataSetChanged();
                    }
                }
                ivPlay.setImageResource(R.drawable.icon_pause);
                HnWriteLogSDCard.writeLog(TAG,"上一首");
            }
        });
        ivPlay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                HnWriteLogSDCard.writeLog(TAG,"播放");
                if (getMusicPlayer().getPlayList().size() <= 0) {
                    return;
                }

                boolean isPlaySuccess = true;
                if (getMusicPlayer().isPlaying()) {
                    getMusicPlayer().pause();
                    if (getMusicPlayer().getCurrentResource() != null) {
                        getMusicPlayer().getCurrentResource().setSelected(false);
                        getMusicPlayer().getCurrentResource().setMusicState(2);
                        EventBus.getDefault().post(new HnMusicPlayBus(getMusicPlayer().getCurrentResource(), false));
                    }
                }else if (getMusicPlayer().getCurrentResource() == null) {
                    //有没有上次暂停的歌
                    HnMediaFileInfo localBgMusicItem = null;
                    for (HnMediaFileInfo info : getMusicPlayer().getPlayList()) {
                        if (info.getMusicState() == 2) {
                            localBgMusicItem = info;
                            break;
                        }
                    }
                    if (localBgMusicItem != null){

                        int index = getMusicPlayer().getPlayList().indexOf(localBgMusicItem);
                        if (index < 0){
                            return;
                        }
                        if (fileIsExists(localBgMusicItem.getFilePath())){
                            //歌曲存在
                            getMusicPlayer().playMusicFromIndex(index);
                        }else {
                            //不存在了
                            if (mAdapter != null
                                    && index < getMusicPlayer().getPlayList().size()
                                    && index < mAdapter.getData().size()){
                                getMusicPlayer().getPlayList().remove(index);
                                Hawk.put(TtRoomConstans.MUSIC_DATA, getMusicPlayer().getPlayList());
                                mAdapter.notifyDataSetChanged();
                            }
                            isPlaySuccess = false;
                            HnToastUtils.showCenterToast("当前歌曲不存在");
                        }

                    }else {
                        localBgMusicItem = getMusicPlayer().getPlayList().get(0);
                        if (localBgMusicItem == null) {
                            return;
                        }
                        if (fileIsExists(localBgMusicItem.getFilePath())){
                            getMusicPlayer().play();
                        }else {
                            if (mAdapter != null && 0 < getMusicPlayer().getPlayList().size()){
                                getMusicPlayer().getPlayList().remove(0);
                                Hawk.put(TtRoomConstans.MUSIC_DATA, getMusicPlayer().getPlayList());
                                mAdapter.notifyDataSetChanged();
                            }
                            isPlaySuccess = false;
                            HnToastUtils.showCenterToast("当前歌曲不存在");
                        }
                    }
                    if (getMusicPlayer().getCurrentResource() != null){
                        getMusicPlayer().getCurrentResource().setSelected(true);
                        getMusicPlayer().getCurrentResource().setMusicState(1);
                    }
                }else {
                    getMusicPlayer().play();
                    getMusicPlayer().getCurrentResource().setSelected(true);
                    getMusicPlayer().getCurrentResource().setMusicState(1);
                    EventBus.getDefault().post(new HnMusicPlayBus(getMusicPlayer().getCurrentResource(), true));
                }
                if (isPlaySuccess){
                    ivPlay.setImageResource(getMusicPlayer().isPlaying() ? R.drawable.icon_play : R.drawable.icon_pause);
                    if (getMusicPlayer().getCurrentPosition() < getMusicPlayer().getPlayList().size() && getMusicPlayer().getCurrentPosition() >= 0) {
                        mAdapter.notifyItemChanged(getMusicPlayer().getCurrentPosition());
                    }
                }
            }
        });
        ivNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                HnMediaFileInfo hnMediaFileInfo = getMusicPlayer().getCurrentResource();
                if (hnMediaFileInfo == null) return;
                if (getMusicPlayer().getPlayList().size() > 0) {
                    hnMediaFileInfo.setSelected(false);
                    hnMediaFileInfo.setMusicState(0);
                    getMusicPlayer().playNextMusic();
                    getMusicPlayer().getCurrentResource().setSelected(true);
                    getMusicPlayer().getCurrentResource().setMusicState(1);
                    if (mAdapter != null) {
                        mAdapter.notifyDataSetChanged();
                    }
                    ivPlay.setImageResource(R.drawable.icon_pause);
                    HnWriteLogSDCard.writeLog(TAG,"下一首");
                }
            }
        });
    }

    public boolean fileIsExists(String strFile) {
        try {
            File f = new File(strFile);
            return f.exists();
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        if (getDialog() != null) {
            if (getDialog().getWindow() != null) {
                getDialog().getWindow().setLayout(
                        mActivity.getWindowManager().getDefaultDisplay().getWidth(),
                        (int) (mActivity.getWindowManager().getDefaultDisplay().getHeight() * 0.5)
                );
            }
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    private void initEmptyView() {
        mEmptyLayout = mActivity.getLayoutInflater().inflate(R.layout.empty_data_layout, null);
        HnLoadingLayout m1 = mEmptyLayout.findViewById(R.id.mLoading);
        mEmptyLayout.setBackgroundColor(ContextCompat.getColor(mActivity, R.color.main_item_bg));
        m1.setEmptyText(HnUiUtils.getString(R.string.now_no_data));
        m1.setStatus(HnLoadingLayout.Empty);
    }

    private synchronized void showEmptyView() {
        if (getMusicPlayer().getPlayList().size() < 1) {
            if (mAdapter != null && mEmptyLayout != null) {
                if (mEmptyLayout.getParent() != null) {
                    ((ViewGroup) (mEmptyLayout.getParent())).removeView(mEmptyLayout);
                }
                mAdapter.setEmptyView(mEmptyLayout);
            }
            ivPlay.setImageResource(R.drawable.icon_play);
        }
    }

    /**
     * 设置播放模式
     */
    private void setPlayModel(String model) {
        HnPrefUtils.setString(TtRoomConstans.MUSIC_PLAY_MODEL, model);
        if (TtRoomConstans.MUSIC_PLAY_MODEL_ONE.equals(model)) {
            if (mIvMusicModel != null) {
                mIvMusicModel.setImageResource(R.drawable.icon_music_model_one);
            }
            getMusicPlayer().setPlayMode(ZegoMusicPlayContans.REPEAT);
        } else if (TtRoomConstans.MUSIC_PLAY_MODEL_RANDOM.equals(model)) {
            if (mIvMusicModel != null) {
                mIvMusicModel.setImageResource(R.drawable.icon_music_model_random);
            }
            getMusicPlayer().setPlayMode(ZegoMusicPlayContans.RANDOM);
        } else {
            if (mIvMusicModel != null) {
                mIvMusicModel.setImageResource(R.drawable.icon_music_model_list);
            }
            getMusicPlayer().setPlayMode(ZegoMusicPlayContans.LOOP);
        }
    }

    private void initMusicRv() {
        mAdapter = new HnMusicPlayAdapter(getMusicPlayer().getPlayList());
        mAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                try {

                    switch (view.getId()) {
                        case R.id.rlRoot:
                            boolean isPlaySuccess = true;
                            if (position >= getMusicPlayer().getPlayList().size()) return;
                            if (!getMusicPlayer().getPlayList().get(position).isSelected()) {
                                for (int i = 0; i < getMusicPlayer().getPlayList().size(); i++) {
                                    HnMediaFileInfo info = getMusicPlayer().getPlayList().get(i);
                                    if (i == position) {
                                        if (info == null) {
                                            break;
                                        }
                                        info.setSelected(true);
                                        if (getMusicPlayer().isPlaying()) {
                                            info.setMusicState(2);
                                        } else {
                                            info.setMusicState(1);
                                        }
                                    } else {
                                        info.setSelected(false);
                                        info.setMusicState(0);
                                    }
                                }

                            } else {
                                if (!fileIsExists(getMusicPlayer().getPlayList().get(position).getFilePath())){
                                    if (position < getMusicPlayer().getPlayList().size()){
                                        getMusicPlayer().getPlayList().remove(position);
                                        Hawk.put(TtRoomConstans.MUSIC_DATA, getMusicPlayer().getPlayList());
                                    }
                                    isPlaySuccess = false;
                                    HnToastUtils.showCenterToast("当前歌曲不存在");
                                    mAdapter.notifyDataSetChanged();
                                    return;
                                }
                                if (getMusicPlayer().isPlaying()) {
                                    getMusicPlayer().getCurrentResource().setSelected(false);
                                    getMusicPlayer().pause();
                                    getMusicPlayer().getCurrentResource().setMusicState(2);
                                    EventBus.getDefault().post(new HnMusicPlayBus(getMusicPlayer().getCurrentResource(), false));
                                } else {
                                    getMusicPlayer().play();
                                    getMusicPlayer().getCurrentResource().setSelected(true);
                                    getMusicPlayer().getCurrentResource().setMusicState(1);
                                    EventBus.getDefault().post(new HnMusicPlayBus(getMusicPlayer().getCurrentResource(), true));
                                }
                            }
                            mAdapter.notifyDataSetChanged();
                            if (isPlaySuccess){
                                if (onMusicItemClickListener != null) {
                                    onMusicItemClickListener.onItemClick(position);
                                }
                                ivPlay.setImageResource(getMusicPlayer().isPlaying() ? R.drawable.icon_play : R.drawable.icon_pause);
                            }
                            break;
                        case R.id.mTvDelete:
                            if (position < getMusicPlayer().getPlayList().size()) {
                                HnMediaFileInfo info = getMusicPlayer().getPlayList().get(position);
                                if (info != null) {
                                    EventBus.getDefault().post(new HnMusicAddBus(info, false));
                                }
                            }
                            break;
                    }

                }catch (Exception e){}
            }
        });
        rvMusic.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false));
        rvMusic.setHasFixedSize(true);
        rvMusic.setAdapter(mAdapter);
        showEmptyView();
    }

    private ZegoMusicPlayer getMusicPlayer() {
        if (mMusicPlayer == null) {
            mMusicPlayer = ZegoMusicPlayer.getInstance();
        }
        return mMusicPlayer;
    }

    private Dialog initDialog(View view) {
        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        dialog.setContentView(view);
        Window window = dialog.getWindow();
        window.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (mActivity.getWindowManager().getDefaultDisplay().getWidth());
        window.setAttributes(params);
        return dialog;
    }


    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, tag);
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void musicAddEvent(HnMusicAddBus event) {
        if (event.isAdd()) {
            HnMediaFileInfo ef = new HnMediaFileInfo(event.getInfo().getFileId(), event.getInfo().getFilePath(), event.getInfo().getFileName(), event.getInfo().getThumbPath(), event.getInfo().getFileId());
            ef.setSelected(false);
            getMusicPlayer().addMusicsToCurrentPlaylist(ef);
            Hawk.put(TtRoomConstans.MUSIC_DATA, getMusicPlayer().getPlayList());
        } else {
            for (int i = getMusicPlayer().getPlayList().size() - 1; i >= 0; i--) {
                if (event.getInfo().getFilePath().equals(getMusicPlayer().getPlayList().get(i).getFilePath())) {
                    getMusicPlayer().removeMusicFromPlaylistByIndex(i);
                    break;
                }
            }
            Hawk.put(TtRoomConstans.MUSIC_DATA, getMusicPlayer().getPlayList());
            if (getMusicPlayer().getPlayList().size() < 1) {
                getMusicPlayer().stop();
                EventBus.getDefault().post(new HnMusicPlayBus(null, false));
                Hawk.delete(TtRoomConstans.MUSIC_DATA);
            } else {
                if (getMusicPlayer().getCurrentResource() != null) {
                    getMusicPlayer().getCurrentResource().setSelected(true);
                }
            }
        }
        if (mAdapter != null) {
            mAdapter.notifyDataSetChanged();
            showEmptyView();
        }
        tvTotalCount.setText("共" + getMusicPlayer().getPlayList().size() + "首");
    }

    private OnMusicItemClickListener onMusicItemClickListener;

    public HnMusicPlayDialog setOnMusicItemClickListener(OnMusicItemClickListener onMusicItemClickListener) {
        this.onMusicItemClickListener = onMusicItemClickListener;
        return this;
    }


    @Override
    public void onMusicPlayStateChange(HnMediaFileInfo info, int playState, ZegoResultCode var3) {
        if (info == null) {
            return;
        }
        if (getMusicPlayer().getPlayList().size() > 0 && getMusicPlayer().getPlayList().indexOf(info) > -1) {
            int i = getMusicPlayer().getPlayList().indexOf(info);
            if (ZegoMusicPlayContans.STOPPED == playState) {
                getMusicPlayer().getPlayList().get(i).setSelected(false);
                getMusicPlayer().getPlayList().get(i).setMusicState(playState);
            } else {
                getMusicPlayer().getPlayList().get(i).setSelected(true);
                getMusicPlayer().getPlayList().get(i).setMusicState(playState);
            }
            if (mAdapter != null) {
                mAdapter.notifyDataSetChanged();
            }
            if(rvMusic!=null){
                rvMusic.smoothScrollToPosition(i);
            }
        }
        if (ivPlay != null)
            ivPlay.setImageResource(playState == ZegoMusicPlayContans.PLAYING ? R.drawable.icon_pause : R.drawable.icon_play);
    }

    @Override
    public void onMusicSeekTo(long var1) {

    }

    @Override
    public void onSoundEffectStart(HnMediaFileInfo var1) {

    }

    @Override
    public void onMusicPlayProgress(int mPlayedIndex, long currentPosition, long duration) {

    }

    public interface OnMusicItemClickListener {
        void onItemClick(int pos);
    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        super.onDismiss(dialog);
        getMusicPlayer().removeMusicPlayCallback(this);
    }
}
