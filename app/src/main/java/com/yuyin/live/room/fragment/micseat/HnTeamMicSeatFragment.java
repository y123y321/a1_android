package com.yuyin.live.room.fragment.micseat;

import android.graphics.Typeface;
import android.os.Bundle;
import android.os.CountDownTimer;

import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;

import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.recycler.HnGridLayoutManager;
import com.hn.library.utils.HnDateUtils;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.recycler.HnMeaRecyclerView;
import com.hn.library.recycler.HnSpacesGridDecoration;
import com.hn.library.utils.ViewColor;
import com.reslibrarytwo.event.HnRecomRoomViewEvent;
import com.yuyin.live.R;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;
import com.yuyin.live.biz.HnRoomBlindBiz;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.room.activity.HnRoomOnlineUserActivity;
import com.yuyin.live.room.adapter.seat.HnRoomMicSeatTeamAdapter;
import com.yuyin.live.room.dialog.HnRoomBlindAndTeamHintDialog;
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
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;

/**
 * 相亲房
 */

public class HnTeamMicSeatFragment extends HnBaseMicSeatFragment implements BaseRequestStateListener {
    public static final int STEP_ONE = 0, STEP_TWO = 1, STEP_THREE = 2; //第一步  第二步  第三步

    public final int TIME_PK = 15 * 60 * 1000, TIME_PUNISHMENT = 3 * 60 * 1000;
    private int time_pk =  0;

    @BindView(R.id.mRecyclerLeft)
    HnMeaRecyclerView mRecyclerLeft;
    @BindView(R.id.mRecyclerRight)
    HnMeaRecyclerView mRecyclerRight;
    @BindView(R.id.mTvHostWaitNum)
    TextView mTvHostWaitNum;
    @BindView(R.id.mTvUserJoin)
    TextView mTvUserJoin;


    @BindView(R.id.mTvLeftName)
    TextView mTvLeftName;
    @BindView(R.id.mTvLeftPowerNum)
    TextView mTvLeftPowerNum;
    @BindView(R.id.mTvCenterButton)
    TextView mTvCenterButton;
    @BindView(R.id.mTvRightName)
    TextView mTvRightName;
    @BindView(R.id.mTvRightPowerNum)
    TextView mTvRightPowerNum;
    @BindView(R.id.mTvRestartHint)
    TextView mTvRestartHint;

    private List<HnMicSeatVacancy> mMicLeftData = new ArrayList<>();
    private List<HnMicSeatVacancy> mMicRightData = new ArrayList<>();
    private List<HnMicSeatLocationEntity> mMicLocationData = new ArrayList<>();
    private HnRoomMicSeatTeamAdapter mMicLeftAdapter, mMicRightAdapter;
    /**
     * 房间信息
     */
    private TtEnterRoomMessageModel.DBean mRoomBean;
    private String mRoomId;
    /**
     * 第几步
     */
    private int mTeamStepNum = 0;
    private int mRedValues = 0, mBlueValues = 0;

    private HnRoomBlindBiz mRoomBlindBiz;

    private CountDownTimer mCountDownTimer;
    private int mStatusBarHeight = 0;

