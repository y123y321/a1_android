package com.yuyin.live.ui.chat.fragment;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import com.hn.library.HnBaseApplication;

import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.config.HnConstants;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.manager.HnAppManager;
import com.hn.library.permission.HnCheckPermissionUtil;
import com.hn.library.recycler.HnMeaRecyclerView;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnNotificationUtil;
import com.hn.library.utils.HnNotifyUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.rance.chatui.enity.MessageInfo;
import com.rance.chatui.enity.MessageNumModel;
import com.rance.chatui.enity.MessageType;
import com.reslibrarytwo.model.MsgStrangerDltModel;
import com.reslibrarytwo.bean.HnChatFriendMsgBean;
import com.reslibrarytwo.bean.HnImMessageBean;
import com.reslibrarytwo.bean.HnMessageHeadBean;
import com.reslibrarytwo.bean.HnTiantongNoticeBean;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.event.HnSendMsgUpdataMsgListEvent;
import com.reslibrarytwo.model.HnMessageListDataModel;
import com.reslibrarytwo.model.HnMessageUnredModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.chat.activity.HnChatActivity;
import com.yuyin.live.ui.chat.activity.HnStrangerMessageActivity;
import com.yuyin.live.ui.chat.activity.HnSystemTipsActivity;
import com.yuyin.live.ui.skill.activity.HnOrderMessageNewActivity;
import com.yuyin.live.ui.skillauth.activity.HnSkillAuthChooseSkillActivity;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.chat.activity.HnInteractiveMsgActivity;
import com.yuyin.live.ui.chat.activity.HnSystemMessageActivity;
import com.yuyin.live.ui.chat.activity.HnSystemNoticeActivity;
import com.yuyin.live.ui.chat.adapter.HnMessageHeadFunAdapter;
import com.yuyin.live.ui.chat.adapter.HnMessageWithStrangerAdapter;
import com.yuyin.live.biz.HnMessageBiz;
import com.yuyin.live.ui.chat.dialog.HnOpenNotificationDialog;
import com.yuyin.live.ui.chat.model.HnMessageListModel;
import com.yuyin.live.receiver.NotificationMessageClickReceiver;
import com.yuyin.live.room.TtRoomConstans;

import org.json.JSONObject;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;

/**
 */

public class HnMessageFragment extends HnViewPagerBaseFragment implements BaseRequestStateListener {
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mRefresh)
    PtrClassicFrameLayout mRefresh;
