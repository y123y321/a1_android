package com.yuyin.live.ui.account.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.config.HnUrl;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.dialog.TxBaseDialogCallBack;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.tab.SegmentTabLayout;
import com.hn.library.tab.SlidingTabLayout;
import com.hn.library.tab.listener.OnTabSelectListener;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.view.edit.HnEditText;
import com.rance.chatui.util.ChatUiUtils;
import com.reslibrarytwo.bean.HnTabCateBean;
import com.reslibrarytwo.model.HnWithdrawServiceChargeModel;
import com.reslibrarytwo.model.WithdrawAccountModel;
import com.yeyinglove.cheng.extra.ui.withdraw.WithDrawChannelAdapter;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnAccountBiz;
import com.yuyin.live.ui.account.dailog.HnWithdrawErrorDialog;
import com.yuyin.live.ui.account.dailog.HnWithdrawHintDialog;
import com.yuyin.live.ui.account.dailog.HnWithdrawNoHintDialog;
import com.yuyin.live.ui.account.fragment.WithDrawAlipayFragment;
import com.yuyin.live.ui.account.fragment.WithDrawBankFragment;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;
import com.yuyin.live.ui.setting.activity.HnRealNameStateActivity;
import com.yuyin.live.ui.web.HnWebActivity;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;

/**
 */

public class HnWithDrawActivity extends BaseActivity implements BaseRequestStateListener {

    @BindView(R.id.mEtMoney)
    HnEditText mEtMoney;
    @BindView(R.id.mTvAllMoney)
    TextView mTvAllMoney;
    @BindView(R.id.mTvWithdrawNum)
    TextView mTvWithdrawNum;
    @BindView(R.id.mTvHintWithDraw)
    TextView mTvHintWithDraw;
    @BindView(R.id.mTvChangeAccount)
    TextView mTvChangeAccount;
    @BindView(R.id.mTvRule)
    TextView mTvRule;
    @BindView(R.id.mCbSelect)
    CheckBox mCbSelect;
    @BindView(R.id.mLlWithdraw)
    LinearLayout mLlWithdraw;
    @BindView(R.id.mViewPager)
    ViewPager mViewPager;
    @BindView(R.id.mSlidTab)
    SegmentTabLayout mSlidTab;
    @BindView(R.id.channelLayout)
    View channelLayout;
    @BindView(R.id.recyclerView)
    RecyclerView recyclerView;
    WithDrawChannelAdapter channelAdapter;
    private List<HnViewPagerBaseFragment> mFragments;
    private String mMoney, mType;
    private HnHashMap commitParams;
    private HnAccountBiz mAccountBiz;

