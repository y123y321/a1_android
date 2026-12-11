package com.yuyin.live.room.fragment.pk;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.coorchice.library.SuperTextView;
import com.hn.library.base.BaseFragment;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.svga.SVGAUtilKt;
import com.hn.library.utils.HnDateUtils;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUtils;
import com.lzy.okgo.OkGo;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAVideoEntity;
import com.reslibrarytwo.model.BaseResponseModel;
import com.yuyin.live.R;
import com.hn.library.ext.ExtKt;
import com.yuyin.live.room.model.pk.HnRoomPkPenaltyModel;
import com.yuyin.live.room.model.pk.HnRoomPkRewardModel;
import com.yuyin.live.room.activity.HnRoomActivity;
import com.yuyin.live.room.activity.HnRoomEnterActivity;
import com.yuyin.live.room.dialog.pk.HnRoomPkEarlyTerminationDialog;
import com.yuyin.live.room.entity.HnRoomImPkEntity;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;
import com.yuyin.live.utils.MyCountDownTimer;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

public class HnPkNowFragment extends BaseFragment {
    public static final int PK_STEP_Ready = 0;//准备
    public static final int PK_STEP_PK = 1;//PK
    public static final int PK_STEP_Penalty = 2;//惩罚
    public static final int PK_STEP_Finish = 3;//结束

    public List<HnRoomPkRewardModel.DataBean.GiftListBean> mRewardList = new ArrayList<>();
    public List<HnRoomPkRewardModel.DataBean.GiftListBean> getmRewardList() {
        return mRewardList;
    }
    public void setmRewardList(List<HnRoomPkRewardModel.DataBean.GiftListBean> list) {
        if (mRewardList.size() > 0){
            mRewardList.clear();
        }
        mRewardList.addAll(list);
    }

    @BindView(R.id.mIvRedHead)
    FrescoImageView mIvRedHead;
    @BindView(R.id.mIvRedPkResult)
    ImageView mIvRedPkResult;

    @BindView(R.id.mTvRedName)
    TextView mTvRedName;


    @BindView(R.id.mIvBlueHead)
    FrescoImageView mIvBlueHead;
    @BindView(R.id.mIvBluePkResult)
    ImageView mIvBluePkResult;
    @BindView(R.id.mIvCloseSpeaker)
    ImageView mIvCloseSpeaker;
    @BindView(R.id.mTvBlueName)
    TextView mTvBlueName;

    @BindView(R.id.mRlAvatar)
    RelativeLayout mRlAvatar;

    @BindView(R.id.mViewRed)
    View mViewRed;
    @BindView(R.id.mViewBlue)
    View mViewBlue;

    @BindView(R.id.mTvRedNum)
    TextView mTvRedNum;
    @BindView(R.id.mTvBlueNum)
    TextView mTvBlueNum;

    @BindView(R.id.mRlNum)
    RelativeLayout mRlNum;
    @BindView(R.id.mTvBottom)
    TextView mTvBottom;

    @BindView(R.id.mSVGAProgress)
    SVGAImageView mSVGAProgress;

    @BindView(R.id.rlBlueHead)
    RelativeLayout rlBlueHead;
    @BindView(R.id.llProgress)
    LinearLayout llProgress;
    @BindView(R.id.ivExpand)
    ImageView ivExpand;
    @BindView(R.id.tvCurrentText)
    TextView tvCurrentText;
    @BindView(R.id.rlRoot)
    RelativeLayout rlRoot;
    @BindView(R.id.rvBlueConsume)
    RecyclerView rvBlueConsume;
    @BindView(R.id.tvYellowCountDown)
    TextView tvYellowCountDown;

    @BindView(R.id.viewLeft)
    View viewLeft;
    @BindView(R.id.viewRight)
    View viewRight;
    @BindView(R.id.rvRedConsume)
    RecyclerView rvRedConsume;
    @BindView(R.id.recordLayout)
    RelativeLayout rl;

    private String mMyRoomId;//我方房间ID
    private String mOtherRoomId;//我方房间ID
    private String mHostId;//主持ID
    private int mStep = PK_STEP_Ready;
    private boolean mMyRoomReady = false;//我方房间是否准备
    private boolean mOtherRoomReady = false;//对方房间是否准备
    private boolean mOpenOtherRoomSound = true;//是否打开对方房间声音
    private HnRoomImPkEntity.DataBean mBean;
    private HnRoomPkEarlyTerminationDialog earlyTerminationDialog;//惩罚跳过弹窗
    private TimeCount mTimeCount;

