package com.yuyin.live.room.fragment;

import android.os.Bundle;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.chad.library.adapter.base.listener.OnLoadMoreListener;

import com.hn.library.base.BaseFragment;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.reslibrarytwo.model.TtUserMessageDialogModel;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnRoomBiz;
import com.yuyin.live.ui.inputdialog.HnInputTextDialog;
import com.yuyin.live.ui.inputdialog.HnOnInputTextSendListener;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.room.activity.HnRoomActivity;
import com.yuyin.live.room.adapter.HnRoomUserAdapter;
import com.yuyin.live.room.dialog.HnRoomAdminFunDialog;
import com.yuyin.live.room.dialog.HnRoomUserMsgDialog;
import com.yuyin.live.room.entity.HnRoomPublicChatBean;
import com.yuyin.live.room.model.HnRoomOnlineUserModel;
import com.yuyin.live.room.model.RoomMsgSendModel;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;
import com.yuyin.live.room.model.TtRoomSendMessageModel;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;

/**
 * 房间用人数
 */

public class HnRoomUserFragment extends BaseFragment implements BaseRequestStateListener {
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mRefresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.mLoading)
    HnLoadingLayout mLoadLayout;
    @BindView(R.id.tvFollowAll)
    TextView tvFollowAll;
    @BindView(R.id.rlRoot)
    RelativeLayout rlRoot;

    private View mEmptyLayout;
    private HnRoomUserAdapter mAdapter;
    private List<HnRoomOnlineUserModel.DBean.ListBean> mData = new ArrayList<>();
    private int mPage = 1;
    private String mRoomId;
    private String mType;
    private TtEnterRoomMessageModel.DBean mRoomBean;
    private HnRoomBiz mRoomBiz;
    private HnInputTextDialog mInputDialog;

    private int can_follow_user_count = 0;

    /**
     * @param roomId 房间ID
     * @param bean
     * @return
     */
    public static HnRoomUserFragment newInstance(String roomId, TtEnterRoomMessageModel.DBean bean) {
        Bundle bundle = new Bundle();
        HnRoomUserFragment fragment = new HnRoomUserFragment();
        bundle.putString("roomId", roomId);
        bundle.putParcelable("bean", bean);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_room_user;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mRoomId = getArguments().getString("type");
        mType = getArguments().getString("name");
        mRoomBean = getArguments().getParcelable("obj");
        mRoomBiz = new HnRoomBiz(mActivity);
        mRoomBiz.setListener(this);
        initListener();

    }

    public void resetMarginTop(int height){
        if (mLoadLayout == null) return;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) mLoadLayout.getLayoutParams();
        layoutParams.topMargin = height;
        mLoadLayout.setLayoutParams(layoutParams);
    }

    @Override
    protected void initData() {
        getData();
    }

    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (isVisibleToUser && getActivity() != null) {
            mPage = 1;
            getData();
        }
    }

    private void initListener() {
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mPage = 1;
                getData();
            }
        });
        mActivity.setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mLoadLayout.setOnReloadListener(v -> {
            mPage = 1;
            getData();
        });
        mRecycler.setLayoutManager(new HnLinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false));
        mAdapter = new HnRoomUserAdapter(mData);
        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(new OnLoadMoreListener() {
            @Override
            public void onLoadMore() {
                mPage += 1;
                getData();
            }
        });

        mAdapter.setAdminAndOwenr(mRoomBean.getUser_role_flg());

        /**空数据*/
        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_data));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);

        mRecycler.setAdapter(mAdapter);

     /*   mAdapter.setLoadMoreView(new CustomLoadMoreView());
        mAdapter.setPreLoadNumber(6);
        mAdapter.setOnLoadMoreListener(new BaseQuickAdapter.RequestLoadMoreListener() {
            @Override
            public void onLoadMoreRequested() {

            }
        }, mRecycler);*/
        mAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            if (!showCanClickTouch()) return;
            if (position >= mData.size()) return;
            try {
                synchronized (this) {
                    switch (view.getId()) {
                        case R.id.mIvHead:
                            if(getActivity()==null||mActivity==null)return;
                            mActivity.showDoing("",null);
                            HnUserControl.getInstance().getRoomUserCardMessage(mData.get(position).getUser_id(), mRoomId, new HnUserControl.OnUserFollowListener() {
                                @Override
                                public void onSuccess(String uid, String state, Object obj) {
                                    if(getActivity()==null||mActivity==null)return;
                                    mActivity.done();
                                    if (position >= mData.size()) return;
                                    HnRoomUserMsgDialog.newInstance((TtUserMessageDialogModel.DBean) obj, mData.get(position).getUser_id(),
                                            mRoomId, true)
                                            .setOnUserMsgClickListener((type, userId) -> {
                                                if (HnRoomUserMsgDialog.UserAdmin.equals(type)) {
                                                    if (userId.equals(mData.get(position).getUser_id())) {
                                                        mData.get(position).setUser_role_flg(TtRoomConstans.ROOM_ROLE_NORMAL);
                                                        if (mAdapter != null)
                                                            mAdapter.notifyItemChanged(position);
                                                    } else {
                                                        for (int i = 0; i < mData.size(); i++) {
                                                            if (userId.equals(mData.get(i).getUser_id())) {
                                                                mData.get(i).setRoom_user_chat_forbidden_flg("N");
                                                                if (mAdapter != null)
                                                                    mAdapter.notifyItemChanged(i);
                                                                break;
                                                            }
                                                        }
                                                    }
                                                } else if (HnRoomUserMsgDialog.UserShutUp.equals(type)) {
                                                    if (userId.equals(mData.get(position).getUser_id())) {
                                                        mData.get(position).setRoom_user_chat_forbidden_flg("N");
                                                        if (mAdapter != null)
                                                            mAdapter.notifyItemChanged(position);
                                                    } else {
                                                        for (int i = 0; i < mData.size(); i++) {
                                                            if (userId.equals(mData.get(i).getUser_id())) {
                                                                mData.get(i).setRoom_user_chat_forbidden_flg("N");
                                                                if (mAdapter != null)
                                                                    mAdapter.notifyItemChanged(i);
                                                                break;
                                                            }
                                                        }
                                                    }

                                                } else if (HnRoomUserMsgDialog.UserAtUser.equals(type)) {
                                                    if (mInputDialog == null) initInputDialog();
                                                    mInputDialog.setHintText("@" + userId, true);
                                                    showInputMsgDialog();
                                                }
                                            }).show(mActivity.getSupportFragmentManager(), "userMessageDialog");
                                }

                                @Override
                                public void onError(int errCode, String msg) {
                                    if(getActivity()==null||mActivity==null)return;
                                    mActivity.done();
                                    HnToastUtils.showToastShort(msg);
                                }
                            });

                            break;
                        case R.id.mRlClick:
                            if (HnUserControl.getInstance().isMe(mData.get(position).getUser_id())) return;
                            if (TtRoomConstans.userIsSuperAdmin(mRoomBean.getUser_role_flg())) {
                                setFunDialog(position);
                            } else if (TtRoomConstans.userIsOwner(mRoomBean.getUser_role_flg()) && !TtRoomConstans.userIsSuperAdmin(mData.get(position).getUser_role_flg())) {
                                setFunDialog(position);
                            } else if (TtRoomConstans.userIsAdmin(mRoomBean.getUser_role_flg())
                                    && !TtRoomConstans.userIsOwner(mData.get(position).getUser_role_flg())
                                    && !TtRoomConstans.userIsSuperAdmin(mData.get(position).getUser_role_flg())) {
                                setFunDialog(position);
                            }

                            break;
                        case R.id.tvFollow:
                            String flg = "Y";
                            if (0 == mData.get(position).getFollow_flg()){
                                flg = "N";
                            }
                            HnUserControl.getInstance().setFollowState(mData.get(position).getUser_id(), flg, new HnUserControl.OnUserFollowListener() {
                                @Override
                                public void onSuccess(String uid, String state, Object obj) {
                                    if (getActivity()==null ||position>=mData.size()|| !mData.get(position).getUser_id().equals(uid))
                                        return;
                                    if ("Y".equals(state)) {
                                        mData.get(position).setFollow_flg(0);
                                        can_follow_user_count--;
                                    } else {
                                        mData.get(position).setFollow_flg(1);
                                        can_follow_user_count++;
                                    }
                                    if (mAdapter != null) {
                                        mAdapter.notifyItemChanged(position);
                                    }
                                    isFollowAll();
                                }

                                @Override
                                public void onError(int errCode, String msg) {
                                    if (getActivity()==null) return;
                                    HnToastUtils.showCenterToast( msg);
                                }
                            });
                            break;
                    }
                }
            } catch (Exception e) {
            }
        });

    }

    private void isFollowAll(){
        if (0 == can_follow_user_count){
            tvFollowAll.setTextColor(ContextCompat.getColor(mActivity,R.color.room_online_follow));
            tvFollowAll.setBackground(ContextCompat.getDrawable(mActivity,R.drawable.live_btn_start_bg_half));
        }else {
            tvFollowAll.setTextColor(ContextCompat.getColor(mActivity,R.color.comm_text_color_white));
            tvFollowAll.setBackground(ContextCompat.getDrawable(mActivity,R.drawable.live_btn_start_bg));
        }
    }

    @OnClick({R.id.tvFollowAll})
    public void onClick(View view){
        if (!showCanClickTouch()) return;
        switch (view.getId()){
            case R.id.tvFollowAll:
                HnUserControl.getInstance().followAll(mRoomId, new HnUserControl.OnUserFollowListener() {
                    @Override
                    public void onSuccess(String uid, String state, Object obj) {
                        if (getActivity()==null||mData == null || mData.size() <= 0) return;
                        for (HnRoomOnlineUserModel.DBean.ListBean bean : mData) {
                            bean.setFollow_flg(1);
                        }
                        if (mAdapter != null){
                            mAdapter.notifyDataSetChanged();
                        }
                        can_follow_user_count = 0;
                        isFollowAll();
                    }

                    @Override
                    public void onError(int errCode, String msg) {
                        if (getActivity()==null) return;
                        HnToastUtils.showCenterToast(msg);
                    }
                });
                break;
        }
    }

    public void setIdAdmin(boolean idAdmin){
        mRoomBean.setUser_role_flg(idAdmin?TtRoomConstans.ROOM_ROLE_ADMIN:TtRoomConstans.ROOM_ROLE_NORMAL);
        mAdapter.setAdminAndOwenr(mRoomBean.getUser_role_flg());
    }
    /**
     * 发消息弹出框
     */
    private void showInputMsgDialog() {
        if (mInputDialog == null) initInputDialog();
        mInputDialog.setRoomId(mRoomId);
        mInputDialog.show(getChildFragmentManager(), "roomInput");

    }

    private void initInputDialog() {
        mInputDialog=HnInputTextDialog.newInstance().setOnInputTextSendListener(new HnOnInputTextSendListener() {
            @Override
            public void onTextSend(String msg, boolean emotion, boolean isReplyUser) {
                if (getActivity() == null || TextUtils.isEmpty(mRoomId)) return;
                if (TextUtils.isEmpty(msg)) {
                    return;
                }
                mRoomBiz.sendRoomPubMsg(mRoomId, msg, emotion, new BaseRequestStateListener() {
                    @Override
                    public void requesting() {
                    }

                    @Override
                    public void requestSuccess(String type, String response, Object obj) {
                        if (mActivity == null || mActivity.isFinishing() || mRoomBiz == null)
                            return;
                        mActivity.done();
                        TtRoomSendMessageModel model = (TtRoomSendMessageModel) obj;
                        if (model.getD() != null && model.getD().getMsg_push_data() != null) {
                            if (getActivity() instanceof HnRoomActivity) {
                                ((HnRoomActivity) getActivity()).matchImMessage(model.getD().getMsg_push_data());
                            }
                        }
                    }

                    @Override
                    public void requestFail(String type, int code, String m) {
                        if (mActivity == null || mActivity.isFinishing()) return;
                        mActivity.done();
                        if (code == HnServiceErrorUtil.ROOM_MSG_FORBIDDEN) {
                            if (HnUserControl.getInstance().getUserInfo() == null) {
                                return;
                            }
                            EventBus.getDefault().post(new RoomMsgSendModel(new HnRoomPublicChatBean.Builder()
                                    .setItemType(HnRoomPublicChatBean.MSG_NOMAL_MSG)
                                    .setForbiddenMsg(m)
                                    .setIsForbidden(true)
                                    .setContent(msg)
                                    .setUserId(HnUserControl.getInstance().getUserId())
                                    .setUserName(HnUserControl.getInstance().getUserName())
                                    .setUserAvater(HnUserControl.getInstance().getUserAvatar())
                                    .setUserTitleSource(HnUserControl.getInstance().getUserInfo().getUser_title_source())
                                    .setUserSex(HnUserControl.getInstance().getUserInfo().getUser_gender())
                                    .setUserRichLv(HnUserControl.getInstance().getUserInfo().getUser_rich_level())
                                    .setUserShowNew(HnUserControl.getInstance().getUserInfo().getUserShowNew())
                                    .setUserNumber(HnUserControl.getInstance().getUserInfo().getUser_number())
                                    .setUserCharmLv(HnUserControl.getInstance().getUserInfo().getUser_charm_level())
                                    .setUserNobilitySource(HnUserControl.getInstance().getUserInfo().getUser_nobility_source())
                                    .setUser_agent_category(HnUserControl.getInstance().getUserInfo().getUser_agent_category())
                                    .setUser_bubble_source(HnUserControl.getInstance().getUserInfo().getUser_bubble_source())
                                    .build()));
                        } else {
                            HnToastUtils.showToastShort(m);
                        }
                    }
                });
            }

            @Override
            public void onTextMsg(String msg) {

            }
        });

        mInputDialog.setHintText(HnUiUtils.getString(R.string.please_input_chat_room), false);
        mInputDialog.setFastChatData(mRoomBean.getFast_chat());
    }


    private void setFunDialog(int position) {
        HnRoomAdminFunDialog.newInstance(mRoomBean.getUser_role_flg(), mData.get(position).getUser_role_flg(), mData.get(position).getRoom_user_chat_forbidden_flg())
                .setOnAdminFunClickListener((type, isCancle) -> {
                    if (position >= mData.size()) return;
                    if (HnRoomAdminFunDialog.Admin.equals(type)) {
                        if (isCancle) {
                            mRoomBiz.setRoomAdmin(mRoomId, mData.get(position).getUser_id(), "Y", position);
                        } else {
                            mRoomBiz.setRoomAdmin(mRoomId, mData.get(position).getUser_id(), "N", position);
                        }

                    } else if (HnRoomAdminFunDialog.ShutUp.equals(type)) {
                        if (isCancle) {
                            mRoomBiz.setRoomUserShutUp(mRoomId, mData.get(position).getUser_id(), "Y", position);
                        } else {
                            mRoomBiz.setRoomUserShutUp(mRoomId, mData.get(position).getUser_id(), "N", position);
                        }


                    } else if (HnRoomAdminFunDialog.Black.equals(type)) {
                        CommDialog.newInstance(getActivity()).setClickListen(new CommDialog.TwoSelDialog() {
                            @Override
                            public void leftClick() {

                            }

                            @Override
                            public void rightClick() {
                                mRoomBiz.setRoomBlack(mRoomId, mData.get(position).getUser_id(), "N", position);
                            }
                        }).setContent(HnUiUtils.getString(R.string.sure_black_user_inroom)).showDialog();


                    } else if (HnRoomAdminFunDialog.KickOut.equals(type)) {
                        CommDialog.newInstance(getActivity()).setClickListen(new CommDialog.TwoSelDialog() {
                            @Override
                            public void leftClick() {

                            }

                            @Override
                            public void rightClick() {
                                mRoomBiz.setRoomKickOutUser(mRoomId, mData.get(position).getUser_id(), position);
                            }
                        }).setContent(HnUiUtils.getString(R.string.sure_kickout_user_inroom)).showDialog();

                    }
                }).show(mActivity.getSupportFragmentManager(), "roomAdminFun");
    }



    private void getData() {
        if (mRoomBiz != null) {
            if ("vip".equals(mType)) {
                mRoomBiz.getRoomOnlineUserVip(mRoomId, mPage);
            } else {
                mRoomBiz.getRoomOnlineUserNormal(mRoomId, mPage);
            }
        }
    }

    /**
     * 没有直播列表数据时调用
     */
    public synchronized void showEmptyView() {
        if(mActivity==null)return;
        mActivity.setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
        if (mData == null || mData.size() < 1) {
            if (mAdapter != null && mEmptyLayout != null) {
                if ((ViewGroup) (mEmptyLayout.getParent()) != null)
                    ((ViewGroup) (mEmptyLayout.getParent())).removeView(mEmptyLayout);
                mAdapter.setEmptyView(mEmptyLayout);
            }
        }
        mActivity.setNetwork(mLoadLayout);

    }

    protected void refreshFinish() {
        if (mRefresh != null) mRefresh.refreshComplete();
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (getActivity() == null || mActivity == null || mRoomBiz == null)
            return;
        if (mRoomBiz.RoomOnlineUser.equals(type)) {
            refreshFinish();
            mActivity.setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
            HnRoomOnlineUserModel model = (HnRoomOnlineUserModel) obj;
            if (model == null || model.getD() == null || model.getD().getList() == null) {
                showEmptyView();
            } else {
                if (mPage == 1) {
                    mData.clear();
                }
                mData.addAll(model.getD().getList());
                mAdapter.notifyDataSetChanged();
                showEmptyView();

                isFollowAll();
            }
            if (getActivity() != null && model != null && model.getD() != null) {
                ((HnRoomActivity) getActivity()).changeRoomOnlineNum(model.getD().getRoom_online_count());
            }
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
        } else if (mRoomBiz.RoomSetUserAdmin.equals(type)) {
            int pos = Integer.parseInt(obj.toString());
            if (pos >= mData.size()) return;
            if (TtRoomConstans.userIsAdmin(mData.get(pos).getUser_role_flg())) {
                mData.get(pos).setUser_role_flg(TtRoomConstans.ROOM_ROLE_NORMAL);
            } else {
                mData.get(pos).setUser_role_flg(TtRoomConstans.ROOM_ROLE_ADMIN);
            }
            if (mAdapter != null) mAdapter.notifyItemChanged(pos);

        } else if (mRoomBiz.RoomSetUserBlack.equals(type)) {
            int pos = Integer.parseInt(obj.toString());
            if (pos >= mData.size()) return;
            if ("Y".equals(mData.get(pos).getRoom_black_flg())) {
                mData.get(pos).setRoom_black_flg("N");
            }
            mData.remove(pos);
            if (mAdapter != null) mAdapter.notifyDataSetChanged();
        } else if (mRoomBiz.RoomShutUpUser.equals(type)) {
            int pos = Integer.parseInt(obj.toString());
            if (pos >= mData.size()) return;
            if ("Y".equals(mData.get(pos).getRoom_user_chat_forbidden_flg())) {
                mData.get(pos).setRoom_user_chat_forbidden_flg("N");
            } else {
                mData.get(pos).setRoom_user_chat_forbidden_flg("Y");
            }
            if (mAdapter != null) mAdapter.notifyItemChanged(pos);

        } else if (mRoomBiz.RoomKickOutUser.equals(type)) {
            int pos = Integer.parseInt(obj.toString());
            if (pos >= mData.size()) return;
            mData.remove(pos);
            if (mAdapter != null) mAdapter.notifyDataSetChanged();
        } else if (mRoomBiz.RoomSendRoomMsg.equals(type)) {
            TtRoomSendMessageModel model= (TtRoomSendMessageModel) obj;
            if(model.getD()!=null&&model.getD().getMsg_push_data()!=null){
                if(getActivity() instanceof HnRoomActivity){
                    ((HnRoomActivity)getActivity()).matchImMessage(model.getD().getMsg_push_data());
                }
            }
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (getActivity() == null || mRoomBiz == null) return;
        if (mRoomBiz.RoomOnlineUser.equals(type)) {
            refreshFinish();
            showEmptyView();
//            HnUiUtils.setRefreshMode(mAdapter, mPage, 20, mData.size());
        } else {
           HnToastUtils.showCenterToast( msg);
        }
    }

    private long mClickTime = 0;

    private boolean showCanClickTouch() {
        if ((System.currentTimeMillis() - mClickTime) < 1000) {
            return false;
        } else {
            mClickTime = System.currentTimeMillis();
            return true;
        }
    }
}
