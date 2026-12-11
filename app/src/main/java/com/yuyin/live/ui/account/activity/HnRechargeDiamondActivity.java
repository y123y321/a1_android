package com.yuyin.live.ui.account.activity;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.alipay.sdk.app.H5PayCallback;
import com.alipay.sdk.app.PayTask;
import com.alipay.sdk.util.H5PayResultModel;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.config.HnConstants;
import com.hn.library.config.HnUrl;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.utils.DataTimeUtils;
import com.hn.library.utils.HnIsInstallThirdAppUtil;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.recycler.HnMeaRecyclerView;
import com.hn.library.view.edit.HnSkinTextView;
import com.hn.library.writelog.HnWriteLogSDCard;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.event.HnWeiXinPayEvent;
import com.reslibrarytwo.model.HnLoginModel;
import com.reslibrarytwo.model.HnRechargeModel;
import com.tencent.mm.opensdk.modelpay.PayReq;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import com.yuyin.live.R;
import com.yuyin.live.biz.PayUtils;
import com.yuyin.live.ui.web.HnWebActivity;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;
import com.yuyin.live.biz.HnRechargeBiz;
import com.yuyin.live.ui.account.dailog.HnRechargeRuleDialog;
import com.yuyin.live.ui.account.dailog.HnFirstRechargeNewDialog;
import com.yuyin.live.ui.account.dailog.HnRechargeSelectTypeDialog;
import com.yuyin.live.ui.account.model.HnRechargeMsgModel;
import com.yuyin.live.ui.account.model.PayResult;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import butterknife.BindView;
import butterknife.OnClick;

/**
 */
@Route(path = "/main/HnRechargeDiamondActivity", group = "app")
public class HnRechargeDiamondActivity extends BaseActivity implements BaseRequestStateListener {
    private static final int SDK_PAY_FLAG = 1;
    private static final int SHOW_FIRST_RECHARGE_DIALOG = 22;//显示首冲弹窗

    @BindView(R.id.mTvCoinName)
    TextView mTvCoinName;
    @BindView(R.id.mTvCoin)
    TextView mTvCoinNum;
    @BindView(R.id.mRecycler)
    HnMeaRecyclerView mRecycler;
    @BindView(R.id.mTvPhoneNum)
    TextView mTvPhoneNum;
    @BindView(R.id.mTvWeixinNum)
    TextView mTvWeixinNum;
    @BindView(R.id.mFrame)
    FrameLayout mFrame;


    @BindView(R.id.ivCheckPolicy)
    ImageView ivCheckPolicy;
    private boolean isCheckPolicy = false;
    private HnRechargeModel.DBean mBean;
    private CommRecyclerAdapter mAdapter;
    private List<HnRechargeModel.DBean.RechargeComboBean> mData = new ArrayList<>();
    private int mSelectItem = -1;
    private HnRechargeBiz mRechargeBiz;
    private String mWeiXinHeadr;
    private WebView mWebView;

    private boolean have_jump_url = false;
    private String jump_url = "";

    public static void luncher(Activity activity) {
        activity.startActivity(new Intent(activity, HnRechargeDiamondActivity.class));
    }


    @Override
    public int getContentViewId() {
        return R.layout.activity_recharge;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setMainColorTitleBar();
        setTitle(String.format(HnUiUtils.getString(R.string.mine_my_coin), HnAppConfigUtil.getDiamondName()));
        setShowBack(true);
        setShowSubTitle(true);
        mSubtitle.setText(R.string.my_bill);
        mSubtitle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                HnCoinBillActivity.luncher(HnRechargeDiamondActivity.this, false);
            }
        });
        mRechargeBiz = new HnRechargeBiz(this);
        mRechargeBiz.setListener(this);

        mTvCoinName.setText(HnAppConfigUtil.getDiamondName() + "");

        initAdapter();

