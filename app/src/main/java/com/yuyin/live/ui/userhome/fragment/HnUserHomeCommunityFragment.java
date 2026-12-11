package com.yuyin.live.ui.userhome.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;

import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.config.HnConstants;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.recycler.FlowLayoutManager;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.recycler.HnSpacesFlowDecoration;
import com.hn.library.utils.DateUtils;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.edit.HnSkinCenterTextView;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.bean.HnChatFriendMsgBean;
import com.reslibrarytwo.bean.HnGiftSendSucceccBean;
import com.reslibrarytwo.event.HnGiftEvent;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnCommunityListModel;
import com.reslibrarytwo.model.HnCommunityPopModel;
import com.reslibrarytwo.model.HnFansGroupInfoModel;
import com.reslibrarytwo.model.HnHomeCateRoomModel;
import com.reslibrarytwo.model.HnSkillUserListModel;
import com.reslibrarytwo.model.HnUserMessageDetailModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;
import com.yuyin.live.ui.chat.activity.HnChatActivity;
import com.yuyin.live.ui.community.activity.HnCommunityPublishActivity;
import com.yuyin.live.ui.skillauth.activity.HnSkillAuthChooseSkillActivity;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.userhome.activity.HnUserHomeCommunityActivity;
import com.yuyin.live.ui.community.adapter.HsCommunityAdapter;
import com.yuyin.live.ui.userhome.adapter.HnUserHomeRoomListAdapter;
import com.yuyin.live.ui.userhome.adapter.HnUserHomeSkillAdapter;
import com.yuyin.live.base.fragment.BaseScollFragment;
import com.hn.library.base.BaseRequestStateListener;
import com.yuyin.live.biz.HnCommunityBiz;
import com.yuyin.live.biz.HnFansGroupBiz;
import com.yuyin.live.biz.HnHomeBiz;
import com.yuyin.live.biz.HnSkillBiz;
import com.yuyin.live.ui.community.dialog.HnCommunityFunDialog;
import com.hn.library.ext.ExtKt;
import com.yuyin.live.ui.fansgroup.HnFansGroupRankActivity;
import com.yuyin.live.ui.gift.dialog.HnGiftDialog;
import com.yuyin.live.ui.gift.HnOnSendGiftListener;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.room.activity.HnRoomEnterActivity;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;
import com.yuyin.live.track.HnTrackingConstant;
import com.yuyin.live.ui.userhome.adapter.HnUserHomeSkillNewAdapter;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;
import pl.droidsonroids.gif.GifDrawable;
import com.hn.library.fresco.SizedGifDrawable;
import com.opensource.svgaplayer.utils.AnimationTargetSize;
import pl.droidsonroids.gif.GifImageView;

public class HnUserHomeCommunityFragment extends BaseScollFragment implements BaseRequestStateListener {

    @BindView(R.id.mRvCommunity)
    RecyclerView mRvCommunity;
    @BindView(R.id.mIvRoomImg)
    FrescoImageView mIvRoomImg;
    @BindView(R.id.mTvRoomName)
    TextView mTvRoomName;
    @BindView(R.id.mIvGif)
    GifImageView mIvGif;
    @BindView(R.id.mTvRoomNameHint)
    TextView mTvRoomNameHint;
    @BindView(R.id.mLlInRoom)
    RelativeLayout mLlInRoom;
    @BindView(R.id.mTvFansNum)
    TextView mTvFansNum;
    @BindView(R.id.mRvFansHead)
    RecyclerView mRvFansHead;
    @BindView(R.id.mRlFansGroup)
    RelativeLayout mRlFansGroup;
    @BindView(R.id.mTvCancelAccountHint)
    TextView mTvCancelAccountHint;
    @BindView(R.id.mTvAge)
    TextView mTvAge;
    @BindView(R.id.mTvJob)
    TextView mTvJob;
    @BindView(R.id.mTvCity)
    TextView mTvCity;
    @BindView(R.id.mTvXZ)
    TextView mTvXZ;
    @BindView(R.id.mTvSkillTitle)
    TextView mTvSkillTitle;
    @BindView(R.id.mRvSkill)
    RecyclerView mRvSkill;
    @BindView(R.id.mTvPlayEach)
    HnSkinCenterTextView mTvPlayEach;
    @BindView(R.id.mTvRoomTitle)
    TextView mTvRoomTitle;
    @BindView(R.id.mRvRoom)
    RecyclerView mRvRoom;
    @BindView(R.id.mTvCommunityNum)
    TextView mTvCommunityNum;
    @BindView(R.id.mTvPublishCommunity)
    HnSkinCenterTextView mTvPublishCommunity;
    @BindView(R.id.mScrollView)
    ScrollView mScrollView;
    @BindView(R.id.mTvComEmptyView)
    TextView mTvComEmptyView;
    @BindView(R.id.tvSign)
    TextView tvSign;

