package com.yuyin.live.ui.account.dailog;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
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
import com.tencent.mm.opensdk.modelpay.PayReq;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnRechargeBiz;
import com.yuyin.live.base.dialog.BaseDialogFragment;
import com.yuyin.live.base.dialog.DialogBuilder;
import com.yuyin.live.biz.PayUtils;
import com.yuyin.live.ui.account.model.HnRechargeMsgModel;
import com.yuyin.live.ui.account.model.PayResult;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.HashMap;
import java.util.Map;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;

/**
 * 创建日期：2022/3/24 6:52 下午
 *
 * @author lixiaodong
 * @version 1.0
 * 类说明：支付方式弹窗
 */
public class HnRechargeHearBeatDialog extends BaseDialogFragment implements BaseRequestStateListener {
    //HnSkillSureOrderRechargeDialog
    private static final String RECHARGE_PRICE_FIELD = "rechargePrice";
    private static final String RECHARGE_RATE_FIELD = "rechargeRate";

    @BindView(R.id.tv_price)
    TextView mTvPrice;
    @BindView(R.id.tv_recharge_rate)
    TextView mTvRechargeRate;
    @BindView(R.id.tv_virtual_currency_num)
    TextView mTvVirtualCurrencyNum;
    @BindView(R.id.iv_alipay_check)
    ImageView mIvAlipayCheck;
    @BindView(R.id.iv_wechat_check)
    ImageView mIvWechatCheck;

    @BindView(R.id.mFrame)
    FrameLayout mFrame;

    private HnRechargeBiz mRechargeBiz;
    private String mWeiXinHeadr;
    private WebView mWebView;


    private boolean isCheckAlipay = true;

    private String mRechargePrice;
    private String mRechargeRate;

    public HnRechargeHearBeatDialog() {
    }

    public HnRechargeHearBeatDialog(DialogBuilder builder) {
        super(builder);
    }

    public static HnRechargeHearBeatDialog getInstance(String rechargePrice, String rechargeRate) {
        DialogBuilder builder = new DialogBuilder();
        builder.setOutCancel(false);
        builder.setShowBottomEnable(true);
        builder.setResId(R.layout.dialog_payment);
        Bundle args = new Bundle();
        args.putString(RECHARGE_PRICE_FIELD, rechargePrice);
        args.putString(RECHARGE_RATE_FIELD, rechargeRate);
        builder.setBundle(args);
        return new HnRechargeHearBeatDialog(builder);
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
    }

    @Override
    protected void initView(View rootView) {
        super.initView(rootView);
        ButterKnife.bind(this, rootView);
        mRechargeBiz = new HnRechargeBiz((BaseActivity) mActivity);
        mRechargeBiz.setListener(this);
        mRechargePrice = getArguments().getString(RECHARGE_PRICE_FIELD);
        mRechargeRate = getArguments().getString(RECHARGE_RATE_FIELD);

        mTvPrice.setText(String.format("¥%s", mRechargePrice));
        mTvRechargeRate.setText(String.format("%s:人民币为1:%s", HnAppConfigUtil.getDiamondName(), mRechargeRate));

        mTvVirtualCurrencyNum.setText(String.format("%s%s", mRechargePrice, HnAppConfigUtil.getDiamondName()));
    }

    @OnClick({R.id.iv_back, R.id.iv_close, R.id.rl_alipay, R.id.rl_wechat, R.id.tv_pay})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.iv_back:
            case R.id.iv_close:
                dismiss();
                break;
            case R.id.rl_alipay:
                isCheckAlipay = true;
                updateCheckState(true, mIvAlipayCheck);
                updateCheckState(false, mIvWechatCheck);
                break;
            case R.id.rl_wechat:
                isCheckAlipay = false;
                updateCheckState(true, mIvWechatCheck);
                updateCheckState(false, mIvAlipayCheck);
                break;
            case R.id.tv_pay:
                if (isCheckAlipay) {
                    mRechargeBiz.rechargeALiTechnician(mRechargePrice);
                } else {
                    mRechargeBiz.rechargeWxTechnician(mRechargePrice);
                }
                break;

        }
    }

    private void updateCheckState(boolean isCheck, ImageView imageView) {
        imageView.setImageResource(isCheck ? R.drawable.icon_payment_checked : R.drawable.icon_payment_unchecked);
    }


    private OnRechargeListener mOnRechargeListener;

    public void setOnRechargeListener(OnRechargeListener listener) {
        mOnRechargeListener = listener;
    }

    public interface OnRechargeListener {
        void onRechargeSuccess(String orderId);
    }


    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String rechargeMode, Object obj) {
        if (mActivity == null || mRechargeBiz == null) return;

        done();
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
                        showDoing("", null);
                        mWebView.loadUrl(model.getD().getData());
                    } else {
                        HnToastUtils.showCenterToast(  "充值失效，请联系客服");
                    }
                } else {
                    HnToastUtils.showCenterToast( model.getC() + ":" + model.getM());
                }
            } else {
                if (model.getD() == null || TextUtils.isEmpty(model.getD().getData())) {
                    HnToastUtils.showCenterToast( "充值失效，请联系客服");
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
                HnToastUtils.showCenterToast( "请先安装微信客户端");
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
                        showDoing("", null);
                        mWebView.loadUrl(model.getD().getCode_url(), map);

                    } else {
                        HnToastUtils.showCenterToast( "充值失效，请联系客服");
                    }
                } else {
                    HnToastUtils.showCenterToast( model.getC() + ":" + model.getM());
                }
            } else {
                if (model.getD() != null) {
                    rechargeWx(model.getD());
                } else {
                    HnToastUtils.showCenterToast( "充值失效，请联系客服");
                }
            }
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null) return;
        done();
        HnToastUtils.showCenterToast(msg);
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
                if (url.startsWith("weixin://") || url.startsWith("alipays://")) {
                    done();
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
                                done();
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
            if (mOnRechargeListener != null)
                mOnRechargeListener.onRechargeSuccess("");
            dismiss();
        }
    }
}
