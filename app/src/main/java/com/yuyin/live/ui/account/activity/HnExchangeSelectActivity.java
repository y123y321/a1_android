package com.yuyin.live.ui.account.activity;

import android.os.Bundle;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.View;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrFrameLayout;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnAccountBiz;

import butterknife.BindView;

public class HnExchangeSelectActivity extends BaseActivity {
    @BindView(R.id.recyclerview)
    RecyclerView mRecycler;
    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;

    private CommRecyclerAdapter mAdapter;

    @Override
    public int getContentViewId() {
        return R.layout.common_layout;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setTitle(R.string.select_exchange);
        setShowBack(true);
        initListener();
    }

    private void initListener() {
        mRefresh.setMode(PtrFrameLayout.Mode.NONE);
        setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
        mRecycler.setBackgroundColor(ContextCompat.getColor(this,R.color.main_color));
        mRecycler.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        mAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
               /* switch (position){
                    case 0:
                        holder.setTextViewText(R.id.mTvTitle, HnAppConfigUtil.getCoinName()+"-"+HnAppConfigUtil.getDiamondName());
                        holder.setTextViewText(R.id.mTvHint,HnAppConfigUtil.getDiamondName()+"可用于陪玩下单");
                        holder.setSkinTextViewLeftDrawable(R.id.mTvHint,R.drawable.icon_mine_diamond);
                        break;

                    case 1:
                        holder.setTextViewText(R.id.mTvTitle, HnAppConfigUtil.getDiamondName()+"-"+HnAppConfigUtil.getCoinName());
                        holder.setTextViewText(R.id.mTvHint,HnAppConfigUtil.getCoinName()+"可用于礼物打赏");
                        holder.setSkinTextViewLeftDrawable(R.id.mTvHint,R.drawable.icon_coin_48);
                        break;
                    case 2:
                        holder.setTextViewText(R.id.mTvTitle, HnAppConfigUtil.getDotName()+"-"+HnAppConfigUtil.getCoinName());
                        holder.setTextViewText(R.id.mTvHint,HnAppConfigUtil.getCoinName()+"可用于礼物打赏");
                        holder.setSkinTextViewLeftDrawable(R.id.mTvHint,R.drawable.icon_coin_48);
                        break;
                    case 3:
                        holder.setTextViewText(R.id.mTvTitle, HnAppConfigUtil.getDotName()+"-"+HnAppConfigUtil.getDiamondName());
                        holder.setTextViewText(R.id.mTvHint,HnAppConfigUtil.getDiamondName()+"可用于陪玩下单");
                        holder.setSkinTextViewLeftDrawable(R.id.mTvHint,R.drawable.icon_mine_diamond);
                        break;
                }
*/
                switch (position){

                    case 0:
                        holder.setTextViewText(R.id.mTvTitle, HnAppConfigUtil.getDotName()+"-"+HnAppConfigUtil.getCoinName());
                        holder.setTextViewText(R.id.mTvHint,HnAppConfigUtil.getCoinName()+"可用于礼物打赏");
                        holder.setSkinTextViewLeftDrawable(R.id.mTvHint,R.drawable.icon_coin_48);
                        break;

                }


                holder.getView(R.id.mTvExchange).setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        /*switch (position){
                            case 0:
                                HnExchangeDiamondActivity.luncher(HnExchangeSelectActivity.this, HnAccountBiz.ACCOUNT_COIN_TECHNICIAN);
                                break;
                            case 1:
                                HnExchangeCoinActivity.luncher(HnExchangeSelectActivity.this, HnAccountBiz.ACCOUNT_TECHNICIAN);
                                break;
                            case 2:
                                HnExchangeCoinActivity.luncher(HnExchangeSelectActivity.this, HnAccountBiz.ACCOUNT_DOT);
                                break;
                            case 3:
                                HnExchangeDiamondActivity.luncher(HnExchangeSelectActivity.this, HnAccountBiz.ACCOUNT_DOT_TECHNICIAN);
                                break;
                        }*/

                        switch (position){
                            case 0:
                                HnExchangeCoinActivity.luncher(HnExchangeSelectActivity.this, HnAccountBiz.ACCOUNT_DOT);
                                break;
                        }

                    }
                });
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_exchange_select;
            }

            @Override
            public int getItemCount() {

                return 1;
            }
        };
        mRecycler.setHasFixedSize(true);
        mRecycler.setAdapter(mAdapter);

    }

    @Override
    public void getInitData() {

    }
}
