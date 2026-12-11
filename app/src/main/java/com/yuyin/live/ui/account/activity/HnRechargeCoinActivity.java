package com.yuyin.live.ui.account.activity;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.GridLayoutManager;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.alipay.sdk.app.H5PayCallback;
import com.alipay.sdk.app.PayTask;
import com.alipay.sdk.util.H5PayResultModel;
import com.google.gson.Gson;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.base.adapter.OnItemClickListener;
import com.hn.library.config.HnConstants;
import com.hn.library.config.HnUrl;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.dialog.TxBaseDialogCallBack;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.recycler.HnMeaRecyclerView;
import com.hn.library.utils.ClipBoardUtil;
import com.hn.library.utils.DataTimeUtils;
import com.hn.library.utils.HnCommonUtil;
import com.hn.library.utils.HnIsInstallThirdAppUtil;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnSystemUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.writelog.HnWriteLogSDCard;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.event.HnWeiXinPayEvent;
import com.reslibrarytwo.model.HnLoginModel;
import com.reslibrarytwo.model.HnRechargeCoinModel;
import com.reslibrarytwo.model.HnRechargeModel;
import com.tencent.mm.opensdk.modelpay.PayReq;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnRechargeBiz;
import com.yuyin.live.biz.PayUtils;
import com.yuyin.live.ui.account.dailog.HnFirstRechargeNewDialog;
import com.yuyin.live.ui.account.dailog.HnRechargeLimitDialog;
import com.yuyin.live.ui.account.dailog.HnRechargeRuleDialog;
import com.yuyin.live.ui.account.dailog.HnRechargeSelectTypeDialog;
import com.yuyin.live.ui.account.dailog.HnRechargeTaoBaoCopyIdDialog;
import com.yuyin.live.ui.account.model.HnRechargeAllSdkModel;
import com.yuyin.live.ui.account.model.HnRechargeCoinMsgModel;
import com.yuyin.live.ui.account.model.HnRechargeMsgModel;
import com.yuyin.live.ui.account.model.PayResult;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;
import com.yuyin.live.ui.web.HnWebActivity;
import com.yuyin.live.ui.web.HnWebServiceActivity;
import com.yuyin.live.utils.VivoNotifyUtils;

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
@Route(path = "/main/HnRechargeCoinActivity", group = "app")
public class HnRechargeCoinActivity extends BaseActivity implements BaseRequestStateListener {
    private static final int SDK_PAY_FLAG = 1;
    private static final int SHOW_FIRST_RECHARGE_DIALOG = 22;//显示首冲弹窗
    private static final String DOUYIN_H5_REFERER = "https://srv2-api.wanyou.chat";

    @BindView(R.id.mTvTitleName)
    TextView mTvTitleName;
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
    @BindView(R.id.mTvRecharge)
    TextView mTvRecharge;
    @BindView(R.id.mFrame)
    FrameLayout mFrame;
    @BindView(R.id.mViewTop)
    View mViewTop;

    @BindView(R.id.wayRecyclerView)
    HnMeaRecyclerView wayRecyclerView;
    private CommRecyclerAdapter wayAdapter;
    private int mWaySelectItem = -1;


    @BindView(R.id.ivCheckPolicy)
    CheckBox ivCheckPolicy;
    @BindView(R.id.emptyType_tips)
    View emptyType_tips;
    @BindView(R.id.emptyCoin_tips)
    View emptyCoin_tips;
//    @BindView(R.id.channelGroupLayout)
//    LinearLayout channelGroupLayout;
    List<TextView> channelViews = new ArrayList<>();

    private HnRechargeCoinModel.DBean mBean;
    private CommRecyclerAdapter mAdapter;
    private List<HnRechargeCoinModel.DBean.Goods> mData = new ArrayList<>();
    private HnRechargeCoinModel.DBean.Goods mSelectGoods;
    private HnRechargeCoinModel.DBean.PayWay ways ;
    private HnRechargeBiz mRechargeBiz;
    private int mSelectItem = -1;

    private String mWeiXinHeadr;
    private String mH5Referer;

    private WebView mWebView;

    private boolean have_jump_url = false;
    private String jump_url = "";
    private String mRechargeType = "";


    public static void luncher(Activity activity) {
        activity.startActivity(new Intent(activity, HnRechargeCoinActivity.class));
    }


