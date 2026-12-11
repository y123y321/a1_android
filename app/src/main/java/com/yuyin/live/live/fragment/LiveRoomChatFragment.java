package com.yuyin.live.live.fragment;

import com.hn.library.utils.HnColorfulNicknameUtil;

import android.annotation.SuppressLint;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.example.redpacketlibrary.activity.LyRedpacketDetailActivity;
import com.example.redpacketlibrary.bean.LyOpenModel;
import com.example.redpacketlibrary.dialog.LyRedpacketOpenDialog;
import com.hn.library.config.LyRedpacketContents;
import com.hn.library.base.BaseFragment;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.ext.ExtKt;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.recycler.HnSpacesLinearDecoration;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.roundbutton.RoundButton;
import com.reslibrarytwo.bean.HnEnterRoomRedpacketBean;
import com.reslibrarytwo.model.HnRoomChatRecordModel;
import com.reslibrarytwo.model.TtUserMessageDialogModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.biz.HnRoomBiz;
import com.yuyin.live.ui.inputdialog.HnInputTextDialog;
import com.yuyin.live.ui.inputdialog.HnOnInputTextSendListener;
import com.yuyin.live.live.LiveRoomActivity;
import com.yuyin.live.room.utils.HnRoomPublicChatUtils;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.room.activity.HnRoomEnterActivity;
import com.yuyin.live.room.adapter.HnRoomPublicChatAdapter;
import com.yuyin.live.room.dialog.HnRoomUserMsgDialog;
import com.yuyin.live.room.entity.HnRoomPublicChatBean;
import com.yuyin.live.room.model.RoomMsgSendModel;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;
import com.yuyin.live.room.model.TtRoomSendMessageModel;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;

/**
 * 个人直播房 聊天
 */
