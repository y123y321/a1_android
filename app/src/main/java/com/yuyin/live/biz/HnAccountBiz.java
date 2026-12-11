package com.yuyin.live.biz;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.utils.HnToastUtils;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnBillDetailModel;
import com.reslibrarytwo.model.HnBonusLogModel;
import com.reslibrarytwo.model.HnDotEaringLogModel;
import com.reslibrarytwo.model.HnExchangeCoinLogModel;
import com.reslibrarytwo.model.HnExchangeCheckAnchorModel;
import com.reslibrarytwo.model.HnExchangeListModel;
import com.reslibrarytwo.model.HnExchangeSendDotModel;
import com.reslibrarytwo.model.HnStringModel;
import com.reslibrarytwo.model.HnWithDrawLogModel;
import com.reslibrarytwo.model.HnWithdrawServiceChargeModel;
import com.reslibrarytwo.model.WithdrawAccountModel;

import java.util.UUID;

/**
 * 首页接口类
 */

public class HnAccountBiz {
    //允许值: 'all(所有)', 'dot(收益)', 'cash(推广收益)', 'technician(陪玩币兑换玩柚)', 'coin_to_technician(玩柚兑换陪玩币)',
// 'dot_to_technician(金币兑换陪玩币)'
    public static final String ACCOUNT_DOT = "dot";//收益
    public static final String ACCOUNT_CASH = "cash";//推广收益
    public static final String ACCOUNT_TECHNICIAN = "technician";//陪玩币兑换玩柚
    public static final String ACCOUNT_COIN_TECHNICIAN = "coin_to_technician";//玩柚兑换陪玩币
    public static final String ACCOUNT_DOT_TECHNICIAN = "dot_to_technician";//金币兑换陪玩币

    public final String WithdrawYzm = "WithdrawYzm";//提现验证码
    public final String WithdrawAccount = "WithdrawAccount";//提现账号
    public final String WithdrawServiceCharge = "WithdrawServiceCharge";//提现服务费
    public final String Withdraw = "Withdraw";//提现
    public final String WithdrawLog = "WithdrawLog";//提现记录
    public final String DotEarningLog = "DotEarningLog";//礼物收益流水
    public final String DotEarningLogDetail = "DotEarningLogDetail";//礼物收益流水详情
    public final String CashEarningLog = "CashEarningLog";//推广收益流水
    public final String ExchangeCoinList = "ExchangeCoinList";//兑换金币列表

    public final String ExchangeSendCoin = "ExchangeSendCoin";//分发金币

    public final String ExchangeCoinAdd = "ExchangeCoinAdd";//兑换金币
    public final String ExchangeCoinLog = "ExchangeCoinLog";//兑换金币记录
    public final String CheckAnchor = "CheckAnchor";//校验分发主播
    public final String BonusLog = "BonusLog";//金币发放记录
    public final String MineDiscount = "MineDiscount";//我的优惠券


    private BaseRequestStateListener listener;

    public HnAccountBiz(BaseActivity context) {
    }

    public void setListener(BaseRequestStateListener listener) {
        this.listener = listener;
    }