    private int mProgressWidth = 0;//进度条宽
    private boolean isRootExpand = true;//是否展开



    public static HnPkNowFragment newInstence(HnRoomImPkEntity.DataBean data,
                                              TtEnterRoomMessageModel.DBean.RoomSeatBean mHostMessage,
                                              String mRoomId,
                                              String mRoomName,
                                              String mRoomCover) {
        HnPkNowFragment fragment = new HnPkNowFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("data", data);
        if (mHostMessage != null && mHostMessage.haveUser()) {
            bundle.putString("hostId", mHostMessage.getUser_id());
        }
        bundle.putString("roomId", mRoomId);
        bundle.putString("roomName", mRoomName);
        bundle.putString("roomCover", mRoomCover);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_pk_now;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        mHostId = getArguments().getString("hostId");
        mMyRoomId = getArguments().getString("roomId");
        String mRoomName = getArguments().getString("roomName");
        String mRoomCover = getArguments().getString("roomCover");
        mBean = getArguments().getParcelable("data");
        if ("N".equals(mBean.getPk_voice_flg())) {
            mOpenOtherRoomSound = false;
        } else {
            mOpenOtherRoomSound = true;
        }

        mOtherRoomId = mBean.getPk_room_id();
        mTvRedName.setText(mRoomName);
        FrescoExtKt.setControllerDefStatic( mIvRedHead, mRoomCover,FrescoExtKt.Width_Size_Max);

        mTvBlueName.setText(mBean.getPk_room_name());
        FrescoExtKt.setControllerDefStatic(  mIvBlueHead, mBean.getPk_room_cover(),FrescoExtKt.Width_Size_Max);

        changePkViewStatus(false);
        initRedRv();
        initBlueRv();
        updateConsumeAvatar(mBean.getRoom_three_avatar(),mBean.getPk_room_three_avatar());
    }

