package com.yuyin.live.ui.skill.dialog;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.TextView;

import com.alipay.sdk.app.H5PayCallback;
import com.alipay.sdk.app.PayTask;
import com.alipay.sdk.util.H5PayResultModel;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnConstants;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.utils.HnIsInstallThirdAppUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.writelog.HnWriteLogSDCard;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.model.HnOrderSubmitModel;
import com.tencent.mm.opensdk.modelpay.PayReq;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnRechargeBiz;
import com.yuyin.live.biz.PayUtils;
import com.yuyin.live.ui.account.model.HnRechargeMsgModel;
import com.yuyin.live.ui.account.model.PayResult;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.HashMap;
import java.util.Map;

import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;


/**
 * 类描述 :拒绝退款原因
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnSkillSureOrderRechargeDialog extends AppCompatDialogFragment implements BaseRequestStateListener, DialogInterface.OnKeyListener {

    @BindView(R.id.mFrame)
    FrameLayout mFrame;
    @BindView(R.id.mTvPrice)
    TextView mTvPrice;
    @BindView(R.id.mTvProportion)
    TextView mTvProportion;
    @BindView(R.id.mTvNeedPrice)
    TextView mTvNeedPrice;

    @BindView(R.id.mTvWx)
    CheckBox mTvWx;
    @BindView(R.id.mTvAli)
    CheckBox mTvAli;
    private BaseActivity mActivity;
    private static HnSkillSureOrderRechargeDialog dialog;
    private boolean mSelectPayAli = true;
    private HnOrderSubmitModel.DBean mBean;

    private HnRechargeBiz mRechargeBiz;
    private String mWeiXinHeadr;
    private WebView mWebView;

    public static HnSkillSureOrderRechargeDialog newInstance(HnOrderSubmitModel.DBean bean) {
        dialog = new HnSkillSureOrderRechargeDialog();
        Bundle bundle = new Bundle();
        bundle.putParcelable("bean", bean);
        dialog.setArguments(bundle);
        return dialog;
    }

    private Unbinder mUnbinder;

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (mUnbinder != null) mUnbinder.unbind();
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {

        mBean = getArguments().getParcelable("bean");
        mRechargeBiz = new HnRechargeBiz(mActivity);
        mRechargeBiz.setListener(this);

        View view = View.inflate(mActivity, R.layout.dialog_skill_sure_order_recharge, null);
        mUnbinder = ButterKnife.bind(this, view);

        mSelectPayAli = true;
        mTvWx.setChecked(false);
        mTvAli.setChecked(true);
        if (mBean != null) {
            mTvPrice.setText(String.format("￥%1s", mBean.getMoney()));
            mTvProportion.setText(String.format("%1s : 人民币为 %2s : 1", HnAppConfigUtil.getDiamondName(), mBean.getMoney_to_coin()));

            SpannableString spannableString = new SpannableString(String.format("完成本次购买 还需购买%1s%2s", mBean.getDiff_coin(), HnAppConfigUtil.getDiamondName()));
            spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(getActivity(), R.color.comm_text_color_order_price)),
                    spannableString.length() - mBean.getDiff_coin().length() - HnAppConfigUtil.getDiamondName().length(),
                    spannableString.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
            mTvNeedPrice.setText(spannableString);
        }

        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(false);
        Window window = dialog.getWindow();
        window.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (mActivity.getWindowManager().getDefaultDisplay().getWidth());
//        params.height = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth() * 0.8);
        window.setAttributes(params);
        dialog.setOnKeyListener(this);
        return dialog;
    }


    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "sureOrderRecharge");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }


    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String rechargeMode, Object obj) {
        if (mActivity == null || mRechargeBiz == null) return;
        mActivity.done();
        if (mRechargeBiz.RechargeAli.equals(type)) {

            HnRechargeMsgModel model = (HnRechargeMsgModel) obj;
            if (HnConstants.Setting.RECHARGE_WEB_OUTER.equals(rechargeMode) && model.getD() != null && model.getD().getData() != null) {
                PayUtils.Companion.startOutWebView(model.getD().getData(), mActivity);
                return;
            }
            if (!HnIsInstallThirdAppUtil.checkAliPayInstalled(mActivity)) {
               HnToastUtils.showCenterToast(  "请先安装支付宝客户端");
                return;
            }
            HnWriteLogSDCard.writeLog("充值", "支付宝接口success", null);
//            if (PayUtils.Companion.tryStartAlipay(model, mActivity)) {
//                return;
//            }
            if (!HnConstants.Setting.RECHARGE_APP.equals(rechargeMode)) {
                if (model.getD() != null) {
                    if (!TextUtils.isEmpty(model.getD().getData())) {
                        initWebView();
                        mActivity.showDoing("", null);
                        mWebView.loadUrl(model.getD().getData());
                    } else {
                       HnToastUtils.showCenterToast(  HnUiUtils.getString(R.string.recharge_id_is_invalid));
                    }
                } else {
                   HnToastUtils.showCenterToast(  model.getC() + ":" + model.getM());
                }
            } else {
                if (model.getD() == null || TextUtils.isEmpty(model.getD().getData())) {
                   HnToastUtils.showCenterToast(  HnUiUtils.getString(R.string.recharge_id_is_invalid));
                } else if (!TextUtils.isEmpty(model.getD().getData())) {
                    rechargeAli(model.getD().getData());
                }
            }

        } else if (mRechargeBiz.RechargeWx.equals(type)) {

            HnRechargeMsgModel model = (HnRechargeMsgModel) obj;
            if (HnConstants.Setting.RECHARGE_WEB_OUTER.equals(rechargeMode) && model.getD() != null && model.getD().getCode_url() != null) {
                PayUtils.Companion.startOutWebView(model.getD().getCode_url(), mActivity);
                return;
            }
            if (!HnIsInstallThirdAppUtil.isWeixinAvilible(mActivity)) {
               HnToastUtils.showCenterToast(  "请先安装微信客户端");
                return;
            }
            HnWriteLogSDCard.writeLog("充值", "微信接口success", null);
//            if (PayUtils.Companion.tryStartWeixin(model, mActivity)) {
//                return;
//            }
            if (!HnConstants.Setting.RECHARGE_APP.equals(rechargeMode)) {
                if (model.getD() != null) {
                    if (HnConstants.Setting.RECHARGE_MINIPROGRAM.equals(rechargeMode)){
//                        PayUtils.Companion.weixinMiniProgramPay(model, mActivity);
                        return;
                    }
                    Map<String, String> map = new HashMap<>();
                    map.put("Referer", model.getD().getRule_url());
                    mWeiXinHeadr = model.getD().getRule_url();
                    if (!TextUtils.isEmpty(model.getD().getCode_url())) {
                        initWebView();
                        mActivity.showDoing("", null);
                        mWebView.loadUrl(model.getD().getCode_url(), map);
                    } else {
                       HnToastUtils.showCenterToast(  HnUiUtils.getString(R.string.recharge_id_is_invalid));
                    }
                } else {
                   HnToastUtils.showCenterToast(  model.getC() + ":" + model.getM());
                }
            } else {
                if (model.getD() != null) {
                    rechargeWx(model.getD());
                } else {
                   HnToastUtils.showCenterToast(  HnUiUtils.getString(R.string.recharge_id_is_invalid));
                }
            }
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null) return;
        mActivity.done();
        HnToastUtils.showCenterToast(msg);
    }


    /**
     * dialog消失
     */
    private void dialogDismiss() {
        if (dialog != null) {
            dialog.dismissAllowingStateLoss();
            dialog = null;
        }
    }

    public interface OnRechargeSuccessClickListener {
        void rechargeSuccess(String orderId);

        void rechargeToDetail(String orderId);
    }

    public HnSkillSureOrderRechargeDialog setOnRechargeSuccessClickListener(OnRechargeSuccessClickListener listener) {
        this.listener = listener;
        return this;
    }

    private OnRechargeSuccessClickListener listener;


    @OnClick({R.id.mIvClose, R.id.mTvAli, R.id.mTvWx, R.id.mTvPay})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mIvClose:
                HnSkillSureOrderStateDialog.newInstance(false, "").setOnSureClickListener(new HnSkillSureOrderStateDialog.OnSureClickListener() {
                    @Override
                    public void sureClick(boolean success) {
                        if (mBean != null) {
                            if (listener != null) listener.rechargeToDetail(mBean.getOrder_id());
                        }
                        dialogDismiss();
                    }
                }).show(mActivity.getSupportFragmentManager(), "");
                break;
            case R.id.mTvAli:
                mTvWx.setChecked(false);
                mTvAli.setChecked(true);
                mSelectPayAli = true;
                break;
            case R.id.mTvWx:
                mTvWx.setChecked(true);
                mTvAli.setChecked(false);
                mSelectPayAli = false;
                break;
            case R.id.mTvPay:
                if (mBean == null) return;
                if (mSelectPayAli) {
                    mRechargeBiz.rechargeALiSkill(mBean.getMoney(), mBean.getOrder_id());
                } else {
                    mRechargeBiz.rechargeWxSkill(mBean.getMoney(), mBean.getOrder_id());
                }

                break;
        }
    }

    @Override
    public boolean onKey(DialogInterface dialog, int keyCode, KeyEvent event) {
        if (keyCode == KeyEvent.KEYCODE_BACK) {
            return true;
        }
        return false;
    }


    @Override
    public void onDismiss(DialogInterface dialog) {
        super.onDismiss(dialog);
        EventBus.getDefault().unregister(this);
    }


    /**
     * 初始化webview
     */
    private void initWebView() {
        if (mWebView != null) return;
        mWebView = new WebView(getActivity());
        mWebView.setLayoutParams(new FrameLayout.LayoutParams
                (FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT));
        mFrame.addView(mWebView);
        //如果访问的页面中有Javascript，则webview必须设置支持Javascript
        mWebView.getSettings().setJavaScriptEnabled(true);
        mWebView.getSettings().setCacheMode(WebSettings.LOAD_NO_CACHE);
        mWebView.getSettings().setDefaultTextEncodingName("UTF-8");
        mWebView.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
        mWebView.setWebChromeClient(new WebChromeClient() {

            @Override
            public void onProgressChanged(WebView view, int newProgress) {
                if (getActivity() == null) return;
                super.onProgressChanged(view, newProgress);

            }

        });

        mWebView.setWebViewClient(new WebViewClient() {

            @Override
            public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {

                if (sslErrorHandler != null) {
                    sslErrorHandler.proceed();
                } else {
                    super.onReceivedSslError(webView, sslErrorHandler, sslError);
                }
            }

            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                if (getActivity() == null || mActivity == null) return false;
                mActivity.done();
                if (url.startsWith("weixin://") || url.startsWith("alipays://")) {
                    try {
                        Intent intent = new Intent();
                        intent.setAction(Intent.ACTION_VIEW);
                        intent.setData(Uri.parse(url));
                        startActivity(intent);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    return true;
                } else if (url.contains("alipay")) {

                    /**
                     * 推荐采用的新的二合一接口(payInterceptorWithUrl),只需调用一次
                     */
                    PayTask task = new PayTask(mActivity);
                    boolean isIntercepted = task.payInterceptorWithUrl(url, true, new H5PayCallback() {
                        @Override
                        public void onPayResult(final H5PayResultModel result) {
                            if (mActivity != null) {
                                mActivity.done();
                            }
                            final String url = result.getReturnUrl();
                            if (!TextUtils.isEmpty(url)) {
                                mActivity.runOnUiThread(new Runnable() {
                                    @Override
                                    public void run() {
                                        view.loadUrl(url);
                                    }
                                });
                            }
                        }
                    });

                    /**
                     * 判断是否成功拦截
                     * 若成功拦截，则无需继续加载该URL；否则继续加载
                     */
                    if (!isIntercepted) {
                        view.loadUrl(url);
                    }
                    return true;

                } else if (url.contains("wx.tenpay.com") && !TextUtils.isEmpty(mWeiXinHeadr)) {
                    Map<String, String> extraHeaders = new HashMap<String, String>();
                    extraHeaders.put("Referer", mWeiXinHeadr);
                    view.loadUrl(url, extraHeaders);
                    return true;
                } else if (url.contains("wx")) {
                    return super.shouldOverrideUrlLoading(view, url);
                } else {
                    if (mWebView != null) {
                        mWebView.loadUrl(url);
                    } else if (view != null) {
                        view.loadUrl(url);
                    }
                    return true;
                }
            }
        });
    }

    private static final int SDK_PAY_FLAG = 1;

    private void rechargeAli(final String order) {
        Runnable payRunnable = new Runnable() {

            @Override
            public void run() {
                PayTask alipay = new PayTask(mActivity);
                Map<String, String> result = alipay.payV2(order, true);

                Message msg = new Message();
                msg.what = SDK_PAY_FLAG;
                msg.obj = result;
                mHandler.sendMessage(msg);
            }
        };
        // 必须异步调用
        Thread payThread = new Thread(payRunnable);
        payThread.start();
    }

    private void rechargeWx(HnRechargeMsgModel.DBean payBean) {
        //appId
        String appid = payBean.getAppid();
        //随机字符串
        String noncestr = payBean.getNoncestr();
        //扩展字段
        String packageX = payBean.getPackageX();
        //微信返回的支付交易会话ID
        String partnerid = payBean.getPartnerid();
        String prepayid = payBean.getPrepayid();
        //时间戳
        String timestamp = payBean.getTimestamp() + "";
        //签名
        String sign = payBean.getSign();

        //微信参数
        final PayReq req = new PayReq();
        req.appId = appid;
        req.nonceStr = noncestr;
        req.packageValue = packageX;
        req.partnerId = partnerid;
        req.prepayId = prepayid;
        req.timeStamp = timestamp;
        req.sign = sign;
        IWXAPI mWxapi = WXAPIFactory.createWXAPI(HnUiUtils.getContext(), appid);
        mWxapi.registerApp(appid);
        //在支付之前，如果应用没有注册到微信，应该先调用IWXMsg.registerApp将应用注册到微信
        mWxapi.sendReq(req);
    }

    @SuppressLint("HandlerLeak")
    private Handler mHandler = new Handler() {
        @SuppressWarnings("unused")
        public void handleMessage(Message msg) {
            /*9000	订单支付成功
              8000	正在处理中，支付结果未知（有可能已经支付成功），请查询商户订单列表中订单的支付状态
              4000	订单支付失败
              5000	重复请求
              6001	用户中途取消
              6002	网络连接出错
              6004	支付结果未知（有可能已经支付成功），请查询商户订单列表中订单的支付状态
              其它	其它支付错误
            */
            if (msg.what == SDK_PAY_FLAG) {
                @SuppressWarnings("unchecked")
                PayResult payResult = new PayResult((Map<String, String>) msg.obj);
                /**
                 对于支付结果，请商户依赖服务端的异步通知结果。同步通知结果，仅作为支付结束的通知。
                 */
                String resultMemo = payResult.getMemo();// 同步返回需要验证的信息
                String resultInfo = payResult.getResult();// 同步返回需要验证的信息
                String resultStatus = payResult.getResultStatus();
                // 判断resultStatus 为9000则代表支付成功
                if (TextUtils.equals(resultStatus, "9000")) {// 该笔订单是否真实支付成功，需要依赖服务端的异步通知。
                    HnToastUtils.showToastShort(HnUiUtils.getString(R.string.recharge_success));
//                    payOk(false);
                } else if ((TextUtils.equals(resultStatus, "8000"))) {
                    HnToastUtils.showToastShort(HnUiUtils.getString(R.string.refill_result_unknown));
                } else if ((TextUtils.equals(resultStatus, "4000"))) {
                    HnToastUtils.showToastShort(HnUiUtils.getString(R.string.refill_fail));
                } else if ((TextUtils.equals(resultStatus, "5000"))) {
                    HnToastUtils.showToastShort(HnUiUtils.getString(R.string.refill_repeat_request));
                } else if ((TextUtils.equals(resultStatus, "6001"))) {
                    HnToastUtils.showToastShort(HnUiUtils.getString(R.string.refill_on_cancel));
                } else if ((TextUtils.equals(resultStatus, "6002"))) {
                    HnToastUtils.showToastShort("未知错误");
                } else {
                    HnToastUtils.showToastShort("网络异常");
                }
            }
        }
    };

    //微信付款成功事件
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEvent(EventBusBean event) {
        if (HnConstants.EventBus.BuyRechargeSuccess.equals(event.getType())) {
            if (!TextUtils.isEmpty(event.getObj().toString())) {
                if (listener != null) listener.rechargeSuccess(event.getObj().toString());
                dialogDismiss();
            }
        }
    }

}
