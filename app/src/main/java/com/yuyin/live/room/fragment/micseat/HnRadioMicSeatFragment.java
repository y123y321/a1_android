package com.yuyin.live.room.fragment.micseat;

import android.os.Bundle;

import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;

import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.recycler.HnGridLayoutManager;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.recycler.HnMeaRecyclerView;
import com.hn.library.utils.ViewColor;
import com.reslibrarytwo.event.HnRecomRoomViewEvent;
import com.yuyin.live.R;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.room.activity.HnRoomOnlineUserActivity;
import com.yuyin.live.room.adapter.seat.HnRoomMicSeatRadioAdapter;
import com.yuyin.live.room.dialog.mic.HnRoomMicOperateDialog;
import com.yuyin.live.room.dialog.mic.HnRoomMicRankAdminDialog;
import com.yuyin.live.room.dialog.mic.HnRoomMicRankUserDialog;
import com.yuyin.live.room.dialog.mic.HnRoomMicTimerDialog;
import com.yuyin.live.room.entity.HnMicSeatLocationEntity;
import com.yuyin.live.room.entity.HnMicSeatVacancy;
import com.yuyin.live.room.entity.HnRoomImGiftMsgEntity;
import com.yuyin.live.room.entity.HnRoomImMsgEntity;
import com.yuyin.live.room.fragment.HnRoomFragment;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import butterknife.BindView;

/**
 * 电台房间
 */

public class HnRadioMicSeatFragment extends HnBaseMicSeatFragment {
    @BindView(R.id.mRecycler)
    HnMeaRecyclerView mRecyclerMic;
    private List<HnMicSeatVacancy> mMicData = new ArrayList<>();
    private List<HnMicSeatLocationEntity> mMicLocationData = new ArrayList<>();
    private HnRoomMicSeatRadioAdapter mMicAdapter;
    /**
     * 房间信息
     */
    private TtEnterRoomMessageModel.DBean mRoomBean;
    private boolean isFirstJoin = true;
    private String mRoomId;

    private int mStatusBarHeight = 0;

