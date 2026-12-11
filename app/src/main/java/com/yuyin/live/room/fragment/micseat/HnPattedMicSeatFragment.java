package com.yuyin.live.room.fragment.micseat;

import static java.math.RoundingMode.FLOOR;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;

import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.recycler.HnGridLayoutManager;
import com.hn.library.recycler.HnMeaRecyclerView;
import com.hn.library.recycler.HnSpacesGridDecoration;
import com.hn.library.recycler.HnSpacesPattedDecoration;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.utils.ViewColor;
import com.hn.library.writelog.HnWriteLogSDCard;
import com.reslibrarytwo.event.HnRecomRoomViewEvent;
import com.yuyin.live.R;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.room.activity.HnRoomOnlineUserActivity;
import com.yuyin.live.room.adapter.seat.HnRoomMicSeatPattedAdapter;
import com.yuyin.live.room.dialog.mic.HnRoomMicOperateDialog;
import com.yuyin.live.room.dialog.mic.HnRoomMicRankAdminDialog;
import com.yuyin.live.room.dialog.mic.HnRoomMicRankUserDialog;
import com.yuyin.live.room.dialog.mic.HnRoomMicTimerDialog;
import com.yuyin.live.room.entity.HnMicSeatLocationEntity;
import com.yuyin.live.room.entity.HnMicSeatVacancy;
import com.yuyin.live.room.entity.HnRoomImGiftMsgEntity;
import com.yuyin.live.room.entity.HnRoomImMsgEntity;
import com.yuyin.live.room.fragment.HnRoomFragment;
import com.yuyin.live.room.model.HnRoomEnterInfoModel;
import com.yuyin.live.room.model.HnRoomPattedValueBean;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import butterknife.BindView;

/**
 * 拍拍厅房间
 */

public class HnPattedMicSeatFragment extends HnBaseMicSeatFragment {
    @BindView(R.id.mRecycler)
    HnMeaRecyclerView mRecyclerMic;
    @BindView(R.id.mTvPattedHeart2)
    TextView mTvPattedHeart2;
    @BindView(R.id.mTvPattedHeart3)
    TextView mTvPattedHeart3;
    @BindView(R.id.mTvPattedHeart1)
    TextView mTvPattedHeart1;
    @BindView(R.id.mIvBg)
    ImageView mIvBg;
    private List<HnMicSeatVacancy> mMicData = new ArrayList<>();
    private List<HnMicSeatLocationEntity> mMicLocationData = new ArrayList<>();
    private HnRoomMicSeatPattedAdapter mMicAdapter;
    /**
     * 房间信息
     */
    private TtEnterRoomMessageModel.DBean mRoomBean;
    private boolean isFirstJoin = true;
    private String mRoomId;
    private HnGridLayoutManager mLayoutManager;
    private int mStatusBarHeight = 0;
    private int mScreenWidth = 0;
    private HashMap<String ,String> mHeartValueMap=new HashMap<>();

