package com.yuyin.live.ui.account.dailog;

import android.app.Dialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;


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
import com.yuyin.live.ui.account.activity.HnExchangeLogActivity;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;
import com.yuyin.live.ui.account.adapter.HnExchangeCoinAdapter;
import com.yuyin.live.biz.HnAccountBiz;
import com.hn.library.ext.ExtKt;

import java.util.ArrayList;
import java.util.List;


public class HnExchangeCoinDialog extends DialogFragment implements BaseRequestStateListener {

    private BaseActivity mActivity;
    private TextView mTvEarning;
    private TextView mTvExchangeName;
    private TextView mTvHint;
    private TextView tvTitle;
    private TextView tvSubTitle;
    private RecyclerView mRecycler;
    private HnLoadingLayout mLoadLayout;

    private HnExchangeCoinAdapter mAdapter;
    private List<HnExchangeListModel.DBean.ListBean> mData = new ArrayList<>();
    private View mEmptyLayout;
    private HnAccountBiz mAccountBiz;
    private String mType;

    public static HnExchangeCoinDialog newInstance(String type) {
        HnExchangeCoinDialog dialog = new HnExchangeCoinDialog();
        Bundle bundle = new Bundle();
        bundle.putString("type",type);
        dialog.setArguments(bundle);
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        if (getArguments() != null){
            mType = getArguments().getString("type","");
        }else {
            dismissAllowingStateLoss();
        }

        View rootView = View.inflate(mActivity, R.layout.dialog_exchange_coin, null);
        initView(rootView);
        setLoadViewState(HnLoadingLayout.Loading, mLoadLayout);
        tvTitle.setText((HnAccountBiz.ACCOUNT_TECHNICIAN.equals(mType) ?
                HnAppConfigUtil.getDiamondName() : HnAppConfigUtil.getDotName())+ HnUiUtils.getString(R.string.exchange) + HnAppConfigUtil.getmConfihBean().getCoin_name());
        mTvExchangeName.setText(HnAppConfigUtil.getCoinName() + HnUiUtils.getString(R.string.exchange));
        mTvHint.setText(String.format(HnUiUtils.getString(R.string.can_exchange_money),
                HnAccountBiz.ACCOUNT_TECHNICIAN.equals(mType) ?
                        HnAppConfigUtil.getDiamondName() : HnAppConfigUtil.getDotName()));
        mAccountBiz = new HnAccountBiz(mActivity);
        mAccountBiz.setListener(this);
        initListener();
        initData();
        getData();
        return initDialog(rootView);
    }

    private void getData(){
        if (mAccountBiz != null){
            mAccountBiz.getExchangeList(mType);
        }
    }

    private void initData() {
        mLoadLayout.setOnReloadListener(v -> {
            getData();
        });
        mRecycler.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false));
        mAdapter = new HnExchangeCoinAdapter(mData, true,mType);
        mRecycler.setHasFixedSize(true);

        /**空数据*/
        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, (ViewGroup) mRecycler.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_data));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);

        mRecycler.setAdapter(mAdapter);


        mAdapter.setOnItemChildClickListener((adapter, view, position) -> {
            if (position >= mData.size()) return;
            if (view.getId() == R.id.mTvMoney) {
                if(HnUserControl.getInstance().isTouristUser()){
                    if (mActivity != null){
                        HnBindPhoneHintActivity.luncher(mActivity);
                    }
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

                CommDialog.newInstance(mActivity).setClickListen(new CommDialog.TwoSelDialog() {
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


    private void initListener() {
        if (tvSubTitle != null){
            ExtKt.onClick(tvSubTitle,1000,textView -> {
                HnExchangeLogActivity.luncher(mActivity,mType);
                return null;
            });
        }

    }

    @Override
    public void onResume() {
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

    private void initView(View rootView) {
        mTvEarning = rootView.findViewById(R.id.mTvEarning);
        mTvHint = rootView.findViewById(R.id.mTvHint);
        mTvExchangeName = rootView.findViewById(R.id.mTvExchangeName);
        mRecycler = rootView.findViewById(R.id.mRecycler);
        mLoadLayout = rootView.findViewById(R.id.mLoadLayout);
        tvTitle = rootView.findViewById(R.id.tvTitle);
        tvSubTitle = rootView.findViewById(R.id.tvSubTitle);
    }

    private Dialog initDialog(View view){
        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(true);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width = mActivity.getWindowManager().getDefaultDisplay().getWidth();
        params.height = (int) (ExtKt.screenHeight(mActivity) * 0.6);
        alertWindow.setAttributes(params);
        return dialog;
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "exchangeCoinDialog");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mActivity.isFinishing() || mAccountBiz == null) return;
        mActivity.done();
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
                mActivity.setTipDialog(HnUiUtils.getString(R.string.exchange_success), HnTipDialog.Builder.ICON_TYPE_SUCCESS, () -> { });
            }
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mActivity.isFinishing() || mAccountBiz == null) return;
        mActivity.done();
        if (mAccountBiz.ExchangeCoinList.equals(type)) {
            HnToastUtils.showCenterToast( msg);
            showEmptyView();
        } else {
            mActivity.setTipDialog(msg, HnTipDialog.Builder.ICON_TYPE_SUCCESS);
        }
    }

    public void setLoadViewState(int state, HnLoadingLayout mHnLoadingLayout) {
        try {
            if (mHnLoadingLayout == null) return;
            if (state != mHnLoadingLayout.getStatus()) {
                mHnLoadingLayout.setStatus(state);
            }
        } catch (Exception e) {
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
        if (mActivity != null){
            mActivity.setNetwork(mLoadLayout);
        }
    }
}