    @BindView(R.id.mTvCommunityNums)
    TextView mTvCommunityNums;
    @BindView(R.id.mTvFollowNums)
    TextView mTvFollowNums;
    @BindView(R.id.mTvFansNums)
    TextView mTvFansNums;

    private HnUserMessageDetailModel.DBean mUserBean;
    private HnCommunityBiz mCommunityBiz;
    private String mUserId = "";
    private HsCommunityAdapter mImageAdapter;
    private HnUserHomeSkillNewAdapter mSkillAdapter;
    private HnUserHomeRoomListAdapter mRoomAdapter;

    private HnSkillBiz mSkillBiz;
    private HnHomeBiz mHomeBiz;
    private HnFansGroupBiz mFansBiz;

    public static HnUserHomeCommunityFragment newInstance(String id) {

        Bundle args = new Bundle();
        args.putString("id", id);
        HnUserHomeCommunityFragment fragment = new HnUserHomeCommunityFragment();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_user_home_community;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mUserId = getArguments().getString("id", "");
        mCommunityBiz = new HnCommunityBiz(mActivity);
        mCommunityBiz.setBaseRequestStateListener(this);
        mSkillBiz = new HnSkillBiz(mActivity);
        mSkillBiz.setListener(this);
        mHomeBiz = new HnHomeBiz(mActivity);
        mHomeBiz.setListener(this);
        mFansBiz = new HnFansGroupBiz(mActivity);
        mFansBiz.setListener(this);


        initRvCommunity();
        initRvRoom();
        initRvSkill();


    }