    public static HnPattedMicSeatFragment newInstance(String roomId, TtEnterRoomMessageModel.DBean bean, boolean mIsJoin) {
        Bundle bundle = new Bundle();
        HnPattedMicSeatFragment fragment = new HnPattedMicSeatFragment();
        bundle.putString("roomId", roomId);
        bundle.putParcelable("bean", bean);
        bundle.putBoolean("join", mIsJoin);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public int getContentViewId() {
        for (int i = 0; i < 6; i++) {
            mMicLocationData.add(new HnMicSeatLocationEntity());
        }
        return R.layout.fragment_patted_mic_seat;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mRoomId = getArguments().getString("roomId");
        mRoomBean = getArguments().getParcelable("bean");
        isFirstJoin = getArguments().getBoolean("join", mRoomBean.isFirstJoin());

        mLayoutManager = new HnGridLayoutManager(mActivity, 2);
        mRecyclerMic.setLayoutManager(mLayoutManager);
        mRecyclerMic.addItemDecoration(new HnSpacesPattedDecoration());
//        mRecyclerMic.addItemDecoration(new HnSpacesGridDecoration(2, false, 4));
//        mRecyclerMic.setHasFixedSize(true);
        try {
            ((SimpleItemAnimator) mRecyclerMic.getItemAnimator()).setSupportsChangeAnimations(false);
        } catch (Exception e) {
        }

        if (mActivity != null) {
            mStatusBarHeight = ViewColor.getStatusBarHeight(mActivity) + HnDimenUtil.dp2px(mActivity, 44.0f);
//            mScreenWidth = HnDimenUtil.getScreenWidth(mActivity);
        }
//        mTvPattedHeart2.getLayoutParams().width = mScreenWidth / 2 + HnDimenUtil.dp2px(mActivity, 36);
//        mTvPattedHeart1.getLayoutParams().width = mScreenWidth / 2 - HnDimenUtil.dp2px(mActivity, 106);
//        mTvPattedHeart3.getLayoutParams().width = mScreenWidth / 2 - HnDimenUtil.dp2px(mActivity, 106);
//        mIvBg.getLayoutParams().width = mScreenWidth / 2 + HnDimenUtil.dp2px(mActivity, 96);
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

        mMicAdapter = new HnRoomMicSeatPattedAdapter(mMicData, mActivity, mRoomBean.getRoom_category());
        mMicAdapter.setShowHeart(mRoomBean.getRoom_heart_stat_open_flg());
        mRecyclerMic.setAdapter(mMicAdapter);
        mMicAdapter.setOnItemClickListener(new HnRoomMicSeatPattedAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(int position, HnMicSeatVacancy vacancy) {
                if (!showCanClickTouch()) return;
                micAdapterItemClick(vacancy, position);
            }

            @Override
            public void onItemZhuLiClick(int position, HnMicSeatVacancy vacancy) {
                if (!showCanClickTouch()) return;
                if (mSeatController != null) {
                    mSeatController.onSendMicGift(vacancy.getSeat().getUser_id(), vacancy.getSeat().getUser_nickname(), vacancy.getSeat().getUser_avatar());
                }
            }
        });
        if (mRoomBean!=null&&mRoomBean.getRoom_patted_info() != null && mRoomBean.getRoom_patted_info().getIntimacy_info() != null && !mRoomBean.getRoom_patted_info().getIntimacy_info().isEmpty()) {
            for (HnRoomPattedValueBean.IntimacyInfoBean bean : mRoomBean.getRoom_patted_info().getIntimacy_info()) {
                mHeartValueMap.put(bean.getUser_id(),bean.getIntimacy());
            }
        }

        setBlindStep(Integer.parseInt(mRoomBean.getRoom_step()));
        getRecyclerItemLocation();
    }


