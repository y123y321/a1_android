package com.yuyin.live.ui.chat.adapter;

import com.hn.library.utils.HnColorfulNicknameUtil;

import android.graphics.Color;
import android.graphics.Point;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.emoji.HnEmojiUtil;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.utils.DataTimeUtils;
import com.hn.library.utils.HnLevelUtil;
import com.hn.library.view.edit.HnSkinTextView;
import com.hn.library.view.floatmenu.FloatMenu;
import com.reslibrarytwo.model.HnMessageListDataModel;
import com.reslibrarytwo.model.HnSystemNotifyModel;
import com.yuyin.live.R;

import java.util.List;

/**
 */

public class HnMessageWithStrangerAdapter extends BaseMultiItemQuickAdapter<HnMessageListDataModel.DBean.UserDialogBean, BaseViewHolder> {

    private int mTouchX, mTouchY;
    private boolean isDialog;
    private OnFloatMenuItemClickListener mListener;

    public HnMessageWithStrangerAdapter(@Nullable List<HnMessageListDataModel.DBean.UserDialogBean> data) {
        super(data);
        this.isDialog = false;
        addItemType(HnMessageListDataModel.DBean.UserDialogBean.TYPE_NORMAL, R.layout.adapter_message);
        addItemType(HnMessageListDataModel.DBean.UserDialogBean.TYPE_STRANGER, R.layout.adapter_message);
        addChildClickViewIds(R.id.mIvHead, R.id.mLlClick);
    }

