package com.yuyin.live.ui.chat.adapter;

import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.utils.DateUtils;
import com.hn.library.utils.HnColorfulNicknameUtil;
import com.hn.library.view.spantext.QMUITouchableSpan;
import com.yuyin.live.R;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.chat.model.HnMostRichModel;
import com.yuyin.live.room.activity.HnRoomEnterActivity;

import java.util.List;

/**
 * 礼物头条最新榜
 */
public class HnRichNewAdapter extends BaseQuickAdapter<HnMostRichModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {

    public HnRichNewAdapter(@Nullable List<HnMostRichModel.DBean.ListBean> data) {
        super(R.layout.adapter_item_rich_new, data);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnMostRichModel.DBean.ListBean item) {
        ImageView ivRichBorder = helper.getView(R.id.ivRichBorder);
        switch (helper.getAdapterPosition()){
            case 0:
                ivRichBorder.setVisibility(View.VISIBLE);
                ivRichBorder.setImageDrawable(ContextCompat.getDrawable(getContext(),R.drawable.icon_rich_new_border_1));
                break;
            case 1:
                ivRichBorder.setVisibility(View.VISIBLE);
                ivRichBorder.setImageDrawable(ContextCompat.getDrawable(getContext(),R.drawable.icon_rich_new_border_2));
                break;
            case 2:
                ivRichBorder.setVisibility(View.VISIBLE);
                ivRichBorder.setImageDrawable(ContextCompat.getDrawable(getContext(),R.drawable.icon_rich_new_border_3));
                break;
            default:
                ivRichBorder.setVisibility(View.GONE);
                break;
        }


        helper.setText(R.id.tvSendTime,DateUtils.getStandardDate(Long.parseLong(item.getGift_top_msg_create_time())));
        FrescoExtKt.setControllerDefUrlNoPlace(helper.getView(R.id.fivHeaderFrom), item.getSend_user_avatar());
        FrescoExtKt.setControllerOriginal(helper.getView(R.id.fivGift), item.getGift_logo());
        FrescoExtKt.setControllerDefUrlNoPlace(helper.getView(R.id.fivHeaderTo), item.getGet_user_avatar());

        CharSequence richText = generateSp(item.getSend_user_nickname_end()
                        + "对" + item.getGet_user_nickname_end()
                        + item.getSend_gift_text()
                        + "，壕刷 "
                        + item.getGift_name()
                        + " x"
                        + item.getGift_number()
                ,item.getGift_name() + " x" + item.getGift_number(),item.getSend_user_nickname_end());
        richText = HnColorfulNicknameUtil.buildNicknameInText(richText, item.getSend_user_nickname_end(), null);
        richText = HnColorfulNicknameUtil.buildNicknameInText(richText, item.getGet_user_nickname_end(), null);
        helper.setText(R.id.qtvSendInfo, richText);

        helper.getView(R.id.tvEatWatermelon).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (TextUtils.isEmpty(item.getRoom_id())){
                    HnUserHomeActivity.luncher(getContext(),item.getSend_user_id());
                }else {
                    HnRoomEnterActivity.luncher(getContext(), item.getRoom_id(), false, "", "");
                }
            }
        });
        helper.getView(R.id.fivHeaderFrom).setOnClickListener(v -> HnUserHomeActivity.luncher(getContext(),item.getSend_user_id()));
        helper.getView(R.id.fivHeaderTo).setOnClickListener(v -> HnUserHomeActivity.luncher(getContext(),item.getGet_user_id()));
    }

    private SpannableString generateSp(String text,String pinkText,String firstName) {
        if (firstName == null){
            firstName = " ";
        }
        SpannableString sp = new SpannableString(text);
        sp.setSpan(new QMUITouchableSpan(ContextCompat.getColor(getContext(), R.color.room_tip_friend),
                ContextCompat.getColor(getContext(), R.color.room_tip_friend),
                0x00000000, 0x00000000) {
            @Override
            public void onSpanClick(View widget) { }
        }, text.indexOf(pinkText),text.indexOf(pinkText)+pinkText.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);

        sp.setSpan(new QMUITouchableSpan(ContextCompat.getColor(getContext(), R.color.room_tip_friend),
                ContextCompat.getColor(getContext(), R.color.room_tip_friend),
                0x00000000, 0x00000000) {
            @Override
            public void onSpanClick(View widget) { }
        }, firstName.length(),firstName.length()+1, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);

        return sp;
    }
}
