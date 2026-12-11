package com.yuyin.live.ui.mall.adapter;

import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import android.text.TextUtils;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.recycler.HnMeaRecyclerView;
import com.reslibrarytwo.model.HnMallListModel;
import com.reslibrarytwo.model.HnMallPersonalityListModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.mall.fragment.HnPersonalityTireFragment;

import java.util.List;

public class HnMallPersonalityTireAdapter extends BaseQuickAdapter<HnMallPersonalityListModel.DBean.ListBean, BaseViewHolder> {
    private ItemAdapterClickListener mListener;
    private String mType;
    private String mClickId = "-1";

    public HnMallPersonalityTireAdapter(@Nullable List<HnMallPersonalityListModel.DBean.ListBean> data, String mType, ItemAdapterClickListener mListener) {
        super(R.layout.adapter_mall_personality_tire, data);
        this.mListener = mListener;
        this.mType = mType;
        addChildClickViewIds(R.id.mTvFrameMore);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnMallPersonalityListModel.DBean.ListBean item) {
        helper.setText(R.id.mTvTitle, item.getTitle_name());
        helper.setText(R.id.mTvHint, item.getSubtitle_name());
        if ("coin_list".equals(item.getCategory())) {
            helper.setGone(R.id.mTvFrameMore, false);
        } else {
            helper.setGone(R.id.mTvFrameMore, true);
        }
        if (TextUtils.isEmpty(item.getTitle_name())) {
            helper.setGone(R.id.mRlFrame, true);
        } else {
            helper.setGone(R.id.mRlFrame, false);
        }
        if (TextUtils.isEmpty(item.getSubtitle_name())) {
            helper.setGone(R.id.mTvHint, true);
        } else {
            helper.setGone(R.id.mTvHint, false);
        }

        HnMeaRecyclerView mRecyclerFrame = helper.getView(R.id.mRecyclerFrame);

        if (HnPersonalityTireFragment.PersonalityEntranceEffects.equals(mType)) {
            mRecyclerFrame.setLayoutManager(new HnLinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL,false));
            HnMallEnterRoomEffectAdapter  moreAdapter = new HnMallEnterRoomEffectAdapter(item.getItem(),false);
            mRecyclerFrame.setHasFixedSize(true);
            moreAdapter.setSelectItemNoNotify(mClickId);
            mRecyclerFrame.setAdapter(moreAdapter);
            moreAdapter.setOnItemClickListener((adapter, view, position) -> {
                if (position >= item.getItem().size()) return;
                mClickId = item.getItem().get(position).getOrnament_id();
                notifyDataSetChanged();
                if (mListener != null) mListener.buyItem(item.getItem().get(position));
            });
        } else {
            HnMallPersonalityTireMoreAdapter moreAdapter = new HnMallPersonalityTireMoreAdapter(item.getItem(), false);
            mRecyclerFrame.setHasFixedSize(true);
            mRecyclerFrame.setLayoutManager(new GridLayoutManager(getContext(), 3));
            moreAdapter.setSelectItemNoNotify(mClickId);
            mRecyclerFrame.setAdapter(moreAdapter);
            moreAdapter.setOnItemClickListener((adapter, view, position) -> {
                if (position >= item.getItem().size()) return;
                mClickId = item.getItem().get(position).getOrnament_id();
                notifyDataSetChanged();
                if (mListener != null) mListener.buyItem(item.getItem().get(position));
            });
        }
    }

    public interface ItemAdapterClickListener {
        void buyItem(HnMallListModel.DBean.ListBean bean);
    }
}