//    @BindView(R.id.mRlNotify)
//    View mRlNotify;

    private HnLoadingLayout mLoadingLayout;

    private List<HnMessageHeadBean> mHeadData = new ArrayList<>();
    private HnMessageWithStrangerAdapter mAdapter;
    private HnMessageHeadFunAdapter mHeadAdapter;

    private HnMeaRecyclerView mRecyclerHead;
    private HnMessageBiz mMessageBiz;



    private boolean mFirst = true;

    public static HnMessageFragment newInstance() {
        HnMessageFragment fragment = new HnMessageFragment();
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_message;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
//        mServerBean = new HnMessageListDataModel.DBean.UserDialogBean(HnConstants.IM_SERVER_ID,
//                getString(R.string.server_customer), getString(R.string.now_no_server_customer), 0, "-1");
        mMessageBiz = new HnMessageBiz(mActivity);
        mMessageBiz.setListener(this);

        initAdapter();
        initListener();


    }

    @Override
    public void fetchData() {
        mMessageBiz.getMessageUnderNum();
        mMessageBiz.getMessageList();
        setCheckNotification(false, true);

    }

    private void setCheckNotification(boolean isApply, boolean showDialog) {
        HnCheckPermissionUtil.getInstance().setOnCheckPermissionListener(new HnCheckPermissionUtil.OnCheckPermissionListener() {
            @Override
            public void onGranted() {

            }

            @Override
            public void onDenied(String message) {
                if (showDialog && mActivity != null) {
                    HnOpenNotificationDialog.getInstance().setOnDialogCLickListener(() -> HnNotificationUtil.toSetting(mActivity))
                            .show(mActivity.getFragmentManager(), "notify");
                }

            }

            @Override
            public void rationale(boolean goPeimission) {
                if (showDialog && mActivity != null) {
                    HnOpenNotificationDialog.getInstance().setOnDialogCLickListener(() -> HnNotificationUtil.toSetting(mActivity))
                            .show(mActivity.getFragmentManager(), "notify");
                }

            }
        }).checkNotificationPermissions(mActivity, isApply);
    }

    private void initListener() {
        initHeadMsgNum();
        mRefresh.disableWhenHorizontalMove(true);
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                if (mMessageBiz != null) {
                    mMessageBiz.getMessageList();
                    mMessageBiz.getMessageUnderNum();
                }
            }
        });

        mHeadAdapter.setOnItemClickListener((adapter, view, position) -> {
            if (position >= mHeadData.size()) return;
            HnMessageHeadBean item = mHeadData.get(position);
            switch (item.getPosition()) {
                case HnMessageHeadBean.TYPE_NOTICE:
//                    HnSystemNoticeActivity.luncher(mActivity, true);
                    HnSystemTipsActivity.luncher(mActivity);
                    HnUserControl.getInstance().getUserInfo().getUnread().setSystem_notify_unread(0);
                    HnUserControl.getInstance().getUserInfo().getUnread().setSystem_message_unread(0);
                    item.setNum(0);
                    mHeadAdapter.notifyItemChanged(position);
                    break;
//                case 1:
//                    HnSystemMessageActivity.luncher(mActivity, false);
//                    HnUserControl.getInstance().getUserInfo().getUnread().setSystem_message_unread(0);
//                    mHeadData.get(position).setNum(0);
//                    break;
                case HnMessageHeadBean.TYPE_INTERACTION:
                    HnInteractiveMsgActivity.luncher(getActivity(), HnUserControl.getInstance().getUserInfo().getUnread().getFollow_unread(),
                            HnUserControl.getInstance().getUserInfo().getUnread().getPosts_unread());
                    break;
                case HnMessageHeadBean.TYPE_STRANGER:
                    HnStrangerMessageActivity.Companion.actionStart(mActivity);
                    break;
//                case 3:
//                    if (HnUserControl.getInstance().getUserInfo() != null) {
//                        if (TextUtils.isEmpty(HnUserControl.getInstance().getUserInfo().getTechnician_user_status())) {
//                            showAuthDialog();
//                        } else if ("N".equals(HnUserControl.getInstance().getUserInfo().getTechnician_user_status())) {
//                            if (mActivity != null) {
//                                CommDialog.newInstance(mActivity)
//                                        .setContent("你已被取消陪玩身份，无法进入派单中心")
//                                        .setClickListen(() -> {
//
//                                        })
//                                        .setRightText("知道了")
//                                        .show();
//                            }
//                        } else {
//                            if (mActivity != null) {
//                                HnOrderMessageNewActivity.Companion.actionStart(mActivity);
//                                mHeadData.get(position).setNum(0);
//                            }
//                        }
//                    } else {
//                        showAuthDialog();
//                    }
//                    break;
            }
        });
        mAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            if (position >= mAdapter.getDefItemCount()) return;
            if (mAdapter.getItem(position).getItemType() == HnMessageListDataModel.DBean.UserDialogBean.TYPE_STRANGER) {
                if (mActivity != null) {
                    HnStrangerMessageActivity.Companion.actionStart(mActivity);
                }
            } else {
                switch (view.getId()) {
                    case R.id.mIvHead:
                        HnUserHomeActivity.luncher(mActivity, mAdapter.getItem(position).getUser_id());
                        break;
                    case R.id.mLlClick:
                        HnChatActivity.luncher(mActivity, new HnChatFriendMsgBean(mAdapter.getItem(position).getUser_id(),
                                mAdapter.getItem(position).getUser_avatar(),
                                mAdapter.getItem(position).getUser_nickname(),
                                mAdapter.getItem(position).getUser_frame_source(),
                                mAdapter.getItem(position).getUser_bubble_info()
                        ), false);
                        break;
                }
            }
        });
        mAdapter.setOnFloatMenuItemClickListener((v, position, item) -> {
            if (mActivity == null || item >= mAdapter.getDefItemCount() || item < 0)
                return;
            switch (position) {
//                case 0://置顶
//                    if (mMessageBiz != null){
//                        mMessageBiz.setMessageTop(mAdapter.getItem(item).getUser_id(),"0".equals(mAdapter.getItem(position).getUser_chat_dialog_top_time()));
//                    }
//                    break;
                case 0://标记已读
                    if (0 != mAdapter.getItem(item).getUnread()) {


                        mMessageBiz.clearStrangerUnreadNum(mAdapter.getItem(item).getUser_id(), new BaseRequestStateListener() {
                            @Override
                            public void requesting() {
                                if (mActivity == null || mActivity.isFinishing()) return;
                                mActivity.showDoing("", null);
                            }

                            @Override
                            public void requestSuccess(String type, String response, Object obj) {
                                if (mActivity == null || mActivity.isFinishing()) return;
                                mActivity.done();
                                mAdapter.getItem(item).setUnread(0);
                                mAdapter.notifyItemChanged(mAdapter.hasHeaderLayout()?item+1:item);

                            }

                            @Override
                            public void requestFail(String type, int code, String msg) {
                                if (mActivity == null || mActivity.isFinishing()) return;
                                mActivity.done();
                                HnToastUtils.showCenterToast(msg);
                            }
                        });
                    }
                    break;
                case 1://删除消息
                    mMessageBiz.removeMessage(mAdapter.getItem(item).getUser_id(), item);
                    break;
            }
        });
    }

    private void showAuthDialog() {
        if (mActivity == null) return;
        CommDialog.newInstance(mActivity).setClickListen(new CommDialog.TwoSelDialog() {
            @Override
            public void leftClick() {

            }

            @Override
            public void rightClick() {
                if (mActivity == null) return;
                HnSkillAuthChooseSkillActivity.luncher(mActivity);
            }
        }).setContent((R.string.message_skill_auth_can_to_order_center)).setRightText(R.string.to_certification).showDialog();
    }

    @Override
    public void onResume() {
        super.onResume();
        if (mMessageBiz != null && !mFirst) {
            mMessageBiz.getMessageUnderNum();
        }
        mFirst = false;
        setCheckNotification(false, false);
    }

    public void initHeadMsgNum() {
        mHeadData.clear();
        if (HnUserControl.getInstance().getUserInfo() == null || HnUserControl.getInstance().getUserInfo().getUnread() == null) {
            mHeadData.add(new HnMessageHeadBean("", 0, HnMessageHeadBean.TYPE_NOTICE, "0", ""));
            mHeadData.add(new HnMessageHeadBean("", 0, HnMessageHeadBean.TYPE_INTERACTION, "0", ""));
            mHeadData.add(new HnMessageHeadBean("", 0, HnMessageHeadBean.TYPE_STRANGER, "0", ""));
            if (HnUserControl.getInstance().haveSkill())
                mHeadData.add(new HnMessageHeadBean("", 0, 3, "0", ""));
        } else {
            mHeadData.add(new HnMessageHeadBean("", HnUserControl.getInstance().getUserInfo().getUnread().getSystem_notify_unread() + HnUserControl.getInstance().getUserInfo().getUnread().getSystem_message_unread(), HnMessageHeadBean.TYPE_NOTICE,
                    HnUserControl.getInstance().getUserInfo().getUnread().getSystem_notify_last_time() + "",
                    HnUserControl.getInstance().getUserInfo().getUnread().getSystem_notify_last_content()));
            mHeadData.add(new HnMessageHeadBean("", HnUserControl.getInstance().getUserInfo().getUnread().getDynamic_message_unread(), HnMessageHeadBean.TYPE_INTERACTION,
                    HnUserControl.getInstance().getUserInfo().getUnread().getDynamic_message_last_time() + "",
                    HnUserControl.getInstance().getUserInfo().getUnread().getDynamic_message_last_content()));
            mHeadData.add(new HnMessageHeadBean("", 0, HnMessageHeadBean.TYPE_STRANGER, "0", ""));
//            if (HnUserControl.getInstance().haveSkill())
//                mHeadData.add(new HnMessageHeadBean("", HnUserControl.getInstance().getUserInfo().getUnread().getOrder_demand_unread(), 3,
//                        HnUserControl.getInstance().getUserInfo().getUnread().getOrder_demand_last_time() + "",
//                        HnUserControl.getInstance().getUserInfo().getUnread().getOrder_demand_last_content()));
        }
    }

    public void setHeadMsgNum(HnMessageUnredModel.DBean bean) {
        mHeadData.clear();
        if (bean == null) {
            mHeadData.add(new HnMessageHeadBean("", 0, HnMessageHeadBean.TYPE_NOTICE, "0", ""));
            mHeadData.add(new HnMessageHeadBean("", 0, HnMessageHeadBean.TYPE_INTERACTION, "0", ""));
            mHeadData.add(new HnMessageHeadBean("", 0, HnMessageHeadBean.TYPE_STRANGER, "0", ""));
//            if (HnUserControl.getInstance().haveSkill())
//                mHeadData.add(new HnMessageHeadBean("", 0, 3, "0", ""));
        } else {
            mHeadData.add(new HnMessageHeadBean("", bean.getSystem_notify_unread()+bean.getSystem_message_unread(), HnMessageHeadBean.TYPE_NOTICE,
                    bean.getSystem_notify_last_time() + "", bean.getSystem_notify_last_content()));

//            mHeadData.add(new HnMessageHeadBean("", bean.getSystem_message_unread(), 1,
//                    bean.getSystem_message_last_time() + "", bean.getSystem_message_last_content()));
            mHeadData.add(new HnMessageHeadBean("", bean.getDynamic_message_unread(), HnMessageHeadBean.TYPE_INTERACTION,
                    bean.getDynamic_message_last_time() + "", bean.getDynamic_message_last_content()));
            mHeadData.add(new HnMessageHeadBean("", bean.getStranger_msg_unread_num(), HnMessageHeadBean.TYPE_STRANGER,
                      "", ""));
//            if (HnUserControl.getInstance().haveSkill())
//                mHeadData.add(new HnMessageHeadBean("", bean.getOrder_demand_unread(), 3,
//                        bean.getOrder_demand_last_time() + "", bean.getOrder_demand_last_content()));
        }
        if (mHeadAdapter != null) mHeadAdapter.notifyDataSetChanged();
    }

    private void initAdapter() {
        mAdapter = new HnMessageWithStrangerAdapter(new ArrayList<>());
        mRecycler.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false));
        mRecycler.setAdapter(mAdapter);

        View headView = LayoutInflater.from(mActivity).inflate(R.layout.layout_head_message, null);
        mRecyclerHead = headView.findViewById(R.id.mRecyclerHead);

        mLoadingLayout = headView.findViewById(R.id.mLoadingLayout);
        mLoadingLayout.setEmptyText((R.string.now_no_private_chat));
        mLoadingLayout.setEmptyImage(R.drawable.icon_def_empty_msg);
        setLoadViewState(HnLoadingLayout.Loading, mLoadingLayout);
        mHeadAdapter = new HnMessageHeadFunAdapter(mHeadData);

        headView.findViewById(R.id.mTvNotifyOpen).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                HnNotificationUtil.toSetting(mActivity);
            }
        });
        headView.findViewById(R.id.mIvClose).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                headView.findViewById(R.id.mRlNotify).setVisibility(View.GONE);
            }
        });

