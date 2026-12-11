package com.yuyin.live.live.dialog;

import com.hn.library.utils.HnColorfulNicknameUtil;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;

import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.base.adapter.OnItemClickListener;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.recycler.HnMeaHorizontalRecyclerView;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnLevelUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.HnHeadWearContainerView;
import com.hn.library.view.edit.HnSkinTextView;
import com.hn.library.view.roundbutton.RoundButton;
import com.lzy.okgo.OkGo;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAVideoEntity;
import com.reslibrarytwo.bean.HnChatFriendMsgBean;
import com.reslibrarytwo.bean.HnRoomSetBean;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnFollowModel;
import com.reslibrarytwo.model.HnRoomMicTimerModel;
import com.reslibrarytwo.model.TtUserMessageDialogModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.biz.HnRoomBiz;
import com.hn.library.ext.SVGALoadUtilKt;
import com.yuyin.live.ui.gift.dialog.HnGiftDialog;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.room.activity.HnRoomReportActivity;
import com.yuyin.live.room.dialog.mic.HnRoomMicTimerDialog;
import com.yuyin.live.room.dialog.msg.HnRoomMsgChatDialog;
import com.yuyin.live.room.dialog.radio.HnRoomRadioGuardMicDialog;
import com.yuyin.live.manager.HnSuperRichConfig;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;


/**
 * 类描述：用户信息弹窗
 * Version:  1.0.0
 */
public class HnLiveRoomUserMsgDialog extends AppCompatDialogFragment implements BaseRequestStateListener {
    public static final String UserAdmin = "admin";
    public static final String UserBlack = "black";
    public static final String UserDownMic = "downMic";
    public static final String UserCloseMic = "closeMic";
    public static final String UserHeadWear = "headWear";
    public static final String UserShutUp = "shutUp";
    public static final String UserKickOutRoom = "kickOutRoom";
    public static final String UserDownMicMine = "downMicMine";//自己下麦

    public static final String UserAtUser = "atUser";
    public static final String UserMicTimer = "micTimer";
    public static final String UserClearHeart = "clearHeart";


