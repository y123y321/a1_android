package com.yuyin.live.ui.community.activity;

import com.hn.library.utils.HnColorfulNicknameUtil;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.hn.library.HnBaseApplication;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.base.adapter.OnItemClickListener;
import com.hn.library.config.NetConstant;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.hn.library.recycler.HnMeaRecyclerView;
import com.lzy.okgo.OkGo;
import com.rance.chatui.util.MediaManager;
import com.reslibrarytwo.bean.HnChatFriendMsgBean;
import com.reslibrarytwo.bean.HnGiftSendSucceccBean;
import com.reslibrarytwo.event.EventBusBean;
import com.hn.library.config.HnConstants;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.dialog.CommDialog;
import com.hn.library.recycler.HnNoTouchMeaRecyclerView;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.view.imagewatchor.CustomDotIndexProvider;
import com.hn.library.view.imagewatchor.GlideSimpleLoader;
import com.hn.library.view.imagewatchor.ImageWatcherHelper;
import com.reslibrarytwo.event.HnGiftEvent;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnCommunityRewardPeopleModel;
import com.reslibrarytwo.model.HnFollowModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;
import com.yuyin.live.ui.chat.activity.HnChatActivity;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.community.adapter.HsCommunityAdapter;
import com.yuyin.live.base.fragment.BaseScollFragment;
import com.yuyin.live.biz.HnCommunityBiz;
import com.yuyin.live.ui.community.dialog.HnCommentInputDialog;
import com.yuyin.live.ui.community.dialog.HnCommunityFunDialog;
import com.yuyin.live.ui.community.fragment.HnCommunityDetailCommentFragment;
import com.yuyin.live.ui.gift.dialog.HnGiftDialog;
import com.yuyin.live.ui.gift.HnOnSendGiftListener;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;
import com.yuyin.live.utils.OnTextSendListener;
import com.yuyin.live.widget.scollorlayout.ScrollableViewPagerLayout;
import com.hn.library.control.HnUserControl;
import com.reslibrarytwo.model.HnCommunityCommentModle;
import com.reslibrarytwo.model.HnCommunityCommentReplyModel;
import com.reslibrarytwo.model.HnCommunityDetailModel;
import com.reslibrarytwo.model.HnCommunityListModel;
import com.reslibrarytwo.model.HnCommunityPopModel;
import com.reslibrarytwo.model.HnCommunitySendCommentModel;
import com.hn.library.emoji.HnEmojiUtil;
import com.hn.library.view.group.KeyboardLayout;
import com.videolibrary.jzvd.Jzvd;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;

import static com.hn.library.utils.HnUtils.checkConnectionOk;

/**
 * 动态详情
 */

public class HnCommunityDetailActivity extends BaseActivity implements BaseRequestStateListener {
    @BindView(R.id.mRefresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.mTvChatMsg)
    TextView mTvChatMsg;
    @BindView(R.id.mTvSend)
    TextView mTvSend;
    @BindView(R.id.mLlBottom)
    RelativeLayout mLlBottom;
    @BindView(R.id.mHnLoadingLayout)
    HnLoadingLayout mLoadingLayout;

    @BindView(R.id.mViewPager)
    ViewPager mViewPager;
    @BindView(R.id.scrollable_layout)
    ScrollableViewPagerLayout mScrollableViewPagerLayout;


    @BindView(R.id.empty_img)
    FrescoImageView empty_img;
    @BindView(R.id.llEmptyView)
    LinearLayout llEmptyView;
    @BindView(R.id.mLlHeader)
    LinearLayout mLlHeader;
    @BindView(R.id.mKeyBoard)
    KeyboardLayout mKeyBoard;
    @BindView(R.id.mPostRecycler)
    HnNoTouchMeaRecyclerView mPostRecycler;

    @BindView(R.id.mRlGift)
    RelativeLayout mRlGift;
    @BindView(R.id.mTvAllGiftNum)
    TextView mTvAllGiftNum;
    @BindView(R.id.mTvNoGift)
    TextView mTvNoGift;
    @BindView(R.id.mRecyclerGift)
    HnMeaRecyclerView mRecyclerGift;
    @BindView(R.id.mIvGiftSend)
    FrescoImageView mIvGiftSend;
    @BindView(R.id.rlSendGiftRoot)
    RelativeLayout rlSendGiftRoot;

    private  HnCommunityBiz mCommunityBiz;

    private String mPostsId;

    private ImageWatcherHelper iwHelper;

    private BaseScollFragment mCommFragment;
    /**
     * 输入框
     */
    private HnCommentInputDialog mInputTextDialog;
    private HnCommunityDetailModel.DBean mDetailBean;

    private boolean isHaveDetail = false;

    private int mHeaderViewHeight;

    private String mAtUserCommId = "-1";//回复

    private List<HnCommunityListModel.DBean.ItemsBean> mPostBean = new ArrayList<>();
    private HsCommunityAdapter mAdapter;

    private List<HnCommunityRewardPeopleModel.DBean.ListBean> mGiftUserData=new ArrayList<>();
    private CommRecyclerAdapter mGiftUserAdapter;

