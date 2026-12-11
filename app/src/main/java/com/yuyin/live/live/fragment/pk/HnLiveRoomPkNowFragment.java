package com.yuyin.live.live.fragment.pk;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import com.hn.library.base.BaseFragment;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.svga.SVGAUtilKt;
import com.hn.library.utils.HnDateUtils;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnToastUtils;
import com.lzy.okgo.OkGo;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAVideoEntity;
import com.reslibrarytwo.model.BaseResponseModel;
import com.yuyin.live.R;
import com.hn.library.ext.ExtKt;
import com.yuyin.live.room.model.pk.HnRoomPkPenaltyModel;
import com.yuyin.live.room.activity.HnRoomEnterActivity;
import com.yuyin.live.room.dialog.pk.HnRoomPkEarlyTerminationDialog;
import com.yuyin.live.room.entity.HnRoomImPkEntity;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;
import com.yuyin.live.utils.MyCountDownTimer;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.lang.ref.WeakReference;

import butterknife.BindView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

public class HnLiveRoomPkNowFragment extends BaseFragment {
    public static final int PK_STEP_Ready = 0;//准备
    public static final int PK_STEP_PK = 1;//PK
    public static final int PK_STEP_Penalty = 2;//惩罚
    public static final int PK_STEP_Finish = 3;//结束

    @BindView(R.id.mViewRed)
    View mViewRed;
    @BindView(R.id.mViewBlue)
    View mViewBlue;
    @BindView(R.id.mSVGAProgress)
    SVGAImageView mSVGAProgress;
    @BindView(R.id.mTvRedNum)
    TextView mTvRedNum;
    @BindView(R.id.mTvBlueNum)
    TextView mTvBlueNum;
    @BindView(R.id.mIvRedHead)
    FrescoImageView mIvRedHead;
    @BindView(R.id.mIvRedPkResult)
    ImageView mIvRedPkResult;
    @BindView(R.id.mTvRedName)
    TextView mTvRedName;
    @BindView(R.id.mTvTime)
    TextView mTvTime;
    @BindView(R.id.rlBlueHead)
    RelativeLayout rlBlueHead;
    @BindView(R.id.mIvBlueHead)
    FrescoImageView mIvBlueHead;
    @BindView(R.id.mIvCloseSpeaker)
    ImageView mIvCloseSpeaker;
    @BindView(R.id.mTvBlueName)
    TextView mTvBlueName;
    @BindView(R.id.mIvBluePkResult)
    ImageView mIvBluePkResult;

    @BindView(R.id.viewLeft)
    View viewLeft;
    @BindView(R.id.viewRight)
    View viewRight;

    @BindView(R.id.ivRedLeave)
    ImageView ivRedLeave;
    @BindView(R.id.ivBlueLeave)
    ImageView ivBlueLeave;

    private String mMyRoomId;//我方房间ID
    private String mOtherRoomId;//我方房间ID
    private String mHostId;//主持ID
    private int mStep = PK_STEP_Ready;
    private boolean mOpenOtherRoomSound = true;//是否打开对方房间声音
    private HnRoomImPkEntity.DataBean mBean;
    private HnRoomPkEarlyTerminationDialog earlyTerminationDialog;//惩罚跳过弹窗
    private TimeCount mTimeCount;
    private MyHandler mHandler;

    public static HnLiveRoomPkNowFragment newInstence(HnRoomImPkEntity.DataBean data,
                                                      TtEnterRoomMessageModel.DBean.RoomSeatBean mHostMessage,
                                                      String mRoomId,
                                                      String mRoomName,
                                                      String mRoomCover,
                                                      boolean isRedOnLive) {
        HnLiveRoomPkNowFragment fragment = new HnLiveRoomPkNowFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("data", data);
        if (mHostMessage != null && mHostMessage.haveUser()) {
            bundle.putString("hostId", mHostMessage.getUser_id());
        }
        bundle.putString("roomId", mRoomId);
        bundle.putString("roomName", mRoomName);
        bundle.putString("roomCover", mRoomCover);
        bundle.putBoolean("isRedOnLive",isRedOnLive);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_pk_now_live_room;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        mHandler = new MyHandler(this);
        mHostId = getArguments().getString("hostId");
        mMyRoomId = getArguments().getString("roomId");
        String mRoomName = getArguments().getString("roomName");
        String mRoomCover = getArguments().getString("roomCover");
        boolean isRedOnLive = getArguments().getBoolean("isRedOnLive");
        mBean = getArguments().getParcelable("data");
        if ("N".equals(mBean.getPk_voice_flg())) {
            mOpenOtherRoomSound = false;
        } else {
            mOpenOtherRoomSound = true;
        }

        mOtherRoomId = mBean.getPk_room_id();
        mTvRedName.setText(mRoomName);
        FrescoExtKt.setControllerDefStatic(mIvRedHead, mRoomCover, FrescoExtKt.Width_Size_Max);

        mTvBlueName.setText(mBean.getPk_room_name());
        FrescoExtKt.setControllerDefStatic(mIvBlueHead, mBean.getPk_room_cover(), FrescoExtKt.Width_Size_Max);

        showUnLiveView(true,!isRedOnLive);
        showUnLiveView(false,"N".equals(mBean.getPk_live_status()));
    }

