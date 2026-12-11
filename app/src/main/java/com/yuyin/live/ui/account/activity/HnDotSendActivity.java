package com.yuyin.live.ui.account.activity;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.ScrollView;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.okgocallback.Convert;
import com.hn.library.utils.HnColorfulNicknameUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUtils;
import com.reslibrarytwo.model.HnExchangeCheckAnchorModel;
import com.reslibrarytwo.model.HnExchangeListModel;
import com.reslibrarytwo.model.HnExchangeSendDotModel;
import com.reslibrarytwo.model.HnLoginModel;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnAccountBiz;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;
import com.google.gson.reflect.TypeToken;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;

/**
 * 金币分发
 */
public class HnDotSendActivity extends BaseActivity implements BaseRequestStateListener {

    private static final String EXTRA_BONUS_CATEGORY = "bonus_category";
    private static final String EXTRA_ORGANIZATION_ROLE = "organization_role";
    private static final long CONFIRM_SEND_CLICK_INTERVAL = 3000L;

    @BindView(R.id.mViewTop)
    View mViewTop;
    @BindView(R.id.mTvAvailableDot)
    TextView mTvAvailableDot;
    @BindView(R.id.mEtAnchorId)
    EditText mEtAnchorId;
    @BindView(R.id.mEtSendDot)
    EditText mEtSendDot;
    @BindView(R.id.mLlSendType)
    View mLlSendType;
    @BindView(R.id.mTvSendType)
    TextView mTvSendType;

    @BindView(R.id.mTvManagerTag)
    TextView mTvManagerTag;

    @BindView(R.id.mTvAnchorIdError)
    TextView mTvAnchorIdError;

    @BindView(R.id.lnDesc)
    LinearLayout lnDesc;
    @BindView(R.id.tvName)
    TextView tvName;
    @BindView(R.id.tvDesc)
    TextView tvDesc;
    @BindView(R.id.ivAvater)
    FrescoImageView ivAvater;

    private HnAccountBiz mAccountBiz;
    private String mBonusCategory = "[]";
    private String mOrganizationRole;
    private String mSelectedBonusCategoryId;
    private List<HnExchangeListModel.DBean.ListBounsBean> mBonusCategoryList = new ArrayList<>();
    private String mCheckedAnchorId;
    private String mCheckingAnchorId;
    private boolean mPendingConfirmAfterCheck;
    private PopupWindow mSendTypePop;
    private long mLastConfirmSendClickTime;

    public static void luncher(Activity activity) {
        luncher(activity, "[]", "");
    }

    public static void luncher(Activity activity, String bonusCategory, String organizationRole) {
        Intent intent = new Intent(activity, HnDotSendActivity.class);
        intent.putExtra(EXTRA_BONUS_CATEGORY, bonusCategory);
        intent.putExtra(EXTRA_ORGANIZATION_ROLE, organizationRole);
        activity.startActivity(intent);
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_dot_send;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        addLinearStatusBar(mViewTop);
        setImmersionStatue();
        setShowTitleBar(false);
        setContentLayoutColor(R.color.main_color);
        readIntentData();
        setAvailableDot();
//        setDefaultSendType();

        mAccountBiz = new HnAccountBiz(this);
        mAccountBiz.setListener(this);
        initAnchorCheck();
    }

    @Override
    public void getInitData() {


    }

    private void readIntentData() {
        mBonusCategory = getIntent().getStringExtra(EXTRA_BONUS_CATEGORY);
        mOrganizationRole = getIntent().getStringExtra(EXTRA_ORGANIZATION_ROLE);
        mTvManagerTag.setText(mOrganizationRole);
        if (TextUtils.isEmpty(mBonusCategory)) {
            mBonusCategory = "[]";
        }
        try {
            List<HnExchangeListModel.DBean.ListBounsBean> list = Convert.fromJson(mBonusCategory,
                    new TypeToken<ArrayList<HnExchangeListModel.DBean.ListBounsBean>>() {
                    }.getType());
            if (list != null) {
                mBonusCategoryList.clear();
                mBonusCategoryList.addAll(list);
            }
        } catch (Exception e) {
            mBonusCategoryList.clear();
        }
    }