    public static HnTeamMicSeatFragment newInstance(String roomId, TtEnterRoomMessageModel.DBean bean, boolean mIsJoin) {
        Bundle bundle = new Bundle();
        HnTeamMicSeatFragment fragment = new HnTeamMicSeatFragment();
        bundle.putString("roomId", roomId);
        bundle.putParcelable("bean", bean);
        bundle.putBoolean("join", mIsJoin);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public int getContentViewId() {
        for (int i = 0; i < 8; i++) {
            mMicLocationData.add(new HnMicSeatLocationEntity());
        }
        return R.layout.fragment_team_mic_seat;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mRoomId = getArguments().getString("roomId");
        mRoomBean =  getArguments().getParcelable("bean");
        if (mRoomBean != null && mRoomBean.getRoom_team_battles_value() != null) {
            mRedValues = mRoomBean.getRoom_team_battles_value().getRed_value();
            mBlueValues = mRoomBean.getRoom_team_battles_value().getBlue_value();
            time_pk = mRoomBean.getTeam_battles_duration() * 1000;
        }

        mRoomBlindBiz = new HnRoomBlindBiz(mActivity);
        mRoomBlindBiz.setListener(this);
        mTeamStepNum = Integer.parseInt(mRoomBean.getRoom_step());

        setStepState(mTeamStepNum, true, null);
        mRecyclerLeft.setLayoutManager(new HnGridLayoutManager(mActivity, 2));
        mRecyclerLeft.addItemDecoration(new HnSpacesGridDecoration(2, false, 4));
        mRecyclerLeft.setHasFixedSize(true);

        mRecyclerRight.setLayoutManager(new HnGridLayoutManager(mActivity, 2));
        mRecyclerRight.addItemDecoration(new HnSpacesGridDecoration(2, false, 4));
        mRecyclerRight.setHasFixedSize(true);

        mTvRightPowerNum.setTypeface(Typeface.createFromAsset(mActivity.getAssets(), "fonts/DIN_Alternate_Bold.ttf"));
        mTvLeftPowerNum.setTypeface(Typeface.createFromAsset(mActivity.getAssets(), "fonts/DIN_Alternate_Bold.ttf"));

        if (mActivity != null) {
            mStatusBarHeight = ViewColor.getStatusBarHeight(mActivity) + HnDimenUtil.dp2px(mActivity, 44.0f);
        }
    }

    @Override
    protected void initData() {
        if (mRoomBean.getRoom_seat() != null) {

            mMicLeftData.clear();
            mMicRightData.clear();
            for (int i = 0; i < mRoomBean.getRoom_seat().size(); i++) {
                if (!"0".equals(mRoomBean.getRoom_seat().get(i).getRoom_seat_number())) {
                    if (isLeftMicSeat(Integer.parseInt(mRoomBean.getRoom_seat().get(i).getRoom_seat_number()) - 1)) {
                        mMicLeftData.add(new HnMicSeatVacancy(mRoomBean.getRoom_seat().get(i)));
                    } else {
                        mMicRightData.add(new HnMicSeatVacancy(mRoomBean.getRoom_seat().get(i)));
                    }
                }
            }
        }

        mMicLeftAdapter = new HnRoomMicSeatTeamAdapter(mMicLeftData, mActivity, true);
        mMicLeftAdapter.setShowHeart(mRoomBean.getRoom_heart_stat_open_flg());
        mRecyclerLeft.setAdapter(mMicLeftAdapter);
        mMicLeftAdapter.setOnItemClickListener((position, vacancy) -> {
            if (!showCanClickTouch()) return;
            micAdapterItemClick(vacancy, position, true);
        });


        mMicRightAdapter = new HnRoomMicSeatTeamAdapter(mMicRightData, mActivity, false);
        mMicRightAdapter.setShowHeart(mRoomBean.getRoom_heart_stat_open_flg());
        mRecyclerRight.setAdapter(mMicRightAdapter);
        mMicRightAdapter.setOnItemClickListener((position, vacancy) -> {
            if (!showCanClickTouch()) return;
            micAdapterItemClick(vacancy, position, false);
        });

        getRecyclerItemLocation();
        setWaitButton();

    }

    /**
     * 设置等待为状态
     */
    private synchronized void setWaitButton() {
        if (mRoomBean == null) return;
        if (getMineSeatPosition() == 0) {
            mTvHostWaitNum.setVisibility(View.VISIBLE);
            mTvHostWaitNum.setText(String.format(HnUiUtils.getString(R.string.blind_wait_join_num), mRoomBean.getNew_room_seat_wait_count().getNormalWaitNum()));
            mTvUserJoin.setVisibility(View.GONE);
        } else if (getMineSeatPosition() >= 1 && getMineSeatPosition() <= 8) {
            mTvHostWaitNum.setVisibility(View.GONE);
            mTvUserJoin.setVisibility(View.VISIBLE);
            mTvUserJoin.setText(R.string.blind_join_in_micseat);
            mTvUserJoin.setBackgroundResource(R.drawable.shape_white_t80_max);
        } else if (mRoomBean.getWait_flg()) {
            mTvHostWaitNum.setVisibility(View.GONE);
            mTvUserJoin.setVisibility(View.VISIBLE);
            mTvUserJoin.setText(R.string.blind_join_in_micseat);
            mTvUserJoin.setBackgroundResource(R.drawable.shape_white_t80_max);
        } else {
            mTvHostWaitNum.setVisibility(View.GONE);
            mTvUserJoin.setVisibility(View.VISIBLE);
            mTvUserJoin.setText(R.string.blind_i_want_to_attend);
            mTvUserJoin.setBackgroundResource(R.drawable.shape_gradient_blind_join_max);
        }
    }

    /**
     * 设置adapter  item的位置
     */
    private void getRecyclerItemLocation() {
        if (mRecyclerLeft != null)
            mRecyclerLeft.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                @Override
                public void onGlobalLayout() {
                    if(getActivity()==null)return;
                    if (mRecyclerLeft!=null&&mRecyclerLeft.getMeasuredHeight() > 10) {
                        for (int i = 0; i < mMicLeftAdapter.getItemCount(); i++) {
                            RecyclerView.ViewHolder holder = mRecyclerLeft.findViewHolderForAdapterPosition(i);
                            if (holder != null && holder instanceof HnRoomMicSeatTeamAdapter.ViewHolder) {
                                HnRoomMicSeatTeamAdapter.ViewHolder viewHolder = (HnRoomMicSeatTeamAdapter.ViewHolder) holder;
                                int[] location = new int[2];
                                viewHolder.mIvHead.getLocationOnScreen(location);
                                if (i == 2) {
                                    mMicLocationData.set(4, new HnMicSeatLocationEntity(location[0], location[1] - mStatusBarHeight));
                                } else if (i == 3) {
                                    mMicLocationData.set(5, new HnMicSeatLocationEntity(location[0], location[1] - mStatusBarHeight));
                                } else {
                                    mMicLocationData.set(i, new HnMicSeatLocationEntity(location[0], location[1] - mStatusBarHeight));
                                }

                            }
                        }
                        mRecyclerLeft.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    }
                }
            });

