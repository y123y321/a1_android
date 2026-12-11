package com.yuyin.live.ui.userhome.activity;

import com.hn.library.utils.HnColorfulNicknameUtil;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.google.gson.Gson;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.control.HnUserControl;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnLevelUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.view.edit.HnSkinTextView;
import com.rance.chatui.enity.IMMessageImpl;
import com.rance.chatui.enity.MessageBuilder;
import com.rance.chatui.enity.MessageInfo;
import com.rance.chatui.enity.MessageType;
import com.rance.chatui.imsdk.ChatSendMessageUtil;
import com.reslibrarytwo.bean.HnGiftSendSucceccBean;
import com.reslibrarytwo.event.HnGiftEvent;
import com.reslibrarytwo.event.HnSendMsgUpdataMsgListEvent;
import com.reslibrarytwo.model.HnRankModel;
import com.tencent.imsdk.v2.V2TIMMessage;
import com.yuyin.live.R;
import com.yuyin.live.ui.userhome.adapter.HnUserHomeGuardAdapter;
import com.yuyin.live.ui.gift.dialog.HnGiftDialog;
import com.yuyin.live.ui.gift.dialog.HnGiftWallDialog;
import com.yuyin.live.ui.gift.HnOnSendGiftListener;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;
import com.yuyin.live.ui.userrank.HnRankBiz;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;

public class HnUserHomeGuardActivity extends BaseActivity implements HnOnSendGiftListener, BaseRequestStateListener {

    @BindView(R.id.mViewTop)
    View mViewTop;
    @BindView(R.id.recyclerview)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;
    @BindView(R.id.mTvMyRankNum)
    TextView mTvMyRankNum;
    @BindView(R.id.mIvMyHead)
    FrescoImageView mIvMyHead;
    @BindView(R.id.mTvMyName)
    TextView mTvMyName;
    @BindView(R.id.mIvMobileNumber)
    ImageView mIvMobileNumber;
    @BindView(R.id.mIvMedal)
    FrescoImageView mIvMedal;
    @BindView(R.id.mIvRichLv)
    ImageView mIvRichLv;
    @BindView(R.id.mIvCharmLv)
    ImageView mIvCharmLv;
    @BindView(R.id.mRlMine)
    RelativeLayout mRlMine;

    private String mUserName, mUserId, mUserAvatar;
    private Gson mGson;

    private HnUserHomeGuardAdapter mAdapter;
    private List<HnRankModel.DBean.RankBean> mData = new ArrayList<>();
    private List<HnRankModel.DBean.RankBean> mHeadData = new ArrayList<>();
    private View mHeadView;
    private HnRankBiz mRankBiz;
    private ViewHolder mHeadHolder;

    public static void luncher(Activity activity, String userName, String userId, String userAvatar) {
        activity.startActivity(new Intent(activity, HnUserHomeGuardActivity.class)
                .putExtra("userName", userName)
                .putExtra("userId", userId)
                .putExtra("userAvatar", userAvatar));
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_user_home_guard;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setImmersionStatue();
        setShowTitleBar(false);
        addLinearStatusBar(mViewTop);
        mUserAvatar = getIntent().getStringExtra("userAvatar");
        mUserId = getIntent().getStringExtra("userId");
        mUserName = getIntent().getStringExtra("userName");
        mRankBiz = new HnRankBiz(this);
        mRankBiz.setListener(this);
        mLoadLayout.setStatus(HnLoadingLayout.Loading);
        initAdapter();
        setMyMessage();
    }

