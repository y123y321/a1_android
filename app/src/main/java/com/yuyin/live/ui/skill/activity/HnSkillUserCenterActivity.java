package com.yuyin.live.ui.skill.activity;

import com.hn.library.utils.HnColorfulNicknameUtil;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.coorchice.library.SuperTextView;
import com.google.gson.Gson;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnConstants;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUserControl;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.FlowLayoutManager;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.DateUtils;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.view.image.HnImageView;
import com.hn.library.recycler.HnMeaRecyclerView;
import com.hn.library.view.edit.HnSkinTextView;
import com.rance.chatui.enity.IMMessageImpl;
import com.rance.chatui.enity.MessageBuilder;
import com.rance.chatui.enity.MessageInfo;
import com.rance.chatui.enity.MessageType;
import com.rance.chatui.imsdk.ChatSendMessageUtil;
import com.rance.chatui.util.MediaManager;
import com.reslibrarytwo.bean.HnChatFriendMsgBean;
import com.reslibrarytwo.bean.HnGiftSendSucceccBean;
import com.reslibrarytwo.event.HnGiftEvent;
import com.reslibrarytwo.event.HnSendMsgUpdataMsgListEvent;
import com.hn.library.utils.HnLevelUtil;
import com.reslibrarytwo.model.HnFollowModel;
import com.reslibrarytwo.model.HnSkillCommentListModel;
import com.reslibrarytwo.model.HnSkillDetailModel;
import com.tencent.imsdk.v2.V2TIMMessage;
import com.yuyin.live.R;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.chat.activity.HnChatActivity;
import com.yuyin.live.ui.community.activity.HnCommunityLookMaxImageActivity;
import com.yuyin.live.ui.skill.adapter.HnSkillCommentTipTabAdapter;
import com.yuyin.live.ui.skill.adapter.HnSkillUserCenterCommentAdapter;
import com.yuyin.live.biz.HnSkillBiz;
import com.yuyin.live.ui.gift.dialog.HnGiftDialog;
import com.yuyin.live.ui.gift.dialog.HnGiftWallDialog;
import com.yuyin.live.ui.gift.HnOnSendGiftListener;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;

/**
 */