    public HnMessageWithStrangerAdapter(@Nullable List<HnMessageListDataModel.DBean.UserDialogBean> data, boolean isDialog) {
        super(data);
        this.isDialog = isDialog;
        addItemType(HnMessageListDataModel.DBean.UserDialogBean.TYPE_NORMAL, R.layout.adapter_message);
        addItemType(HnMessageListDataModel.DBean.UserDialogBean.TYPE_STRANGER, R.layout.adapter_message);
        addChildClickViewIds(R.id.mIvHead, R.id.mLlClick);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnMessageListDataModel.DBean.UserDialogBean item) {
        switch (helper.getItemViewType()){
            case HnMessageListDataModel.DBean.UserDialogBean.TYPE_NORMAL:
                FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvHead), item.getUser_avatar());
                helper.setText(R.id.mTvName, HnColorfulNicknameUtil.buildNickname(item.getUser_nickname(), item.getUser_colorful_nickname()));
                if (item.getUserShowNew()) {
                    HnLevelUtil.setNewUserIcon((HnSkinTextView) helper.getView(R.id.mTvName),item.getUser_agent_category());
                } else {
                    ((HnSkinTextView) helper.getView(R.id.mTvName)).setLeftDrawable(0);
                }
                HnSkinTextView mTvName = helper.getView(R.id.mTvName);
                if ("Y".equals(item.getIs_last_month_super_user())) {
                    mTvName.setTextColor(ContextCompat.getColor(getContext(), R.color.super_rich_not_in_room));
                } else if (isDialog){
                    mTvName.setTextColor(ContextCompat.getColor(getContext(), R.color.black));
                } else {
                    mTvName.setTextColor(ContextCompat.getColor(getContext(), R.color.white));
                }
                mTvName.setOfficialFlag(item.getUser_group_flg());
                TextView mTvMsg = helper.getView(R.id.mTvMsg);
                if (item.isLast_forbid()) {
                    mTvMsg.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_user_message_is_forbidden, 0, 0, 0);
                    mTvMsg.setTextColor(ContextCompat.getColor(getContext(), R.color.color_msg_forbidden));
                    mTvMsg.setText(item.getContent() + "");
                } else {
                    //内容
                    if (isDialog){
                        mTvMsg.setTextColor(ContextCompat.getColor(getContext(), R.color.comm_text_color_black_s));
                    } else {
                        mTvMsg.setTextColor(Color.rgb(0x55, 0x69, 0x76));
                    }
                    try {
                        mTvMsg.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                        HnEmojiUtil.handlerEmojiText(mTvMsg, item.getContent(), getContext(), false);
                    } catch (Exception e) {
                        mTvMsg.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                        helper.setText(R.id.mTvMsg, item.getContent());
                    }
                }

                //时间
                if (isDialog) {
                    helper.setTextColor(R.id.mTvTime, ContextCompat.getColor(getContext(), R.color.comm_text_color_black_s));
                } else {
                    helper.setTextColor(R.id.mTvTime, Color.rgb(0x55, 0x69, 0x76));
                }
                if ("-1".equals(item.getUpdate_time())) {
                    helper.setVisible(R.id.mTvTime, false);
                } else if (!TextUtils.isEmpty(item.getUpdate_time())) {
                    helper.setVisible(R.id.mTvTime, true);
                    helper.setText(R.id.mTvTime, DataTimeUtils.timecha(item.getUpdate_time(),true));
                } else {
                    helper.setVisible(R.id.mTvTime, true);
                    helper.setText(R.id.mTvTime, DataTimeUtils.timecha(System.currentTimeMillis() / 1000 + "",true));
                }
                if (item.getUnread() < 1) {
                    helper.setVisible(R.id.mTvNum, false);
                } else if (item.getUnread() > 99) {
                    helper.setVisible(R.id.mTvNum, true);
                    helper.setText(R.id.mTvNum, "•••");
                } else {
                    helper.setText(R.id.mTvNum, item.getUnread() + "");
                    helper.setVisible(R.id.mTvNum, true);
                }
                if (!isDialog) {
                    helper.getView(R.id.mLlClick).setOnTouchListener(new View.OnTouchListener() {
                        @Override
                        public boolean onTouch(View view, MotionEvent motionEvent) {
                            mTouchX = (int) motionEvent.getRawX();
                            mTouchY = (int) motionEvent.getRawY();
                            return false;
                        }
                    });
                    helper.getView(R.id.mLlClick).setOnLongClickListener(new View.OnLongClickListener() {
                        @Override
                        public boolean onLongClick(View view) {
                            if (isDialog)
                                return false;
                            FloatMenu floatMenu = new FloatMenu(getContext(), helper.getView(R.id.mLlClick));
//                    if (!"0".equals(item.getUser_chat_dialog_top_time())){
//                        floatMenu.items("取消置顶","标记已读", "删除消息");
//                    }else {
//                        floatMenu.items("置顶","标记已读", "删除消息");
//                    }
                            floatMenu.items("标记已读", "删除消息");
                            floatMenu.show(new Point(mTouchX, mTouchY));
                            floatMenu.setOnItemClickListener(new FloatMenu.OnItemClickListener() {
                                @Override
                                public void onClick(View v, int position) {
                                    if (mListener != null)
                                        mListener.onClick(v, position, getData().indexOf(item));
                                }
                            });
                            return true;
                        }
                    });
                }
                break;
            case HnMessageListDataModel.DBean.UserDialogBean.TYPE_STRANGER:
                FrescoExtKt.setControllerDefRes(helper.getView(R.id.mIvHead), R.drawable.icon_msg_stranger);
                helper.setText(R.id.mTvName, "陌生人消息");

                if (isDialog) {
                    helper.setTextColor(R.id.mTvName, ContextCompat.getColor(getContext(), R.color.black));
                    helper.setTextColor(R.id.mTvTime, ContextCompat.getColor(getContext(), R.color.comm_text_color_black_s));
                    helper.setTextColor(R.id.mTvMsg, ContextCompat.getColor(getContext(), R.color.comm_text_color_black_s));
                } else {
                    helper.setTextColor(R.id.mTvName,ContextCompat.getColor(getContext(), R.color.white));
                    helper.setTextColor(R.id.mTvTime, Color.rgb(0x55, 0x69, 0x76));
                    helper.setTextColor(R.id.mTvMsg, Color.rgb(0x55, 0x69, 0x76));
                }
                if (!TextUtils.isEmpty(item.getContent())) {
                    if ("-1".equals(item.getUpdate_time())) {
                        helper.setVisible(R.id.mTvTime, false);
                    } else if (!TextUtils.isEmpty(item.getUpdate_time())) {
                        helper.setVisible(R.id.mTvTime, true);
                        helper.setText(R.id.mTvTime, DataTimeUtils.timecha(item.getUpdate_time(), true));
                    } else {
                        helper.setVisible(R.id.mTvTime, true);
                        helper.setText(R.id.mTvTime, DataTimeUtils.timecha(System.currentTimeMillis() / 1000 + "", true));
                    }
                } else {
                    helper.setVisible(R.id.mTvTime, true);
                    helper.setText(R.id.mTvTime, "-");
                }


                if (item.getUnread() < 1) {
                    helper.setVisible(R.id.mTvNum, false);
                } else if (item.getUnread() > 99) {
                    helper.setVisible(R.id.mTvNum, true);
                    helper.setText(R.id.mTvNum, "99+");
                } else {
                    helper.setText(R.id.mTvNum, item.getUnread() + "");
//                    helper.setText(R.id.mTvNum, "•••");
                    helper.setVisible(R.id.mTvNum, true);
                }

                if (TextUtils.isEmpty(item.getContent())) {
                    helper.setText(R.id.mTvMsg, "暂无消息~");
                } else {
                    helper.setText(R.id.mTvMsg, item.getContent());
                }
                break;
            default:
                break;
        }

    }

    @Override
    public int getDefItemCount() {
        return super.getDefItemCount();
    }

    /**
     * 用户信息
     */
    public interface OnFloatMenuItemClickListener {
        void onClick(View v, int position, int pos);

    }

    public void setOnFloatMenuItemClickListener(OnFloatMenuItemClickListener mListener) {
        this.mListener = mListener;
    }
}