    /**
     * 获取提现验证码
     */
    public void getWithDrawYzm(String phone) {
        HnHashMap map = null;
        if (phone != null) {
            map = new HnHashMap();
            map.put("withdraw_phone", phone);
        }
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.ACCOUNT_VERIFYCODE_WITHDRAW))
                .params(map)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(WithdrawYzm, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        HnToastUtils.showCenterToast(msg);
                        if (listener != null) {
                            listener.requestFail(WithdrawYzm, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 获取提现账号
     */
    public void getWithDrawAccount(String category) {
        HnHashMap map = new HnHashMap();
        map.put("account_category", category);
        OkGo.<WithdrawAccountModel>post(NetConstant.setHttpUrl(HnUrl.USER_WITHDRAW_ACCOUNT))
                .params(map)
                .execute(new JsonCallback<WithdrawAccountModel>() {
                    @Override
                    public void onRequestSuccess(WithdrawAccountModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(WithdrawAccount, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(WithdrawAccount, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 计算手续费
     */
    public void getWithDrawServiceCharge(String cash, String category, String channelId,String account_category) {
        HnHashMap map = new HnHashMap();
        map.put("cash", cash);
        map.put("category", category);
        map.put("account_category", account_category);
        map.put("withdraw_id", channelId);
        OkGo.<HnWithdrawServiceChargeModel>post(NetConstant.setHttpUrl(HnUrl.USER_WITHDRAW_CALCULATE_SERVICECHARGE))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnWithdrawServiceChargeModel>() {
                    @Override
                    public void onRequestSuccess(HnWithdrawServiceChargeModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(WithdrawServiceCharge, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(WithdrawServiceCharge, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 提现
     */
    public void withDraw(HnHashMap map) {
        if (listener != null) {
            listener.requesting();
        }

        OkGo.<HnWithdrawServiceChargeModel>post(NetConstant.setHttpUrl(HnUrl.USER_WITHDRAW_ADD))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnWithdrawServiceChargeModel>() {
                    @Override
                    public void onRequestSuccess(HnWithdrawServiceChargeModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(Withdraw, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(Withdraw, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 提现记录
     */
    public void getWithDrawLog(int page) {
        HnHashMap map = new HnHashMap();
        map.put("category", "all");
        map.put("page", page + "");
        map.put("pagesize", "20");
        OkGo.<HnWithDrawLogModel>post(NetConstant.setHttpUrl(HnUrl.USER_WITHDRAW_LOG))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnWithDrawLogModel>() {
                    @Override
                    public void onRequestSuccess(HnWithDrawLogModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(WithdrawLog, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(WithdrawLog, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 佣金流水
     */
    public void getDotEarningLog(int page, String type) {
        HnHashMap map = new HnHashMap();
        map.put("category", "all");//允许值: 'all(所有)', 'incr(增加)', 'desc(减少)'
        map.put("page", page + "");
        map.put("pagesize", "20");
        OkGo.<HnDotEaringLogModel>post(NetConstant.setHttpUrl("2".equals(type) ? HnUrl.USER_PROFILE_DOTLOG : HnUrl.USER_PROFILE_USERFROZENDOTLOG))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnDotEaringLogModel>() {
                    @Override
                    public void onRequestSuccess(HnDotEaringLogModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(DotEarningLog, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(DotEarningLog, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 佣金流水详情
     *
     * @param id
     * @param pos
     */
    public void getDotBillDetail(String id, int pos, String type) {
        HnHashMap map = new HnHashMap();
        map.put("log_id", id);
        OkGo.<HnBillDetailModel>post(NetConstant.setHttpUrl("2".equals(type) ? HnUrl.USER_PROFILE_DOTLOG_DETAIL : HnUrl.USER_PROFILE_USERFROZENDOTLOG_DETAIL))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnBillDetailModel>() {
                    @Override
                    public void onRequestSuccess(HnBillDetailModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(DotEarningLogDetail, pos + "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(DotEarningLogDetail, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 推广佣金流水
     */
    public void getCashEarningLog(int page) {
        HnHashMap map = new HnHashMap();
        map.put("category", "all");//允许值: 'all(所有)', 'incr(增加)', 'desc(减少)'
        map.put("page", page + "");
        map.put("pagesize", "20");
        OkGo.<HnDotEaringLogModel>post(NetConstant.setHttpUrl(HnUrl.USER_PROFILE_CASHLOG))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnDotEaringLogModel>() {
                    @Override
                    public void onRequestSuccess(HnDotEaringLogModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(CashEarningLog, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(CashEarningLog, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 金币发放记录
     */
    public void getBonusLog(int page) {
        HnHashMap map = new HnHashMap();
        map.put("page", page + "");
        map.put("pagesize", "20");
        OkGo.<HnBonusLogModel>post(NetConstant.setHttpUrl(HnUrl.USER_PROFILE_BONUSLOG))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnBonusLogModel>() {
                    @Override
                    public void onRequestSuccess(HnBonusLogModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(BonusLog, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(BonusLog, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 兑换金币列表
     * //允许值: 'all(所有)', 'dot(收益)', 'cash(推广收益)', 'technician(陪玩币兑换玩柚)', 'coin_to_technician(玩柚兑换陪玩币)', 'dot_to_technician(金币兑换陪玩币)'
     */
    public void getExchangeList(String type) {
        OkGo.<HnExchangeListModel>post(NetConstant.setHttpUrl(HnUrl.USER_EXCHANGE_INDEX))
                .params("category", type)
                .isMultipart(true)
                .execute(new JsonCallback<HnExchangeListModel>() {
                    @Override
                    public void onRequestSuccess(HnExchangeListModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(ExchangeCoinList, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(ExchangeCoinList, errCode, msg);
                        }
                    }
                });
    }


    //校验分发主播
    public void checkAnchor(String target_user_id) {
        OkGo.<HnExchangeCheckAnchorModel>post(NetConstant.setHttpUrl(HnUrl.USER_EXCHANGE_CHECK_ANCHOR))
                .params("target_user_id", target_user_id)
                .isMultipart(true)
                .execute(new JsonCallback<HnExchangeCheckAnchorModel>() {
                    @Override
                    public void onRequestSuccess(HnExchangeCheckAnchorModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(CheckAnchor, target_user_id, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(CheckAnchor, errCode, msg);
                        }
                    }
                });
    }




    public void sendDot(String target_user_id, String number, String category_id, String remark) {
        String idempotentKey = UUID.randomUUID().toString();
        OkGo.<HnExchangeSendDotModel>post(NetConstant.setHttpUrl(HnUrl.USER_SEND_DOT))
                .params("target_user_id", target_user_id )
                .params("number", number  )
                .params("category_id", category_id  )
                .params("remark", remark  )
                .params("idempotent_key", idempotentKey )

                .isMultipart(true)
                .execute(new JsonCallback<HnExchangeSendDotModel>() {
                    @Override
                    public void onRequestSuccess(HnExchangeSendDotModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(ExchangeSendCoin, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(ExchangeSendCoin, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 兑换金币
     */
    public void exchangeCoin(String id, long num) {
        if (listener != null) listener.requesting();
        HnHashMap map = new HnHashMap();
        map.put("combo_id", id);
        if (num > 0) {
            map.put("number", String.valueOf(num));
        }
        OkGo.<HnWithdrawServiceChargeModel>post(NetConstant.setHttpUrl(HnUrl.USER_EXCHANGE_ADD))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnWithdrawServiceChargeModel>() {
                    @Override
                    public void onRequestSuccess(HnWithdrawServiceChargeModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(ExchangeCoinAdd, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(ExchangeCoinAdd, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 兑换记录
     */
    public void getExchangeCoinLog(String type, int page) {
        HnHashMap map = new HnHashMap();
        map.put("category", type);
        map.put("page", page + "");
        map.put("pagesize", "20");
        OkGo.<HnExchangeCoinLogModel>post(NetConstant.setHttpUrl(HnUrl.USER_EXCHANGE_LOG))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnExchangeCoinLogModel>() {
                    @Override
                    public void onRequestSuccess(HnExchangeCoinLogModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(ExchangeCoinLog, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(ExchangeCoinLog, errCode, msg);
                        }
                    }
                });
    }


    /**
     * 我的优惠券
     */
    public void getMyDiscount(int page) {
        if (listener != null) {
            listener.requestSuccess(MineDiscount, "", null);
            return;
        }
        HnHashMap map = new HnHashMap();
        map.put("page", page + "");
        map.put("pagesize", "20");
        OkGo.<HnExchangeCoinLogModel>post(NetConstant.setHttpUrl(HnUrl.USER_EXCHANGE_LOG))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnExchangeCoinLogModel>() {
                    @Override
                    public void onRequestSuccess(HnExchangeCoinLogModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MineDiscount, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MineDiscount, errCode, msg);
                        }
                    }
                });
    }
}
