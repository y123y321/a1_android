package com.hn.library.config;

public class HnSkillConstans {

    public static final String EventBus_ChangeOrderState = "EventBus_ChangeOrderState";
    public static final String EventBus_SubmitResult = "EventBus_SubmitResult";
    public static final String EventBus_RefundRefuse_Apply = "EventBus_RefundRefuse_Apply";


    public static final String EventBus_ChatChangeState = "EventBus_ChatChangeState";
    public static final String EventBus_ChatHintDialogShow = "EventBus_ChatHintDialogShow";

    /**
     * 订单状态
     */
    public static final String ORDER_WaitPay = "0";    //  0	待付款
    public static final String ORDER_WaitTake = "1";    //  1	待接单
    public static final String ORDER_WaitServe = "2";    //    2	待服务
    public static final String ORDER_Running = "3";  //    3	进行中
    public static final String ORDER_WaitUserSure = "4";    //    4	用户待确认
    public static final String ORDER_WaitComment = "5";    //    5	待评价
    public static final String ORDER_Finish = "6";    //    6	已完成
    public static final String ORDER_Cancel = "7";   //    7	已取消
    public static final String ORDER_Refuse = "8";    //    8	已拒绝
    public static final String ORDER_Refunding = "9";  //    9	退款中
    public static final String ORDER_RefuseRefund = "10";    //  10	陪玩拒绝退款
    public static final String ORDER_Appealing = "11";    //    11	申诉中
    public static final String ORDER_CheckReject = "12";  //    12	核算驳回
    public static final String ORDER_AdvancedApply = "13";//    13	陪玩提前开始申请
    public static final String ORDER_RefundFinish = "14";//    14	退款完成

    /**
     * 退款状态
     * 'pass(通过)', 'deny(拒绝)', 'wait(等待处理)', 'appeal(申诉中)', 'admin(管理员已操作)'
     */
    public static final String REFUND_Pass = "pass";//通过
    public static final String REFUND_Deny = "deny";//拒绝
    public static final String REFUND_Wait = "wait";//等待处理
    public static final String REFUND_Appeal = "appeal";//申诉中
    public static final String REFUND_Admin = "admin";//管理员已操作


    public static final int CHAT_OrderUserCancel = 3;//用户取消订单
    public static final int CHAT_OrderAutoStart = 3;//自动开始服务
    public static final int CHAT_OrderUserCommented = 1;//用户已评价
    public static final int CHAT_OrderUserSureAdvanceServer = 1;//用户同意提前服务
    public static final int CHAT_OrderUserRefuseAdvanceServer = 2;//用户拒绝提前服务
    public static final int CHAT_OrderClickNowServer = 1;//陪陪点击了立即服务
    public static final int CHAT_OrderSubmitResult = 1;//陪陪提交了结果
    public static final int CHAT_OrderUserSureFinish = 1;//用户确认完成
    public static final int CHAT_OrderRefuseOrder = 2;//陪陪拒绝接单
    public static final int CHAT_OrderAcceptOrder = 1;//陪陪接单
    public static final int CHAT_OrderHasOperation = 1008;//已操作


    public static String getOrderList(String status, boolean isUser) {
        switch (status) {
            case ORDER_WaitPay:
                return "待付款";
            case ORDER_WaitTake:
                return "待接单";
            case ORDER_WaitServe:
            case ORDER_AdvancedApply:
                if (isUser) {
                    return "待陪伴";
                }
                return "已接单";
            case ORDER_Running:
                return "陪伴中";
            case ORDER_CheckReject:
            case ORDER_WaitUserSure:
                if (!isUser) return "陪伴中";
                return "待确认";

            case ORDER_Cancel:
                return "已取消";
            case ORDER_Refuse:
                return "已拒绝";
            case ORDER_Refunding:
            case ORDER_RefuseRefund:
                return "退款中";
            case ORDER_Appealing:
                return "申诉中";
            case ORDER_RefundFinish:
                return "已退款";
            case ORDER_Finish:
            case ORDER_WaitComment:
            default:
                return "已完成";
        }
    }

    public static boolean canSubmitResult(String status) {
        switch (status) {
            case ORDER_Running:
            case ORDER_CheckReject:
                return true;
            default:
                return false;
        }
    }

    public static boolean isRefund(String status) {
        switch (status) {
            case ORDER_Refunding:
            case ORDER_RefuseRefund:
            case ORDER_Appealing:
            case ORDER_RefundFinish:
                return true;
            case ORDER_Finish:
            case ORDER_WaitTake:
            case ORDER_WaitServe:
            case ORDER_AdvancedApply:
            case ORDER_Running:
            case ORDER_CheckReject:
            case ORDER_WaitUserSure:
            case ORDER_WaitComment:
            case ORDER_Cancel:
            case ORDER_Refuse:
            default:
                return false;
        }
    }
}