    private void initAdapter() {
        //适配器
        mAdapter = new HnUserHomeGuardAdapter(mData);
        mRecycler.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        mRecycler.setAdapter(mAdapter);

        mHeadView = getLayoutInflater().inflate(R.layout.layout_userhome_guard_rank_head, null);
        mHeadHolder=new ViewHolder(mHeadView);

        mAdapter.addHeaderView(mHeadView);
        mAdapter.setOnItemClickListener((adapter, view, position) -> {
            if (position >= mData.size()) return;
            if (!"N".equals(mData.get(position).getUser_rank_show_flg())) {
                HnUserHomeActivity.luncher(this, mData.get(position).getUser_id());
            }
        });
        mLoadLayout.setEmptyText("还没有守护者哦");
        //错误重新加载
        mLoadLayout.setOnReloadListener(v -> {
            mLoadLayout.setStatus(HnLoadingLayout.Loading);
            getInitData();
        });
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                getInitData();
            }
        });

        mHeadHolder.mIvImgOne.setOnClickListener(view -> {
            if (mHeadData.size() > 0 && !"N".equals(mHeadData.get(0).getUser_rank_show_flg())) {
                HnUserHomeActivity.luncher(HnUserHomeGuardActivity.this, mHeadData.get(0).getUser_id());
            }
        });
        mHeadHolder.mIvImgTwo.setOnClickListener(view -> {
            if (mHeadData.size() > 1 && !"N".equals(mHeadData.get(1).getUser_rank_show_flg())) {
                HnUserHomeActivity.luncher(HnUserHomeGuardActivity.this, mHeadData.get(1).getUser_id());
            }
        });
        mHeadHolder.mIvImgThree.setOnClickListener(view -> {
            if (mHeadData.size() > 2 && !"N".equals(mHeadData.get(2).getUser_rank_show_flg())) {
                HnUserHomeActivity.luncher(HnUserHomeGuardActivity.this, mHeadData.get(2).getUser_id());
            }
        });
    }

    private void setMyMessage() {
        if(HnUserControl.getInstance().isMe(mUserId)){
            mRlMine.setVisibility(View.GONE);
            return;
        }
        mRlMine.setVisibility(View.VISIBLE);
        FrescoExtKt.setControllerDefUrl(mIvMyHead, HnUserControl.getInstance().getUserAvatar());
        mTvMyName.setText(HnUserControl.getInstance().getUserName());
        HnLevelUtil.setUserLevelAndNumber(mIvCharmLv, HnUserControl.getInstance().getUserInfo().getUser_charm_level(),
                mIvRichLv, HnUserControl.getInstance().getUserInfo().getUser_rich_level(),
                mIvMedal, HnUserControl.getInstance().getUserInfo().getUser_nobility_source(),
                mIvMobileNumber, HnUserControl.getInstance().getUserNumber()
        );
    }

    @Override
    public void getInitData() {
      
        mRankBiz.getRankData(mUserId);
    }


    @OnClick({R.id.mIvBack, R.id.mTvSend})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mIvBack:
                finish();
                break;
            case R.id.mTvSend:
                HnGiftDialog.newInstance(null, mUserId, mUserName,
                        mUserAvatar, null, HnGiftDialog.SendUser, false)
                        .setOnSendGiftListener(this).show(getSupportFragmentManager(), "gift");
                break;
        }
    }

    @Override
    public void onSuccess(HnGiftSendSucceccBean bean) {
        sendGiftSuccess(bean);
        getInitData();
    }

    @Override
    public void onWall(String mRoomOrPostId, String mUserId, String mUserName, String mUserAvater, ArrayList<TtEnterRoomMessageModel.DBean.RoomSeatBean> mMicData, String mSendType, boolean mPublicChat, boolean mInRoom, HnGiftEvent mSelectGift) {
        HnGiftWallDialog.newInstance(mRoomOrPostId, mUserId, mUserName, mUserAvater, mMicData, mSendType, mPublicChat, mInRoom, mSelectGift).setOnSendGiftListener(this)
                .show(getSupportFragmentManager(), "");
    }

    private void sendGiftSuccess(HnGiftSendSucceccBean bean) {
        if (isFinishing()) return;
        HnToastUtils.showCenterToast(HnUiUtils.getString(R.string.send_gift_success));

        if (HnUserControl.getInstance().isMe(mUserId)) return;
        IMMessageImpl giftMessage = MessageBuilder.createGiftMessage(mUserId, MessageType.P2P, bean);
        giftMessage.setReadType(MessageType.READ_NORAML);
        giftMessage.setToUser(new IMMessageImpl.UserBean(mUserAvatar, mUserId, mUserName));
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
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mRankBiz == null) return;
        if (mRankBiz.RankUserHome.equals(type)) {
            refreshFinish();
            setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
            HnRankModel model = (HnRankModel) obj;
            if (model.getD() == null || model.getD().getRank() == null || model.getD().getRank() == null) {
                setEmpty();
                return;
            }
            mData.clear();
            mHeadData.clear();
            if (model.getD().getRank().size() > 3) {
                mHeadData.addAll(model.getD().getRank().subList(0, 3));
                mData.addAll(model.getD().getRank().subList(3, model.getD().getRank().size()));
            } else {
                mHeadData.addAll(model.getD().getRank());
            }
            mTvMyRankNum.setText(model.getD().getMy_index());
            setHeadMessage();
            if (mAdapter != null)
                mAdapter.notifyDataSetChanged();
            setEmpty();

        }
    }


    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mRankBiz == null) return;
        setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
        refreshFinish();
        HnToastUtils.showToastShort(msg);
        setEmpty();
    }

    protected void setEmpty() {
        if (isFinishing()) return;
        if (mAdapter == null || mLoadLayout == null) return;
        if (mHeadData.size() < 1 && mData.size() < 1) {
            setLoadViewState(HnLoadingLayout.Empty, mLoadLayout);

        } else {
            setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
        }
        if (mHeadHolder == null) return;
        if (mData.size() < 1) {
            mHeadHolder.mViewLine.setVisibility(View.INVISIBLE);
//                mRecycler.setBackgroundColor(ContextCompat.getColor(this, R.color.transparent));
        } else {
            mHeadHolder.mViewLine.setVisibility(View.VISIBLE);
//                mRecycler.setBackgroundColor(ContextCompat.getColor(this, R.color.main_item_bg));
        }
        setNetwork(mLoadLayout);
    }

    protected void refreshFinish() {
        if (mRefresh != null) mRefresh.refreshComplete();
    }

    private void setHeadMessage() {

        if (mHeadView == null || isFinishing()) return;
        if (mHeadHolder == null) {
            mHeadHolder = new ViewHolder(mHeadView);
        }
        
        if (mHeadData == null || mHeadData.size() < 1) {
            mHeadHolder.mLlRankOne.setVisibility(View.GONE);
            mHeadHolder.mLlRankTwo.setVisibility(View.GONE);
            mHeadHolder.mLlRankThree.setVisibility(View.GONE);
        } else {
            if (isFinishing()) return;
            if (mHeadData.size() == 1) {
                mHeadHolder.mLlRankOne.setVisibility(View.VISIBLE);
                mHeadHolder.mLlRankTwo.setVisibility(View.INVISIBLE);
                mHeadHolder.mLlRankThree.setVisibility(View.INVISIBLE);

                FrescoExtKt.setControllerDefUrlNoPlace(mHeadHolder.mIvImgOne,mHeadData.get(0).getUser_avatar());
                mHeadHolder.mTvNameOne.setText( HnColorfulNicknameUtil.buildNickname(mHeadData.get(0).getUser_nickname(), mHeadData.get(0).getUser_colorful_nickname()));
                mHeadHolder.mTvNumOne.setText(mHeadData.get(0).getRank_score() + "");
                HnLevelUtil.setUserLevel(mHeadHolder.mIvCharmLv1, mHeadData.get(0).getUser_charm_level(),
                        mHeadHolder.mIvRichLv1, mHeadData.get(0).getUser_rich_level(),
                        mHeadHolder.mIvMedal1, mHeadData.get(0).getUser_nobility_source());



            } else if (mHeadData.size() == 2) {
                mHeadHolder.mLlRankOne.setVisibility(View.VISIBLE);
                mHeadHolder.mLlRankTwo.setVisibility(View.VISIBLE);
                mHeadHolder.mLlRankThree.setVisibility(View.INVISIBLE);
                //no1

                FrescoExtKt.setControllerDefUrlNoPlace(mHeadHolder.mIvImgOne,mHeadData.get(0).getUser_avatar());
                mHeadHolder.mTvNameOne.setText( HnColorfulNicknameUtil.buildNickname(mHeadData.get(0).getUser_nickname(), mHeadData.get(0).getUser_colorful_nickname()));
                mHeadHolder.mTvNumOne.setText(mHeadData.get(0).getRank_score() + "");
                HnLevelUtil.setUserLevel(mHeadHolder.mIvCharmLv1, mHeadData.get(0).getUser_charm_level(),
                        mHeadHolder.mIvRichLv1, mHeadData.get(0).getUser_rich_level(),
                        mHeadHolder.mIvMedal1, mHeadData.get(0).getUser_nobility_source());
                //no2
                FrescoExtKt.setControllerDefUrlNoPlace(mHeadHolder.mIvImgTwo,mHeadData.get(1).getUser_avatar());
                mHeadHolder.mTvNameTwo.setText( HnColorfulNicknameUtil.buildNickname(mHeadData.get(1).getUser_nickname(), mHeadData.get(1).getUser_colorful_nickname()));
                mHeadHolder.mTvNumTwo.setText(mHeadData.get(1).getRank_score() + "");
                HnLevelUtil.setUserLevel(mHeadHolder.mIvCharmLv2, mHeadData.get(1).getUser_charm_level(),
                        mHeadHolder.mIvRichLv2, mHeadData.get(1).getUser_rich_level(),
                        mHeadHolder.mIvMedal2, mHeadData.get(1).getUser_nobility_source());

            } else if (mHeadData.size() == 3) {
                mHeadHolder.mLlRankOne.setVisibility(View.VISIBLE);
                mHeadHolder.mLlRankTwo.setVisibility(View.VISIBLE);
                mHeadHolder.mLlRankThree.setVisibility(View.VISIBLE);
                //no1

                FrescoExtKt.setControllerDefUrlNoPlace(mHeadHolder.mIvImgOne,mHeadData.get(0).getUser_avatar());
                mHeadHolder.mTvNameOne.setText( HnColorfulNicknameUtil.buildNickname(mHeadData.get(0).getUser_nickname(), mHeadData.get(0).getUser_colorful_nickname()));
                mHeadHolder.mTvNumOne.setText(mHeadData.get(0).getRank_score() + "");
                HnLevelUtil.setUserLevel(mHeadHolder.mIvCharmLv1, mHeadData.get(0).getUser_charm_level(),
                        mHeadHolder.mIvRichLv1, mHeadData.get(0).getUser_rich_level(),
                        mHeadHolder.mIvMedal1, mHeadData.get(0).getUser_nobility_source());
                //no2
                FrescoExtKt.setControllerDefUrlNoPlace(mHeadHolder.mIvImgTwo,mHeadData.get(1).getUser_avatar());
                mHeadHolder.mTvNameTwo.setText( HnColorfulNicknameUtil.buildNickname(mHeadData.get(1).getUser_nickname(), mHeadData.get(1).getUser_colorful_nickname()));
                mHeadHolder.mTvNumTwo.setText(mHeadData.get(1).getRank_score() + "");
                HnLevelUtil.setUserLevel(mHeadHolder.mIvCharmLv2, mHeadData.get(1).getUser_charm_level(),
                        mHeadHolder.mIvRichLv2, mHeadData.get(1).getUser_rich_level(),
                        mHeadHolder.mIvMedal2, mHeadData.get(1).getUser_nobility_source());

                //no3
                FrescoExtKt.setControllerDefUrlNoPlace(mHeadHolder.mIvImgThree,mHeadData.get(2).getUser_avatar());
                mHeadHolder.mTvNameThree.setText( HnColorfulNicknameUtil.buildNickname(mHeadData.get(2).getUser_nickname(), mHeadData.get(2).getUser_colorful_nickname()));
                mHeadHolder.mTvNumThree.setText(mHeadData.get(2).getRank_score() + "");

                HnLevelUtil.setUserLevel(mHeadHolder.mIvCharmLv3, mHeadData.get(2).getUser_charm_level(),
                        mHeadHolder.mIvRichLv3, mHeadData.get(2).getUser_rich_level(),
                        mHeadHolder.mIvMedal3, mHeadData.get(2).getUser_nobility_source());

            }
        }
    }

    static class ViewHolder {
        @BindView(R.id.mIvImgTwo)
        FrescoImageView mIvImgTwo;
        @BindView(R.id.mTvNameTwo)
        TextView mTvNameTwo;
        @BindView(R.id.mTvNumTwo)
        HnSkinTextView mTvNumTwo;
        @BindView(R.id.mIvMedal2)
        FrescoImageView mIvMedal2;
        @BindView(R.id.mIvRichLv2)
        ImageView mIvRichLv2;
        @BindView(R.id.mIvCharmLv2)
        ImageView mIvCharmLv2;
        @BindView(R.id.mLlRankTwo)
        LinearLayout mLlRankTwo;
        @BindView(R.id.mIvImgOne)
        FrescoImageView mIvImgOne;
        @BindView(R.id.mTvNameOne)
        TextView mTvNameOne;
        @BindView(R.id.mTvNumOne)
        HnSkinTextView mTvNumOne;
        @BindView(R.id.mIvMedal1)
        FrescoImageView mIvMedal1;
        @BindView(R.id.mIvRichLv1)
        ImageView mIvRichLv1;
        @BindView(R.id.mIvCharmLv1)
        ImageView mIvCharmLv1;
        @BindView(R.id.mLlLv)
        LinearLayout mLlLv;
        @BindView(R.id.mLlRankOne)
        LinearLayout mLlRankOne;
        @BindView(R.id.mIvImgThree)
        FrescoImageView mIvImgThree;
        @BindView(R.id.mTvNameThree)
        TextView mTvNameThree;
        @BindView(R.id.mTvNumThree)
        HnSkinTextView mTvNumThree;
        @BindView(R.id.mIvMedal3)
        FrescoImageView mIvMedal3;
        @BindView(R.id.mIvRichLv3)
        ImageView mIvRichLv3;
        @BindView(R.id.mIvCharmLv3)
        ImageView mIvCharmLv3;
        @BindView(R.id.mLlRankThree)
        LinearLayout mLlRankThree;
        @BindView(R.id.mViewLine)
        View mViewLine;

        ViewHolder(View view) {
            ButterKnife.bind(this, view);
        }
    }
}