    private void initRvCommunity() {
        if (mActivity == null) return;
        mImageAdapter = new HsCommunityAdapter(new ArrayList<>(), false, false);
        mImageAdapter.setUserHomeCommunityStyle(true);
        mImageAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (mImageAdapter == null) return;
                if (position >= mImageAdapter.getData().size()) return;
                if (view.getId() == R.id.mIvImag) {
                    HnUserHomeActivity.luncher(mActivity, mImageAdapter.getData().get(position).getUser_id());
                } else if (view.getId() == R.id.mTvZanNum) {
                    if (TextUtils.isEmpty(mImageAdapter.getData().get(position).getPosts_like_id()) || "0".equals(mImageAdapter.getData().get(position).getPosts_like_id())) {
                        mCommunityBiz.setCommunityZan(mImageAdapter.getData().get(position).getShort_posts_id(), "Y", position);
                    } else {
                        mCommunityBiz.setCommunityZan(mImageAdapter.getData().get(position).getShort_posts_id(), "N", position);
                    }
                } else if (view.getId() == R.id.mTvReport) {
                    showPopWindow(mImageAdapter.getData().get(position).getShort_posts_id(), mImageAdapter.getData().get(position).getUser_id(), position);
                } else if (view.getId() == R.id.mTvGiftNum) {
                    HnGiftDialog.newInstance(mImageAdapter.getData().get(position).getShort_posts_id(), mImageAdapter.getData().get(position).getUser_id(),
                            mImageAdapter.getData().get(position).getUser_nickname(), mImageAdapter.getData().get(position).getUser_avatar(),
                            null, HnGiftDialog.SendUserCommunity, false)
                            .setOnSendGiftListener(new HnOnSendGiftListener() {
                                @Override
                                public void onSuccess(HnGiftSendSucceccBean bean) {
                                    if (getActivity() == null || mActivity == null) return;
                                    HnToastUtils.showCenterToast(HnUiUtils.getString(R.string.send_gift_success));
                                    if (mImageAdapter == null) return;
                                    if (position < mImageAdapter.getData().size()) {
                                        mImageAdapter.getData().get(position).setShort_posts_gift_num(mImageAdapter.getData().get(position).getShort_posts_gift_num() + 1);
                                        if (mImageAdapter != null)
                                            mImageAdapter.notifyItemChanged(position);
                                    }
                                }

                                @Override
                                public void onWall(String mRoomOrPostId, String mUserId, String mUserName, String mUserAvater, ArrayList<TtEnterRoomMessageModel.DBean.RoomSeatBean> mMicData, String mSendType, boolean mPublicChat, boolean mInRoom, HnGiftEvent mSelectGift) {

                                }
                            }).show(mActivity.getSupportFragmentManager(), "gift");
                }
            }
        });
        mRvCommunity.setHasFixedSize(true);
        mRvCommunity.setNestedScrollingEnabled(false);
        mRvCommunity.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false) {
            @Override
            public boolean canScrollHorizontally() {
                return false;
            }

            @Override
            public boolean canScrollVertically() {
                return false;
            }
        });
        mRvCommunity.setAdapter(mImageAdapter);

    }

    private void initRvRoom() {
        if (mActivity == null) return;
        mRvRoom.setLayoutManager(new HnLinearLayoutManager(mActivity, GridLayoutManager.HORIZONTAL, false) {
            @Override
            public boolean canScrollVertically() {
                return false;
            }
        });
        mRvRoom.setHasFixedSize(true);
        mRoomAdapter = new HnUserHomeRoomListAdapter(HnUserControl.getInstance().isMe(mUserId));
        mRoomAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (position >= mRoomAdapter.getDefItemCount()) return;
                switch (view.getId()) {
                    case R.id.tvExitManager:
                        if (mUserBean == null) return;
                        if (TtRoomConstans.userIsAdmin(mRoomAdapter.getItem(position).getUser_role_flg()) && HnUserControl.getInstance().isMe(mUserBean.getUser_id())) {
                            CommDialog.newInstance(getActivity()).setClickListen(new CommDialog.TwoSelDialog() {
                                @Override
                                public void leftClick() {
                                }

                                @Override
                                public void rightClick() {
                                    if (position >= mRoomAdapter.getDefItemCount() || mUserBean == null)
                                        return;
                                    setRoomAdmin(mRoomAdapter.getItem(position).getRoom_id(), mUserBean.getUser_id(), "Y", position);
                                }
                            }).setContent("是否取消房间的管理").showDialog();
                        }
                        break;
                }
            }
        });
        mRoomAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (position >= mRoomAdapter.getDefItemCount()) return;
                HnHomeCateRoomModel.DBean.ListBean bean = mRoomAdapter.getItem(position);
                if (TtRoomConstans.ROOM_LIVE.equals(bean.getRoom_category())) {
                    HnRoomEnterActivity.actionStart(mActivity, HnTrackingConstant.Companion.getENTER_ROOM_USER_HOME_PAGE(), bean.getRoom_id(), false, bean.getRoom_user_id(), mUserId);
                } else {
                    if ("Y".equals(bean.getRoom_open_flg()) || HnUserControl.getInstance().isMe(bean.getRoom_user_id())) {
                        HnRoomEnterActivity.actionStart(mActivity,
                                HnTrackingConstant.Companion.getENTER_ROOM_USER_HOME_PAGE(),
                                bean.getRoom_id(),
                                "Y".equals(bean.getRoom_auth_flg()) ? true : false,
                                bean.getRoom_user_id(), mUserId);
                    } else {
                        mActivity.setTipDialog(HnUiUtils.getString(R.string.room_is_close), HnTipDialog.Builder.ICON_TYPE_SUCCESS);
                    }
                }
            }
        });
        mRvRoom.setAdapter(mRoomAdapter);
    }

    private void initRvSkill() {
        if (mActivity == null) return;
        mRvSkill.addItemDecoration(new HnSpacesFlowDecoration(HnDimenUtil.dp2px(getActivity(), 10), HnDimenUtil.dp2px(getActivity(), 8)));
//        mRvSkill.setLayoutManager(new FlowLayoutManager() {
//            @Override
//            public boolean canScrollVertically() {
//                return false;
//            }
//
//            @Override
//            public boolean canScrollHorizontally() {
//                return false;
//            }
//        });
        mRvSkill.setLayoutManager(new GridLayoutManager(getActivity(), 2));
        mRvSkill.setHasFixedSize(true);
        mSkillAdapter = new HnUserHomeSkillNewAdapter(HnUserControl.getInstance().isMe(mUserId));
        mSkillAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
//                if (position >= mSkillList.size()) return;
                switch (view.getId()) {
                    case R.id.mRlRoot:
                        if (mActivity == null) return;
                        if (mUserBean == null) return;
                        HnChatActivity.luncher(getActivity(), new HnChatFriendMsgBean(mUserId,
                                mUserBean.getUser_avatar(),
                                mUserBean.getUser_nickname(),
                                mUserBean.getUser_frame_source(),
                                mUserBean.getUser_bubble_info()
                        ), false);
                        break;
//                    case R.id.mTvOrders:
//                        HnSkillSureOrderDialog
//                                .newInstance(mSkillList.get(position).getUser_id(), mSkillList.get(position).getTechnician_id())
//                                .show(getChildFragmentManager(), "");
//                        break;
                }
            }
        });
        mRvSkill.setAdapter(mSkillAdapter);
    }

    private void initRvFansGroup(List<HnFansGroupInfoModel.DBean.ListBeanX> list) {
        if (mRvFansHead != null && mActivity != null) {
            mRvFansHead.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.HORIZONTAL, false) {
                @Override
                public boolean canScrollVertically() {
                    return false;
                }

                @Override
                public boolean canScrollHorizontally() {
                    return false;
                }
            });
            mRvFansHead.setOnTouchListener(new View.OnTouchListener() {
                @Override
                public boolean onTouch(View v, MotionEvent event) {
                    if (mRvFansHead != null) {
                        return mRvFansHead.onTouchEvent(event);
                    }
                    return true;
                }
            });
            mRvFansHead.setAdapter(new CommRecyclerAdapter() {
                @Override
                protected void onBindView(BaseViewHolder holder, int position) {
                    if (mActivity == null && position >= list.size()) return;
                    FrescoConfig.getGlideGifController(mActivity, holder.getView(R.id.ivHead), list.get(position).getUser_avatar());
                }

                @Override
                protected int getLayoutID(int position) {
                    return R.layout.adapter_fans_group_userhome_item;
                }

                @Override
                public int getItemCount() {
                    return list.size();
                }
            });
        }
    }

    /**
     * 动态发布权限
     */
    public synchronized void getCommunityPublishPermission() {
        mActivity.showDoing("", null);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_SHORTPOSTS_CHECKRULE))
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (mActivity==null||mActivity.isFinishing()) return;
                        mActivity.done();
                        openActivity(HnCommunityPublishActivity.class);

                    }

                    @Override
                    public void onRequestFailure(final int code, String msg) {
                        if (mActivity==null||mActivity.isFinishing()) return;
                        mActivity.done();
                        if (HnServiceErrorUtil.NOT_BIND_PHONE == code) {
                            HnBindPhoneHintActivity.luncher(mActivity);
                        } else {
                            HnToastUtils.showCenterToast(msg);
                        }

                    }
                });
    }


    public void updateUserBean(HnUserMessageDetailModel.DBean userBean) {
        if (mScrollView == null || userBean == null) {
            showUserInfoView(false);
            return;
        }
        this.mUserBean = userBean;

        tvSign.setText(TextUtils.isEmpty(mUserBean.getUser_intro()) ? "Ta很懒，还没有签名哦~" : mUserBean.getUser_intro());
        mTvCommunityNums.setText(TextUtils.isEmpty(mUserBean.getUser_posts_total()) ? "0" : mUserBean.getUser_posts_total());
        mTvFollowNums.setText(TextUtils.isEmpty(mUserBean.getUser_follow_total()) ? "0" : mUserBean.getUser_follow_total());
        mTvFansNums.setText(TextUtils.isEmpty(mUserBean.getUser_fans_total()) ? "0" : mUserBean.getUser_fans_total());


        if ("Y".equals(mUserBean.getUser_written_off_flg()) || "Y".equals(mUserBean.getUser_login_forbid_flg())) {
            showUserInfoView(false);
            showCancelAccountHint();
            ((HnUserHomeActivity) mActivity).setMyFansGroupVisible(false);
        } else {
            showUserInfoView(true);
            if (mSkillBiz != null) {
                mSkillBiz.getUserSkill(mUserBean.getUser_id());
            }
//            if (mHomeBiz != null) {
//                mHomeBiz.getUserAllRoomListData(TtRoomConstans.ROOM_LIST_TYPE_USER, "-1", mUserBean.getUser_id());
//            }
            if (mFansBiz != null) {
                mFansBiz.getFansGroupInfo(mUserBean.getUser_id(), 1, false, 3);
            }

            if (HnUserControl.getInstance().isMe(mUserBean.getUser_id())) {
                mTvCommunityNum.setText("我的动态(" + mUserBean.getUser_posts_total() + ")");
            } else {
                mTvCommunityNum.setText("Ta的动态(" + mUserBean.getUser_posts_total() + ")");
            }

            mTvJob.setText((TextUtils.isEmpty(mUserBean.getUser_profession()) ? "保密" : mUserBean.getUser_profession()));
            mTvCity.setText((TextUtils.isEmpty(mUserBean.getUser_city()) ? "保密" : mUserBean.getUser_city()));
            mTvXZ.setText((TextUtils.isEmpty(mUserBean.getUser_constellation()) ? "保密" : mUserBean.getUser_constellation()));

            mTvAge.setText(String.valueOf(DateUtils.getAge(mUserBean.getUser_birth())));
            mTvAge.setSelected(HnConstants.GIRL.equals(mUserBean.getUser_gender()));


            //是否在房间
            if ("Y".equals(mUserBean.getUser_written_off_flg())
                    || "Y".equals(mUserBean.getUser_login_forbid_flg())
                    || TextUtils.isEmpty(mUserBean.getRoom_id())
                    || "0".equals(mUserBean.getRoom_id())) {
                mLlInRoom.setVisibility(View.GONE);
            } else {
                mLlInRoom.setVisibility(View.GONE);
                AnimationTargetSize.cancel(mIvGif);
                AnimationTargetSize.withSize(mIvGif, (targetWidth, targetHeight) -> {
                    try {
                        GifDrawable gifFromResource = SizedGifDrawable.fromResource(getResources(),
                                R.drawable.icon_white_wave_gif, targetWidth, targetHeight);
                        mIvGif.setImageDrawable(gifFromResource);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                });
                if (HnUserMessageDetailModel.ROOM_TYPE_Music_Team.equals(mUserBean.getRoom_type())) {
                    FrescoExtKt.setControllerDefUrl(mIvRoomImg, mUserBean.getUser_avatar());
                    mTvRoomName.setText("正在组队房");
                    mTvRoomNameHint.setText(mUserBean.getText());
                } else if (HnUserMessageDetailModel.ROOM_TYPE_Music_Game.equals(mUserBean.getRoom_type())) {
                    FrescoExtKt.setControllerDefUrl(mIvRoomImg, mUserBean.getUser_avatar());
                    mTvRoomName.setText("正在游戏房");
                    mTvRoomNameHint.setText(mUserBean.getText());
                } else if (mUserBean.getUser_enter_room() == null
                        || "0".equals(mUserBean.getUser_enter_room().getRoom_id())
                        || !"Y".equals(mUserBean.getUser_enter_room().getRoom_open_flg())) {
                    mLlInRoom.setVisibility(View.GONE);
                    mTvRoomName.setSelected(false);
                } else if (HnUserMessageDetailModel.ROOM_TYPE_Live.equals(mUserBean.getRoom_type())) {
                    //直播间
                    if (mUserBean.getUser_enter_room() != null) {
                        if (!TextUtils.isEmpty(mUserBean.getUser_enter_room().getRoom_cover())) {
                            FrescoExtKt.setControllerDefStatic(mIvRoomImg, mUserBean.getUser_enter_room().getRoom_cover());
                            mTvRoomName.setText("正在直播房");
                            mTvRoomNameHint.setText(mUserBean.getUser_enter_room().getRoom_name());
                        }
                    }
                } else {
                    FrescoExtKt.setControllerDefStatic(mIvRoomImg, mUserBean.getUser_enter_room().getRoom_cover());
                    mTvRoomName.setText(getString(R.string.party_room_status, HnAppConfigUtil.getAppName()));
                    mTvRoomNameHint.setText(mUserBean.getUser_enter_room().getRoom_name());
                }
            }
            refreshComplete();
        }
    }


    @Override
    public void fetchData() {
        if (mActivity != null) {
            mUserBean = ((HnUserHomeActivity) mActivity).getUserInfo();
        }
        getCommunityData(mUserId);
    }

    //目前它只拿了五条
    public void getCommunityData(final String type) {
        HnHashMap param = new HnHashMap();
        param.put("page", "1");
        param.put("pagesize", "5");
        param.put("position", type);
        param.put("user_posts_all", "Y");
//        param.put("user_voice_flg", "N");
        OkGo.<HnCommunityListModel>post(NetConstant.setHttpUrl(HnUrl.USER_SHORTPOSTS_INDEX))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnCommunityListModel>() {
                    @Override
                    public void onRequestSuccess(HnCommunityListModel model, String response) {
                        if (getActivity() == null || mRvCommunity == null || mImageAdapter == null)
                            return;
                        if (model.getD().getItems() != null) {
                            mImageAdapter.setList(model.getD().getItems());
                        }
                        showCommunityView(mImageAdapter.getDefItemCount() > 0);
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (getActivity() == null || mRvCommunity == null) return;
                        showCommunityView(mImageAdapter.getDefItemCount() > 0);
                    }
                });
    }

    @Override
    public void requesting() {

    }

    private void showPopWindow(String postId, String userId, int position) {
        String popType;
        if (TextUtils.isEmpty(userId) || !userId.equals(HnUserControl.getInstance().getUserInfo().getUser_id())) {
            popType = HnCommunityPopModel.CommunityListAndDetail;
        } else {
            popType = HnCommunityPopModel.CommunityMine;
        }

        HnCommunityFunDialog.newInstance(popType, userId, postId, position).setOnItemClickListener(new HnCommunityFunDialog.OnItemClickListener() {
            @Override
            public void itemClick(int type, String postId, int mPostItemPosition) {
                if (mActivity == null || mImageAdapter == null) return;
                if (HnCommunityPopModel.DELETE == type) {
                    mActivity.setTipDialog("删除成功", HnTipDialog.Builder.ICON_TYPE_SUCCESS);
                    if (mPostItemPosition >= mImageAdapter.getData().size() || mPostItemPosition < 0)
                        return;
                    mImageAdapter.getData().remove(mPostItemPosition);
                    if (mImageAdapter != null) mImageAdapter.notifyItemRemoved(mPostItemPosition);

                }
            }
        }).show(mActivity.getSupportFragmentManager(), "communityFun");
    }


    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mCommunityBiz == null) return;
        if (mCommunityBiz.Commnunity_Zan.equals(type)) {
            if (TextUtils.isEmpty(response)) return;
            int item = Integer.parseInt(obj.toString());
            if (mImageAdapter == null) return;
            if (item >= mImageAdapter.getData().size()) return;
            if (TextUtils.isEmpty(mImageAdapter.getData().get(item).getPosts_like_id()) || "0".equals(mImageAdapter.getData().get(item).getPosts_like_id())) {
                mImageAdapter.getData().get(item).setPosts_like_id(response);
                mImageAdapter.getData().get(item).setShort_posts_like_num(mImageAdapter.getData().get(item).getShort_posts_like_num() + 1);
            } else {
                mImageAdapter.getData().get(item).setPosts_like_id(null);
                mImageAdapter.getData().get(item).setShort_posts_like_num(mImageAdapter.getData().get(item).getShort_posts_like_num() - 1);
            }
            if (mImageAdapter != null) mImageAdapter.notifyItemChanged(item);
        } else if (mSkillBiz.SkillUserSkill.equals(type)) {
            refreshComplete();
            HnSkillUserListModel model = (HnSkillUserListModel) obj;
            if (model != null && model.getD() != null && model.getD().getList() != null) {
                mSkillAdapter.setList(model.getD().getList());
            }
            isShowSkill(!mSkillAdapter.getData().isEmpty());
        } else if (mHomeBiz.HomeRoomList.equals(type)) {
            refreshComplete();
//            HnHomeCateRoomModel model = (HnHomeCateRoomModel) obj;
//            if (model.getD() != null && model.getD().getList() != null) {
//                mRoomAdapter.setList(model.getD().getList());
//            }
//            ExtKt.visible(mRvRoom, mRoomAdapter.getDefItemCount() > 0);
//            ExtKt.visible(mTvRoomTitle, mRoomAdapter.getDefItemCount() > 0);

        } else if (mFansBiz.FansGroupInfo.equals(type)) {
            HnFansGroupInfoModel model = (HnFansGroupInfoModel) obj;
            if (model == null || model.getD() == null) {
//                ExtKt.visible(mRlFansGroup, false);
                ((HnUserHomeActivity) mActivity).setMyFansGroupVisible(false);
            } else if (model.getD().getGroup_info() != null) {
                if (TextUtils.isEmpty(model.getD().getGroup_info().getGroup_name())
                        || mUserBean == null
                        || "Y".equals(mUserBean.getUser_written_off_flg())
                        || "Y".equals(mUserBean.getUser_login_forbid_flg())) {
//                    ExtKt.visible(mRlFansGroup, false);
                    ((HnUserHomeActivity) mActivity).setMyFansGroupVisible(false);
                } else {
//                    ExtKt.visible(mRlFansGroup, true);
                    ((HnUserHomeActivity) mActivity).setMyFansGroupVisible(true);
                    mTvFansNum.setText(model.getD().getGroup_info().getFans_total_number() + " 人");
                    if (model.getD().getList() != null) {
                        initRvFansGroup(model.getD().getList());
                    }
                }
            }

        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {

    }

    @Override
    public void pullToRefresh() {
        fetchData();
    }

    @Override
    public void refreshComplete() {
        if (mActivity == null) return;
        if (this.getActivity() instanceof HnUserHomeActivity) {
            ((HnUserHomeActivity) (this.getActivity())).refreshComplete();
        }
    }


    @Override
    public View getScrollableView() {
        return mScrollView;
    }

    @OnClick({R.id.mLlInRoom, R.id.mRlFansGroup, R.id.mTvCommunityNum, R.id.mTvPlayEach, R.id.mTvPublishCommunity})

    public void onBindClick(View view) {
        switch (view.getId()) {
            case R.id.mTvCommunityNum:
                if (mUserBean == null)return;
                HnUserHomeCommunityActivity.luncher(mActivity, mUserBean.getUser_id(), mUserBean.getUser_nickname());
                break;
            case R.id.mLlInRoom:
                if (mUserBean == null
                        || TextUtils.isEmpty(mUserBean.getRoom_id())
                        || "0".equals(mUserBean.getRoom_id())
                        || mActivity == null
                )
                    return;
                if (HnUserMessageDetailModel.ROOM_TYPE_Music_Team.equals(mUserBean.getRoom_type())) {
                    ((HnUserHomeActivity) mActivity).enterRoom();
                } else if (HnUserMessageDetailModel.ROOM_TYPE_Live.equals(mUserBean.getRoom_type())) {
                    //进入直播间
                    HnRoomEnterActivity.actionStart(mActivity, HnTrackingConstant.Companion.getENTER_ROOM_USER_HOME_PAGE(), mUserBean.getRoom_id(), false, "", mUserBean.getUser_id());
                } else if (HnUserMessageDetailModel.ROOM_TYPE_Music_Game.equals(mUserBean.getRoom_type())) {

                } else if (mUserBean.getUser_enter_room() != null
                        && !"0".equals(mUserBean.getUser_enter_room().getRoom_id())
                        && "Y".equals(mUserBean.getUser_enter_room().getRoom_open_flg())) {
                    HnRoomEnterActivity.actionStart(mActivity, HnTrackingConstant.Companion.getENTER_ROOM_USER_HOME_PAGE(), mUserBean.getUser_enter_room().getRoom_id(), false,
                            mUserBean.getUser_enter_room().getRoom_user_id(), mUserBean.getUser_id());
                }
                break;
            case R.id.mRlFansGroup:
                if (mUserBean != null) {
                    HnFansGroupRankActivity.Companion.actionStart(mActivity, mUserBean.getUser_id(), mUserBean.getUser_nickname());
                }
                break;
            case R.id.mTvPlayEach:
                HnSkillAuthChooseSkillActivity.luncher(mActivity);
                break;
            case R.id.mTvPublishCommunity:
                getCommunityPublishPermission();
                break;
        }
    }

    private void isShowSkill(boolean show) {
        if (mUserBean == null || mTvSkillTitle == null || mRvSkill == null || mTvPlayEach == null)
            return;
        ExtKt.visible(mTvSkillTitle, show);
        ExtKt.visible(mRvSkill, show);
//            ExtKt.visible(mTvPlayEach, true);
    }

    private void showUserInfoView(boolean show) {
        if (mLlInRoom == null) return;
        ExtKt.visible(mLlInRoom, false);

        ExtKt.visible(mTvSkillTitle, show);
        ExtKt.visible(mRvSkill, show);
        ExtKt.visible(mTvAge, show);
//        ExtKt.visible(mTvPlayEach, show);

//        ExtKt.visible(mTvRoomTitle, show);
//        ExtKt.visible(mRvRoom, show);

    }

    private void showCommunityView(boolean show) {

        ExtKt.visible(mRvCommunity, show);
        ExtKt.visible(mTvComEmptyView, !show);
        ExtKt.visible(mTvPublishCommunity, HnUserControl.getInstance().isMe(mUserId));
//        ExtKt.visible(mTvComEmptyView, false);
//        ExtKt.visible(mRvCommunity, false);
//        ExtKt.visible(mTvPublishCommunity, false);
    }


    public void showCancelAccountHint() {
        if (mTvCancelAccountHint == null) return;
        if ("Y".equals(mUserBean.getUser_login_forbid_flg())) {
            mTvCancelAccountHint.setText(R.string.fenghao_user_home);
        } else {
            mTvCancelAccountHint.setText(R.string.cancel_account_user_home);
        }
        mTvCancelAccountHint.setVisibility(View.VISIBLE);
    }

    public void hideCancelAccountHint() {
        if (mTvCancelAccountHint == null) return;
        mTvCancelAccountHint.setVisibility(View.GONE);
    }

    private void setRoomAdmin(String room_id, String userId, String state, int pos) {
        mActivity.showDoing("", null);
        HnHashMap param = new HnHashMap();
        param.put("room_id", room_id);
        param.put("to_user_id", userId);
        param.put("remove_flg", state);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_SETADMIN))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (getActivity() == null) return;
                        mActivity.done();
                        HnToastUtils.showCenterToast((R.string.have_remove));
                        if (pos >= mRoomAdapter.getDefItemCount()) return;
                        mRoomAdapter.removeAt(pos);

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (getActivity() == null) return;
                        mActivity.done();
                        HnToastUtils.showCenterToast(msg);
                    }
                });
    }
}
