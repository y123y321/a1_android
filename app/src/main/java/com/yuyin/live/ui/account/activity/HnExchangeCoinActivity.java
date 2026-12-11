package com.yuyin.live.ui.account.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;


import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.reslibrarytwo.model.HnExchangeListModel;
import com.reslibrarytwo.model.HnWithdrawServiceChargeModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;
import com.yuyin.live.ui.account.adapter.HnExchangeCoinAdapter;
import com.yuyin.live.biz.HnAccountBiz;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 * 兑换金币
 */

public class HnExchangeCoinActivity extends BaseActivity implements BaseRequestStateListener {
    @BindView(R.id.mTvEarning)
    TextView mTvEarning;
    @BindView(R.id.mTvExchangeName)
    TextView mTvExchangeName;
    @BindView(R.id.mTvHint)
    TextView mTvHint;
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mLoadLayout)
    HnLoadingLayout mLoadLayout;

    private HnExchangeCoinAdapter mAdapter;
    private List<HnExchangeListModel.DBean.ListBean> mData = new ArrayList<>();
    private View mEmptyLayout;
    private HnAccountBiz mAccountBiz;
    private String mType;

    public static void luncher(Activity activity, String type) {
        activity.startActivity(new Intent(activity, HnExchangeCoinActivity.class).putExtra("type", type));
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_exchange_coin;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        mType = getIntent().getStringExtra("type");
        setTitle(( HnAccountBiz.ACCOUNT_TECHNICIAN.equals(mType) ?
                HnAppConfigUtil.getDiamondName() : HnAppConfigUtil.getDotName())+HnUiUtils.getString(R.string.exchange) + HnAppConfigUtil.getmConfihBean().getCoin_name());

        mTvExchangeName.setText(HnAppConfigUtil.getCoinName() + HnUiUtils.getString(R.string.exchange));
        mTvHint.setText(String.format(HnUiUtils.getString(R.string.can_exchange_money),
                HnAccountBiz.ACCOUNT_TECHNICIAN.equals(mType) ?
                        HnAppConfigUtil.getDiamondName() : HnAppConfigUtil.getDotName()));


        setShowBack(true);
        setShowSubTitle(true);
        mAccountBiz = new HnAccountBiz(this);
        mAccountBiz.setListener(this);
        mSubtitle.setText(R.string.exchange_log);
        mSubtitle.setOnClickListener(view -> {
            HnExchangeLogActivity.luncher(HnExchangeCoinActivity.this,mType);
        });
        initListener();
    }


    private void initListener() {
        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        mLoadLayout.setOnReloadListener(v -> {
            getInitData();
        });
        mRecycler.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        mAdapter = new HnExchangeCoinAdapter(mData, true,mType);
        mRecycler.setHasFixedSize(true);

        /**空数据*/
        mEmptyLayout = LayoutInflater.from(this).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_data));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);

        mRecycler.setAdapter(mAdapter);


        mAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            if (position >= mData.size()) return;
            if (view.getId() == R.id.mTvMoney) {
                if(HnUserControl.getInstance().isTouristUser()){
                    HnBindPhoneHintActivity.luncher(HnExchangeCoinActivity.this);
                    return;
                }
                if (HnAccountBiz.ACCOUNT_TECHNICIAN.equals(mType)) {
                    if (Double.parseDouble(mData.get(position).getConsume()) > Double.parseDouble(HnUserControl.getInstance().getUserDiamond())) {
                        HnToastUtils.showToastShort(HnAppConfigUtil.getDiamondName() + "不足");
                        return;
                    }
                } else if (HnAccountBiz.ACCOUNT_DOT.equals(mType)) {
                    if (TextUtils.isEmpty(HnUserControl.getInstance().getUserDot())
                            || (Double.parseDouble(mData.get(position).getConsume()) > Double.parseDouble(HnUserControl.getInstance().getUserDot()))) {
                        HnToastUtils.showToastShort(
                                String.format(HnUiUtils.getString(R.string.exchange_not_enough_to_get_gift), HnUiUtils.getString(R.string.gift_earning)));
                        return;
                    }
                } else {
                    if (TextUtils.isEmpty(HnUserControl.getInstance().getUserCash()) || Double.parseDouble(mData.get(position).getConsume()) > Double.parseDouble(HnUserControl.getInstance().getUserCash())) {
                        HnToastUtils.showToastShort(
                                String.format(HnUiUtils.getString(R.string.exchange_not_enough_to_invite), HnUiUtils.getString(R.string.seo_earning)));
                        return;
                    }
                }

                CommDialog.newInstance(HnExchangeCoinActivity.this).setClickListen(new CommDialog.TwoSelDialog() {
                    @Override
                    public void leftClick() {

                    }

                    @Override
                    public void rightClick() {
                        mAccountBiz.exchangeCoin(mData.get(position).getCombo_id(),-1);
                    }
                })
                        .setContent("是否确定兑换" + mData.get(position).getCoin() + HnAppConfigUtil.getmConfihBean().getCoin_name())
                        .showDialog();

            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        setTvEarning();
    }

    private void setTvEarning() {
        if (mTvEarning != null) {
            if (HnAccountBiz.ACCOUNT_TECHNICIAN.equals(mType)) {
                mTvEarning.setText(HnUtils.setTwoPoint(HnUserControl.getInstance().getUserDiamond()));
            } else if (HnAccountBiz.ACCOUNT_DOT.equals(mType)) {
                mTvEarning.setText(HnUtils.setTwoPoint(HnUserControl.getInstance().getUserDot()));
            } else {
                mTvEarning.setText(HnUtils.setTwoPoint(HnUserControl.getInstance().getUserCash()));
            }

        }
    }

    @Override
    public void getInitData() {

        mAccountBiz.getExchangeList(mType);

    }

    @Override
    public void requesting() {
        showDoing("", null);
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mAccountBiz == null || isFinishing()) return;
        done();
        if (mAccountBiz.ExchangeCoinList.equals(type)) {
            HnExchangeListModel model = (HnExchangeListModel) obj;
            if (model == null || model.getD() == null || model.getD().getList() == null) {
                showEmptyView();
            } else {
                mData.addAll(model.getD().getList());
                mAdapter.notifyDataSetChanged();
                showEmptyView();
            }
        } else if (mAccountBiz.ExchangeCoinAdd.equals(type)) {
            HnWithdrawServiceChargeModel model = (HnWithdrawServiceChargeModel) obj;
            if (model.getD() != null) {
                HnUserControl.getInstance().setUserCoin(model.getD().getUser_coin());
                HnUserControl.getInstance().setUserDot(model.getD().getUser_dot());
                HnUserControl.getInstance().setUserCash(model.getD().getUser_cash());
                HnUserControl.getInstance().setUserDiamond(model.getD().getUser_technician_coin());
                setTvEarning();
                setTipDialog(HnUiUtils.getString(R.string.exchange_success), HnTipDialog.Builder.ICON_TYPE_SUCCESS, new OnTipDismissListener() {
                    @Override
                    public void onTipDisMiss() {

                    }
                });
            }
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mAccountBiz == null || isFinishing()) return;
        done();
        if (mAccountBiz.ExchangeCoinList.equals(type)) {
            HnToastUtils.showCenterToast( msg);
            showEmptyView();
        } else {
            setTipDialog(msg, HnTipDialog.Builder.ICON_TYPE_SUCCESS);
        }
    }

    /**
     * 没有直播列表数据时调用
     */
    public synchronized void showEmptyView() {
        setLoadViewState(HnLoadingLayout.Success, mLoadLayout);
        if (mData == null || mData.size() < 1) {
            if (mAdapter != null && mEmptyLayout != null) {
                if ((ViewGroup) (mEmptyLayout.getParent()) != null)
                    ((ViewGroup) (mEmptyLayout.getParent())).removeView(mEmptyLayout);
                mAdapter.setEmptyView(mEmptyLayout);
            }
        }
        setNetwork(mLoadLayout);

    }

}
