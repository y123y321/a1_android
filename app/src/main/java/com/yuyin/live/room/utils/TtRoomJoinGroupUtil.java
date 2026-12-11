package com.yuyin.live.room.utils;

import android.text.TextUtils;

import com.hn.library.HnBaseApplication;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.im.TCLoginMgr;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.writelog.HnWriteLogSDCard;
import com.reslibrarytwo.model.HnLoginModel;
import com.hn.library.im.HnImInit;
import com.tencent.imsdk.v2.V2TIMCallback;

/**
 */

public class TtRoomJoinGroupUtil {
    private static TtRoomJoinGroupUtil instence;

    public static TtRoomJoinGroupUtil getInstence() {
        if (instence == null) instence = new TtRoomJoinGroupUtil();
        return instence;
    }

    public void loginAndJoinRoom(String roomId, boolean reconnect, TtRoomJoinGroupCallback callback) {
        if (!HnImInit.ensureStarted(HnBaseApplication.getContext())) {
            if (callback != null) {
                callback.onFailure(HnImInit.ERROR_CODE_SDK_NOT_INIT, HnImInit.getSdkUnavailableMessage());
            }
            return;
        }

        if (HnUserControl.getInstance().isImNotLogin()) {
            if (TextUtils.isEmpty(HnPrefUtils.getString(NetConstant.User.USER_IMSIG, ""))) {
                HnUserControl.getInstance().getProfile(new HnUserControl.OnUserInfoListener() {
                    @Override
                    public void onSuccess(String uid, HnLoginModel model, String response) {
                        loginIm(roomId, reconnect, callback);
                    }

                    @Override
                    public void onError(int errCode, String msg) {
                        if (callback != null) callback.onFailure(errCode, msg);
                    }
                });
            } else {
                loginIm(roomId, reconnect, callback);
            }
        } else {
            joinGroup(roomId, reconnect, callback);
        }
    }

    private void loginIm(String roomId, boolean reconnect, TtRoomJoinGroupCallback callback) {
        TCLoginMgr.getInstance().imLogin(HnPrefUtils.getString(NetConstant.User.USER_IMSIG, ""), new TCLoginMgr.TCLoginCallback() {
            @Override
            public void onSuccess() {
                joinGroup(roomId, reconnect, callback);
            }

            @Override
            public void onFailure(int code, String msg) {
                if (7501 == code) {
                    joinGroup(roomId, reconnect, callback);
                    return;
                } else if (6013 == code) {
                    HnImInit.ensureStarted(HnBaseApplication.getContext());
                }
                if (callback != null)
                    callback.onFailure(code, msg);
            }
        });

    }

    private void joinGroup(String roomId, boolean reconnect, TtRoomJoinGroupCallback callback) {
        if (TextUtils.isEmpty(roomId)) {
            if (callback != null) {
                callback.onFailure(-100, "房间不存在");
            }
            return;
        }
        TCLoginMgr.getInstance().joinGroup(roomId, new V2TIMCallback() {
            @Override
            public void onSuccess() {
                HnWriteLogSDCard.writeLog("加入群组Success", "roomId=" + roomId, null);
                //加入群组成功后，发送加入消息
                if (callback != null) {
                    callback.onSuccess(roomId, reconnect);
                }
            }

            @Override
            public void onError(int i, String s) {
                if (10013 == i) {
                    if (callback != null) {
                        callback.onSuccess(roomId, reconnect);
                    }
                    return;
                }
                if (callback != null) {
                    callback.onFailure(i, "房间服务加入失败，将无法获取最新消息，请重新进入房间");
                }
                HnWriteLogSDCard.writeLog("加入群组Error", "roomId=" + roomId + ",code=" + i + ",msg=" + s, null);


            }
        });

    }

    /**
     * Login回调
     */
    public interface TtRoomJoinGroupCallback {
        /**
         * 登录成功
         */
        void onSuccess(String roomId, boolean reconnect);

        /**
         * 登录失败
         *
         * @param code 错误码
         * @param msg  错误信息
         */
        void onFailure(int code, String msg);
    }



}
