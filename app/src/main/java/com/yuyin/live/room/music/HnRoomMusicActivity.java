package com.yuyin.live.room.music;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.base.adapter.OnItemClickListener;
import com.hn.library.dialog.CommDialog;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.orhanobut.hawk.Hawk;
import com.reslibrarytwo.bean.HnMediaFileInfo;
import com.videolibrary.util.HnVideoTimeUtils;
import com.yuyin.live.R;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.room.music.util.ZegoMusicPlayCallback;
import com.yuyin.live.room.music.util.ZegoMusicPlayContans;
import com.yuyin.live.room.music.util.ZegoMusicPlayer;
import com.yuyin.live.room.music.util.ZegoResultCode;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.io.File;

import butterknife.BindView;
import butterknife.OnClick;


/**
 * 类描述：选择背景音乐
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnRoomMusicActivity extends BaseActivity implements SeekBar.OnSeekBarChangeListener, ZegoMusicPlayCallback {


    @BindView(R.id.mIvMusicModel)
    ImageView mIvMusicModel;
    @BindView(R.id.mIvMusicPlay)
    ImageView mIvMusicPlay;
    @BindView(R.id.mIvMusicSound)
    ImageView mIvMusicSound;
    @BindView(R.id.mSeekBarSound)
    SeekBar mSeekBarSound;
    @BindView(R.id.mTvMusicName)
    TextView mTvMusicName;
    @BindView(R.id.mTvLeft)
    TextView mTvLeft;
    @BindView(R.id.mSeekBarMusic)
    SeekBar mSeekBarMusic;
    @BindView(R.id.mTvRight)
    TextView mTvRight;
    @BindView(R.id.mLlPlaying)
    LinearLayout mLlPlaying;
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mHnLoadingLayout)
    HnLoadingLayout mHnLoadingLayout;

    private CommRecyclerAdapter mAdapter;

    private HnMediaFileInfo mPlayInfo;
    private boolean mMineMicOpen = true;
    private ZegoMusicPlayer mMusicPlayer;

    private boolean isPlay = true;//是否可以播放

    public static void luncher(Activity activity, HnMediaFileInfo playInfo, boolean mineMicOpen) {
        activity.startActivity(new Intent(activity, HnRoomMusicActivity.class).putExtra("info", playInfo)
                .putExtra("mineMicOpen", mineMicOpen));
    }

    public static void luncher(Activity activity, HnMediaFileInfo playInfo, boolean mineMicOpen,boolean isPlay) {
        activity.startActivity(new Intent(activity, HnRoomMusicActivity.class).putExtra("info", playInfo)
                .putExtra("mineMicOpen", mineMicOpen)
                .putExtra("isPlay",isPlay));
    }

    @Override
    public int getContentViewId() {
        return R.layout.dialog_room_music;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        setShowBack(true);
        setTitle(R.string.my_music_list);
        setShowSubTitle(true);
        mSubtitle.setText(R.string.clear_all);
        mPlayInfo = (HnMediaFileInfo) getIntent().getSerializableExtra("info");
        mMineMicOpen = getIntent().getBooleanExtra("mineMicOpen", true);
        isPlay = getIntent().getBooleanExtra("isPlay", true);
        mRecycler.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        mRecycler.setHasFixedSize(true);
        mHnLoadingLayout.setEmptyText("");


        getMusicPlayer().addMusicPlayCallback(this);

        setPlayModel(HnPrefUtils.getString(TtRoomConstans.MUSIC_PLAY_MODEL, TtRoomConstans.MUSIC_PLAY_MODEL_LIST));

        setMusicSoundOpen(HnPrefUtils.getBoolean(TtRoomConstans.MUSIC_SOUND_OPEN, true));


        initListener();
        initAdapter();
        initData();

        if (mPlayInfo == null || TextUtils.isEmpty(mPlayInfo.getFilePath())) {
            if (getMusicPlayer().getCurrentResource() != null) {
                mPlayInfo = getMusicPlayer().getCurrentResource();
            }
        }
        mIvMusicPlay.setImageResource(getMusicPlayer().isPlaying() ? R.drawable.icon_music_stop : R.drawable.icon_music_play);

        setNowPlay();

        mSubtitle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                CommDialog.newInstance(HnRoomMusicActivity.this).setClickListen(new CommDialog.TwoSelDialog() {
                    @Override
                    public void leftClick() {

                    }

                    @Override
                    public void rightClick() {
                        getMusicPlayer().stop();


                        mLlPlaying.setVisibility(View.GONE);
                        mTvMusicName.setVisibility(View.GONE);
                        getMusicPlayer().removeAllMusic();
                        mPlayInfo = null;

                        if (mAdapter != null) mAdapter.notifyDataSetChanged();

                        EventBus.getDefault().post(new HnMusicPlayBus(null, false));
                        Hawk.delete(TtRoomConstans.MUSIC_DATA);
                        setEmpty();
                    }
                })
                        .setContent("是否清空当前音乐播放列表").showDialog();
            }
        });
    }

    @Override
    public void getInitData() {

    }

    private ZegoMusicPlayer getMusicPlayer() {
        if (mMusicPlayer == null) {
            mMusicPlayer = ZegoMusicPlayer.getInstance();
        }
        return mMusicPlayer;
    }

    private void setNowPlay() {
        if (mPlayInfo != null && !TextUtils.isEmpty(mPlayInfo.getFilePath()) && getMusicPlayer().getPlayList().size() > 0) {
            mLlPlaying.setVisibility(View.VISIBLE);
            mTvMusicName.setVisibility(View.VISIBLE);
            mTvMusicName.setText(mPlayInfo.getFileName());
            mTvMusicName.setSelected(true);

            mSeekBarMusic.setMax((int) getMusicPlayer().getTotalDuration());
            mTvRight.setText(HnVideoTimeUtils.formattedTime(getMusicPlayer().getTotalDuration() / 1000));
            mTvLeft.setText(HnVideoTimeUtils.formattedTime(getMusicPlayer().getCurrentTime() / 1000));
            mSeekBarMusic.setProgress((int) getMusicPlayer().getCurrentTime());

        } else {
            mLlPlaying.setVisibility(View.GONE);
            mTvMusicName.setVisibility(View.GONE);
            mTvMusicName.setSelected(false);
        }
    }

    /**
     * 设置播放模式
     *
     * @param model
     */
    private void setPlayModel(String model) {
        HnPrefUtils.setString(TtRoomConstans.MUSIC_PLAY_MODEL, model);
        if (TtRoomConstans.MUSIC_PLAY_MODEL_ONE.equals(model)) {
            if (mIvMusicModel != null)
                mIvMusicModel.setImageResource(R.drawable.icon_music_model_one);
            getMusicPlayer().setPlayMode(ZegoMusicPlayContans.REPEAT);
        } else if (TtRoomConstans.MUSIC_PLAY_MODEL_RANDOM.equals(model)) {
            if (mIvMusicModel != null)
                mIvMusicModel.setImageResource(R.drawable.icon_music_model_random);
            getMusicPlayer().setPlayMode(ZegoMusicPlayContans.RANDOM);
        } else {
            if (mIvMusicModel != null)
                mIvMusicModel.setImageResource(R.drawable.icon_music_model_list);
            getMusicPlayer().setPlayMode(ZegoMusicPlayContans.LOOP);
        }
    }

    /**
     * 设置是否静音
     *
     * @param open
     */
    private void setMusicSoundOpen(boolean open) {
        HnPrefUtils.setBoolean(TtRoomConstans.MUSIC_SOUND_OPEN, open);
        mIvMusicSound.setImageResource(open ? R.drawable.icon_music_sound_on : R.drawable.icon_music_sound_off);
        getMusicPlayer().setMusicVolume(open ? HnPrefUtils.getInt(TtRoomConstans.MUSIC_SOUND_INDEX, 50) : 0);
        mSeekBarSound.setProgress(HnPrefUtils.getInt(TtRoomConstans.MUSIC_SOUND_INDEX, 50));
    }


    private void initListener() {
        mSeekBarMusic.setOnSeekBarChangeListener(this);
        mSeekBarSound.setOnSeekBarChangeListener(this);
    }

    private void initAdapter() {

        mAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= getMusicPlayer().getPlayList().size()) return;
                holder.setTextViewText(R.id.mTvNameItem, getMusicPlayer().getPlayList().get(position).getFileName());
                if (mPlayInfo != null &&
                        getMusicPlayer().getPlayList().get(position).getFilePath().equals(mPlayInfo.getFilePath())) {
                    holder.getView(R.id.mIvPlayItem).setVisibility(View.VISIBLE);
                    holder.getView(R.id.mTvNameItem).setSelected(true);
                } else {
                    holder.getView(R.id.mIvPlayItem).setVisibility(View.INVISIBLE);
                    holder.getView(R.id.mTvNameItem).setSelected(false);
                }
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_room_music;
            }

            @Override
            public int getItemCount() {
                return getMusicPlayer().getPlayList().size();
            }
        };
        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                if (!isPlay) return;
                if (position >= getMusicPlayer().getPlayList().size()) return;
                try {
                    if (!new File(getMusicPlayer().getPlayList().get(position).getFilePath()).exists()) {
                        getMusicPlayer().getPlayList().remove(position);
                        Hawk.put(TtRoomConstans.MUSIC_DATA, getMusicPlayer().getPlayList());
                        HnToastUtils.showToastShort(HnUiUtils.getString(R.string.this_music_is_delete_local));
                    } else {
                        mPlayInfo = getMusicPlayer().getPlayList().get(position);
                        if (mPlayInfo != null && getMusicPlayer().getCurrentResource() != null
                                && !mPlayInfo.getFilePath().equals(getMusicPlayer().getCurrentResource().getFilePath())) {
                            getMusicPlayer().playMusicFromIndex(position);
                            mTvLeft.setText("00:00");
                            setNowPlay();
                        } else if (!getMusicPlayer().isPlaying()) {
                            getMusicPlayer().play();
                        }
                        EventBus.getDefault().post(new HnMusicPlayBus(mPlayInfo, true));

                        mTvMusicName.setText(mPlayInfo.getFileName());

                    }
                    mAdapter.notifyDataSetChanged();
                } catch (Exception e) {
                }
            }
        });
        mRecycler.setAdapter(mAdapter);
    }

    private void initData() {

        if (mAdapter != null) mAdapter.notifyDataSetChanged();
        setEmpty();
    }

    private void setEmpty() {
        if (isFinishing() || mHnLoadingLayout == null) return;
        if (getMusicPlayer().getPlayList().size() < 1) {
            mHnLoadingLayout.setStatus(HnLoadingLayout.Empty);
        } else {
            mHnLoadingLayout.setStatus(HnLoadingLayout.Success);
        }
    }

    @OnClick({R.id.mIvMusicModel, R.id.mIvMusicPlay, R.id.mIvMusicNext, R.id.mIvMusicSound, R.id.mTvAddMusic})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mIvMusicModel:
                if (TtRoomConstans.MUSIC_PLAY_MODEL_ONE.equals(HnPrefUtils.getString(TtRoomConstans.MUSIC_PLAY_MODEL, TtRoomConstans.MUSIC_PLAY_MODEL_LIST))) {
                    setPlayModel(TtRoomConstans.MUSIC_PLAY_MODEL_LIST);
                } else if (TtRoomConstans.MUSIC_PLAY_MODEL_LIST.equals(HnPrefUtils.getString(TtRoomConstans.MUSIC_PLAY_MODEL, TtRoomConstans.MUSIC_PLAY_MODEL_LIST))) {
                    setPlayModel(TtRoomConstans.MUSIC_PLAY_MODEL_RANDOM);
                } else {
                    setPlayModel(TtRoomConstans.MUSIC_PLAY_MODEL_ONE);
                }
                break;
            case R.id.mIvMusicPlay:
                if (!isPlay) return;
                if (getMusicPlayer().getPlayList().size() <= 0) return;
                if (getMusicPlayer().getCurrentResource() == null) {
                    HnMediaFileInfo localBgMusicItem = getMusicPlayer().getPlayList().get(0);
                    if (localBgMusicItem == null) break;
                    this.getMusicPlayer().play();
                } else if (getMusicPlayer().isPlaying()) {
                    this.getMusicPlayer().pause();
                    EventBus.getDefault().post(new HnMusicPlayBus(getMusicPlayer().getCurrentResource(), false));
                } else {
                    getMusicPlayer().play();
                    EventBus.getDefault().post(new HnMusicPlayBus(getMusicPlayer().getCurrentResource(), true));
                }

                break;
            case R.id.mIvMusicNext:
                if (getMusicPlayer().getPlayList().size() > 0)
                    this.getMusicPlayer().playNextMusic();
                break;
            case R.id.mIvMusicSound:
                setMusicSoundOpen(!HnPrefUtils.getBoolean(TtRoomConstans.MUSIC_SOUND_OPEN, true));
                break;
            case R.id.mTvAddMusic:
                openActivity(HnRoomAddMusicActivity.class);

                break;
        }
    }

    @Override
    public void onProgressChanged(SeekBar seekBar, int progress, boolean paramBoolean) {
        switch (seekBar.getId()) {
            case R.id.mSeekBarMusic:
                if (paramBoolean) {
                    if (this.getMusicPlayer().getCurrentResource() != null) {
                        getMusicPlayer().seekToTime(progress);
                    }
                    return;
                }
                break;
            case R.id.mSeekBarSound:
                if (paramBoolean) {
                    getMusicPlayer().setMusicVolume(progress);
                    HnPrefUtils.setInt(TtRoomConstans.MUSIC_SOUND_INDEX, progress);
                }
                break;
        }
    }

    @Override
    public void onStartTrackingTouch(SeekBar seekBar) {

    }

    @Override
    public void onStopTrackingTouch(SeekBar seekBar) {

    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void musicAddEvent(HnMusicAddBus event) {
        if (event.isAdd()) {
            getMusicPlayer().addMusicsToCurrentPlaylist(event.getInfo());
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
                    mLlPlaying.setVisibility(View.GONE);
                    mTvMusicName.setVisibility(View.GONE);
                    mPlayInfo = null;
                    EventBus.getDefault().post(new HnMusicPlayBus(null, false));
                    Hawk.delete(TtRoomConstans.MUSIC_DATA);

            }

        }
        if (mAdapter != null) mAdapter.notifyDataSetChanged();
        setEmpty();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
        getMusicPlayer().removeMusicPlayCallback(this);
        mMusicPlayer = null;
    }


    @Override
    public void onMusicPlayStateChange(HnMediaFileInfo info, int playState, ZegoResultCode var3) {
        if (info == null) {
            return;
        }
        mPlayInfo = info;
        if (mIvMusicPlay != null)
            mIvMusicPlay.setImageResource(playState == ZegoMusicPlayContans.PLAYING ? R.drawable.icon_music_stop : R.drawable.icon_music_play);
        if (playState == ZegoMusicPlayContans.PLAYING) {
            setNowPlay();
        } else {
            setNowPlay();
        }
        if (mAdapter != null) mAdapter.notifyDataSetChanged();
    }

    @Override
    public void onMusicPlayProgress(int mPlayedIndex, long currentPosition, long duration) {
        if (isFinishing()) return;
        mSeekBarMusic.setMax((int) duration);
        mTvRight.setText(HnVideoTimeUtils.formattedTime(duration / 1000));
        mTvLeft.setText(HnVideoTimeUtils.formattedTime(currentPosition / 1000));
        mSeekBarMusic.setProgress((int) currentPosition);
    }


    @Override
    public void onMusicSeekTo(long var1) {
        if (isFinishing()) return;
        mTvLeft.setText(HnVideoTimeUtils.formattedTime(var1 / 1000));
        mSeekBarMusic.setProgress((int) var1);
    }

    @Override
    public void onSoundEffectStart(HnMediaFileInfo var1) {

    }
}