        if (mRecyclerRight != null)
            mRecyclerRight.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                @Override
                public void onGlobalLayout() {
                    if(getActivity()==null)return;
                    if (mRecyclerRight!=null&&mRecyclerRight.getMeasuredHeight() > 10) {
                        for (int i = 0; i < mMicRightAdapter.getItemCount(); i++) {
                            RecyclerView.ViewHolder holder = mRecyclerRight.findViewHolderForAdapterPosition(i);
                            if (holder != null && holder instanceof HnRoomMicSeatTeamAdapter.ViewHolder) {
                                HnRoomMicSeatTeamAdapter.ViewHolder viewHolder = (HnRoomMicSeatTeamAdapter.ViewHolder) holder;
                                int[] location = new int[2];
                                viewHolder.mIvHead.getLocationOnScreen(location);
                                if (i == 0) {
                                    mMicLocationData.set(2, new HnMicSeatLocationEntity(location[0], location[1] - mStatusBarHeight));
                                } else if (i == 1) {
                                    mMicLocationData.set(3, new HnMicSeatLocationEntity(location[0], location[1] - mStatusBarHeight));
                                } else if (i == 2) {
                                    mMicLocationData.set(6, new HnMicSeatLocationEntity(location[0], location[1] - mStatusBarHeight));
                                } else if (i == 3) {
                                    mMicLocationData.set(7, new HnMicSeatLocationEntity(location[0], location[1] - mStatusBarHeight));
                                }
                            }
                        }
                        mRecyclerLeft.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    }
                }
            });
    }

    @Override
    public void openHeadSvga(boolean open) {
//        notifyDataSeatChanged();
    }

    /**
     * 麦位点击
     *
     * @param vacancy
     * @param position
     */
    private void micAdapterItemClick(HnMicSeatVacancy vacancy, int position, boolean isLeft) {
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
                    if (mSeatController != null)
                        mSeatController.onGotoMicSeat(getToMicSeat(isLeft, position) + 1 + "");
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
                        CommDialog.newInstance(mActivity).setClickListen(new CommDialog.TwoSelDialog() {
                            @Override
                            public void leftClick() {
                            }

                            @Override
                            public void rightClick() {
                                if (mSeatController != null)
                                    mSeatController.onGotoMicSeat(getToMicSeat(isLeft, position) + 1 + "");
                            }
                        })
                                .setContent("是否确定要上麦?").showDialog();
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
                                                    mSeatController.onSetRoomMicLock(getToMicSeat(isLeft, position) + 1 + "", "Y");
                                            }
                                        })
                                                .setContent(HnUiUtils.getString(R.string.sure_open_this_mic_lock))
                                                .showDialog();

                                    } else {
                                        if (mSeatController != null)
                                            mSeatController.onSetRoomMicLock(getToMicSeat(isLeft, position) + 1 + "", "N");
                                    }


                                } else {
                                    if (TtRoomConstans.ROOM_MODEL_FREE.equals(mRoomBean.getRoom_live_model())) {
                                        /**
                                         * 自由模式邀请用户上麦
                                         */
                                        HnRoomOnlineUserActivity.luncher(mActivity, mRoomId, mRoomBean, getToMicSeat(isLeft, position) + 1);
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
                            mSeatController.onChangeMicSeatNumber(getMineSeatPosition(), getToMicSeat(isLeft, position) + 1);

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
                    if (mSeatController != null)
                        mSeatController.onLeveaMicSeat(getToMicSeat(isLeft, position) + 1);

                }
            })
                    .setContent(HnUiUtils.getString(R.string.if_you_sure_leave_seat))
                    .showDialog();*/
            if (mSeatController != null)
                mSeatController.onShowUserMessageDialig(vacancy.getSeat().getUser_id(), false);
        } else {
            /**
             * 该位置上的人是他人
             */
            if (mSeatController != null)
                mSeatController.onShowUserMessageDialig(vacancy.getSeat().getUser_id(), false);

        }
    }


    @Override
    public void seatMicSeatDate(List<HnMicSeatVacancy> micData) {

        mMicLeftData.clear();
        mMicRightData.clear();
        for (int i = 0; i < micData.size(); i++) {
            if (i == 0 || i == 1 || i == 4 || i == 5) {
                mMicLeftData.add(micData.get(i));
            } else {
                mMicRightData.add(micData.get(i));
            }
        }
        notifyDataSeatChanged();
    }

    private void notifyDataSeatChanged(){
        if (mMicLeftAdapter != null) {
            mMicLeftAdapter.notifyItemRangeChanged(0,mMicLeftAdapter.getItemCount());
        }
        if (mMicRightAdapter != null) {
            mMicRightAdapter.notifyItemRangeChanged(0,mMicRightAdapter.getItemCount());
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
            if (isLeftMicSeat(pos)) {
                mMicLeftData.set(leftOrRightMicSeatPos(pos), micData.get(pos));
                if (mMicLeftAdapter != null)
                    mMicLeftAdapter.notifyItemChanged(leftOrRightMicSeatPos(pos));
            } else {
                mMicRightData.set(leftOrRightMicSeatPos(pos), micData.get(pos));
                if (mMicRightAdapter != null)
                    mMicRightAdapter.notifyItemChanged(leftOrRightMicSeatPos(pos));
            }
        } else {

            mMicLeftData.clear();
            mMicRightData.clear();
            for (int i = 0; i < micData.size(); i++) {
                if (i == 0 || i == 1 || i == 4 || i == 5) {
                    mMicLeftData.add(micData.get(i));
                } else {
                    mMicRightData.add(micData.get(i));
                }
            }
            notifyDataSeatChanged();
        }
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
     * 上下麦
     *
     * @param entity
     * @param pos
     * @param upMicSeat true上麦  false下麦
     */
    @Override
    public synchronized HnMicSeatVacancy roomMicSeatUpOrDown(HnRoomImMsgEntity entity, int pos, boolean upMicSeat) {
        setStepName();
        if (upMicSeat && pos >= 0) {
            HnMicSeatVacancy vacancy = null;
            if (isLeftMicSeat(Integer.parseInt(entity.getData().getSeat_number()) - 1)) {
                vacancy = mMicLeftData.get(leftOrRightMicSeatPos(Integer.parseInt(entity.getData().getSeat_number()) - 1));
            } else {
                vacancy = mMicRightData.get(leftOrRightMicSeatPos(Integer.parseInt(entity.getData().getSeat_number()) - 1));
            }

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
            if (isLeftMicSeat(pos)) {
                if (mMicLeftAdapter != null)
                    mMicLeftAdapter.notifyItemChanged(leftOrRightMicSeatPos(pos));
            } else {
                if (mMicRightAdapter != null)
                    mMicRightAdapter.notifyItemChanged(leftOrRightMicSeatPos(pos));
            }
            return vacancy;
        } else {
            if (pos == -1) {

                for (int i = 0; i < mMicLeftData.size(); i++) {
                    mMicLeftData.get(i).getSeat().setUser_avatar_frame("0");
                    mMicLeftData.get(i).getSeat().setUser_frame_source(null);
                    mMicLeftData.get(i).getSeat().setUser_avatar("");
                    mMicLeftData.get(i).getSeat().setUser_nickname("");
                    mMicLeftData.get(i).getSeat().setUser_id("0");
                    mMicLeftData.get(i).getSeat().setUser_gender("");
                    mMicLeftData.get(i).getSeat().setUser_sound_wave_source("");
                    mMicLeftData.get(i).getSeat().setUser_avatar_frame_svga(null);
                    if (mMicLeftData.get(i).getAnimator() != null)
                        mMicLeftData.get(i).getAnimator().forceStop();
                }
                for (int i = 0; i < mMicRightData.size(); i++) {
                    mMicRightData.get(i).getSeat().setUser_avatar_frame("0");
                    mMicRightData.get(i).getSeat().setUser_frame_source(null);
                    mMicRightData.get(i).getSeat().setUser_avatar_frame_svga(null);
                    mMicRightData.get(i).getSeat().setUser_avatar("");
                    mMicRightData.get(i).getSeat().setUser_nickname("");
                    mMicRightData.get(i).getSeat().setUser_id("0");
                    mMicRightData.get(i).getSeat().setUser_gender("");
                    mMicRightData.get(i).getSeat().setUser_sound_wave_source("");
                    if (mMicRightData.get(i).getAnimator() != null)
                        mMicRightData.get(i).getAnimator().forceStop();
                }
                notifyDataSeatChanged();
            } else {

                if (isLeftMicSeat(pos)) {
                    HnMicSeatVacancy vacancy = mMicLeftData.get(leftOrRightMicSeatPos(pos));
                    vacancy.getSeat().setUser_id("0");
                    vacancy.getSeat().setUser_avatar("");
                    vacancy.getSeat().setUser_nickname("");
                    vacancy.getSeat().setUser_avatar_frame("0");
                    vacancy.getSeat().setUser_frame_source(null);
                    vacancy.getSeat().setUser_avatar_frame_svga(null);
                    vacancy.getSeat().setUser_gender("");
                    if (vacancy.getAnimator() != null) vacancy.getAnimator().forceStop();
                    if (mMicLeftAdapter != null)
                        mMicLeftAdapter.notifyItemChanged(leftOrRightMicSeatPos(pos));
                } else {
                    HnMicSeatVacancy vacancy = mMicRightData.get(leftOrRightMicSeatPos(pos));
                    vacancy.getSeat().setUser_id("0");
                    vacancy.getSeat().setUser_avatar("");
                    vacancy.getSeat().setUser_nickname("");
                    vacancy.getSeat().setUser_avatar_frame("0");
                    vacancy.getSeat().setUser_frame_source(null);
                    vacancy.getSeat().setUser_avatar_frame_svga(null);
                    vacancy.getSeat().setUser_gender("");
                    if (vacancy.getAnimator() != null) vacancy.getAnimator().forceStop();
                    if (mMicRightAdapter != null)
                        mMicRightAdapter.notifyItemChanged(leftOrRightMicSeatPos(pos));
                }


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


    }

    @Override
    public void roomMicSeatVoiceChange(int pos, String flg, boolean isClick) {
        if (isLeftMicSeat(pos)) {
            if (pos < 0 || leftOrRightMicSeatPos(pos) >= mMicLeftData.size()) return;
            if (isClick) {
                mMicLeftData.get(leftOrRightMicSeatPos(pos)).getSeat().setMine_seat_voice_flg(flg);
            } else {
                mMicLeftData.get(leftOrRightMicSeatPos(pos)).getSeat().setRoom_seat_voice_flg(flg);
            }

            if (mMicLeftAdapter != null)
                mMicLeftAdapter.notifyItemChanged(leftOrRightMicSeatPos(pos));
        } else {
            if (pos < 0 || leftOrRightMicSeatPos(pos) >= mMicRightData.size()) return;
            if (isClick) {
                mMicRightData.get(leftOrRightMicSeatPos(pos)).getSeat().setMine_seat_voice_flg(flg);
            } else {
                mMicRightData.get(leftOrRightMicSeatPos(pos)).getSeat().setRoom_seat_voice_flg(flg);
            }

            if (mMicRightAdapter != null)
                mMicRightAdapter.notifyItemChanged(leftOrRightMicSeatPos(pos));
        }


    }

    @Override
    public void roomMicSeatUserMessageChange(HnRoomImMsgEntity entity, int pos, String singleFrame, String singleSpeak) {

        if (isLeftMicSeat(pos)) {
            if (pos < 0 || leftOrRightMicSeatPos(pos) >= mMicLeftData.size()) return;
            if (!TextUtils.isEmpty(singleFrame)) {
                mMicLeftData.get(leftOrRightMicSeatPos(pos)).getSeat().setUser_avatar_frame(HnUserControl.getInstance().getUserInfo().getUser_avatar_frame());
                mMicLeftData.get(leftOrRightMicSeatPos(pos)).getSeat().setUser_frame_source(HnUserControl.getInstance().getUserInfo().getUser_frame_source());
            } else if (!TextUtils.isEmpty(singleSpeak)) {
                mMicLeftData.get(leftOrRightMicSeatPos(pos)).getSeat().setUser_sound_wave_source(entity.getData().getFuser().getUser_sound_wave_source());
            }else if (mMicLeftData.get(leftOrRightMicSeatPos(pos)).getSeat().getUser_id().equals(entity.getData().getFuser().getUser_id())) {
                mMicLeftData.get(leftOrRightMicSeatPos(pos)).getSeat().setUser_avatar_frame(entity.getData().getFuser().getUser_avatar_frame());
                mMicLeftData.get(leftOrRightMicSeatPos(pos)).getSeat().setUser_frame_source(entity.getData().getFuser().getUser_frame_source());
                mMicLeftData.get(leftOrRightMicSeatPos(pos)).getSeat().setUser_sound_wave_source(entity.getData().getFuser().getUser_sound_wave_source());
                mMicLeftData.get(leftOrRightMicSeatPos(pos)).getSeat().setUser_avatar(entity.getData().getFuser().getUser_avatar());
                mMicLeftData.get(leftOrRightMicSeatPos(pos)).getSeat().setUser_nickname(entity.getData().getFuser().getUser_nickname());
                mMicLeftData.get(leftOrRightMicSeatPos(pos)).getSeat().setUser_colorful_nickname(entity.getData().getFuser().getUser_colorful_nickname());
                mMicLeftData.get(leftOrRightMicSeatPos(pos)).getSeat().setUser_avatar_frame_svga(entity.getData().getFuser().getUser_avatar_frame_svga());

            }
            if (mMicLeftAdapter != null)
                mMicLeftAdapter.notifyItemChanged(leftOrRightMicSeatPos(pos));
        } else {
            if (pos < 0 || leftOrRightMicSeatPos(pos) >= mMicRightData.size()) return;
            if (!TextUtils.isEmpty(singleFrame)) {
                mMicRightData.get(leftOrRightMicSeatPos(pos)).getSeat().setUser_avatar_frame(HnUserControl.getInstance().getUserInfo().getUser_avatar_frame());
                mMicRightData.get(leftOrRightMicSeatPos(pos)).getSeat().setUser_frame_source(HnUserControl.getInstance().getUserInfo().getUser_frame_source());
            } else if (!TextUtils.isEmpty(singleSpeak)) {
                mMicRightData.get(leftOrRightMicSeatPos(pos)).getSeat().setUser_sound_wave_source(entity.getData().getFuser().getUser_sound_wave_source());
            } else if (mMicRightData.get(leftOrRightMicSeatPos(pos)).getSeat().getUser_id().equals(entity.getData().getFuser().getUser_id())) {
                mMicRightData.get(leftOrRightMicSeatPos(pos)).getSeat().setUser_avatar_frame(entity.getData().getFuser().getUser_avatar_frame());
                mMicRightData.get(leftOrRightMicSeatPos(pos)).getSeat().setUser_frame_source(entity.getData().getFuser().getUser_frame_source());
                mMicRightData.get(leftOrRightMicSeatPos(pos)).getSeat().setUser_avatar_frame_svga(entity.getData().getFuser().getUser_avatar_frame_svga());
                mMicRightData.get(leftOrRightMicSeatPos(pos)).getSeat().setUser_sound_wave_source(entity.getData().getFuser().getUser_sound_wave_source());
                mMicRightData.get(leftOrRightMicSeatPos(pos)).getSeat().setUser_avatar(entity.getData().getFuser().getUser_avatar());
                mMicRightData.get(leftOrRightMicSeatPos(pos)).getSeat().setUser_nickname(entity.getData().getFuser().getUser_nickname());
                mMicRightData.get(leftOrRightMicSeatPos(pos)).getSeat().setUser_colorful_nickname(entity.getData().getFuser().getUser_colorful_nickname());

            }
            if (mMicRightAdapter != null)
                mMicRightAdapter.notifyItemChanged(leftOrRightMicSeatPos(pos));
        }


    }

    @Override
    public void roomMicSeatEmoticon(HnRoomImMsgEntity entity, int pos) {


        if (isLeftMicSeat(pos)) {
            if (pos < 0 || leftOrRightMicSeatPos(pos) >= mMicLeftData.size()) return;
            mMicLeftData.get(leftOrRightMicSeatPos(pos)).getSeat().getEmojiEmojiIds().add(entity.getData().getEmoticon_id());
            if (mMicLeftAdapter != null)
                mMicLeftAdapter.notifyItemChanged(leftOrRightMicSeatPos(pos));
        } else {
            if (pos < 0 || leftOrRightMicSeatPos(pos) >= mMicRightData.size()) return;
            mMicRightData.get(leftOrRightMicSeatPos(pos)).getSeat().getEmojiEmojiIds().add(entity.getData().getEmoticon_id());
            if (mMicRightAdapter != null)
                mMicRightAdapter.notifyItemChanged(leftOrRightMicSeatPos(pos));
        }
    }

    @Override
    public void roomMicSeatMagical(String url, int pos) {
        if (isLeftMicSeat(pos)) {
            if (pos < 0 || leftOrRightMicSeatPos(pos) >= mMicLeftData.size()|| mMicLeftData.get(leftOrRightMicSeatPos(pos)).getSeat()==null) return;
            mMicLeftData.get(leftOrRightMicSeatPos(pos)).getSeat().getMagicalUrls().add(url);
            if (mMicLeftAdapter != null)
                mMicLeftAdapter.notifyItemChanged(leftOrRightMicSeatPos(pos));
        } else {
            if (pos < 0 || leftOrRightMicSeatPos(pos) >= mMicRightData.size()||mMicRightData.get(leftOrRightMicSeatPos(pos)).getSeat()==null) return;
            mMicRightData.get(leftOrRightMicSeatPos(pos)).getSeat().getMagicalUrls().add(url);
            if (mMicRightAdapter != null)
                mMicRightAdapter.notifyItemChanged(leftOrRightMicSeatPos(pos));
        }
    }

    /**
     * 锁麦
     *
     * @param flg
     */
    @Override
    public void roomMicSeatLock(int pos, String flg) {

        if (isLeftMicSeat(pos)) {
            if (pos < 0 || leftOrRightMicSeatPos(pos) >= mMicLeftData.size()) return;
            mMicLeftData.get(leftOrRightMicSeatPos(pos)).getSeat().setRoom_seat_open_flg(flg);
            if (mMicLeftAdapter != null)
                mMicLeftAdapter.notifyItemChanged(leftOrRightMicSeatPos(pos));
        } else {
            if (pos < 0 || leftOrRightMicSeatPos(pos) >= mMicRightData.size()) return;
            mMicRightData.get(leftOrRightMicSeatPos(pos)).getSeat().setRoom_seat_open_flg(flg);
            if (mMicRightAdapter != null)
                mMicRightAdapter.notifyItemChanged(leftOrRightMicSeatPos(pos));
        }
    }

    /**
     * 是否显示心动值
     *
     * @param showHeart
     */
    @Override
    public void setShowHeart(String showHeart) {
        if (mMicLeftAdapter != null) {
            mMicLeftAdapter.setShowHeart(showHeart);
        }
        if (mMicRightAdapter != null) {
            mMicRightAdapter.setShowHeart(showHeart);
        }
        notifyDataSeatChanged();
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
                int seat = Integer.parseInt(roomSeatBean.getRoom_seat_number()) - 1;
                if (seat >= 0 && seat < 8) {
                    if (isLeftMicSeat(seat)) {
                        if (seat >= 0 && leftOrRightMicSeatPos(seat) < mMicLeftData.size()) {
                            mMicLeftData.get(leftOrRightMicSeatPos(seat)).getSeat().setRoom_seat_heart_value(roomSeatBean.getRoom_seat_heart_value());
                        }
                    } else {
                        if (seat >= 0 && leftOrRightMicSeatPos(seat) < mMicRightData.size()) {
                            mMicRightData.get(leftOrRightMicSeatPos(seat)).getSeat().setRoom_seat_heart_value(roomSeatBean.getRoom_seat_heart_value());
                        }
                    }
                }
            }
            notifyDataSeatChanged();
        } else {
            if (isLeftMicSeat(pos)) {
                if (pos < 0 || leftOrRightMicSeatPos(pos) >= mMicLeftData.size()) return;
                mMicLeftData.get(leftOrRightMicSeatPos(pos)).getSeat().setRoom_seat_heart_value(coin);
                if (mMicLeftAdapter != null)
                    mMicLeftAdapter.notifyItemChanged(leftOrRightMicSeatPos(pos));
            } else {
                if (pos < 0 || leftOrRightMicSeatPos(pos) >= mMicRightData.size()) return;
                mMicRightData.get(leftOrRightMicSeatPos(pos)).getSeat().setRoom_seat_heart_value(coin);
                if (mMicRightAdapter != null)
                    mMicRightAdapter.notifyItemChanged(leftOrRightMicSeatPos(pos));
            }
        }
    }
    @Override
    public void roomMicSeatHeartCoinGift(HnRoomImGiftMsgEntity.DataBean entity, int pos, String coin) {
        if (pos == -1 && entity != null) {
            for (HnRoomImGiftMsgEntity.DataBean.RoomSeatBean roomSeatBean : entity.getRoom_seat()) {
                int seat = Integer.parseInt(roomSeatBean.getRoom_seat_number()) - 1;
                if (seat >= 0 && seat < 8) {
                    if (isLeftMicSeat(seat)) {
                        if (seat >= 0 && leftOrRightMicSeatPos(seat) < mMicLeftData.size()) {
                            mMicLeftData.get(leftOrRightMicSeatPos(seat)).getSeat().setRoom_seat_heart_value(roomSeatBean.getRoom_seat_heart_value());
                        }
                    } else {
                        if (seat >= 0 && leftOrRightMicSeatPos(seat) < mMicRightData.size()) {
                            mMicRightData.get(leftOrRightMicSeatPos(seat)).getSeat().setRoom_seat_heart_value(roomSeatBean.getRoom_seat_heart_value());
                        }
                    }
                }
            }
            notifyDataSeatChanged();
        } else {
            if (isLeftMicSeat(pos)) {
                if (pos < 0 || leftOrRightMicSeatPos(pos) >= mMicLeftData.size()) return;
                mMicLeftData.get(leftOrRightMicSeatPos(pos)).getSeat().setRoom_seat_heart_value(coin);
                if (mMicLeftAdapter != null)
                    mMicLeftAdapter.notifyItemChanged(leftOrRightMicSeatPos(pos));
            } else {
                if (pos < 0 || leftOrRightMicSeatPos(pos) >= mMicRightData.size()) return;
                mMicRightData.get(leftOrRightMicSeatPos(pos)).getSeat().setRoom_seat_heart_value(coin);
                if (mMicRightAdapter != null)
                    mMicRightAdapter.notifyItemChanged(leftOrRightMicSeatPos(pos));
            }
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

        if (isLeftMicSeat(pos)) {
            if (pos < 0 || leftOrRightMicSeatPos(pos) >= mMicLeftData.size()) return;
            mMicLeftData.get(leftOrRightMicSeatPos(pos)).getSeat().setRoom_seat_count_down_duration(time);
            if (mMicLeftAdapter != null)
                mMicLeftAdapter.notifyItemChanged(leftOrRightMicSeatPos(pos));
        } else {
            if (pos < 0 || leftOrRightMicSeatPos(pos) >= mMicRightData.size()) return;
            mMicRightData.get(leftOrRightMicSeatPos(pos)).getSeat().setRoom_seat_count_down_duration(time);
            if (mMicRightAdapter != null)
                mMicRightAdapter.notifyItemChanged(leftOrRightMicSeatPos(pos));
        }
    }

    @Override
    public void startAnimations(int pos) {

        if (isLeftMicSeat(pos)) {
            if (pos < 0 || leftOrRightMicSeatPos(pos) >= mMicLeftData.size()) return;
            mMicLeftData.get(leftOrRightMicSeatPos(pos)).startAnimation();
        } else {
            if (pos < 0 || leftOrRightMicSeatPos(pos) >= mMicRightData.size()) return;
            mMicRightData.get(leftOrRightMicSeatPos(pos)).startAnimation();
        }

    }

    @Override
    public void forceStopAllAnimations() {
        if (mMicLeftAdapter != null) mMicLeftAdapter.forceStopAllAnimations();
        if (mMicRightAdapter != null) mMicRightAdapter.forceStopAllAnimations();
    }

    @Override
    public void cancelAllTimers() {
        if (mMicLeftAdapter != null) mMicLeftAdapter.cancelAllTimers();
        if (mMicRightAdapter != null) mMicRightAdapter.cancelAllTimers();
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
        List<HnMicSeatVacancy> mMicAllData = new ArrayList<>();
        if (mMicLeftData.size() > 0) {
            mMicAllData.add(0, mMicLeftData.get(0));
        } else {
            mMicAllData.add(new HnMicSeatVacancy());
        }
        if (mMicLeftData.size() > 1) {
            mMicAllData.add(1, mMicLeftData.get(1));
        } else {
            mMicAllData.add(new HnMicSeatVacancy());
        }

        if (mMicRightData.size() > 0) {
            mMicAllData.add(2, mMicRightData.get(0));
        } else {
            mMicAllData.add(new HnMicSeatVacancy());
        }
        if (mMicRightData.size() > 1) {
            mMicAllData.add(3, mMicRightData.get(1));
        } else {
            mMicAllData.add(new HnMicSeatVacancy());
        }

        if (mMicLeftData.size() > 2) {
            mMicAllData.add(4, mMicLeftData.get(2));
        } else {
            mMicAllData.add(new HnMicSeatVacancy());
        }
        if (mMicLeftData.size() > 3) {
            mMicAllData.add(5, mMicLeftData.get(3));
        } else {
            mMicAllData.add(new HnMicSeatVacancy());
        }
        if (mMicRightData.size() > 2) {
            mMicAllData.add(6, mMicRightData.get(2));
        } else {
            mMicAllData.add(new HnMicSeatVacancy());
        }
        if (mMicRightData.size() > 3) {
            mMicAllData.add(7, mMicRightData.get(3));
        } else {
            mMicAllData.add(new HnMicSeatVacancy());
        }

        return mMicAllData;
    }

    @Override
    public List<HnMicSeatLocationEntity> getMicSeatUserLocationData() {
        return mMicLocationData;
    }

    /**
     * 步骤推送
     *
     * @param step
     */
    @Override
    public void setBlindStep(int step) {
        super.setBlindStep(step);
        if (STEP_ONE == step) {
            stepOneClearHatAndHeart();
        }
        setStepState(step, false, null);
    }


    @Override
    public void teamBattlesFinish(HnRoomImMsgEntity entity) {
        super.setSelectLoveUserFinish(entity);
        setStepState(STEP_THREE, false, entity);

    }

    @Override
    public void teamBattlesValueChange(HnRoomImGiftMsgEntity.DataBean.RoomTeamBattlesValueBean entity) {
        super.teamBattlesValueChange(entity);
        if (entity == null) return;
        mRedValues = entity.getRed_value();
        mBlueValues = entity.getBlue_value();
        setPowerNum();
    }
    @Override
    public void teamBattlesValueChange(HnRoomImMsgEntity.DataBean.RoomTeamBattlesValueBean entity) {
        super.teamBattlesValueChange(entity);
        if (entity == null) return;
        mRedValues = entity.getRed_value();
        mBlueValues = entity.getBlue_value();
        setPowerNum();
    }

    @Override
    public void teamBattlesSetStepName() {
        super.teamBattlesSetStepName();
        setStepName();
    }

    /**
     * @param waitCount
     * @param isExit    -1只有数据变化   0上等待位   1下等待位
     */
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
        setWaitButton();
    }


    @OnClick({R.id.mTvCenterButton, R.id.mIvBlindHint, R.id.mTvRestartHint,
            R.id.mTvHostWaitNum, R.id.mTvUserJoin})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvUserJoin:
                if (mSeatController != null) mSeatController.clickToWaitMicSeat(false);
                break;
            case R.id.mTvHostWaitNum:
                if (mSeatController != null) mSeatController.clickToWaitMicSeat(true);
                break;
            case R.id.mIvBlindHint:
                HnRoomBlindAndTeamHintDialog.newInstance(NetConstant.setHttpUrl(HnUrl.APP_BASIC_TEAMBATTLESROOMRULE)).show(mActivity.getSupportFragmentManager(), "blindAndTeamHint");
                break;
            case R.id.mTvRestartHint:
                if (mTvRestartHint.getVisibility() != View.VISIBLE) return;
                if (getMineSeatPosition() != 0) return;
                if (STEP_THREE == mTeamStepNum || STEP_TWO == mTeamStepNum) {
                    //跳过惩罚时间
                    CommDialog.newInstance(mActivity).setClickListen(new CommDialog.TwoSelDialog() {
                        @Override
                        public void leftClick() {

                        }

                        @Override
                        public void rightClick() {
                            mRoomBlindBiz.restartTeamBallate(mRoomId);
                        }
                    })
                            .setContent(STEP_TWO == mTeamStepNum ?
                                    HnUiUtils.getString(R.string.now_team_start_sure_restart)
                                    : HnUiUtils.getString(R.string.now_team_punishment_sure_restart)).showDialog();
                }
                break;
            case R.id.mTvCenterButton:
                if (getMineSeatPosition() != 0) return;
                if (STEP_ONE != mTeamStepNum) return;
                if (isCanGotoNextStep()) {
                    mRoomBlindBiz.startTeamBallate(mRoomId);
                } else {
                    HnToastUtils.showToastShort(HnUiUtils.getString(R.string.team_need_boy_and_girl_two_people));
                }
                break;

        }
    }

    private synchronized boolean isCanGotoNextStep() {
        boolean leftHave = false, rightHave = false;
        for (HnMicSeatVacancy vacancy : mMicLeftData) {
            if (!TextUtils.isEmpty(vacancy.getSeat().getUser_id())
                    && !"0".equals(vacancy.getSeat().getUser_id())) {
                leftHave = true;
                break;
            }
        }
        for (HnMicSeatVacancy vacancy : mMicRightData) {
            if (!TextUtils.isEmpty(vacancy.getSeat().getUser_id())
                    && !"0".equals(vacancy.getSeat().getUser_id())) {
                rightHave = true;
                break;
            }
        }
        return leftHave && rightHave;
    }

    /**
     * 第一步清除心动值和等级帽子
     */
    private void stepOneClearHatAndHeart() {
        for (int i = 0; i < mMicLeftData.size(); i++) {
            mMicLeftData.get(i).getSeat().setRoom_seat_heart_value("0");
        }
        for (int i = 0; i < mMicRightData.size(); i++) {
            mMicRightData.get(i).getSeat().setRoom_seat_heart_value("0");
        }
    }

    /**
     * 步骤状态
     *
     * @param step
     */
    private void setStepState(int step, boolean isFirst, HnRoomImMsgEntity entity) {
        mTeamStepNum = step;
        if (mActivity == null || getActivity() == null || mTvCenterButton == null) return;
        if (mMicLeftAdapter != null)
            mMicLeftAdapter.setMyMicSeatAndStep(getMineSeatPosition(), true);
        if (mMicRightAdapter != null)
            mMicRightAdapter.setMyMicSeatAndStep(getMineSeatPosition(), true);

        if (STEP_ONE == step) {
            stopStepTwoTimer();
            mRedValues = 0;
            mBlueValues = 0;
            if (getMineSeatPosition() == 0)
                mTvCenterButton.setText(R.string.click_start);
            else
                mTvCenterButton.setText(R.string.team_not_start);
            mTvCenterButton.setTypeface(Typeface.createFromAsset(mActivity.getAssets(), "fonts/hyliliangheij.ttf"));
            mTvCenterButton.setTextSize(14);

            mTvLeftName.setText(R.string.power_value);
            mTvLeftName.setTypeface(Typeface.SANS_SERIF, Typeface.NORMAL);

            mTvRightName.setText(R.string.power_value);
            mTvRightName.setTypeface(Typeface.SANS_SERIF, Typeface.NORMAL);

            mTvRestartHint.setVisibility(View.INVISIBLE);

        } else if (STEP_TWO == step) {
            mTvCenterButton.setTypeface(Typeface.createFromAsset(mActivity.getAssets(), "fonts/DIN_Alternate_Bold.ttf"));
            mTvCenterButton.setTextSize(20);

            mTvLeftName.setText(R.string.power_value);
            mTvLeftName.setTypeface(Typeface.SANS_SERIF, Typeface.NORMAL);

            mTvRightName.setText(R.string.power_value);
            mTvRightName.setTypeface(Typeface.SANS_SERIF, Typeface.NORMAL);

            mTvRestartHint.setVisibility(View.VISIBLE);
            if (getMineSeatPosition() == 0) {
                mTvRestartHint.setText(R.string.click_restart_team_pk);
            } else {
                mTvRestartHint.setText(R.string.team_pk_runing);
            }
            if (isFirst) {
                startStepTwoTimer(mRoomBean.getRoom_step_duration() * 1000);
            } else {
                startStepTwoTimer(time_pk);
            }

        } else {

            mTvCenterButton.setTypeface(Typeface.createFromAsset(mActivity.getAssets(), "fonts/DIN_Alternate_Bold.ttf"));
            mTvCenterButton.setTextSize(20);
            mTvRestartHint.setVisibility(View.VISIBLE);
            if (getMineSeatPosition() == 0) {
                mTvRestartHint.setText(R.string.skip_punishment_time);
            } else {
                mTvRestartHint.setText(R.string.punishment_time);
            }
            setWinAndFailure(entity);
            if (isFirst) {
                startStepTwoTimer(mRoomBean.getRoom_step_duration() * 1000);
            } else {
                startStepTwoTimer(TIME_PUNISHMENT);
            }
        }
        setPowerNum();
    }

    private void setStepName() {
        if (mTvCenterButton == null || mTvLeftName == null || mTvRightName == null) return;
        if (STEP_ONE == mTeamStepNum) {
            stopStepTwoTimer();
            mRedValues = 0;
            mBlueValues = 0;
            if (getMineSeatPosition() == 0)
                mTvCenterButton.setText(R.string.click_start);
            else
                mTvCenterButton.setText(R.string.team_not_start);
            mTvCenterButton.setTypeface(Typeface.createFromAsset(mActivity.getAssets(), "fonts/hyliliangheij.ttf"));
            mTvCenterButton.setTextSize(14);

            mTvLeftName.setText(R.string.power_value);
            mTvLeftName.setTypeface(Typeface.SANS_SERIF, Typeface.NORMAL);

            mTvRightName.setText(R.string.power_value);
            mTvRightName.setTypeface(Typeface.SANS_SERIF, Typeface.NORMAL);

            mTvRestartHint.setVisibility(View.INVISIBLE);

        } else if (STEP_TWO == mTeamStepNum) {
            mTvCenterButton.setTypeface(Typeface.createFromAsset(mActivity.getAssets(), "fonts/DIN_Alternate_Bold.ttf"));
            mTvCenterButton.setTextSize(20);

            mTvLeftName.setText(R.string.power_value);
            mTvLeftName.setTypeface(Typeface.SANS_SERIF, Typeface.NORMAL);

            mTvRightName.setText(R.string.power_value);
            mTvRightName.setTypeface(Typeface.SANS_SERIF, Typeface.NORMAL);

            mTvRestartHint.setVisibility(View.VISIBLE);
            if (getMineSeatPosition() == 0) {
                mTvRestartHint.setText(R.string.click_restart_team_pk);
            } else {
                mTvRestartHint.setText(R.string.team_pk_runing);
            }
        } else {

            mTvCenterButton.setTypeface(Typeface.createFromAsset(mActivity.getAssets(), "fonts/DIN_Alternate_Bold.ttf"));
            mTvCenterButton.setTextSize(20);
            mTvRestartHint.setVisibility(View.VISIBLE);
            if (getMineSeatPosition() == 0) {
                mTvRestartHint.setText(R.string.skip_punishment_time);
            } else {
                mTvRestartHint.setText(R.string.punishment_time);
            }

        }
    }

    private void setWinAndFailure(HnRoomImMsgEntity entity) {
        if (entity == null || entity.getData() == null) return;
        //'draw(平局)', 'red(红胜)', 'blue(蓝胜)'
        if ("draw".equals(entity.getData().getResult_flg())) {
            mTvLeftName.setText(R.string.power_value_draw);
            mTvRightName.setText(R.string.power_value_draw);
            mTvLeftName.setTypeface(Typeface.createFromAsset(mActivity.getAssets(), "fonts/hyliliangheij.ttf"));
            mTvRightName.setTypeface(Typeface.createFromAsset(mActivity.getAssets(), "fonts/hyliliangheij.ttf"));
        } else if ("red".equals(entity.getData().getResult_flg())) {
            mTvLeftName.setText(R.string.power_value_win);
            mTvRightName.setText(R.string.power_value_failure);
            mTvLeftName.setTypeface(Typeface.createFromAsset(mActivity.getAssets(), "fonts/hyliliangheij.ttf"));
            mTvRightName.setTypeface(Typeface.SANS_SERIF, Typeface.NORMAL);
        } else {
            mTvLeftName.setText(R.string.power_value_failure);
            mTvRightName.setText(R.string.power_value_win);
            mTvLeftName.setTypeface(Typeface.SANS_SERIF, Typeface.NORMAL);
            mTvRightName.setTypeface(Typeface.createFromAsset(mActivity.getAssets(), "fonts/hyliliangheij.ttf"));
        }
    }

    /**
     * 设置战力值
     */
    private void setPowerNum() {
        if (mTvLeftPowerNum == null || mTvRightPowerNum == null)
            return;
        mTvLeftPowerNum.setText(String.format("%08d", mRedValues));
        mTvRightPowerNum.setText(String.format("%08d", mBlueValues));
    }

    private void startStepTwoTimer(long time) {
        if (mCountDownTimer != null) mCountDownTimer.cancel();
        if (time == 0) {
            if (STEP_TWO == mTeamStepNum)
                time = time_pk;
            else if (STEP_THREE == mTeamStepNum)
                time = TIME_PUNISHMENT;
        }
        mTvCenterButton.setText("" + HnDateUtils.getMinute(time / 1000));
        mCountDownTimer = null;
        mCountDownTimer = new CountDownTimer(time, 1000) {
            public void onTick(long millisUntilFinished) {
                if (getActivity() == null || mTvCenterButton == null) return;
                mTvCenterButton.setText("" + HnDateUtils.getMinute(millisUntilFinished / 1000));
            }

            public void onFinish() {
                if (getActivity() == null) return;

            }

        }.start();
    }

    private void stopStepTwoTimer() {
        if (mCountDownTimer != null) mCountDownTimer.cancel();
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (getActivity() == null || mRoomBlindBiz == null) return;
        if (mRoomBlindBiz.StartTeamBallate.equals(type)) {
            setStepState(STEP_TWO, false, null);
        } else if (mRoomBlindBiz.RestartTeamBallate.equals(type)) {
            stepOneClearHatAndHeart();
            setStepState(STEP_ONE, false, null);
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (getActivity() == null || mRoomBlindBiz == null) return;
        HnToastUtils.showToastShort(msg);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        stopStepTwoTimer();
    }
    @Override
    public HnRecomRoomViewEvent getRoomUserMicId(String roomAndUserId) {
        if(TextUtils.isEmpty(roomAndUserId))return null;
        View view = null;
        int pos=-1;
        String userId = null;
        boolean have=false;
        for (int i = 0; i < mMicLeftData.size(); i++) {
            if(roomAndUserId.startsWith(mRoomId + "_" + mMicLeftData.get(i).getSeat().getUser_id())
                    || roomAndUserId.equals(mMicLeftData.get(i).getSeat().getUser_id())) {
                if(mRecyclerLeft.findViewHolderForAdapterPosition(i)==null){
                    break;
                }
                view=  ((HnRoomMicSeatTeamAdapter.ViewHolder) mRecyclerLeft.findViewHolderForAdapterPosition(i)).mRlHead;
                pos=i;
                userId=mMicLeftData.get(i).getSeat().getUser_id();
                have=true;
                break;
            }
        }
        if(!have){
            for (int i = 0; i < mMicRightData.size(); i++) {
                if(roomAndUserId.startsWith(mRoomId + "_" + mMicRightData.get(i).getSeat().getUser_id())
                        || roomAndUserId.equals(mMicRightData.get(i).getSeat().getUser_id())) {
                    if(mRecyclerLeft.findViewHolderForAdapterPosition(i)==null){
                        break;
                    }
                    view=  ((HnRoomMicSeatTeamAdapter.ViewHolder) mRecyclerRight.findViewHolderForAdapterPosition(i)).mRlHead;
                    pos=i;
                    userId=mMicRightData.get(i).getSeat().getUser_id();
                    have=true;
                    break;
                }
            }
        }
        if(!have||view==null||-1==pos||TextUtils.isEmpty(userId)||"0".equals(userId))return null;
        return  new HnRecomRoomViewEvent(view,userId, isLeftMicSeat(pos));
    }
}
