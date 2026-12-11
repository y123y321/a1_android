package com.yuyin.live.room.fragment.micseat;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnNumberUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.ViewColor;
import com.hn.library.writelog.HnWriteLogSDCard;
import com.reslibrarytwo.event.HnRecomRoomViewEvent;
import com.yuyin.live.R;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.room.activity.HnRoomOnlineUserActivity;
import com.yuyin.live.room.adapter.seat.HnRoomMicSeatNormalAdapter;
import com.yuyin.live.room.dialog.mic.HnRoomMicOperateDialog;
import com.yuyin.live.room.dialog.mic.HnRoomMicRankAdminDialog;
import com.yuyin.live.room.dialog.mic.HnRoomMicRankUserDialog;
import com.yuyin.live.room.dialog.mic.HnRoomMicTimerDialog;
import com.yuyin.live.room.entity.HnMicSeatLocationEntity;
import com.yuyin.live.room.entity.HnMicSeatVacancy;
import com.yuyin.live.room.entity.HnRoomImGiftMsgEntity;
import com.yuyin.live.room.entity.HnRoomImMsgEntity;
import com.yuyin.live.room.fragment.HnRoomFragment;
import com.yuyin.live.room.model.BidingSet;
import com.yuyin.live.room.model.HnRoomPattedValueBean;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import butterknife.BindView;

public class HnBidingSeatFragment extends HnBaseMicSeatFragment {

    @BindView(R.id.relationTv)
    TextView relationTv;
    @BindView(R.id.daysTv)
    TextView daysTv;
    @BindView(R.id.priceTv)
    TextView priceTv;

    private List<HnMicSeatVacancy> mMicData = new ArrayList<>();
    private List<HnMicSeatLocationEntity> mMicLocationData = new ArrayList<>();
    private HnRoomMicSeatNormalAdapter mMicAdapter;
    /**
     * 房间信息
     */
    private TtEnterRoomMessageModel.DBean mRoomBean;
    private String mRoomId;
    private int mStatusBarHeight = 0;
    private HashMap<String, String> mHeartValueMap = new HashMap<>();
    private List<SeatView> seatViewList = new ArrayList<>();
    private boolean isShowHeart = true;

