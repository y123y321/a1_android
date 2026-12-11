package com.yuyin.live.biz;

import android.app.Activity;
import android.text.TextUtils;

import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnConstants;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.utils.HnRegexUtils;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnUiUtils;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.bean.HnSkillUserFiveResponseBean;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnAcceptOrderModel;
import com.reslibrarytwo.model.HnChatSkillModel;
import com.reslibrarytwo.model.HnHeartbeatConfigModel;
import com.reslibrarytwo.model.HnMineSkillModel;
import com.reslibrarytwo.model.HnMySkillDetailModel;
import com.reslibrarytwo.model.HnNowCallEarUserGetModel;
import com.reslibrarytwo.model.HnOrderDetailModel;
import com.reslibrarytwo.model.HnOrderListModel;
import com.reslibrarytwo.model.HnOrderSubmitModel;
import com.reslibrarytwo.model.HnRoomSkillModel;
import com.reslibrarytwo.model.HnSelectSelectPriceModel;
import com.reslibrarytwo.model.HnSkillDotRankModel;
import com.reslibrarytwo.model.HnSkillGoldModel;
import com.reslibrarytwo.model.HnSkillLevelModel;
import com.reslibrarytwo.model.HnSkillLevelSuperData;
import com.reslibrarytwo.model.HnSkillMyBossModel;
import com.reslibrarytwo.model.HnSkillOrderCenterModel;
import com.reslibrarytwo.model.HnSkillOrderGetPriceModel;
import com.reslibrarytwo.model.HnSkillOrderPayResultModel;
import com.reslibrarytwo.model.HnSkillRankListModel;
import com.reslibrarytwo.model.HnSkillReadyReleaseOrderModel;
import com.reslibrarytwo.model.HnSkillSayHiToGoldModel;
import com.reslibrarytwo.model.HnSkillTopConsumerModel;
import com.reslibrarytwo.model.HnSkillTypeConfigModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.chat.model.HnOrderMessageModel;
import com.reslibrarytwo.model.HnOrderReasonModel;
import com.reslibrarytwo.model.HnSkillAllCateModel;
import com.reslibrarytwo.model.HnSkillCommentListModel;
import com.reslibrarytwo.model.HnSkillContributionRankModel;
import com.reslibrarytwo.model.HnSkillDetailModel;
import com.reslibrarytwo.model.HnSkillFilterModel;
import com.reslibrarytwo.model.HnSkillIncomeLogModel;
import com.reslibrarytwo.model.HnSkillTabModel;
import com.reslibrarytwo.model.HnSkillUserListModel;
import com.reslibrarytwo.model.HnOrderPrepareDetailModel;
import com.reslibrarytwo.model.HnStringModel;

/**
 * 首页接口类
 */

public class HnSkillBiz {
    public final String SkillCate = "skillCate";//分类
    public final String SkillCateAll = "SkillCateAll";//分类
    public final String SkillSearch = "SkillSearch";//分类
    public final String SkillUserList = "SkillUserList";//技能列表
    public final String SkillUserListFilter = "SkillUserListFilter";//技能列表筛选条件
    public final String SkillUserSkill = "SkillUserSkill";//用户技能
    public final String SkillUserSkillDetail = "SkillUserSkillDetail";//用户技能详情
    public final String SkillUserSkillComment = "SkillUserSkillComment";//用户技能评价
    public final String SkillMineManager = "SkillMineManager";//我的技能设置
    public final String SkillChangeOpenState = "SkillChangeOpenState";//我的技能开关
    public final String SkillMineSkillDetail = "SkillMineSkillDetail";//我的技能详情
    public final String SkillMineSkillChangePrice = "SkillMineSkillChangePrice";//修改价格
    public final String SkillMineSkillChange = "SkillMineSkillChange";//修改技能
    public final String SkillSetTopSkill = "SkillSetTopSkill";//设置主技能
    public final String SkillContributionRank = "SkillContributionRank";//贡献榜
    public final String SkillIncomeLog = "SkillIncomeLog";//收入明细
    public final String SkillPriceList = "SkillPriceList";//技能价格列表
    public final String SkillOrderLog = "SkillOrderLog";//订单记录
    public final String SkillChatInfo = "SkillChatInfo";//
    public final String SkillLevel = "SkillLevel";//技能等级


    public final String OrderReasonList = "OrderReasonList";//退款、申诉、 拒绝退款原因
    public final String OrderPrepareDetail = "OrderPrepareDetail";//准备下单详情
    public final String OrderAdd = "OrderAdd";//下单
    public final String OrderDetail = "OrderDetail";//订单详情
    public final String OrderRefuse = "OrderRefuse";//拒绝接单
    public final String OrderAccept = "OrderAccept";//接单
    public final String OrderSendStart = "OrderSendStart";//立即开始
    public final String OrderCancel = "OrderCancel";//取消订单
    public final String OrderAcceptStart = "OrderAcceptStart";//用户同意开始服务
    public final String OrderRefundStart = "OrderRefundStart";//用户拒绝开始服务
    public final String OrderUserConfirmFinish = "OrderUserConfirmFinish";//用户确认结果
    public final String OrderUserFinish = "OrderUserFinish";//用户确认结果
    public final String OrderUserRejectAccounting = "OrderUserRejectAccounting";//用户结算驳回
    public final String OrderAcceptRefund = "OrderAcceptRefund";//陪玩接受退款
    public final String OrderCancelRefund = "OrderCancelRefund";//取消退款
    public final String OrderApplyFinish = "OrderApplyFinish";//结束陪伴
    public final String OrderFiveResponse = "OrderFiveResponse";//5分钟响应状态变更
    public final String OrderLevel = "OrderLevel";//5分钟响应状态变更

    public final String OrderMessage = "OrderMessage";//派单消息

    public final String OrderMessageAdd = "OrderMessageAdd";//派单消息
    public final String OrderMessageSet = "OrderMessageSet";//派单消息设置
    public final String OrderPay = "OrderPay";//订单支付
    public final String SkillRankList = "SkillRankList";
    public final String SkillTopConsumerTop = "SkillTopConsumerTop";//技能金主九个头
    public final String SkillGoldList = "SkillGoldList";//首页-陪玩视角
    public final String SkillSayHiToGold = "SkillSayHiToGold";//打招呼
    public final String SkillDotRank = "SkillDotRank";//陪玩收益榜单
    public final String SkillTypeConfig = "SkillTypeConfig";//获取技能陪伴方式配置

