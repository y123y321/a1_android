package com.yuyin.live.live.adapter;

import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.yuyin.live.R;
import com.yuyin.live.live.bean.topic.HnRoomTopicModel;

import java.util.List;
import java.util.Random;

public class HnLiveRoomTopicItemAdapter extends BaseQuickAdapter<HnRoomTopicModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {

    private Integer bg[] = {
            R.drawable.bg_topic_blue,
            R.drawable.bg_topic_pink,
            R.drawable.bg_topic_yellow,
//            R.drawable.bg_topic_red,
//            R.drawable.bg_topic_gray,
            R.drawable.bg_topic_green,
            R.drawable.bg_topic_main_color,
    };
    private Random random;

    private OnTopicItemClickListener onTopicItemClickListener;

    public HnLiveRoomTopicItemAdapter(@Nullable List<HnRoomTopicModel.DBean.ListBean> data) {
        super(R.layout.adapter_item_live_room_topic, data);
        random = new Random();
    }

    @Override
    protected void convert(BaseViewHolder helper, HnRoomTopicModel.DBean.ListBean item) {
        try {
            RelativeLayout rlRoot = helper.getView(R.id.rlRoot);
            if(item.getBgRes()==-1){
                item.setBgRes(bg[random.nextInt(bg.length)]);
            }
            rlRoot.setBackground(ContextCompat.getDrawable(getContext(),item.getBgRes()));
            TextView tvContent = helper.getView(R.id.tvContent);
            tvContent.setMovementMethod(ScrollingMovementMethod.getInstance());
            tvContent.setText(item.getRoom_topic_content());
            tvContent.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (onTopicItemClickListener != null){
                        onTopicItemClickListener.onItemClick(helper.getAdapterPosition(),item);
                    }
                }
            });
            helper.setGone(R.id.ivSelect,!"Y".equals(item.getSelected()));
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public void setOnTopicItemClickListener(OnTopicItemClickListener onTopicItemClickListener) {
        this.onTopicItemClickListener = onTopicItemClickListener;
    }

    public interface OnTopicItemClickListener{
        void onItemClick(int adapterPosition, HnRoomTopicModel.DBean.ListBean item);
    }

}