    @Override
    public int getContentViewId() {
        return R.layout.activity_recharge;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        addLinearStatusBar(mViewTop);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        setImmersionStatue();
        setShowTitleBar(false);
        setContentLayoutColor(R.color.main_color);

        mRechargeBiz = new HnRechargeBiz(this);
        mRechargeBiz.setListener(this);

        initAdapter();

        mTvTitleName.setText(String.format(getString(R.string.mine_my_coin), HnAppConfigUtil.getCoinName()));
        mTvCoinName.setText(String.format(getString(R.string.mine_now_coin), HnAppConfigUtil.getCoinName()));

    }


    private void showPolicyDialog() {
        destroyWeb();
        HnRechargeRuleDialog.newInstance(HnUrl.RULE_RECHARGE)
                .setOnDialogClickListener(() -> {
                    initPolicy(true);
                })
                .show(getSupportFragmentManager(), "policy_dialog");
    }

    private void initPolicy(boolean isCheckPolicy) {
        ivCheckPolicy.setChecked(isCheckPolicy);

    }

    private void initAdapter() {
        mRecycler.setLayoutManager(new GridLayoutManager(this, 2));
        mRecycler.setHasFixedSize(true);
        mRecycler.setNestedScrollingEnabled(false);
        mAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mData.size()) return;

                holder.setTextViewText(R.id.numberTv, mData.get(position).getDiamond());
//                holder.setTextViewText(R.id.mTvCoinName, HnAppConfigUtil.getCoinName());
                holder.setTextViewText(R.id.priceTv, mData.get(position).getCurrency_symbol()+" " + mData.get(position).getFee());