    public final String SkillOrderReleaseReady = "SkillOrderReleaseReady";//准备派单
    public final String SkillOrderGetPrice = "SkillOrderGetPrice";//获取下单价格
    public final String SkillOrderPay = "SkillOrderPay";//支付派单
    public final String SkillAcceptOrder = "SkillAcceptOrder";//接受派单-抢单
    public final String SkillAcceptOrderUser = "SkillAcceptOrderUser";//确认选择接单的陪玩
    public final String SkillHeartbeatAcceptOrder = "SkillHeartbeatAcceptOrder";//接受心动信号派单-抢单
    public final String SkillOrderReleaseCenter = "SkillOrderReleaseCenter";//派单中心
    public final String SkillOrderBossList = "SkillOrderBossList";


    private BaseRequestStateListener listener;

    public HnSkillBiz() {
    }
    public HnSkillBiz(Activity context) {
    }

    public void setListener(BaseRequestStateListener listener) {
        this.listener = listener;
    }


    /**
     * 技能分类
     */
    public void getSkillCate() {
        OkGo.<HnSkillTabModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_SKILL_INDEX))
                .params("show_technician_avatar", "Y")
                .execute(new JsonCallback<HnSkillTabModel>() {
                    @Override
                    public void onRequestSuccess(HnSkillTabModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(SkillCate, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(SkillCate, errCode, msg);
                        }
                    }
                });

    }

    /**
     * 全部技能分类
     */
    public void getSkillCateAll(boolean isAuth) {
        getSkillCateAll(isAuth,false);
    }
    public void getSkillCateAll(boolean isAuth,boolean isServe) {
        HnHashMap param = new HnHashMap();
        param.put("category", isAuth ? "certification" : "default");
        if (isAuth) {
            param.put("heartbeat_signal", "Y");
        }
        OkGo.<HnSkillAllCateModel>post(NetConstant.setHttpUrl(HnUrl.V3_TECHNICIAN_SKILL_LIST))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnSkillAllCateModel>() {
                    @Override
                    public void onRequestSuccess(HnSkillAllCateModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(SkillCateAll, isServe?"Y":"N", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(SkillCateAll, errCode, isServe?"Y":"N");
                        }
                    }
                });

    }

    public void getSkillUserList(String cateId, int page) {
        getSkillUserList(cateId, page, null, HnConstants.ALLSEX, -1, -1);
    }

    /**
     * 技能达人列表
     */
    public void getSkillUserList(String cateId, int page, String sort_category, String gender_category,
                                 String user_online_flg, int min_price, int max_price, String flg) {
        HnHashMap map = new HnHashMap();
        map.put("skill_search_flg", flg);
        map.put("page", page + "");
        map.put("pagesize", "20");
        if ("-1".equals(cateId)) {
            map.put("recommend_flg", "Y");// 是否推荐 'Y', 'N'
        } else {
            map.put("skill_id", cateId);
            if (!TextUtils.isEmpty(sort_category))
                map.put("sort_category", sort_category);
            if (!TextUtils.isEmpty(gender_category))
                map.put("gender_category", gender_category);
            if (!TextUtils.isEmpty(user_online_flg))
                map.put("user_online_flg", user_online_flg);
            if (-1 != min_price)
                map.put("min_price", min_price + "");
            if (-1 != max_price)
                map.put("max_price", max_price + "");

        }
        OkGo.<HnSkillUserListModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_USER_LIST))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnSkillUserListModel>() {
                    @Override
                    public void onRequestSuccess(HnSkillUserListModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(SkillUserList, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(SkillUserList, errCode, msg);
                        }
                    }
                });



    }

    public void getSkillUserList(String cateId, int page, String sort_category, String gender_category,
                                 int min_price, int max_price) {
        HnHashMap map = new HnHashMap();

        map.put("page", page + "");
        map.put("pagesize", "20");
        if ("-1".equals(cateId)) {
            map.put("location", "recommend");// 是否推荐 'Y', 'N'
        } else {
            map.put("location", "skill");
            map.put("skill_id", cateId);
        }
        if (!TextUtils.isEmpty(sort_category))
            map.put("sort_category", sort_category);
        if (!TextUtils.isEmpty(gender_category))
            map.put("gender_category", gender_category);
        if (-1 != min_price)
            map.put("min_price", min_price + "");
        if (-1 != max_price)
            map.put("max_price", max_price + "");

        OkGo.<HnSkillUserListModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_USER_LIST_V2))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnSkillUserListModel>() {
                    @Override
                    public void onRequestSuccess(HnSkillUserListModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(SkillUserList, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(SkillUserList, errCode, msg);
                        }
                    }
                });

    }

    public void getSkillUserList(String cateId, int page, String lv, String sex,
                                 String other,boolean isHome) {
        HnHashMap map = new HnHashMap();

        map.put("page", page + "");
        if (!isHome){
            map.put("pagesize", "20");
        }
        if ("-1".equals(cateId)) {
            map.put("location", "recommend");// 是否推荐 'Y', 'N'
        } else {
            map.put("location", "skill");
            map.put("skill_id", cateId);
        }
        if (!TextUtils.isEmpty(sex))
            map.put("gender_category", sex);
        if (!TextUtils.isEmpty(lv))
            map.put("level", lv);
        if (!TextUtils.isEmpty(other))
            map.put("other", other);


        OkGo.<HnSkillUserListModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_USER_LIST_V2))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnSkillUserListModel>() {
                    @Override
                    public void onRequestSuccess(HnSkillUserListModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(SkillUserList, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(SkillUserList, errCode, msg);
                        }
                    }
                });

    }


    public void getSearchSkill(String key, int page) {
        HnHashMap map = new HnHashMap();
        map.put("search_key", key);
        map.put("page", page + "");
        map.put("pagesize", "20");
        OkGo.<HnSkillUserListModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_USER_SEARCH))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnSkillUserListModel>() {
                    @Override
                    public void onRequestSuccess(HnSkillUserListModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(SkillSearch, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(SkillSearch, errCode, msg);
                        }
                    }
                });

    }

    /**
     * 用户技能列表
     */
    public void getUserSkill(String userId) {
        OkGo.<HnSkillUserListModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_USER_INDEX))
                .params("to_user_id", userId)
                .isMultipart(true)
                .execute(new JsonCallback<HnSkillUserListModel>() {
                    @Override
                    public void onRequestSuccess(HnSkillUserListModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(SkillUserSkill, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(SkillUserSkill, errCode, msg);
                        }
                    }
                });

    }

    /**
     * 用户技能详情
     */
    public void getUserSkillDetail(String technician_id, String next) {
        OkGo.<HnSkillDetailModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_USER_DETAIL))
                .params("technician_id", technician_id)
                .isMultipart(true)
                .execute(new JsonCallback<HnSkillDetailModel>() {
                    @Override
                    public void onRequestSuccess(HnSkillDetailModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(SkillUserSkillDetail, next, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(SkillUserSkillDetail, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 获取接单评价
     *
     * @param mSkillId
     * @param mPage
     */
    public void getUserSkillComment(String commTip, String mSkillId, int mPage) {

        OkGo.<HnSkillCommentListModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_USER_EVALUATE))
                .params("page", mPage)
                .params("pagesize", "20")
                .params("technician_id", mSkillId)
                .params("evaluate_title", commTip)
                .execute(new JsonCallback<HnSkillCommentListModel>() {
                    @Override
                    public void onRequestSuccess(HnSkillCommentListModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(SkillUserSkillComment, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(SkillUserSkillComment, errCode, msg);
                        }
                    }
                });

    }


    /* * 获取贡献榜
     *
     * @param mUserId
     * @param mSkillId
     * @param mPage
     */
    public void getSkillContributionRank(int mPage) {
        OkGo.<HnSkillContributionRankModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_USER_MONTHGETRANK))
                .params("page", mPage + "")
                .params("pagesize", "20")
                .execute(new JsonCallback<HnSkillContributionRankModel>() {
                    @Override
                    public void onRequestSuccess(HnSkillContributionRankModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(SkillContributionRank, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(SkillContributionRank, errCode, msg);
                        }
                    }
                });

    }

    /**
     * 收入明细
     */
    public void getSkillIncomeLog(int mPage) {
        OkGo.<HnSkillIncomeLogModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_USER_DOTWATER))
                .params("page", mPage + "")
                .params("pagesize", "20")
                .isMultipart(true)
                .execute(new JsonCallback<HnSkillIncomeLogModel>() {
                    @Override
                    public void onRequestSuccess(HnSkillIncomeLogModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(SkillIncomeLog, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(SkillIncomeLog, errCode, msg);
                        }
                    }
                });

    }

    public static String SKILL_TYPE_CALL = "call";//连麦
    public static String SKILL_TYPE_VOICE = "voice";//文字+语音条
    /**
     * 技能价格列表
     */
    public void getSkillPriceList(String technician_id,boolean isWord) {
        OkGo.<HnSelectSelectPriceModel>post(NetConstant.setHttpUrl(HnUrl.V3_TECHNICIAN_USER_LEVEL_PRICE))
                .params("technician_id",technician_id)
                .params("accompany_type",isWord ? SKILL_TYPE_VOICE : SKILL_TYPE_CALL)
                .isMultipart(true)
                .execute(new JsonCallback<HnSelectSelectPriceModel>() {
                    @Override
                    public void onRequestSuccess(HnSelectSelectPriceModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(SkillPriceList, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(SkillPriceList, errCode, msg);
                        }
                    }
                });

    }


    /**
     * 接单记录
     */
    public void getSkillOrderLog(int mPage, boolean isReceiving, String orderStatus) {
        OkGo.<HnOrderListModel>post(NetConstant.setHttpUrl(isReceiving ? HnUrl.TECHNICIAN_ORDER_GETLIST : HnUrl.TECHNICIAN_ORDER_PAYLIST))
                .params("category", "all")
                .params("order_status", orderStatus)
                .params("page", mPage )
                .params("pagesize", "20")
                .isMultipart(true)
                .execute(new JsonCallback<HnOrderListModel>() {
                    @Override
                    public void onRequestSuccess(HnOrderListModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(SkillOrderLog, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(SkillOrderLog, errCode, "");
                        }
                    }
                });

    }

    /**
     * 退款、申诉、 拒绝退款原因
     */
    public void getRefuseRefundReason(String type) {
        OkGo.<HnOrderReasonModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_ORDER_CONFIGREASON))
                .params("category", type)
                .isMultipart(true)
                .execute(new JsonCallback<HnOrderReasonModel>() {
                    @Override
                    public void onRequestSuccess(HnOrderReasonModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(OrderReasonList, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(OrderReasonList, errCode, msg);
                        }
                    }
                });

    }

    /**
     * 用户技能筛选
     */
    public void getSkillFilter() {
        OkGo.<HnSkillFilterModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_USER_FILTERCONDITION))
                .execute(new JsonCallback<HnSkillFilterModel>() {
                    @Override
                    public void onRequestSuccess(HnSkillFilterModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(SkillUserListFilter, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(SkillUserListFilter, errCode, msg);
                        }
                    }
                });

    }

    /**
     * 准备下单信息
     */
    public void getOrderPrepareDetail(String technician_id) {
        OkGo.<HnOrderPrepareDetailModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_ORDER_PREPARE))
                .params("technician_id", technician_id)
                .isMultipart(true)
                .execute(new JsonCallback<HnOrderPrepareDetailModel>() {
                    @Override
                    public void onRequestSuccess(HnOrderPrepareDetailModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(OrderPrepareDetail, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(OrderPrepareDetail, errCode, msg);
                        }
                    }
                });

    }

    /**
     * 下单
     */
    public void addSkillOrder(String technician_id, String time, long order_number, String remark, String phone) {
        if (listener != null) {
            listener.requesting();
        }
        HnHashMap map = new HnHashMap();
        if (!TextUtils.isEmpty(phone) && !TextUtils.isEmpty(phone.trim())) {
            if (!HnRegexUtils.isMobileExact(phone.trim())) {
                if (listener != null) {
                    listener.requestFail(OrderAdd, HnServiceErrorUtil.PARAM_ERROR, HnUiUtils.getString(R.string.phone_account_true));
                }
                return;
            }
            map.put("user_phone", phone.trim());
        }
        map.put("order_time", time);
        map.put("technician_id", technician_id);
        map.put("order_number", order_number + "");
        if (!TextUtils.isEmpty(remark) && !TextUtils.isEmpty(remark.trim()))
            map.put("remark", remark);

        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_ORDER_ADD))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(OrderAdd, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(OrderAdd, errCode, msg);
                        }
                    }
                });

    }

    public void addSkillOrder(String technician_id, String skill_price_id, String remark, int orderNum) {
        if (listener != null) {
            listener.requesting();
        }
        HnHashMap map = new HnHashMap();

        map.put("technician_id", technician_id);
        map.put("skill_price_id", skill_price_id );
        map.put("order_count", orderNum + "");
        if (!TextUtils.isEmpty(remark) && !TextUtils.isEmpty(remark.trim()))
            map.put("remark", remark);
        OkGo.<HnOrderSubmitModel>post(NetConstant.setHttpUrl(HnUrl.V3_TECHNICIAN_ORDER_COMMITORDER))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnOrderSubmitModel>() {
                    @Override
                    public void onRequestSuccess(HnOrderSubmitModel model, String response) {
                        if(!TextUtils.isEmpty(model.getD().getUser_coin())){
                            HnUserControl.getInstance().setUserDiamond(model.getD().getUser_coin());
                        }
                        if (listener != null) {
                            listener.requestSuccess(OrderAdd, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(OrderAdd, errCode, msg);
                        }
                    }
                });

    }


    /**
     * 订单详情
     */
    public void getOrderDetail(String order_id) {
        getOrderDetail(order_id, -1);
    }

    public void getOrderDetail(String order_id, int pos) {
        OkGo.<HnOrderDetailModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_ORDER_DETAIL))
                .params("order_id", order_id)
                .isMultipart(true)
                .execute(new JsonCallback<HnOrderDetailModel>() {
                    @Override
                    public void onRequestSuccess(HnOrderDetailModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(OrderDetail, pos + "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(OrderDetail, pos, msg);
                        }
                    }
                });

    }

    /**
     * 拒绝接单
     */
    public void getOrderRefuse(String order_id,String refuse_reason) {
        getOrderRefuse(order_id, refuse_reason,-1);
    }

    public void getOrderRefuse(String order_id, String refuse_reason, int pos) {
        if (listener != null) {
            listener.requesting();
        }
        HnHashMap param = new HnHashMap();
        param.put("order_id",order_id);
        if (!TextUtils.isEmpty(refuse_reason)){
            param.put("refuse_reason",refuse_reason);
        }
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_ORDER_REFUSE))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(OrderRefuse, pos + "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(OrderRefuse, pos, msg);
                        }
                    }
                });

    }

    /**
     * 接单
     */
    public void getOrderAccept(String order_id) {
        getOrderAccept(order_id, -1);
    }

    public void getOrderAccept(String order_id, int pos) {
        if (listener != null) {
            listener.requesting();
        }
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_ORDER_ACCEPT))
                .params("order_id", order_id)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(OrderAccept, pos + "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(OrderAccept, pos, msg);
                        }
                    }
                });

    }

    /**
     * 开始服务
     */
    public void getOrderSendStart(String order_id) {
        getOrderSendStart(order_id, -1);
    }

    public void getOrderSendStart(String order_id, int pos) {
        if (listener != null) {
            listener.requesting();
        }
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_ORDER_SENDSTART))
                .params("order_id", order_id)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(OrderSendStart, pos + "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(OrderSendStart, pos, msg);
                        }
                    }
                });

    }

    /**
     * 开始服务
     */
    public void getOrderCancel(String order_id,String cancel_desc,boolean waitPay) {
        getOrderCancel(order_id, cancel_desc,waitPay,-1);
    }

    public void getOrderCancel(String order_id,String cancel_desc,boolean waitPay,int pos) {
        if (listener != null) {
            listener.requesting();
        }
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(waitPay?HnUrl.V3_TECHNICIAN_ORDER_CANCELWAITOAYORDER:HnUrl.TECHNICIAN_ORDER_CANCEL))
                .params("order_id", order_id)
                .params("cancel_desc", cancel_desc)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(OrderCancel, pos + "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(OrderCancel, errCode, msg);
                        }
                    }
                });

    }

    public void getOrderCancel(String order_id,String cancel_desc) {
        if (listener != null) {
            listener.requesting();
        }
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_ORDER_CANCEL))
                .params("order_id", order_id)
                .params("refuse_reason", cancel_desc)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(OrderCancel,   "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(OrderCancel, errCode, msg);
                        }
                    }
                });

    }

    /**
     * 用户同意开始服务
     */
    public void getOrderAcceptStart(String order_id) {
        getOrderAcceptStart(order_id, -1);
    }

    public void getOrderAcceptStart(String order_id, int pos) {
        if (listener != null) {
            listener.requesting();
        }
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_ORDER_ACCEPTSTART))
                .params("order_id", order_id)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(OrderAcceptStart, pos + "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(OrderAcceptStart, pos, msg);
                        }
                    }
                });

    }

    /**
     * 用户拒绝开始服务
     */
    public void getOrderRefundStart(String order_id) {
        getOrderRefundStart(order_id, -1);
    }

    public void getOrderRefundStart(String order_id, int pos) {
        if (listener != null) {
            listener.requesting();
        }
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_ORDER_REFUNDSTART))
                .params("order_id", order_id)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(OrderRefundStart, pos + "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(OrderRefundStart, pos, msg);
                        }
                    }
                });

    }

    /**
     * 用户确认结果
     */
    public void getOrderUserConfirmFinish(String order_id) {
        getOrderUserConfirmFinish(order_id, -1);
    }

    public void getOrderUserConfirmFinish(String order_id, int pos) {
        if (listener != null) {
            listener.requesting();
        }
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_ORDER_CONFIRMFINISH))
                .params("order_id", order_id)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(OrderUserConfirmFinish, pos + "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(OrderUserConfirmFinish, pos, msg);
                        }
                    }
                });

    }

    public void getOrderUserFinish(String order_id, int pos) {
        if (listener != null) {
            listener.requesting();
        }
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_ORDER_FINISH))
                .params("order_id", order_id)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(OrderUserFinish, pos + "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(OrderUserFinish, pos, msg);
                        }
                    }
                });

    }

    /**
     * 核算驳回
     */
    public void getOrderUserRejectAccounting(String order_id) {
        if (listener != null) {
            listener.requesting();
        }
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_ORDER_REJECTACCOUNTING))
                .params("order_id", order_id)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(OrderUserRejectAccounting, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(OrderUserRejectAccounting, errCode, msg);
                        }
                    }
                });

    }

    /**
     * 陪玩接受退款
     */
    public void getOrderAcceptRefund(String order_id) {
        if (listener != null) {
            listener.requesting();
        }
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_ORDER_ACCEPTREFUND))
                .params("order_id", order_id)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(OrderAcceptRefund, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(OrderAcceptRefund, errCode, msg);
                        }
                    }
                });

    }

    /**
     * 用户取消退款
     */
    public void getOrderCancelRefund(String order_id) {
        if (listener != null) {
            listener.requesting();
        }
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_ORDER_CANCELREFUND))
                .params("order_id", order_id)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(OrderCancelRefund, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(OrderCancelRefund, errCode, msg);
                        }
                    }
                });

    }

    /**
     * 我的技能
     */
    public void getMySkillManager() {
        OkGo.<HnMineSkillModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_USER_MYTECHNICIANLIST))
                .params("heartbeat_signal", "Y")
                .execute(new JsonCallback<HnMineSkillModel>() {
                    @Override
                    public void onRequestSuccess(HnMineSkillModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(SkillMineManager, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(SkillMineManager, errCode, msg);
                        }
                    }
                });

    }

    /**
     * 修改陪玩开关
     */
    public void getChangeSkillOpenState(String skillId, int pos) {
        OkGo.<HnStringModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_USER_CHANGEOPENTECHNICIAN))
                .params("technician_id", skillId)
                .isMultipart(true)
                .execute(new JsonCallback<HnStringModel>() {
                    @Override
                    public void onRequestSuccess(HnStringModel model, String response) {
                        if (listener != null) {
                            model.getD().setPos(pos);
                            listener.requestSuccess(SkillChangeOpenState, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(SkillChangeOpenState, pos, msg);
                        }
                    }
                });

    }

    /**
     * 陪玩技能详情
     */
    public void getMySkillDetail(String skillId) {
        OkGo.<HnMySkillDetailModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_USER_MYTECHNICIAN))
                .params("technician_id", skillId)
                .isMultipart(true)
                .execute(new JsonCallback<HnMySkillDetailModel>() {
                    @Override
                    public void onRequestSuccess(HnMySkillDetailModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(SkillMineSkillDetail, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(SkillMineSkillDetail, errCode, msg);
                        }
                    }
                });

    }

    /**
     * 修改技能价格
     */
    public void getMySkillChangePrice(String skillId, String price,String accompany_type) {
        if (listener != null) {
            listener.requesting();
        }
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_USER_PRICETECHNICIAN))
                .params("technician_id", skillId)
                .params("level", price)
                .params("accompany_type",accompany_type)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(SkillMineSkillChangePrice, price, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(SkillMineSkillChangePrice, errCode, msg);
                        }
                    }
                });

    }

    /**
     * 修改技能价格
     */
    public void getMySkillChange(String skillId, String voice, String voice_duration, String intro, String screenshot, String cover, String subtitle, String serviceContent) {
        if (listener != null) {
            listener.requesting();
        }
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_USER_UPDATETECHNICIAN))
                .params("technician_id", skillId)
                .params("voice", voice)
                .params("voice_duration", voice_duration)
                .params("intro", intro)
                .params("screenshot", screenshot)
                .params("cover", cover)
                .params("subtitle", subtitle)
                .params("service_info", serviceContent)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(SkillMineSkillChange, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(SkillMineSkillChange, errCode, msg);
                        }
                    }
                });

    }
    public void getMySkillChange(String skillId, String voice, String voice_duration, String intro, String tags,String imageSkillUrl) {
        if (listener != null) {
            listener.requesting();
        }
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_USER_UPDATETECHNICIAN))
                .params("screenshot", imageSkillUrl)
                .params("technician_id", skillId)
                .params("voice", voice)
                .params("voice_duration", voice_duration)
                .params("intro", intro)
                .params("tags", tags)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(SkillMineSkillChange, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(SkillMineSkillChange, errCode, msg);
                        }
                    }
                });

    }

    /**
     * 修改技能价格
     */
    public void getSetTopSkill(String skillId) {
        if (listener != null) {
            listener.requesting();
        }
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_USER_SETTOP))
                .params("technician_id", skillId)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(SkillSetTopSkill, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(SkillSetTopSkill, errCode, msg);
                        }
                    }
                });

    }

    public void getChatSkillOrOrder(String userId) {
        OkGo.<HnChatSkillModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_USER_CHATINFO))
                .params("to_user_id", userId)
                .isMultipart(true)
                .execute(new JsonCallback<HnChatSkillModel>() {
                    @Override
                    public void onRequestSuccess(HnChatSkillModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(SkillChatInfo, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(SkillChatInfo, errCode, msg);
                        }
                    }
                });

    }

    /**
     * 派单记录
     */
    public void getOrderMessage(int page) {
        OkGo.<HnOrderMessageModel>post(NetConstant.setHttpUrl(HnUrl.USER_MESSAGE_ORDERDEMANDLIST))
                .params("page", page)
                .params("pagesize", "20")
                .isMultipart(true)
                .execute(new JsonCallback<HnOrderMessageModel>() {
                    @Override
                    public void onRequestSuccess(HnOrderMessageModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(OrderMessage, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(OrderMessage, errCode, msg);
                        }
                    }
                });

    }

    /**
     * 派单
     *
     * @param mOrderId
     * @param mBossId
     * @param mRoomId
     * @param mSelectSkillId
     * @param mSelectSex
     */
    public void addOrderMessage(
            String mOrderId, String mBossId, String mRoomId,
            String mSelectSkillId, String mSelectSex, String min,
            String max, String remark,String accompany_type,String skill_unit) {
        HnHashMap map = new HnHashMap();
        if (!TextUtils.isEmpty(mOrderId) && !"-1".equals(mOrderId)) {
            map.put("id", mOrderId);
        }
        map.put("user_id", mBossId);
        map.put("skill_id", mSelectSkillId);
        map.put("gender", mSelectSex);
        map.put("min_price", min);
        map.put("max_price", max);
        map.put("room_id", mRoomId);
//        map.put("accompany_type", accompany_type);
//        map.put("skill_unit", skill_unit);
        if (!TextUtils.isEmpty(remark)) {
            map.put("remark", remark);
        }

        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_ADDORDERDEMAND))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(OrderMessageAdd, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(OrderMessageAdd, errCode, msg);
                        }
                    }
                });

    }

    /**
     * 修改技能派单设置
     */
    public void setOrderMessage(String skillId, String flg, int pos) {
        HnHashMap map = new HnHashMap();
        map.put("technician_id", skillId);
        map.put("receive_flg", flg);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_PROFILE_CHANGEDEMANDSET))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(OrderMessageSet, pos + "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(OrderMessageSet, errCode, msg);
                        }
                    }
                });

    }

    /**
     * 修改技能派单设置
     */
    public void getSkillLv(BaseRequestStateListener mListener) {
        if (mListener != null) {
            mListener.requesting();
        }
        OkGo.<HnSkillLevelModel>post(NetConstant.setHttpUrl(HnUrl.V3_TECHNICIAN_USER_GETTECHNICIANLEVEL))
                .execute(new JsonCallback<HnSkillLevelModel>() {
                    @Override
                    public void onRequestSuccess(HnSkillLevelModel model, String response) {
                        if (mListener != null) {
                            mListener.requestSuccess(SkillLevel, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (mListener != null) {
                            mListener.requestFail(SkillLevel, errCode, msg);
                        }
                    }
                });

    }

    public void orderApplyFinish(String mOrderId,int pos){
        if (listener != null) {
            listener.requesting();
        }
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_ORDER_ACCOUNTING))
                .params("order_id", mOrderId)
                .params("finish_count", 1 )
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if(listener!=null)listener.requestSuccess(OrderApplyFinish,pos+"",model);
//                        EventBus.getDefault().post(new EventBusBean(getIntent().getIntExtra("pos",-1), HnSkillConstans.EventBus_SubmitResult, mOrderId));
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if(listener!=null)listener.requestFail(OrderApplyFinish,errCode,msg);
                    }
                });
    }

    public void changeFiveResponseStatus() {
        if (listener != null) {
            listener.requesting();
        }
        OkGo.<HnSkillUserFiveResponseBean>post(NetConstant.setHttpUrl(HnUrl.V3_TECHNICIAN_CHANGE_FIVE_RESPONSE))
                .isMultipart(true)
                .execute(new JsonCallback<HnSkillUserFiveResponseBean>() {
                    @Override
                    public void onRequestSuccess(HnSkillUserFiveResponseBean model, String response) {
                        if (listener != null) listener.requestSuccess(OrderFiveResponse, "", model);
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) listener.requestFail(OrderFiveResponse, errCode, msg);
                    }
                });
    }

    public void changeFiveResponseStatus(String status,int position){
        if (listener != null){
            listener.requesting();
        }
        OkGo.<HnSkillUserFiveResponseBean>post(NetConstant.setHttpUrl(HnUrl.V3_TECHNICIAN_CHANGE_FIVE_RESPONSE))
                .params("status",status)
                .isMultipart(true)
                .execute(new JsonCallback<HnSkillUserFiveResponseBean>() {
                    @Override
                    public void onRequestSuccess(HnSkillUserFiveResponseBean model, String response) {
                        if(listener!=null)listener.requestSuccess(OrderFiveResponse,position + "",model);
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if(listener!=null)listener.requestFail(OrderFiveResponse,errCode,msg);
                    }
                });
    }

    public void getSkillLevelData(String level){
        if (listener != null){
            listener.requesting();
        }
        OkGo.<HnSkillLevelSuperData>post(NetConstant.setHttpUrl(HnUrl.V3_TECHNICIAN_LEVEL_DATA))
                .params("level",level)
                .isMultipart(true)
                .execute(new JsonCallback<HnSkillLevelSuperData>() {
                    @Override
                    public void onRequestSuccess(HnSkillLevelSuperData model, String response) {
                        if(listener!=null){
                            listener.requestSuccess(OrderLevel,level,model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if(listener!=null){
                            listener.requestFail(OrderLevel,errCode,msg);
                        }
                    }
                });
    }

    /**
     * 订单支付
     * @param orderId
     */
    public void orderPay(String orderId,int pos){
        if (listener != null){
            listener.requesting();
        }
        OkGo.<HnOrderSubmitModel>post(NetConstant.setHttpUrl(HnUrl.V3_TECHNICIAN_ORDER_PAYORDER))
                .params("order_id",orderId)
                .isMultipart(true)
                .execute(new JsonCallback<HnOrderSubmitModel>() {
                    @Override
                    public void onRequestSuccess(HnOrderSubmitModel model, String response) {
                        if(!TextUtils.isEmpty(model.getD().getUser_coin())){
                            HnUserControl.getInstance().setUserDiamond(model.getD().getUser_coin());
                        }
                        model.getD().setPay_order_id(orderId);
                        if(listener!=null)listener.requestSuccess(OrderPay,pos+"",model);
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if(listener!=null)listener.requestFail(OrderPay,errCode,msg);
                    }
                });
    }

    public void getSkillRankList(boolean isDay){
        if (listener != null){
            listener.requesting();
        }
        OkGo.<HnSkillRankListModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_USER_LIST_RANK))
                .params("type",isDay ? "day":"week")
                .isMultipart(true)
                .execute(new JsonCallback<HnSkillRankListModel>() {
                    @Override
                    public void onRequestSuccess(HnSkillRankListModel model, String response) {
                        if(listener!=null)listener.requestSuccess(SkillRankList,"",model);
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if(listener!=null)listener.requestFail(SkillRankList,errCode,msg);
                    }
                });
    }

    //获取金主顶上九个头
    public void getSKillConsumerTop(){
        if (listener != null){
            listener.requesting();
        }
        OkGo.<HnSkillTopConsumerModel>post(NetConstant.setHttpUrl(HnUrl.V3_TECHNICIAN_CONSUMER_TOP))
                .isMultipart(true)
                .execute(new JsonCallback<HnSkillTopConsumerModel>() {
                    @Override
                    public void onRequestSuccess(HnSkillTopConsumerModel model, String response) {
                        if(listener!=null)listener.requestSuccess(SkillTopConsumerTop,"",model);
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if(listener!=null)listener.requestFail(SkillTopConsumerTop,errCode,msg);
                    }
                });
    }

    public static final String SKILL_GOLD_HOME = "home";//首页
    public static final String SKILL_GOLD_MY_CONSUMER = "my_consumer";//我的金主
    public static final String SKILL_GOLD_ACTIVE_CONSUMER = "active_consumer";//活跃金主
    public static final String SKILL_GOLD_NEW = "new";//新客

    //首页-陪玩视角
    public void getSkillGoldList(int page,String category){
        getSkillGoldList(page, "","",category);
    }

    //首页-陪玩视角 - 筛选条件
    public void getSkillGoldList(int page,String other,String gender_category,String category){
        if (listener != null){
            listener.requesting();
        }

        HnHashMap param = new HnHashMap();
        param.put("category",category);
        param.put("page",page+"");
        param.put("pagesize","20");
        if (!TextUtils.isEmpty(gender_category)){
            param.put("gender_category",gender_category);
        }
        if (!TextUtils.isEmpty(other)){
            param.put("other",other);
        }
        OkGo.<HnSkillGoldModel>post(NetConstant.setHttpUrl(HnUrl.V3_TECHNICIAN_USER_USER))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnSkillGoldModel>() {
                    @Override
                    public void onRequestSuccess(HnSkillGoldModel model, String response) {
                        if(listener!=null){
                            listener.requestSuccess(SkillGoldList,"",model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if(listener!=null){
                            listener.requestFail(SkillGoldList,errCode,msg);
                        }
                    }
                });
    }

    //陪玩打招呼
    public void skillUserSayHi(String userId,String userAvatar,String userNickname,int position){
        if (listener != null){
            listener.requesting();
        }
        OkGo.<HnSkillSayHiToGoldModel>post(NetConstant.setHttpUrl(HnUrl.V3_TECHNICIAN_SAY_HI))
                .params("to_user_id",userId)
                .isMultipart(true)
                .execute(new JsonCallback<HnSkillSayHiToGoldModel>() {
                    @Override
                    public void onRequestSuccess(HnSkillSayHiToGoldModel model, String response) {
                        if(listener!=null){
                            if (model != null && model.getD() != null){
                                model.getD().setToUserId(userId);
                                model.getD().setUserAvatar(userAvatar);
                                model.getD().setUserNickName(userNickname);
                                model.getD().setPos(position);
                            }
                            listener.requestSuccess(SkillSayHiToGold,"",model);
                        }
                    }
                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if(listener!=null){
                            listener.requestFail(SkillSayHiToGold,errCode,msg);
                        }
                    }
                });
    }


    public void getSkillDotRank(boolean isDay){
        if (listener != null){
            listener.requesting();
        }
        OkGo.<HnSkillDotRankModel>post(NetConstant.setHttpUrl(HnUrl.V3_TECHNICIAN_USER_DOT_RANKING))
                .params("type",isDay ? "day":"week")
                .isMultipart(true)
                .execute(new JsonCallback<HnSkillDotRankModel>() {
                    @Override
                    public void onRequestSuccess(HnSkillDotRankModel model, String response) {
                        if(listener!=null){
                            listener.requestSuccess(SkillDotRank,"",model);
                        }
                    }
                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if(listener!=null){
                            listener.requestFail(SkillDotRank,errCode,msg);
                        }
                    }
                });
    }

    /**
     *获取技能陪伴方式配置
     */
    public void getSkillTypeConfig(String technician_id){
        if (listener != null){
            listener.requesting();
        }
        HnHashMap param = new HnHashMap();
        param.put("technician_id",technician_id);
        OkGo.<HnSkillTypeConfigModel>post(NetConstant.setHttpUrl(HnUrl.V3_TECHNICIAN_TYPE_CONFIG))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnSkillTypeConfigModel>() {
                    @Override
                    public void onRequestSuccess(HnSkillTypeConfigModel model, String response) {
                        if(listener!=null){
                            listener.requestSuccess(SkillTypeConfig,"",model);
                        }
                    }
                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if(listener!=null){
                            listener.requestFail(SkillTypeConfig,errCode,msg);
                        }
                    }
                });
    }

    //陪伴方式开关
    public void changeSkillType(
                                String technician_id,
                                String accompany_id,
                                boolean isOpen,
                                int pos,
                                BaseRequestStateListener lll){
        if (lll != null){
            lll.requesting();
        }
        HnHashMap param = new HnHashMap();
        param.put("technician_id",technician_id);
        if (!TextUtils.isEmpty(accompany_id)){
            param.put("accompany_id",accompany_id);
        }
        param.put("open_flg",isOpen ? "N" : "Y");
        OkGo.<HnSkillTypeConfigModel>post(NetConstant.setHttpUrl(HnUrl.V3_TECHNICIAN_TYPE_CONFIG_CHANGE))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnSkillTypeConfigModel>() {
                    @Override
                    public void onRequestSuccess(HnSkillTypeConfigModel model, String response) {
                        if(lll!=null){
                            lll.requestSuccess("",pos+"",model);
                        }
                    }
                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if(lll!=null){
                            lll.requestFail("",errCode,msg);
                        }
                    }
                });

    }

    //陪伴时间选择
    public void changeSkillTypeConfig(String technician_id,
                                      String accompany_id,
                                      String unit,
                                      BaseRequestStateListener ll){
        if (ll != null){
            ll.requesting();
        }
        HnHashMap param = new HnHashMap();
        param.put("technician_id",technician_id);
        param.put("accompany_id",accompany_id);
        param.put("skill_unit_id",unit);
        param.put("open_flg","N");
        OkGo.<HnSkillTypeConfigModel>post(NetConstant.setHttpUrl(HnUrl.V3_TECHNICIAN_TYPE_CONFIG_CHANGE))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnSkillTypeConfigModel>() {
                    @Override
                    public void onRequestSuccess(HnSkillTypeConfigModel model, String response) {
                        if(ll!=null){
                            ll.requestSuccess("","",model);
                        }
                    }
                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if(ll!=null){
                            ll.requestFail("",errCode,msg);
                        }
                    }
                });
    }

    //准备派单
    public void readyReleaseOrder(){
        if (listener != null){
            listener.requesting();
        }
        OkGo.<HnSkillReadyReleaseOrderModel>post(NetConstant.setHttpUrl(HnUrl.SKILL_READY_RELEASE_ORDER))
                .isMultipart(true)
                .execute(new JsonCallback<HnSkillReadyReleaseOrderModel>() {
                    @Override
                    public void onRequestSuccess(HnSkillReadyReleaseOrderModel model, String response) {
                        if(listener!=null){
                            listener.requestSuccess(SkillOrderReleaseReady,"",model);
                        }
                    }
                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if(listener!=null){
                            listener.requestFail(SkillOrderReleaseReady,errCode,msg);
                        }
                    }
                });
    }

    //新版派单中心
    public void getReleaseOrderCenterData(int page,String last_log_id){
        if (listener != null){
            listener.requesting();
        }
        HnHashMap param = new HnHashMap();
        param.put("page","" + page);
        param.put("pagesize","20");
        param.put("heartbeat_signal", "Y");
        if (!TextUtils.isEmpty(last_log_id)){
            param.put("last_log_id",last_log_id);
        }
        OkGo.<HnSkillOrderCenterModel>post(NetConstant.setHttpUrl(HnUrl.SKILL_RELEASE_ORDER_CENTER))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnSkillOrderCenterModel>() {
                    @Override
                    public void onRequestSuccess(HnSkillOrderCenterModel model, String response) {
                        if(listener!=null){
                            listener.requestSuccess(SkillOrderReleaseCenter,"",model);
                        }
                    }
                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if(listener!=null){
                            listener.requestFail(SkillOrderReleaseCenter,errCode,msg);
                        }
                    }
                });
    }

    //获取下单价格
    public void getOrderPrice(String skill_id,String accompany_type,String skill_unit_id,String level,String unitName,String skillName){
        if (listener != null){
            listener.requesting();
        }
        HnHashMap param = new HnHashMap();
        param.put("skill_id",skill_id);
        param.put("accompany_type",accompany_type);
        param.put("skill_unit_id",skill_unit_id);
        param.put("level",level);
        OkGo.<HnSkillOrderGetPriceModel>post(NetConstant.setHttpUrl(HnUrl.SKILL_GET_ORDER_PRICE))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnSkillOrderGetPriceModel>() {
                    @Override
                    public void onRequestSuccess(HnSkillOrderGetPriceModel model, String response) {
                        if (model != null && model.getD() != null){
                            model.getD().setSkill_name(skillName);
                        }
                        if(listener!=null){
                            listener.requestSuccess(SkillOrderGetPrice,unitName,model);
                        }
                    }
                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if(listener!=null){
                            listener.requestFail(SkillOrderGetPrice,errCode,msg);
                        }
                    }
                });
    }

    //支付派单
    public void paySkillOrder(String wish,String gender,String skill_price_id){
        if (listener != null){
            listener.requesting();
        }
        HnHashMap param = new HnHashMap();
        param.put("wish",wish);
        param.put("gender",gender);
        param.put("skill_price_id",skill_price_id);
        OkGo.<HnSkillOrderPayResultModel>post(NetConstant.setHttpUrl(HnUrl.SKILL_PAY_RELEASE_ORDER))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnSkillOrderPayResultModel>() {
                    @Override
                    public void onRequestSuccess(HnSkillOrderPayResultModel model, String response) {
                        if(listener!=null){
                            listener.requestSuccess(SkillOrderPay,"",model);
                        }
                    }
                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if(listener!=null){
                            listener.requestFail(SkillOrderPay,errCode,msg);
                        }
                    }
                });
    }

    //接受派单-抢单
    public void acceptReleaseOrder(String release_order_id,int position){
        if (listener != null){
            listener.requesting();
        }
        HnHashMap param = new HnHashMap();
        param.put("release_order_id",release_order_id);
        OkGo.<HnAcceptOrderModel>post(NetConstant.setHttpUrl(HnUrl.SKILL_ACCEPT_RELEASE_ORDER))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnAcceptOrderModel>() {
                    @Override
                    public void onRequestSuccess(HnAcceptOrderModel model, String response) {
                        if(listener!=null){
                            listener.requestSuccess(SkillAcceptOrder,position + "",model);
                        }
                    }
                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if(listener!=null){
                            listener.requestFail(SkillAcceptOrder,position, msg);
                        }
                    }
                });
    }


    /**
     * 接受心动信号订单
     *
     * @param order_id 订单ID
     * @param position
     */
    public void acceptHeartbeatOrder(String order_id, int position) {
        if (listener != null) {
            listener.requesting();
        }
        HnHashMap param = new HnHashMap();
        param.put("order_id", order_id);
        OkGo.<HnHeartbeatConfigModel>post(NetConstant.setHttpUrl(HnUrl.HEARTBEAT_ACCEPT_ORDER))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnHeartbeatConfigModel>() {
                    @Override
                    public void onRequestSuccess(HnHeartbeatConfigModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(SkillHeartbeatAcceptOrder, position + "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(SkillHeartbeatAcceptOrder, position, msg);
                        }
                    }
                });
    }

    //取消派单
    public void cancelReleaseOrder(String release_order_id,BaseRequestStateListener ll){
        if (ll != null){
            ll.requesting();
        }
        HnHashMap param = new HnHashMap();
        param.put("release_order_id",release_order_id);
        OkGo.<HnAcceptOrderModel>post(NetConstant.setHttpUrl(HnUrl.SKILL_CANCEL_RELEASE_ORDER))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnAcceptOrderModel>() {
                    @Override
                    public void onRequestSuccess(HnAcceptOrderModel model, String response) {
                        if(ll!=null){
                            ll.requestSuccess(SkillAcceptOrder,"",model);
                        }
                    }
                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if(ll!=null){
                            ll.requestFail(SkillAcceptOrder,errCode,msg);
                        }
                    }
                });
    }

    //确认选择接单的陪玩
    public void confirmAcceptOrderUser(String release_order_id, String technician_user_id, HnNowCallEarUserGetModel model){
        if (listener != null){
            listener.requesting();
        }
        HnHashMap param = new HnHashMap();
        param.put("release_order_id",release_order_id);
        param.put("technician_user_id",technician_user_id);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.SKILL_CONFIRM_ACCEPT_ORDER_USER))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel m, String response) {
                        if(listener!=null){
                            listener.requestSuccess(SkillAcceptOrderUser,"",model);
                        }
                    }
                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if(listener!=null){
                            listener.requestFail(SkillAcceptOrderUser,errCode,msg);
                        }
                    }
                });
    }

    //我的boss列表
    public void getMyBossList(int page){
        if (listener != null){
            listener.requesting();
        }
        HnHashMap map = new HnHashMap();
        map.put("page", page + "");
        map.put("pagesize", "20");
        OkGo.<HnSkillMyBossModel>post(NetConstant.setHttpUrl(HnUrl.SKILL_ORDER_MY_BOSS_LIST))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnSkillMyBossModel>() {
                    @Override
                    public void onRequestSuccess(HnSkillMyBossModel m, String response) {
                        if(listener!=null){
                            listener.requestSuccess(SkillOrderBossList,"",m);
                        }
                    }
                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if(listener!=null){
                            listener.requestFail(SkillOrderBossList,errCode,msg);
                        }
                    }
                });
    }

    public void getRoomSkillList(BaseRequestStateListener ll) {
        OkGo.<HnRoomSkillModel>post(NetConstant.setHttpUrl(HnUrl.V3_TECHNICIAN_SKILL_LIST))
                .params("category", "order_demand")
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomSkillModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomSkillModel model, String response) {
                        if (ll != null) {
                            ll.requestSuccess("", null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (ll != null) {
                            ll.requestFail("", errCode, msg);
                        }
                    }
                });

    }
}
