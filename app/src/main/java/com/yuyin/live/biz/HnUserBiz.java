package com.yuyin.live.biz;

import android.text.TextUtils;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.utils.AESCBCUtil;
import com.hn.library.utils.HnLogUtils;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnMyKnighthoodModel;
import com.reslibrarytwo.model.HnSearchResultRoomModel;
import com.reslibrarytwo.model.HnSearchResultUserModel;
import com.reslibrarytwo.model.HnUserHomeGiftWallModel;
import com.reslibrarytwo.model.HnUserIndexHeadModel;
import com.reslibrarytwo.model.HnUserListModel;
import com.reslibrarytwo.model.HnUserMessageDetailModel;

/**
 * 首页接口类
 */

public class HnUserBiz {
    public final static String UserLocationIndex = "index";//首页
    public final static String UserLocationHot = "hot";//人气
    public final static String UserLocationNew = "new";//新声
    public final static String UserLocationNotRoomAdmin = "room_admin_and_room_black";//非房间管理员
    public final static String UserLocationNotRoomBlack = "room_admin_and_room_black";//非房间拉黑人员
    public final static String UserLocationFollow = "follow";//关注列表
    public final static String UserLocationFans = "fans";//粉丝列表
    public final static String UserLocationBlack = "black";//黑名单


    /**
     *
     */
    public final String UserList = "userList";//用户列表
    public final String UserIndexHead = "userIndexHead";//语聊顶部头像
    public final String UserMessageDetail = "userMessageDetail";//用户详细信息
    public final String UserKnighthood="UserKnighthood";//爵位

    public final String UserSendPwdCode="UserSendPwdCode";
    public final String UserSetPwd ="UserSetPwd";
    public final String UserUpdatePwd ="UserUpdatePwd";
    public final String UserResetPwd ="UserResetPwd";
    public final String UserGiftWall ="UserGiftWall";


    private BaseRequestStateListener listener;

    public HnUserBiz(BaseActivity context) {
    }
    public HnUserBiz() {
    }

    public void setListener(BaseRequestStateListener listener) {
        this.listener = listener;
    }

    /**
     * 获取用户列表
     * <p>
     * 'index(首页)', 'hot(人气)', 'new(新声)', 'not_room_admin(非房间管理员)', 'not_room_black(非房间拉黑人员)', 'follow(关注列表)', 'fans(粉丝列表)', 'black(黑名单)'
     */
    public void getUserList(String location, String search_key, int page, String room_id, String user_id) {
        HnHashMap param = new HnHashMap();
        param.put("location", location);
        param.put("page", page + "");
        param.put("pagesize", "20");


        if (!TextUtils.isEmpty(search_key)) {
            param.put("search_key", search_key);
        }
        if (!TextUtils.isEmpty(user_id)) {
            param.put("to_user_id", user_id);
        }
        if (!TextUtils.isEmpty(room_id)) {
            param.put("room_id", room_id);
        }

        OkGo.<HnUserListModel>post(NetConstant.setHttpUrl(HnUrl.USER_USER_LIST))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnUserListModel>() {
                    @Override
                    public void onRequestSuccess(HnUserListModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(UserList, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(UserList, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 语聊顶部头像
     */
    public void getUserIndexHead() {
        OkGo.<HnUserIndexHeadModel>post(NetConstant.setHttpUrl(HnUrl.APP_BASEIC_USERINDEXHEAD))
                .execute(new JsonCallback<HnUserIndexHeadModel>() {
                    @Override
                    public void onRequestSuccess(HnUserIndexHeadModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(UserIndexHead, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(UserIndexHead, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 用户信息
     */
    public void getUserMessageDetail(String userId,String next) {
        HnHashMap map = new HnHashMap();
        map.put("to_user_id", userId);
        OkGo.<HnUserMessageDetailModel>post(NetConstant.setHttpUrl(HnUrl.USER_USER_INDEX))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnUserMessageDetailModel>() {
                    @Override
                    public void onRequestSuccess(HnUserMessageDetailModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(UserMessageDetail, next, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(UserMessageDetail, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 用户信息
     */
    public void getUserKnighthood() {
        OkGo.<HnMyKnighthoodModel>post(NetConstant.setHttpUrl(HnUrl.USER_PROFILE_NOBILITY))
                .execute(new JsonCallback<HnMyKnighthoodModel>() {
                    @Override
                    public void onRequestSuccess(HnMyKnighthoodModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(UserKnighthood, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(UserKnighthood, errCode, msg);
                        }
                    }
                });

    }

    /**
     * 设置密码
     */
    public void setPassword(String password,String code) {
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.ACCOUNT_SETTING_PASSWORD))
                .params("new_password",AESCBCUtil.encryptPwd(password))
                .params("code",code)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(UserSetPwd, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(UserSetPwd, errCode, msg);
                        }
                    }
                });

    }

    /**
     * 修改密码
     */
    public void updatePassword(String old_pwd,String new_pwd){
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.ACCOUNT_SETTING_PASSWORD))
                .params("old_password", AESCBCUtil.encryptPwd(old_pwd))
                .params("new_password",AESCBCUtil.encryptPwd(new_pwd))
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(UserUpdatePwd, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(UserUpdatePwd, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 重置密码
     */
    public void resetPassword(String code,String new_pwd){
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.ACCOUNT_SETTING_PASSWORD))
                .params("code",code)
                .params("new_password",AESCBCUtil.encryptPwd(new_pwd))
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(UserResetPwd, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(UserResetPwd, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 发送设置密码的验证码
     */
    public void sendSetPwdVerifyCode() {
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.ACCOUNT_SEND_VERIFY_PASSWORD))
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(UserSendPwdCode, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(UserSendPwdCode, errCode, msg);
                        }
                    }
                });

    }

    /**
     * 礼物墙
     */
    public void getUserGiftWallData(String to_user_id,String select_type,int page) {
        HnHashMap map = new HnHashMap();
        map.put("to_user_id",to_user_id);
        map.put("select_type",select_type);
        map.put("page","" + page);
        map.put("pagesize","20");
        HnLogUtils.e("","礼物墙请求：map:" + map.toString());
        OkGo.<HnUserHomeGiftWallModel>post(NetConstant.setHttpUrl(HnUrl.USER_HOME_GIFT_WALL))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnUserHomeGiftWallModel>() {
                    @Override
                    public void onRequestSuccess(HnUserHomeGiftWallModel model, String response) {
//                        HnLogUtils.e("","礼物墙结果返回:" + model.getD().getList().size());
                        if (listener != null) {
                            listener.requestSuccess(UserGiftWall, select_type, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(UserGiftWall, errCode, select_type);
                        }
                    }
                });

    }


    public void searchUserData(String keyword, int page) {
        HnHashMap map = new HnHashMap();
        map.put("keyword", keyword);
        OkGo.<HnSearchResultUserModel>post(NetConstant.setHttpUrl(HnUrl.SEARCH_RESULT_USER))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnSearchResultUserModel>() {
                    @Override
                    public void onRequestSuccess(HnSearchResultUserModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(UserList, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(UserList, errCode, "");
                        }
                    }
                });
    }
}
