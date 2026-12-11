package com.yuyin.live.ui.chat.dialog;

import com.hn.library.utils.HnColorfulNicknameUtil;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;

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
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.recycler.HnMeaHorizontalRecyclerView;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.view.HnHeadWearContainerView;
import com.hn.library.view.edit.HnSkinTextView;
import com.hn.library.view.roundbutton.RoundButton;
import com.lzy.okgo.OkGo;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAVideoEntity;
import com.reslibrarytwo.bean.HnChatFriendMsgBean;
import com.hn.library.utils.HnLevelUtil;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnFollowModel;
import com.reslibrarytwo.model.HnUserMessageDetailModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.hn.library.ext.SVGALoadUtilKt;
import com.yuyin.live.room.activity.HnRoomReportActivity;
import com.yuyin.live.room.dialog.msg.HnRoomMsgChatDialog;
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
public class HnUserMsgDialog extends AppCompatDialogFragment {
    public static final String UserAtUser = "atUser";


    private static HnUserMsgDialog sDialog;
    @BindView(R.id.mIvImg)
    FrescoImageView mIvImg;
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
    @BindView(R.id.mIvHeadWear)
    HnHeadWearContainerView mIvHeadWear;
    @BindView(R.id.mTvAtUser)
    TextView mTvAtUser;
    @BindView(R.id.mViewAt)
    View mViewAt;
    @BindView(R.id.mViewChat)
    View mViewChat;
    @BindView(R.id.mTvChat)
    TextView mTvChat;
    @BindView(R.id.mTvSendGift)
    TextView mTvSendGift;
    @BindView(R.id.mViewSendGift)
    View mViewSendGift;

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
    private String mDecrypt;

    @BindView(R.id.mContributionLevel)
    HnMeaHorizontalRecyclerView mContributionLevel;
    private CommRecyclerAdapter mContributionListAdapter;
    //积分兑换等级icon
    private List<Integer> mContributionData = new ArrayList<>();