    private void initAnchorCheck() {
        if (mEtAnchorId == null) {
            return;
        }
        mEtAnchorId.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {
                String anchorId = getAnchorId();
                if (!TextUtils.equals(anchorId, mCheckedAnchorId)) {
                    mCheckedAnchorId = "";
                    clearAnchorCheckView();
                }
            }
        });
        mEtAnchorId.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (!hasFocus) {
                    checkAnchorIfNeed(false);
                }
            }
        });
        mEtAnchorId.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                if (actionId == EditorInfo.IME_ACTION_DONE
                        || (event != null && event.getKeyCode() == KeyEvent.KEYCODE_ENTER && event.getAction() == KeyEvent.ACTION_UP)) {
                    checkAnchorIfNeed(false);
                    return false;
                }
                return false;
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
                if (mTvAvailableDot != null) {
                    mTvAvailableDot.setText(HnUserControl.getInstance().getUserDot());
                }
            }
            @Override
            public void onError(int errCode, String msg) {

            }
        });
    }

    private void setAvailableDot() {
        if (mTvAvailableDot != null) {
            mTvAvailableDot.setText(HnUtils.setTwoPoint(HnUserControl.getInstance().getUserDot()));
        }
    }

    @OnClick({R.id.mIvFinish, R.id.mTvRecord, R.id.mTvAll, R.id.mLlSendType, R.id.mTvSendType, R.id.mTvConfirm})
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.mIvFinish:
                finish();
                break;
            case R.id.mTvRecord:
//                HnBonusLogActivity.luncher(this);
                startActivity(new Intent(this,HnBonusLogActivity.class));
                break;
            case R.id.mTvAll:
                setAllDot();
                break;
            case R.id.mLlSendType:
            case R.id.mTvSendType:
                showSendTypePop(view);
                break;
            case R.id.mTvConfirm:
                confirmSendWithThrottle();
                break;
        }
    }

    private void confirmSendWithThrottle() {
        long now = System.currentTimeMillis();
        if (now - mLastConfirmSendClickTime < CONFIRM_SEND_CLICK_INTERVAL) {
            HnToastUtils.showBottomToast("操作频繁,请稍后重试");
            return;
        }
        mLastConfirmSendClickTime = now;
        confirmSend();
    }

    private void setAllDot() {
        if (mEtSendDot != null) {
            String dot = HnUtils.setNoPointAndUnit(mTvAvailableDot.getText().toString());
            mEtSendDot.setText(dot);
            mEtSendDot.setSelection(mEtSendDot.getText().length());
        }
    }

    private void showSendTypePop(View anchorView) {
        if (mBonusCategoryList == null || mBonusCategoryList.isEmpty()) {
            HnToastUtils.showCenterToast("暂无可发放类型");
            return;
        }
        if (mSendTypePop != null && mSendTypePop.isShowing()) {
            mSendTypePop.dismiss();
            return;
        }
        LinearLayout rootView = new LinearLayout(this);
        rootView.setOrientation(LinearLayout.VERTICAL);
        rootView.setBackgroundResource(R.drawable.shape_white_8);
        TextView titleView = new TextView(this);
        titleView.setGravity(android.view.Gravity.CENTER);
        titleView.setText("请选择发放类型");
        titleView.setTextColor(getResources().getColor(R.color.comm_text_color_black));
        titleView.setTextSize(16);
        titleView.setTypeface(titleView.getTypeface(), android.graphics.Typeface.BOLD);
        rootView.addView(titleView, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp2px(52)));
        View lineView = new View(this);
        lineView.setBackgroundColor(Color.parseColor("#F1F2F6"));
        rootView.addView(lineView, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp2px(1)));

        LinearLayout contentView = new LinearLayout(this);
        contentView.setOrientation(LinearLayout.VERTICAL);
        int itemHeight = dp2px(46);
        int horizontalPadding = dp2px(14);
        for (int i = 0; i < mBonusCategoryList.size(); i++) {
            final HnExchangeListModel.DBean.ListBounsBean bean = mBonusCategoryList.get(i);
            TextView itemView = new TextView(this);
            itemView.setGravity(Gravity.CENTER_HORIZONTAL|Gravity.CENTER_VERTICAL);
            itemView.setPadding(horizontalPadding, 0, horizontalPadding, 0);
            itemView.setSingleLine(true);
            itemView.setEllipsize(TextUtils.TruncateAt.END);
            itemView.setText(bean.getUser_bonus_category_name());
            itemView.setTextSize(14);
            itemView.setTextColor(TextUtils.equals(mSelectedBonusCategoryId, bean.getUser_bonus_category_id())
                    ? Color.parseColor("#3375FF") : getResources().getColor(R.color.comm_text_color_black));
            contentView.addView(itemView, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, itemHeight));
            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    selectSendType(bean);
                    if (mSendTypePop != null) {
                        mSendTypePop.dismiss();
                    }
                }
            });
        }
        int listHeight = Math.min(itemHeight * mBonusCategoryList.size(), dp2px(230));
        int height = dp2px(53) + listHeight;
        ScrollView scrollView = new ScrollView(this);
        scrollView.addView(contentView, new ScrollView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        rootView.addView(scrollView, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, listHeight));
        mSendTypePop = new PopupWindow(rootView, ViewGroup.LayoutParams.MATCH_PARENT, height, true);
        mSendTypePop.setOutsideTouchable(true);
        mSendTypePop.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        mSendTypePop.showAtLocation(getWindow().getDecorView(), android.view.Gravity.BOTTOM, 0, 0);
    }

    private void selectSendType(HnExchangeListModel.DBean.ListBounsBean bean) {
        if (bean == null) {
            return;
        }
        mSelectedBonusCategoryId = bean.getUser_bonus_category_id();
        mTvSendType.setText(bean.getUser_bonus_category_name());
        mTvSendType.setTextColor(getResources().getColor(R.color.comm_text_color_black));
    }

    private int dp2px(float dpValue) {
        return (int) (dpValue * getResources().getDisplayMetrics().density + 0.5f);
    }

    private void confirmSend() {
        if (HnUserControl.getInstance().isTouristUser()) {
            HnBindPhoneHintActivity.luncher(this);
            return;
        }
        String anchorId = getAnchorId();
        String dot = mEtSendDot == null ? "" : mEtSendDot.getText().toString().trim();
        if (TextUtils.isEmpty(anchorId)) {
            HnToastUtils.showCenterToast("请输入旗下主播ID");
            return;
        }
        if (!checkAnchorIfNeed(true)) {
            return;
        }
        if (TextUtils.isEmpty(dot)) {
            HnToastUtils.showCenterToast("请输入金币数量");
            return;
        }
        if (TextUtils.isEmpty(mSelectedBonusCategoryId)) {
            HnToastUtils.showCenterToast("请选择发放类型");
            return;
        }
        double sendDot;
        try {
            sendDot = Double.parseDouble(dot);
        } catch (Exception e) {
            sendDot = 0;
        }
        if (sendDot <= 0) {
            HnToastUtils.showCenterToast("请输入正确的金币数量");
            return;
        }
        if (sendDot > getAvailableDot()) {
            HnToastUtils.showCenterToast("当前可发放金币不足");
            return;
        }
        showConfirmSendDialog(anchorId, dot);
    }

    private void showConfirmSendDialog(final String anchorId, final String dot) {
        CommDialog.newInstance(this)
                .setTitleShow(true)
                .setTitleHint("确认发放公会奖金")
                .setContent("发放数量：" + dot+ HnAppConfigUtil.getDotName())
                .setClickListen(new CommDialog.TwoSelDialog() {
                    @Override
                    public void leftClick() {

                    }

                    @Override
                    public void rightClick() {
                        doSendDot(anchorId, dot);
                    }
                })
                .showDialog();
    }

    private void doSendDot(String anchorId, String dot) {
        if (mAccountBiz != null) {
            mAccountBiz.sendDot(anchorId, dot, mSelectedBonusCategoryId, "");
        }
    }

    private String getAnchorId() {
        return mEtAnchorId == null ? "" : mEtAnchorId.getText().toString().trim();
    }

    private boolean checkAnchorIfNeed(boolean confirmAfterCheck) {
        String anchorId = getAnchorId();
        if (TextUtils.isEmpty(anchorId)) {
            return false;
        }
        if (TextUtils.equals(anchorId, mCheckedAnchorId)) {
            return true;
        }
        if (TextUtils.equals(anchorId, mCheckingAnchorId)) {
            if (confirmAfterCheck) {
                mPendingConfirmAfterCheck = true;
            }
            return false;
        }
        mCheckingAnchorId = anchorId;
        mPendingConfirmAfterCheck = confirmAfterCheck;
        if (mAccountBiz != null) {
            mAccountBiz.checkAnchor(anchorId);
        }
        return false;
    }

    private double getAvailableDot() {
        try {
            return Double.parseDouble(HnUserControl.getInstance().getUserDot());
        } catch (Exception e) {
            return 0;
        }
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mAccountBiz != null && mAccountBiz.CheckAnchor.equals(type)) {
            String anchorId = TextUtils.isEmpty(response) ? mCheckingAnchorId : response;
            mCheckingAnchorId = "";
            if (!TextUtils.equals(anchorId, getAnchorId())) {
                return;
            }
            HnExchangeCheckAnchorModel model = obj instanceof HnExchangeCheckAnchorModel
                    ? (HnExchangeCheckAnchorModel) obj : null;
            HnExchangeCheckAnchorModel.DBean anchor = model == null ? null : model.getD();
            if (anchor == null || TextUtils.isEmpty(anchor.getUser_id())) {
                checkOk(false);
                return;
            }
            mCheckedAnchorId = anchorId;

            checkOk(true, anchor);
            if (mPendingConfirmAfterCheck) {
                mPendingConfirmAfterCheck = false;
                confirmSend();
            }
        }else if (mAccountBiz != null && mAccountBiz.ExchangeSendCoin.equals(type)) {
            HnToastUtils.showCenterToast("金币分发成功");
            HnExchangeSendDotModel model = (HnExchangeSendDotModel) obj;
            if(model != null){
                mTvAvailableDot.setText(model.getD().getUser_dot());
            }
//            mTvAvailableDot.setText(String.format(getString(R.string.mine_now_coin), HnAppConfigUtil.getDotName()));
        }
    }

    public void checkOk(boolean isOk){
        checkOk(isOk, null);
    }

    private void clearAnchorCheckView() {
        if (mTvAnchorIdError != null) {
            mTvAnchorIdError.setVisibility(View.GONE);
            mTvAnchorIdError.setText("");
        }
        if (lnDesc != null) {
            lnDesc.setVisibility(View.GONE);
        }
    }

    private void checkOk(boolean isOk, HnExchangeCheckAnchorModel.DBean anchor) {
        if(isOk){
            mTvAnchorIdError.setVisibility(View.VISIBLE);
            mTvAnchorIdError.setText("校验通过：该主播属于当前公会");
            lnDesc.setVisibility(View.VISIBLE);
            tvName.setText(HnColorfulNicknameUtil.buildNickname(
                    anchor == null ? "" : anchor.getUser_nickname(),
                    anchor == null ? null : anchor.getUser_colorful_nickname()));
            String desc = "ID: " + (anchor == null ? "" : anchor.getUser_id());
            if (anchor != null && !TextUtils.isEmpty(anchor.getOrganization_name())) {
                desc = desc + " · " + anchor.getOrganization_name();
            }
            tvDesc.setText(desc);
            if (ivAvater != null && anchor != null) {
                FrescoExtKt.setControllerDefUrl(ivAvater, anchor.getUser_avatar());
            }
        }else {
            mTvAnchorIdError.setVisibility(TextUtils.isEmpty(getAnchorId()) ? View.GONE : View.VISIBLE);
            mTvAnchorIdError.setText("该主播不属于当前公会，无法发放");
            lnDesc.setVisibility(View.GONE);
        }
    }
    @Override
    public void requestFail(String type, int code, String msg) {
        if (mAccountBiz != null && mAccountBiz.CheckAnchor.equals(type)) {
            mCheckingAnchorId = "";
            mCheckedAnchorId = "";
            mPendingConfirmAfterCheck = false;
            checkOk(false);
        }else if (mAccountBiz != null && mAccountBiz.ExchangeSendCoin.equals(type)) {
            HnToastUtils.showCenterToast(TextUtils.isEmpty(msg) ? "金币分发失败" : msg);
        }
    }
}