//        mHandler.sendEmptyMessageDelayed(SHOW_FIRST_RECHARGE_DIALOG,15 * 1000);
    }

    private void showPolicyDialog() {
        destroyWeb();
        HnRechargeRuleDialog.newInstance(HnUrl.RULE_RECHARGE)
                .setOnDialogClickListener(new HnRechargeRuleDialog.OnDialogClickListener() {
                    @Override
                    public void onAgreeClick() {
                        isCheckPolicy = true;
                        initPolicy();
                    }
                })
                .show(getSupportFragmentManager(), "policy_dialog");
    }

    private void initPolicy() {
        if (isCheckPolicy) {
            ivCheckPolicy.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.icon_checked));
        } else {
            ivCheckPolicy.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.icon_unchecked));
        }
    }


    private void initAdapter() {
        mRecycler.setLayoutManager(new GridLayoutManager(this, 2));
        mRecycler.setHasFixedSize(true);
        mRecycler.setNestedScrollingEnabled(false);
        mAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mData.size()) return;
                TextView mTvMoney = holder.getView(R.id.mTvMoney);
                HnSkinTextView mTvCoin = holder.getView(R.id.mTvCoin);
                ImageView mIvBg = holder.getView(R.id.mIvBg);
                mTvCoin.setLeftDrawable(R.drawable.icon_mine_diamond);
                mTvCoin.setText(mData.get(position).getRecharge_combo_coin() + HnAppConfigUtil.getDiamondName());
                mTvMoney.setText("¥ " + mData.get(position).getRecharge_combo_fee());

//                TextView mIvFirst = holder.getView(R.id.mIvFirst);
//                if (mBean != null && mBean.getUser() != null && !TextUtils.isEmpty(mBean.getUser().getDevice_first_recharge_url())){
//                    //显示抽奖次数
//                    if ("0".equals(mData.get(position).getUser_recharge_combo_lottery_num())){
//                        mIvFirst.setVisibility(View.GONE);
//                    }else {
//                        mIvFirst.setVisibility(View.VISIBLE);
//                        mIvFirst.setText(mData.get(position).getUser_recharge_combo_lottery_num() + "次抽奖");
//                    }
//                }else if ("Y".equals(mData.get(position).getUser_recharge_is_first())) {
//                    mIvFirst.setVisibility(View.VISIBLE);
//                    mIvFirst.setText("首充");
//                } else {
//                    mIvFirst.setVisibility(View.GONE);
//                }
                if (mSelectItem == position) {
                    mIvBg.setBackgroundResource(R.drawable.shape_maintext_button_bg_6);
                    mTvMoney.setSelected(true);
                    mTvCoin.setSelected(true);
                } else {
                    mIvBg.setBackgroundResource(R.drawable.shape_white_stork_maintext_6);
                    mTvMoney.setSelected(false);
                    mTvCoin.setSelected(false);
                }
                mIvBg.setOnClickListener(view -> {
                    mSelectItem = position;
                    mAdapter.notifyDataSetChanged();
                    if (isCheckPolicy) {
                        showRechargeDialog(position);
                    } else {
                        HnToastUtils.showCenterToast("请先阅读并同意勾选充值协议");
                    }

                    try {
                        if (Integer.parseInt(mData.get(mSelectItem).getUser_recharge_combo_lottery_num()) > 0){
                            have_jump_url = true;
                            if (mBean != null && mBean.getUser() != null){
                                jump_url = mBean.getUser().getDevice_first_recharge_url();
                            }
                        }else {
                            have_jump_url = false;
                        }
                    }catch (Exception e){
                        have_jump_url = false;
                    }
                });
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_recharge;
            }

            @Override
            public int getItemCount() {
                return mData.size();
            }
        };

        mRecycler.setAdapter(mAdapter);

    }

    private void showRechargeDialog(int position) {
        destroyWeb();
        HnRechargeSelectTypeDialog.newInstance(mData.get(position).getRecharge_combo_id()).setOnSelectListener(new HnRechargeSelectTypeDialog.OnSelectListener() {
            @Override
            public void onClick(boolean isAli) {
                if (HnUserControl.getInstance().isTouristUser()) {
                    HnBindPhoneHintActivity.luncher(HnRechargeDiamondActivity.this);
                    return;
                }
                if (isAli) {
                    mRechargeBiz.rechargeALi(mData.get(position).getRecharge_combo_id());
                } else {
                    mRechargeBiz.rechargeWx(mData.get(position).getRecharge_combo_id());
                }
            }
        }).show(getSupportFragmentManager(), "recharge");
    }


    @Override
    public void getInitData() {
        mRechargeBiz.getRechargeList("technician");
        if (HnUserControl.getInstance().isTouristUser()) {
            HnBindPhoneHintActivity.luncher(HnRechargeDiamondActivity.this);
            return;
        }
    }


    @OnClick({R.id.mTvCoinBill, R.id.mTvPhoneNum, R.id.mTvRechargeServer, R.id.ivCheckPolicy})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvRechargeServer:
                showPolicyDialog();