    private void getRecyclerItemLocation() {
        if (mRecyclerMic != null)
            mRecyclerMic.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                @Override
                public void onGlobalLayout() {
                    if (getActivity() == null) return;
                    if (mRecyclerMic != null && mRecyclerMic.getMeasuredHeight() > 10) {
                        for (int i = 0; i < mMicAdapter.getItemCount(); i++) {
                            RecyclerView.ViewHolder holder = mRecyclerMic.findViewHolderForAdapterPosition(i);
                            if (holder != null && holder instanceof HnRoomMicSeatPattedAdapter.ViewHolder) {
                                HnRoomMicSeatPattedAdapter.ViewHolder viewHolder = (HnRoomMicSeatPattedAdapter.ViewHolder) holder;
                                int[] location = new int[2];
                                viewHolder.mIvHead.getLocationOnScreen(location);
                                mMicLocationData.set(i, new HnMicSeatLocationEntity(location[0], location[1] - mStatusBarHeight));
                            }
                        }
                        getActivity().getWindow().getDecorView().getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    }
                }
            });
    }

    /**
     * 麦位点击
     *
     * @param vacancy
     * @param position
     */
    private synchronized void micAdapterItemClick(HnMicSeatVacancy vacancy, int position) {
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
                        if (TtRoomConstans.isRoomWaitBoss(mRoomBean.getNew_wait_location())) return;
                        if (mSeatController != null)
                            mSeatController.onChangeTvGoMicAndNumBackground(R.drawable.shape_round_room_bottom_bg);
                        HnRoomMicRankUserDialog.newInstance(mRoomId, mRoomBean.getRoom_category()).show(mActivity.getSupportFragmentManager(), "micUserAdmin");
                    } else {
                        //不在等待位
                        CommDialog.newInstance(mActivity).setClickListen(new CommDialog.TwoSelDialog() {
                            @Override
                            public void leftClick() {
                            }

                            @Override
                            public void rightClick() {
                                if (mSeatController != null)
                                    mSeatController.onGotoMicSeat(position + 1 + "");
                            }
                        }).setContent("是否确定要上麦?").showDialog();
                    }
                }
            } else if (0 == getMineSeatPosition()) {//我是主持
                HnRoomMicOperateDialog.newInstance(vacancy.getSeat().getRoom_seat_open_flg(), mRoomBean.getRoom_heart_stat_open_flg(), vacancy.getSeat().getRoom_seat_count_down_duration()).setOnItemClickListener(new HnRoomMicOperateDialog.OnItemClickListener() {
                    @Override
                    public void onTimer(boolean isStart) {
                        if (isStart) {
                            HnRoomMicTimerDialog.newInstance().setOnItemTimeClickListener(new HnRoomMicTimerDialog.OnItemTimeClickListener() {
                                @Override
                                public void onClick(int position, String time) {

                                    if (mSeatController != null)
                                        mSeatController.onSetMicTimerState(vacancy.getSeat().getRoom_seat_number(), time, "Y");
                                }
                            }).show(mActivity.getSupportFragmentManager(), "timer");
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
                        }).setContent(getString(R.string.sure_clear_mic_heartbeat)).showDialog();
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
                                }).setContent(HnUiUtils.getString(R.string.sure_open_this_mic_lock)).showDialog();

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
            if (mSeatController != null)
                mSeatController.onShowUserMessageDialig(mMicData.get(position).getSeat().getUser_id(), false);
        /*    CommDialog.newInstance(mActivity).setClickListen(new CommDialog.TwoSelDialog() {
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
        notifyDataSeatChanged();


        if (mRoomBean!=null&&mRoomBean.getRoom_patted_info() != null && mRoomBean.getRoom_patted_info().getIntimacy_info() != null && !mRoomBean.getRoom_patted_info().getIntimacy_info().isEmpty()) {
            for (HnRoomPattedValueBean.IntimacyInfoBean bean : mRoomBean.getRoom_patted_info().getIntimacy_info()) {
                mHeartValueMap.put(bean.getUser_id(),bean.getIntimacy());
            }
        }
        changeCenterHeartNumber();
    }

    private void notifyDataSeatChanged() {
        if (mMicAdapter != null) {
            mMicAdapter.notifyItemRangeChanged(0, 6);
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
        changeCenterHeartNumber();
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
        HnWriteLogSDCard.writeLog("玩柚房消息分配-roomMicSeatUpOrDown", upMicSeat + "," + pos, null);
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
            vacancy.getSeat().setUser_avatar_frame_svga(entity.getData().getFuser().getUser_avatar_frame_svga());

            if (mMicAdapter != null) mMicAdapter.notifyItemChanged(pos);
            changeCenterHeartNumber();
            return vacancy;
        } else {
            if (pos == -1) {
                for (int i = 0; i < mMicData.size(); i++) {
                    mMicData.get(i).getSeat().setUser_avatar_frame("0");
                    mMicData.get(i).getSeat().setUser_frame_source(null);
                    mMicData.get(i).getSeat().setUser_avatar_frame_svga(null);
                    mMicData.get(i).getSeat().setUser_sound_wave_source("");
                    mMicData.get(i).getSeat().setUser_avatar("");
                    mMicData.get(i).getSeat().setUser_nickname("");
                    mMicData.get(i).getSeat().setUser_id("0");
                    mMicData.get(i).getSeat().setUser_gender("");
                    mMicData.get(i).getSeat().setRoom_seat_heart_value("0");
                }
                notifyDataSeatChanged();
                mHeartValueMap.clear();
            } else {
                HnMicSeatVacancy vacancy = mMicData.get(pos);
                vacancy.getSeat().setUser_id("0");
                vacancy.getSeat().setUser_avatar("");
                vacancy.getSeat().setUser_nickname("");
                vacancy.getSeat().setRoom_seat_heart_value("0");
                vacancy.getSeat().setUser_avatar_frame("0");
                vacancy.getSeat().setUser_frame_source(null);
                vacancy.getSeat().setUser_sound_wave_source("");
                vacancy.getSeat().setUser_gender("");
                vacancy.getSeat().setUser_avatar_frame_svga(null);

                if (vacancy.getAnimator() != null) vacancy.getAnimator().forceStop();
                if (mMicAdapter != null) mMicAdapter.notifyItemChanged(pos);

            }
            changeCenterHeartNumber();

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
        if (newSeat > mMicData.size() || oldSeat > mMicData.size()) return;
        mMicData.get(newSeat - 1).setSeatIndex(oldSeat + "");
        mMicData.get(oldSeat - 1).setSeatIndex(newSeat + "");


        String room_seat_voice_flg = mMicData.get(newSeat - 1).getSeat().getRoom_seat_voice_flg();
        mMicData.get(newSeat - 1).getSeat().setRoom_seat_voice_flg(mMicData.get(oldSeat - 1).getSeat().getRoom_seat_voice_flg());
        mMicData.get(oldSeat - 1).getSeat().setRoom_seat_voice_flg(room_seat_voice_flg);

        int time = mMicData.get(newSeat - 1).getSeat().getRoom_seat_count_down_duration();
        mMicData.get(newSeat - 1).getSeat().setRoom_seat_count_down_duration(mMicData.get(oldSeat - 1).getSeat().getRoom_seat_count_down_duration());
        mMicData.get(oldSeat - 1).getSeat().setRoom_seat_count_down_duration(time);

        String heartValue = mMicData.get(newSeat - 1).getSeat().getRoom_seat_heart_value();
        mMicData.get(newSeat - 1).getSeat().setRoom_seat_heart_value(mMicData.get(oldSeat - 1).getSeat().getRoom_seat_heart_value());
        mMicData.get(oldSeat - 1).getSeat().setRoom_seat_heart_value(heartValue);


        Collections.swap(mMicData, (oldSeat - 1), (newSeat - 1));

        if (mMicAdapter != null) {
            mMicAdapter.notifyItemChanged(oldSeat - 1);
            mMicAdapter.notifyItemChanged(newSeat - 1);
        }
        changeCenterHeartNumber();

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

    @Override
    public void roomMicSeatVoiceChange(int pos, String flg, boolean isClick) {
        if (pos < 0 || pos >= mMicData.size()) return;
        if (isClick) {
            mMicData.get(pos).getSeat().setMine_seat_voice_flg(flg);
        } else {
            mMicData.get(pos).getSeat().setRoom_seat_voice_flg(flg);
        }
        if (mMicAdapter != null) mMicAdapter.notifyItemChanged(pos);
    }

    @Override
    public void roomMicSeatUserMessageChange(HnRoomImMsgEntity entity, int pos, String singleFrame, String singleSpeak) {
        if (pos < 0 || pos >= mMicData.size()) return;
        if (!TextUtils.isEmpty(singleFrame)) {
            mMicData.get(pos).getSeat().setUser_avatar_frame(HnUserControl.getInstance().getUserInfo().getUser_avatar_frame());
            mMicData.get(pos).getSeat().setUser_frame_source(HnUserControl.getInstance().getUserInfo().getUser_frame_source());
        } else if (!TextUtils.isEmpty(singleSpeak)) {
            mMicData.get(pos).getSeat().setUser_sound_wave_source(entity.getData().getFuser().getUser_sound_wave_source());
        } else if (mMicData.get(pos).getSeat().getUser_id().equals(entity.getData().getFuser().getUser_id())) {
            mMicData.get(pos).getSeat().setUser_avatar_frame(entity.getData().getFuser().getUser_avatar_frame());
            mMicData.get(pos).getSeat().setUser_frame_source(entity.getData().getFuser().getUser_frame_source());
            mMicData.get(pos).getSeat().setUser_avatar_frame_svga(entity.getData().getFuser().getUser_avatar_frame_svga());

            mMicData.get(pos).getSeat().setUser_sound_wave_source(entity.getData().getFuser().getUser_sound_wave_source());
            mMicData.get(pos).getSeat().setUser_avatar(entity.getData().getFuser().getUser_avatar());
            mMicData.get(pos).getSeat().setUser_nickname(entity.getData().getFuser().getUser_nickname());
            mMicData.get(pos).getSeat().setUser_colorful_nickname(entity.getData().getFuser().getUser_colorful_nickname());
        }
        if (mMicAdapter != null) mMicAdapter.notifyItemChanged(pos);
    }

    @Override
    public void roomMicSeatEmoticon(HnRoomImMsgEntity entity, int pos) {
        if (pos < 0 || pos >= mMicData.size() || mMicData.get(pos).getSeat() == null) return;
        mMicData.get(pos).getSeat().getEmojiEmojiIds().add(entity.getData().getEmoticon_id());
        if (mMicAdapter != null) mMicAdapter.notifyItemChanged(pos);
    }

    @Override
    public void roomMicSeatMagical(String url, int pos) {
        if (pos < 0 || pos >= mMicData.size() || mMicData.get(pos).getSeat() == null) return;
        mMicData.get(pos).getSeat().getMagicalUrls().add(url);
        if (mMicAdapter != null) mMicAdapter.notifyItemChanged(pos);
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
        if (mMicAdapter != null) mMicAdapter.notifyItemChanged(pos);
    }

    /**
     * 是否显示心动值
     *
     * @param showHeart
     */
    @Override
    public void setShowHeart(String showHeart) {
        mRoomBean.setRoom_heart_stat_open_flg(showHeart);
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
                    mMicData.get(seat - 1).getSeat().setRoom_seat_heart_value(roomSeatBean.getRoom_seat_heart_value());
                    if (entity.getRoom_patted_info() != null && entity.getRoom_patted_info().getIntimacy_info() != null && !entity.getRoom_patted_info().getIntimacy_info().isEmpty()) {
//                        for (HnRoomPattedValueBean.IntimacyInfoBean bean : entity.getRoom_patted_info().getIntimacy_info()) {
//                            if (bean.getUser_id().equals(mMicData.get(seat - 1).getSeat().getUser_id())) {
//                                mMicData.get(seat - 1).getSeat().setRoom_patted_intimacy(bean.getIntimacy());
//                                break;
//                            }
//                        }
                        for (HnRoomPattedValueBean.IntimacyInfoBean bean : entity.getRoom_patted_info().getIntimacy_info()) {
                            mHeartValueMap.put(bean.getUser_id(),bean.getIntimacy());
                        }
                    }
                }

            }
            notifyDataSeatChanged();
            changeCenterHeartNumber();
        } else {
            if (pos < 0 || pos >= mMicData.size()) return;
            mMicData.get(pos).getSeat().setRoom_seat_heart_value(coin);
            if (mMicAdapter != null) mMicAdapter.notifyItemChanged(pos);
        }
    }

    private void changeCenterHeartNumber() {
        if ("0".equals(mRoomBean.getRoom_step())) {
            mTvPattedHeart1.setVisibility(View.GONE);
            mTvPattedHeart2.setVisibility(View.GONE);
            mTvPattedHeart3.setVisibility(View.GONE);
            mHeartValueMap.clear();

        } else {


            long i1 = 0, i2 = 0, i3 = 0;
            if (mMicData.size() > 1) {
                if(mHeartValueMap.containsKey(mMicData.get(0).getUserId()+":"+mMicData.get(1).getUserId())){
                    i1=Long.parseLong(mHeartValueMap.get(mMicData.get(0).getUserId()+":"+mMicData.get(1).getUserId()));
                    mTvPattedHeart1.setText(setTwoPoints(i1));
                }else if(mHeartValueMap.containsKey(mMicData.get(1).getUserId()+":"+mMicData.get(0).getUserId())){
                    i1=Long.parseLong(mHeartValueMap.get(mMicData.get(1).getUserId()+":"+mMicData.get(0).getUserId()));
                    mTvPattedHeart1.setText(setTwoPoints(i1));
                }


            }
            if (mMicData.size() > 3) {
                if(mHeartValueMap.containsKey(mMicData.get(2).getUserId()+":"+mMicData.get(3).getUserId())){
                    i2=Long.parseLong(mHeartValueMap.get(mMicData.get(2).getUserId()+":"+mMicData.get(3).getUserId()));
                    mTvPattedHeart2.setText(setTwoPoints(i2));
                }else if(mHeartValueMap.containsKey(mMicData.get(3).getUserId()+":"+mMicData.get(2).getUserId())){
                    i2=Long.parseLong(mHeartValueMap.get(mMicData.get(3).getUserId()+":"+mMicData.get(2).getUserId()));
                    mTvPattedHeart2.setText(setTwoPoints(i2));
                }
            }
            if (mMicData.size() > 5) {
                if(mHeartValueMap.containsKey(mMicData.get(4).getUserId()+":"+mMicData.get(5).getUserId())){
                    i3=Long.parseLong(mHeartValueMap.get(mMicData.get(4).getUserId()+":"+mMicData.get(5).getUserId()));
                    mTvPattedHeart3.setText(setTwoPoints(i3));
                }else if(mHeartValueMap.containsKey(mMicData.get(5).getUserId()+":"+mMicData.get(4).getUserId())){
                    i3=Long.parseLong(mHeartValueMap.get(mMicData.get(5).getUserId()+":"+mMicData.get(4).getUserId()));
                    mTvPattedHeart3.setText(setTwoPoints(i3));
                }

            }
            if (!mMicData.get(0).getSeat().haveUser() || !mMicData.get(1).getSeat().haveUser() || 0 == i1) {
                mTvPattedHeart1.setVisibility(View.GONE);
            } else {
                mTvPattedHeart1.setVisibility(View.VISIBLE);
            }

            if (!mMicData.get(2).getSeat().haveUser() || !mMicData.get(3).getSeat().haveUser() || 0 == i2) {
                mTvPattedHeart2.setVisibility(View.GONE);
            } else {
                mTvPattedHeart2.setVisibility(View.VISIBLE);
            }

            if (!mMicData.get(4).getSeat().haveUser() || !mMicData.get(5).getSeat().haveUser() || 0 == i3) {
                mTvPattedHeart3.setVisibility(View.GONE);
            } else {
                mTvPattedHeart3.setVisibility(View.VISIBLE);
            }
        }
        if (mMicAdapter != null) {
            mMicAdapter.setShowZhuLi(mTvPattedHeart1.getVisibility() == View.VISIBLE, mTvPattedHeart2.getVisibility() == View.VISIBLE, mTvPattedHeart3.getVisibility() == View.VISIBLE);
        }
        notifyDataSeatChanged();
    }
    public  String setTwoPoints(long number) {
        try {
            if (number > 10000) {
                DecimalFormat decimalFormat = new DecimalFormat("0.0");//构造方法的字符格式这里如果小数不足1位,会以0补足.
                decimalFormat.setRoundingMode(FLOOR);
                String p = decimalFormat.format(((double) number / 10000 * 1.00f)) + "w";//format 返回的是字符串
                return p;
            } /*else if (number > 1000) {
                DecimalFormat decimalFormat = new DecimalFormat("0.0");
                decimalFormat.setRoundingMode(FLOOR);
                String p = decimalFormat.format(((double) number / 1000 * 1.00f)) + "k";
                return p;
            } */else {
              /*  DecimalFormat decimalFormat = new DecimalFormat("0.00");//构造方法的字符格式这里如果小数不足1位,会以0补足.
                decimalFormat.setRoundingMode(FLOOR);
                String p = decimalFormat.format((v / 1.00f));//format 返回的是字符串*/
                return String.valueOf(number);
            }
        } catch (Exception e) {
        }
        return "0";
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
    public void openHeadSvga(boolean open) {
//        notifyDataSeatChanged();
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
    public void setWaitNumState(String waitCount, int isExit, String waitLocation) {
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
        if (TextUtils.isEmpty(roomAndUserId)) return null;
        View view = null;
        int pos = -1;
        String userId = null;
        for (int i = 0; i < mMicData.size(); i++) {
            if (roomAndUserId.startsWith(mRoomId + "_" + mMicData.get(i).getSeat().getUser_id()) || roomAndUserId.equals(mMicData.get(i).getSeat().getUser_id())) {
                if (mRecyclerMic.findViewHolderForAdapterPosition(i) == null) {
                    break;
                }
                view = ((HnRoomMicSeatPattedAdapter.ViewHolder) mRecyclerMic.findViewHolderForAdapterPosition(i)).mRlHead;
                pos = i;
                userId = mMicData.get(i).getSeat().getUser_id();
                break;
            }
        }
        if (view == null || -1 == pos || TextUtils.isEmpty(userId) || "0".equals(userId))
            return null;

        return new HnRecomRoomViewEvent(view, userId, isLeftMicSeat(pos));
    }

    @Override
    public void setBlindStep(int step) {
        super.setBlindStep(step);
        mRoomBean.setRoom_step(String.valueOf(step));
        if(step==0){
            mHeartValueMap.clear();
        }
        if (getActivity() == null || mTvPattedHeart1 == null) return;
        if (step == 0) {

            mMicAdapter.setShowHeart(mRoomBean.getRoom_heart_stat_open_flg());
        } else {
            mMicAdapter.setShowHeart("N");
        }
        mMicAdapter.setStep(String.valueOf(step));
        changeCenterHeartNumber();

    }

    @Override
    public void pattedChangeMicSeat(List<TtEnterRoomMessageModel.DBean.RoomSeatBean> seats, HnRoomPattedValueBean valueBeans) {
        super.pattedChangeMicSeat(seats,valueBeans);

        if (valueBeans != null &&valueBeans.getIntimacy_info() != null && !valueBeans.getIntimacy_info().isEmpty()) {
            for (HnRoomPattedValueBean.IntimacyInfoBean bean : valueBeans.getIntimacy_info()) {
                mHeartValueMap.put(bean.getUser_id(),bean.getIntimacy());
            }
        }

        Map<String, TtEnterRoomMessageModel.DBean.RoomSeatBean> map = new HashMap<>();
        for (TtEnterRoomMessageModel.DBean.RoomSeatBean bean : seats) {
            for (HnMicSeatVacancy seat : mMicData) {
                if (bean.getUser_id().equals(seat.getSeat().getUser_id())) {
                    seat.getSeat().setRoom_seat_number(bean.getRoom_seat_number());
                    map.put(bean.getRoom_seat_number(), seat.getSeat());
                }
            }
        }

        List<HnMicSeatVacancy> data = new ArrayList<>();
        for (int i = 0; i < mMicData.size(); i++) {
            if (map.containsKey(String.valueOf(i + 1))) {
                data.add(new HnMicSeatVacancy(map.get(String.valueOf(i + 1))));
            } else {
                if(mMicData.get(i).getSeat().haveUser()){
                    HnMicSeatVacancy hnMicSeatVacancy = new HnMicSeatVacancy();
                    hnMicSeatVacancy.getSeat().setRoom_seat_number(String.valueOf(i + 1));
                    data.add(hnMicSeatVacancy);
                }else {
                    data.add(mMicData.get(i));
                }

            }

        }

//        String room_seat_voice_flg = mMicData.get(newSeat - 1).getSeat().getRoom_seat_voice_flg();
//
//        int time = mMicData.get(newSeat - 1).getSeat().getRoom_seat_count_down_duration();
//
//        String heartValue = mMicData.get(newSeat - 1).getSeat().getRoom_seat_heart_value();
        for (HnMicSeatVacancy v:mMicData) {
            for (HnMicSeatVacancy newV:data) {
                if(v.getUserId().equals(newV.getUserId())&&v.getSeat().haveUser()&&newV.getSeat().haveUser()){
                    newV.getSeat().setRoom_seat_voice_flg(v.getSeat().getRoom_seat_voice_flg());
                    newV.getSeat().setRoom_seat_count_down_duration(v.getSeat().getRoom_seat_count_down_duration());
                    newV.getSeat().setRoom_seat_heart_value(v.getSeat().getRoom_seat_heart_value());
                }
            }
        }
        mMicData.clear();
        mMicData.addAll(data);
        notifyDataSeatChanged();
        data.clear();
        data = null;
        changeCenterHeartNumber();

    }
}