    private static HnLiveRoomUserMsgDialog sDialog;
    @BindView(R.id.mIvImg)
    FrescoImageView mIvImg;
    @BindView(R.id.mIvHeadWear)
    HnHeadWearContainerView mIvHeadWear;
    @BindView(R.id.mTvName)
    HnSkinTextView mTvName;
    @BindView(R.id.mIvRichLv)
    ImageView mIvRichLv;
    @BindView(R.id.mIvCharmLv)
    ImageView mIvCharmLv;
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mTvFollow)
    TextView mTvFollow;
    @BindView(R.id.mTvAtUser)
    TextView mTvAtUser;
    @BindView(R.id.mViewAt)
    View mViewAt;
    @BindView(R.id.mTvChat)
    TextView mTvChat;
    @BindView(R.id.mViewChat)
    View mViewChat;
    @BindView(R.id.mTvBlindSelect)
    RoundButton mTvBlindSelect;
    @BindView(R.id.mTvId)
    HnSkinTextView mTvId;
    @BindView(R.id.mIvMedal)
    FrescoImageView mIvMedal;
    @BindView(R.id.mIvHeadTitle)
    FrescoImageView mIvHeadTitle;
    @BindView(R.id.mSVGAFull)
    SVGAImageView mSVGAFull;
    @BindView(R.id.vFull)
    View vFull;
    @BindView(R.id.mContributionLevel)
    HnMeaHorizontalRecyclerView mContributionLevel;

    @BindView(R.id.mRlLabor)
    RelativeLayout mRlLabor;
    @BindView(R.id.mTvLabor)
    TextView mTvLabor;


    @BindView(R.id.mIvLabor)
    FrescoImageView mIvLabor;


    private CommRecyclerAdapter mContributionListAdapter;


    private String mDecrypt;

    private BaseActivity mActivity;
    private String mUserId, mRoomId;
    private int mMySeatNumber;
    private boolean isHostSeat = false, isAtUser = false, showSelectBlind = false, publicChat = false, isHost = false, isOnLive = false, isCp = false;
    private CommRecyclerAdapter mAdapter;
    private List<HnRoomSetBean> mData = new ArrayList<>();

    private TtUserMessageDialogModel.DBean mBean;
    private HnRoomBiz mUserBiz;

    private Unbinder mUnbinder;

    public static HnLiveRoomUserMsgDialog newInstance(TtUserMessageDialogModel.DBean bean, String userId, String roomId, boolean isAtUser,
                                                      boolean showSelectBlind, int mySeatNumber, boolean isHost, boolean isOnLive) {
        Bundle args = new Bundle();
        sDialog = new HnLiveRoomUserMsgDialog();
        args.putString("userId", userId);
        args.putString("roomId", roomId);
        args.putBoolean("isAtUser", isAtUser);
        args.putInt("mySeatNumber", mySeatNumber);
        args.putBoolean("showSelectBlind", showSelectBlind);
        args.putBoolean("isHost", isHost);
        args.putBoolean("isOnLive", isOnLive);
        args.putSerializable("bean", bean);
        sDialog.setArguments(args);
        return sDialog;
    }

    public static HnLiveRoomUserMsgDialog newInstance(TtUserMessageDialogModel.DBean bean, String userId, String roomId, boolean isAtUser,
                                                      boolean showSelectBlind, int mySeatNumber, boolean isHost, boolean isOnLive, boolean isCp) {
        Bundle args = new Bundle();
        sDialog = new HnLiveRoomUserMsgDialog();
        args.putString("userId", userId);
        args.putString("roomId", roomId);
        args.putBoolean("isAtUser", isAtUser);
        args.putInt("mySeatNumber", mySeatNumber);
        args.putBoolean("showSelectBlind", showSelectBlind);
        args.putBoolean("isHost", isHost);
        args.putBoolean("isOnLive", isOnLive);
        args.putBoolean("isCp", isCp);
        args.putSerializable("bean", bean);
        sDialog.setArguments(args);
        return sDialog;
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (mUnbinder != null) mUnbinder.unbind();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        mUserId = getArguments().getString("userId");
        mRoomId = getArguments().getString("roomId");
        mMySeatNumber = getArguments().getInt("mySeatNumber", -1);
        isAtUser = getArguments().getBoolean("isAtUser", false);
        isHost = getArguments().getBoolean("isHost", false);
        isOnLive = getArguments().getBoolean("isOnLive", false);
        publicChat = getArguments().getBoolean("publicChat", false);
        showSelectBlind = getArguments().getBoolean("showSelectBlind", false);
        isCp = getArguments().getBoolean("isCp", false);
        mBean = (TtUserMessageDialogModel.DBean) getArguments().getSerializable("bean");
        mUserBiz = new HnRoomBiz(mActivity);
        mUserBiz.setListener(this);

        View view = View.inflate(mActivity, R.layout.dialog_room_user_msg, null);
        mUnbinder = ButterKnife.bind(this, view);


        if (!isAtUser) {
            mViewAt.setVisibility(View.GONE);
            mTvAtUser.setVisibility(View.GONE);
        }
        if (HnUserControl.getInstance().isMe(mUserId)) {
            mViewChat.setVisibility(View.GONE);
            mTvChat.setVisibility(View.GONE);
            mViewAt.setVisibility(View.GONE);
            mTvAtUser.setVisibility(View.GONE);
            mTvFollow.setVisibility(View.GONE);
        }


        initAdapter();

        mTvAtUser.setText("@Ta");
        if (mBean == null || TextUtils.isEmpty(mBean.getUser_id())) {
            HnUserControl.getInstance().getRoomUserCardMessage(mUserId, mRoomId, new HnUserControl.OnUserFollowListener() {
                @Override
                public void onSuccess(String uid, String state, Object obj) {
                    if (getActivity() == null || mUserBiz == null) return;
                    mBean = (TtUserMessageDialogModel.DBean) obj;
                    setMessage();
                }

                @Override
                public void onError(int errCode, String msg) {
                    if (getActivity() == null) return;
                    HnToastUtils.showToastShort(msg);
                    dialogDismiss();
                }
            });
        } else {
            setMessage();
        }

        loadSvgaView();

        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(true);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.BOTTOM);

        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width = mActivity.getWindowManager().getDefaultDisplay().getWidth();
        alertWindow.setAttributes(params);

        return dialog;
    }

    private void loadSvgaView() {
        if (vFull != null) {
            vFull.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dismissAllowingStateLoss();
                }
            });
        }
        if (mBean == null) {
            return;
        }
        if ("Y".equals(mBean.getIs_last_month_super_user())) {
            loadSvga(HnSuperRichConfig.getInstance().getProfileSvga());
        } else {
            loadSvga(mBean.getProfile_svga());
        }

    }

    private void loadSvga(String profile_svga) {
        if (!TextUtils.isEmpty(profile_svga)) {
            mDecrypt = SVGALoadUtilKt.loadSVGAWithSecret(mSVGAFull, profile_svga, new Function1<SVGAVideoEntity, Unit>() {
                @Override
                public Unit invoke(SVGAVideoEntity videoItem) {
                    if (mSVGAFull != null) {
                        mSVGAFull.setVideoItem(videoItem);
                        mSVGAFull.stepToFrame(0, true);
                    }
                    return null;
                }
            }, () -> null);
        }
    }

    //积分兑换等级icon
    private List<Integer> mContributionData = new ArrayList<>();

    private void initAdapter() {
        mData.clear();
        mRecycler.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.HORIZONTAL, false));
        mRecycler.setHasFixedSize(true);
        mAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mData.size()) return;
                HnSkinTextView mTvFun = holder.getView(R.id.mTvFun);
                mTvFun.setTopDrawable(mData.get(position).getImageBg());
                mTvFun.setText(mData.get(position).getName());

            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_user_msg_dialog_fun;
            }

            @Override
            public int getItemCount() {
                return mData.size();
            }
        };
        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                if (position >= mData.size() || position < 0 || getActivity() == null) return;
                switch (mData.get(position).getType()) {
                    case UserAdmin:
                        if (mBean == null) return;
                        mUserBiz.setRoomAdmin(mRoomId, mUserId, TtRoomConstans.userIsAdmin(mBean.getUser_role_flg()) ? "Y" : "N", position);
                        break;
                    case UserShutUp:
                        if ("Y".equals(mBean.getRoom_chat_forbidden_flg())) {
                            mUserBiz.setRoomUserShutUp(mRoomId, mUserId, "Y", position);
                        } else {
                            mUserBiz.setRoomUserShutUp(mRoomId, mUserId, "N", position);
                        }
                        break;
                    case UserBlack:
                        if (mBean == null) return;
                        if ("Y".equals(mBean.getRoom_black_flg())) {
                            mUserBiz.setRoomBlack(mRoomId, mUserId, mBean.getRoom_black_flg(), position);
                        } else {
                            CommDialog.newInstance(getActivity()).setClickListen(new CommDialog.TwoSelDialog() {
                                @Override
                                public void leftClick() {

                                }

                                @Override
                                public void rightClick() {
                                    if (mUserBiz == null || mBean == null) return;
                                    mUserBiz.setRoomBlack(mRoomId, mUserId, mBean.getRoom_black_flg(), position);
                                }
                            }).setContent(HnUiUtils.getString(R.string.sure_black_user_inroom)).showDialog();


                        }
                        break;
                    case UserDownMicMine:
                        if (mBean == null || mUserBiz == null || TextUtils.isEmpty(mRoomId) || getActivity() == null)
                            return;
                        if ("Y".equals(mBean.getRoom_seat_flg())) {
                            CommDialog.newInstance(getActivity()).setClickListen(new CommDialog.TwoSelDialog() {
                                @Override
                                public void leftClick() {

                                }

                                @Override
                                public void rightClick() {
                                    if (mUserBiz != null && !TextUtils.isEmpty(mRoomId))
                                        mUserBiz.setLeaveMicSeat(mRoomId, -1);
                                }
                            }).setContent("0".equals(mBean.getRoom_seat_number()) ?
                                    HnUiUtils.getString(R.string.if_you_sure_leave_host_seat)
                                    : HnUiUtils.getString(R.string.if_you_sure_leave_seat))
                                    .showDialog();
                        }
                        break;
                    case UserDownMic:
                        if (mBean == null) return;
                        if ("Y".equals(mBean.getRoom_seat_flg())) {
                            if ("0".equals(mBean.getRoom_seat_number())) {
                                CommDialog.newInstance(getActivity()).setClickListen(new CommDialog.TwoSelDialog() {
                                    @Override
                                    public void leftClick() {

                                    }

                                    @Override
                                    public void rightClick() {
                                        if (mUserBiz != null && !TextUtils.isEmpty(mRoomId))
                                            mUserBiz.setRoomLeaveUserMic(mRoomId, mUserId, position);
                                    }
                                }).setContent("确认抱TA下主持位")
                                        .showDialog();
                            } else {
                                mUserBiz.setRoomLeaveUserMic(mRoomId, mUserId, position);
                            }

                        } else {
                            if (TtRoomConstans.ROOM_CATE_RADIO.equals(mBean.getRoom_category())) {
                                roomRadioInviteUser(position);
                            } else {
                                mUserBiz.setRoomInviteUserMic(mRoomId, mUserId, -1, position);
                            }
                        }
                        break;
                    case UserCloseMic:
                        if (mBean == null) return;
                        if ("Y".equals(mBean.getRoom_seat_voice_flg())) {
                            mUserBiz.setSeatHaveVoice(mRoomId, mUserId, mBean.getRoom_seat_number(), "N", position);
                        } else {
                            mUserBiz.setSeatHaveVoice(mRoomId, mUserId, mBean.getRoom_seat_number(), "Y", position);
                        }
                        break;

                    case UserHeadWear:

                        break;

                    case UserMicTimer:
                        if (mBean == null) return;
                        if (mUserBiz == null) return;
                        if (mBean.getRoom_seat_count_down_duration() == 0) {
                            HnRoomMicTimerDialog.newInstance()
                                    .setOnItemTimeClickListener((position1, time) -> mUserBiz.setMicTimerState(mRoomId, mBean.getRoom_seat_number(), time, "Y"))
                                    .show(mActivity.getSupportFragmentManager(), "timer");
                        } else {
                            mUserBiz.setMicTimerState(mRoomId, mBean.getRoom_seat_number(), "0", "N");
                        }
                        break;
                    case UserClearHeart:
                        if (mBean == null) return;
                        /**
                         清空心动值
                         */
                        CommDialog.newInstance(getActivity()).setClickListen(new CommDialog.TwoSelDialog() {
                            @Override
                            public void leftClick() {

                            }

                            @Override
                            public void rightClick() {
                                if (mUserBiz != null)
                                    mUserBiz.resetMicHeartCoin(mRoomId, mBean.getRoom_seat_number());
                            }
                        })
                                .setContent(getString(R.string.sure_clear_mic_heartbeat)).showDialog();

                        break;
                    case UserKickOutRoom:
                        CommDialog.newInstance(getActivity()).setClickListen(new CommDialog.TwoSelDialog() {
                            @Override
                            public void leftClick() {

                            }

                            @Override
                            public void rightClick() {
                                if (mUserBiz == null) return;
                                mUserBiz.setRoomKickOutUser(mRoomId, mUserId, position);
                            }
                        }).setContent(HnUiUtils.getString(R.string.sure_kickout_user_inroom)).showDialog();

                        break;

                }

            }
        });
        mRecycler.setAdapter(mAdapter);
    }

    /**
     * 电台邀请用户上麦
     */
    private void roomRadioInviteUser(int position) {
        HnRoomRadioGuardMicDialog.newInstance(mRoomId, mBean.getRoom_host_user_id(), mBean.getUser_id(), true).setOnRadioGuardMicClickListener(new HnRoomRadioGuardMicDialog.OnRadioGuardMicClickListener() {
            @Override
            public void onClick(int lv, String flg) {
                if ("Y".equals(flg)) {
                    if (lv == 1) {
                        lv = 3;
                    } else if (lv == 3) {
                        lv = 1;
                    }
                    mUserBiz.setRoomInviteUserMic(mRoomId, mUserId, lv, position);
                } else {
                    HnToastUtils.showToastShort("用户未开通该守护座位");
                }
            }
        }).show(mActivity.getSupportFragmentManager(), "roomRadioGuradMic");

    }

    private OnUserMsgClickListener mListener;

    public interface OnUserMsgClickListener {
        void onClick(String type, String userId);
    }

    public HnLiveRoomUserMsgDialog setOnUserMsgClickListener(OnUserMsgClickListener listener) {
        this.mListener = listener;
        return this;
    }

    /**
     * dialog消失
     */
    private void dialogDismiss() {
        if (sDialog != null) {
            sDialog.dismissAllowingStateLoss();
            sDialog = null;
        }
    }


    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "userMessageDialog");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }

    @OnClick({R.id.mTvReport, R.id.mIvImg, R.id.mTvFollow, R.id.mTvSendGift,
            R.id.mTvAtUser, R.id.mTvChat, R.id.mTvBlindSelect})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvSendGift:
                if (mBean == null) return;
                HnGiftDialog.newInstance(mRoomId, mUserId, mBean.getUser_nickname(), mBean.getUser_avatar(), null,
                        HnGiftDialog.SendRoomUser, publicChat, true, "N", false).show(mActivity.getSupportFragmentManager(), "gift");
                dialogDismiss();
                break;
            case R.id.mTvBlindSelect:
                if (mBean == null) return;
                mUserBiz.blindSelectUser(mRoomId, mBean.getRoom_seat_number(), mUserId);
                break;
            case R.id.mTvChat:
                if (mBean == null) return;
                if (isChecking) return;
                isChecking = true;
                HnHashMap mParam = new HnHashMap();
                mParam.put("toUserId", mBean.getUser_id());
                final Activity act = getActivity();
                OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl("/user/call/strangerMsg"))
                        .params(mParam)
                        .tag("strangerMsg")
                        .execute(new JsonCallback<BaseResponseModel>() {
                            @Override
                            public void onRequestSuccess(BaseResponseModel model, String response) {
                                if (act == null || act.isDestroyed() || act.isFinishing()) return;
                                HnRoomMsgChatDialog.newInstance(new HnChatFriendMsgBean(mBean.getUser_id(),
                                                mBean.getUser_avatar(),
                                                mBean.getUser_nickname(),
                                                mBean.getUser_frame_source(),
                                                mBean.getUser_bubble_info()
                                        ), mBean.getUserShowNew(), mRoomId, false)
                                        .show(getActivity().getSupportFragmentManager(), "msgChat");
                                dialogDismiss();
                            }

                            @Override
                            public void onRequestFailure(int code, String msg) {
                                isChecking = false;
                                HnToastUtils.showToastShort(TextUtils.isEmpty(msg) ? "请稍后再试" : msg);
                            }
                        });
                break;
            case R.id.mTvAtUser:
                if (mBean == null) return;
                if (mListener != null) {
                    mListener.onClick(UserAtUser, mBean.getUser_nickname());
                }
                dialogDismiss();
                break;
            case R.id.mTvReport:
                if (mBean != null)
                    HnRoomReportActivity.luncher(mActivity, mUserId, mBean.getUser_nickname(), false);
                break;
            case R.id.mIvClose:
                dialogDismiss();
                break;
            case R.id.mIvImg:
                if (isHost && isOnLive) return;
                if (mBean != null) {
                    HnUserHomeActivity.luncher(mActivity, mUserId);
                }
                dialogDismiss();
                break;
            case R.id.mTvFollow:
                if (mBean == null) return;
                setFollow();
                break;
        }
    }

    /**
     * 关注
     */
    private void setFollow() {
        HnUserControl.getInstance().setFollowState(mUserId, mBean.getUser_follow_flg(), new HnUserControl.OnUserFollowListener() {
            @Override
            public void onSuccess(String uid, String state, Object obj) {
                if (getActivity() == null || !mUserId.equals(uid)) return;
                if ("Y".equals(state)) {
                    mBean.setUser_follow_flg("N");
                } else {
                    mBean.setUser_follow_flg("Y");
                }
                setFollowState(mBean.getUser_follow_flg());
                if (onFollowListener != null) {
                    onFollowListener.success(mBean.getUser_follow_flg());
                }
                if ("N".equals(state)) {
                    HnFollowModel model = (HnFollowModel) obj;
                    HnUserControl.getInstance().setCollectRoom(mActivity, model.getD().getRoom_collect_flg(), model.getD().getRoom_id());
                }
            }

            @Override
            public void onError(int errCode, String msg) {
                if (getActivity() == null) return;
                HnToastUtils.showToastShort(msg);
                if (onFollowListener != null) {
                    onFollowListener.fail();
                }
            }
        });


    }

    private boolean isChecking = false;

    @Override
    public void onStop() {
        super.onStop();
        isChecking = false;
        OkGo.cancelTag(OkGo.getInstance().getOkHttpClient(), "strangerMsg");
    }

    public interface OnFollowListener {
        void success(String flg);

        void fail();
    }

    private OnFollowListener onFollowListener;

    public HnLiveRoomUserMsgDialog setOnFollowListener(OnFollowListener onFollowListener) {
        this.onFollowListener = onFollowListener;
        return this;
    }

    private void setMessage() {
        if (mBean == null) {
            dialogDismiss();
            return;
        }
        initContributionAdapter();
        if (TextUtils.isEmpty(mBean.getOrganization_name())) {
            mRlLabor.setVisibility(View.GONE);
        } else {
            mRlLabor.setVisibility(View.VISIBLE);
            mTvLabor.setText(mBean.getOrganization_name());
            if (!TextUtils.isEmpty(mBean.getOrganization_level_icon())) {
                FrescoExtKt.setControllerDefUrl(mIvLabor, mBean.getOrganization_level_icon(), FrescoExtKt.Width_Size_Max);
            }
//            FrescoExtKt.setControllerDefRes(mIvLabor, R.drawable.icon_user_home_labor_bg, Width_Size_Max);
        }

        if ("Y".equals(mBean.getRoom_seat_flg()) &&
                !TextUtils.isEmpty(mBean.getRoom_seat_number())
                && showSelectBlind
                && !HnUserControl.getInstance().isMe(mUserId)) {
            if (mMySeatNumber > 0 && mMySeatNumber < 9 &&
                    Integer.parseInt(mBean.getRoom_seat_number()) > 0 && Integer.parseInt(mBean.getRoom_seat_number()) < 9) {
                mTvBlindSelect.setVisibility(View.VISIBLE);
            } else {
                mTvBlindSelect.setVisibility(View.GONE);
            }
        } else {
            mTvBlindSelect.setVisibility(View.GONE);
        }
        isHostSeat = "Y".equals(mBean.getOwner_host_flg()) ? true : false;
//        FrescoExtKt.setControllerDefUrl(mIvImg, mBean.getUser_avatar());
        FrescoExtKt.setControllerDefUrlNoPlace(mIvImg, mBean.getUser_avatar());
        if (!TextUtils.isEmpty(mBean.getUser_frame_source()) || !TextUtils.isEmpty(mBean.getUser_avatar_frame_svga())) {
            mIvHeadWear.setVisibility(View.VISIBLE);
            mIvHeadWear.loadUrl(mBean.getUser_frame_source(), mBean.getUser_avatar_frame_svga());
        } else {
            mIvHeadWear.setVisibility(View.INVISIBLE);
        }


        if (mBean.getUserShowNew()) {
            HnLevelUtil.setNewUserIcon(mTvName, mBean.getUser_agent_category(), mBean.getUser_gender());
        } else {
            HnLevelUtil.setNewUserIcon(mTvName, "", mBean.getUser_gender());
        }

        HnLevelUtil.setUserLevel(mIvCharmLv, mBean.getUser_charm_level(),
                mIvRichLv, mBean.getUser_rich_level(),
                mIvMedal, mBean.getUser_nobility_source(),
                mIvHeadTitle, mBean.getUser_title_source());
        mTvName.setText( HnColorfulNicknameUtil.buildNickname(mBean.getUser_nickname(), mBean.getUser_colorful_nickname()));
        mTvId.setText("ID:" + mBean.getUser_number());
        if (HnUserControl.getInstance().isGoodUserNumber(mBean.getUser_number(), "")) {
            mTvId.setLeftDrawable(R.drawable.icon_goodnumber_type);
        } else {
            mTvId.setLeftDrawable(0);
        }
        setFollowState(mBean.getUser_follow_flg());


        mData.clear();
        if (HnUserControl.getInstance().isMe(mUserId)) {
            if ("Y".equals(mBean.getRoom_seat_flg()) && !isHost) {
                //主播不能下麦
                mData.add(new HnRoomSetBean(R.drawable.icon_room_user_downmic, HnUiUtils.getString(R.string.down_mic_mine), UserDownMicMine));
            }
            if (isHostSeat && "Y".equals(mBean.getRoom_seat_flg())) {
                if (mBean.getRoom_seat_count_down_duration() > 0) {
                    mData.add(new HnRoomSetBean(R.drawable.icon_room_user_stop_timer, HnUiUtils.getString(R.string.count_down_cancel), UserMicTimer));
                } else {
                    mData.add(new HnRoomSetBean(R.drawable.icon_room_user_start_timer, HnUiUtils.getString(R.string.count_down), UserMicTimer));
                }
                if ("Y".equals(mBean.getRoom_heart_stat_open_flg())) {
                    mData.add(new HnRoomSetBean(R.drawable.icon_room_user_clear_heart, HnUiUtils.getString(R.string.clear_heartbeat), UserClearHeart));
                }
            }
        } else if (TtRoomConstans.userIsSuperAdmin(mBean.getOwner_role_flg())) {
            if ("Y".equals(mBean.getRoom_seat_flg())) {
                mData.add(new HnRoomSetBean(R.drawable.icon_room_user_downmic, HnUiUtils.getString(R.string.down_mic), UserDownMic));
            }
            if (isHostSeat && "Y".equals(mBean.getRoom_seat_flg())) {
                if (mBean.getRoom_seat_count_down_duration() > 0) {
                    mData.add(new HnRoomSetBean(R.drawable.icon_room_user_stop_timer, HnUiUtils.getString(R.string.count_down_cancel), UserMicTimer));
                } else {
                    mData.add(new HnRoomSetBean(R.drawable.icon_room_user_start_timer, HnUiUtils.getString(R.string.count_down), UserMicTimer));
                }
            }
            if ("Y".equals(mBean.getRoom_seat_flg()) && !"0".equals(mBean.getRoom_seat_number())) {
                if ("Y".equals(mBean.getRoom_seat_voice_flg())) {
                    mData.add(new HnRoomSetBean(R.drawable.icon_room_user_closemic, HnUiUtils.getString(R.string.close_mic), UserCloseMic));
                } else {
                    mData.add(new HnRoomSetBean(R.drawable.icon_room_user_openmic, HnUiUtils.getString(R.string.open_mic), UserCloseMic));
                }
            }
            if (isHostSeat) {
                if ("Y".equals(mBean.getRoom_seat_flg())) {
                    if ("Y".equals(mBean.getRoom_heart_stat_open_flg())) {
                        mData.add(new HnRoomSetBean(R.drawable.icon_room_user_clear_heart, HnUiUtils.getString(R.string.clear_heartbeat), UserClearHeart));
                    }
                }
            }
            if (!TtRoomConstans.userIsSuperOrOwner(mBean.getUser_role_flg())) {
                if ("Y".equals(mBean.getRoom_chat_forbidden_flg())) {
                    mData.add(new HnRoomSetBean(R.drawable.icon_room_cancle_shutup, HnUiUtils.getString(R.string.prohibit_to_speak_cancel), UserShutUp));
                } else {
                    mData.add(new HnRoomSetBean(R.drawable.icon_room_shutup, HnUiUtils.getString(R.string.prohibit_to_speak_set), UserShutUp));
                }
                mData.add(new HnRoomSetBean(R.drawable.icon_room_kick, HnUiUtils.getString(R.string.kick_out_room), UserKickOutRoom));
                if ("Y".equals(mBean.getRoom_black_flg())) {
                    mData.add(new HnRoomSetBean(R.drawable.icon_room_user_cancel_black, HnUiUtils.getString(R.string.room_black_cancel), UserBlack));
                } else {
                    mData.add(new HnRoomSetBean(R.drawable.icon_room_user_black, HnUiUtils.getString(R.string.room_black_set), UserBlack));
                }
            }

            if (TtRoomConstans.userIsAdmin(mBean.getUser_role_flg())) {
                mData.add(new HnRoomSetBean(R.drawable.icon_room_user_admin, HnUiUtils.getString(R.string.room_admin_cancel), UserAdmin));
            }
        } else if (TtRoomConstans.userIsOwner(mBean.getOwner_role_flg())) {
            if ("Y".equals(mBean.getRoom_seat_flg())) {
                mData.add(new HnRoomSetBean(R.drawable.icon_room_user_downmic, HnUiUtils.getString(R.string.down_mic), UserDownMic));
            } else {
                mData.add(new HnRoomSetBean(R.drawable.icon_room_user_upmic, HnUiUtils.getString(R.string.up_mic), UserDownMic));
            }
            if (isHostSeat && "Y".equals(mBean.getRoom_seat_flg())) {
                if (mBean.getRoom_seat_count_down_duration() > 0) {
                    mData.add(new HnRoomSetBean(R.drawable.icon_room_user_stop_timer, HnUiUtils.getString(R.string.count_down_cancel), UserMicTimer));
                } else {
                    mData.add(new HnRoomSetBean(R.drawable.icon_room_user_start_timer, HnUiUtils.getString(R.string.count_down), UserMicTimer));
                }
            }
            if ("Y".equals(mBean.getRoom_seat_flg()) && !"0".equals(mBean.getRoom_seat_number())) {
                if ("Y".equals(mBean.getRoom_seat_voice_flg())) {
                    mData.add(new HnRoomSetBean(R.drawable.icon_room_user_closemic, HnUiUtils.getString(R.string.close_mic), UserCloseMic));
                } else {
                    mData.add(new HnRoomSetBean(R.drawable.icon_room_user_openmic, HnUiUtils.getString(R.string.open_mic), UserCloseMic));
                }
            }
            if (isHostSeat) {
                if ("Y".equals(mBean.getRoom_seat_flg())) {
                    if ("Y".equals(mBean.getRoom_heart_stat_open_flg())) {
                        mData.add(new HnRoomSetBean(R.drawable.icon_room_user_clear_heart, HnUiUtils.getString(R.string.clear_heartbeat), UserClearHeart));
                    }
                }
            }

            if (!TtRoomConstans.userIsSuperOrOwner(mBean.getUser_role_flg())) {
                if ("Y".equals(mBean.getRoom_chat_forbidden_flg())) {
                    mData.add(new HnRoomSetBean(R.drawable.icon_room_cancle_shutup, HnUiUtils.getString(R.string.prohibit_to_speak_cancel), UserShutUp));
                } else {
                    mData.add(new HnRoomSetBean(R.drawable.icon_room_cancle_shutup, HnUiUtils.getString(R.string.prohibit_to_speak_set), UserShutUp));
                }
                mData.add(new HnRoomSetBean(R.drawable.icon_room_kick, HnUiUtils.getString(R.string.kick_out_room), UserKickOutRoom));
                if ("Y".equals(mBean.getRoom_black_flg())) {
                    mData.add(new HnRoomSetBean(R.drawable.icon_room_user_black, HnUiUtils.getString(R.string.room_black_cancel), UserBlack));
                } else {
                    mData.add(new HnRoomSetBean(R.drawable.icon_room_user_black, HnUiUtils.getString(R.string.room_black_set), UserBlack));
                }
            }
            if (TtRoomConstans.userIsAdmin(mBean.getUser_role_flg())) {
                mData.add(new HnRoomSetBean(R.drawable.icon_room_user_admin, HnUiUtils.getString(R.string.room_admin_cancel), UserAdmin));
            } else {
                mData.add(new HnRoomSetBean(R.drawable.icon_room_user_admin, HnUiUtils.getString(R.string.room_admin_set), UserAdmin));
            }
        } else if (TtRoomConstans.userIsAdmin(mBean.getOwner_role_flg())) {
            if (isHostSeat) {
                if ("Y".equals(mBean.getRoom_seat_flg())) {
                    mData.add(new HnRoomSetBean(R.drawable.icon_room_user_downmic, HnUiUtils.getString(R.string.down_mic), UserDownMic));
                    if (mBean.getRoom_seat_count_down_duration() > 0) {
                        mData.add(new HnRoomSetBean(R.drawable.icon_room_user_stop_timer, HnUiUtils.getString(R.string.count_down_cancel), UserMicTimer));
                    } else {
                        mData.add(new HnRoomSetBean(R.drawable.icon_room_user_start_timer, HnUiUtils.getString(R.string.count_down), UserMicTimer));
                    }
                } else {
                    mData.add(new HnRoomSetBean(R.drawable.icon_room_user_upmic, HnUiUtils.getString(R.string.up_mic), UserDownMic));
                }
                if ("Y".equals(mBean.getRoom_seat_flg()) && !"0".equals(mBean.getRoom_seat_number())) {
                    if ("Y".equals(mBean.getRoom_seat_voice_flg())) {
                        mData.add(new HnRoomSetBean(R.drawable.icon_room_user_closemic, HnUiUtils.getString(R.string.close_mic), UserCloseMic));
                    } else {
                        mData.add(new HnRoomSetBean(R.drawable.icon_room_user_openmic, HnUiUtils.getString(R.string.open_mic), UserCloseMic));
                    }
                }
                if ("Y".equals(mBean.getRoom_seat_flg())) {
                    if ("Y".equals(mBean.getRoom_heart_stat_open_flg())) {
                        mData.add(new HnRoomSetBean(R.drawable.icon_room_user_clear_heart, HnUiUtils.getString(R.string.clear_heartbeat), UserClearHeart));
                    }
                }
            } else if (TtRoomConstans.ROOM_CATE_ORDER.equals(mBean.getRoom_category())) {
                if ((TtRoomConstans.HOST_SEAT_NUMBER + "").equals(mBean.getRoom_seat_number())) {
                    mData.add(new HnRoomSetBean(R.drawable.icon_room_user_downmic, HnUiUtils.getString(R.string.down_mic), UserDownMic));
                }
            }
            if (!TtRoomConstans.userIsManage(mBean.getUser_role_flg())) {
                if ("Y".equals(mBean.getRoom_chat_forbidden_flg())) {
                    mData.add(new HnRoomSetBean(R.drawable.icon_room_cancle_shutup, HnUiUtils.getString(R.string.prohibit_to_speak_cancel), UserShutUp));
                } else {
                    mData.add(new HnRoomSetBean(R.drawable.icon_room_cancle_shutup, HnUiUtils.getString(R.string.prohibit_to_speak_set), UserShutUp));
                }
                mData.add(new HnRoomSetBean(R.drawable.icon_room_kick, HnUiUtils.getString(R.string.kick_out_room), UserKickOutRoom));
                if ("Y".equals(mBean.getRoom_black_flg())) {
                    mData.add(new HnRoomSetBean(R.drawable.icon_room_user_black, HnUiUtils.getString(R.string.room_black_cancel), UserBlack));
                } else {
                    mData.add(new HnRoomSetBean(R.drawable.icon_room_user_black, HnUiUtils.getString(R.string.room_black_set), UserBlack));
                }
            }
        }

        if (mData.size() == 0) {
            mRecycler.setVisibility(View.GONE);
        } else {
            if (isOnLive) {
                mRecycler.setVisibility(View.VISIBLE);
            } else {
                mRecycler.setVisibility(View.GONE);
            }
        }
        if (mAdapter != null) {
            mAdapter.notifyDataSetChanged();
        }

        mRecycler.setVisibility(isCp ? View.GONE : View.VISIBLE);
    }

    private void initContributionAdapter() {
        if (mBean.getUser_stars() == 0) {
            mContributionLevel.setVisibility(View.GONE);
        } else {
            mContributionLevel.setVisibility(View.VISIBLE);
            //初始化贡献等级List
            mContributionListAdapter = new CommRecyclerAdapter() {
                @Override
                protected void onBindView(BaseViewHolder holder, int position) {
                    ((ImageView) holder.getView(R.id.mLvIcon)).setImageResource(mContributionData.get(position));
                }

                @Override
                protected int getLayoutID(int position) {
                    return R.layout.item_contribution_list;
                }

                @Override
                public int getItemCount() {
                    return mContributionData.size();
                }
            };
            mContributionLevel.setLayoutManager(new HnLinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false));
            mContributionLevel.setAdapter(mContributionListAdapter);
            if (mBean.getUser_stars() > 0) {
                mContributionData.addAll(HnUserControl.getInstance().getContributionLevIcon(mBean.getUser_stars()));
            }
            mContributionListAdapter.notifyDataSetChanged();
        }
    }

    private void setFollowState(String followState) {
        if (mTvFollow == null) {
            return;
        }
        if ("Y".equals(followState)) {
            mTvFollow.setText("已关注");
            mTvFollow.setTextColor(ContextCompat.getColor(requireContext(), R.color.comm_text_color_black_s));
        } else {
            mTvFollow.setText("关注");
            mTvFollow.setTextColor(ContextCompat.getColor(requireContext(), R.color.comm_text_color_main));
        }
//        HnUserControl.getInstance().changeFollowState(getActivity(), mTvFollow, followState);
    }

    @Override
    public void requesting() {

    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        super.onDismiss(dialog);
        if (!TextUtils.isEmpty(mDecrypt)) {
            File file = new File(mDecrypt);
            if (file.exists()) {
                file.delete();
            }
        }
        mUserBiz = null;
        sDialog = null;
    }

    @Override
    public void requestSuccess(String type, String userId, Object obj) {
        if (getActivity() == null || mUserBiz == null) return;
        if (mUserBiz.RoomHostInviteUserMic.equals(type)) {
            //抱用户上麦
            mActivity.setTipDialog("邀请成功，等待接受", HnTipDialog.Builder.ICON_TYPE_SUCCESS, null);
            return;
        }
        if (mUserBiz.RoomLeaveMicSeat.equals(type)) {
            if (mListener != null) mListener.onClick(UserDownMicMine, mUserId);
            dialogDismiss();
        } else if (mUserBiz.RoomMicHeartCoinReset.equals(type)) {
            dialogDismiss();
        } else if (mUserBiz.RoomMicTimer.equals(type)) {
            HnRoomMicTimerModel model = (HnRoomMicTimerModel) obj;
            try {
                if (model.getD() != null) {
                    for (int i = 0; i < mData.size(); i++) {
                        if (UserMicTimer.equals(mData.get(i).getType())) {
                            if ("Y".equals(model.getD().getOpen_flg())) {
                                mBean.setRoom_seat_count_down_duration(model.getD().getCount_down_second());
                                mData.get(i).setImageBg(R.drawable.icon_room_user_stop_timer);
                                mData.get(i).setName(HnUiUtils.getString(R.string.count_down_cancel));
                            } else {
                                mBean.setRoom_seat_count_down_duration(0);
                                mData.get(i).setImageBg(R.drawable.icon_room_user_start_timer);
                                mData.get(i).setName(HnUiUtils.getString(R.string.count_down));
                            }
                            break;
                        }
                    }
                    if (mAdapter != null) mAdapter.notifyDataSetChanged();
                    dialogDismiss();
                }
            } catch (Exception e) {
            }
        } else {
            if (!mUserId.equals(userId)) return;
            if (mUserBiz.RoomKickOutUser.equals(type)) {
                if (mListener != null) mListener.onClick(UserKickOutRoom, mUserId);
                dialogDismiss();
                HnToastUtils.showToastShort("已踢出房间");
            } else if (mUserBiz.RoomSetUserAdmin.equals(type)) {
                int pos = Integer.parseInt(obj.toString());
                if (pos >= mData.size()) return;
                if (TtRoomConstans.userIsAdmin(mBean.getUser_role_flg())) {
                    mBean.setUser_role_flg(TtRoomConstans.ROOM_ROLE_NORMAL);
                    mData.remove(pos);
                    if (mAdapter != null) mAdapter.notifyDataSetChanged();
                } else {
                    mBean.setUser_role_flg(TtRoomConstans.ROOM_ROLE_ADMIN);
                    mData.get(pos).setName(HnUiUtils.getString(R.string.room_admin_cancel));
                    if (mAdapter != null) mAdapter.notifyItemChanged(pos);
                }
                if (mListener != null) mListener.onClick(UserAdmin, mUserId);
                dialogDismiss();
            } else if (mUserBiz.RoomSetUserBlack.equals(type)) {
                int pos = Integer.parseInt(obj.toString());
                if (pos >= mData.size()) return;
                if ("Y".equals(mBean.getRoom_black_flg())) {
                    mBean.setRoom_black_flg("N");
                    mData.get(pos).setName(HnUiUtils.getString(R.string.room_black_set));
                } else {
                    mBean.setRoom_black_flg("Y");
                    mData.get(pos).setName(HnUiUtils.getString(R.string.room_black_cancel));
                }
                if (mAdapter != null) mAdapter.notifyDataSetChanged();
                if (mListener != null) mListener.onClick(UserBlack, mUserId);
                dialogDismiss();
            } else if (mUserBiz.RoomHostInviteUserMic.equals(type)) {
                int pos = Integer.parseInt(obj.toString());
                if (pos >= mData.size()) return;
                mBean.setRoom_seat_voice_flg("Y");
                mData.set(pos, new HnRoomSetBean(R.drawable.icon_room_user_downmic, HnUiUtils.getString(R.string.down_mic), UserDownMic));
                if (mAdapter != null) mAdapter.notifyItemChanged(pos);
                if (mListener != null) mListener.onClick(UserCloseMic, mUserId);
                dialogDismiss();
            } else if (mUserBiz.RoomHostLeaveUserMic.equals(type)) {
                int pos = Integer.parseInt(obj.toString());
                if (pos >= mData.size()) return;
                mBean.setRoom_seat_flg("N");
                mData.set(pos, new HnRoomSetBean(R.drawable.icon_room_user_upmic, HnUiUtils.getString(R.string.up_mic), UserDownMic));
                if (mAdapter != null) mAdapter.notifyItemChanged(pos);
                if (mListener != null) mListener.onClick(UserCloseMic, mUserId);
                dialogDismiss();
            } else if (mUserBiz.RoomShutUpUser.equals(type)) {
                int pos = Integer.parseInt(obj.toString());
                if (pos >= mData.size()) return;
                if ("Y".equals(mBean.getRoom_chat_forbidden_flg())) {
                    mBean.setRoom_black_flg("N");
                    mData.get(pos).setName(HnUiUtils.getString(R.string.prohibit_to_speak_set));
                } else {
                    mBean.setRoom_black_flg("Y");
                    mData.get(pos).setName(HnUiUtils.getString(R.string.prohibit_to_speak_cancel));
                }
                if (mAdapter != null) mAdapter.notifyDataSetChanged();
                if (mListener != null) mListener.onClick(UserShutUp, mUserId);
                dialogDismiss();
            } else if (mUserBiz.RoomSetSeatHaveVoice.equals(type)) {
                int pos = Integer.parseInt(obj.toString());
                if (pos >= mData.size()) return;
                if ("Y".equals(mBean.getRoom_seat_voice_flg())) {
                    mBean.setRoom_seat_voice_flg("N");
                    mData.set(pos, new HnRoomSetBean(R.drawable.icon_room_user_openmic, HnUiUtils.getString(R.string.open_mic), UserCloseMic));
                } else {
                    mBean.setRoom_seat_voice_flg("Y");
                    mData.set(pos, new HnRoomSetBean(R.drawable.icon_room_user_closemic, HnUiUtils.getString(R.string.close_mic), UserCloseMic));
                }
                if (mAdapter != null) mAdapter.notifyItemChanged(pos);
                dialogDismiss();
            } else if (mUserBiz.BlindSelectUser.equals(type)) {
                dialogDismiss();
            }
        }

    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (getActivity() == null || mUserBiz == null) return;

        HnToastUtils.showToastShort(msg);

    }


}
