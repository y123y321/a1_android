package com.yuyin.live.live.adapter;

import android.graphics.drawable.Drawable;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

import android.widget.LinearLayout;
import android.widget.TextView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.fresco.FrescoExtKt;
import com.yuyin.live.R;
import com.yuyin.live.live.bean.topic.HnRoomTopicRebindModel;

import java.util.List;
import java.util.Random;

public class HnRoomTopicCardAdapter extends BaseQuickAdapter<HnRoomTopicRebindModel, BaseViewHolder> {

    private Integer bg[] = {
            R.drawable.bg_topic_blue_full,
            R.drawable.bg_topic_pink_full,
            R.drawable.bg_topic_yellow_full,
            R.drawable.bg_topic_red_full,
            R.drawable.bg_topic_gray_full,
            R.drawable.bg_topic_green_full,
            R.drawable.bg_topic_main_color_full,
    };
    private Random random = new Random();
    private boolean isHost;

    public HnRoomTopicCardAdapter(boolean isHost,@Nullable List<HnRoomTopicRebindModel> data) {
        super(R.layout.adapter_item_room_topic_card, data);
        this.isHost = isHost;
        addChildClickViewIds(R.id.tvCloseTopic,R.id.tvTopicNext);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnRoomTopicRebindModel item) {
        TextView tvTopicNext = helper.getView(R.id.tvTopicNext);
        if (isHost){
            helper.setGone(R.id.tvCloseTopic,false);
            Drawable drawable = getContext().getResources().getDrawable(R.drawable.icon_topic_next);
            if (drawable != null){
                drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
                tvTopicNext.setCompoundDrawables(null,drawable,null,null);
            }
        }else {
            helper.setGone(R.id.tvCloseTopic,true);
            tvTopicNext.setCompoundDrawables(null,null,null,null);
        }
        LinearLayout llRoot = helper.getView(R.id.llTopicCardRoot);
        llRoot.setBackground(ContextCompat.getDrawable(getContext(),R.drawable.bg_topic_blue_full));
        FrescoExtKt.setControllerDefUrlNoPlace(helper.getView(R.id.ivUserHeader),item.getHeaderUrl());
        helper.setText(R.id.tvTopicCategory,"#" + item.getCategoryName());
        helper.setText(R.id.tvTopicContent,item.getContent());
        helper.setText(R.id.tvTopicNext,item.getWaitNum()+"条待聊");
    }
}
