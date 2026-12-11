package com.yuyin.live.ui.account.activity;

import static android.view.View.VISIBLE;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.okgocallback.Convert;
import com.hn.library.recycler.HnGridLayoutManager;
import com.hn.library.recycler.HnMeaRecyclerView;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.view.edit.HnEditText;
import com.reslibrarytwo.model.HnExchangeListModel;
import com.reslibrarytwo.model.HnLoginModel;
import com.reslibrarytwo.model.HnWithdrawServiceChargeModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;
import com.yuyin.live.ui.account.adapter.HnMyDotExchangeAdapter;
import com.yuyin.live.biz.HnAccountBiz;
import com.yuyin.live.ui.web.HnWebActivity;

import java.util.ArrayList;

import butterknife.BindView;
import butterknife.OnClick;

/**
 * 兑换金币
 */

public class HnMyDotActivity extends BaseActivity implements BaseRequestStateListener {


    @BindView(R.id.mViewTop)
    View mViewTop;
    @BindView(R.id.mTvTitleName)
    AppCompatTextView mTvTitleName;
    @BindView(R.id.mTvDotName)
    TextView mTvDotName;
    @BindView(R.id.mTvEarning)
    TextView mTvEarning;
    @BindView(R.id.mTvWithdraw)
    TextView mTvWithdraw;

    @BindView(R.id.mTvSend)
    TextView mTvSend;
    @BindView(R.id.mTvExchangeName)
    TextView mTvExchangeName;
    @BindView(R.id.mTvExchangeLog)
    TextView mTvExchangeLog;
    @BindView(R.id.mRecycler)
    HnMeaRecyclerView mRecycler;
    @BindView(R.id.mTvExchangeCus)
    TextView mTvExchangeCus;
    @BindView(R.id.mEtCusCoin)
    HnEditText mEtCusCoin;
    @BindView(R.id.mTvExchange)
    TextView mTvExchange;
    private HnMyDotExchangeAdapter mAdapter;
    private HnAccountBiz mAccountBiz;
    private String mType;
    private long mCusExchangeDot = 0;
    private String mCusComboId;
    private int mCusComboCoin=100;
    private String mBonusCategory = "[]";
    private String mOrganizationRole;

