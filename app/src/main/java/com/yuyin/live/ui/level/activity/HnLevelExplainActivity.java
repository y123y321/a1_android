package com.yuyin.live.ui.level.activity;

import android.graphics.Color;
import android.os.Bundle;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.utils.HnLevelUtil;
import com.hn.library.utils.HnUiUtils;
import com.reslibrarytwo.model.HnConfigModel;
import com.yuyin.live.R;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 */

public class HnLevelExplainActivity extends HnViewPagerBaseFragment {

    @BindView(R.id.mTvContent)
    TextView mTvContent;
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.tvTitle)
    TextView tvTitle;
    @BindView(R.id.ivTitle)
    ImageView ivTitle;
    private boolean mIsRich = true;
    private CommRecyclerAdapter mAdapter;
    private List<HnConfigModel.DBean.LevelConfigBean> mData = new ArrayList<>();

    public static HnLevelExplainActivity luncher(boolean isRich) {
        HnLevelExplainActivity fragment = new HnLevelExplainActivity();
        Bundle bundle = new Bundle();
        bundle.putBoolean("isRich",isRich);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_level_explain;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mIsRich = getArguments().getBoolean("isRich", true);
        if (mIsRich) {
            ivTitle.setImageDrawable(ContextCompat.getDrawable(mActivity,R.drawable.icon_level_rich_explan));
            tvTitle.setText("财富等级是什么？");
            mTvContent.setText(String.format(HnUiUtils.getString(R.string.rich_level_explain_content),HnAppConfigUtil.getCoinName()));
        } else {
            ivTitle.setImageDrawable(ContextCompat.getDrawable(mActivity,R.drawable.icon_level_charm_explan));
            tvTitle.setText("魅力等级是什么？");
            mTvContent.setText(R.string.charm_level_explain_content);
        }
        initAdapter();
        initData();
    }

    private void initData() {
        if (mData == null ||
                HnAppConfigUtil.getmConfihBean() == null ||
                HnAppConfigUtil.getmConfihBean().getCharm_level_config() == null ||
                HnAppConfigUtil.getmConfihBean().getRich_level_config() == null) {
            return;
        }
        mData.clear();
        if (mIsRich) {
            mData.addAll(HnAppConfigUtil.getmConfihBean().getRich_level_config());
            for (int i = 0; i < mData.size(); i++) {
                if (i < HnLevelUtil.LEVELRICHDATA.size())
                    mData.get(i).setImageRes(HnLevelUtil.LEVELRICHDATA.get(i));
                else
                    mData.get(i).setImageRes(HnLevelUtil.LEVELRICHDATA.get(HnLevelUtil.LEVELRICHDATA.size() - 1));
            }

        } else {
            mData.addAll(HnAppConfigUtil.getmConfihBean().getCharm_level_config());
            for (int i = 0; i < mData.size(); i++) {
                if (i < HnLevelUtil.LEVELCHARMDATA.size())
                    mData.get(i).setImageRes(HnLevelUtil.LEVELCHARMDATA.get(i));
                else
                    mData.get(i).setImageRes(HnLevelUtil.LEVELCHARMDATA.get(HnLevelUtil.LEVELCHARMDATA.size() - 1));
            }
        }
        if (mAdapter != null) {
            mAdapter.notifyDataSetChanged();
        }
    }

    @Override
    public void fetchData() {

    }


    private void initAdapter() {
        mAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mData.size()) return;
                ((ImageView) holder.getView(R.id.mIvLv)).setImageResource(mData.get(position).getImageRes());
                holder.setTextViewText(R.id.mTvExp, mData.get(position).getExp());
                if (mIsRich){
                    ((TextView)holder.getView(R.id.mTvExp)).setTextColor(Color.parseColor("#FF8F18"));
                }else {
                    ((TextView)holder.getView(R.id.mTvExp)).setTextColor(Color.parseColor("#FF71B4"));
                }
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_level_explain;
            }

            @Override
            public int getItemCount() {
                return mData.size();
            }
        };
        mRecycler.setLayoutManager(new GridLayoutManager(mActivity, 5){
            @Override
            public boolean canScrollVertically() {
                return false;
            }
        });
        mRecycler.setHasFixedSize(true);
        mRecycler.setAdapter(mAdapter);
    }

}