    @Override
    protected void initData() {
        mStep = mBean.getRoom_pk_step();
        setState(mBean.getSuccess_room_id());
        showOpenOtherSoundState(mOpenOtherRoomSound);
        initListener();
    }

    //改变直播状态
    public void showUnLiveView(boolean isRed, boolean show){
        if (ivRedLeave == null || ivBlueLeave == null) return;
        if (isRed){
            ExtKt.visible(ivRedLeave,show);
        }else {
            ExtKt.visible(ivBlueLeave,show);
        }
    }

    public int getStep(){
        return mStep;
    }

    private void initListener() {
        if (rlBlueHead != null) {
            ExtKt.onClick(rlBlueHead, 1000, new Function1<View, Unit>() {
                @Override
                public Unit invoke(View relativeLayout) {
                    if (HnUserControl.getInstance().isMe(mHostId)) {
                        changeOtherRoomSound(!mOpenOtherRoomSound);
                    } else {
                        if (!TextUtils.isEmpty(mOtherRoomId) && !mMyRoomId.equals(mOtherRoomId)) {
                            HnRoomEnterActivity.luncher(getActivity(), mOtherRoomId, false, "", null);
                        }
                    }
                    return null;
                }
            });
        }
    }

    public void showOpenOtherSoundState(boolean open) {
        mOpenOtherRoomSound = open;
        if (mOpenOtherRoomSound) {
            if (mIvCloseSpeaker != null) mIvCloseSpeaker.setVisibility(View.GONE);
        } else {
            if (mIvCloseSpeaker != null) mIvCloseSpeaker.setVisibility(View.VISIBLE);
        }
    }


    /**
     * 主持改变
     *
     * @param hostId
     * @param needChange
     */
    public void setHostId(String hostId, boolean needChange) {
        this.mHostId = hostId;
        if (needChange && PK_STEP_Ready == mStep)
            setState("0");
        else if (needChange && PK_STEP_Penalty == mStep)
            setState(mBean.getSuccess_room_id());
    }

    public HnRoomImPkEntity.DataBean getMessage() {
        return mBean;
    }


