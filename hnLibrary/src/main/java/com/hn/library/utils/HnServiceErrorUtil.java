package com.hn.library.utils;

/**
 * Copyright (C) 2016,  All rights reserved.
 * 类描述：主页面
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnServiceErrorUtil {
    public static final int RESPONSE_CODE_ERR = 0x3;//网络请求失败

    public static final int CHECK_TIME = 1000;
    public static final int PARAM_ERROR = 10002;
    public static final int USER_FORBID = 10008;
    public static final int ENTER_ROOM_PWD_ERROR = 10011;//进入房间密码错误
    public static final int USER_IN_WAIT_MIC = 10022;//已经在排队，无需重复提交

    public static final int USER_NOT_INMIC = 10024;//用户不在麦上
    public static final int USER_COIN_NOT_ENOUGH = 10027;//用户余额不足
    public static final int USER_DIAMOND_NOT_ENOUGH = 10070;//用户陪玩币不足
    public static final int USER_SCORE_NOT_ENOUGH = 10064;//用户积分不足
    public static final int USER_NOT_IN_THIS_ROOM = 10031;//用户没有在当前房间
    public static final int NOT_BIND_PHONE = 10010;//没绑定手机号码
    public static final int COMMUNITY_HAS_DELETE = 10018;//动态已删除
    public static final int EGG_HAMMER_NOT_ENOUGH = 10053;//锤子不足
    public static final int NEED_REAL_NAME = 10054;//未实名认证
    public static final int NEED_REAL_NAME_DIRECT = 10090;//开始刷脸认证
    public static final int SHOW_ONE_BTN_DIALOG = 10091;//联系客服

    /**
     * 余额被冻结时，服务端会在余额不足文案中附带冻结金额和原因。
     */
    public static String getUserCoinNotEnoughDialogContent(int code, String message, String defaultContent) {
        if (code == USER_COIN_NOT_ENOUGH && isUserCoinFrozenMessage(message)) {
            return message;
        }
        return defaultContent;
    }

    private static boolean isUserCoinFrozenMessage(String message) {
        return message != null
                && message.contains("余额不足")
                && message.contains("被冻结")
                && (message.contains("原因：") || message.contains("原因:"));
    }


    public static final int SEND_PRI_MSG_NEED_PAY = 10070;//发送私信需要付费了
    public static final int SEND_PRI_MSG_FORBID = 120001;//被禁止发言
    public static final int SEND_PRI_MSG_USER_NOT_EXIT = 120002;//接收方不存在
    public static final int SEND_PRI_MSG_IN_OTHER_BLACK = 120003;//被对方拉黑


    public static final int TEENAGERS_MODEL_ONE= 10057;//'青少年模式下无法操作 仅某些功能
    public static final int TEENAGERS_MODEL_TWO = 10058;//'青少年模式下禁止使用 全部不能使用
    public static final int TEENAGERS_MODEL_THREE = 10094;//青少年模式下使用时长上限
    public static final int ORDER_OrderApplyFinish = 10078;//'青少年模式下禁止使用 全部不能使用

    public static final int CANT_SEND_TO_SELF = 10083;//不能送给自己的账号

    public static final int PRIVATE_MESSAGE_ERROR_SHOW_SUCCESS = 120007;//发送消息失败显示成功
    public static final int PRIVATE_MESSAGE_ERROR_SHOW_FORBIDDEN = 120006;
    public static final int NEED_TO_REAL_NAME = 120009;//去实名


    public static final int MATCH_NEED_PUBLISH_VOICE = 10059;//想要进一步了解Ta,需要先录制一个声音哦~


    public static final int CAN_NOT_TO_PAI = 120008;//拍一拍

    public static final int TO_BIND_PHONE = 10044;//接口返回 10044 code码  前端获取message提示 去绑定手机号
    public static final int ROOM_MSG_FORBIDDEN = 10089;//房间消息违规
    public static final int CLICK_LINM = 10095;//



    /**
     * token 失效
     * tokens失效   //您已被禁止登陆，如有疑问，请联系官方客服  //登录状态失效
     */
    public static boolean isAccessTokenInvalid(int code) {

        if (code == 10001 || code == 10008) {
            return true;
        }
        return false;
    }
}