public class LiveRoomChatFragment extends BaseFragment implements BaseRequestStateListener {
    private static final int MAX_PUBLIC_CHAT_COUNT = 80;

    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mRbHintNewMsg)
    RoundButton mRbHintNewMsg;
    @BindView(R.id.mIvGift)
    FrescoImageView mIvGift;
    @BindView(R.id.rlRoot)
    RelativeLayout rlRoot;

    private List<HnRoomPublicChatBean> mPublicData = new ArrayList<>();
    private HnRoomPublicChatAdapter mPublicChatAdapter;
    /**
     * 输入框
     */
    private String mRoomId;
    private TtEnterRoomMessageModel.DBean mRoomBean;
    private HnRoomBiz mRoomBiz;

    private boolean mRecyclerMsgScroll = false;
    private int mRecyclerMsgNewNum = 0;
    private boolean isFirstJoin = true;
    private HnInputTextDialog mInputDialog;

    public static LiveRoomChatFragment newInstance(String mRoomId, TtEnterRoomMessageModel.DBean bean, boolean mIsJoin) {
        Bundle bundle = new Bundle();
        LiveRoomChatFragment fragment = new LiveRoomChatFragment();
        bundle.putString("mRoomId", mRoomId);
        bundle.putBoolean("join", mIsJoin);
        bundle.putParcelable("bean", bean);
        fragment.setArguments(bundle);

        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_live_room_chat;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        mRoomId = getArguments().getString("mRoomId");
        mRoomBean = getArguments().getParcelable("bean");
        isFirstJoin = getArguments().getBoolean("join", mRoomBean.isFirstJoin());
        mRoomBiz = new HnRoomBiz(mActivity);
        mRoomBiz.setListener(this);
        initAdapter();
        initInputDialog();
    }

    @Override
    protected void initData() {
        if (mPublicChatAdapter != null) {
            mPublicChatAdapter.notifyDataSetChanged();
            if (mPublicChatAdapter.getItemCount() > 0) {
                if (mRecycler != null) {
                    mRecycler.scrollToPosition(mPublicChatAdapter.getData().size() - 1);
                }
            }
        }
        if (isFirstJoin && mRoomBiz != null && !TextUtils.isEmpty(mRoomId)) {
//            mRoomBiz.getRoomChatRecord(mRoomId);
            addPublicChatSysData(isFirstJoin);
        }
    }

    public void resetMarginTop(int height) {
        if (rlRoot == null) return;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) rlRoot.getLayoutParams();
        layoutParams.topMargin = height;
        rlRoot.setLayoutParams(layoutParams);
    }
    public void clearPublicData(){
        mPublicChatAdapter.getData().clear();
        mPublicChatAdapter.notifyDataSetChanged();
        addPublicChatSysData(true);

    }
    private void initInputDialog() {
        mInputDialog = HnInputTextDialog.newInstance().setOnInputTextSendListener(new HnOnInputTextSendListener() {
            @Override
            public void onTextSend(String msg, boolean emotion, boolean isReplyUser) {
                if (mActivity == null || TextUtils.isEmpty(mRoomId)) return;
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
                            if (getActivity() instanceof LiveRoomActivity) {
                                ((LiveRoomActivity) getActivity()).matchImMessage(model.getD().getMsg_push_data());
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
                                    .setIsForbidden(true)
                                    .setForbiddenMsg(m)
                                    .setContent(msg)
                                    .setUserId(HnUserControl.getInstance().getUserId())
                                    .setUserName(HnUserControl.getInstance().getUserName()).setUserColorfulNickname(HnUserControl.getInstance().getUserColorfulNickname())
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

    public void changeFollowStatus(String state) {
        if (mRoomBean != null) {
            mRoomBean.setUser_follow_flg(state);
        }
        if (mPublicChatAdapter == null) return;
        for (int i = 0; i < mPublicChatAdapter.getData().size(); i++) {
            if (HnRoomPublicChatBean.MSG_LIVE_ROOM_FOLLOW_HOST == mPublicChatAdapter.getItem(i).getItemType()) {
                mPublicChatAdapter.getItem(i).setFollowFlg(true);
            }
        }
        if (mPublicChatAdapter != null) {
            mPublicChatAdapter.notifyDataSetChanged();
        }
    }

    private void addPublicChatSysData(boolean isFirst) {
        if (isFirst) {
            if (!TextUtils.isEmpty(mRoomBean.getSystem_notice())) {
                mPublicData.add(
                        new HnRoomPublicChatBean.Builder()
                                .setItemType(HnRoomPublicChatBean.MSG_NOTICE)
                                .setContent(mRoomBean.getSystem_notice())
                                .build()
                );
            }
            if (!TextUtils.isEmpty(mRoomBean.getMsg_show())) {
                mPublicData.add(
                        new HnRoomPublicChatBean.Builder()
                                .setItemType(HnRoomPublicChatBean.MSG_NOTICE)
                                .setContent(mRoomBean.getMsg_show())
                                .build()
                );
            }
        }

        if (isFirstJoin) {
            if (!TextUtils.isEmpty(mRoomBean.getRoom_welcome_word()) && !TextUtils.isEmpty(mRoomBean.getRoom_welcome_word().trim())) {
                mPublicData.add(
                        new HnRoomPublicChatBean.Builder()
                                .setItemType(HnRoomPublicChatBean.MSG_LIVE_ROOM_TOPIC)
                                .setContent(mRoomBean.getRoom_welcome_word())
                                .build()
                );
            } else {
                mPublicData.add(
                        new HnRoomPublicChatBean.Builder()
                                .setItemType(HnRoomPublicChatBean.MSG_LIVE_ROOM_TOPIC)
                                .setContent("欢迎来到我的直播间，很高兴认识你！")
                                .build()
                );
            }
        }

        if (isFirstJoin) {
            mPublicData.add(
                    new HnRoomPublicChatBean.Builder()
                            .setItemType(HnRoomPublicChatBean.MSG_SYSTEM)
                            .setContent(TtRoomConstans.ROOM_MODEL_FREE.equals(mRoomBean.getRoom_live_model()) ? "当前房间为自由麦模式" : "当前房间为排麦模式")
                            .build()
            );
        }
    }

    @SuppressLint("ClickableViewAccessibility")
    private void initAdapter() {
        if (isFirstJoin) {
            HnRoomPublicChatUtils.getInstance().clearPublicData();
        } else {
            mPublicData.addAll(HnRoomPublicChatUtils.getInstance().getPublicData(mRoomId));
        }
        ExtKt.cancelTwinkle(mRecycler);
        mRecycler.setLayoutManager(new HnLinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false));
        mRecycler.addItemDecoration(new HnSpacesLinearDecoration(HnDimenUtil.dp2px(mActivity, 8)));
        mPublicChatAdapter = new HnRoomPublicChatAdapter(mPublicData);
        mRecycler.setAdapter(mPublicChatAdapter);

        mPublicChatAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            if (position >= mPublicChatAdapter.getDefItemCount()) return;
            switch (view.getId()) {
                case R.id.mTvSendName:
                    HnUserHomeActivity.luncher(mActivity, mPublicChatAdapter.getItem(position).getUserId());
                    break;
                case R.id.mTvIncomeName:
                    HnUserHomeActivity.luncher(mActivity, mPublicChatAdapter.getItem(position).getUserMicId());
                    break;
                case R.id.mTvCollectRoom:
                    if ("Y".equals(mRoomBean.getCollect_flg())) {
                        return;
                    }
                    break;

            }
        });
        mPublicChatAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (position >= mPublicChatAdapter.getDefItemCount()) return;
                if (HnRoomPublicChatBean.MSG_REDPACKET_GET == mPublicChatAdapter.getItem(position).getItemType()) {
                    LyRedpacketDetailActivity.Companion.luncher(mActivity, mPublicChatAdapter.getItem(position).getRepacketId(),
                            mPublicChatAdapter.getItem(position).getUserMicAvatar(),
                            mPublicChatAdapter.getItem(position).getUserMicName(),
                            mPublicChatAdapter.getItem(position).getContent());
                }
                if (HnRoomPublicChatBean.MSG_REDPACKET_ALL_NOTIFY_OTHER_ROOM == mPublicChatAdapter.getItem(position).getItemType()) {
                    if (!TextUtils.isEmpty(mRoomId) && !mRoomId.equals(mPublicChatAdapter.getItem(position).getRoomId())) {
                        HnRoomEnterActivity.luncher(getActivity(), mPublicChatAdapter.getItem(position).getRoomId(), false, "", mPublicChatAdapter.getItem(position).getUserId());
                    }
                } else if (HnRoomPublicChatBean.MSG_REDPACKET_ALL_NOTIFY == mPublicChatAdapter.getItem(position).getItemType()) {
                    if (!TextUtils.isEmpty(mPublicChatAdapter.getItem(position).getUserId())) {
                        showUserDialog(mPublicChatAdapter.getItem(position).getUserId());
                    }
                } else if (HnRoomPublicChatBean.MSG_REDPACKET_OPEN == mPublicChatAdapter.getItem(position).getItemType()) {

                    if (LyRedpacketContents.Open_Have.equals(mPublicChatAdapter.getItem(position).getRepacketType())
                            || LyRedpacketContents.Open_RepeatGet.equals(mPublicChatAdapter.getItem(position).getRepacketType())
                            || LyRedpacketContents.Open_Sack.equals(mPublicChatAdapter.getItem(position).getRepacketType())) {
                        LyRedpacketDetailActivity.Companion.luncher(mActivity, mPublicChatAdapter.getItem(position).getRepacketId(),
                                mPublicChatAdapter.getItem(position).getUserAvater(),
                                mPublicChatAdapter.getItem(position).getUserName(),
                                mPublicChatAdapter.getItem(position).getContent());
                        return;
                    }
                    HnRoomPublicChatBean chatBean = mPublicChatAdapter.getItem(position);
                    HnEnterRoomRedpacketBean.DataBean bean = new HnEnterRoomRedpacketBean.DataBean();
                    bean.setRoom_id(mRoomId);
                    bean.setContent(chatBean.getContent());
                    bean.setDuraiont_time("0");
                    bean.setUser_id(chatBean.getUserId());
                    bean.setUser_avatar(chatBean.getUserAvater());
                    bean.setUser_nickname(chatBean.getUserName());
                    bean.setT_id(chatBean.getRepacketId());
                    bean.setGet_type(LyRedpacketContents.Redpacket_Type_Room);
                    bean.setRedpacketType(chatBean.getRepacketType());
                    bean.setRedpacketMsg(chatBean.getRedpacketMsg());
                    LyRedpacketOpenDialog.Companion.newInstance(bean).setOnNewRedpacketListener(new LyRedpacketOpenDialog.OnNewRedpacketListener() {
                        @Override
                        public void newRedpacket(@Nullable LyOpenModel.DBean.NextRedEnvelopeBean bean, String type, String msg, Integer dataCount ) {
                            chatBean.setRedpacketMsg(msg);
                            switch (type) {
                                case LyRedpacketContents.Open_RepeatGet:
                                    chatBean.setRepacketType(LyRedpacketContents.Open_Have);
                                    break;
                                case LyRedpacketContents.Open_Return:
                                    chatBean.setRepacketType(LyRedpacketContents.Open_Sack);
                                    break;
                                default:
                                    chatBean.setRepacketType(type);
                                    break;
                            }
                            mPublicChatAdapter.notifyItemChanged(mPublicChatAdapter.getData().indexOf(chatBean));
                        }
                    }).show(mActivity.getSupportFragmentManager(), "");
                }
//                else if (HnRoomPublicChatBean.MSG_EGG_HAMMER == mPublicChatAdapter.getItem(position).getItemType()) {
//
//                }
                else if (!TextUtils.isEmpty(mPublicChatAdapter.getItem(position).getUserId())) {
                    showUserDialog(mPublicChatAdapter.getItem(position).getUserId());
                }
            }
        });
        mRecycler.setOnTouchListener((view, motionEvent) -> {
            switch (motionEvent.getAction()) {
                case MotionEvent.ACTION_DOWN:
                case MotionEvent.ACTION_MOVE:
                    mRecyclerMsgScroll = true;
//                    if (mHandler != null) mHandler.removeMessages(SCROLL_MSG_STOP);
                    break;
                case MotionEvent.ACTION_UP:// 此处返回false则属于移动事件，返回true则释放事件，可以出发点击否。
//                    mRecyclerMsgScroll = false;
//                    if (mHandler != null) mHandler.sendEmptyMessageDelayed(SCROLL_MSG_STOP, 5000);
                    if (!mRecycler.canScrollVertically(1)) {
                        mRecyclerMsgScroll = false;
                    }
                    break;
            }
            return false;
        });
        mRecycler.addOnScrollListener(new RecyclerView.OnScrollListener() {

            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
                if (!recyclerView.canScrollVertically(-1)) {
                    //到顶部
                } else if (!recyclerView.canScrollVertically(1)) {
                    //到底部
                    if (mRbHintNewMsg != null) mRbHintNewMsg.setVisibility(View.GONE);
                    mRecyclerMsgScroll = false;
                    mRecyclerMsgNewNum = 0;
                } else if (dy < 0) {
                    //上滑
                } else if (dy > 0) {
                    //下滑
                }
            }
        });
    }

    /**
     * 显示用户信息弹窗
     */

    private void showUserDialog(String userId) {
        mActivity.showDoing("", null);
        HnUserControl.getInstance().getRoomUserCardMessage(userId, mRoomId, new HnUserControl.OnUserFollowListener() {
            @Override
            public void onSuccess(String uid, String state, Object obj) {
                if (getActivity() == null || mActivity == null) return;
                mActivity.done();
                HnRoomUserMsgDialog.newInstance((TtUserMessageDialogModel.DBean) obj, userId, mRoomId, true)
                        .setOnUserMsgClickListener((type, userName) -> {
                            if (HnRoomUserMsgDialog.UserAtUser.equals(type)) {
                                if (mInputDialog == null) initInputDialog();
                                mInputDialog.setHintText("@" + userName, true);
                                showInputMsgDialog();
                            }
                        }).show(mActivity.getSupportFragmentManager(), "userMessageDialog");
            }

            @Override
            public void onError(int errCode, String msg) {
                if (getActivity() == null || mActivity == null) return;
                mActivity.done();
                HnToastUtils.showToastShort(msg);
            }
        });


    }

    /**
     * 新消息提示隐藏
     */
    private void setNewMsgGone() {
        mRecyclerMsgScroll = false;
        mRecyclerMsgNewNum = 0;
        if (mRbHintNewMsg != null) mRbHintNewMsg.setVisibility(View.GONE);
        if (mRecycler != null) mRecycler.scrollToPosition(mPublicChatAdapter.getDefItemCount() - 1);
    }

    /**
     * 发消息弹出框
     */
    private void showInputMsgDialog() {
        if (mInputDialog == null) initInputDialog();
        mInputDialog.setRoomId(mRoomId);
        mInputDialog.show(getActivity().getSupportFragmentManager(), "roomInput");

    }


    @OnClick({R.id.mTvChat, R.id.mIvGift, R.id.mRbHintNewMsg})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mRbHintNewMsg:
                setNewMsgGone();
                break;
            case R.id.mTvChat:
                if (((LiveRoomActivity) getActivity()).ismIsShutUp()) {
                    mActivity.setTipDialog(HnUiUtils.getString(R.string.you_have_notcan_send_chat), HnTipDialog.Builder.ICON_TYPE_FAIL);
                } else {
                    showInputMsgDialog();
                }
                break;
            case R.id.mIvGift:
                ((LiveRoomActivity) getActivity()).showGiftDialog(false);
                break;
        }
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || getActivity() == null || mRoomBiz == null) return;
        if (mRoomBiz.RoomChatRecord.equals(type)) {
            HnRoomChatRecordModel model = (HnRoomChatRecordModel) obj;
            if (model == null
                    || model.getD() == null
                    || model.getD().getList() == null
                    || model.getD().getList().size() <= 0) {
                addPublicChatSysData(isFirstJoin);
                return;
            }
            if (mPublicChatAdapter != null) {
//                Collections.reverse(model.getD().getList());
                if (!((LiveRoomActivity) mActivity).meIsHost()) {
                    List<HnRoomPublicChatBean> historyMessages = new ArrayList<>();
                    for (int i = 0; i < model.getD().getList().size(); i++) {
                        HnRoomChatRecordModel.DBean.ListBean bean = model.getD().getList().get(i);
                        if ("word".equals(bean.getChat_type())) {
                            historyMessages.add(0,
                                    new HnRoomPublicChatBean.Builder()
                                            .setItemType(HnRoomPublicChatBean.MSG_NOMAL_MSG)
                                            .setContent(bean.getContent())
                                            .setUserId(bean.getUser_id())
                                            .setUserName(bean.getUser_nickname()).setUserColorfulNickname(bean.getUser_colorful_nickname())
                                            .setUserAvater(bean.getUser_avatar())
                                            .setUserTitleSource(bean.getUser_title_source())
                                            .setUserSex(bean.getUser_gender())
                                            .setUserRichLv(bean.getUser_rich_level())
                                            .setUserType(bean.getUser_role_flg())
                                            .setUserShowNew("Y".equals(bean.getUser_show_new()))
                                            .setGuardType(bean.getUser_radio_guard_top_flg())
                                            .setUserNumber(bean.getUser_number())
                                            .setUserCharmLv(bean.getUser_charm_level())
                                            .setUserNobilitySource(bean.getUser_nobility_source())
                                            .setUser_agent_category(bean.getUser_agent_category())
                                            .setUser_bubble_source(bean.getUser_bubble_source())
                                            .build()
                            );
                        } else if ("expression".equals(bean.getChat_type())) {
                            historyMessages.add(0,
                                    new HnRoomPublicChatBean.Builder()
                                            .setItemType(HnRoomPublicChatBean.MSG_NOMAL_EMOTION_MSG)
                                            .setContent(bean.getContent())
                                            .setUserId(bean.getUser_id())
                                            .setUserName(bean.getUser_nickname()).setUserColorfulNickname(bean.getUser_colorful_nickname())
                                            .setUserAvater(bean.getUser_avatar())
                                            .setUserTitleSource(bean.getUser_title_source())
                                            .setUserSex(bean.getUser_gender())
                                            .setUserRichLv(bean.getUser_rich_level())
                                            .setUserType(bean.getUser_role_flg())
                                            .setUserShowNew("Y".equals(bean.getUser_show_new()))
                                            .setGuardType(bean.getUser_radio_guard_top_flg())
                                            .setUserNumber(bean.getUser_number())
                                            .setUserCharmLv(bean.getUser_charm_level())
                                            .setUserNobilitySource(bean.getUser_nobility_source())
                                            .setUser_agent_category(bean.getUser_agent_category())
                                            .setUser_bubble_source(bean.getUser_bubble_source())
                                            .build()
                            );
                        }
                    }
                    if (!historyMessages.isEmpty()) {
                        mPublicChatAdapter.getData().addAll(0, historyMessages);
                        mPublicChatAdapter.notifyDataSetChanged();
                    }
                }
                addPublicChatSysData(isFirstJoin);
                try {
                    if (mRecycler != null) {
                        mRecycler.smoothScrollToPosition(mPublicChatAdapter.getDefItemCount() - 1);
                    }
                } catch (Exception e) {
                }
            }
        } else if (mRoomBiz.RoomSendRoomMsg.equals(type)) {
            TtRoomSendMessageModel model = (TtRoomSendMessageModel) obj;
            if (model.getD() != null && model.getD().getMsg_push_data() != null) {
                if (getActivity() instanceof LiveRoomActivity) {
                    ((LiveRoomActivity) getActivity()).matchImMessage(model.getD().getMsg_push_data());
                }
            }
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        HnToastUtils.showToastShort(msg);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public synchronized void addChatPublicMsg(HnRoomPublicChatBean bean) {
        if (getActivity() == null || bean == null || mPublicChatAdapter == null) return;
        if (mRecycler != null && mRecycler.isComputingLayout()) {
            mRecycler.post(() -> addChatPublicMsg(bean));
            return;
        }
        mPublicChatAdapter.setNowRoomId(mRoomId);
        mPublicChatAdapter.getData().add(bean);
        trimPublicChatData();
        mPublicChatAdapter.notifyDataSetChanged();
        if (mRecyclerMsgScroll) {
            if (mRbHintNewMsg != null) {
                mRbHintNewMsg.setVisibility(View.VISIBLE);
                mRecyclerMsgNewNum++;
                mRbHintNewMsg.setText(mRecyclerMsgNewNum + "条新消息");
            }
        } else {
            setNewMsgGone();
        }

    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public synchronized void addChatPublicMsg(List<HnRoomPublicChatBean> bean) {
        if (getActivity() == null || bean == null || bean.isEmpty() || mPublicChatAdapter == null) return;
        if (mRecycler != null && mRecycler.isComputingLayout()) {
            List<HnRoomPublicChatBean> pendingMessages = new ArrayList<>(bean);
            mRecycler.post(() -> addChatPublicMsg(pendingMessages));
            return;
        }
        mPublicChatAdapter.setNowRoomId(mRoomId);
        mPublicChatAdapter.getData().addAll(bean);
        trimPublicChatData();
        mPublicChatAdapter.notifyDataSetChanged();
        if (mRecyclerMsgScroll && mPublicChatAdapter.getDefItemCount() > 10) {
            if (mRbHintNewMsg != null) {
                mRbHintNewMsg.setVisibility(View.VISIBLE);
                mRecyclerMsgNewNum = mRecyclerMsgNewNum + bean.size();
                mRbHintNewMsg.setText(mRecyclerMsgNewNum + "条新消息");
            }
        } else {
            setNewMsgGone();
        }

    }

    private void trimPublicChatData() {
        int overflow = mPublicChatAdapter.getData().size() - MAX_PUBLIC_CHAT_COUNT;
        if (overflow > 0) {
            mPublicChatAdapter.getData().subList(0, overflow).clear();
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        FrescoExtKt.setControllerDefRes(mIvGift, R.drawable.gif_room_gift_nomarl);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void roomMsgForbiddenAdd(RoomMsgSendModel model) {
        if (model == null || model.getBean() == null) {
            return;
        }
        addChatPublicMsg(model.getBean());
    }
}