    private String isSelect;//这条动态是否精选  Y=精选，N=未精选

    public void setIsSelect(String isSelect) {
        this.isSelect = isSelect;
    }

    public static void luncher(Activity activity, String portsId) {
        activity.startActivity(new Intent(activity, HnCommunityDetailActivity.class)
                .putExtra("postsId", portsId));
    }

    public static void luncher(Activity activity, HnCommunityListModel.DBean.ItemsBean bean, String portsId, boolean isHaveDetail) {
        activity.startActivity(new Intent(activity, HnCommunityDetailActivity.class)
                .putExtra("postsId", portsId)
                .putExtra("bean", bean)
                .putExtra("isHaveDetail", isHaveDetail)
        );
    }

    @Override
    public int getContentViewId() {
        return R.layout.bbs_activity_community_detail;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        setActivityColor(R.color.community_detail_bg, false);
        setTitle("动态详情");
        setShowBack(true);
        if (mTitle != null) {
            mTitle.setTextColor(ContextCompat.getColor(this, R.color.white));
        }
        if (mBack != null) {
            mBack.setImageResource(R.drawable.icon_white_back);
        }
        if (mSubtitle != null) {
            mSubtitle.setTextColor(ContextCompat.getColor(this, R.color.white));
        }
        iwHelper = ImageWatcherHelper.with(this, new GlideSimpleLoader()).setIndexProvider(new CustomDotIndexProvider());
        mPostsId = getIntent().getStringExtra("postsId");
        isHaveDetail = getIntent().getBooleanExtra("isHaveDetail", false);

        setShowSubTitle(true);
        setSubLeftDrawable(R.drawable.icon_userhome_more_white);
        mSubtitle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(mPostBean.size()<=0)return;
                showPopWindow(mPostBean.get(0).getShort_posts_id(), 0, mPostBean.get(0).getUser_id());
            }
        });

        if (mToolLine != null) {
            mToolLine.setBackgroundColor(ContextCompat.getColor(this, R.color.community_detail_bg));
        }

        mCommunityBiz = new HnCommunityBiz(this);
        mCommunityBiz.setBaseRequestStateListener(this);
        mLoadingLayout.setStatus(HnLoadingLayout.Loading);
        mLoadingLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_community_detail));
        mLoadingLayout.setOnReloadListener(new HnLoadingLayout.OnReloadListener() {
            @Override
            public void onReload(View v) {
                mLoadingLayout.setStatus(HnLoadingLayout.Loading);
                getInitData();
            }
        });

        mCommFragment=HnCommunityDetailCommentFragment.getInstance();

        mViewPager.setOffscreenPageLimit(1);
        mViewPager.setAdapter(new FragmentPagerAdapter(getSupportFragmentManager()) {
            @Override
            public Fragment getItem(int position) {
                Bundle bundle = new Bundle();
                bundle.putString("postsId", mPostsId);
                mCommFragment.setArguments(bundle);
                return mCommFragment;
            }

            @Override
            public int getCount() {
                return 1;
            }
        });
        mScrollableViewPagerLayout.getHelper().setCurrentScrollableContainer(mCommFragment);

        initPostAdapter();
        initListener();
        initGiftAdapter();

        FrescoExtKt.setControllerDefRes(mIvGiftSend, R.drawable.gif_room_gift_nomarl_s);
    }

    private void initGiftAdapter() {
        mGiftUserAdapter=new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if(position>=mGiftUserData.size())return;
                if("-1".equals(mGiftUserData.get(position).getUser_id())){
                    holder.setGone(R.id.mTvName,false);
                    holder.setGone(R.id.mTvToSendGift,true);
                    switch (holder.getAdapterPosition()){
                        case 0:
                            holder.setGone(R.id.mIvRank,true);
                            ((ImageView)holder.getView(R.id.mIvRank)).setImageDrawable(ContextCompat.getDrawable(HnCommunityDetailActivity.this,R.drawable.icon_community_send_gift_1));
                            break;
                        case 1:
                            holder.setGone(R.id.mIvRank,true);
                            ((ImageView)holder.getView(R.id.mIvRank)).setImageDrawable(ContextCompat.getDrawable(HnCommunityDetailActivity.this,R.drawable.icon_community_send_gift_2));
                            break;
                        case 2:
                            holder.setGone(R.id.mIvRank,true);
                            ((ImageView)holder.getView(R.id.mIvRank)).setImageDrawable(ContextCompat.getDrawable(HnCommunityDetailActivity.this,R.drawable.icon_community_send_gift_3));
                            break;
                        default:
                            holder.setGone(R.id.mIvRank,false);
                            FrescoExtKt.setControllerDefRes(holder.getView(R.id.mIvImg),R.drawable.icon_community_send_gift_empty);
                            break;
                    }

                }else {
                    holder.setGone(R.id.mTvToSendGift,false);
                    switch (mGiftUserData.get(position).getRank()){
                        case "1":
                            holder.setGone(R.id.mIvRank,true);
                            holder.setImageResource(R.id.mIvRank,R.drawable.icon_community_gift_rank1);
                            break;
                        case "2":
                            holder.setGone(R.id.mIvRank,true);
                            holder.setImageResource(R.id.mIvRank,R.drawable.icon_community_gift_rank2);
                            break;
                        case "3":
                            holder.setGone(R.id.mIvRank,true);
                            holder.setImageResource(R.id.mIvRank,R.drawable.icon_community_gift_rank3);
                            break;
                        default:
                            holder.setGone(R.id.mIvRank,false);
                            break;
                    }
                    FrescoExtKt.setControllerDefUrl(holder.getView(R.id.mIvImg),mGiftUserData.get(position).getUser_avatar());
                    holder.setGone(R.id.mTvName,true);
                    holder.setTextViewText(R.id.mTvName, HnColorfulNicknameUtil.buildNickname(mGiftUserData.get(position).getUser_nickname(), mGiftUserData.get(position).getUser_colorful_nickname()));
                }

            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_community_detail_gift;
            }

            @Override
            public int getItemCount() {
                if(mGiftUserData.size()>6)return 6;
                return mGiftUserData.size();
            }
        };
        mRecyclerGift.setLayoutManager(new GridLayoutManager(this,6));
        mRecyclerGift.setAdapter(mGiftUserAdapter);
        mRecyclerGift.setHasFixedSize(true);

        mGiftUserAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                if(position>=mGiftUserData.size())return;
                if("-1".equals(mGiftUserData.get(position).getUser_id())){
                    if (mPostBean.size() == 0) return;
                    sendGiftDialog();
                }else {
                    HnUserHomeActivity.luncher(HnCommunityDetailActivity.this,mGiftUserData.get(position).getUser_id());
                }

            }
        });
    }

    private boolean isChecking = false;
    @Override
    protected void onStop() {
        super.onStop();
        isChecking = false;
        OkGo.cancelTag(OkGo.getInstance().getOkHttpClient(), "strangerMsg");
    }

    private void initPostAdapter() {

        mPostRecycler.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        mAdapter = new HsCommunityAdapter(mPostBean,true,false);
        mPostRecycler.setAdapter(mAdapter);


        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (position >= mPostBean.size()) return;
                if (view.getId() == R.id.mIvImag) {
                    HnUserHomeActivity.luncher(HnCommunityDetailActivity.this, mPostBean.get(position).getUser_id());
                } else if (view.getId() == R.id.mTvZanNum) {
                    if (TextUtils.isEmpty(mPostBean.get(position).getPosts_like_id()) || "0".equals(mPostBean.get(position).getPosts_like_id())) {
                        mCommunityBiz.setCommunityZan(mPostBean.get(position).getShort_posts_id(), "Y", position);
                    } else {
                        mCommunityBiz.setCommunityZan(mPostBean.get(position).getShort_posts_id(), "N", position);
                    }
                } else if (view.getId() == R.id.mTvFollow) {
                    HnUserControl.getInstance().setFollowState(mPostBean.get(position).getUser_id(), mPostBean.get(position).getIs_like_user(), new HnUserControl.OnUserFollowListener() {
                        @Override
                        public void onSuccess(String uid, String state, Object obj) {
                            if (isFinishing() || !mPostBean.get(position).getUser_id().equals(uid)) return;
                            if ("Y".equals(state)) {
                                mPostBean.get(position).setIs_like_user("N");
                            } else {
                                mPostBean.get(position).setIs_like_user("Y");
                            }
                            if ("N".equals(state)) {
                                HnFollowModel model = (HnFollowModel) obj;
                                HnUserControl.getInstance().setCollectRoom(HnCommunityDetailActivity.this, model.getD().getRoom_collect_flg(), model.getD().getRoom_id());
                            }
                            mAdapter.notifyItemChanged(0, "follow");
                        }

                        @Override
                        public void onError(int errCode, String msg) {
                            if (isFinishing()) return;
                            HnToastUtils.showCenterToast(msg);
                        }
                    });
                } else if (view.getId() == R.id.chatTv){
                    if (isChecking) return;
                    isChecking = true;
                    HnCommunityListModel.DBean.ItemsBean item = mAdapter.getItem(position);
                    HnHashMap mParam = new HnHashMap();
                    mParam.put("toUserId", item.getUser_id());
                    final Activity act = HnCommunityDetailActivity.this;
                    OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl("/user/call/strangerMsg"))
                            .params(mParam)
                            .tag("strangerMsg")
                            .execute(new JsonCallback<BaseResponseModel>() {
                                @Override
                                public void onRequestSuccess(BaseResponseModel model, String response) {
                                    if (act.isDestroyed() || act.isFinishing()) return;
                                    HnChatActivity.luncher(act,
                                            new HnChatFriendMsgBean(item.getUser_id(),
                                                    item.getUser_avatar(),
                                                    item.getUser_nickname(),
                                                    item.getUser_frame_source(),
                                                    item.getUser_bubble_info()),
                                            false);
                                }

                                @Override
                                public void onRequestFailure(int code, String msg) {
                                    isChecking = false;
                                    HnToastUtils.showToastShort(TextUtils.isEmpty(msg) ? "请稍后再试" : msg);
                                }
                            });
                } else if (view.getId() == R.id.mTvGiftNum) {
                    resetPostData();
                    if (mPostBean.size() == 0) return;
                    sendGiftDialog();
                }
            }
        });

    }

    private void sendGiftDialog(){
        if (mPostBean == null || mPostBean.size() == 0) return;
        if (HnUserControl.getInstance().isMe(mPostBean.get(0).getUser_id())) {
            HnToastUtils.showCenterToast("不能给自己打赏礼物");
            return;
        }
        HnGiftDialog.newInstance(mPostsId, mPostBean.get(0).getUser_id(),
                mPostBean.get(0).getUser_nickname(), mPostBean.get(0).getUser_avatar(),
                null, HnGiftDialog.SendUserCommunity, false)
                .setHiddenGiftId("410")
                .setOnSendGiftListener(new HnOnSendGiftListener() {
                    @Override
                    public void onSuccess(HnGiftSendSucceccBean bean) {
                        if (isFinishing()) return;
                        setTipDialog(HnUiUtils.getString(R.string.send_gift_success), HnTipDialog.Builder.ICON_TYPE_SUCCESS);
                        mCommunityBiz.getCommunityRewardPeople(-1, mPostsId);

                    }

                    @Override
                    public void onWall(String mRoomOrPostId, String mUserId, String mUserName, String mUserAvater, ArrayList<TtEnterRoomMessageModel.DBean.RoomSeatBean> mMicData, String mSendType, boolean mPublicChat, boolean mInRoom, HnGiftEvent mSelectGift) {

                    }
                }).show(getSupportFragmentManager(), "gift");
    }

    @Override
    public void getInitData() {
        if (TextUtils.isEmpty(mPostsId)) {
            setNoDetailView();
            return;
        }
        HnCommunityListModel.DBean.ItemsBean mOldBean = (HnCommunityListModel.DBean.ItemsBean) getIntent().getSerializableExtra("bean");
        if (mOldBean != null) mPostBean.add(mOldBean);
        if (isHaveDetail && mOldBean != null && !TextUtils.isEmpty(mOldBean.getShort_posts_id())
                && !TextUtils.isEmpty(mOldBean.getUser_id())) {
            mLoadingLayout.setStatus(HnLoadingLayout.Success);
            setOldMessage();
        } else {
            mCommunityBiz.getCommunityDetail(mPostsId, true);
        }

        mCommunityBiz.getCommunityRewardPeople(-1, mPostsId);
    }

    private void resetPostData() {
        if (mPostBean.size() == 0) {
            if (mDetailBean != null) {
                mPostBean.clear();
                mPostBean.add(mDetailBean.getPosts_detail());
                if (mAdapter != null) mAdapter.notifyDataSetChanged();
            }
        }
    }

    /**
     * 设置信息
     */
    private void setOldMessage() {
        if (mPostBean.size() == 0) {
            mLoadingLayout.setStatus(HnLoadingLayout.Loading);
            mCommunityBiz.getCommunityDetail(mPostsId, true);
            return;
        }
        mPostRecycler.setVisibility(View.VISIBLE);
        llEmptyView.setVisibility(View.GONE);
        getHeadItemHeigh(mPostRecycler);
        getHeadHeight();
        mCommunityBiz.getCommunityDetail(mPostsId, true);

    }

    private void getHeadItemHeigh(View view) {
        if (view == null || isFinishing()) return;
        if (mHeaderViewHeight > 750) return;
        view.getViewTreeObserver().addOnGlobalLayoutListener(
                new ViewTreeObserver.OnGlobalLayoutListener() {
                    @Override
                    public void onGlobalLayout() {
                        mHeaderViewHeight = view.getHeight();
                        view.getViewTreeObserver()
                                .removeGlobalOnLayoutListener(this);
                    }
                });
    }

    private void getHeadHeight() {
        mLlHeader.getViewTreeObserver().addOnGlobalLayoutListener(
                new ViewTreeObserver.OnGlobalLayoutListener() {
                    @Override
                    public void onGlobalLayout() {
                        mScrollableViewPagerLayout.setScrollMaxY(mLlHeader.getHeight() + HnUtils.dip2px(HnCommunityDetailActivity.this,8));
                        mLlHeader.getViewTreeObserver()
                                .removeGlobalOnLayoutListener(this);

                    }
                });
    }

    /**
     * 发消息弹出框
     */
    private void showInputMsgDialog() {
        if (mInputTextDialog == null) initInputDialog();
        mInputTextDialog.setCommentText(mTvChatMsg.getText().toString());
        mInputTextDialog.show(getFragmentManager(), "commentInputDialog");
    }


    private void initListener() {
        mRefresh.disableWhenHorizontalMove(true);
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mCommunityBiz.getCommunityDetail(mPostsId, false);
                    mCommFragment.pullToRefresh();
            }

            @Override
            public boolean checkCanDoRefresh(PtrFrameLayout frame, View content, View header) {
                if (mScrollableViewPagerLayout.isCanPullToRefresh()) {
                    return PtrDefaultHandler.checkContentCanBePulledDown(frame, content, header);
                }
                return false;
            }
        });


        mViewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

            }

            @Override
            public void onPageSelected(int position) {
                mScrollableViewPagerLayout.getHelper().setCurrentScrollableContainer(mCommFragment);

            }

            @Override
            public void onPageScrollStateChanged(int state) {

            }
        });
        initInputDialog();


    }

    private void initInputDialog() {
        mInputTextDialog = HnCommentInputDialog.newInstance();
        mInputTextDialog.setmOnTextSendListener(new OnTextSendListener() {
            @Override
            public void onTextSend(String msg, boolean isDanmu) {
                if (isFinishing()) return;
                if (TextUtils.isEmpty(msg)) {
                    return;
                }
                if (mDetailBean == null || mDetailBean.getPosts_detail() == null) return;
                if (!HnUserControl.getInstance().isHavePhone()) {
                    noBindPhone();
                    return;
                }
                if (mCommunityBiz != null) {
                    if (!TextUtils.isEmpty(mAtUserCommId) && !"-1".equals(mAtUserCommId)) {
                        mCommunityBiz.addCommunityCommentReply(msg, mAtUserCommId, mPostsId);
                    } else {
                        mCommunityBiz.addCommunityComment(mDetailBean.getPosts_detail().getShort_posts_id(), msg);
                    }

                }
            }

            @Override
            public void onTextMsg(String msg) {
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        if (TextUtils.isEmpty(msg)) {
                            mTvChatMsg.setText("");
                        } else {
                            try {
                                HnEmojiUtil.handlerEmojiText(mTvChatMsg, msg, HnCommunityDetailActivity.this, false);
                            } catch (Exception e) {
                            }
                        }
                        if (TextUtils.isEmpty(mTvChatMsg.getText().toString()))
                            mTvSend.setSelected(false);
                        else
                            mTvSend.setSelected(true);
                    }
                });
            }
        });
    }

    /**
     * AT他人显示弹窗
     *
     * @param mAtUserName
     */
    public void atAtherUser(String mAtCommentId, String mAtUserName) {
        mAtUserCommId = mAtCommentId;
        if (mInputTextDialog != null)
            mInputTextDialog.setHintText("@" + mAtUserName, true);
        showInputMsgDialog();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if ((isHaveDetail && mPostBean.size() > 0 && !TextUtils.isEmpty(mPostBean.get(0).getShort_posts_id())
                && HnCommunityListModel.CommunityVideo.equals(mPostBean.get(0).getShort_posts_type()))) {
            Jzvd.goOnPlayOnResume();
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        Jzvd.goOnPlayOnPause();
        MediaManager.pause();
        HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
        MediaManager.release();
    }


    @OnClick({R.id.mTvChatMsg, R.id.mLlBottom, R.id.mIvGiftSend,R.id.mRlGift})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvChatMsg:
            case R.id.mLlBottom:
                mAtUserCommId = "-1";
                if (mInputTextDialog != null)
                    mInputTextDialog.setHintText("输入评论内容", false);
                showInputMsgDialog();
                break;
            case R.id.mIvGiftSend:
                resetPostData();
                if (mPostBean.size() == 0) return;
                sendGiftDialog();
                break;
            case R.id.mRlGift:
                if (mPostBean.size() == 0) return;
                HnCommunityDetailGiftActivity.luncher(this,mPostsId,
                        mPostBean.get(0).getUser_nickname(),
                        mPostBean.get(0).getUser_id(),
                        mPostBean.get(0).getUser_avatar()
                        );
                break;
        }
    }


    /**
     * 删除评论成功
     *
     * @param replyNum
     */
    public void deleteCommunityComment(int replyNum) {
        resetPostData();
        if (mPostBean.size() > 0) {
            mPostBean.get(0).setShort_posts_comment_num(mPostBean.get(0).getShort_posts_comment_num() - 1 - replyNum);
            EventBus.getDefault().post(new EventBusBean(mPostBean.get(0).getShort_posts_comment_num(), HnConstants.EventBus.Community_Comment_Delete_Success, mPostsId));
            if (mAdapter != null) mAdapter.notifyDataSetChanged();
        }

    }


    @Override
    public void requesting() {
        showDoing("anim_loading", null);
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mCommunityBiz == null) return;
        if (mCommunityBiz.Commnunity_Detail.equals(type)) {
            HnCommunityDetailModel model = (HnCommunityDetailModel) obj;
            if (model.getD() == null || model.getD().getPosts_detail() == null) {
                setNoDetailView();
            } else {
                isSelect = model.getD().getPosts_detail().getShort_posts_is_selection();
                mDetailBean = model.getD();
                if (mDetailBean.getPosts_detail() != null && TextUtils.isEmpty(mDetailBean.getPosts_detail().getShort_posts_id())) {
                    mDetailBean.getPosts_detail().setShort_posts_id(mPostsId);
                }
                mDetailBean.getPosts_detail().setIs_like_user(mDetailBean.getIs_like_user());
                setMessage();
            }
        } else   if (mCommunityBiz.Commnunity_RewardPeopleList.equals(type)) {
            HnCommunityRewardPeopleModel model = (HnCommunityRewardPeopleModel) obj;
            if (model == null || model.getD() == null || model.getD().getList() == null||model.getD().getList().size()==0) {
               mRlGift.setVisibility(View.GONE);
                setRootGiftHeight(52);
               mRecyclerGift.setVisibility(View.GONE);
               mTvNoGift.setVisibility(View.VISIBLE);
               mIvGiftSend.setVisibility(View.VISIBLE);
            } else {
                mGiftUserData.clear();
                mTvNoGift.setVisibility(View.GONE);
                mRlGift.setVisibility(View.VISIBLE);
                setRootGiftHeight(74);
                mRecyclerGift.setVisibility(View.VISIBLE);
                if(model.getD().getList().size()<6){
                    mGiftUserData.addAll(model.getD().getList());
                    for (int i=model.getD().getList().size()+1;i<=6;i++){
                        mGiftUserData.add(new HnCommunityRewardPeopleModel.DBean.ListBean("-1"));
                    }
                    mIvGiftSend.setVisibility(View.GONE);
                }else {
                    mGiftUserData.addAll(model.getD().getList().subList(0,5));
                    mIvGiftSend.setVisibility(View.VISIBLE);
                }
                if (mGiftUserAdapter != null) {
                    mGiftUserAdapter.notifyDataSetChanged();
                }
                mTvAllGiftNum.setText(String.format("%1s人送礼  %2s助力值",model.getD().getTotal_user_num(),model.getD().getTotal_coin()));

            }
        }else if (mCommunityBiz.Commnunity_Zan.equals(type)) {
            if (TextUtils.isEmpty(response)||mDetailBean==null) return;
            resetPostData();
            if (mPostBean.size() > 0) {
                if (!"Y".equals(mDetailBean.getIs_like())) {
                    mPostBean.get(0).setPosts_like_id(response);
                    mDetailBean.setIs_like("Y");
                    mPostBean.get(0).setShort_posts_like_num(mPostBean.get(0).getShort_posts_like_num() + 1);
                    EventBus.getDefault().post(new EventBusBean(1, HnConstants.EventBus.Community_Detail_Click_Zan, response));
                } else {
                    mPostBean.get(0).setPosts_like_id(null);
                    mDetailBean.setIs_like("N");
                    mPostBean.get(0).setShort_posts_like_num(mPostBean.get(0).getShort_posts_like_num() - 1);
                    EventBus.getDefault().post(new EventBusBean(0, HnConstants.EventBus.Community_Detail_Click_Zan, response));
                }
                if (mAdapter != null) mAdapter.notifyDataSetChanged();
            }
        } else if (mCommunityBiz.Commnunity_Collect.equals(type)) {
            if (TextUtils.isEmpty(response)) return;
            resetPostData();
            if (mPostBean.size() > 0) {
                if (!"Y".equals(mDetailBean.getIs_collect())) {
                    mDetailBean.setIs_collect("Y");
                    mPostBean.get(0).setShort_posts_collect_num(mPostBean.get(0).getShort_posts_collect_num() + 1);
                } else {
                    mDetailBean.setIs_collect("N");
                    mPostBean.get(0).setShort_posts_collect_num(mPostBean.get(0).getShort_posts_collect_num() - 1);
                }
            }
            setTipDialog(!"Y".equals(mDetailBean.getIs_collect()) ? "已取消收藏" : "已收藏", HnTipDialog.Builder.ICON_TYPE_SUCCESS);
        } else if (mCommunityBiz.Commnunity_AddComment.equals(type)) {
            HnCommunitySendCommentModel model = (HnCommunitySendCommentModel) obj;
            if (model.getD() != null && model.getD().getComment() != null && !TextUtils.isEmpty(model.getD().getComment().getComment_id())) {
                HnCommunitySendCommentModel.DBean.CommentBean commentBean = model.getD().getComment();
                HnCommunityCommentModle.DBean.ItemsBean itemsBean = new HnCommunityCommentModle.DBean.ItemsBean();
                itemsBean.setAt_user_id(commentBean.getAt_user_id());
                itemsBean.setAt_user_nickname(commentBean.getAt_user_nickname());
                itemsBean.setComment_content(commentBean.getComment_content());
                itemsBean.setComment_id(commentBean.getComment_id());
                itemsBean.setComment_like_id(commentBean.getComment_like_id());
                itemsBean.setComment_like_num(commentBean.getComment_like_num());
                itemsBean.setCreate_time(commentBean.getCreate_time());
                itemsBean.setReply_num(commentBean.getReply_num());
                itemsBean.setShow_reply_content(commentBean.getShow_reply_content());
                itemsBean.setShow_reply_user_id(commentBean.getShow_reply_user_id());
                itemsBean.setShow_reply_user_nickname(commentBean.getShow_reply_user_nickname());
                itemsBean.setUser_nobility_source(commentBean.getUser_nobility_source());
                itemsBean.setUser_avatar(commentBean.getUser_avatar());
                itemsBean.setUser_is_member(commentBean.getUser_is_member());
                itemsBean.setUser_id(commentBean.getUser_id());
                itemsBean.setUser_rich_level(commentBean.getUser_rich_level());
                itemsBean.setUser_charm_level(commentBean.getUser_charm_level());
                itemsBean.setUser_nickname(commentBean.getUser_nickname());
                itemsBean.setUser_gender(commentBean.getUser_gender());

                try {
                    ((HnCommunityDetailCommentFragment) mCommFragment).addCommunity(itemsBean);
                } catch (Exception e) {
                }
            }
            EventBus.getDefault().post(new EventBusBean(1, HnConstants.EventBus.Community_Comment, mPostsId));
            setTipDialog("评论成功", HnTipDialog.Builder.ICON_TYPE_SUCCESS);
            resetPostData();
            if (mPostBean.size() > 0) {
                mPostBean.get(0).setShort_posts_comment_num(mPostBean.get(0).getShort_posts_comment_num() + 1);
                if (mAdapter != null) mAdapter.notifyDataSetChanged();
            }

        } else if (mCommunityBiz.Commnunity_AddCommentReply.equals(type)) {
            HnCommunitySendCommentModel model = (HnCommunitySendCommentModel) obj;
            if (model.getD() != null && model.getD().getReply() != null && !TextUtils.isEmpty(model.getD().getReply().getReply_id())) {
                HnCommunitySendCommentModel.DBean.ReplyBean commentBean = model.getD().getReply();

                HnCommunityCommentReplyModel.DBean.ReplyBean.ItemsBean itemsBean = new HnCommunityCommentReplyModel.DBean.ReplyBean.ItemsBean();
                itemsBean.setAt_user_id(commentBean.getAt_user_id());
                itemsBean.setAt_user_nickname(commentBean.getAt_user_nickname());
                itemsBean.setCreate_time(commentBean.getCreate_time());
                itemsBean.setUser_avatar(commentBean.getUser_avatar());
                itemsBean.setUser_id(commentBean.getUser_id());
                itemsBean.setUser_rich_level(commentBean.getUser_rich_level());
                itemsBean.setUser_charm_level(commentBean.getUser_charm_level());
                itemsBean.setUser_nobility_source(commentBean.getUser_nobility_source());
                itemsBean.setUser_nickname(commentBean.getUser_nickname());
                itemsBean.setReply_content(commentBean.getReply_content());
                itemsBean.setUser_gender(commentBean.getUser_gender());
                itemsBean.setReply_id(commentBean.getReply_id());

                EventBus.getDefault().post(new EventBusBean(1, HnConstants.EventBus.Community_Comment_Reply, response, itemsBean));

            } else {
                EventBus.getDefault().post(new EventBusBean(1, HnConstants.EventBus.Community_Comment_Reply, response, null));
            }
            setTipDialog("评论成功", HnTipDialog.Builder.ICON_TYPE_SUCCESS);

        }
    }

    public void updateCommLikeNum(boolean add){
        resetPostData();
        if (mPostBean.size() > 0) {
            if (add) {
                mPostBean.get(0).setShort_posts_like_num(mPostBean.get(0).getShort_posts_like_num() + 1);
            } else {
                mPostBean.get(0).setShort_posts_like_num(mPostBean.get(0).getShort_posts_like_num() - 1);
            }
            if (mAdapter != null) mAdapter.notifyDataSetChanged();
        }
    }
    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mCommunityBiz == null || rlSendGiftRoot == null) return;
        if (mCommunityBiz.Commnunity_Detail.equals(type)) {

            setNoDetailView();
        } else   if (mCommunityBiz.Commnunity_RewardPeopleList.equals(type)) {

            setRootGiftHeight(52);
            mRlGift.setVisibility(View.GONE);
            mRecyclerGift.setVisibility(View.GONE);
            mTvNoGift.setVisibility(View.VISIBLE);
            mIvGiftSend.setVisibility(View.VISIBLE);
        }else if (mCommunityBiz.Commnunity_AddComment.equals(type) || mCommunityBiz.Commnunity_AddCommentReply.equals(type)) {
            if (HnServiceErrorUtil.NOT_BIND_PHONE == code)
                noBindPhone();
            else
                HnToastUtils.showCenterToast( msg);
        } else {
            HnToastUtils.showCenterToast( msg);
        }
    }

    private void setRootGiftHeight(int height){
        if (rlSendGiftRoot == null) return;
        LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) rlSendGiftRoot.getLayoutParams();
        params.height = HnUtils.dip2px(this,height);
        rlSendGiftRoot.setLayoutParams(params);
    }

    private void noBindPhone() {
        HnBindPhoneHintActivity.luncher(HnCommunityDetailActivity.this,"绑定手机才能评论哦~");
    }

    private void noBuyVip() {
        CommDialog.newInstance(this).setClickListen(new CommDialog.TwoSelDialog() {
            @Override
            public void leftClick() {

            }

            @Override
            public void rightClick() {
//                openActivity( HnMyVipMemberActivity.class);
            }
        }).setContent("您的回复次数已达上限，开通VIP可以无限回复哦~").setRightText("去购买").show();
    }

    /**
     * 设置信息
     */
    private void setMessage() {
        if (mDetailBean == null || mDetailBean.getPosts_detail() == null) {
            setNoDetailView();
            return;
        }
        showSuccessView();
        mPostBean.clear();
        mPostBean.add(mDetailBean.getPosts_detail());
        mAdapter.notifyDataSetChanged();
        mPostRecycler.setVisibility(View.VISIBLE);
        llEmptyView.setVisibility(View.GONE);


        getHeadItemHeigh(mPostRecycler);
        getHeadHeight();
    }


    /**
     * 有直播列表数据时调用
     */
    public void showSuccessView() {
        if (mLoadingLayout == null) return;
        setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
    }

    private void setNoDetailView() {
        if (mLoadingLayout == null || isFinishing()) return;
        if (!checkConnectionOk(HnBaseApplication.getContext())) {
            setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
            if (isHaveDetail && mPostBean.size() > 0) {

            } else {
                setLoadViewState(HnLoadingLayout.No_Network, mLoadingLayout);
            }

        } else if (llEmptyView != null) {
            mPostRecycler.setVisibility(View.GONE);
            llEmptyView.setVisibility(View.VISIBLE);
            FrescoExtKt.setControllerDefRes(empty_img,R.drawable.icon_def_empty);
        } else {
            mLoadingLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_community_delete));
            setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
        }
    }


    @Override
    public void onBackPressed() {
        if (iwHelper != null && !iwHelper.handleBackPressed()) {
            super.onBackPressed();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void updataMsg(EventBusBean bean) {
        if (HnConstants.EventBus.Community_Comment_Reply.equals(bean.getType())) {
            String id = bean.getObj().toString();
            HnCommunityCommentReplyModel.DBean.ReplyBean.ItemsBean itemsBean = (HnCommunityCommentReplyModel.DBean.ReplyBean.ItemsBean) bean.getOtherObj();
            if (!TextUtils.isEmpty(id)) {
                if (1 == bean.getPos()) {
                    if (mDetailBean != null && mDetailBean.getPosts_detail() != null) {
                        mDetailBean.getPosts_detail().setShort_posts_comment_num(mDetailBean.getPosts_detail().getShort_posts_comment_num() + 1);
                    }
                    EventBus.getDefault().post(new EventBusBean(1, HnConstants.EventBus.Community_Comment, mPostsId));
                } else {
                    if (mDetailBean != null && mDetailBean.getPosts_detail() != null) {
                        mDetailBean.getPosts_detail().setShort_posts_comment_num(mDetailBean.getPosts_detail().getShort_posts_comment_num() - 1);
                    }
                    EventBus.getDefault().post(new EventBusBean(0, HnConstants.EventBus.Community_Comment, mPostsId));
                }
                if (mDetailBean != null) {
                    mPostBean.clear();
                    mPostBean.add(mDetailBean.getPosts_detail());
                    if (mAdapter != null) mAdapter.notifyDataSetChanged();
                }
            }
        } else if (HnConstants.EventBus.Community_CommentReply_Delete_Success.equals(bean.getType())) {
            String id = bean.getObj().toString();
            if (!TextUtils.isEmpty(id)) {
                mDetailBean.getPosts_detail().setShort_posts_comment_num(mDetailBean.getPosts_detail().getShort_posts_comment_num() - 1);
                EventBus.getDefault().post(new EventBusBean(mDetailBean.getPosts_detail().getShort_posts_comment_num(), HnConstants.EventBus.Community_Comment_Delete_Success, mPostsId));
                if (mDetailBean != null) {
                    mPostBean.clear();
                    mPostBean.add(mDetailBean.getPosts_detail());
                    if (mAdapter != null) mAdapter.notifyDataSetChanged();
                }
            }
        }
    }


    @Override
    protected void onDestroy() {
        super.onDestroy();
        try {
            Jzvd.releaseAllVideos();
        } catch (Exception e) {
        }
        if (mDetailBean != null && !"Y".equals(mDetailBean.getIs_collect())) {
            EventBus.getDefault().post(new EventBusBean(0, HnConstants.EventBus.Community_Detail_Collect, mPostsId));
        }
        MediaManager.pause();
        HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
        MediaManager.release();
        EventBus.getDefault().unregister(this);
    }


    //#################################################  弹窗  ###############################################################


    private void showPopWindow(String postId, int position, String userId) {
        String popType;
        if (TextUtils.isEmpty(userId) || !userId.equals(HnUserControl.getInstance().getUserInfo().getUser_id())) {
            popType = HnCommunityPopModel.CommunityListAndDetail;
        } else {
            popType = HnCommunityPopModel.CommunityMine;
        }
        HnCommunityFunDialog.newInstance(popType, userId, postId, position,false,isSelect).setOnItemClickListener(new HnCommunityFunDialog.OnItemClickListener() {
            @Override
            public void itemClick(int type, String postId, int mPostItemPosition) {
                if (isFinishing()) return;
                if (HnCommunityPopModel.DELETE == type) {
                    setTipDialog("删除成功", HnTipDialog.Builder.ICON_TYPE_SUCCESS);
                    finish();
                }
            }
        }).show(getSupportFragmentManager(), "communityFun");
    }




    public void refreshComplete() {
        if (isFinishing()) return;
        if (mRefresh != null) {
            mRefresh.refreshComplete();
        }
    }
}
