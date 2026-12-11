package com.yuyin.live.ui.chat.adapter;

import com.hn.library.utils.HnColorfulNicknameUtil;

import android.graphics.Point;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;

import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.emoji.HnEmojiUtil;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.utils.DataTimeUtils;
import com.hn.library.utils.HnLevelUtil;
import com.hn.library.view.edit.HnSkinTextView;
import com.hn.library.view.floatmenu.FloatMenu;
import com.reslibrarytwo.model.HnMessageListDataModel;
import com.yuyin.live.R;

import java.util.List;

/**
 */

public class HnMessageStrangerAdapter extends BaseQuickAdapter<HnMessageListDataModel.DBean.UserDialogBean, BaseViewHolder> implements LoadMoreModule {


    private int mTouchX, mTouchY;
    private boolean isDialog = false;
    private OnFloatMenuItemClickListener mListener;

    public HnMessageStrangerAdapter(@Nullable List<HnMessageListDataModel.DBean.UserDialogBean> data) {
        super(R.layout.adapter_message_stranger_item, data);
        this.isDialog = false;
        addChildClickViewIds(R.id.mIvHead, R.id.mLlClick);

    }

    public HnMessageStrangerAdapter(@Nullable List<HnMessageListDataModel.DBean.UserDialogBean> data, boolean isDialog) {
        super(R.layout.adapter_message_stranger_item, data);
        this.isDialog = isDialog;
        addChildClickViewIds(R.id.mIvHead, R.id.mLlClick);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnMessageListDataModel.DBean.UserDialogBean item) {
        FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvHead), item.getUser_avatar());

        helper.setText(R.id.mTvName, HnColorfulNicknameUtil.buildNickname(item.getUser_nickname(), item.getUser_colorful_nickname()));
        if (item.getUserShowNew()) {
            HnLevelUtil.setNewUserIcon((HnSkinTextView) helper.getView(R.id.mTvName), item.getUser_agent_category());
        } else {
            ((HnSkinTextView) helper.getView(R.id.mTvName)).setLeftDrawable(0);
        }

        //内容
        try {
            HnEmojiUtil.handlerEmojiText(helper.getView(R.id.mTvMsg), item.getContent(), getContext(), false);
        } catch (Exception e) {
            helper.setText(R.id.mTvMsg, item.getContent());
        }
        //时间
        if ("-1".equals(item.getUpdate_time())) {
            helper.setVisible(R.id.mTvTime, false);
        } else if (!TextUtils.isEmpty(item.getUpdate_time())) {
            helper.setVisible(R.id.mTvTime, true);
            helper.setText(R.id.mTvTime, DataTimeUtils.timecha(item.getUpdate_time(), true));
        } else {
            helper.setVisible(R.id.mTvTime, true);
            helper.setText(R.id.mTvTime, DataTimeUtils.timecha(System.currentTimeMillis() / 1000 + "", true));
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