                if(mSelectGoods!=null){
                    if (mData.get(position).getDiamond().equals(mSelectGoods.getDiamond()) ) {
                        holder.getView(R.id.root).setBackgroundResource(R.drawable.bg_wallet_recharge_s2);
                    } else {
                        holder.getView(R.id.root).setBackgroundResource(R.drawable.bg_wallet_recharge);
                    }
                }else {
                    if (mSelectItem == position) {
                        holder.getView(R.id.root).setBackgroundResource(R.drawable.bg_wallet_recharge_s2);

                    } else {
                        holder.getView(R.id.root).setBackgroundResource(R.drawable.bg_wallet_recharge);
                    }
                }
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_recharge;
            }

            @Override
            public int getItemCount() {
                if(mData.size()==0){
                    emptyCoin_tips.setVisibility(View.VISIBLE);
                }else {
                    emptyCoin_tips.setVisibility(View.GONE);
                }
                return mData.size();
            }
        };

        mRecycler.setAdapter(mAdapter);
        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                if (position >= mData.size() || position < 0) return;
                mSelectItem = position;
                mSelectGoods = mData.get(position);
                mAdapter.notifyDataSetChanged();
                mTvRecharge.setText(String.format(getString(R.string.recharge_now_num_money),  mData.get(position).getCurrency_symbol()+" ",mData.get(position).getFee()));
                if (!ivCheckPolicy.isChecked()) {
                    HnToastUtils.showCenterToast((R.string.please_read_and_agree_recharge_rule));
                    showPolicyDialog();
                    return;
                }
                destroyWeb();

                try {
//                    if (Integer.parseInt(mData.get(mSelectItem).getUser_recharge_combo_lottery_num()) > 0) {
//                        have_jump_url = true;
//                        if (mBean != null && mBean.getUser() != null) {
//                            jump_url = mBean.getUser().getDevice_first_recharge_url();
//                        }
//                    } else {
//                        have_jump_url = false;
//                    }
                } catch (Exception e) {
                    have_jump_url = false;
                }
            }
        });

    }
    private void wayAdapter(){
        wayRecyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        wayRecyclerView.setHasFixedSize(true);
        wayRecyclerView.setNestedScrollingEnabled(false);
        wayAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mBean.getPay_way_list().size()) return;
                FrescoImageView wayIcon = holder.getView(R.id.wayIcon);
                FrescoExtKt.setControllerDefUrl(wayIcon, mBean.getPay_way_list().get(position).getIcon());
                TextView wayName = holder.getView(R.id.wayName);
                wayName.setText(mBean.getPay_way_list().get(position).getWay_name());

                if (mWaySelectItem == position) {
                    holder.getView(R.id.root).setBackgroundResource(R.drawable.bg_wallet_recharge_s2);
                    ImageView stateIv = holder.getView(R.id.stateIv);
                    stateIv.setImageResource(R.drawable.icon_report_check);
                } else {
                    holder.getView(R.id.root).setBackgroundResource(R.drawable.bg_wallet_recharge);
                    ImageView stateIv = holder.getView(R.id.stateIv);
                    stateIv.setImageResource(R.drawable.icon_report_uncheck);
                }

            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.recharge_channel_item;
            }

            @Override
            public int getItemCount() {
                return mBean.getPay_way_list().size();
            }
        };

        wayRecyclerView.setAdapter(wayAdapter);
        wayAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                if (position >= mBean.getPay_way_list().size() || position < 0) return;
                mWaySelectItem = position;
                mRechargeType = mBean.getPay_way_list().get(position).getWay_id();
                mData.clear();
                mData.addAll(mBean.getPay_way_list().get(mWaySelectItem).getGoods_list());
                mTvRecharge.setText("立即支付");
                if(mSelectGoods!=null){
                    for (HnRechargeCoinModel.DBean.Goods data :mData) {
                        if(data.getDiamond().equals(mSelectGoods.getDiamond())){
                            mTvRecharge.setText(String.format(getString(R.string.recharge_now_num_money), mSelectGoods.getCurrency_symbol()+" ",mSelectGoods.getFee()));
                        }
                    }
                }
                if(wayAdapter!=null){
                    wayAdapter.notifyDataSetChanged();
                }
                if(mAdapter!=null){
                    mAdapter.notifyDataSetChanged();
                }
            }
        });
        mWaySelectItem = 0;
        mRechargeType = mBean.getPay_way_list().get(mWaySelectItem).getWay_id();
    }

    @Override
    public void getInitData() {
        if (mRechargeBiz != null) {
            mRechargeBiz.getRechargeCoinList();
        }

        if (HnUserControl.getInstance().isTouristUser()) {
            HnBindPhoneHintActivity.luncher(HnRechargeCoinActivity.this);
            return;
        }
    }


    @OnClick({R.id.mIvFinish, R.id.mTvDetail, R.id.mTvCoinBill, R.id.mTvPhoneNum, R.id.mTvRechargeServer, R.id.mTvRecharge})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mIvFinish:
                finish();
                break;
            case R.id.mTvDetail:
                HnCoinBillActivity.luncher(HnRechargeCoinActivity.this, true);

                break;
            case R.id.mTvRecharge:

                if (!ivCheckPolicy.isChecked()) {
                    HnToastUtils.showCenterToast((R.string.please_read_and_agree_recharge_rule));
                    showPolicyDialog();
                    return;
                }
                if (mSelectItem < 0 || mSelectItem >= mData.size()) {
                    HnToastUtils.showCenterToast((R.string.please_select_recharge_item));
                    return;
                }
                if (TextUtils.isEmpty(mRechargeType)) {
                    HnToastUtils.showCenterToast("请选择支付方式");
                    return;
                }

                destroyWeb();
                if (HnUserControl.getInstance().isTouristUser()) {
                    HnBindPhoneHintActivity.luncher(HnRechargeCoinActivity.this);
                    return;
                }
                mTvRecharge.setEnabled(false);
                mRechargeBiz.unifiedOrder(mSelectGoods.getId(), mRechargeType);
                break;
            case R.id.mTvRechargeServer:
                showPolicyDialog();
                break;
            case R.id.mTvCoinBill:
                openActivity(HnMyDotActivity.class);
                break;
            case R.id.mTvPhoneNum:
