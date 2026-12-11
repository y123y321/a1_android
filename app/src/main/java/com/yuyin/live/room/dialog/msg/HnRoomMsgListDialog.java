package com.yuyin.live.room.dialog.msg;

import com.hn.library.utils.HnColorfulNicknameUtil;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;

import androidx.fragment.app.FragmentManager;
import androidx.core.content.ContextCompat;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ViewFlipper;

import com.google.gson.Gson;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnConstants;
import com.hn.library.control.HnUserControl;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.manager.HnAppManager;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.view.spantext.QMUITouchableSpan;
import com.rance.chatui.enity.MessageInfo;
import com.rance.chatui.enity.MessageNumModel;
import com.rance.chatui.enity.MessageType;
import com.reslibrarytwo.model.MsgStrangerDltModel;
import com.reslibrarytwo.bean.HnChatFriendMsgBean;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.event.HnSendMsgUpdataMsgListEvent;
import com.reslibrarytwo.model.HnMessageListDataModel;
import com.reslibrarytwo.model.HnPublicChatTopModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.chat.activity.HnChatActivity;
import com.yuyin.live.ui.chat.activity.HnStrangerMessageActivity;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.chat.adapter.HnMessageWithStrangerAdapter;
import com.yuyin.live.biz.HnMessageBiz;
import com.yuyin.live.biz.HnMostRichBiz;
import com.yuyin.live.live.dialog.HnLiveRoomStrangerMessageDialog;
import com.yuyin.live.ui.chat.model.HnMostRichModel;
import com.yuyin.live.ui.chat.model.HnTopGiftModel;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;