    private void initBlueRv() {
        if (mActivity == null) return;
//        HnRoomPkConsumeRedAdapter adapter = new HnRoomPkConsumeRedAdapter(false,new ArrayList<>());
        rvBlueConsume.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.HORIZONTAL,true));
        rvBlueConsume.setAdapter(new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                switch (position){
                    case 0:
                        holder.setImageResource(R.id.ivBorder,R.drawable.icon_pk_consume_1);
                        ((SuperTextView)holder.getView(R.id.tvRedNum)).setSolid(0xffF3B246);
                        break;
                    case 1:
                        holder.setImageResource(R.id.ivBorder,R.drawable.icon_pk_consume_2);
                        ((SuperTextView)holder.getView(R.id.tvRedNum)).setSolid(0xffC7DAF7);
                        break;
                    case 2:
                        holder.setImageResource(R.id.ivBorder,R.drawable.icon_pk_consume_3);
                        ((SuperTextView)holder.getView(R.id.tvRedNum)).setSolid(0xffFFA791);
                        break;
                }
                if (mActivity != null
                        && mBean.getPk_room_three_avatar() != null
                        && position < mBean.getPk_room_three_avatar().size()){
                    holder.setGone(R.id.ivBorder,true);
                    holder.setGone(R.id.tvRedNum,true);
                    FrescoExtKt.setControllerDefUrlNoPlace( holder.getView(R.id.ivRedHeader),
                            mBean.getPk_room_three_avatar().get(position).getUser_avatar());
                    holder.setTextViewText(R.id.tvRedNum,mBean.getPk_room_three_avatar().get(position).getUser_pk_value());
                    ExtKt.onClick(holder.getView(R.id.rlPkConsumeHeader), 1000, new Function1<View, Unit>() {
                        @Override
                        public Unit invoke(View view) {
                            if (mBean != null && mActivity != null
                                    && mBean.getPk_room_three_avatar() != null
                                    && position < mBean.getPk_room_three_avatar().size()){
                                ((HnRoomActivity) mActivity).showUserDialog(mBean.getPk_room_three_avatar().get(position).getUser_id(),true);
                            }
                            return null;
                        }
                    });
                }else {

                    holder.setGone(R.id.ivBorder,false);
                    holder.setGone(R.id.tvRedNum,false);
                    FrescoExtKt.setControllerDefRes( holder.getView(R.id.ivRedHeader),
                           R.drawable.icon_pk_consume_def_blue);
                }

            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_room_pk_consume;
            }

            @Override
            public int getItemCount() {
                return 3;
            }
        });
    }

    private void initRedRv() {
        if (mActivity == null) return;
//        HnRoomPkConsumeRedAdapter adapter = new HnRoomPkConsumeRedAdapter(true,new ArrayList<>());
        rvRedConsume.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.HORIZONTAL,false));
        rvRedConsume.setAdapter(new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                switch (position){
                    case 0:
                        holder.setImageResource(R.id.ivBorder,R.drawable.icon_pk_consume_1);
                        ((SuperTextView)holder.getView(R.id.tvRedNum)).setSolid(0xffF3B246);
                        break;
                    case 1:
                        holder.setImageResource(R.id.ivBorder,R.drawable.icon_pk_consume_2);
                        ((SuperTextView)holder.getView(R.id.tvRedNum)).setSolid(0xffC7DAF7);
                        break;
                    case 2:
                        holder.setImageResource(R.id.ivBorder,R.drawable.icon_pk_consume_3);
                        ((SuperTextView)holder.getView(R.id.tvRedNum)).setSolid(0xffFFA791);
                        break;
                }
                if (mActivity != null
                        && mBean.getRoom_three_avatar() != null
                        && position < mBean.getRoom_three_avatar().size()){
                    holder.setGone(R.id.ivBorder,true);
                    holder.setGone(R.id.tvRedNum,true);
                    FrescoExtKt.setControllerDefUrlNoPlace( holder.getView(R.id.ivRedHeader),
                            mBean.getRoom_three_avatar().get(position).getUser_avatar());
                    holder.setTextViewText(R.id.tvRedNum,mBean.getRoom_three_avatar().get(position).getUser_pk_value());
                    ExtKt.onClick(holder.getView(R.id.rlPkConsumeHeader), 1000, new Function1<View, Unit>() {
                        @Override
                        public Unit invoke(View view) {
                            if (mBean != null && mActivity != null
                                    && mBean.getRoom_three_avatar() != null
                                    && position < mBean.getRoom_three_avatar().size()){
                                ((HnRoomActivity) mActivity).showUserDialog(mBean.getRoom_three_avatar().get(position).getUser_id(),false);
                            }
                            return null;
                        }
                    });
                }else {
                    holder.setGone(R.id.tvRedNum,false);
                    holder.setGone(R.id.ivBorder,false);
                    FrescoExtKt.setControllerDefRes( holder.getView(R.id.ivRedHeader),
                            R.drawable.icon_pk_consume_def_red);
                }
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_room_pk_consume;
            }

            @Override
            public int getItemCount() {
                return 3;
            }
        });
    }

    @Override
    protected void initData() {
        mStep = mBean.getRoom_pk_step();
        setState(mBean.getSuccess_room_id());
        showOpenOtherSoundState(mOpenOtherRoomSound);
        initListener();
    }

    public int getStep(){
        return mStep;
    }

    //改变pk状态
    private void changePkViewStatus(boolean isExpand){
        if (mActivity == null) return;
        isRootExpand = isExpand;
        if (isExpand){
            //展开
            ivExpand.setImageResource(R.drawable.icon_pk_retract_text);
            if (rlRoot != null){
                FrameLayout.LayoutParams rootLayoutParam;
                if (rlRoot.getLayoutParams() == null){
                    rootLayoutParam = new FrameLayout.LayoutParams(FrameLayout.LayoutParams.MATCH_PARENT,
                            HnUtils.dip2px(mActivity,136));
                }else {
                    rootLayoutParam = (FrameLayout.LayoutParams) rlRoot.getLayoutParams();
                    rootLayoutParam.height = HnUtils.dip2px(mActivity,136);
                }
                rlRoot.setLayoutParams(rootLayoutParam);
            }
            if (rl != null){
                ExtKt.visible(rl,true);
            }

        } else {
            //收起
            ivExpand.setImageResource(R.drawable.icon_pk_retract_text2);
            if (rlRoot != null){
                FrameLayout.LayoutParams rootLayoutParam;
                if (rlRoot.getLayoutParams() == null){
                    rootLayoutParam = new FrameLayout.LayoutParams(RelativeLayout.LayoutParams.MATCH_PARENT,
                            RelativeLayout.LayoutParams.WRAP_CONTENT);
                }else {
                    rootLayoutParam = (FrameLayout.LayoutParams) rlRoot.getLayoutParams();
                    rootLayoutParam.height = RelativeLayout.LayoutParams.WRAP_CONTENT;
                }
                rlRoot.setLayoutParams(rootLayoutParam);
            }
            if (rl != null){
                ExtKt.visible(rl,false);
            }
        }

    }

    public int getPkViewHeight(){
        if (isRootExpand){
            return 140;
        }else {
            return 90;
        }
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
        if (mTvBottom != null) {
            ExtKt.onClick(mTvBottom, 1000, new Function1<View, Unit>() {
                @Override
                public Unit invoke(View relativeLayout) {
                    initHintDialog(true);
                    return null;
                }
            });
        }
//        if (llProgress != null){
//            ExtKt.onClick(llProgress,600,relativeLayout -> {
//                if (!isRootExpand){
//                    changePkViewStatus(true);
//                }
//                return null;
//            });
//        }
        if (ivExpand != null){
            ExtKt.onClick(ivExpand,600, imageView -> {
                if (isRootExpand){
                    changePkViewStatus(false);
                }else {
                    changePkViewStatus(true);
                }
                return null;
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
                mOtherRoomReady = true;
//                setState("0");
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
                        applySkipStep(PK_STEP_Penalty);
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
     * 心跳步骤
     *
     * @param step
     */
    public void setHeartStep(int step) {
        /*if (this.mStep == step) {

            return;
        }
        if (mBean != null) mBean.setRoom_pk_step(step);
        this.mStep = step;
        setState("0");*/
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

        //更新三个头
        updateConsumeAvatar(data.getRoom_three_avatar(),data.getPk_room_three_avatar());
    }

    public void updateConsumeAvatar(List<HnRoomImPkEntity.DataBean.RoomThreeAvatar> room_three_avatar, List<HnRoomImPkEntity.DataBean.RoomThreeAvatar> pk_room_three_avatar) {
        if (mBean == null) {
            return;
        }
        if (room_three_avatar != null){
            HnLogUtils.e("aaaaa---red：",room_three_avatar.toString());
            if (room_three_avatar.size() > 0){
                mBean.setRoom_three_avatar(room_three_avatar);
            }else {
                if (mBean.getRoom_three_avatar() == null){
                    mBean.setRoom_three_avatar(new ArrayList<>());
                }else {
                    mBean.getRoom_three_avatar().clear();
                }
            }
            if (rvRedConsume != null && rvRedConsume.getAdapter() != null){
                rvRedConsume.getAdapter().notifyDataSetChanged();
            }
        }
        if (pk_room_three_avatar != null){
            HnLogUtils.e("aaaaa---blue：",pk_room_three_avatar.toString());
            if (pk_room_three_avatar.size() > 0){
                mBean.setPk_room_three_avatar(pk_room_three_avatar);
            }else {
                if (mBean.getPk_room_three_avatar() == null){
                    mBean.setPk_room_three_avatar(new ArrayList<>());
                }else {
                    mBean.getPk_room_three_avatar().clear();
                }
            }
            if (rvBlueConsume != null && rvBlueConsume.getAdapter() != null){
                rvBlueConsume.getAdapter().notifyDataSetChanged();
            }
        }
    }

    @SuppressLint("WrongConstant")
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
        if (getActivity() == null || mRlNum == null) return;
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
        //设置中间小闪电的位置

    }


    /**
     * 设置状态
     */
    private synchronized void setState(String successRoomId) {
        if (getActivity() == null || mRlNum == null || mRlAvatar == null) return;
        switch (mStep) {
            case PK_STEP_Ready:
                tvCurrentText.setText("准备中");
                tvYellowCountDown.setText("");
//                mStep = PK_STEP_PK;
//                setState(successRoomId);
//                showStepReadyState();
                break;
            case PK_STEP_PK:
                ((RelativeLayout.LayoutParams) mRlAvatar.getLayoutParams()).topMargin = HnDimenUtil.dp2px(getActivity(), 12);
                mTvBottom.setVisibility(View.GONE);
                mRlNum.setVisibility(View.VISIBLE);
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
                }, () -> {
                    return null;
                });
                break;
            case PK_STEP_Penalty:
                if (HnUserControl.getInstance().isMe(mHostId)) {
//                    mTvBottom.setVisibility(View.VISIBLE);
                } else {
                    mTvBottom.setVisibility(View.GONE);
                }
                mRlNum.setVisibility(View.VISIBLE);
                mIvRedPkResult.setVisibility(View.VISIBLE);
                mIvBluePkResult.setVisibility(View.VISIBLE);
                setProgress(mBean.getMy_value(), mBean.getPk_value());
                if (!TextUtils.isEmpty(successRoomId) && successRoomId.equals(mMyRoomId)) {//我方赢了
                    mIvRedPkResult.setImageResource(R.drawable.icon_room_pk_win);
                    mIvBluePkResult.setImageResource(R.drawable.icon_room_pk_fail);
                    if (mActivity != null){
                        mViewBlue.setBackground(ContextCompat.getDrawable(mActivity,R.drawable.shape_room_pk_fail_bg));
                        if (viewRight != null){
                            viewRight.setBackgroundColor(ContextCompat.getColor(mActivity,R.color.pk_fail));
                        }
                    }
                } else if (!TextUtils.isEmpty(successRoomId) && (successRoomId.equals(mOtherRoomId))) {//敌方赢了
                    mIvRedPkResult.setImageResource(R.drawable.icon_room_pk_fail);
                    mIvBluePkResult.setImageResource(R.drawable.icon_room_pk_win);
                    if (mActivity != null){
                        mViewRed.setBackground(ContextCompat.getDrawable(mActivity,R.drawable.shape_room_pk_fail_bg1));
                        if (viewLeft != null){
                            viewLeft.setBackgroundColor(ContextCompat.getColor(mActivity,R.color.pk_fail));
                        }
                    }
                } else {//平局
                    mIvRedPkResult.setImageResource(R.drawable.icon_room_pk_tie);
                    mIvBluePkResult.setImageResource(R.drawable.icon_room_pk_tie);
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
        if (mTimeCount != null) {
            mTimeCount.cancel();
            mTimeCount = null;
        }
    }

    public int getPkStep() {
        return mStep;
    }

    /**
     * 申请跳过步骤
     */
    public synchronized void applySkipStep(int step) {
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_PK_SKIPSTEP))
                .params("room_pk_id", mBean.getRoom_pk_id())
                .params("room_id", mMyRoomId)
                .params("step", step)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (getActivity() == null || mRlNum == null) return;
                        switch (step) {
                            case PK_STEP_Ready:
                                mMyRoomReady = true;
//                                showStepReadyState();
                                break;
                            case PK_STEP_PK:

                                break;
                            case PK_STEP_Penalty:
                                HnToastUtils.showCenterToast((R.string.have_send_apply));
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
                        if (getActivity() == null || mRlNum == null) return;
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
        if (mTimeCount != null) {
            mTimeCount.cancel();
            mTimeCount = null;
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
            switch (mStep) {
                case PK_STEP_Ready:
                    break;
                case PK_STEP_PK:
                    if(mRlNum!=null&&mRlNum.getVisibility()!=View.VISIBLE){
                        setState("0");
                    }
                    if(isRootExpand){
                        tvYellowCountDown.setText("" + HnDateUtils.getMinute(millisUntilFinished / 1000));
                        tvCurrentText.setText("进行中");
                    }else {
                        tvCurrentText.setText("进行中"+HnDateUtils.getMinute(millisUntilFinished / 1000));
                    }

                    break;
                case PK_STEP_Penalty:
                    if(isRootExpand){
                        tvYellowCountDown.setText("" + HnDateUtils.getMinute(millisUntilFinished / 1000));
                        tvCurrentText.setText("惩罚中");
                    }else {
                        tvCurrentText.setText("惩罚中"+HnDateUtils.getMinute(millisUntilFinished / 1000));
                    }

                    break;
            }
        }

        @Override
        public void onFinish() {//计时完毕
            switch (mStep) {
                case PK_STEP_Ready:
                    mMyRoomReady = true;
//                    showStepReadyState();
                    break;
                case PK_STEP_PK:
                    break;
                case PK_STEP_Penalty:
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