//                if (mBean == null || TextUtils.isEmpty(mBean.getConnect_phone())) return;
//                try {
//                    Intent intent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + mBean.getConnect_phone()));
//                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
//                    startActivity(intent);
//                } catch (Exception e) {
//                }
                HnWebServiceActivity.luncher(this, "常见问题", HnUserControl.getInstance().getCustomerServiceUrl(), HnWebActivity.Help);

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
//            VivoNotifyUtils.reportClick(this, VivoNotifyUtils.EVENT_PAY, getSelectPayAmount());

            HnRechargeCoinModel model = (HnRechargeCoinModel) obj;
            if (model.getD() != null && model.getD().getPay_way_list() != null && !model.getD().getPay_way_list().isEmpty()) {
                //是否已充值过
//                if (model.getD().getUser() != null) {
//                    if (model.getD().getUser().getUser_is_first_recharge().equals("Y")) {
//                        //没充过
//                        showPolicyDialog();
//                    } else {
//                        //充值过
//                        initPolicy(true);
//                    }
//                }

                mBean = model.getD();
                mData.clear();
                mData.addAll(model.getD().getPay_way_list().get(0).getGoods_list()); //重置类型和档位
                wayAdapter();
                if (mAdapter != null) mAdapter.notifyDataSetChanged();
                mTvPhoneNum.setText("在线客服");
                mTvWeixinNum.setText(mBean.getConnect_wechat());
                HnUserControl.getInstance().setUserCoin(mBean.getUser().getUser_coin());
                if (mTvCoinNum != null) mTvCoinNum.setText(mBean.getUser().getUser_coin());


                List<HnRechargeCoinModel.DBean.PayWay> payWay = model.getD().getPay_way_list();
                if (payWay == null || payWay.isEmpty()) {
                    emptyType_tips.setVisibility(View.VISIBLE);
                    mTvRecharge.setEnabled(false);
                    mTvRecharge.setBackground(getDrawable(R.drawable.shape_main_max_normal));
                } else {
                    emptyType_tips.setVisibility(View.GONE);
                    mTvRecharge.setEnabled(true);
                    mTvRecharge.setBackground(getDrawable(R.drawable.shape_main_max));

                }

            }else {
                emptyType_tips.setVisibility(View.VISIBLE);
                emptyCoin_tips.setVisibility(View.VISIBLE);
            }
        } else if (mRechargeBiz.RechargeUnion.equals(type)){
            resetButton();
            HnRechargeCoinMsgModel model = (HnRechargeCoinMsgModel) obj;
            if (model.getD() == null || TextUtils.isEmpty(model.getD().getPay_data())) {
                HnToastUtils.showCenterToast((R.string.recharge_id_is_invalid));
                return;
            }
            VivoNotifyUtils.reportClick(this, VivoNotifyUtils.EVENT_PAY, getSelectPayAmount());
//            if ("Y".equals(model.getD().getToday_agreement())) {
//                showBigRRechargeUrlDialog(false, model, rechargeMode);
//            } else

//            if (PAY_WAY_ALIPAY.equals(model.getD().getPay_model())){
//                goToAliRecharge(model, rechargeMode);
//            } else if (PAY_WAY_WECHAT.equals(model.getD().getPay_way())){
//                goToWxRecharge(model, rechargeMode);
//            } else {
//                unionPay(model);
//            }

            switch (model.getD().getPay_model()){
                case "H5":
                    PayUtils.Companion.startOutWebView(model.getD().getPay_data(), this);
                    break;
                case "INNER_H5":
                    innerH5(model);
                    break;
                case "ALIPAY_SDK":
                    rechargeAli(model.getD().getPay_data());
                    break;
                case "WXPAY_SDK":
                    rechargeWx(model.getD().getPay_data());
                    break;
                case "WXPAY_APPLET":
                    PayUtils.Companion.weixinMiniProgramPay(model.getD().getPay_data(), this);
                    break;
                case "ALIPAY_APPLET":
//                    rechargeAli(model.getD().getPay_data());
                    break;
                case "SHANDEV4_SDK":
                    PayUtils.Companion.sandPay(model.getD().getPay_data(), this);
                    break;
                case "DYPAY_SDK":
                case "DY_PAY_SDK":
                case "DOUYIN_SDK":
                case "DYPAY":
                    PayUtils.Companion.douyinPay(model.getD().getPay_data(), this);
                    break;
                default:
                    HnToastUtils.showCenterToast("暂不支持该支付方式");
                    break;
            }
        }

    }

    private void goToAliRecharge(HnRechargeMsgModel model, String rechargeMode) {
        if (HnConstants.Setting.RECHARGE_FORM.equals(rechargeMode) && model.getD() != null && model.getD().getData() != null) {
            String url = PayUtils.Companion.saveForm(model.getD().getData(), this);
            initWebView();
            showDoing("", null);
            mWebView.loadUrl(url);
            if (mHandler != null) {
                mHandler.sendEmptyMessageDelayed(HnConstants.Setting.RECHARGE_WEB_WAIT, 10 * 1000);
            }
            return;
        }
        if (HnConstants.Setting.RECHARGE_WEB_OUTER.equals(rechargeMode) && model.getD() != null && model.getD().getData() != null) {
            PayUtils.Companion.startOutWebView(model.getD().getData(), this);
            return;
        }
        if (!HnIsInstallThirdAppUtil.checkAliPayInstalled(this)) {
            HnToastUtils.showCenterToast( "请先安装支付宝客户端");
            return;
        }
        HnWriteLogSDCard.writeLog("充值", "支付宝接口success", null);
//        if (PayUtils.Companion.tryStartAlipay(model, this)) {
//            return;
//        }

        if (!HnConstants.Setting.RECHARGE_APP.equals(rechargeMode)) {
            if (model.getD() != null) {
                if (!TextUtils.isEmpty(model.getD().getData())) {
                    initWebView();
                    showDoing("", null);
                    mWebView.loadUrl(model.getD().getData());
                    if (mHandler != null) {
                        mHandler.sendEmptyMessageDelayed(HnConstants.Setting.RECHARGE_WEB_WAIT, 10 * 1000);
                    }
                } else {
                    HnToastUtils.showCenterToast((R.string.recharge_id_is_invalid));
                }
            } else {
                HnToastUtils.showCenterToast(model.getC() + ":" + model.getM());
            }
        } else {
            if (model.getD() == null || TextUtils.isEmpty(model.getD().getData())) {
                HnToastUtils.showCenterToast((R.string.recharge_id_is_invalid));
            } else if (!TextUtils.isEmpty(model.getD().getData())) {
                rechargeAli(model.getD().getData());
            }
        }
    }

    private void innerH5(HnRechargeCoinMsgModel model){
        mH5Referer = DOUYIN_H5_REFERER;
        initWebView();
        loadUrlWithReferer(model.getD().getPay_data());
        showDoing("", null);
        if (mHandler != null) {
            mHandler.sendEmptyMessageDelayed(HnConstants.Setting.RECHARGE_WEB_WAIT, 10 * 1000);
        }

//        String payInfo = model.getD().getPay_data();
//        String payModel = model.getD().getPay_model();
//        if (HnConstants.Setting.RECHARGE_WEB.equals(payModel)) {
//            initWebView();
//            showDoing("", null);
//            if (mHandler != null) {
//                mHandler.sendEmptyMessageDelayed(HnConstants.Setting.RECHARGE_WEB_WAIT, 10 * 1000);
//            }
//            return;
//        }
//        if (HnConstants.Setting.RECHARGE_FORM.equals(payModel)){
//            String url = PayUtils.Companion.saveForm(payInfo, this);
//            initWebView();
//            showDoing("", null);
//            mWebView.loadUrl(url);
//            if (mHandler != null) {
//                mHandler.sendEmptyMessageDelayed(HnConstants.Setting.RECHARGE_WEB_WAIT, 10 * 1000);
//            }
//            return;
//        }
//        PayUtils.Companion.startOutWebView(payInfo, this);
    }

    private void goToWxRecharge(HnRechargeMsgModel model, String rechargeMode) {
        if (HnConstants.Setting.RECHARGE_FORM.equals(rechargeMode) && model.getD() != null && model.getD().getCode_url() != null) {
            String url = PayUtils.Companion.saveForm(model.getD().getCode_url(), this);
            initWebView();
            showDoing("", null);
            mWebView.loadUrl(url);
            if (mHandler != null) {
                mHandler.sendEmptyMessageDelayed(HnConstants.Setting.RECHARGE_WEB_WAIT, 10 * 1000);
            }
            return;
        }
        if (HnConstants.Setting.RECHARGE_WEB_OUTER.equals(rechargeMode) && model.getD() != null && model.getD().getCode_url() != null) {
            PayUtils.Companion.startOutWebView(model.getD().getCode_url(), this);
            return;
        }
        if (!HnIsInstallThirdAppUtil.isWeixinAvilible(this)) {
            HnToastUtils.showCenterToast( "请先安装微信客户端");
            return;
        }
        HnWriteLogSDCard.writeLog("充值", "微信接口success", null);
//        if (PayUtils.Companion.tryStartWeixin(model, this)) {
//            return;
//        }

        if (!HnConstants.Setting.RECHARGE_APP.equals(rechargeMode)) {
            if (model.getD() != null) {
                if (HnConstants.Setting.RECHARGE_MINIPROGRAM.equals(rechargeMode)){
//                    PayUtils.Companion.weixinMiniProgramPay(model, this);
                    return;
                }
                Map<String, String> map = new HashMap<>();
                map.put("Referer", model.getD().getRule_url());
                mWeiXinHeadr = model.getD().getRule_url();
                if (!TextUtils.isEmpty(model.getD().getCode_url())) {
                    initWebView();
                    showDoing("", null);
                    mWebView.loadUrl(model.getD().getCode_url(), map);
                    if (mHandler != null) {
                        mHandler.sendEmptyMessageDelayed(HnConstants.Setting.RECHARGE_WEB_WAIT, 10 * 1000);
                    }
                } else {
                    HnToastUtils.showCenterToast(HnUiUtils.getString(R.string.recharge_id_is_invalid));
                }
            } else {
                HnToastUtils.showCenterToast(model.getC() + ":" + model.getM());
            }
        } else {
            if (model.getD() != null) {
//                rechargeWx(model.getD());
            } else {
                HnToastUtils.showCenterToast(HnUiUtils.getString(R.string.recharge_id_is_invalid));
            }
        }
    }

    private void showBigRRechargeUrlDialog(boolean isWx, HnRechargeMsgModel model, String rechargeMode) {
        HnRechargeLimitDialog.newInstance().setCallBack(new TxBaseDialogCallBack() {
            @Override
            public void callBack(String type, String other, Object obj) {
                if ("2".equals(type)) {
                    destroyWeb();
                    if(TextUtils.isEmpty(model.getD().getRecharge_agreement_url())){
                        model.getD().setRecharge_agreement_url(HnUrl.BIG_RECHARGE_AGREEMENT);
                    }
                    HnRechargeRuleDialog.newInstance(model.getD().getRecharge_agreement_url())
                            .show(getSupportFragmentManager(), "policy_dialog");
                } else if ("1".equals(type)) {
                    if (isWx) {
                        goToWxRecharge(model, rechargeMode);
                    } else {
                        goToAliRecharge(model, rechargeMode);
                    }
                    mRechargeBiz.setRechargeLimit(true);
                } else {
                    mRechargeBiz.setRechargeLimit(false);
                }
            }
        }).show(getSupportFragmentManager());
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mRechargeBiz == null) return;
        done();
        if (mRechargeBiz.RechargeUnion.equals(type) || mRechargeBiz.RechargeAli.equals(type) || mRechargeBiz.RechargeWx.equals(type)) {
            resetButton();
        }
        if (HnServiceErrorUtil.NEED_REAL_NAME != code) {
            setTipDialog(msg, HnTipDialog.Builder.ICON_TYPE_FAIL);

        } else {
            HnToastUtils.showCenterToast(msg);
        }

    }

    /**延迟两秒后充值按钮可点击*/
    private void resetButton() {
        if (mTvRecharge == null) return;
        mHandler.postDelayed(() -> {
            mTvRecharge.setEnabled(true);
        }, 2000);
    }

    /**
     * 初始化webview
     */
    private void initWebView() {
        if (mWebView != null) return;
        mWebView = new WebView(this);
        mWebView.setLayoutParams(new FrameLayout.LayoutParams
                (FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT));
        mFrame.addView(mWebView);
        //如果访问的页面中有Javascript，则webview必须设置支持Javascript
        mWebView.getSettings().setJavaScriptEnabled(true);
        mWebView.getSettings().setDomStorageEnabled(true);
        mWebView.getSettings().setAllowContentAccess(true);
        mWebView.getSettings().setAllowFileAccess(true);
        mWebView.getSettings().setCacheMode(WebSettings.LOAD_NO_CACHE);
        mWebView.getSettings().setDefaultTextEncodingName("UTF-8");
        mWebView.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
        mWebView.setWebChromeClient(new WebChromeClient() {

            @Override
            public void onProgressChanged(WebView view, int newProgress) {
                if (isFinishing()) return;
                super.onProgressChanged(view, newProgress);
                if (newProgress > 80) {
                    if (mHandler != null) {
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

                if (mHandler != null) {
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
                    PayTask task = new PayTask(HnRechargeCoinActivity.this);
                    boolean isIntercepted = task.payInterceptorWithUrl(url, true, new H5PayCallback() {
                        @Override
                        public void onPayResult(final H5PayResultModel result) {
                            final String url = result.getReturnUrl();
                            if (!TextUtils.isEmpty(url)) {
                                HnRechargeCoinActivity.this.runOnUiThread(new Runnable() {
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
                } else if (!TextUtils.isEmpty(mH5Referer)) {
                    loadUrlWithReferer(view, url);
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

    private void loadUrlWithReferer(String url) {
        if (mWebView != null) {
            loadUrlWithReferer(mWebView, url);
        }
    }

    private void loadUrlWithReferer(WebView webView, String url) {
        if (webView == null || TextUtils.isEmpty(url)) return;
        Map<String, String> extraHeaders = new HashMap<>();
        extraHeaders.put("Referer", mH5Referer);
        webView.loadUrl(url, extraHeaders);
    }

    private long getSelectPayAmount() {
        if (mSelectGoods == null || TextUtils.isEmpty(mSelectGoods.getFee())) return -1;
        try {
            return Math.round(Double.parseDouble(mSelectGoods.getFee()) * 100);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private void rechargeAli(final String order) {
        Runnable payRunnable = new Runnable() {

            @Override
            public void run() {
                PayTask alipay = new PayTask(HnRechargeCoinActivity.this);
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

    private void rechargeWx(String payBean) {
        HnRechargeAllSdkModel model = new Gson().fromJson(payBean, HnRechargeAllSdkModel.class);
        //appId
        String appid = model.getAppid();
        //随机字符串
        String noncestr = model.getNoncestr();
        //扩展字段
        String packageX = model.getPackageX();
        //微信返回的支付交易会话ID
        String partnerid = model.getPartnerid();
        String prepayid = model.getPrepayid();
        //时间戳
        String timestamp = model.getTimestamp() + "";
        //签名
        String sign = model.getSign();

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
            } else if (HnConstants.Setting.RECHARGE_WEB_WAIT == msg.what) {
                if (isFinishing()) return;
                done();
                if (mWebView != null) mWebView.stopLoading();
                HnToastUtils.showCenterToast("支付异常，请重试");
            } else if (msg.what == SHOW_FIRST_RECHARGE_DIALOG) {
                if (TextUtils.isEmpty(HnUserControl.getInstance().getDeviceRechargeUrl())) {
                    return;
                }
                if (!DataTimeUtils.IsToday(HnPrefUtils.getLong(HnConstants.Setting.FIRST_RECHARGE_ACTIVITY, 0))) {
                    if (isFinishing())
                        return;
                    HnPrefUtils.setLong(HnConstants.Setting.FIRST_RECHARGE_ACTIVITY, (System.currentTimeMillis() / 1000));
                    HnFirstRechargeNewDialog
                            .newInstance()
                            .show(getSupportFragmentManager(), "");
                }
            }
        }
    };

    private void payOk(boolean ischange) {
        if (isFinishing()) return;
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                destroyWeb();
                showDoing("", null);
                HnUserControl.getInstance().getProfile(new HnUserControl.OnUserInfoListener() {
                    @Override
                    public void onSuccess(String uid, HnLoginModel model, String response) {
                        if (isFinishing()) return;
                        if (mTvCoinNum != null) {
                            mTvCoinNum.setText(HnUserControl.getInstance().getUserCoin());
                        }
                        try {
                            if (have_jump_url) {
                                mHandler.removeMessages(SHOW_FIRST_RECHARGE_DIALOG);
                            }
                            if (have_jump_url && ischange && !TextUtils.isEmpty(jump_url)) {
                                HnWebActivity.luncher(HnRechargeCoinActivity.this, "抽奖", jump_url, HnWebActivity.Other);
                            }
                        } catch (Exception e) {
                        }
                    }

                    @Override
                    public void onError(int errCode, String msg) {

                    }
                });

                if (mRechargeBiz != null && ischange) {
                    getInitData();
                } else done();
            }
        });

    }

    @Override
    protected void onResume() {
        super.onResume();
        if (mTvCoinNum != null) mTvCoinNum.setText(HnUserControl.getInstance().getUserCoin());
        done();
    }

    @Override
    protected void onPause() {
        super.onPause();
        done();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        mRechargeBiz = null;
        mHandler.removeCallbacksAndMessages(null);
        destroyWeb();
        EventBus.getDefault().unregister(this);
    }

    private void destroyWeb() {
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
        mH5Referer = null;
    }

}