    public static void luncher(Activity activity, String type) {
        activity.startActivity(new Intent(activity, HnMyDotActivity.class).putExtra("type", type));
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_my_dot;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {

        mType = getIntent().getStringExtra("type");
        if (TextUtils.isEmpty(mType)) mType = HnAccountBiz.ACCOUNT_DOT;
        setImmersionStatue();
        setShowTitleBar(false);
        setContentLayoutColor(R.color.main_color);

        mTvTitleName.setText(String.format(getString(R.string.mine_my_coin), HnAppConfigUtil.getDotName()));
        mTvDotName.setText(String.format(getString(R.string.mine_now_coin), HnAppConfigUtil.getDotName()));
        mTvExchangeName.setText(String.format(getString(R.string.other_exchange_other), HnAppConfigUtil.getDotName(), HnAppConfigUtil.getCoinName()));
        mTvExchangeCus.setText(String.format(getString(R.string.cus_exchange_other), HnAppConfigUtil.getDotName()));

        mAccountBiz = new HnAccountBiz(this);
        mAccountBiz.setListener(this);
        if (HnUserControl.getInstance().isAnchor() || HnUserControl.getInstance().isUserHaveOrganization()) {
            mTvWithdraw.setVisibility(VISIBLE);
        } else {
            mTvWithdraw.setVisibility(View.INVISIBLE);
        }
        initListener();
    }


    private void initListener() {

        mRecycler.setLayoutManager(new HnGridLayoutManager(this, 3));
        mAdapter = new HnMyDotExchangeAdapter(new ArrayList<>());
        mRecycler.setHasFixedSize(true);

        mRecycler.setAdapter(mAdapter);


        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (position >= mAdapter.getDefItemCount()) return;

                mAdapter.setSelectId(mAdapter.getItem(position).getCombo_id());
                mAdapter.setSelectCoin(mAdapter.getItem(position).getConsume());
                mEtCusCoin.setText("");
                mTvExchange.setText(String.format(getString(R.string.exchange_now_num_money), mAdapter.getItem(position).getCoin(), HnAppConfigUtil.getCoinName()));

                mAdapter.notifyDataSetChanged();
            }
        });

        mEtCusCoin.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (TextUtils.isEmpty(s)) {
                    mCusExchangeDot = 0;
                    return;
                }
                if (!TextUtils.isEmpty(s) && mAdapter != null && mAdapter.haveSelect()) {
                    mAdapter.clearSelect();
                    mAdapter.notifyDataSetChanged();
                }
                mCusExchangeDot = Long.parseLong(s.toString());
                mTvExchange.setText(String.format(
                        getString(R.string.exchange_now_num_money),
                        String.valueOf(mCusExchangeDot * mCusComboCoin),
                        HnAppConfigUtil.getCoinName()
                ));
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });

    }

    @Override
    protected void onResume() {
        super.onResume();
        setTvEarning();
    }

    private void setTvEarning() {

        HnUserControl.getInstance().getProfile(new HnUserControl.OnUserInfoListener() {
            @Override
            public void onSuccess(String uid, HnLoginModel model, String response) {
                if (isFinishing()) return;
                if (mTvEarning != null) {
                    mTvEarning.setText(HnUserControl.getInstance().getUserDot());
                }
            }

            @Override
            public void onError(int errCode, String msg) {

            }
        });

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
            if (model != null && model.getD() != null ) {
                if(model.getD().getList() != null) {
                    mAdapter.setList(model.getD().getList());
                }
                if(model.getD().getCustom_exchange_combo() != null&&!TextUtils.isEmpty(model.getD().getCustom_exchange_combo().getCombo_id())) {
                    mCusComboId=model.getD().getCustom_exchange_combo().getCombo_id();
                    mCusComboCoin=Integer.parseInt(model.getD().getCustom_exchange_combo().getCoin());
                    mEtCusCoin.setHint(String.format(getString(R.string.exchange_hit_1_1s_100_1s), HnAppConfigUtil.getDotName(),model.getD().getCustom_exchange_combo().getCoin(),HnAppConfigUtil.getCoinName()));
                }
                mBonusCategory = model.getD().getBonus_category() == null ? "[]" : Convert.toJson(model.getD().getBonus_category());
                mOrganizationRole = model.getD().getOrganization_role_name();
                if(model.getD().isAllow_send_dot()){
                    mTvSend.setVisibility(View.VISIBLE);
                }else {
                    mTvSend.setVisibility(View.GONE);
                }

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
            HnToastUtils.showCenterToast(msg);
        } else {
            if (HnServiceErrorUtil.USER_COIN_NOT_ENOUGH == code) {
                toRecharge(msg);
            } else {
                HnToastUtils.showBottomToast(msg);
            }
        }
    }
    private void toRecharge(String msg) {
        CommDialog.newInstance(this).setClickListen(new CommDialog.TwoSelDialog() {
                    @Override
                    public void leftClick() {

                    }

                    @Override
                    public void rightClick() {
                        startActivity(new Intent(HnMyDotActivity.this, HnRechargeCoinActivity.class));
                    }
                }).setCanceledOnOutside(false)
                .setContent(HnServiceErrorUtil.getUserCoinNotEnoughDialogContent(
                        HnServiceErrorUtil.USER_COIN_NOT_ENOUGH,
                        msg,
                        String.format(HnUiUtils.getString(R.string.user_coin_not_send_gift_to_recharge), HnAppConfigUtil.getmConfihBean().getCoin_name())))
                .setRightText(HnUiUtils.getString(R.string.go_to_recharge)).showDialog();
    }

    @OnClick({R.id.mIvFinish, R.id.mTvDetail, R.id.mTvWithdraw, R.id.mTvExchangeLog, R.id.mTvAllWithdraw, R.id.mTvExchange, R.id.mTvSend})
    public void onBindClick(View view) {
        switch (view.getId()) {
            case R.id.mIvFinish:
                finish();
                break;
            case R.id.mTvDetail:
                openActivity(HnMyDotLogActivity.class);
                break;
            case R.id.mTvWithdraw:
//                if (HnUserControl.getInstance().isAnchor() || HnUserControl.getInstance().isUserHaveOrganization()) {
                    HnWithDrawActivity.luncher(this, HnUserControl.getInstance().getUserDot(), HnAccountBiz.ACCOUNT_DOT);

//                }
                break;
            case R.id.mTvExchangeLog:
                HnExchangeLogActivity.luncher(this, mType);
                break;
            case R.id.mTvAllWithdraw:
                if (mEtCusCoin != null) {
                    mEtCusCoin.setText(getCurrentDotInteger());
                    mEtCusCoin.setSelection(mEtCusCoin.getText().length());
                }
                break;
            case R.id.mTvSend:
                HnDotSendActivity.luncher(this, mBonusCategory, mOrganizationRole);
                break;
            case R.id.mTvExchange:
                if (HnUserControl.getInstance().isTouristUser()) {
                    HnBindPhoneHintActivity.luncher(HnMyDotActivity.this);
                    return;
                }

                if (mAdapter.haveSelect()) {
                    if (!checkEnough(mAdapter.getSelectCoin())) return;
                    CommDialog.newInstance(HnMyDotActivity.this).setClickListen(new CommDialog.TwoSelDialog() {
                        @Override
                        public void leftClick() {

                        }

                        @Override
                        public void rightClick() {
                            mAccountBiz.exchangeCoin(mAdapter.getSelectId(),-1);
                        }
                    }).setContent("是否确定" + mTvExchange.getText()).showDialog();
                    return;
                }
                if(TextUtils.isEmpty(mCusComboId)){
                    HnToastUtils.showCenterToast("当前不支持自定义兑换");
                    return;
                }
                if (!TextUtils.isEmpty(mEtCusCoin.getText())) {
                    try {
                        mCusExchangeDot = Long.parseLong(mEtCusCoin.getText().toString());
                    } catch (Exception e) {
                        mCusExchangeDot = 0;
                    }
                }
                if (mCusExchangeDot > 0) {
                    if (!checkEnough(String.valueOf(mCusExchangeDot))) return;
                    if(mCusExchangeDot<10){
                        HnToastUtils.showCenterToast("最少需兑换10"+HnAppConfigUtil.getDotName());
                        return;
                    }

                    mTvExchange.setText(String.format(getString(R.string.exchange_now_num_money), String.valueOf(mCusExchangeDot*mCusComboCoin), HnAppConfigUtil.getCoinName()));
                    CommDialog.newInstance(HnMyDotActivity.this).setClickListen(new CommDialog.TwoSelDialog() {
                        @Override
                        public void leftClick() {

                        }

                        @Override
                        public void rightClick() {
                            mAccountBiz.exchangeCoin(mCusComboId,mCusExchangeDot);
                        }
                    }).setContent("是否确定" + mTvExchange.getText()).showDialog();
                    return;
                }

                HnToastUtils.showCenterToast(String.format(getString(R.string.to_exchaneg_coin_hint), HnAppConfigUtil.getDotName()));
                break;
        }
    }

    private String getCurrentDotInteger() {
        if (HnAccountBiz.ACCOUNT_TECHNICIAN.equals(mType)) {
            return HnUtils.setNoPointAndUnit(HnUserControl.getInstance().getUserDiamond());
        } else if (HnAccountBiz.ACCOUNT_DOT.equals(mType)) {
            return HnUtils.setNoPointAndUnit(HnUserControl.getInstance().getUserDot());
        } else {
            return HnUtils.setNoPointAndUnit(HnUserControl.getInstance().getUserCash());
        }
    }

    private boolean checkEnough(String consume) {
        if (HnAccountBiz.ACCOUNT_TECHNICIAN.equals(mType)) {
            if (Double.parseDouble(consume) > Double.parseDouble(HnUserControl.getInstance().getUserDiamond())) {
                HnToastUtils.showCenterToast(HnAppConfigUtil.getDiamondName() + "不足");
                return false;
            }
        } else if (HnAccountBiz.ACCOUNT_DOT.equals(mType)) {
            if (TextUtils.isEmpty(HnUserControl.getInstance().getUserDot())
                    || (Double.parseDouble(consume) > Double.parseDouble(HnUserControl.getInstance().getUserDot()))) {
                HnToastUtils.showCenterToast(
                        String.format(getString(R.string.exchange_not_enough_to_get_gift), HnAppConfigUtil.getDotName()));
                return false;
            }
        } else {
            if (TextUtils.isEmpty(HnUserControl.getInstance().getUserCash()) || Double.parseDouble(consume) > Double.parseDouble(HnUserControl.getInstance().getUserCash())) {
                HnToastUtils.showCenterToast(
                        String.format(getString(R.string.exchange_not_enough_to_invite), getString(R.string.seo_earning)));
                return false;
            }
        }
        return true;
    }
}
