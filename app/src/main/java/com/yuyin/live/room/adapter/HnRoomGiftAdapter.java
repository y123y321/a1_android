package com.yuyin.live.room.adapter;

import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

import android.content.Context;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.utils.DataTimeUtils;
import com.hn.library.utils.HnColorfulNicknameUtil;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.view.spantext.QMUITouchableSpan;
import com.reslibrarytwo.model.HnRoomGiftListModel;
import com.yuyin.live.R;

import java.util.List;

/**
 */

public class HnRoomGiftAdapter extends BaseQuickAdapter<HnRoomGiftListModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {
    public HnRoomGiftAdapter(@Nullable List<HnRoomGiftListModel.DBean.ListBean> data) {
        super(R.layout.adapter_room_gift, data);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnRoomGiftListModel.DBean.ListBean item) {
        FrescoExtKt.setControllerOriginal(helper.getView(R.id.mIvImg), item.getGift_logo());
        helper.setText(R.id.mTvSendNum, item.getGift_total_coin() + "");
        CharSequence giftText = generateSp(
                        getContext(),
                        item.getSend_user_nickname()+" 送给 "+item.getGet_user_nickname(),
                        item.getSend_user_nickname(),
                        item.getGet_user_nickname()
                );
        giftText = HnColorfulNicknameUtil.buildNicknameInText(giftText, item.getSend_user_nickname(), null);
        giftText = HnColorfulNicknameUtil.buildNicknameInText(giftText, item.getGet_user_nickname(), null);
        helper.setText(R.id.mTvSendName, giftText);

        helper.setText(R.id.mTvIncomeName, item.getGift_name());
        helper.setText(R.id.mTvIncomeNum, "x"+item.getGift_number());

        //时间
        if (!TextUtils.isEmpty(item.getCreate_time())) {
            helper.setText(R.id.mTvTime, DataTimeUtils.timecha(item.getCreate_time()));
        } else {
            helper.setText(R.id.mTvTime, DataTimeUtils.timecha(System.currentTimeMillis() / 1000 + ""));
        }

    }

    private SpannableString generateSp(Context mContext, String text, String user,String user2) {
        SpannableString sp = new SpannableString(text);
        if (mContext == null) return sp;
        sp.setSpan(new QMUITouchableSpan(ContextCompat.getColor(mContext, R.color.comm_text_color_main),
                ContextCompat.getColor(mContext, R.color.comm_text_color_main),
                0x00000000, 0x00000000) {
            @Override
            public void onSpanClick(View widget) { }
        }, 0,user.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);

        sp.setSpan(new QMUITouchableSpan(ContextCompat.getColor(mContext, R.color.comm_text_color_main),
                ContextCompat.getColor(mContext, R.color.comm_text_color_main),
                0x00000000, 0x00000000) {
            @Override
            public void onSpanClick(View widget) { }
        }, text.length() - user2.length(),text.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);

        return sp;
    }
}