    public static HnRadioMicSeatFragment newInstance(String roomId, TtEnterRoomMessageModel.DBean bean, boolean mIsJoin) {
        Bundle bundle = new Bundle();
        HnRadioMicSeatFragment fragment = new HnRadioMicSeatFragment();
        bundle.putString("roomId", roomId);
        bundle.putParcelable("bean", bean);
        bundle.putBoolean("join", mIsJoin);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public int getContentViewId() {
        for (int i = 0; i < 4; i++) {
            mMicLocationData.add(new HnMicSeatLocationEntity());
        }
        return R.layout.fragment_normal_mic_seat;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mRoomId = getArguments().getString("roomId");
        mRoomBean = getArguments().getParcelable("bean");
        isFirstJoin = getArguments().getBoolean("join", mRoomBean.isFirstJoin());


        mRecyclerMic.setLayoutManager(new HnGridLayoutManager(mActivity, 4));
        mRecyclerMic.setHasFixedSize(true);

        if (mActivity != null) {
            mStatusBarHeight = ViewColor.getStatusBarHeight(mActivity) + HnDimenUtil.dp2px(mActivity, 44.0f);
        }
    }

    @Override
    protected void initData() {
        if (mRoomBean.getRoom_seat() != null) {
            mMicData.clear();
            for (int i = 0; i < mRoomBean.getRoom_seat().size(); i++) {
                if (!"0".equals(mRoomBean.getRoom_seat().get(i).getRoom_seat_number())) {
                    mMicData.add(new HnMicSeatVacancy(mRoomBean.getRoom_seat().get(i)));
                }
            }
        }

        mMicAdapter = new HnRoomMicSeatRadioAdapter(mMicData, mActivity);
        mMicAdapter.setShowHeart(mRoomBean.getRoom_heart_stat_open_flg());
        mRecyclerMic.setAdapter(mMicAdapter);
        mMicAdapter.setOnItemClickListener((position, vacancy) -> {
            if (!showCanClickTouch()) return;
            micAdapterItemClick(vacancy, position);
        });

        getRecyclerItemLocation();
    }

    private void getRecyclerItemLocation() {
        if (mRecyclerMic != null)
            mRecyclerMic.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                @Override
                public void onGlobalLayout() {
                    if(getActivity()==null)return;
                    if (mRecyclerMic!=null&&mRecyclerMic.getMeasuredHeight() > 10) {
                        for (int i = 0; i < mMicAdapter.getItemCount(); i++) {
                            RecyclerView.ViewHolder holder = mRecyclerMic.findViewHolderForAdapterPosition(i);
                            if (holder != null && holder instanceof HnRoomMicSeatRadioAdapter.ViewHolder) {
                                HnRoomMicSeatRadioAdapter.ViewHolder viewHolder = (HnRoomMicSeatRadioAdapter.ViewHolder) holder;
                                int[] location = new int[2];
                                viewHolder.mIvHead.getLocationOnScreen(location);
                                mMicLocationData.set(i, new HnMicSeatLocationEntity(location[0], location[1] - mStatusBarHeight));
                            }
                        }
                    }
                    getActivity().getWindow().getDecorView().getViewTreeObserver().removeOnGlobalLayoutListener(this);
                }
            });
    }

    /**
     * 麦位点击
     *
     * @param vacancy
     * @param position
     */
    private void micAdapterItemClick(HnMicSeatVacancy vacancy, int position) {
        if (vacancy == null || vacancy.getSeat() == null || "0".equals(vacancy.getSeat().getUser_id())) {

            /**
             * 该位置无人
             */
            if (-1 == getMineSeatPosition()) {//不在麦上
                if ("N".equals(vacancy.getSeat().getRoom_seat_open_flg())) {
                    HnToastUtils.showToastShort(HnUiUtils.getString(R.string.this_seat_do_not_mic));
                    return;
                }
                if (mActivity != null && !HnUserControl.getInstance().isHavePhone()) {
                    HnBindPhoneHintActivity.luncher(mActivity, "请先绑定手机号哦~");
                    return;
                }
                if (TtRoomConstans.ROOM_MODEL_FREE.equals(mRoomBean.getRoom_live_model())) {
                    /**
                     * 自由麦
                     */

                    if (mSeatController != null) mSeatController.onGotoMicSeat(position + 1 + "");
                } else {
                    /**
                     * 排麦
                     */
                    if (mRoomBean.getWait_flg()) {//在等待位
                        if (mSeatController != null)
                            mSeatController.onChangeTvGoMicAndNumBackground(R.drawable.shape_round_room_bottom_bg);
                        HnRoomMicRankUserDialog.newInstance(mRoomId, mRoomBean.getRoom_category()).show(mActivity.getSupportFragmentManager(), "micUserAdmin");
                    } else {
                        //不在等待位
                       /* CommDialog.newInstance(mActivity).setClickListen(new CommDialog.TwoSelDialog() {
                            @Override
                            public void leftClick() {
                            }

                            @Override
                            public void rightClick() {

                            }
                        })
                                .setContent("是否确定要上麦?").showDialog();*/
                        if (mSeatController != null)
                            mSeatController.onGotoMicSeat(position + 1 + "");
                    }
                }
            } else if (0 == getMineSeatPosition()) {//我是主持
                HnRoomMicOperateDialog
                        .newInstance(vacancy.getSeat().getRoom_seat_open_flg(),
                                mRoomBean.getRoom_heart_stat_open_flg(),
                                vacancy.getSeat().getRoom_seat_count_down_duration())
                        .setOnItemClickListener(new HnRoomMicOperateDialog.OnItemClickListener() {
                            @Override
                            public void onTimer(boolean isStart) {
                                if (isStart) {
                                    HnRoomMicTimerDialog.newInstance()
                                            .setOnItemTimeClickListener(new HnRoomMicTimerDialog.OnItemTimeClickListener() {
                                                @Override
                                                public void onClick(int position, String time) {

                                                    if (mSeatController != null)
                                                        mSeatController.onSetMicTimerState(vacancy.getSeat().getRoom_seat_number(), time, "Y");
                                                }
                                            })
                                            .show(mActivity.getSupportFragmentManager(), "timer");
                                } else {
                                    if (mSeatController != null)
                                        mSeatController.onSetMicTimerState(vacancy.getSeat().getRoom_seat_number(), "0", "N");
                                }
                            }

                            @Override
                            public void onClearHeartbeat() {
                                /**
                                 清空心动值
                                 */
                                CommDialog.newInstance(getActivity()).setClickListen(new CommDialog.TwoSelDialog() {
                                    @Override
                                    public void leftClick() {

                                    }

                                    @Override
                                    public void rightClick() {
                                        if (mSeatController != null)
                                            mSeatController.onSetMicHeartCoin(vacancy.getSeat().getRoom_seat_number(), true);

                                    }
                                })
                                        .setContent(getString(R.string.sure_clear_mic_heartbeat)).showDialog();
                            }

                            @Override
                            public void onClick(boolean isLock, boolean lockOpen) {
                                if (isLock) {
                                    /**
                                     * 解锁 解锁
                                     */
                                    if (lockOpen) {
                                        CommDialog.newInstance(mActivity).setClickListen(new CommDialog.TwoSelDialog() {
                                            @Override
                                            public void leftClick() {

                                            }

                                            @Override
                                            public void rightClick() {
                                                if (mSeatController != null)
                                                    mSeatController.onSetRoomMicLock(position + 1 + "", "Y");
                                            }
                                        })
                                                .setContent(HnUiUtils.getString(R.string.sure_open_this_mic_lock))
                                                .showDialog();

                                    } else {
                                        if (mSeatController != null)
                                            mSeatController.onSetRoomMicLock(position + 1 + "", "N");
                                    }


                                } else {
                                    if (TtRoomConstans.ROOM_MODEL_FREE.equals(mRoomBean.getRoom_live_model())) {
                                        /**
                                         * 自由模式邀请用户上麦
                                         */
                                        HnRoomOnlineUserActivity.luncher(mActivity, mRoomId, mRoomBean, position + 1);
                                    } else {
                                        if (mSeatController != null)
                                            mSeatController.onChangeTvGoMicAndNumBackground(R.drawable.shape_round_room_bottom_bg);
                                        HnRoomMicRankAdminDialog.newInstance(mRoomId, mRoomBean.getRoom_category()).show(mActivity.getSupportFragmentManager(), "micRankAdmin");
                                    }
                                }
                            }
                        }).show(mActivity.getSupportFragmentManager(), "micOperate");
            } else {
                /**
                 * 其他麦上的用户
                 * 自由麦可改变位置
                 * 排麦不做操作
                 */
                if (TtRoomConstans.ROOM_MODEL_FREE.equals(mRoomBean.getRoom_live_model())) {
                    if ("N".equals(vacancy.getSeat().getRoom_seat_open_flg())) {
                        HnToastUtils.showToastShort(HnUiUtils.getString(R.string.this_seat_do_not_mic));
                    } else {
                        if (mSeatController != null)
                            mSeatController.onChangeMicSeatNumber(getMineSeatPosition(), position + 1);

                    }
                }
            }
        } else if (HnUserControl.getInstance().isMe(vacancy.getSeat().getUser_id())) {
            /**
             * 该位置上的人是本人
             */
           /* CommDialog.newInstance(mActivity).setClickListen(new CommDialog.TwoSelDialog() {
                @Override
                public void leftClick() {

                }

                @Override
                public void rightClick() {
                    if (mSeatController != null) mSeatController.onLeveaMicSeat(position + 1);

                }
            })
                    .setContent(HnUiUtils.getString(R.string.if_you_sure_leave_seat))
                    .showDialog();*/
            if (mSeatController != null)
                mSeatController.onShowUserMessageDialig(mMicData.get(position).getSeat().getUser_id(), false);
        } else {
            /**
             * 该位置上的人是他人
             */
            if (mSeatController != null)
                mSeatController.onShowUserMessageDialig(mMicData.get(position).getSeat().getUser_id(), false);

        }
    }

    @Override
    public void seatMicSeatDate(List<HnMicSeatVacancy> micData) {
        mMicData.clear();
        mMicData.addAll(micData);
    }

    private void notifyDataSeatChanged(){
        if (mMicAdapter != null) {
            mMicAdapter.notifyItemRangeChanged(0,mMicAdapter.getItemCount());
        }
    }

    /**
     * 其他数据改变
     *
     * @param micData
     * @param pos
     */
    @Override
    public void notifyChangedMicSeat(List<HnMicSeatVacancy> micData, int pos) {
        if (pos != -1) {
            mMicData.set(pos, micData.get(pos));
            if (mMicAdapter != null) mMicAdapter.notifyItemChanged(pos);
        } else {
            mMicData.clear();
            mMicData.addAll(micData);
            notifyDataSeatChanged();
        }
    }

    @Override
    public void openHeadSvga(boolean open) {
//        notifyDataSeatChanged();
    }

    /**
     * 上下麦
     *
     * @param entity
     * @param pos
     * @param upMicSeat true上麦  false下麦
     */
    @Override
    public HnMicSeatVacancy roomMicSeatUpOrDown(HnRoomImMsgEntity entity, int pos, boolean upMicSeat) {

        if (upMicSeat && pos >= 0) {
            HnMicSeatVacancy vacancy = mMicData.get(Integer.parseInt(entity.getData().getSeat_number()) - 1);
            if (vacancy.getSeat() == null) {
                vacancy.setSeat(new TtEnterRoomMessageModel.DBean.RoomSeatBean());
                vacancy.getSeat().setRoom_seat_voice_flg("Y");
                vacancy.getSeat().setRoom_seat_open_flg("Y");
            }
            vacancy.getSeat().setRoom_seat_voice_flg(entity.getData().getRoom_seat_voice_flg());
            vacancy.getSeat().setRoom_seat_number(entity.getData().getSeat_number());
            vacancy.getSeat().setUser_id(entity.getData().getFuser().getUser_id());
            vacancy.getSeat().setUser_avatar(entity.getData().getFuser().getUser_avatar());
            vacancy.getSeat().setUser_nickname(entity.getData().getFuser().getUser_nickname());
            vacancy.getSeat().setUser_colorful_nickname(entity.getData().getFuser().getUser_colorful_nickname());
            vacancy.getSeat().setUser_gender(entity.getData().getFuser().getUser_gender());
            vacancy.getSeat().setUser_avatar_frame(entity.getData().getFuser().getUser_avatar_frame());
            vacancy.getSeat().setUser_frame_source(entity.getData().getFuser().getUser_frame_source());
            vacancy.getSeat().setUser_sound_wave_source(entity.getData().getFuser().getUser_sound_wave_source());
            vacancy.getSeat().setIs_last_month_super_user(entity.getData().getFuser().getIs_last_month_super_user());
            if (mMicAdapter != null) mMicAdapter.notifyItemChanged(pos);
            return vacancy;
        } else {
            if (pos == -1) {
                for (int i = 0; i < mMicData.size(); i++) {
                    mMicData.get(i).getSeat().setUser_avatar_frame("0");
                    mMicData.get(i).getSeat().setUser_frame_source(null);
                    mMicData.get(i).getSeat().setUser_avatar("");
                    mMicData.get(i).getSeat().setUser_nickname("");
                    mMicData.get(i).getSeat().setUser_id("0");
                    mMicData.get(i).getSeat().setUser_gender("");
                    mMicData.get(i).getSeat().setUser_sound_wave_source("");
                }
                notifyDataSeatChanged();
            } else {
                HnMicSeatVacancy vacancy = mMicData.get(pos);
                vacancy.getSeat().setUser_id("0");
                vacancy.getSeat().setUser_avatar("");
                vacancy.getSeat().setUser_nickname("");
                vacancy.getSeat().setUser_avatar_frame("0");
                vacancy.getSeat().setUser_frame_source(null);
                vacancy.getSeat().setUser_gender("");
                vacancy.getSeat().setUser_sound_wave_source("");
                if (vacancy.getAnimator() != null) vacancy.getAnimator().forceStop();
                if (mMicAdapter != null) mMicAdapter.notifyItemChanged(pos);
            }


            return null;
        }
    }

    /**
     * 用户自由麦修改座位
     *
     * @param newSeat
     * @param oldSeat
     */
    @Override
    public void userChangeMicSeat(int newSeat, int oldSeat) {

        mMicData.get(newSeat - 1).setSeatIndex(oldSeat + "");
        mMicData.get(oldSeat - 1).setSeatIndex(newSeat + "");


        String room_seat_voice_flg = mMicData.get(newSeat - 1).getSeat().getRoom_seat_voice_flg();
        mMicData.get(newSeat - 1).getSeat().setRoom_seat_voice_flg(mMicData.get(oldSeat - 1).getSeat().getRoom_seat_voice_flg());
        mMicData.get(oldSeat - 1).getSeat().setRoom_seat_voice_flg(room_seat_voice_flg);

        int time = mMicData.get(newSeat - 1).getSeat().getRoom_seat_count_down_duration();
        mMicData.get(newSeat - 1).getSeat().setRoom_seat_count_down_duration(mMicData.get(oldSeat - 1).getSeat().getRoom_seat_count_down_duration());
        mMicData.get(oldSeat - 1).getSeat().setRoom_seat_count_down_duration(time);

        Collections.swap(mMicData, (oldSeat - 1), (newSeat - 1));

        notifyDataSeatChanged();

    }

    @Override
    public void roomMicSeatVoiceChange(int pos, String flg, boolean isClick) {
        if (pos < 0 || pos >= mMicData.size()) return;
        if (isClick) {
            mMicData.get(pos).getSeat().setMine_seat_voice_flg(flg);
        } else {
            mMicData.get(pos).getSeat().setRoom_seat_voice_flg(flg);
        }

        if (mMicAdapter != null)
            mMicAdapter.notifyItemChanged(pos);
    }

    @Override
    public void roomMicSeatUserMessageChange(HnRoomImMsgEntity entity, int pos, String singleFrame,String singleSpeak) {
        if (pos < 0 || pos >= mMicData.size()) return;
        if (!TextUtils.isEmpty(singleFrame)) {
            mMicData.get(pos).getSeat().setUser_avatar_frame(HnUserControl.getInstance().getUserInfo().getUser_avatar_frame());
            mMicData.get(pos).getSeat().setUser_frame_source(HnUserControl.getInstance().getUserInfo().getUser_frame_source());
        } else if (!TextUtils.isEmpty(singleSpeak)) {
            mMicData.get(pos).getSeat().setUser_sound_wave_source(entity.getData().getFuser().getUser_sound_wave_source());
        }else if (mMicData.get(pos).getSeat().getUser_id().equals(entity.getData().getFuser().getUser_id())) {
            mMicData.get(pos).getSeat().setUser_avatar_frame(entity.getData().getFuser().getUser_avatar_frame());
            mMicData.get(pos).getSeat().setUser_frame_source(entity.getData().getFuser().getUser_frame_source());
            mMicData.get(pos).getSeat().setUser_sound_wave_source(entity.getData().getFuser().getUser_sound_wave_source());
            mMicData.get(pos).getSeat().setUser_avatar(entity.getData().getFuser().getUser_avatar());
            mMicData.get(pos).getSeat().setUser_nickname(entity.getData().getFuser().getUser_nickname());
            mMicData.get(pos).getSeat().setUser_colorful_nickname(entity.getData().getFuser().getUser_colorful_nickname());
        }
        if (mMicAdapter != null) mMicAdapter.notifyItemChanged(pos);
    }

    @Override
    public void roomMicSeatEmoticon(HnRoomImMsgEntity entity, int pos) {
        if (pos < 0 || pos >= mMicData.size()|| mMicData.get(pos).getSeat()==null) return;
        mMicData.get(pos).getSeat().getEmojiEmojiIds().add(entity.getData().getEmoticon_id());
        if (mMicAdapter != null) mMicAdapter.notifyItemChanged(pos);
    }

    @Override
    public void roomMicSeatMagical(String url, int pos) {
        if (pos < 0 || pos >= mMicData.size()|| mMicData.get(pos).getSeat()==null) return;
        mMicData.get(pos).getSeat().getMagicalUrls().add(url);
        if (mMicAdapter != null) mMicAdapter.notifyItemChanged(pos);
    }

    @Override
    public synchronized void roomChangeRoomMessage(TtEnterRoomMessageModel.DBean roomChangeBean) {
        if (getActivity() == null) return;

        mRoomBean.setRoom_name(roomChangeBean.getRoom_name());
        mRoomBean.setRoom_category(roomChangeBean.getRoom_category());
        mRoomBean.setRoom_name(roomChangeBean.getRoom_name());
        mRoomBean.setRoom_cover(roomChangeBean.getRoom_cover());
        mRoomBean.setRoom_background(roomChangeBean.getRoom_background());
        mRoomBean.setRoom_live_model(roomChangeBean.getRoom_live_model());
        mRoomBean.setRoom_auth_flg(roomChangeBean.getRoom_auth_flg());
        mRoomBean.setRoom_heart_stat_open_flg(roomChangeBean.getRoom_heart_stat_open_flg());
    }

    /**
     * 锁麦
     *
     * @param flg
     */
    @Override
    public void roomMicSeatLock(int pos, String flg) {
        if (pos < 0 || pos >= mMicData.size()) return;
        mMicData.get(pos).getSeat().setRoom_seat_open_flg(flg);
        if (mMicAdapter != null)
            mMicAdapter.notifyItemChanged(pos);
    }

    /**
     * 是否显示心动值
     *
     * @param showHeart
     */
    @Override
    public void setShowHeart(String showHeart) {
        if (mMicAdapter != null) {
            mMicAdapter.setShowHeart(showHeart);
            notifyDataSeatChanged();
        }
    }

    /**
     * 心动值
     *
     * @param pos
     * @param coin
     */
    @Override
    public void roomMicSeatHeartCoin(HnRoomImMsgEntity entity, int pos, String coin) {
        if (pos == -1 && entity != null) {
            for (TtEnterRoomMessageModel.DBean.RoomSeatBean roomSeatBean : entity.getData().getRoom_seat()) {
                int seat = Integer.parseInt(roomSeatBean.getRoom_seat_number());
                if (seat > 0 && (seat - 1) < mMicData.size()) {
                    mMicData.get(seat - 1).getSeat().setRoom_seat_heart_value(roomSeatBean.getRoom_seat_heart_value());
                }
            }
            notifyDataSeatChanged();
        } else {
            if (pos < 0 || pos >= mMicData.size()) return;
            mMicData.get(pos).getSeat().setRoom_seat_heart_value(coin);
            if (mMicAdapter != null) mMicAdapter.notifyItemChanged(pos);
        }
    }
    @Override
    public void roomMicSeatHeartCoinGift(HnRoomImGiftMsgEntity.DataBean entity, int pos, String coin) {
        if (pos == -1 && entity != null) {
            for (HnRoomImGiftMsgEntity.DataBean.RoomSeatBean roomSeatBean : entity.getRoom_seat()) {
                int seat = Integer.parseInt(roomSeatBean.getRoom_seat_number());
                if (seat > 0 && (seat - 1) < mMicData.size()) {
                    if (!TextUtils.equals(mMicData.get(seat - 1).getSeat().getRoom_seat_heart_value(),
                            roomSeatBean.getRoom_seat_heart_value())) {
                        mMicData.get(seat - 1).getSeat().setRoom_seat_heart_value(roomSeatBean.getRoom_seat_heart_value());
                        if (mMicAdapter != null) mMicAdapter.notifyItemChanged(seat - 1,
                                com.yuyin.live.room.adapter.seat.HnRoomMicSeatNormalAdapter.HEART_PAYLOAD);
                    }
                }
            }
        } else {
            if (pos < 0 || pos >= mMicData.size()) return;
            mMicData.get(pos).getSeat().setRoom_seat_heart_value(coin);
            if (mMicAdapter != null) mMicAdapter.notifyItemChanged(pos,
                    com.yuyin.live.room.adapter.seat.HnRoomMicSeatNormalAdapter.HEART_PAYLOAD);
        }
    }

    /**
     * 倒计时
     *
     * @param time
     * @param pos
     */
    @Override
    public void roomMicSearCountDown(int time, int pos) {
        if (pos < 0 || pos >= mMicData.size()) return;
        mMicData.get(pos).getSeat().setRoom_seat_count_down_duration(time);
        if (mMicAdapter != null) mMicAdapter.notifyItemChanged(pos);
    }

    @Override
    public void startAnimations(int pos) {
        if (pos < 0 || pos >= mMicData.size()) return;
        mMicData.get(pos).startAnimation();
    }

    @Override
    public void forceStopAllAnimations() {
        if (mMicAdapter != null) mMicAdapter.forceStopAllAnimations();
    }

    @Override
    public void cancelAllTimers() {
        if (mMicAdapter != null) mMicAdapter.cancelAllTimers();
    }

    private int getMineSeatPosition() {
        return roomGetMineMicPosition();
    }

    @Override
    public int roomGetMineMicPosition() {
        if (mSeatController != null) {
            return mSeatController.getMineMicSeatPosition();
        } else if (getParentFragment() instanceof HnRoomFragment) {
            return ((HnRoomFragment) getParentFragment()).getMineSeatPosition();
        }
        return -1;
    }

    @Override
    public List<HnMicSeatVacancy> getMicSeatUserData() {
        return mMicData;
    }

    @Override
    public List<HnMicSeatLocationEntity> getMicSeatUserLocationData() {
        return mMicLocationData;
    }
    @Override
    public void setWaitNumState(String waitCount, int isExit,String waitLocation) {
        if (mRoomBean != null) {
            mRoomBean.getNew_room_seat_wait_count().setOrdinary(Integer.parseInt(waitCount));
            mRoomBean.setNew_wait_location(waitLocation);
            if (0 == isExit) {
                mRoomBean.setWait_flg("Y");
            } else if (1 == isExit) {
                mRoomBean.setWait_flg("N");
            }
        }
    }
    @Override
    public HnRecomRoomViewEvent getRoomUserMicId(String roomAndUserId) {
        if(TextUtils.isEmpty(roomAndUserId))return null;
        View view = null;
        int pos=-1;
        String userId = null;
        for (int i = 0; i < mMicData.size(); i++) {
            if(roomAndUserId.startsWith(mRoomId + "_" + mMicData.get(i).getSeat().getUser_id())
                    || roomAndUserId.equals(mMicData.get(i).getSeat().getUser_id())) {
                if(mRecyclerMic.findViewHolderForAdapterPosition(i)==null){
                    break;
                }
                view=  ((HnRoomMicSeatRadioAdapter.ViewHolder) mRecyclerMic.findViewHolderForAdapterPosition(i)).mRlHead;
                pos=i;
                userId=mMicData.get(i).getSeat().getUser_id();
                break;
            }
        }
        if(view==null||-1==pos||TextUtils.isEmpty(userId)||"0".equals(userId))return null;

        return  new HnRecomRoomViewEvent(view,userId, isLeftMicSeat(pos));
    }
}