    public static void luncher(Activity activity, String money, String type) {
        if (!HnUserControl.getInstance().isHavePhone()) {
            HnBindPhoneHintActivity.luncher(activity);
        } else if (!HnUserControl.getInstance().isCertificationPass()) {
            CommDialog.newInstance(activity).setClickListen(new CommDialog.TwoSelDialog() {
                        @Override
                        public void leftClick() {

                        }

                        @Override
                        public void rightClick() {
                            activity.startActivity(new Intent(activity, HnRealNameStateActivity.class));
                        }
                    })
                    .setContent(HnUiUtils.getString(R.string.withdraw_need_realname))
                    .setRightText(HnUiUtils.getString(R.string.go_to_realname))
                    .showDialog();
        } else {
//        } else if (HnUserControl.getInstance().isAnchor() || HnUserControl.getInstance().isUserHaveOrganization()) {
            activity.startActivity(new Intent(activity, HnWithDrawActivity.class).putExtra("money", money).putExtra("type", type));
//        } else {
//            HnToastUtils.showCenterToast((R.string.with_draw_role_hint));
        }

    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_withd_draw;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setTitle(R.string.with_draw);
        setShowBack(true);
        setShowSubTitle(true);
        mSubtitle.setText(R.string.withdraw_log);
        mSubtitle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openActivity(HnWithdrawLogActivity.class);
            }
        });
        mMoney = getIntent().getStringExtra("money");
        mType = getIntent().getStringExtra("type");
        mAccountBiz = new HnAccountBiz(this);
        mAccountBiz.setListener(this);

        mTvAllMoney.setText(mMoney + "元");
        mTvHintWithDraw.setText(String.format(HnUiUtils.getString(R.string.withdraw_money_low), HnAppConfigUtil.getmConfihBean().getWithdraw_min_money()));

        mFragments = new ArrayList<>();
        mFragments.add(new WithDrawBankFragment());
        mFragments.add(new WithDrawAlipayFragment());
        mViewPager.setAdapter(new PagerAdapter(getSupportFragmentManager(), mFragments));
        mViewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {

            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            }

            @Override
            public void onPageSelected(int position) {
                mSlidTab.setCurrentTab(position);
                if (position == 0) {
                    updateViewPagerHeight(((WithDrawBankFragment) mFragments.get(0)).calculateHeight());
                } else {
                    updateViewPagerHeight(((WithDrawAlipayFragment) mFragments.get(1)).calculateHeight());
                }
                setChannelDataImpl(position);
            }

            @Override
            public void onPageScrollStateChanged(int state) {
            }
        });
        mSlidTab.setTabData(new String[]{"银行卡","支付宝"}, new int[]{
                R.drawable.icon_withdraw_bank,R.drawable.icon_withdraw_alipay
        }, new int[]{
                R.drawable.icon_withdraw_bank_selected,R.drawable.icon_withdraw_alipay_selected
        });
        mSlidTab.setOnTabSelectListener(new OnTabSelectListener() {
            @Override
            public void onTabSelect(int position) {
                mViewPager.setCurrentItem(position);
            }

            @Override
            public void onTabReselect(int position) {
            }
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        channelAdapter = new WithDrawChannelAdapter();
        channelAdapter.setOnItemClickListener((adapter, view, position) -> {
            WithdrawAccountModel.WithdrawAccount item = (WithdrawAccountModel.WithdrawAccount) adapter.getItem(position);
            channelAdapter.setSelectedItem(item.getId());
            if (mViewPager.getCurrentItem() == 0) {
                selectedBankItem = item.getId();
            } else {
                selectedAlipayItem = item.getId();
            }
        });
        recyclerView.setAdapter(channelAdapter);

        mViewPager.post(() -> {
            if (mFragments != null && !mFragments.isEmpty() && mFragments.get(0) instanceof WithDrawBankFragment) {
                ((WithDrawBankFragment) mFragments.get(0)).forceFetchData();
            }
        });
    }

    public void updateViewPagerHeight(int height) {
        ViewGroup.LayoutParams layoutParams = mViewPager.getLayoutParams();
        layoutParams.height = height;
        mViewPager.setLayoutParams(layoutParams);
    }

    private List<WithdrawAccountModel.WithdrawAccount> bankWithdrawTypes;
    private List<WithdrawAccountModel.WithdrawAccount> alipayWithdrawTypes;
    private String selectedBankItem;
    private String selectedAlipayItem;

    public void setChannelData(String type, List<WithdrawAccountModel.WithdrawAccount> withdrawTypes) {
        if ("bank".equals(type)) {
            bankWithdrawTypes = withdrawTypes;
            if (mViewPager.getCurrentItem() == 0) {
                setChannelDataImpl(0);
            }
        } else if ("zfb".equals(type)) {
            alipayWithdrawTypes = withdrawTypes;
            if (mViewPager.getCurrentItem() == 1) {
                setChannelDataImpl(1);
            }
        }
    }

    private void setChannelDataImpl(int position) {
        List<WithdrawAccountModel.WithdrawAccount> withdrawTypes = position == 0
                ? bankWithdrawTypes : alipayWithdrawTypes;
        String selectedItem = position == 0 ? selectedBankItem : selectedAlipayItem;
        if (withdrawTypes == null || withdrawTypes.isEmpty()) {
            channelLayout.setVisibility(View.GONE);
            return;
        }
        channelLayout.setVisibility(View.VISIBLE);
        channelAdapter.setSelectedItem(selectedItem);
        channelAdapter.setList(withdrawTypes);
    }

    @Override
    public void getInitData() {
        ChatUiUtils.saveKeyboardHeight(this);
        mEtMoney.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {
                if (mLlWithdraw != null)
                    mLlWithdraw.setBackgroundResource(TextUtils.isEmpty(s) ? R.drawable.shape_f5_10 : R.drawable.shape_withdraw_input);

            }
        });
    }


    @OnClick({R.id.mTvRule, R.id.mTvAllWithdraw, R.id.mTvCommit, R.id.mTvChangeAccount})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvRule:
                HnWebActivity.luncher(this, "零工经济合作伙伴协议", HnUrl.RULE_WITHDRAW, HnWebActivity.Rule);
                break;
            case R.id.mTvChangeAccount:
                if (mViewPager.getCurrentItem() == 0) {
                    ((WithDrawBankFragment) mFragments.get(0)).setEditMode(true);
                } else {
                    ((WithDrawAlipayFragment) mFragments.get(1)).setEditMode(true);
                }