//        if (HnUserControl.getInstance().haveSkill()) {
//            mRecyclerHead.setLayoutManager(new GridLayoutManager(mActivity, 4));
//        } else {
//            mRecyclerHead.setLayoutManager(new GridLayoutManager(mActivity, 3));
//        }
        mRecyclerHead.setLayoutManager(new GridLayoutManager(mActivity, 3));
        mRecyclerHead.setHasFixedSize(true);
        mRecyclerHead.setAdapter(mHeadAdapter);


        mAdapter.addHeaderView(headView);
    }


    public void clearAllMessage() {
        if (mActivity == null) return;
        CommDialog.newInstance(mActivity).setClickListen(new CommDialog.TwoSelDialog() {
            @Override
            public void leftClick() {

            }

            @Override
            public void rightClick() {


                mMessageBiz.clearAllUnreadNum(new BaseRequestStateListener() {
                    @Override
                    public void requesting() {
                        if (mActivity == null || mActivity.isFinishing()) return;
                        mActivity.showDoing("", null);
                    }

                    @Override
                    public void requestSuccess(String type, String response, Object obj) {
                        if (mActivity == null || mActivity.isFinishing()) return;
                        mActivity.done();
                        for (int i = 0; i < mAdapter.getDefItemCount(); i++) {
                            if (mAdapter.getItem(i).getUnread() > 0) {
                                mAdapter.getItem(i).setUnread(0);
                            }
                        }
                        if (mAdapter != null) mAdapter.notifyDataSetChanged();
                    }

                    @Override
                    public void requestFail(String type, int code, String msg) {
                        if (mActivity == null || mActivity.isFinishing()) return;
                        mActivity.done();
                        HnToastUtils.showCenterToast(msg);
                    }
                });
            }
        }).setContent("是否忽略全部私信未读消息?").showDialog();
    }


    @Override
    public void requesting() {
        mActivity.showDoing("", null);
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mMessageBiz == null) return;
        mActivity.done();
        if (mMessageBiz.Message_List.equals(type)) {
            refreshFinish();
            HnMessageListDataModel model = (HnMessageListDataModel) obj;
            if (model != null && model.getD() != null && model.getD().getUser_dialog() != null) {
                for (int i = model.getD().getUser_dialog().size() - 1; i >= 0; i--) {

                    model.getD().getUser_dialog().get(i).setItemType(HnMessageListDataModel.DBean.UserDialogBean.TYPE_NORMAL);
                }


                mAdapter.setList(model.getD().getUser_dialog());

//                HnMessageListDataModel.DBean.UserDialogBean userDialogBean = new HnMessageListDataModel.DBean.UserDialogBean(HnMessageListDataModel.DBean.UserDialogBean.TYPE_STRANGER);
//                if (model.getD().getStranger() != null) {
//                    userDialogBean.setContent(model.getD().getStranger().getContent());
//                    userDialogBean.setUpdate_time(model.getD().getStranger().getTime());
//                    userDialogBean.setUnread(model.getD().getStranger().getUnread_num());
//                    userDialogBean.setUser_id(model.getD().getStranger().getUser_id());
//                } else {
//                    userDialogBean.setUpdate_time("-1");
//                }
//                mAdapter.addData(0,userDialogBean);
            }
            setEmpty();
        } else if (mMessageBiz.Message_Unread.equals(type)) {
            HnMessageUnredModel model = (HnMessageUnredModel) obj;
            if (model.getD() != null) {
                setHeadMsgNum(model.getD());
            } else {
                initHeadMsgNum();
            }
        } else if (mMessageBiz.Message_RemoveList.equals(type)) {
            int pos = Integer.parseInt(response);
            if (pos >= mAdapter.getDefItemCount()) return;
            if (-1 == pos) {
                mAdapter.getData().clear();
                mAdapter.notifyDataSetChanged();
            } else {
                if (mAdapter.hasHeaderLayout()) {
                    mAdapter.removeAt(pos);
                } else {
                    mAdapter.removeAt(pos + 1);
                }
            }
        } else if (mMessageBiz.MessageTop.equals(type)) {
            mMessageBiz.getMessageList();
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mMessageBiz == null) return;
        mActivity.done();
        if (mMessageBiz.Message_List.equals(type)) {
            HnToastUtils.showCenterToast(msg);
            refreshFinish();
            setEmpty();
        } else if (mMessageBiz.Message_Unread.equals(type)) {
            initHeadMsgNum();
        } else {
            mActivity.setTipDialog(msg, HnTipDialog.Builder.ICON_TYPE_FAIL);
        }
    }

    private void setEmpty() {
        if (mLoadingLayout == null) return;
        if (mAdapter == null || mAdapter.getDefItemCount() <= 0) {
            setLoadViewState(HnLoadingLayout.Empty, mLoadingLayout);
            mLoadingLayout.setVisibility(View.VISIBLE);
        } else {
            setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
            mLoadingLayout.setVisibility(View.GONE);
        }

    }

    protected void refreshFinish() {
        if (mRefresh != null) mRefresh.refreshComplete();
    }


    /**
     * 接收到webscoket推送过来的私信消息数据
     */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public synchronized void receivePrivateEvent(MessageInfo event) {
        if (mActivity == null) return;
        if (event != null) {
            if (HnConstants.EventBus.Send_Pri_Msg.equals(event.getType())) {
                String userId = event.getImMessage().getFromUser().getUser_id();
                if (HnUserControl.getInstance().isMe(userId)) {
                    userId = event.getImMessage().getToUser().getUser_id();
                }

                int pos = -1;
                for (int i = 0; i < mAdapter.getDefItemCount(); i++) {
                    if (mAdapter.getItem(i).getUser_id().equals(userId)) {
                        pos = i;
                        if (!HnUserControl.getInstance().isMe(userId)) {
                            mAdapter.getItem(i).setUnread(mAdapter.getItem(i).getUnread() + 1);
                        }
                        mAdapter.getItem(i).setUpdate_time(event.getTime() + "");
                        if (MessageType.AUDIO.equals(event.getImMessage().getMsgType())) {
                            mAdapter.getItem(i).setContent("收到一条语音");
                        } else if (MessageType.GIFT.equals(event.getImMessage().getMsgType())) {
                            mAdapter.getItem(i).setContent("收到一个礼物");
                        } else if (MessageType.IMAGE.equals(event.getImMessage().getMsgType())) {
                            mAdapter.getItem(i).setContent("收到一张图片");
                        } else if (MessageType.VIDEO.equals(event.getImMessage().getMsgType())) {
                            mAdapter.getItem(i).setContent("收到一个视频");
                        } else if (MessageType.VOICE_CALL.equals(event.getImMessage().getMsgType())) {
                            mAdapter.getItem(i).setContent("[语音通话]");
                        } else {
                            mAdapter.getItem(i).setContent(event.getContent());
                        }
                        break;
                    }
                }

                    if (pos == -1 && event.getImMessage() != null && "Y".equals(event.getImMessage().getIs_stranger())) {
                        updateStrangerMsg(-1, event.getContent(), event.getTime() + "");
                        return;
                    }

                if (pos == -1) {
                    HnMessageListDataModel.DBean.UserDialogBean bean = new HnMessageListDataModel.DBean.UserDialogBean();
                    bean.setUnread(HnUserControl.getInstance().isMe(userId) ? 0 : 1);
                    bean.setUser_id(userId);
                    bean.setUser_avatar(HnUserControl.getInstance().isMe(event.getImMessage().getFromUser().getUser_id()) ? event.getImMessage().getToUser().getUser_avatar() : event.getImMessage().getFromUser().getUser_avatar());
                    bean.setUser_nickname(HnUserControl.getInstance().isMe(event.getImMessage().getFromUser().getUser_id()) ? event.getImMessage().getToUser().getUser_nickname() : event.getImMessage().getFromUser().getUser_nickname());
                    if (MessageType.AUDIO.equals(event.getImMessage().getMsgType())) {
                        bean.setContent("收到一条语音");
                    } else if (MessageType.GIFT.equals(event.getImMessage().getMsgType())) {
                        bean.setContent("收到一个礼物");
                    } else if (MessageType.IMAGE.equals(event.getImMessage().getMsgType())) {
                        bean.setContent("收到一张图片");
                    } else if (MessageType.VIDEO.equals(event.getImMessage().getMsgType())) {
                        bean.setContent("收到一个视频");
                    } else if (MessageType.VOICE_CALL.equals(event.getImMessage().getMsgType())) {
                        bean.setContent("[语音通话]");
                    } else {
                        bean.setContent(event.getContent());
                    }
                    bean.setUpdate_time(event.getTime() + "");
                    bean.setItemType(HnMessageListDataModel.DBean.UserDialogBean.TYPE_NORMAL);
                    mAdapter.addData(1, bean);
                } else {
//                    if (pos == 0) {
                        mAdapter.getItem(pos).setLast_forbid(false);
                        mAdapter.notifyItemChanged(mAdapter.hasHeaderLayout() ? pos + 1 : pos);
//                    } else {
//                        HnMessageListDataModel.DBean.UserDialogBean item = mAdapter.getItem(pos);
//                        item.setLast_forbid(false);
//                        mAdapter.removeAt(pos);
//                        mAdapter.addData(1, item);
//                    }

                }
//                if (mAdapter.getDefItemCount() > 0) {
//                    mRecycler.scrollToPosition(0);
//                }
                setEmpty();
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public synchronized void sendMsgSuccess(HnSendMsgUpdataMsgListEvent event) {
        if (event != null) {
            String userId = event.getToUserId();


            int pos = -1;
            for (int i = 0; i < mAdapter.getDefItemCount(); i++) {
                if (mAdapter.getItem(i).getUser_id().equals(userId)) {
                    pos = i;
                    mAdapter.getItem(i).setUnread(0);
                    mAdapter.getItem(i).setUpdate_time(event.getTime() + "");
                    mAdapter.getItem(i).setContent(event.getContent());
                    mAdapter.getItem(i).setLast_forbid(event.getIs_forbidden());
                    break;
                }
            }
            if (pos == -1 && !"Y".equals(event.getIs_stranger()) && mMessageBiz != null) {
                if (!mAdapter.getData().isEmpty()
                        && mAdapter.getData().get(0) != null
                        && !TextUtils.isEmpty(mAdapter.getData().get(0).getUser_id())
                        && mAdapter.getData().get(0).getUser_id().equals(event.getToUserId())) {
                    updateStrangerData();
                }
            }

            if (pos == -1) {
                HnMessageListDataModel.DBean.UserDialogBean bean = new HnMessageListDataModel.DBean.UserDialogBean();
                bean.setUnread(0);
                bean.setUser_id(userId);
                bean.setUser_avatar(event.getAvater());
                bean.setUser_nickname(event.getName());
                bean.setContent(event.getContent());
                bean.setUpdate_time(event.getTime() + "");
                bean.setItemType(HnMessageListDataModel.DBean.UserDialogBean.TYPE_NORMAL);
                mAdapter.addData(1, bean);
            } else {

//                if (pos == 0) {
                    mAdapter.getItem(pos).setItemType(HnMessageListDataModel.DBean.UserDialogBean.TYPE_NORMAL);
                    mAdapter.notifyItemChanged(mAdapter.hasHeaderLayout() ? pos + 1 : pos);
//                } else {
//                    HnMessageListDataModel.DBean.UserDialogBean item = mAdapter.getItem(pos);
//                    item.setItemType(HnMessageListDataModel.DBean.UserDialogBean.TYPE_NORMAL);
//                    mAdapter.removeAt(pos);
//                    mAdapter.addData(1, item);
//                }
            }
//            if (mAdapter.getDefItemCount() > 0) {
//                mRecycler.scrollToPosition(0);
//            }

            setEmpty();
        }
    }

    private void updateStrangerData() {
        if (mMessageBiz == null) {
            return;
        }
        mMessageBiz.getStrangerMessageTop(new BaseRequestStateListener() {
            @Override
            public void requesting() {
            }

            @Override
            public void requestSuccess(String type, String response, Object obj) {
                if (mActivity == null || mActivity.isFinishing()) {
                    return;
                }
                HnMessageListDataModel model = (HnMessageListDataModel) obj;
                if (model == null || model.getD() == null
                        || model.getD().getUser_dialog() == null || model.getD().getUser_dialog().isEmpty()) {
                    return;
                }
                HnMessageListDataModel.DBean.UserDialogBean userDialogBean = model.getD().getUser_dialog().get(0);
                if (userDialogBean == null) {
                    return;
                }
                updateStrangerMsg(userDialogBean.getUnread(), userDialogBean.getContent(), userDialogBean.getUpdate_time() + "");
            }

            @Override
            public void requestFail(String type, int code, String msg) {
            }
        });
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void refreshList(HnMessageListModel model) {
        if (model == null) return;
        if (mMessageBiz != null) {
            mMessageBiz.getMessageList();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void clearUnRead(EventBusBean event) {
        if (event == null) return;
        if (HnConstants.EventBus.Msg_Clear_UnRead.equals(event.getType())) {
            //清除未读或删除全部
            synchronized (this) {
                if (-1 == event.getPos() || "delete".equals(event.getObj())) {
                    //删除全部消息
                    mMessageBiz.removeMessage("-1", -1);
                } else {
                    //标记单个已读
                    String uid = (String) event.getObj();
                    if (!TextUtils.isEmpty(uid)) {
                        for (int i = 0; i < mAdapter.getDefItemCount(); i++) {
                            if (mAdapter.getItem(i).getUser_id().equals(uid)) {
                                mAdapter.getItem(i).setUnread(0);
                                mAdapter.notifyItemChanged(mAdapter.hasHeaderLayout() ? i + 1 : i);
                                break;
                            }
                        }
                    }
                }
            }
        } else if (HnConstants.EventBus.Msg_System.equals(event.getType())) {
            updateHeadMsg(HnMessageHeadBean.TYPE_NOTICE, -1, getImMessageContent(event), System.currentTimeMillis() / 1000 + "");
        } else if (HnConstants.EventBus.Msg_Sys_Notification_Msg.equals(event.getType())) {
//            if (mHeadData.size() > 2) {
//                mHeadData.get(2).setNum(mHeadData.get(2).getNum() + 1);
//                mHeadData.get(2).setTime(System.currentTimeMillis() / 1000 + "");
//                mHeadData.get(2).setContent(((HnImMessageBean) event.getObj()).getData().getContent());
//                if (mHeadAdapter != null) mHeadAdapter.notifyItemChanged(2);
//            }
        } else if (HnConstants.EventBus.APP_SYSTEM_NOTIFY.equals(event.getType())) {
            HnTiantongNoticeBean bean = (HnTiantongNoticeBean) event.getObj();
            if (bean != null && bean.getApp_flg() != null) {
                if (bean.getApp_flg().size() <= 0) return;
                if (bean.getApp_flg().contains(HnBaseApplication.APP_NAME)) {
                    updateHeadMsg(HnMessageHeadBean.TYPE_NOTICE, -1, bean.getContent(), System.currentTimeMillis() / 1000 + "");
                } else {
                    updateHeadMsg(HnMessageHeadBean.TYPE_NOTICE, 0, null, null);
                }
            }
        } else if (HnConstants.EventBus.Msg_Notification_Msg.equals(event.getType())
                || HnConstants.EventBus.Msg_Community_Msg.equals(event.getType())) {
            String content = getImMessageContent(event);
            updateHeadMsg(HnMessageHeadBean.TYPE_INTERACTION, -1, content, System.currentTimeMillis() / 1000 + "");
        } else if (HnConstants.RoomImMsg.User_Order_Demand.equals(event.getType())) {
            HnImMessageBean bean = (HnImMessageBean) event.getObj();
            if (!TtRoomConstans.ORDER_STATE_OVER.equals(bean.getData().getState())
                    && !TtRoomConstans.ORDER_STATE_CANCEL.equals(bean.getData().getState())) {
                if (mHeadData.size() > 3) {
                    mHeadData.get(3).setNum(mHeadData.get(3).getNum() + 1);
                    mHeadData.get(3).setTime(System.currentTimeMillis() / 1000 + "");
                    mHeadData.get(3).setContent(bean.getData().getContent());
                    if (mHeadAdapter != null) mHeadAdapter.notifyItemChanged(3);
                }
                notifyOrder(event.getType(), bean.getData().getContent());
            } else {
                if (mHeadData.size() > 3) {
                    mHeadData.get(3).setNum(mHeadData.get(3).getNum() - 1);
                    if (mHeadAdapter != null) mHeadAdapter.notifyItemChanged(3);
                }
            }
        }
    }

    private String getImMessageContent(EventBusBean event) {
        if (event == null || event.getObj() == null) return "";
        Object obj = event.getObj();
        if (obj instanceof HnImMessageBean) {
            return getImMessageContent((HnImMessageBean) obj);
        }
        try {
            JSONObject jsonObject = new JSONObject(obj.toString());
            JSONObject data = jsonObject.optJSONObject("data");
            if (data != null) {
                String content = data.optString("content");
                if (TextUtils.isEmpty(content)) {
                    content = data.optString("scalar");
                }
                if (!TextUtils.isEmpty(content) && !"null".equals(content)) {
                    return content;
                }
            }
            String msg = jsonObject.optString("msg");
            return "null".equals(msg) ? "" : msg;
        } catch (Exception e) {
            return "";
        }
    }

    private String getImMessageContent(HnImMessageBean bean) {
        if (bean == null) return "";
        String content = "";
        if (bean.getData() != null) {
            content = bean.getData().getContent();
            if (TextUtils.isEmpty(content)) {
                content = bean.getData().getScalar();
            }
        }
        if (TextUtils.isEmpty(content)) {
            content = bean.getMsg();
        }
        return content;
    }

    private int findHeadIndex(int type) {
        for (int i = 0; i < mHeadData.size(); i++) {
            if (mHeadData.get(i).getPosition() == type) {
                return i;
            }
        }
        return -1;
    }

    private void updateHeadMsg(int type, int unreadNum, String content, String time) {
        int index = findHeadIndex(type);
        if (index < 0) return;
        HnMessageHeadBean bean = mHeadData.get(index);
        if (unreadNum < 0) {
            bean.setNum(bean.getNum() + 1);
        } else {
            bean.setNum(unreadNum);
        }
        if (!TextUtils.isEmpty(content)) {
            bean.setContent(content);
        }
        if (!TextUtils.isEmpty(time)) {
            bean.setTime(time);
        }
        if (mHeadAdapter != null) {
            mHeadAdapter.notifyItemChanged(index);
        }
    }

    private void notifyOrder(String type, String content) {
        Intent intent = new Intent(mActivity, NotificationMessageClickReceiver.class);//自定义广播接受者，静态注册
        intent.setAction(HnConstants.Setting.CHAT_MESSAGE_ACTION);//自定义的动作，随便什么都可以
        intent.putExtra("type", type);
        PendingIntent pIntent = PendingIntent.getBroadcast(mActivity, (int) SystemClock.uptimeMillis(), intent, PendingIntent.FLAG_UPDATE_CURRENT);
        int smallIcon = R.drawable.logo;
        String ticker = "您有一条新的派单消息";
        String title = HnUiUtils.getString(R.string.app_name);
        HnNotifyUtil notify = new HnNotifyUtil(mActivity, HnConstants.Setting.ORDER_NOTIFY_ID);
        notify.notify_normail_moreline(pIntent, smallIcon, ticker, title, content, true, true, false);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }


    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (isVisibleToUser) {
            pageResume();
        } else {
            pagePause();
        }
    }

    public void pageResume() {
    }

    public void pagePause() {
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public synchronized void updateStrangerNum(MessageNumModel model) {
        if (model == null) {
            return;
        }
        int index = findHeadIndex(HnMessageHeadBean.TYPE_STRANGER);
        if (index < 0) {
            return;
        }
        HnMessageHeadBean bean = mHeadData.get(index);
        if (model.getNum() == -1) {
            bean.setNum(0);
        } else {
            bean.setNum(bean.getNum() - model.getNum());
        }
        if (mHeadAdapter != null) {
            mHeadAdapter.notifyItemChanged(index);
        }
    }

    private void updateStrangerMsg(int unread_num, String content, String time) {
        updateHeadMsg(HnMessageHeadBean.TYPE_STRANGER, unread_num, content, time);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public synchronized void deleteStranger(MsgStrangerDltModel model) {
        if (model == null || mAdapter == null || mAdapter.getData().isEmpty()) {
            return;
        }
        updateStrangerData();
    }
}