    public static HnBidingSeatFragment newInstance(String roomId, TtEnterRoomMessageModel.DBean bean, boolean mIsJoin) {
        Bundle bundle = new Bundle();
        HnBidingSeatFragment fragment = new HnBidingSeatFragment();
        bundle.putString("roomId", roomId);
        bundle.putParcelable("bean", bean);
        bundle.putBoolean("join", mIsJoin);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public int getContentViewId() {
        for (int i = 0; i < 7; i++) {
            mMicLocationData.add(new HnMicSeatLocationEntity());
        }
        return R.layout.fragment_biding_seat;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        seatViewList.clear();
        if (mMicAdapter != null) {
            mMicAdapter.cancelAllTimers();
            mMicAdapter = null;
        }
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mRoomId = getArguments().getString("roomId");
        mRoomBean = getArguments().getParcelable("bean");
        isShowHeart = "Y".equals(mRoomBean.getRoom_heart_stat_open_flg());
        if (mActivity != null) {
            mStatusBarHeight = ViewColor.getStatusBarHeight(mActivity) + HnDimenUtil.dp2px(mActivity, 44.0f);
        }

        seatViewList.clear();
        seatViewList.add(mRootView.findViewById(R.id.seat1));
        seatViewList.add(mRootView.findViewById(R.id.seat2));
        seatViewList.add(mRootView.findViewById(R.id.seat3));
        seatViewList.add(mRootView.findViewById(R.id.seat4));
        seatViewList.add(mRootView.findViewById(R.id.seat5));
        seatViewList.add(mRootView.findViewById(R.id.seat6));
        seatViewList.add(mRootView.findViewById(R.id.seat7));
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

        mMicAdapter = new HnRoomMicSeatNormalAdapter(mMicData, mActivity, mRoomBean.getRoom_category());

        HnRoomPattedValueBean roomIntimacys = mRoomBean.getRoom_intimacys();
        if (roomIntimacys != null) {
            List<HnRoomPattedValueBean.IntimacyInfoBean> intimacyInfo = roomIntimacys.getIntimacy_info();
            if (intimacyInfo != null && !intimacyInfo.isEmpty()) {
                for (HnRoomPattedValueBean.IntimacyInfoBean bean : intimacyInfo) {
                    mHeartValueMap.put(bean.getUser_id(), bean.getIntimacy());
                }
            }
        }
        updateViews();

        setBlindStep(Integer.parseInt(mRoomBean.getRoom_step()));
        BidingSet bidingSet = mRoomBean.getBiding_set();
        if (bidingSet == null) {
            updateBoardView(null, null, null);
        } else {
            updateBoardView(bidingSet.getIntimacy_category_name(), bidingSet.getIntimacy_days(), bidingSet.getBiding_price());
        }
        getItemLocation();
    }

    private void updateBoardView(String relation, String days, String price) {
        if (TextUtils.isEmpty(relation)) {
            relationTv.setText("未设置");
        } else {
            relationTv.setText(relation);
        }
        if (TextUtils.isEmpty(days)) {
            daysTv.setText("未设置");
        } else {
            daysTv.setText(days + "天");
        }
        if (TextUtils.isEmpty(price)) {
            priceTv.setText("未设置");
            priceTv.setCompoundDrawables(null, null, null, null);
        } else {
            priceTv.setText(price);
            Drawable drawable = ContextCompat.getDrawable(getContext(), R.drawable.icon_coin_48);
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            priceTv.setCompoundDrawables(drawable, null, null, null);
        }
    }

    private void updateViews() {
        for (int i = 0; i < seatViewList.size(); i++) {
            if (mMicData.size() > i) {
                seatViewList.get(i).setVisibility(ViewGroup.VISIBLE);
                updateView(i);
            } else {
                seatViewList.get(i).setVisibility(ViewGroup.INVISIBLE);
            }
        }
    }

    private void updateView(int i) {
        if (i >= seatViewList.size()) return;
        HnMicSeatVacancy vacancy = mMicData.get(i);
        String heartValue = null;
        //拍卖位不显示心动值，其他人倒计时的时候显示心动值
        if (i != 6 && "2".equals(mRoomBean.getRoom_step())) {
            TtEnterRoomMessageModel.DBean.RoomSeatBean seat = vacancy.getSeat();
            if (seat != null) {
                String userId = seat.getUser_id();
                if (userId != null && !userId.isEmpty() && !userId.equals("0")) {
                    heartValue = mHeartValueMap.get(userId);
                }
            }
            if (heartValue == null) heartValue = "0";
        }
        seatViewList.get(i).setData(vacancy, i, isShowHeart, heartValue, mMicAdapter);
        seatViewList.get(i).setHeadClickListener(v -> {
            micAdapterItemClick(vacancy, i);
        });
        if (i == 6) {
            updateTotalValues();
        }
    }

    private void updateTotalValues(){
        if (6 >= seatViewList.size()) return;
        if ("2".equals(mRoomBean.getRoom_step())) {
//            int total = 0;
//            for (String value : mHeartValueMap.values()) {
//                total += HnNumberUtil.tryParse(value);
//            }
//            seatViewList.get(6).setTotal(total + "");
            BidingSet bidingSet = mRoomBean.getBiding_set();
            int total = 0;
            if (bidingSet != null) {
                total = bidingSet.getIntimacy_total();
            }
            seatViewList.get(6).setTotal(total + "");
        } else {
            seatViewList.get(6).setTotal(null);
        }
    }

    private void getItemLocation() {
        mRootView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {

            @Override
            public void onGlobalLayout() {
                if (getActivity() == null) return;
                mRootView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                for (int i = 0; i < seatViewList.size(); i++) {
                    SeatView seatView = seatViewList.get(i);
                    if (seatView.getVisibility() == View.VISIBLE) {
                        int[] arr = seatView.getHeadLocation();
                        mMicLocationData.set(i, new HnMicSeatLocationEntity(arr[0], arr[1] - mStatusBarHeight));
                    }
                }
            }
        });
    }