//                ViewGroup.LayoutParams lp = mViewPager.getLayoutParams();
//                lp.height = HnUtils.dip2px(this, 254);
                break;
            case R.id.mTvAllWithdraw:
                long aa = ((long) Double.parseDouble(mMoney)) - (((long) Double.parseDouble(mMoney)) % 10);
                mEtMoney.setText(aa + "");
                break;
            case R.id.mTvCommit:
                if (!mCbSelect.isChecked()) {
                    HnToastUtils.showToastShort("请同意并阅读提现条款");
                    return;
                }
                if (TextUtils.isEmpty(mMoney)) {
                    HnToastUtils.showToastShort("金额不足，快去邀请更多的好友吧~");
                    return;
                }
                if (TextUtils.isEmpty(mEtMoney.getText().toString())) {
                    HnToastUtils.showToastShort(HnUiUtils.getString(R.string.please_input_withdraw_invite_coin));
                    return;
                }
                if (Double.parseDouble(mEtMoney.getText().toString().trim()) <= 0) {
                    HnToastUtils.showToastShort(HnUiUtils.getString(R.string.with_draw_dayu_zreo));
                    return;
                }
                if (Double.parseDouble(mEtMoney.getText().toString().trim()) > Double.parseDouble(mMoney)) {
                    HnToastUtils.showToastShort(HnUiUtils.getString(R.string.the_amount_is_more_than_the_withdrawal_amount));
                    return;
                }
                if (Double.parseDouble(mEtMoney.getText().toString().trim()) < Double.parseDouble(HnAppConfigUtil.getmConfihBean().getWithdraw_min_money())) {
                    HnToastUtils.showToastShort(String.format(HnUiUtils.getString(R.string.the_amount_is_min_than_the_withdrawal_amount), HnAppConfigUtil.getmConfihBean().getWithdraw_min_money()));
                    return;
                }

                String channelId;
                if (mViewPager.getCurrentItem() == 0) {
                    if (bankWithdrawTypes != null && !bankWithdrawTypes.isEmpty() && selectedBankItem == null) {
                        HnToastUtils.showToastShort("请选择提现类型");
                        return;
                    }
                    channelId = selectedBankItem;
                    commitParams = ((WithDrawBankFragment) mFragments.get(0)).collectData();
                } else {
                    if (alipayWithdrawTypes != null && !alipayWithdrawTypes.isEmpty() && selectedAlipayItem == null) {
                        HnToastUtils.showToastShort("请选择提现类型");
                        return;
                    }
                    channelId = selectedAlipayItem;
                    commitParams = ((WithDrawAlipayFragment) mFragments.get(1)).collectData();
                }
                if (commitParams == null) return;
                final String id = channelId == null ? "0" : channelId;
                commitParams.put("withdraw_id", id);
                HnWithdrawErrorDialog.newInstance("请确认以上信息与实名认证相匹配、且信息无误", true).setCallBack(new TxBaseDialogCallBack() {
                    @Override
                    public void callBack(String type, String other, Object obj) {
                        mAccountBiz.getWithDrawServiceCharge(mEtMoney.getText().toString().trim(), mType, id,commitParams.get("account_category"));
                    }
                }).show(getSupportFragmentManager());
                break;
        }
    }

    @Override
    public void requesting() {
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mAccountBiz == null) return;
        done();
        if (mAccountBiz.WithdrawServiceCharge.equals(type)) {
            HnWithdrawServiceChargeModel model = (HnWithdrawServiceChargeModel) obj;
            try {
                if (Double.parseDouble(model.getD().getService_charge()) <= 0) {
                    withDrawConfirm();
                    return;
                }
                if (TextUtils.isEmpty(model.getD().getMonth_limit_notice())) {
                    //直接体现
                    HnWithdrawNoHintDialog
                            .newInstance(model.getD().getService_charge())
                            .setOnWithDrawListener(new HnWithdrawNoHintDialog.OnWithDrawListener() {
                                @Override
                                public void withDraw() {
                                    withDrawConfirm();
                                }
                            })
                            .show(getSupportFragmentManager(), "");
                } else {
                    HnWithdrawHintDialog
                            .newInstance(model.getD().getMonth_limit_notice(), model.getD().getService_charge())
                            .setOnWithDrawListener(new HnWithdrawHintDialog.OnWithDrawListener() {
                                @Override
                                public void withDraw() {
                                    withDrawConfirm();
                                }
                            })
                            .show(getSupportFragmentManager(), "");
                }
            } catch (Exception e) {
                withDrawConfirm();
            }
        } else if (mAccountBiz.Withdraw.equals(type)) {
            HnWithdrawServiceChargeModel model = (HnWithdrawServiceChargeModel) obj;
            if (model.getD() != null) {
                HnUserControl.getInstance().setUserCoin(model.getD().getUser_coin());
                HnUserControl.getInstance().setUserDot(model.getD().getUser_dot());
                HnUserControl.getInstance().setUserCash(model.getD().getUser_cash());
                setTipDialog("申请成功，请等待审核", HnTipDialog.Builder.ICON_TYPE_SUCCESS, new OnTipDismissListener() {
                    @Override
                    public void onTipDisMiss() {
                        if (isFinishing()) return;
                        finish();
                    }
                });
            }
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mAccountBiz == null) return;
        done();
        HnWithdrawErrorDialog.newInstance(msg, false).show(getSupportFragmentManager());
    }

    private void withDrawConfirm() {
        if (commitParams == null) return;
        commitParams.put("cash", mEtMoney.getText().toString().trim());
        commitParams.put("category", mType);
        mAccountBiz.withDraw(commitParams);
    }

    static class PagerAdapter extends FragmentPagerAdapter {

        private List<HnViewPagerBaseFragment> mFragments;

        public PagerAdapter(FragmentManager fm, List<HnViewPagerBaseFragment> mFragments) {
            super(fm);
            this.mFragments = mFragments;
        }

        @Override
        public int getCount() {
            return mFragments.size();
        }

        @Override
        public CharSequence getPageTitle(int position) {
            return String.valueOf(position);
        }

        @Override
        public Fragment getItem(int position) {
            return mFragments.get(position);
        }
    }
}
