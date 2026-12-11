package com.yuyin.live.ui.account.dailog;

import android.app.Dialog;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.alipay.sdk.app.PayTask;
import com.google.gson.Gson;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.emoji.CenterAlignImageSpan;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.tencent.mm.opensdk.modelpay.PayReq;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnRechargeBiz;
import com.yuyin.live.biz.PayUtils;
import com.yuyin.live.ui.account.activity.HnH5PayActivity;
import com.yuyin.live.ui.account.model.HnRechargeAllSdkModel;
import com.yuyin.live.ui.account.model.HnRechargeCoinMsgModel;
import com.yuyin.live.ui.account.model.HnFirstRechargeActivityModel;
import com.yuyin.live.ui.account.model.PayResult;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class HnFirstRechargeActivityDialog extends AppCompatDialogFragment
        implements BaseRequestStateListener {

    private static final String ARG_TIER = "tier";
    private static final String ARG_PAY_WAYS = "payWays";
    private static final int PAYMENT_ITEM_WIDTH_DP = 116;
    // Keep a visible slice of the third item when more payment methods are available.
    private static final int PAYMENT_ITEM_WIDTH_WITH_OVERFLOW_DP = 100;
    private static final int PAYMENT_ITEM_SPACING_DP = 8;
    private static final int PAYMENT_ITEM_SPACING_WITH_OVERFLOW_DP = 4;
    private static final int PAYMENT_VIEWPORT_WIDTH_DP = 240;
    private static final int PAYMENT_VIEWPORT_MARGIN_WITH_OVERFLOW_DP = 40;

    private BaseActivity activity;
    private HnRechargeBiz rechargeBiz;
    private HnFirstRechargeActivityModel.PayWayBean selectedPayWay;
    private View actionView;
    private boolean orderInFlight;

    public static HnFirstRechargeActivityDialog newInstance(
            HnFirstRechargeActivityModel.UnreachedTierBean tier,
            List<HnFirstRechargeActivityModel.PayWayBean> payWays) {
        HnFirstRechargeActivityDialog dialog = new HnFirstRechargeActivityDialog();
        Bundle args = new Bundle();
        args.putSerializable(ARG_TIER, tier);
        args.putSerializable(ARG_PAY_WAYS, payWays == null
                ? new ArrayList<>() : new ArrayList<>(payWays));
        dialog.setArguments(args);
        return dialog;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        activity = (BaseActivity) getActivity();
        rechargeBiz = new HnRechargeBiz(activity);
        rechargeBiz.setListener(this);
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        View view = LayoutInflater.from(activity).inflate(R.layout.dialog_first_recharge_activity, null, false);
        HnFirstRechargeActivityModel.UnreachedTierBean tier = getTier();

        TextView subtitle = view.findViewById(R.id.tvFirstRechargeSubtitle);
        subtitle.setText(buildSixYuanSubtitle());
        ((TextView) view.findViewById(R.id.tvFirstRechargeUnlockHint)).setText(activity.getString(R.string.first_recharge_activity_unlock_hint, HnAppConfigUtil.getAppName()));

        RecyclerView rewardList = view.findViewById(R.id.rvFirstRechargeRewards);
        rewardList.setLayoutManager(new GridLayoutManager(activity, 3));
        List<HnFirstRechargeActivityModel.RewardBean> rewards = tier == null || tier.getRewards() == null
                ? Collections.emptyList() : tier.getRewards();
        rewardList.setAdapter(new RewardAdapter(rewards));
        boolean hasPaymentWays = bindPaymentWays(view, getPayWays());
        adjustLayoutForRewardCount(view, rewardList, rewards.size(), hasPaymentWays);

        view.findViewById(R.id.ivFirstRechargeClose).setOnClickListener(v -> dismissAllowingStateLoss());
        actionView = view.findViewById(R.id.tvFirstRechargeAction);
        actionView.setOnClickListener(v -> submitFirstRechargeOrder());

        Dialog dialog = new Dialog(activity, R.style.PXCenterDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(false);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setGravity(Gravity.CENTER);
            WindowManager.LayoutParams params = window.getAttributes();
            params.dimAmount = 0.8f;
            params.width = HnUtils.dip2px(activity, 320f);
            params.height = WindowManager.LayoutParams.WRAP_CONTENT;
            window.setAttributes(params);
        }
        return dialog;
    }

    @Nullable
    private HnFirstRechargeActivityModel.UnreachedTierBean getTier() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return null;
        }
        return (HnFirstRechargeActivityModel.UnreachedTierBean) arguments.getSerializable(ARG_TIER);
    }

    @SuppressWarnings("unchecked")
    @NonNull
    private List<HnFirstRechargeActivityModel.PayWayBean> getPayWays() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return Collections.emptyList();
        }
        Object value = arguments.getSerializable(ARG_PAY_WAYS);
        if (!(value instanceof ArrayList)) {
            return Collections.emptyList();
        }
        return (ArrayList<HnFirstRechargeActivityModel.PayWayBean>) value;
    }

    private boolean bindPaymentWays(
            View root, List<HnFirstRechargeActivityModel.PayWayBean> payWays) {
        View paymentContainer = root.findViewById(R.id.hsvFirstRechargePayment);
        LinearLayout paymentLayout = root.findViewById(R.id.llFirstRechargePayment);
        paymentLayout.removeAllViews();
        List<HnFirstRechargeActivityModel.PayWayBean> visiblePayWays = new ArrayList<>();
        for (HnFirstRechargeActivityModel.PayWayBean payWay : payWays) {
            if (payWay != null) {
                visiblePayWays.add(payWay);
            }
        }
        if (visiblePayWays.isEmpty()) {
            paymentContainer.setVisibility(View.GONE);
            return false;
        }

        paymentContainer.setVisibility(View.VISIBLE);
        int selectedPosition = findDefaultPayWayPosition(visiblePayWays);
        // Three items already fill the viewport with the normal card width, so peek the third one.
        boolean hasMorePaymentWays = visiblePayWays.size() >= 3;
        int itemWidthDp = hasMorePaymentWays
                ? PAYMENT_ITEM_WIDTH_WITH_OVERFLOW_DP : PAYMENT_ITEM_WIDTH_DP;
        int itemSpacingDp = hasMorePaymentWays
                ? PAYMENT_ITEM_SPACING_WITH_OVERFLOW_DP : PAYMENT_ITEM_SPACING_DP;
        ViewGroup.MarginLayoutParams containerParams =
                (ViewGroup.MarginLayoutParams) paymentContainer.getLayoutParams();
        containerParams.width = hasMorePaymentWays
                ? ViewGroup.LayoutParams.MATCH_PARENT
                : HnUtils.dip2px(activity, PAYMENT_VIEWPORT_WIDTH_DP);
        int viewportMarginPx = HnUtils.dip2px(activity,
                hasMorePaymentWays ? PAYMENT_VIEWPORT_MARGIN_WITH_OVERFLOW_DP : 0);
        containerParams.leftMargin = viewportMarginPx;
        containerParams.rightMargin = viewportMarginPx;
        containerParams.setMarginStart(viewportMarginPx);
        containerParams.setMarginEnd(viewportMarginPx);
        paymentContainer.setLayoutParams(containerParams);
        for (int position = 0; position < visiblePayWays.size(); position++) {
            HnFirstRechargeActivityModel.PayWayBean payWay = visiblePayWays.get(position);
            View item = LayoutInflater.from(paymentLayout.getContext())
                    .inflate(R.layout.item_first_recharge_payment_way, paymentLayout, false);
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    HnUtils.dip2px(activity, itemWidthDp), ViewGroup.LayoutParams.MATCH_PARENT);
            if (position > 0) {
                params.setMarginStart(HnUtils.dip2px(activity, itemSpacingDp));
            }
            paymentLayout.addView(item, params);

            TextView name = item.findViewById(R.id.tvFirstRechargePaymentName);
            name.setText(payWay.getWayName());
            bindPayWayIcon(item.findViewById(R.id.ivFirstRechargePaymentIcon), payWay);
            item.setTag(payWay);
            final int clickedPosition = position;
            item.setOnClickListener(v -> selectPaymentWay(paymentLayout, clickedPosition));
        }
        selectPaymentWay(paymentLayout, selectedPosition);
        paymentContainer.post(() -> paymentContainer.scrollTo(0, 0));
        return true;
    }

    private int findDefaultPayWayPosition(
            List<HnFirstRechargeActivityModel.PayWayBean> payWays) {
        for (int position = 0; position < payWays.size(); position++) {
            String value = payWays.get(position).getIsDefault();
            if ("Y".equalsIgnoreCase(value)
                    || "1".equals(value)
                    || "true".equalsIgnoreCase(value)) {
                return position;
            }
        }
        return 0;
    }

    private void selectPaymentWay(LinearLayout paymentLayout, int selectedPosition) {
        for (int position = 0; position < paymentLayout.getChildCount(); position++) {
            View item = paymentLayout.getChildAt(position);
            ImageView checked = item.findViewById(R.id.ivFirstRechargePaymentChecked);
            checked.setSelected(position == selectedPosition);
            if (position == selectedPosition
                    && item.getTag() instanceof HnFirstRechargeActivityModel.PayWayBean) {
                selectedPayWay = (HnFirstRechargeActivityModel.PayWayBean) item.getTag();
            }
        }
    }

    private void submitFirstRechargeOrder() {
        if (orderInFlight || activity == null || activity.isFinishing()) {
            return;
        }
        if (HnUserControl.getInstance().isTouristUser()) {
            HnBindPhoneHintActivity.luncher(activity);
            return;
        }
        if (selectedPayWay == null || TextUtils.isEmpty(selectedPayWay.getWayId())) {
            HnToastUtils.showCenterToast(R.string.first_recharge_payment_way_required);
            return;
        }

        HnFirstRechargeActivityModel.GoodsBean goods = findMatchingGoods(
                getTier(), selectedPayWay);
        if (goods == null || TextUtils.isEmpty(goods.getId())) {
            HnToastUtils.showCenterToast(R.string.first_recharge_payment_combo_unavailable);
            return;
        }

        orderInFlight = true;
        setActionEnabled(false);
        activity.showDoing("", null);
        rechargeBiz.unifiedOrder(goods.getId(), selectedPayWay.getWayId());
    }

    @Nullable
    private HnFirstRechargeActivityModel.GoodsBean findMatchingGoods(
            HnFirstRechargeActivityModel.UnreachedTierBean tier,
            HnFirstRechargeActivityModel.PayWayBean payWay) {
        if (tier == null || TextUtils.isEmpty(tier.getAmount())
                || payWay.getGoods_list() == null) {
            return null;
        }
        for (HnFirstRechargeActivityModel.GoodsBean goods : payWay.getGoods_list()) {
            if (goods != null && amountsEqual(tier.getAmount(), goods.getFee())) {
                return goods;
            }
        }
        return null;
    }

    private boolean amountsEqual(String tierAmount, String goodsFee) {
        if (TextUtils.isEmpty(tierAmount) || TextUtils.isEmpty(goodsFee)) {
            return false;
        }
        try {
            return new BigDecimal(tierAmount.trim()).compareTo(
                    new BigDecimal(goodsFee.trim())) == 0;
        } catch (NumberFormatException ignored) {
            return tierAmount.trim().equals(goodsFee.trim());
        }
    }

    private void setActionEnabled(boolean enabled) {
        if (actionView == null) {
            return;
        }
        actionView.setEnabled(enabled);
        actionView.setAlpha(enabled ? 1f : 0.6f);
    }

    private void bindPayWayIcon(
            FrescoImageView icon, HnFirstRechargeActivityModel.PayWayBean payWay) {
        if (!TextUtils.isEmpty(payWay.getIcon())) {
            icon.setVisibility(View.VISIBLE);
            FrescoExtKt.setControllerDefUrl(icon, payWay.getIcon(), 22f, 22f);
            return;
        }

        String name = TextUtils.isEmpty(payWay.getWayName())
                ? "" : payWay.getWayName().toLowerCase(Locale.US);
        if (name.contains("微信") || name.contains("wechat") || name.contains("wx")) {
            icon.setVisibility(View.VISIBLE);
            icon.setActualImageResource(R.drawable.icon_payment_wechat);
        } else if (name.contains("支付宝") || name.contains("alipay")) {
            icon.setVisibility(View.VISIBLE);
            icon.setActualImageResource(R.drawable.icon_payment_alipay);
        } else {
            icon.setVisibility(View.GONE);
        }
    }

    @Override
    public void requesting() {
    }

    @Override
    public void requestSuccess(String type, String payModel, Object obj) {
        if (rechargeBiz == null || !rechargeBiz.RechargeUnion.equals(type)) {
            return;
        }
        finishOrderRequest();
        HnRechargeCoinMsgModel model = obj instanceof HnRechargeCoinMsgModel
                ? (HnRechargeCoinMsgModel) obj : null;
        if (model == null || model.getD() == null
                || TextUtils.isEmpty(model.getD().getPay_data())) {
            HnToastUtils.showCenterToast(R.string.recharge_id_is_invalid);
            return;
        }
        if (startPayment(model)) {
            dismissAllowingStateLoss();
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (rechargeBiz == null || !rechargeBiz.RechargeUnion.equals(type)) {
            return;
        }
        finishOrderRequest();
        String errorMessage = TextUtils.isEmpty(msg)
                ? getString(R.string.first_recharge_activity_network_error) : msg;
        if (code == HnServiceErrorUtil.NEED_REAL_NAME) {
            HnToastUtils.showCenterToast(errorMessage);
        } else if (activity != null && !activity.isFinishing()) {
            activity.setTipDialog(errorMessage, HnTipDialog.Builder.ICON_TYPE_FAIL);
        }
    }

    private void finishOrderRequest() {
        orderInFlight = false;
        setActionEnabled(true);
        if (activity != null && !activity.isFinishing()) {
            activity.done();
        }
    }

    private boolean startPayment(HnRechargeCoinMsgModel model) {
        if (activity == null || activity.isFinishing() || model.getD() == null) {
            return false;
        }
        String payModel = model.getD().getPay_model();
        String payData = model.getD().getPay_data();
        try {
            if ("H5".equals(payModel)) {
                PayUtils.Companion.startOutWebView(payData, activity);
                return true;
            }
            if ("INNER_H5".equals(payModel)) {
                HnH5PayActivity.luncher(activity, getString(R.string.recharge), payData,
                        HnH5PayActivity.Recharge);
                return true;
            }
            if ("ALIPAY_SDK".equals(payModel)) {
                startAlipaySdk(payData);
                return true;
            }
            if ("WXPAY_SDK".equals(payModel)) {
                startWechatSdk(payData);
                return true;
            }
            if ("WXPAY_APPLET".equals(payModel)) {
                PayUtils.Companion.weixinMiniProgramPay(payData, activity);
                return true;
            }
            if ("SHANDEV4_SDK".equals(payModel)) {
                PayUtils.Companion.sandPay(payData, activity);
                return true;
            }
            if ("DYPAY_SDK".equals(payModel)
                    || "DY_PAY_SDK".equals(payModel)
                    || "DOUYIN_SDK".equals(payModel)
                    || "DYPAY".equals(payModel)) {
                return PayUtils.Companion.douyinPay(payData, activity);
            }
        } catch (Exception ignored) {
            HnToastUtils.showCenterToast(R.string.recharge_id_is_invalid);
            return false;
        }
        HnToastUtils.showCenterToast(R.string.first_recharge_payment_unsupported);
        return false;
    }

    private void startAlipaySdk(String order) {
        new Thread(() -> {
            PayTask alipay = new PayTask(activity);
            Map<String, String> result = alipay.payV2(order, true);
            PayResult payResult = new PayResult(result);
            if (activity == null || activity.isFinishing()) {
                return;
            }
            activity.runOnUiThread(() -> showAlipayResult(payResult.getResultStatus()));
        }).start();
    }

    private void showAlipayResult(String resultStatus) {
        if (TextUtils.equals(resultStatus, "9000")) {
            HnToastUtils.showToastShort(HnUiUtils.getString(R.string.recharge_success));
        } else if (TextUtils.equals(resultStatus, "8000")) {
            HnToastUtils.showToastShort(HnUiUtils.getString(R.string.refill_result_unknown));
        } else if (TextUtils.equals(resultStatus, "4000")) {
            HnToastUtils.showToastShort(HnUiUtils.getString(R.string.refill_fail));
        } else if (TextUtils.equals(resultStatus, "5000")) {
            HnToastUtils.showToastShort(HnUiUtils.getString(R.string.refill_repeat_request));
        } else if (TextUtils.equals(resultStatus, "6001")) {
            HnToastUtils.showToastShort(HnUiUtils.getString(R.string.refill_on_cancel));
        } else if (TextUtils.equals(resultStatus, "6002")) {
            HnToastUtils.showToastShort("未知错误");
        } else {
            HnToastUtils.showToastShort("网络异常");
        }
    }

    private void startWechatSdk(String payData) {
        HnRechargeAllSdkModel model = new Gson().fromJson(
                payData, HnRechargeAllSdkModel.class);
        PayReq request = new PayReq();
        request.appId = model.getAppid();
        request.nonceStr = model.getNoncestr();
        request.packageValue = model.getPackageX();
        request.partnerId = model.getPartnerid();
        request.prepayId = model.getPrepayid();
        request.timeStamp = String.valueOf(model.getTimestamp());
        request.sign = model.getSign();
        IWXAPI wxApi = WXAPIFactory.createWXAPI(
                HnUiUtils.getContext(), model.getAppid());
        wxApi.registerApp(model.getAppid());
        wxApi.sendReq(request);
    }

    @Override
    public void onDestroy() {
        if (orderInFlight && activity != null && !activity.isFinishing()) {
            activity.done();
        }
        orderInFlight = false;
        if (rechargeBiz != null) {
            rechargeBiz.setListener(null);
        }
        super.onDestroy();
    }

    /** 根据奖励行数收缩弹窗，避免奖励不足六项时保留空白行。 */
    private void adjustLayoutForRewardCount(
            View root, RecyclerView rewardList, int rewardCount, boolean hasPaymentWays) {
        int rows = Math.max(1, (rewardCount + 2) / 3);
        int listHeightDp = rows * 100 - (rows - 1) * 6;
        int paymentTopDp = 244 + listHeightDp + 4;
        int actionTopDp = paymentTopDp + (hasPaymentWays ? 56 : 8);
        int closeTopDp = actionTopDp + 64;

        setHeight(rewardList, listHeightDp);
        setTopMargin(root.findViewById(R.id.hsvFirstRechargePayment), paymentTopDp);
        setTopMargin(root.findViewById(R.id.tvFirstRechargeAction), actionTopDp);
        setTopMargin(root.findViewById(R.id.ivFirstRechargeClose), closeTopDp);
        setHeight(root.findViewById(R.id.ivFirstRechargeBackground), actionTopDp + 2);
        setHeight(root, closeTopDp + 38);
    }

    private void setTopMargin(View view, int marginDp) {
        ViewGroup.MarginLayoutParams params = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        params.topMargin = HnUtils.dip2px(activity, marginDp);
        view.setLayoutParams(params);
    }

    private void setHeight(View view, int heightDp) {
        int heightPx = HnUtils.dip2px(activity, heightDp);
        ViewGroup.LayoutParams params = view.getLayoutParams();
        if (params == null) {
            params = new ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, heightPx);
        } else {
            params.height = heightPx;
        }
        view.setLayoutParams(params);
    }

    private SpannableStringBuilder buildSixYuanSubtitle() {
        SpannableStringBuilder subtitle = new SpannableStringBuilder("充值 ");
        appendImage(subtitle, R.drawable.icon_first_recharge_amount_6, 40, 30);
        subtitle.append(" 即得 ")
                .append(getString(R.string.first_recharge_activity_coin_hint));
        appendImage(subtitle, R.drawable.icon_first_recharge_diamond, 16, 16);
        return subtitle;
    }

    private void appendImage(SpannableStringBuilder builder, int drawableRes, int widthDp, int heightDp) {
        CenterAlignImageSpan imageSpan = new CenterAlignImageSpan(activity, drawableRes, ImageSpan.ALIGN_BASELINE);
        Drawable drawable = imageSpan.getDrawable();
        drawable.setBounds(0, 0, HnUtils.dip2px(activity, widthDp), HnUtils.dip2px(activity, heightDp));
        int start = builder.length();
        builder.append("\uFFFC");
        builder.setSpan(imageSpan, start, builder.length(),
                Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
    }

    private class RewardAdapter extends RecyclerView.Adapter<RewardViewHolder> {

        private final List<HnFirstRechargeActivityModel.RewardBean> rewards;

        RewardAdapter(List<HnFirstRechargeActivityModel.RewardBean> rewards) {
            this.rewards = rewards;
        }

        @NonNull
        @Override
        public RewardViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.adapter_first_recharge_activity_reward, parent, false);
            return new RewardViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull RewardViewHolder holder, int position) {
            HnFirstRechargeActivityModel.RewardBean reward = rewards.get(position);
            holder.name.setText(reward.getName());
            bindRewardText(holder, reward);
            FrescoExtKt.setControllerDefUrl(holder.image, reward.getImage(), 44f, 44f);
        }

        @Override
        public int getItemCount() {
            return rewards.size();
        }
    }

    private void bindRewardText(RewardViewHolder holder,
                                HnFirstRechargeActivityModel.RewardBean reward) {
        String quantity = reward.getQuantity() == -1
                ? getString(R.string.first_recharge_activity_permanent)
                : formatQuantity(reward);
        holder.quantity.setText(quantity);
        holder.quantity.setVisibility(View.VISIBLE);
    }

    private String formatQuantity(HnFirstRechargeActivityModel.RewardBean reward) {
        String unit = TextUtils.isEmpty(reward.getUnit()) ? "" : reward.getUnit();
        return reward.getQuantity() + unit;
    }

    private static class RewardViewHolder extends RecyclerView.ViewHolder {
        final FrescoImageView image;
        final TextView name;
        final TextView quantity;

        RewardViewHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.ivFirstRechargeReward);
            name = itemView.findViewById(R.id.tvFirstRechargeRewardName);
            quantity = itemView.findViewById(R.id.tvFirstRechargeRewardQuantity);
        }
    }
}