//                HnWebActivity.luncher(this, HnUiUtils.getString(R.string.recharge_rule), HnUrl.RULE_RECHARGE, HnWebActivity.Rule);
                break;
            case R.id.mTvCoinBill:
                openActivity(HnExchangeSelectActivity.class);
                break;
            case R.id.mTvPhoneNum:
                if (mBean == null || TextUtils.isEmpty(mBean.getConnect_phone())) return;
                try {

                    Intent intent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + mBean.getConnect_phone()));
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    startActivity(intent);
                } catch (Exception e) {
                }
                break;
            case R.id.ivCheckPolicy:
                isCheckPolicy = !isCheckPolicy;
                initPolicy();
                break;

        }
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String rechargeMode, Object obj) {
        if (isFinishing() || mRechargeBiz == null) return;
        done();
        if (mRechargeBiz.RechargeList.equals(type)) {
            HnRechargeModel model = (HnRechargeModel) obj;
            if (model.getD() != null) {
                //是否已充值过
                if (model.getD().getUser() != null) {
                    if (model.getD().getUser().getUser_is_first_recharge().equals("Y")) {
                        //没充过
                        showPolicyDialog();
                    } else {
                        //充值过
                        isCheckPolicy = true;
                        initPolicy();
                    }
                }

                mBean = model.getD();
                mData.clear();
                mData.addAll(model.getD().getRecharge_combo());
                if (mAdapter != null) mAdapter.notifyDataSetChanged();
                mTvPhoneNum.setText(mBean.getConnect_phone());
                mTvWeixinNum.setText(mBean.getConnect_wechat());
                HnUserControl.getInstance().setUserDiamond(mBean.getUser().getUser_technician_coin());
                if (mTvCoinNum != null)
                    mTvCoinNum.setText(mBean.getUser().getUser_technician_coin() + "");
            }
        } else if (mRechargeBiz.RechargeAli.equals(type)) {

            HnRechargeMsgModel model = (HnRechargeMsgModel) obj;
            if (HnConstants.Setting.RECHARGE_WEB_OUTER.equals(rechargeMode) && model.getD() != null && model.getD().getData() != null) {
                PayUtils.Companion.startOutWebView(model.getD().getData(), this);
                return;
            }
            if (!HnIsInstallThirdAppUtil.checkAliPayInstalled(this)) {
                HnToastUtils.showCenterToast( "请先安装支付宝客户端");
                return;
            }
            HnWriteLogSDCard.writeLog("充值", "支付宝接口success", null);
//            if (PayUtils.Companion.tryStartAlipay(model, this)) {
//                return;
//            }
            if (!HnConstants.Setting.RECHARGE_APP.equals(rechargeMode)) {
                if (model.getD() != null) {
                    if (!TextUtils.isEmpty(model.getD().getData())) {
                        initWebView();
                        showDoing("", null);
                        mWebView.loadUrl(model.getD().getData());
                        if (mHandler != null){
                            mHandler.sendEmptyMessageDelayed(HnConstants.Setting.RECHARGE_WEB_WAIT,10 *1000);
                        }
                    } else {
                        HnToastUtils.showCenterToast( HnUiUtils.getString(R.string.recharge_id_is_invalid));
                    }
                } else {
                    HnToastUtils.showCenterToast( model.getC() + ":" + model.getM());
                }
            } else {
                if (model.getD() == null || TextUtils.isEmpty(model.getD().getData())) {
                    HnToastUtils.showCenterToast( HnUiUtils.getString(R.string.recharge_id_is_invalid));
                } else if (!TextUtils.isEmpty(model.getD().getData())) {
                    rechargeAli(model.getD().getData());
                }
            }

        } else if (mRechargeBiz.RechargeWx.equals(type)) {

            HnRechargeMsgModel model = (HnRechargeMsgModel) obj;
            if (HnConstants.Setting.RECHARGE_WEB_OUTER.equals(rechargeMode) && model.getD() != null && model.getD().getCode_url() != null) {
                PayUtils.Companion.startOutWebView(model.getD().getCode_url(), this);
                return;
            }
            if (!HnIsInstallThirdAppUtil.isWeixinAvilible(this)) {
                HnToastUtils.showCenterToast( "请先安装微信客户端");
                return;
            }
            HnWriteLogSDCard.writeLog("充值", "微信接口success", null);
//            if (PayUtils.Companion.tryStartWeixin(model, this)) {
//                return;
//            }
            if (!HnConstants.Setting.RECHARGE_APP.equals(rechargeMode)) {
                if (model.getD() != null) {
                    if (HnConstants.Setting.RECHARGE_MINIPROGRAM.equals(rechargeMode)){
//                        PayUtils.Companion.weixinMiniProgramPay(model, this);
                        return;
                    }
                    Map<String, String> map = new HashMap<>();
                    map.put("Referer", model.getD().getRule_url());
                    mWeiXinHeadr = model.getD().getRule_url();
                    if (!TextUtils.isEmpty(model.getD().getCode_url())) {
                        initWebView();
                        showDoing("", null);
                        mWebView.loadUrl(model.getD().getCode_url(), map);
                        if (mHandler != null){
                            mHandler.sendEmptyMessageDelayed(HnConstants.Setting.RECHARGE_WEB_WAIT,10 *1000);
                        }
                    } else {
                        HnToastUtils.showCenterToast( HnUiUtils.getString(R.string.recharge_id_is_invalid));
                    }
                } else {
                    HnToastUtils.showCenterToast( model.getC() + ":" + model.getM());
                }
            } else {
                if (model.getD() != null) {
                    rechargeWx(model.getD());
                } else {
                    HnToastUtils.showCenterToast( HnUiUtils.getString(R.string.recharge_id_is_invalid));
                }
            }
        }

    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mRechargeBiz == null) return;
        done();
        if (mRechargeBiz.RechargeList.equals(type)) {
            HnToastUtils.showCenterToast( msg);
        } else {
            HnWriteLogSDCard.writeLog("充值", "接口requestFail", null);
            setTipDialog(msg, HnTipDialog.Builder.ICON_TYPE_FAIL);
        }

    }


    /**
     * 初始化webview
     */
    private void initWebView() {
        if(mWebView!=null)return;
        mWebView = new WebView(this);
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
                if (isFinishing()) return;
                super.onProgressChanged(view, newProgress);
                if (newProgress > 80) {
                    if (mHandler != null){
                        mHandler.removeMessages(HnConstants.Setting.RECHARGE_WEB_WAIT);
                    }
                }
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
                if (isFinishing()) return false;

                if (mHandler != null){
                    mHandler.removeMessages(HnConstants.Setting.RECHARGE_WEB_WAIT);
                }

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
                    PayTask task = new PayTask(HnRechargeDiamondActivity.this);
                    boolean isIntercepted = task.payInterceptorWithUrl(url, true, new H5PayCallback() {
                        @Override
                        public void onPayResult(final H5PayResultModel result) {
                            final String url = result.getReturnUrl();
                            if (!TextUtils.isEmpty(url)) {
                                HnRechargeDiamondActivity.this.runOnUiThread(new Runnable() {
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

    private void rechargeAli(final String order) {
        Runnable payRunnable = new Runnable() {

            @Override
            public void run() {
                PayTask alipay = new PayTask(HnRechargeDiamondActivity.this);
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


    //微信付款成功事件
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEvent(HnWeiXinPayEvent event) {
        if (event.result) {
            if (isFinishing()) return;
            HnToastUtils.showToastShort(HnUiUtils.getString(R.string.recharge_success));
            payOk(false);
        }
    }

    //微信付款成功事件
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEvent(EventBusBean event) {
        if (HnConstants.EventBus.BuyRechargeSuccess.equals(event.getType())) {
            if (isFinishing()) return;
            payOk(true);
        }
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
                    payOk(false);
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
            }else if (HnConstants.Setting.RECHARGE_WEB_WAIT == msg.what) {
                if (isFinishing()) return;
                done();
                if (mWebView != null) mWebView.stopLoading();
                HnToastUtils.showCenterToast("支付异常，请重试");
            }else if (msg.what == SHOW_FIRST_RECHARGE_DIALOG){
                if (TextUtils.isEmpty(HnUserControl.getInstance().getDeviceRechargeUrl())){
                    return;
                }
                if (!DataTimeUtils.IsToday(HnPrefUtils.getLong(HnConstants.Setting.FIRST_RECHARGE_ACTIVITY, 0))) {
                    if (isFinishing())
                        return;
                    HnPrefUtils.setLong(HnConstants.Setting.FIRST_RECHARGE_ACTIVITY, (System.currentTimeMillis() / 1000));
                    HnFirstRechargeNewDialog
                            .newInstance()
                            .show(getSupportFragmentManager(),"");
                }
            }
        }
    };

    private void payOk(boolean ischange) {
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                destroyWeb();
                showDoing("", null);
                HnUserControl.getInstance().getProfile(new HnUserControl.OnUserInfoListener() {
                    @Override
                    public void onSuccess(String uid, HnLoginModel model, String response) {
                        if (isFinishing()) return;
                        if (mTvCoinNum != null){
                            mTvCoinNum.setText(HnUserControl.getInstance().getUserDiamond());
                        }
                        try {
                            if (have_jump_url){
                                mHandler.removeMessages(SHOW_FIRST_RECHARGE_DIALOG);
                            }
                            if (have_jump_url&&ischange && !TextUtils.isEmpty(jump_url)){
                                HnWebActivity.luncher(HnRechargeDiamondActivity.this,"抽奖",jump_url,HnWebActivity.Other);
                            }
                        }catch (Exception e){ }
                    }

                    @Override
                    public void onError(int errCode, String msg) {

                    }
                });

                if (mRechargeBiz != null && ischange)
                    getInitData();
                else done();
            }
        });

    }

    @Override
    protected void onResume() {
        super.onResume();
        if (mTvCoinNum != null) mTvCoinNum.setText(HnUserControl.getInstance().getUserDiamond());
        done();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        destroyWeb();
        EventBus.getDefault().unregister(this);
    }

    private void destroyWeb(){
        if (mWebView != null) {
            mWebView.loadDataWithBaseURL(null, "", "text/html", "utf-8", null);
            mWebView.clearHistory();
            ViewGroup parent = (ViewGroup) mWebView.getParent();
            if (parent != null) {
                parent.removeView(mWebView);
            }
            mWebView.destroy();
            mWebView = null;
        }
    }
}
