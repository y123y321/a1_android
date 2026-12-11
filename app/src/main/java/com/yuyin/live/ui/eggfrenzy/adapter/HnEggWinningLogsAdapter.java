package com.yuyin.live.ui.eggfrenzy.adapter;

import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.utils.HnDateUtils;
import com.hn.library.recycler.HnMeaRecyclerView;
import com.reslibrarytwo.model.HnEggWinningsLogModel;
import com.yuyin.live.R;

import java.util.List;

/**
 */

public class HnEggWinningLogsAdapter extends BaseQuickAdapter<HnEggWinningsLogModel.DBean.ListBean, BaseViewHolder> {
    public HnEggWinningLogsAdapter(@Nullable List<HnEggWinningsLogModel.DBean.ListBean> data) {
        super(R.layout.adapter_egg_winning_logs, data);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnEggWinningsLogModel.DBean.ListBean item) {
        helper.setText(R.id.mTvTitle, "连扭" + item.getNumber() + "次抽中");
        helper.setText(R.id.mTvTime, HnDateUtils.dateFormat(item.getCreate_time(), "MM-dd HH:mm"));

        HnMeaRecyclerView mRecyclerItem = helper.getView(R.id.mRecyclerItem);
        mRecyclerItem.setHasFixedSize(true);
        mRecyclerItem.setLayoutManager(new GridLayoutManager(getContext(), 2));
        mRecyclerItem.setAdapter(new CommRecyclerAdapter() {
            @Override
            protected void onBindView(com.hn.library.base.adapter.BaseViewHolder holder, int position) {
                FrescoExtKt.setControllerOriginal(holder.getView(R.id.mIvImgItem), item.getGift_list().get(position).getGift_logo());
                if(item.getGift_list().get(position).getGift_name().length()>6){
                    item.getGift_list().get(position).setGift_name(
                            item.getGift_list().get(position).getGift_name().substring(0,5)+"...");
                }
                holder.setTextViewText(R.id.mTvNameAndNum, item.getGift_list().get(position).getGift_name() + " x" + item.getGift_list().get(position).getGift_number());
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_egg_winning_logs_item;
            }

            @Override
            public int getItemCount() {
                return item.getGift_list().size();
            }
        });

    }
}
