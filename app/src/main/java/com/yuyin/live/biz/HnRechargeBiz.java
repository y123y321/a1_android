package com.yuyin.live.biz;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnConstants;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnBillDetailModel;
import com.reslibrarytwo.model.HnBillModel;
import com.reslibrarytwo.model.HnRechargeCoinModel;
import com.reslibrarytwo.model.HnRechargeModel;
import com.yuyin.live.ui.account.model.HnRechargeCoinMsgModel;
import com.yuyin.live.ui.account.model.HnRechargeMsgModel;

/**
 * 首页接口类
 */

public class HnRechargeBiz {


    public final String RechargeList = "RechargeList";//充值列表
    public final String CoinBill = "CoinBill";//金币账单
    public final String CoinBillDetail = "CoinBillDetail";//金币账单详情
    public final String RechargeAli = "RechargeAli";//支付宝充值
    public final String RechargeWx = "RechargeWx";//微信充值
    public final String RechargeUnion = "RechargeUnion";


    private BaseActivity context;
    private BaseRequestStateListener listener;

    public HnRechargeBiz(BaseActivity context) {
        this.context = context;
    }

    public void setListener(BaseRequestStateListener listener) {
        this.listener = listener;
    }

    /**
     * 充值套餐
     */
    public void getRechargeList(String type) {
//        OkGo.<HnRechargeModel>post(NetConstant.setHttpUrl(HnUrl.USER_RECHARGE_INDEX))
        OkGo.<HnRechargeModel>post(NetConstant.setHttpUrl("/user/recharge/getCombo"))
                .params("category",type)
                .execute(new JsonCallback<HnRechargeModel>() {
                    @Override
                    public void onRequestSuccess(HnRechargeModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RechargeList, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RechargeList, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 充值套餐
     */
    public void getRechargeCoinList() {
        OkGo.<HnRechargeCoinModel>post(NetConstant.setHttpUrl("/payment/recharge/index"))
//                .params("category",type)
                .execute(new JsonCallback<HnRechargeCoinModel>() {
                    @Override
                    public void onRequestSuccess(HnRechargeCoinModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RechargeList, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RechargeList, errCode, msg);
                        }
                    }
                });
    }

    public void setRechargeLimit(boolean sure) {
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_RECHARGE_ORDEREVENT))
                .params("event_number",sure?"recharge_agree":"recharge_cancel")
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                    }
                });
    }

    /**
     * 金币流水
     */
    public void getCoinBill(int page, String type,boolean isCoin) {
        HnHashMap map = new HnHashMap();
        map.put("category", type);
        map.put("page", page + "");
        map.put("pagesize", "20");
        OkGo.<HnBillModel>post(NetConstant.setHttpUrl(isCoin?HnUrl.USER_PROFILE_COIN_LOG:HnUrl.USER_PROFILE_TECHNICIANCOIN_LOG))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnBillModel>() {
                    @Override
                    public void onRequestSuccess(HnBillModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(CoinBill, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(CoinBill, errCode, msg);
                        }
                    }
                });
    }
    /**
     * 金币流水详情
     */
    public void getCoinBillDetail( String id,boolean isCoin,int pos) {
        HnHashMap map = new HnHashMap();
        map.put("log_id", id);
        OkGo.<HnBillDetailModel>post(NetConstant.setHttpUrl(isCoin?HnUrl.USER_PROFILE_COIN_LOG_DETAIL:HnUrl.USER_PROFILE_TECHNICIANCOIN_LOG_DETAIL))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnBillDetailModel>() {
                    @Override
                    public void onRequestSuccess(HnBillDetailModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(CoinBillDetail, pos+"", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(CoinBillDetail, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 支付宝充值
     */
    public void rechargeALi(String id) {
        HnHashMap map = new HnHashMap();
        map.put("recharge_combo_id", id);
//        map.put("trade_type", HnConstants.Setting.RECHARGE_APP);//允许值: 'APP', 'MWEB'

        OkGo.<HnRechargeMsgModel>post(NetConstant.setHttpUrl(HnUrl.USER_RECHARGE_ZFB))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnRechargeMsgModel>() {
                    @Override
                    public void onRequestSuccess(HnRechargeMsgModel model, String response) {
                        if (listener != null) {
                            String payModel = model != null && model.getD() != null ? model.getD().getPay_model() : null;
                            listener.requestSuccess(RechargeAli, payModel, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RechargeAli, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 微信充值
     */
    public void rechargeWx(String id) {
        HnHashMap map = new HnHashMap();
        map.put("recharge_combo_id", id);
//        map.put("trade_type", rechargeMode);//允许值: 'APP', 'MWEB'

        OkGo.<HnRechargeMsgModel>post(NetConstant.setHttpUrl(HnUrl.USER_RECHARGE_WX))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnRechargeMsgModel>() {
                    @Override
                    public void onRequestSuccess(HnRechargeMsgModel model, String response) {
                        if (listener != null) {
                            String payModel = model != null && model.getD() != null ? model.getD().getPay_model() : null;
                            listener.requestSuccess(RechargeWx, payModel, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RechargeWx, errCode, msg);
                        }
                    }
                });
    }

    public void rechargeUnion(String id, String way){
        HnHashMap map = new HnHashMap();
        map.put("recharge_combo_id", id);
        map.put("pay_way", way);
        OkGo.<HnRechargeMsgModel>post(NetConstant.setHttpUrl("/user/recharge/pay"))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnRechargeMsgModel>() {
                    @Override
                    public void onRequestSuccess(HnRechargeMsgModel model, String response) {
                        if (listener != null) {
                            String payModel = model != null && model.getD() != null ? model.getD().getPay_model() : null;
                            listener.requestSuccess(RechargeUnion, payModel, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RechargeUnion, errCode, msg);
                        }
                    }
                });
    }

    public void unifiedOrder(String id, String way){ //下单接口
        HnHashMap map = new HnHashMap();
        map.put("wayCode", way);
        map.put("comboId", id);
        OkGo.<HnRechargeCoinMsgModel>post(NetConstant.setHttpUrl("/payment/recharge/unifiedOrder"))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnRechargeCoinMsgModel>() {
                    @Override
                    public void onRequestSuccess(HnRechargeCoinMsgModel model, String response) {
                        if (listener != null) {
                            String payModel = model != null && model.getD() != null ? model.getD().getPay_model() : null;
                            listener.requestSuccess(RechargeUnion, payModel, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RechargeUnion, errCode, msg);
                        }
                    }
                });
    }


    /**
     * 陪玩下单支付宝充值
     */
    public void rechargeALiSkill(String money, String orderId) {
        OkGo.<HnRechargeMsgModel>post(NetConstant.setHttpUrl(HnUrl.USER_RECHARGE_ZFB))
                .params("custom_coin_category", "technician_coin")
                .params("custom_money", money)
                .params("technician_order_id", orderId)
//                .params("trade_type", rechargeMode)////允许值: 'APP', 'MWEB'
                .isMultipart(true)
                .execute(new JsonCallback<HnRechargeMsgModel>() {
                    @Override
                    public void onRequestSuccess(HnRechargeMsgModel model, String response) {
                        if (listener != null) {
                            String payModel = model != null && model.getD() != null ? model.getD().getPay_model() : null;
                            listener.requestSuccess(RechargeAli, payModel, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RechargeAli, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 陪玩订单微信充值
     */
    public void rechargeWxSkill(String money, String orderId) {
        OkGo.<HnRechargeMsgModel>post(NetConstant.setHttpUrl(HnUrl.USER_RECHARGE_WX))
                .params("custom_coin_category", "technician_coin")
                .params("custom_money", money)
                .params("technician_order_id", orderId)
//                .params("trade_type", rechargeMode)////允许值: 'APP', 'MWEB'
                .isMultipart(true)
                .execute(new JsonCallback<HnRechargeMsgModel>() {
                    @Override
                    public void onRequestSuccess(HnRechargeMsgModel model, String response) {
                        if (listener != null) {
                            String payModel = model != null && model.getD() != null ? model.getD().getPay_model() : null;
                            listener.requestSuccess(RechargeWx, payModel, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RechargeWx, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 陪玩币微信充值
     */
    public void rechargeWxTechnician(String money) {
        OkGo.<HnRechargeMsgModel>post(NetConstant.setHttpUrl(HnUrl.USER_RECHARGE_WX))
                .params("custom_coin_category", "technician_coin")
                .params("custom_money", money)
//                .params("trade_type", rechargeMode)////允许值: 'APP', 'MWEB'
                .isMultipart(true)
                .execute(new JsonCallback<HnRechargeMsgModel>() {
                    @Override
                    public void onRequestSuccess(HnRechargeMsgModel model, String response) {
                        if (listener != null) {
                            String payModel = model != null && model.getD() != null ? model.getD().getPay_model() : null;
                            listener.requestSuccess(RechargeWx, payModel, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RechargeWx, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 陪玩币金额支付宝充值
     */
    public void rechargeALiTechnician(String money) {
        OkGo.<HnRechargeMsgModel>post(NetConstant.setHttpUrl(HnUrl.USER_RECHARGE_ZFB))
                .params("custom_coin_category", "technician_coin")
                .params("custom_money", money)
//                .params("trade_type", rechargeMode)////允许值: 'APP', 'MWEB'
                .isMultipart(true)
                .execute(new JsonCallback<HnRechargeMsgModel>() {
                    @Override
                    public void onRequestSuccess(HnRechargeMsgModel model, String response) {
                        if (listener != null) {
                            String payModel = model != null && model.getD() != null ? model.getD().getPay_model() : null;
                            listener.requestSuccess(RechargeAli, payModel, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RechargeAli, errCode, msg);
                        }
                    }
                });
    }
}