    /**
     * 麦位点击
     */
    private synchronized void micAdapterItemClick(HnMicSeatVacancy vacancy, int position) {
        if (vacancy == null || vacancy.getSeat() == null || "0".equals(vacancy.getSeat().getUser_id())) {
            /**
             * 该位置无人
             */
            if (-1 == roomGetMineMicPosition()) {//不在麦上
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
                    if (position != 6) {
                        HnToastUtils.showToastShort("该房间当前阶段不允许上麦");
                        return;
                    }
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
            } else if (0 == roomGetMineMicPosition()) {//我是主持
                HnRoomMicOperateDialog.newInstance(vacancy.getSeat().getRoom_seat_open_flg(), mRoomBean.getRoom_heart_stat_open_flg(), vacancy.getSeat().getRoom_seat_count_down_duration(), position==6).setOnItemClickListener(new HnRoomMicOperateDialog.OnItemClickListener() {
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
                            mSeatController.onChangeMicSeatNumber(roomGetMineMicPosition(), position + 1);

                    }
                }
            }
        } else if (HnUserControl.getInstance().isMe(vacancy.getSeat().getUser_id())) {
            /**
             * 该位置上的人是本人
             */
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

        HnRoomPattedValueBean roomIntimacys = mRoomBean.getRoom_intimacys();
        if (roomIntimacys != null) {
            List<HnRoomPattedValueBean.IntimacyInfoBean> intimacyInfo = roomIntimacys.getIntimacy_info();
            if (intimacyInfo != null && !intimacyInfo.isEmpty()) {
                for (HnRoomPattedValueBean.IntimacyInfoBean bean : intimacyInfo) {
                    mHeartValueMap.put(bean.getUser_id(), bean.getIntimacy());
                }
            }
        }

        if (mMicAdapter != null) updateViews();
    }

    @Override
    public void notifyChangedMicSeat(List<HnMicSeatVacancy> micData, int pos) {
        if (pos != -1) {
            mMicData.set(pos, micData.get(pos));
            if (mMicAdapter != null) updateView(pos);
        } else {
            mMicData.clear();
            mMicData.addAll(micData);
            if (mMicAdapter != null) updateViews();
        }
    }

    /**
     * 上下麦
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

            if (mMicAdapter != null) updateView(pos);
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
                }
                if (mMicAdapter != null) updateViews();
                mHeartValueMap.clear();
            } else {
                HnMicSeatVacancy vacancy = mMicData.get(pos);
                vacancy.getSeat().setUser_id("0");
                vacancy.getSeat().setUser_avatar("");
                vacancy.getSeat().setUser_nickname("");
                vacancy.getSeat().setUser_avatar_frame("0");
                vacancy.getSeat().setUser_frame_source(null);
                vacancy.getSeat().setUser_sound_wave_source("");
                vacancy.getSeat().setUser_gender("");
                vacancy.getSeat().setUser_avatar_frame_svga(null);

                if (vacancy.getAnimator() != null) vacancy.getAnimator().forceStop();
                if (mMicAdapter != null) updateView(pos);
            }

            return null;
        }
    }

    /**
     * 用户自由麦修改座位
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

        updateView(oldSeat - 1);
        updateView(newSeat - 1);
    }


    @Override
    public void roomChangeRoomMessage(TtEnterRoomMessageModel.DBean roomChangeBean) {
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
        if (mMicAdapter != null) updateView(pos);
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
        if (mMicAdapter != null) updateView(pos);
    }

    @Override
    public void roomMicSeatEmoticon(HnRoomImMsgEntity entity, int pos) {
        if (pos < 0 || pos >= mMicData.size() || mMicData.get(pos).getSeat() == null) return;
        mMicData.get(pos).getSeat().getEmojiEmojiIds().add(entity.getData().getEmoticon_id());
        if (mMicAdapter != null) updateView(pos);
    }

    @Override
    public void roomMicSeatMagical(String url, int pos) {
        if (pos < 0 || pos >= mMicData.size() || mMicData.get(pos).getSeat() == null) return;
        mMicData.get(pos).getSeat().getMagicalUrls().add(url);
        if (mMicAdapter != null) updateView(pos);
    }

    @Override
    public void roomMicSeatLock(int pos, String flg) {
        if (pos < 0 || pos >= mMicData.size()) return;
        mMicData.get(pos).getSeat().setRoom_seat_open_flg(flg);
        if (mMicAdapter != null) updateView(pos);
    }

    @Override
    public void setShowHeart(String showHeart) {
        isShowHeart = "Y".equals(showHeart);
        if (mMicAdapter != null) updateViews();
    }

    @Override
    public void roomMicSeatHeartCoin(HnRoomImMsgEntity entity, int pos, String coin) {
        if (pos == -1 && entity != null) {
            for (TtEnterRoomMessageModel.DBean.RoomSeatBean roomSeatBean : entity.getData().getRoom_seat()) {
                int seat = Integer.parseInt(roomSeatBean.getRoom_seat_number());
                if (seat > 0 && (seat - 1) < mMicData.size()) {
                    mMicData.get(seat - 1).getSeat().setRoom_seat_heart_value(roomSeatBean.getRoom_seat_heart_value());
                }
            }
            if (mMicAdapter != null) updateViews();
        } else {
            if (pos < 0 || pos >= mMicData.size()) return;
            mMicData.get(pos).getSeat().setRoom_seat_heart_value(coin);
            if (mMicAdapter != null) updateView(pos);
        }
    }

    @Override
    public void roomMicSeatHeartCoinGift(HnRoomImGiftMsgEntity.DataBean entity, int pos, String coin) {
        if (pos == -1 && entity != null) {
            for (HnRoomImGiftMsgEntity.DataBean.RoomSeatBean roomSeatBean : entity.getRoom_seat()) {
                int seat = Integer.parseInt(roomSeatBean.getRoom_seat_number());
                if (seat > 0 && (seat - 1) < mMicData.size()) {
                    mMicData.get(seat - 1).getSeat().setRoom_seat_heart_value(roomSeatBean.getRoom_seat_heart_value());

                    HnRoomPattedValueBean roomIntimacys = entity.getRoom_intimacys();
                    if (roomIntimacys != null) {
                        List<HnRoomPattedValueBean.IntimacyInfoBean> intimacyInfo = roomIntimacys.getIntimacy_info();
                        if (intimacyInfo != null && !intimacyInfo.isEmpty()) {
                            mRoomBean.setRoom_intimacys(roomIntimacys);
                            for (HnRoomPattedValueBean.IntimacyInfoBean bean : intimacyInfo) {
                                mHeartValueMap.put(bean.getUser_id(), bean.getIntimacy());
                            }
                        }
                    }
                }
            }
            if (mMicAdapter != null) updateViews();
        } else {
            if (pos < 0 || pos >= mMicData.size()) return;
            mMicData.get(pos).getSeat().setRoom_seat_heart_value(coin);
            if (mMicAdapter != null) updateView(pos);
        }
    }

    @Override
    public void roomMicSearCountDown(int time, int pos) {
        if (pos < 0 || pos >= mMicData.size()) return;
        mMicData.get(pos).getSeat().setRoom_seat_count_down_duration(time);
        if (mMicAdapter != null) updateView(pos);
    }

    @Override
    public void startAnimations(int pos) {
        if (pos < 0 || pos >= mMicData.size()) return;
        mMicData.get(pos).startAnimation();
    }

    @Override
    public void forceStopAllAnimations() {
        if (mMicAdapter != null) {
            try {
                Iterator localIterator = this.mMicData.iterator();
                while (true) {
                    if (!localIterator.hasNext())
                        return;
                    if (((HnMicSeatVacancy) localIterator.next()).getAnimator() != null) {
                        ((HnMicSeatVacancy) localIterator.next()).getAnimator().forceStop();
                    }
                }
            } catch (Exception e) {
            }
        }
    }

    @Override
    public void openHeadSvga(boolean open) {
    }

    @Override
    public void cancelAllTimers() {
        if (mMicAdapter != null) mMicAdapter.cancelAllTimers();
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
                view = seatViewList.get(i).getHeadView();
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
        //0等待开启  1设置关系中  2进行阶段
        if (step == 0) {
            mHeartValueMap.clear();
        }
        if (step == 2) {
            isShowHeart = false;
        } else {
            isShowHeart = "Y".equals(mRoomBean.getRoom_heart_stat_open_flg());
        }
        if (getActivity() == null || mMicAdapter == null) return;
        updateViews();
    }

    @Override
    public void setCustomData(Object obj) {
        if (getActivity() == null) return;
        if (obj == null) {
            updateBoardView(null, null, null);
            return;
        }
        BidingSet bidingSet = (BidingSet) obj;
        updateBoardView(bidingSet.getIntimacy_category_name(), bidingSet.getIntimacy_days(), bidingSet.getBiding_price());
    }
}