/**
 * 类描述：用户上麦队列  当前排名
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnRoomMsgListDialog extends AppCompatDialogFragment implements BaseRequestStateListener {
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;

    @BindView(R.id.mIvTopUserHead)
    FrescoImageView mIvTopUserHead;
    @BindView(R.id.mIvTopNoUser)
    ImageView mIvTopNoUser;
    @BindView(R.id.mTvTopUserName)
    TextView mTvTopUserName;
    @BindView(R.id.mTvTopUserContent)
    TextView mTvTopUserContent;

    @BindView(R.id.vfMessage)
    ViewFlipper vfMessage;
    @BindView(R.id.ivHeader)
    FrescoImageView ivRichHeader;
    @BindView(R.id.tvRichInfo)
    TextView tvRichInfo;

    private BaseActivity mActivity;
    private static HnRoomMsgListDialog dialog;
    private HnMessageBiz mMessageBiz;
    private HnMessageWithStrangerAdapter mAdapter;
    private Unbinder mUnbinder;
    private boolean canLookUserHome = true;

    private HnMostRichBiz mRichBiz;
    private Gson mGson;

    private HnPublicChatTopModel.DBean.TopMsgBean mTopBean;

    private int mDialogHeight;
    private String mRoomId;

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (mUnbinder != null) mUnbinder.unbind();
    }

    public static HnRoomMsgListDialog newInstance(boolean canLookUserHome, String roomId) {
        if (dialog == null)
            dialog = new HnRoomMsgListDialog();
        Bundle bundle = new Bundle();
        bundle.putBoolean("canLookUserHome", canLookUserHome);
        bundle.putString("roomId", roomId);
        dialog.setArguments(bundle);
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        mMessageBiz = new HnMessageBiz(mActivity);
        mMessageBiz.setListener(this);
        mRichBiz = new HnMostRichBiz();
        View view = View.inflate(mActivity, R.layout.dialog_room_msg_list, null);
        mUnbinder = ButterKnife.bind(this, view);
        canLookUserHome = getArguments().getBoolean("canLookUserHome", true);
        mRoomId = getArguments().getString("roomId", "");

        vfMessage.setInAnimation(AnimationUtils.loadAnimation(mActivity, R.anim.filper_push_up_in));
        vfMessage.setOutAnimation(AnimationUtils.loadAnimation(mActivity, R.anim.filper_push_up_out));

        mDialogHeight = mActivity.getWindowManager().getDefaultDisplay().getHeight() * 4 / 5;

        initAdapter();
        initListener();
        getData();
        return initDialog(view);
    }

    private Dialog initDialog(View view) {
        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        dialog.setContentView(view);
        Window window = dialog.getWindow();
        window.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = mActivity.getWindowManager().getDefaultDisplay().getWidth();
        params.height = mDialogHeight;
        window.setAttributes(params);
        return dialog;
    }

    private void initAdapter() {
        mRecycler.setLayoutManager(new HnLinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false));
        mAdapter = new HnMessageWithStrangerAdapter(new ArrayList<>(), true);
        mRecycler.setAdapter(mAdapter);
        mAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            if (position < 0 || mAdapter == null || position >= mAdapter.getDefItemCount()) {
                return;
            }
            if (mAdapter.getItem(position).getItemType() == HnMessageListDataModel.DBean.UserDialogBean.TYPE_STRANGER) {
                if (!canLookUserHome) {
                    HnLiveRoomStrangerMessageDialog
                            .Companion
                            .getInstance(mRoomId, canLookUserHome)
                            .show(getChildFragmentManager());
                    return;
                }
                if (mActivity != null) {
                    HnStrangerMessageActivity.Companion.actionStart(mActivity);
                }
                return;
            }
            switch (view.getId()) {
                case R.id.mIvHead:
                    if (!canLookUserHome) return;
                    if (mListener != null) {
                        mListener.onClick(false, mAdapter.getItem(position));
                    } else {
                        HnUserHomeActivity.luncher(mActivity, mAdapter.getItem(position).getUser_id());
                    }
                    break;
                case R.id.mLlClick:
                    if (mListener != null) {
                        mListener.onClick(true, mAdapter.getItem(position));
                    } else {
                        HnChatActivity.luncher(mActivity, new HnChatFriendMsgBean(mAdapter.getItem(position).getUser_id(),
                                mAdapter.getItem(position).getUser_avatar(),
                                mAdapter.getItem(position).getUser_nickname(),
                                mAdapter.getItem(position).getUser_frame_source(),
                                mAdapter.getItem(position).getUser_bubble_info()
                        ), false);

                    }
                    break;
            }
//            dialogDismiss();
        });

    }

    private void initListener() {
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        mActivity.setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mLoadLayout.setOnReloadListener(v -> getData());
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                getData();
            }
        });

    }

    private void getData() {
        if (mMessageBiz != null) {
            mMessageBiz.getMessageList();
        }
        if (mRichBiz != null) {
            mRichBiz.getFirstRich(new BaseRequestStateListener() {
                @Override
                public void requesting() {
                }

                @Override
                public void requestSuccess(String type, String response, Object obj) {
                    HnMostRichModel model = (HnMostRichModel) obj;
                    updateRichInfo(model);
                }

                @Override
                public void requestFail(String type, int code, String msg) {
                }
            });
        }
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "msgList");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }


    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mMessageBiz == null) return;
        if (mMessageBiz.Message_List.equals(type)) {
            refreshFinish();
            HnMessageListDataModel model = (HnMessageListDataModel) obj;
            mAdapter.setList(null);
            if (model != null && model.getD() != null) {
                if (model.getD().getUser_dialog() != null && !model.getD().getUser_dialog().isEmpty()) {
                    for (int i = 0; i < model.getD().getUser_dialog().size(); i++) {
//                        mData.get(i).setUnread((int) conExt.getUnreadMessageNum());
//                        model.getD().getUser_dialog().get(i).setUnread((int) con.getUnreadMessageNum());
                        model.getD().getUser_dialog().get(i).setItemType(HnMessageListDataModel.DBean.UserDialogBean.TYPE_NORMAL);
                    }
                    mAdapter.setList(model.getD().getUser_dialog());
                }
                HnMessageListDataModel.DBean.UserDialogBean userDialogBean = new HnMessageListDataModel.DBean.UserDialogBean(HnMessageListDataModel.DBean.UserDialogBean.TYPE_STRANGER);
                if (model.getD().getStranger() != null) {
                    userDialogBean.setContent(model.getD().getStranger().getContent());
                    userDialogBean.setUpdate_time(model.getD().getStranger().getTime());
                    userDialogBean.setUnread(model.getD().getStranger().getUnread_num());
                    userDialogBean.setUser_id(model.getD().getStranger().getUser_id());
                } else {
                    userDialogBean.setUpdate_time("-1");
                }
                mAdapter.addData(0, userDialogBean);

                if (model.getD().getTop_message() != null) {
                    mTopBean = model.getD().getTop_message();
                    setTopMsgContent();
                }
            }
            showEmptyView();
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mMessageBiz == null) return;
        if (mMessageBiz.Message_List.equals(type)) {
            HnToastUtils.showToastShort(msg);
            refreshFinish();
            showEmptyView();
        }
    }

    /**
     * 没有直播列表数据时调用
     */
    public synchronized void showEmptyView() {
        mActivity.setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
        if (mAdapter == null || mAdapter.getData().isEmpty()) {
            mActivity.setLoadViewState(HnLoadingLayout.Empty, mLoadLayout);
        }
        mActivity.setNetwork(mLoadLayout);

    }

    protected void refreshFinish() {
        if (mRefresh != null) mRefresh.refreshComplete();
    }


    /**
     * dialog消失
     */
    private void dialogDismiss() {
        if (dialog != null) {
            dialog.dismissAllowingStateLoss();
            dialog = null;
        }
    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        super.onDismiss(dialog);
        if (mListener != null) mListener.onDismiss();
        EventBus.getDefault().unregister(this);
    }

    @Override
    public void onPause() {
        super.onPause();
        if (vfMessage != null) {
            vfMessage.stopFlipping();
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        if (vfMessage != null) {
            vfMessage.startFlipping();
        }
    }

    @OnClick({R.id.mLlTopMessage, R.id.mLlRichMsg})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mLlTopMessage:
                HnRoomMsgPublicChatDialog.newInstance(mTopBean == null ? "-1" : mTopBean.getUser_id(), canLookUserHome, 0)
                        .show(getFragmentManager(), "");
                break;
            case R.id.mLlRichMsg:
                HnRoomMsgPublicChatDialog.newInstance(mTopBean == null ? "-1" : mTopBean.getUser_id(), canLookUserHome, 1)
                        .show(getFragmentManager(), "");
                break;
        }
        dialogDismiss();
    }

    /**
     * 接收到webscoket推送过来的私信消息数据
     */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public synchronized void receivePrivateEvent(MessageInfo event) {
        if (mActivity == null) return;
        if (event != null) {
            if (HnConstants.EventBus.Send_Pri_Msg.equals(event.getType())) {
                if (event != null) {
                    if (event.getImMessage() != null && "Y".equals(event.getImMessage().getIs_stranger())) {
                        updateStrangerMsg(-1, event.getContent(), event.getTime() + "");
                        return;
                    }

                    String userId = event.getImMessage().getFromUser().getUser_id();
                    if (HnUserControl.getInstance().isMe(userId)) {
                        userId = event.getImMessage().getToUser().getUser_id();
                    }
                    boolean isHava = false;
                    int pos = -1;
                    for (int i = 0; i < mAdapter.getDefItemCount(); i++) {
                        if (mAdapter.getItem(i).getUser_id().equals(userId)) {
                            isHava = true;
                            pos = i;
                            if (!HnUserControl.getInstance().isMe(userId)) {
                                mAdapter.getItem(i).setUnread(mAdapter.getItem(i).getUnread() + 1);
                            }
                            mAdapter.getItem(i).setUpdate_time(event.getTime() + "");
                            if (MessageType.AUDIO.equals(event.getMsgType())) {
                                mAdapter.getItem(i).setContent("收到一条语音");
                            } else if (MessageType.GIFT.equals(event.getMsgType())) {
                                mAdapter.getItem(i).setContent("收到一个礼物");
                            } else if (MessageType.IMAGE.equals(event.getMsgType())) {
                                mAdapter.getItem(i).setContent("收到一张图片");
                            } else if (MessageType.VIDEO.equals(event.getMsgType())) {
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

                    if (!isHava) {
                        HnMessageListDataModel.DBean.UserDialogBean bean = new HnMessageListDataModel.DBean.UserDialogBean();
                        bean.setUnread(HnUserControl.getInstance().isMe(userId) ? 0 : 1);
                        bean.setUser_id(userId);
                        bean.setUser_avatar(HnUserControl.getInstance().isMe(userId) ? event.getImMessage().getToUser().getUser_avatar() : event.getImMessage().getFromUser().getUser_avatar());
                        bean.setUser_nickname(HnUserControl.getInstance().isMe(userId) ? event.getImMessage().getToUser().getUser_nickname() : event.getImMessage().getFromUser().getUser_nickname());
                        if (MessageType.AUDIO.equals(event.getMsgType())) {
                            bean.setContent("收到一条语音");
                        } else if (MessageType.GIFT.equals(event.getMsgType())) {
                            bean.setContent("收到一个礼物");
                        } else if (MessageType.IMAGE.equals(event.getMsgType())) {
                            bean.setContent("收到一张图片");
                        } else if (MessageType.VIDEO.equals(event.getMsgType())) {
                            bean.setContent("收到一个视频");
                        } else if (MessageType.VOICE_CALL.equals(event.getImMessage().getMsgType())) {
                            bean.setContent("[语音通话]");
                        } else {
                            bean.setContent(event.getContent());
                        }
                        bean.setUpdate_time(event.getTime() + "");
                        mAdapter.addData(1, bean);
                    } else {

//                        if (pos == 0) {
                            mAdapter.getItem(pos).setLast_forbid(false);
                            mAdapter.notifyItemChanged(mAdapter.hasHeaderLayout() ? pos + 1 : pos);
//                        } else {
//                            HnMessageListDataModel.DBean.UserDialogBean item = mAdapter.getItem(pos);
//                            item.setLast_forbid(false);
//                            mAdapter.removeAt(pos);
//                            mAdapter.addData(1, item);
//                        }

                    }
//                    if (mAdapter.getDefItemCount() > 0) {
//                        mRecycler.scrollToPosition(0);
//                    }

                    showEmptyView();
                }
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void clearUnRead(EventBusBean event) {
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
                        for (int i = 0; i < mAdapter.getData().size(); i++) {
                            if (mAdapter.getItem(i).getUser_id().equals(uid)) {
                                mAdapter.getItem(i).setUnread(0);
                                mAdapter.notifyItemChanged(mAdapter.hasHeaderLayout() ? i + 1 : i);
                                break;
                            }
                        }
                    }
                }
            }
        }
    }

    public interface OnItemClickListener {
        void onClick(boolean isChat, HnMessageListDataModel.DBean.UserDialogBean bean);

        void onDismiss();
    }

    private OnItemClickListener mListener;

    public HnRoomMsgListDialog setOnItemClickListener(OnItemClickListener listener) {
        this.mListener = listener;
        return this;
    }


    @Subscribe(threadMode = ThreadMode.MAIN)
    public void topMsgUpdate(HnPublicChatTopModel.DBean.TopMsgBean bean) {
        if (bean != null) {
            mTopBean = bean;
            setTopMsgContent();
        }
    }

    private void setTopMsgContent() {
        if (getActivity() == null || mTvTopUserName == null || mIvTopUserHead == null) return;
        if (mTopBean != null && !TextUtils.isEmpty(mTopBean.getUser_id()) && !"0".equals(mTopBean.getUser_id())) {
            FrescoExtKt.setControllerDefUrlNoPlace(mIvTopUserHead, mTopBean.getUser_avatar());
            mTvTopUserName.setText( HnColorfulNicknameUtil.buildNickname(mTopBean.getUser_nickname(), mTopBean.getUser_colorful_nickname()));
            mTvTopUserContent.setText(mTopBean.getMsg_content());
            mIvTopUserHead.setVisibility(View.VISIBLE);
            mIvTopNoUser.setVisibility(View.GONE);
        } else {
            mIvTopUserHead.setVisibility(View.GONE);
            mIvTopNoUser.setVisibility(View.VISIBLE);
            mTvTopUserName.setText(R.string.now_not_top_msg);
            mTvTopUserContent.setText(R.string.now_not_top_msg_hint);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void topGiftUpdate(EventBusBean event) {
        if (event == null) return;
        if (event.getObj() == null) return;
        if (HnConstants.GiftImMsg.GIFT_TOP_MSG_CHANGE.equals(event.getType())) {
            if (mGson == null) {
                mGson = new Gson();
            }
            HnTopGiftModel model = mGson.fromJson(event.getObj().toString(), HnTopGiftModel.class);
            if (model == null || model.getData() == null
                    || model.getData().getGet_user() == null
                    || model.getData().getSend_user() == null
                    || model.getData().getGift() == null) {
                updateRichInfo(null);
            } else {
                HnTopGiftModel.DataBean data = model.getData();
                HnMostRichModel.DBean.ListBean listBean = new HnMostRichModel.DBean.ListBean();
                listBean.setSend_user_avatar(data.getSend_user().getUser_avatar());
                listBean.setGet_user_avatar(data.getGet_user().getUser_avatar());
                listBean.setSend_user_avatar(data.getSend_user().getUser_nickname());
                listBean.setGet_user_nickname(data.getGet_user().getUser_nickname());
                listBean.setGift_logo(data.getGift().getGift_logo());
                listBean.setGift_number(data.getGift().getGift_number());
                listBean.setSend_user_id(data.getSend_user().getUser_id());
                listBean.setGet_user_id(data.getGet_user().getUser_id());
                listBean.setRoom_id(data.getRoom_id());

                List<HnMostRichModel.DBean.ListBean> list = new ArrayList<>();
                list.add(listBean);
                HnMostRichModel.DBean d = new HnMostRichModel.DBean();
                d.setList(list);
                HnMostRichModel res = new HnMostRichModel();
                res.setD(d);
                updateRichInfo(res);
            }
        }
    }

    private void updateRichInfo(HnMostRichModel model) {
        if (getActivity() == null || !isAdded()) return;
        if (model == null || model.getD() == null || model.getD().getList() == null || model.getD().getList().size() <= 0) {
            if (ivRichHeader != null) {
                ivRichHeader.setVisibility(View.GONE);
            }
            if (tvRichInfo != null) {
                tvRichInfo.setTextColor(ContextCompat.getColor(mActivity, R.color.comm_text_color_black_s));
                tvRichInfo.setText("当前还没有人上榜哦~");
            }
        } else {
            if (ivRichHeader != null) {
                ivRichHeader.setVisibility(View.VISIBLE);
            }
            try {
                HnMostRichModel.DBean.ListBean listBean = model.getD().getList().get(0);
                if (ivRichHeader != null) {
                    FrescoExtKt.setControllerDefUrlNoPlace(ivRichHeader, listBean.getSend_user_avatar());
                }
                if (tvRichInfo != null) {
                    tvRichInfo.setText(generateSp(
                            listBean.getSend_user_nickname() + " 对 " + listBean.getGet_user_nickname() + listBean.getSend_gift_text() + "，壕刷 " + listBean.getGift_name() + " x" + listBean.getGift_number(),
                            listBean.getSend_user_nickname(), listBean.getGet_user_nickname(), listBean.getGift_name() + " x" + listBean.getGift_number()
                    ));
                }
            } catch (Exception e) {
            }
        }
    }

    private SpannableString generateSp(String text, String sendUser, String receiveUser, String pinkText) {
        SpannableString sp = new SpannableString(text);

        sp.setSpan(new QMUITouchableSpan(ContextCompat.getColor(mActivity, R.color.comm_text_color_black),
                ContextCompat.getColor(mActivity, R.color.comm_text_color_black),
                0x00000000, 0x00000000) {
            @Override
            public void onSpanClick(View widget) {
            }
        }, text.indexOf(sendUser), text.indexOf(sendUser) + sendUser.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);

        sp.setSpan(new QMUITouchableSpan(ContextCompat.getColor(mActivity, R.color.comm_text_color_black),
                ContextCompat.getColor(mActivity, R.color.comm_text_color_black),
                0x00000000, 0x00000000) {
            @Override
            public void onSpanClick(View widget) {
            }
        }, text.indexOf(receiveUser), text.indexOf(receiveUser) + receiveUser.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);


        sp.setSpan(new QMUITouchableSpan(ContextCompat.getColor(mActivity, R.color.room_tip_friend),
                ContextCompat.getColor(mActivity, R.color.room_tip_friend),
                0x00000000, 0x00000000) {
            @Override
            public void onSpanClick(View widget) {
            }
        }, text.indexOf(pinkText), text.indexOf(pinkText) + pinkText.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
        return sp;
    }

    private void updateStrangerMsg(int unread_num, String content, String time) {
        if (mAdapter == null) {
            return;
        }
        if (!mAdapter.getData().isEmpty()) {
            if (HnAppManager.getInstance().currentActivity() != null && HnAppManager.getInstance().currentActivity() instanceof HnChatActivity) {

            } else {
                if (unread_num < 0) {
                    mAdapter.getItem(0).setUnread(mAdapter.getItem(0).getUnread() + 1);
                } else {
                    mAdapter.getItem(0).setUnread(mAdapter.getItem(0).getUnread() - unread_num);
                }
            }
            mAdapter.getItem(0).setContent(content);
            mAdapter.getItem(0).setUpdate_time(time + "");
            mAdapter.notifyItemChanged(mAdapter.getHeaderLayoutCount());
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public synchronized void updateStrangerNum(MessageNumModel model) {
        if (model == null || mAdapter == null) {
            return;
        }
        if (!mAdapter.getData().isEmpty()) {
            if (model.getNum() == -1) {
                mAdapter.getItem(0).setUnread(0);
            } else {
                mAdapter.getItem(0).setUnread(mAdapter.getItem(0).getUnread() - model.getNum());
            }
            mAdapter.notifyItemChanged(mAdapter.getHeaderLayoutCount());
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public synchronized void sendMsgSuccess(HnSendMsgUpdataMsgListEvent event) {
        if (event != null) {
            if (event != null && mAdapter != null) {
                String userId = event.getToUserId();
                int pos = -1;
                for (int i = 0; i < mAdapter.getData().size(); i++) {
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
                            && mAdapter.getItem(0) != null
                            && !TextUtils.isEmpty(mAdapter.getItem(0).getUser_id())
                            && mAdapter.getItem(0).getUser_id().equals(event.getToUserId())) {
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
//                    if (pos == 0) {
                        mAdapter.getItem(pos).setItemType(HnMessageListDataModel.DBean.UserDialogBean.TYPE_NORMAL);
                        mAdapter.notifyItemChanged(mAdapter.hasHeaderLayout() ? pos + 1 : pos);
//                    } else {
//                        HnMessageListDataModel.DBean.UserDialogBean item = mAdapter.getItem(pos);
//                        item.setItemType(HnMessageListDataModel.DBean.UserDialogBean.TYPE_NORMAL);
//                        mAdapter.removeAt(pos);
//                        mAdapter.addData(1, item);
//                    }
                }
//                if (mAdapter.getDefItemCount() > 0) {
//                    mRecycler.scrollToPosition(0);
//                }

                showEmptyView();
            }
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
    public synchronized void deleteStranger(MsgStrangerDltModel model) {
        if (model == null || mAdapter == null || mAdapter.getData().isEmpty()) {
            return;
        }
        updateStrangerData();
    }
}