    public void skipStep(int step) {
        switch (step) {
            case PK_STEP_Ready:
                skipStep(PK_STEP_PK);
                break;
            case PK_STEP_PK:

                break;
            case PK_STEP_Penalty:
                initHintDialog(false);
                break;
        }
        if (mStep != step) {
            mStep = step;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void earlyTermination(HnRoomPkPenaltyModel model) {
        if (model == null){
            return;
        }
        initHintDialog(true);
    }

    private void initHintDialog(boolean apply) {
        if (earlyTerminationDialog != null) {
            if (earlyTerminationDialog.getDialog() != null && earlyTerminationDialog.getDialog().isShowing()) {
                earlyTerminationDialog.dismissAllowingStateLoss();
            }
            earlyTerminationDialog = null;
        }
        earlyTerminationDialog = HnRoomPkEarlyTerminationDialog.newInstance(apply, mStep).setOnClickListener(new HnRoomPkEarlyTerminationDialog.OnClickListener() {
            @Override
            public void itemCancel(boolean apply) {
                if (mBean == null || getActivity() == null) return;
                switch (mStep) {
                    case PK_STEP_Penalty:
                        refuseSkipStep(PK_STEP_Penalty);
                        break;
                    default:
                        refuseFinishStep();
                        break;
                }
            }

            @Override
            public void itemSure(boolean apply) {
                if (mBean == null || getActivity() == null) return;
                switch (mStep) {
                    case PK_STEP_Penalty:
                        applySkipStep(PK_STEP_Penalty,false);
                        break;
                    default:
                        applyFinishStep(apply);
                        break;
                }
            }
        });
        earlyTerminationDialog.show(getChildFragmentManager(), "");
    }

    /**
     * 设置信息
     */
    public synchronized void setMessage(HnRoomImPkEntity.DataBean data) {
        if (mBean != null) {
            data.setPk_room_cover(mBean.getPk_room_cover());
            data.setPk_room_name(mBean.getPk_room_name());
        }
        mBean = data;
        if (this.mStep == mBean.getRoom_pk_step()) {
            switch (mStep) {
                case PK_STEP_Ready:
                    break;
                case PK_STEP_PK:
                    cancelCountDownTimer();
                    this.mStep = mBean.getRoom_pk_step();
                    mBean.setPk_duration(data.getPk_duration());
                    if (mStep == PK_STEP_PK) {
                        pkStartCountDown();
                    } else {
                        setState(mBean.getSuccess_room_id());
                    }
                    setProgress(mBean.getMy_value(), mBean.getPk_value());
                    break;
                case PK_STEP_Penalty:
                    setState(mBean.getSuccess_room_id());
                    break;
            }
            return;
        }
        cancelCountDownTimer();
        this.mStep = mBean.getRoom_pk_step();
        mBean.setPk_duration(data.getPk_duration());
        if (mStep == PK_STEP_PK) {
            pkStartCountDown();
        } else {
            setState(mBean.getSuccess_room_id());
        }
    }

    private void pkStartCountDown() {
        // 动画结束 隐藏控件
        setState(mBean.getSuccess_room_id());
    }

    /**
     * PK值改变
     *
     * @param value
     * @param isMyRoom
     */
    public void pkValueChange(String value, boolean isMyRoom) {
        if (isMyRoom) {
            setProgress(value, mBean.getPk_value());
        } else {
            setProgress(mBean.getMy_value(), value);
        }
    }

    /**
     * 设置进度
     */
    private synchronized void setProgress(String myNum, String otherNum) {
        if (getActivity() == null) return;

        mTvRedNum.setText("" + myNum);
        mTvBlueNum.setText("" + otherNum);
        if (mBean == null) {
            mBean = new HnRoomImPkEntity.DataBean();
        }
        mBean.setMy_value(myNum);
        mBean.setPk_value(otherNum);
        float redNum = 0, blueNum = 0;
        try {
            redNum = Float.parseFloat(myNum);
            blueNum = Float.parseFloat(otherNum);
        } catch (Exception e) {
        }

        if (blueNum == 0 && redNum == 0) {
            ((LinearLayout.LayoutParams) mViewRed.getLayoutParams()).weight = 1;
            ((LinearLayout.LayoutParams) mViewBlue.getLayoutParams()).weight = 1;
//            return;
        } else if (blueNum < 0 && redNum < 0) {
            if (redNum < blueNum) {
                if ((redNum / blueNum) > 20) {
                    ((LinearLayout.LayoutParams) mViewRed.getLayoutParams()).weight = 1;
                    ((LinearLayout.LayoutParams) mViewBlue.getLayoutParams()).weight = 20;
                } else if ((blueNum / redNum) > 20) {
                    ((LinearLayout.LayoutParams) mViewRed.getLayoutParams()).weight = 20;
                    ((LinearLayout.LayoutParams) mViewBlue.getLayoutParams()).weight = 1;
                } else {
                    ((LinearLayout.LayoutParams) mViewRed.getLayoutParams()).weight = 1;
                    ((LinearLayout.LayoutParams) mViewBlue.getLayoutParams()).weight = (redNum / blueNum);
                }
            } else if (redNum > blueNum) {
                ((LinearLayout.LayoutParams) mViewBlue.getLayoutParams()).weight = 1;
                if ((blueNum / redNum) > 20) {
                    ((LinearLayout.LayoutParams) mViewBlue.getLayoutParams()).weight = 1;
                    ((LinearLayout.LayoutParams) mViewRed.getLayoutParams()).weight = 20;
                } else if ((redNum / blueNum) > 20) {
                    ((LinearLayout.LayoutParams) mViewBlue.getLayoutParams()).weight = 20;
                    ((LinearLayout.LayoutParams) mViewRed.getLayoutParams()).weight = 1;
                } else {
                    ((LinearLayout.LayoutParams) mViewBlue.getLayoutParams()).weight = 1;
                    ((LinearLayout.LayoutParams) mViewRed.getLayoutParams()).weight = (blueNum / redNum);
                }
            } else {
                ((LinearLayout.LayoutParams) mViewRed.getLayoutParams()).weight = 1;
                ((LinearLayout.LayoutParams) mViewBlue.getLayoutParams()).weight = 1;
            }
//            return;
        } else if (blueNum > 0 && redNum > 0) {
            if ((redNum / blueNum) > 20) {
                ((LinearLayout.LayoutParams) mViewBlue.getLayoutParams()).weight = 1;
                ((LinearLayout.LayoutParams) mViewRed.getLayoutParams()).weight = 20;
            } else if ((blueNum / redNum) > 20) {
                ((LinearLayout.LayoutParams) mViewBlue.getLayoutParams()).weight = 20;
                ((LinearLayout.LayoutParams) mViewRed.getLayoutParams()).weight = 1;
            } else {
                ((LinearLayout.LayoutParams) mViewBlue.getLayoutParams()).weight = 1;
                ((LinearLayout.LayoutParams) mViewRed.getLayoutParams()).weight = (redNum / blueNum);
            }
        } else if (blueNum == 0) {
            if (redNum > 0) {
                ((LinearLayout.LayoutParams) mViewRed.getLayoutParams()).weight = 20;
                ((LinearLayout.LayoutParams) mViewBlue.getLayoutParams()).weight = 1;
            } else {
                ((LinearLayout.LayoutParams) mViewBlue.getLayoutParams()).weight = 20;
                ((LinearLayout.LayoutParams) mViewRed.getLayoutParams()).weight = 1;
            }
        } else if (blueNum < 0) {
            if (redNum >= 0) {
                ((LinearLayout.LayoutParams) mViewBlue.getLayoutParams()).weight = 1;
                ((LinearLayout.LayoutParams) mViewRed.getLayoutParams()).weight = 20;
            }
        } else if (redNum == 0) {
            if (blueNum > 0) {
                ((LinearLayout.LayoutParams) mViewBlue.getLayoutParams()).weight = 20;
                ((LinearLayout.LayoutParams) mViewRed.getLayoutParams()).weight = 1;
            } else {
                ((LinearLayout.LayoutParams) mViewBlue.getLayoutParams()).weight = 1;
                ((LinearLayout.LayoutParams) mViewRed.getLayoutParams()).weight = 20;
            }
        } else if (redNum < 0) {
            if (blueNum >= 0) {
                ((LinearLayout.LayoutParams) mViewBlue.getLayoutParams()).weight = 20;
                ((LinearLayout.LayoutParams) mViewRed.getLayoutParams()).weight = 1;
            }
        }

    }

    /**
     * 设置状态
     */
    private synchronized void setState(String successRoomId) {
        if (getActivity() == null) return;
        switch (mStep) {
            case PK_STEP_Ready:
                mTvTime.setText("准备中");
//                mStep = PK_STEP_PK;
//                setState(successRoomId);
//                showStepReadyState();
                break;
            case PK_STEP_PK:
                HnLogUtils.e("","liveRoomPk  setState：进行中: 5:00");
                mTvTime.setText("进行中: 00:00");
                setProgress(mBean.getMy_value(), mBean.getPk_value());
                initCountDownTimer(mBean.getPk_duration());

                SVGAUtilKt.loadSVGAFromAssets(mSVGAProgress, "svga_pk_progress.svga", new Function1<SVGAVideoEntity, Unit>() {
                    @Override
                    public Unit invoke(SVGAVideoEntity videoItem) {
                        if (mSVGAProgress != null) {
                            mSVGAProgress.setVideoItem(videoItem);
                            mSVGAProgress.startAnimation();
                        }
                        return null;
                    }
                }, () -> null);
                break;
            case PK_STEP_Penalty:
                mTvTime.setText("惩罚: 120s");
                mIvRedPkResult.setVisibility(View.VISIBLE);
                mIvBluePkResult.setVisibility(View.VISIBLE);
                setProgress(mBean.getMy_value(), mBean.getPk_value());
                if (!TextUtils.isEmpty(successRoomId) && successRoomId.equals(mMyRoomId)) {//我方赢了
                    mIvRedPkResult.setImageResource(R.drawable.icon_live_room_pk_win_red);
                    mIvBluePkResult.setImageResource(R.drawable.icon_live_room_pk_fail_blue);
                    if (mActivity != null){
                        mViewBlue.setBackground(ContextCompat.getDrawable(mActivity,R.drawable.shape_room_pk_fail_bg_blue));
                        if (viewRight != null){
                            viewRight.setBackgroundColor(ContextCompat.getColor(mActivity,R.color.pk_fail));
                        }
                    }
                } else if (!TextUtils.isEmpty(successRoomId) && (successRoomId.equals(mOtherRoomId))) {//敌方赢了
                    mIvRedPkResult.setImageResource(R.drawable.icon_live_room_pk_fail_red);
                    mIvBluePkResult.setImageResource(R.drawable.icon_live_room_pk_win_blue);
                    if (mActivity != null){
                        mViewRed.setBackground(ContextCompat.getDrawable(mActivity,R.drawable.shape_room_pk_fail_bg_red));
                        if (viewLeft != null){
                            viewLeft.setBackgroundColor(ContextCompat.getColor(mActivity,R.color.pk_fail));
                        }
                    }
                } else {//平局
                    mIvRedPkResult.setImageResource(R.drawable.icon_live_room_pk_red_smooth);
                    mIvBluePkResult.setImageResource(R.drawable.icon_live_room_pk_blue_smooth);
                }
                initCountDownTimer(mBean.getPk_duration());
                break;
            case PK_STEP_Finish:
                mSVGAProgress.stopAnimation();
                mSVGAProgress.clearAnimation();
                break;
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (earlyTerminationDialog != null && earlyTerminationDialog.getDialog() != null && earlyTerminationDialog.getDialog().isShowing())
            earlyTerminationDialog.dismissAllowingStateLoss();
        earlyTerminationDialog = null;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
        cancelCountDownTimer();
    }

    public int getPkStep() {
        return mStep;
    }

    /**
     * 申请跳过步骤
     * @param step 当前步骤
     * @param isFocus 是否强制跳到下一步骤
     */
    private synchronized void applySkipStep(int step,boolean isFocus) {
        HnHashMap params = new HnHashMap();
        if (isFocus){
            params.put("system_flg","Y");
        }
        params.put("room_pk_id",mBean.getRoom_pk_id());
        params.put("room_id",mMyRoomId);
        params.put("step",step+"");
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_PK_SKIPSTEP))
                .params(params)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (getActivity() == null) return;
                        switch (step) {
                            case PK_STEP_Ready:
                                break;
                            case PK_STEP_PK:

                                break;
                            case PK_STEP_Penalty:
                                if (!isFocus){
                                    HnToastUtils.showCenterToast((R.string.have_send_apply));
                                }
                                break;
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (getActivity() == null) return;
                        HnToastUtils.showCenterToast(msg);
                    }
                });
    }

    /**
     * 拒绝跳过步骤
     *
     * @param step
     */
    public synchronized void refuseSkipStep(int step) {
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_PK_REFSUER_SKIPSTEP))
                .params("room_pk_id", mBean.getRoom_pk_id())
                .params("room_id", mMyRoomId)
                .params("step", step)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (getActivity() == null) return;
                        HnToastUtils.showCenterToast(R.string.have_refuse);
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (getActivity() == null) return;
                        HnToastUtils.showCenterToast(msg);
                    }
                });
    }


    private void initCountDownTimer(long time) {
        cancelCountDownTimer();
        time = time * 1000;
        mTimeCount = new TimeCount(time);
        mTimeCount.start();
    }

    private void cancelCountDownTimer() {
        HnLogUtils.e("","liveRoomPk  onTick：cancelCountDownTimer");
        if (mTimeCount != null) {
            HnLogUtils.e("","liveRoomPk  onTick：mTimeCount != null");
            mTimeCount.cancel();
            mTimeCount = null;
        }
    }

    private static class MyHandler extends Handler{
        private final WeakReference<HnLiveRoomPkNowFragment> mFragment;
        public MyHandler(HnLiveRoomPkNowFragment fragment) {
            mFragment = new WeakReference<>(fragment);
        }

        @Override
        public void handleMessage(Message msg) {
            HnLiveRoomPkNowFragment fragment = mFragment.get();
            super.handleMessage(msg);
            if (fragment != null){
                int step = msg.arg1;
                if (step == fragment.getPkStep()){
                    fragment.applySkipStep(step,true);
                    fragment.mHandler.removeMessages(msg.what);
                }
            }
        }
    }

    /**
     * 倒计时
     */
    class TimeCount extends MyCountDownTimer {
        public TimeCount(long millisInFuture) {
            super(millisInFuture, 1000);
        }

        @Override
        public void onTick(long millisUntilFinished) {//计时过程
            if (mBean != null) {
                mBean.setPk_duration((int) (millisUntilFinished / 1000));
            }
            if (mTvTime != null) {
                switch (mStep) {
                    case PK_STEP_Ready:
                        break;
                    case PK_STEP_PK:
                        HnLogUtils.e("","liveRoomPk  onTick：" + (millisUntilFinished / 1000));
                        mTvTime.setText("进行中: " + HnDateUtils.getMinute(millisUntilFinished / 1000));
                        break;
                    case PK_STEP_Penalty:
                        mTvTime.setText("惩罚: " + (millisUntilFinished / 1000) + "s");
                        break;
                }

            }
        }

        @Override
        public void onFinish() {//计时完毕
            switch (mStep) {
                case PK_STEP_Ready:
                    break;
                case PK_STEP_PK:
                    if (mTvTime != null) {
                        HnLogUtils.e("","liveRoomPk  onFinish：进行中: 00:00");
                        mTvTime.setText("进行中: 00:00");
                    }
                    if (mHandler != null){
                        Message message = Message.obtain();
                        message.arg1 = PK_STEP_PK;
                        message.what = PK_STEP_PK;
                        mHandler.sendMessageDelayed(message,1000 * 5);
                    }
                    break;
                case PK_STEP_Penalty:
                    if (mTvTime != null) {
                        mTvTime.setText("惩罚: 0s");
                    }
                    if (mHandler != null){
                        Message message = Message.obtain();
                        message.arg1 = PK_STEP_Penalty;
                        message.what = PK_STEP_Penalty;
                        mHandler.sendMessageDelayed(message,1000 * 5);
                    }
                    break;
            }
        }
    }

    /**
     * 申请提前结束
     */
    public void showApplyDialog() {
        initHintDialog(true);
    }

    /**
     * 对方申请提前结束
     */
    public void otherShowApplyDialog() {
        initHintDialog(false);
    }

    /**
     * 申请、同意提前结束
     *
     * @param apply
     */
    public void applyFinishStep(boolean apply) {
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_PK_CUTSHORT))
                .params("room_pk_id", mBean.getRoom_pk_id())
                .params("room_id", mMyRoomId)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (getActivity() == null) return;
                        if (apply)
                            HnToastUtils.showCenterToast((R.string.have_send_apply_please_wait_agree));
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (getActivity() == null) return;
                        HnToastUtils.showCenterToast(msg);
                    }
                });
    }

    /**
     * 拒绝提前结束PK
     */
    public void refuseFinishStep() {
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_PK_REFSUER_CUT_SHORT))
                .params("room_pk_id", mBean.getRoom_pk_id())
                .params("room_id", mMyRoomId)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (getActivity() == null) return;
                        HnToastUtils.showCenterToast((R.string.have_refuse));
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (getActivity() == null) return;
                        HnToastUtils.showCenterToast(msg);
                    }
                });
    }

    /**
     * 改变对方房间声音
     *
     * @param open_flg
     */
    public void changeOtherRoomSound(boolean open_flg) {
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_PK_CHANGEPKVOICE))
                .params("room_pk_id", mBean.getRoom_pk_id())
                .params("room_id", mMyRoomId)
                .params("open_flg", open_flg ? "Y" : "N")
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (getActivity() == null) return;
                        mOpenOtherRoomSound = open_flg;
                        showOpenOtherSoundState(mOpenOtherRoomSound);

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (getActivity() == null) return;
                        HnToastUtils.showCenterToast(msg);
                    }
                });
    }
}