public class HnSkillUserCenterActivity extends BaseActivity implements BaseRequestStateListener, HnOnSendGiftListener {


    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mLlFuntion)
    LinearLayout mLlFuntion;
    @BindView(R.id.mLoadingLayout)
    HnLoadingLayout mLoadingLayout;
    private String mUserId, mSkillId;


    private List<String> mImageData = new ArrayList<>();
    private List<HnSkillCommentListModel.DBean.ListBean> mData = new ArrayList<>();
    private HnSkillUserCenterCommentAdapter mAdapter;
    private HnSkillCommentTipTabAdapter mCommTipAdapter;
    private List<HnSkillDetailModel.DBean.EvaluateTitleListBean> mCommTipData = new ArrayList<>();
    private HnSkillDetailModel.DBean mDetailBean;
    private int mPage = 1;
    private HnSkillBiz mSkillBiz;
    private ViewHolder mHolder;
    private String mCommTip = "全部";

    private boolean isPlayVoice = false;
    private boolean isPlayPause = false;

    public static void luncher(Context activity, String uid, String skillId) {
        activity.startActivity(new Intent(activity, HnSkillUserCenterActivity.class)
                .putExtra("uid", uid).putExtra("skillId", skillId));
    }

    public static void luncher(Context activity, String uid, String skillId,String skillName) {
        activity.startActivity(
                new Intent(activity, HnSkillUserCenterActivity.class)
                        .putExtra("uid", uid)
                        .putExtra("skillId", skillId)
                        .putExtra("skillName", skillName)
        );
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_skill_user_center;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        String skillName = getIntent().getStringExtra("skillName");
        if (TextUtils.isEmpty(skillName)){
            setTitle(R.string.skills_qualification);
        }else {
            setTitle(skillName + "");
        }

        setShowBack(true);
        setColorStatue(R.color.main_color, true);
        setToolbarColor(R.color.main_color);
        setContentLayoutColor(R.color.main_color);
        mUserId = getIntent().getStringExtra("uid");
        mSkillId = getIntent().getStringExtra("skillId");
        mSkillBiz = new HnSkillBiz(this);
        mSkillBiz.setListener(this);
        initListener();
        mLlFuntion.setVisibility(HnUserControl.getInstance().isMe(mUserId) ? View.GONE : View.VISIBLE);
        mLoadingLayout.setEmptyText(HnUiUtils.getString(R.string.now_now_skill_center));

    }

    private void initListener() {

        setLoadViewState(HnLoadingLayout.Loading, mLoadingLayout);
        mLoadingLayout.setOnReloadListener(v -> {
            mPage = 1;
            getInitData();
        });

        mRecycler.setHasFixedSize(true);
        mRecycler.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        mAdapter = new HnSkillUserCenterCommentAdapter(mData);
        mRecycler.setAdapter(mAdapter);


        View mheadView = getLayoutInflater().inflate(R.layout.head_skill_user_center_layout, null);
        mHolder = new ViewHolder(mheadView);
        setShowSubTitle(!HnUserControl.getInstance().isMe(mUserId) );
        mAdapter.addHeaderView(mheadView);
        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(() -> {
            mPage += 1;
            getCommentData();
        });
        mAdapter.setOnItemClickListener((adapter, view, position) -> {
            if (position >= mData.size()) return;

        });
        mHolder.mIvHead.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                HnUserHomeActivity.luncher(HnSkillUserCenterActivity.this, mUserId);
            }
        });
        mHolder.mIvSkillBg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isFinishing() || mDetailBean == null || TextUtils.isEmpty(mDetailBean.getTechnician_screenshot()))
                    return;
                mImageData.clear();
                mImageData.add(mDetailBean.getTechnician_screenshot());
                HnCommunityLookMaxImageActivity.luncher(HnSkillUserCenterActivity.this, mImageData, 0);
            }
        });
        mSubtitle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (mDetailBean == null) return;
                mSubtitle.setEnabled(false);
                HnUserControl.getInstance().setFollowState(mUserId, mDetailBean.getUser_follow_flg(), new HnUserControl.OnUserFollowListener() {
                    @Override
                    public void onSuccess(String uid, String state, Object obj) {
                        if (isFinishing() || !mUserId.equals(uid)) return;
                        if (mSubtitle != null)mSubtitle.setEnabled(true);
                        if ("Y".equals(state)) {
                            mDetailBean.setUser_follow_flg("N");
                        } else {
                            mDetailBean.setUser_follow_flg("Y");
                        }
                        setFollowState();
                        if ("N".equals(state)) {
                            HnFollowModel model = (HnFollowModel) obj;
                            HnUserControl.getInstance().setCollectRoom(HnSkillUserCenterActivity.this, model.getD().getRoom_collect_flg(), model.getD().getRoom_id());
                        }
                    }

                    @Override
                    public void onError(int errCode, String msg) {
                        if (isFinishing()) return;
                        if (mSubtitle!= null) mSubtitle.setEnabled(true);
                        HnToastUtils.showToastShort(msg);
                    }
                });
            }
        });
        mHolder.mRlSkillVoice.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (HnPrefUtils.getBoolean(HnConstants.Setting.IS_IN_CALL_VOICE, false)) {
                    HnToastUtils.showCenterToast("当前正在通话中，结束通话再来吧");
                    return;
                }
                if (mDetailBean == null || TextUtils.isEmpty(mDetailBean.getTechnician_voice_intro()))
                    return;
                if (isPlayVoice && !isPlayPause) {
                    isPlayPause = true;
                    if (mHolder.mIvVoicePlay != null)
                        mHolder.mIvVoicePlay.setImageResource(R.drawable.icon_skill_voice_play);
                    if (mHolder.mIvVoiceAnim != null)
                       FrescoExtKt.setControllerDefRes( mHolder.mIvVoiceAnim,R.drawable.icon_white_wave_gif_big_1);
                    MediaManager.pause();
                } else {
                    if (isPlayPause) {
                        isPlayPause = false;
                        if (mHolder.mIvVoicePlay != null)
                            mHolder.mIvVoicePlay.setImageResource(R.drawable.icon_skill_voice_pause);
                        FrescoExtKt.setControllerDefRes(mHolder.mIvVoiceAnim ,R.drawable.icon_white_wave_gif_big,FrescoExtKt.Width_Size_Min);
                        MediaManager.resume();
                    } else {
                        isPlayVoice = true;
                        isPlayPause = false;
                        if (mHolder.mIvVoicePlay != null)
                            mHolder.mIvVoicePlay.setImageResource(R.drawable.icon_skill_voice_pause);
                        FrescoExtKt.setControllerDefRes(mHolder.mIvVoiceAnim ,R.drawable.icon_white_wave_gif_big,FrescoExtKt.Width_Size_Min);
                        MediaManager.playSound(mDetailBean.getTechnician_voice_intro(), mp -> {
                            isPlayPause = false;
                            isPlayVoice = false;
                            if (mHolder.mIvVoiceAnim != null)
                                FrescoExtKt.setControllerDefRes( mHolder.mIvVoiceAnim,R.drawable.icon_white_wave_gif_big_1);
                            if (mHolder.mIvVoicePlay != null)
                                mHolder.mIvVoicePlay.setImageResource(R.drawable.icon_skill_voice_play);
                        });
                    }
                }

            }
        });


        mCommTipAdapter = new HnSkillCommentTipTabAdapter(mCommTipData);
        mHolder.mCommTabRecycler.setLayoutManager(new FlowLayoutManager());
        mHolder.mCommTabRecycler.setAdapter(mCommTipAdapter);
        mCommTipAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (position >= mCommTipData.size()) return;
                mCommTipAdapter.setSelect(position);
                mCommTip = mCommTipData.get(position).getTechnician_evaluate_title_name();
                mPage = 1;
                getCommentData();
            }
        });
    }

    @Override
    public void getInitData() {
        mSkillBiz.getUserSkillDetail(mSkillId,"N");
    }

    private void getCommentData() {
        mSkillBiz.getUserSkillComment(mCommTip, mSkillId, mPage);
    }


    @OnClick({R.id.mTvChat, R.id.mTvGift, R.id.mTvOrders})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvChat:
                if (mDetailBean == null) return;
                HnChatActivity.luncher(this, new HnChatFriendMsgBean(mUserId,
                        mDetailBean.getUser_avatar(),
                        mDetailBean.getUser_nickname()/* ,
                       mDetailBean.getUser_frame_source(),
                        mDetailBean.getUser_bubble_info()*/
                ), false);
                break;
            case R.id.mTvGift:
                if (mDetailBean == null) return;
                HnGiftDialog.newInstance(null, mUserId, mDetailBean.getUser_nickname(),
                        mDetailBean.getUser_avatar(), null, HnGiftDialog.SendUser, false).setOnSendGiftListener(this).show(getSupportFragmentManager(), "gift");
                break;
            case R.id.mTvOrders:
                HnSkillSureOrderActivity.luncher(this, mUserId, mSkillId);
                break;
        }
    }


    private void setUserMessage() {
        if (isFinishing() || mDetailBean == null || mHolder == null) return;
        FrescoExtKt.setControllerDefUrl(mHolder.mIvHead, mDetailBean.getUser_avatar());
        if(TextUtils.isEmpty(mDetailBean.getTechnician_screenshot())){
            mHolder.mIvSkillBg.setVisibility(View.GONE);
        }else {
            mHolder.mIvSkillBg.setVisibility(View.VISIBLE);
            FrescoExtKt.setControllerOriginal(mHolder.mIvSkillBg, mDetailBean.getTechnician_screenshot());
        }
        mHolder.mTvName.setText( HnColorfulNicknameUtil.buildNickname(mDetailBean.getUser_nickname(), mDetailBean.getUser_colorful_nickname()));
        mHolder.mTvSexAndAge.setSelected(!HnConstants.BOY.equals(mDetailBean.getUser_gender()));
        mHolder.mTvSexAndAge.setText(DateUtils.getAge(mDetailBean.getUser_birth() + "") + "");

        if("Y".equals(mDetailBean.getUser_online_flg())){
            mHolder.mTvOnlineState.setVisibility(View.VISIBLE);
        }else {
            mHolder.mTvOnlineState.setVisibility(View.GONE);
        }
        HnLevelUtil.setRichLevel(mHolder.mIvRichLv, mDetailBean.getUser_rich_level());
        HnLevelUtil.setCharmLevel(mHolder.mIvCharmLv, mDetailBean.getUser_charm_level());

        HnLevelUtil.setUserLevel(mHolder.mIvCharmLv, mDetailBean.getUser_charm_level(),
                mHolder.mIvRichLv, mDetailBean.getUser_rich_level(),
                mHolder.mIvMedal, mDetailBean.getUser_nobility_source());
        setFollowState();
        mHolder.mTvSkillName.setText(mDetailBean.getSkill_name());
        if (TextUtils.isEmpty(mDetailBean.getTechnician_title())) {
            mHolder.mTvLv.setVisibility(View.GONE);
        } else {
            mHolder.mTvLv.setVisibility(View.VISIBLE);
            mHolder.mTvLv.setText(mDetailBean.getTechnician_title());
        }
        mHolder.mTvSkillPrice.setText(mDetailBean.getTechnician_coin());
        mHolder.mTvCoinName.setText(String.format("%1s起" ,HnAppConfigUtil.getDiamondName()));
        mHolder.mTvGrade.setText(String.format("好评率%1s%2s",mDetailBean.getPraise(),"%"));
        mHolder.mTvOrderNum.setText(String.format("接单数%1s",mDetailBean.getTechnician_order_number()));
        mHolder.mTvLong.setText(mDetailBean.getTechnician_voice_duration() + "''");
        if (TextUtils.isEmpty(mDetailBean.getTechnician_intro())) {
            mHolder.mTvSkillIntro.setVisibility(View.GONE);
        } else {
            mHolder.mTvSkillIntro.setVisibility(View.VISIBLE);
            mHolder.mTvSkillIntro.setText(mDetailBean.getTechnician_intro());
        }
    }

    private void setFollowState() {
        if (isFinishing() || mDetailBean == null || mHolder == null) return;
//        if ("Y".equals(mDetailBean.getUser_follow_flg())){
//            setShowSubTitle(false);
//        }else{
//            setShowSubTitle(true);
//        }
        setSubLeftDrawable("Y".equals(mDetailBean.getUser_follow_flg())?R.drawable.icon_userhome_follow_black:R.drawable.icon_userhome_unfollow_black);
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mSkillBiz == null) return;
        if (mSkillBiz.SkillUserSkillDetail.equals(type)) {
            HnSkillDetailModel model = (HnSkillDetailModel) obj;
            if (model.getD() == null) {
                  
                setLoadViewState(HnLoadingLayout.Empty, mLoadingLayout);
                setNetwork(mLoadingLayout);
            } else {
                mDetailBean = model.getD();
                setUserMessage();
                if (Integer.parseInt(model.getD().getEvaluate_count()) == 0) {
                      
                    showEmptyView();
                    HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
                } else {
                    mCommTipData.clear();
                    mCommTipData.add(new HnSkillDetailModel.DBean.EvaluateTitleListBean("全部", model.getD().getEvaluate_count()));
                    if (model.getD().getEvaluate_title_list() != null || model.getD().getEvaluate_title_list().size() > 0) {
                        mCommTipData.addAll(model.getD().getEvaluate_title_list());
                    }
                    if (mCommTipAdapter != null) mCommTipAdapter.notifyDataSetChanged();
                    mCommTip = mCommTipData.get(0).getTechnician_evaluate_title_name();
                    mPage = 1;
                    getCommentData();
                }

                if("N".equals(response)){
                    mLoadingLayout.postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            if(isFinishing())return;
                            HnUserControl.getInstance().sayHi(HnUserControl.getInstance().SAYHI_Type_Technician,"",mSkillId,"");
                        }
                    },mDetailBean.getSay_hi_stay_duration()*1000);
                }
            }

        } else if (mSkillBiz.SkillUserSkillComment.equals(type)) {
              
            HnSkillCommentListModel model = (HnSkillCommentListModel) obj;
            if (mPage == 1) mData.clear();
            if (model == null || model.getD() == null || model.getD().getList() == null) {
            } else {
                mData.addAll(model.getD().getList());
            }
            mAdapter.notifyDataSetChanged();
            showEmptyView();
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mSkillBiz == null) return;
        if (mSkillBiz.SkillUserSkillDetail.equals(type)) {
              
            setLoadViewState(HnLoadingLayout.Empty, mLoadingLayout);
            setNetwork(mLoadingLayout);
        } else if (mSkillBiz.SkillUserSkillComment.equals(type)) {
              
            showEmptyView();
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
        }
    }

    /**
     * 没有直播列表数据时调用
     */
    public synchronized void showEmptyView() {
        setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
        if (mData == null || mData.size() < 1) {
            if (mHolder != null && mHolder.llEmptyView != null){
                mHolder.llEmptyView.setVisibility(View.VISIBLE);
                FrescoExtKt.setControllerDefRes(mHolder.empty_img,R.drawable.icon_def_empty);
            }
        } else {
            if (mHolder != null && mHolder.llEmptyView != null)
                mHolder.llEmptyView.setVisibility(View.GONE);
        }
        setNetwork(mLoadingLayout);

    }



    @Override
    public void onSuccess(HnGiftSendSucceccBean bean) {
        if (isFinishing()) return;
        HnToastUtils.showCenterToast(HnUiUtils.getString(R.string.send_gift_success));
        if (HnUserControl.getInstance().isMe(mUserId)) return;
        if (mDetailBean == null) return;
        IMMessageImpl giftMessage = MessageBuilder.createGiftMessage(mUserId, MessageType.P2P, bean);
        giftMessage.setReadType(MessageType.READ_NORAML);
        giftMessage.setToUser(new IMMessageImpl.UserBean(mDetailBean.getUser_avatar(), mUserId, mDetailBean.getUser_nickname()));
        giftMessage.setFromUser(new IMMessageImpl.UserBean(HnUserControl.getInstance().getUserAvatar(), HnUserControl.getInstance().getUserId(), HnUserControl.getInstance().getUserName()));

        MessageInfo messageInfo = new MessageInfo(giftMessage);
        ChatSendMessageUtil.getInstence().sendP2PMessage(mUserId, messageInfo, true, new ChatSendMessageUtil.OnMessageSendListener() {
            @Override
            public void onSuccess(MessageInfo messageInfo, V2TIMMessage msg, String isStranger) {

            }

            @Override
            public void onFailure(int code, String desc, V2TIMMessage msg, MessageInfo messageInfo, boolean forbid) {
                messageInfo.getImMessage().setTime(msg.getTimestamp());
                HnSendMsgUpdataMsgListEvent mSendMsg = new HnSendMsgUpdataMsgListEvent(messageInfo.getImMessage().getToUser().getUser_avatar(),
                        messageInfo.getImMessage().getToUser().getUser_nickname(), messageInfo.getImMessage().getTime(),
                        messageInfo.getContent(), mUserId);
                mSendMsg.setContent("送了" + messageInfo.getImMessage().getGift().getGiftNum() + "个" + messageInfo.getImMessage().getGift().getGiftName());
                EventBus.getDefault().post(mSendMsg);
            }
        });

    }

    @Override
    public void onWall(String mRoomOrPostId, String mUserId, String mUserName, String mUserAvater, ArrayList<TtEnterRoomMessageModel.DBean.RoomSeatBean> mMicData, String mSendType, boolean mPublicChat, boolean mInRoom, HnGiftEvent mSelectGift) {
        HnGiftWallDialog.newInstance(mRoomOrPostId,mUserId,mUserName,mUserAvater,mMicData,mSendType,mPublicChat,mInRoom,mSelectGift).setOnSendGiftListener(this)
                .show(getSupportFragmentManager(), "");
    }

    static class ViewHolder {
        @BindView(R.id.mIvHead)
        FrescoImageView mIvHead;
        @BindView(R.id.mTvName)
        HnSkinTextView mTvName;
        @BindView(R.id.mTvOnlineState)
        SuperTextView mTvOnlineState;
        @BindView(R.id.mIvSkillBg)
        FrescoImageView mIvSkillBg;
        @BindView(R.id.mTvSkillName)
        TextView mTvSkillName;
        @BindView(R.id.mTvLv)
        TextView mTvLv;
        @BindView(R.id.mTvCoinName)
        TextView mTvCoinName;
        @BindView(R.id.mTvSkillPrice)
        TextView mTvSkillPrice;
        @BindView(R.id.mIvVoicePlay)
        HnImageView mIvVoicePlay;
        @BindView(R.id.mIvVoiceAnim)
        FrescoImageView mIvVoiceAnim;
        @BindView(R.id.mTvLong)
        TextView mTvLong;
        @BindView(R.id.mRlSkillVoice)
        LinearLayout mRlSkillVoice;
        @BindView(R.id.mTvSkillIntro)
        TextView mTvSkillIntro;
        @BindView(R.id.llEmptyView)
        LinearLayout llEmptyView;
        @BindView(R.id.empty_img)
        FrescoImageView empty_img;
        @BindView(R.id.mTvGrade)
        TextView mTvGrade;
        @BindView(R.id.mTvOrderNum)
        TextView mTvOrderNum;
        @BindView(R.id.mCommTabRecycler)
        HnMeaRecyclerView mCommTabRecycler;
        @BindView(R.id.mIvRichLv)
        ImageView mIvRichLv;
        @BindView(R.id.mIvCharmLv)
        ImageView mIvCharmLv;
        @BindView(R.id.mTvSexAndAge)
        TextView mTvSexAndAge;
        @BindView(R.id.mIvMedal)
        FrescoImageView mIvMedal;

        ViewHolder(View view) {
            ButterKnife.bind(this, view);
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        MediaManager.pause();
        HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
        MediaManager.release();
        isPlayPause = false;
        isPlayVoice = false;
        if (mHolder != null && mHolder.mIvVoiceAnim != null) {
            FrescoExtKt.setControllerDefRes( mHolder.mIvVoiceAnim,R.drawable.icon_white_wave_gif_big_1);
        }
        if (mHolder != null && mHolder.mIvVoicePlay != null) {
            mHolder.mIvVoicePlay.setImageResource(R.drawable.icon_skill_voice_play);
        }
    }
}