    private BaseActivity mActivity;
    private String mUserId, mRoomId;
    private HnUserMessageDetailModel.DBean mBean;
    private Unbinder mUnbinder;

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (mUnbinder != null) mUnbinder.unbind();
    }

    public static HnUserMsgDialog newInstance(HnUserMessageDetailModel.DBean bean, String userId, String roomId) {
        Bundle args = new Bundle();
        sDialog = new HnUserMsgDialog();
        args.putString("userId", userId);
        args.putString("roomId", roomId);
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
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        mUserId = getArguments().getString("userId");
        mRoomId = getArguments().getString("roomId");
        mBean = (HnUserMessageDetailModel.DBean) getArguments().getSerializable("bean");

        View view = View.inflate(mActivity, R.layout.dialog_room_user_msg, null);
        mUnbinder = ButterKnife.bind(this, view);
        mTvSendGift.setVisibility(View.GONE);
        mViewSendGift.setVisibility(View.GONE);


        if (HnUserControl.getInstance().isMe(mUserId)) {
            mViewChat.setVisibility(View.GONE);
            mTvChat.setVisibility(View.GONE);
            mViewAt.setVisibility(View.GONE);
            mTvAtUser.setVisibility(View.GONE);
            mTvFollow.setVisibility(View.GONE);
        }

        if("Y".equals(HnUserControl.getInstance().getUserInfo().getUser_teenagers_flg())){
            mTvChat.setVisibility(View.GONE);
        }
        mTvBlindSelect.setVisibility(View.GONE);

        mTvAtUser.setText("@Ta");
        initAdapter();

        mRecycler.setVisibility(View.GONE);
        setMessage();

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

    private void initAdapter() {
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


    private OnUserMsgClickListener mListener;

    public interface OnUserMsgClickListener {
        void onClick(String type, String userId);
    }

    public HnUserMsgDialog setOnUserMsgClickListener(OnUserMsgClickListener listener) {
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
    private boolean isChecking = false;
    @Override
    public void onStop() {
        super.onStop();
        isChecking = false;
        OkGo.cancelTag(OkGo.getInstance().getOkHttpClient(), "strangerMsg");
    }
    @OnClick({R.id.mTvReport, R.id.mIvImg, R.id.mTvFollow, R.id.mTvAtUser, R.id.mTvChat})
    public void onViewClicked(View view) {
        switch (view.getId()) {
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
                                        ), mBean.getUserShowNew(), mRoomId, true)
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
                if (mBean != null)
                    HnUserHomeActivity.luncher(mActivity, mUserId);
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
                if ("N".equals(state)) {
                    HnFollowModel model = (HnFollowModel) obj;
                    HnUserControl.getInstance().setCollectRoom(mActivity, model.getD().getRoom_collect_flg(), model.getD().getRoom_id());
                }
            }

            @Override
            public void onError(int errCode, String msg) {
                if (getActivity() == null) return;
                HnToastUtils.showToastShort(msg);
            }
        });


    }

    private void initContributionAdapter() {
        if (mBean.getUser_stars() == 0) {
            mContributionLevel.setVisibility(View.GONE);
        } else {
            mContributionLevel.setVisibility(View.VISIBLE);
            mContributionData.clear();
            mContributionData.addAll(HnUserControl.getInstance().getContributionLevIcon(mBean.getUser_stars()));
            mContributionListAdapter.notifyDataSetChanged();
        }
    }

    private void setMessage() {
        if (mBean == null) {
            dialogDismiss();
            return;
        }

        initContributionAdapter();


        if (mBean.getUserShowNew()) {
            HnLevelUtil.setNewUserIcon(mTvName, mBean.getUser_agent_category(), mBean.getUser_gender());
        } else {
            HnLevelUtil.setNewUserIcon(mTvName, "", mBean.getUser_gender());
        }
            if(!TextUtils.isEmpty(mBean.getUser_frame_source())||!TextUtils.isEmpty(mBean.getUser_avatar_frame_svga())){
                mIvHeadWear.setVisibility(View.VISIBLE);
                mIvHeadWear.loadUrl( mBean.getUser_frame_source(),mBean.getUser_avatar_frame_svga());
            }else {
                mIvHeadWear.setVisibility(View.INVISIBLE);
            }

//        FrescoExtKt.setControllerDefUrl(mIvImg, mBean.getUser_avatar());
        FrescoExtKt.setControllerDefUrlNoPlace(mIvImg, mBean.getUser_avatar());
    /*    Glide.with(getActivity())
                .load(NetConstant.setImageUri(mBean.getUser_avatar()))
                .placeholder(R.drawable.default_head_max)
                .error(R.drawable.default_head_max)
                .crossFade()
                .transform(new GlideCircleTransform(getActivity()))
                .into(mIvImg);*/

        HnLevelUtil.setUserLevel(mIvCharmLv, mBean.getUser_charm_level(),
                mIvRichLv, mBean.getUser_rich_level(),
                mIvMedal, mBean.getUser_nobility_source(),
                mIvHeadTitle, mBean.getUser_title_source()
        );
        mTvName.setText( HnColorfulNicknameUtil.buildNickname(mBean.getUser_nickname(), mBean.getUser_colorful_nickname()));

        setFollowState(mBean.getUser_follow_flg());
        mTvId.setText("ID:" + mBean.getUser_number());
        if (HnUserControl.getInstance().isGoodUserNumber(mBean.getUser_number(), "")) {
            mTvId.setLeftDrawable(R.drawable.icon_goodnumber_type);
        } else {
            mTvId.setLeftDrawable(0);
        }


    }

    private void setFollowState(String followState) {
        if (mTvFollow == null) {
            return;
        }
        if ("Y".equals(followState)) {
            mTvFollow.setText("已关注");
        } else {
            mTvFollow.setText("关注");
        }
//        HnUserControl.getInstance().changeFollowState(getActivity(), mTvFollow, followState);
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
        sDialog = null;
    }


}
