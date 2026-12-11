package com.hn.library.im;

import android.text.TextUtils;

import com.hn.library.HnBaseApplication;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.writelog.HnWriteLogSDCard;
import com.tencent.imsdk.v2.V2TIMCallback;
import com.tencent.imsdk.v2.V2TIMManager;


/**
 * IM登录模块
 */
public class TCLoginMgr {

    private TCLoginMgr() {
    }

    private static class TCLoginMgrHolder {
        private static TCLoginMgr instance = new TCLoginMgr();
    }

    public static TCLoginMgr getInstance() {
        return TCLoginMgrHolder.instance;
    }

    //登录回调
    private TCLoginCallback mTCLoginCallback;

    /**
     * Login回调
     */
    public interface TCLoginCallback {
        /**
         * 登录成功
         */
        void onSuccess();

        /**
         * 登录失败
         *
         * @param code 错误码
         * @param msg  错误信息
         */
        void onFailure(int code, String msg);
    }

    public void setTCLoginCallback(TCLoginCallback tcLoginCallback) {
        this.mTCLoginCallback = tcLoginCallback;
    }

    public void removeTCLoginCallback() {
        this.mTCLoginCallback = null;
    }

    /**
     * 检查是否存在缓存，若存在则登录，反之回调onFailure
     */
    public void checkCacheAndLogin() {
        imLogin(HnPrefUtils.getString(NetConstant.User.USER_IMSIG, ""));
    }


    /**
     * @param userSig 用户签名（托管模式下由TLSSDK生成 独立模式下由开发者在IMSDK云通信后台确定加密秘钥）
     */
    public void imLogin(String userSig) {
        if (TextUtils.isEmpty(userSig)) {
            if (null != mTCLoginCallback)
                mTCLoginCallback.onFailure(-1, "登录失败，请重试");
            return;
        }
        if (!ensureImSdkReady(mTCLoginCallback)) {
            return;
        }
        if (!HnUserControl.getInstance().isImNotLogin()) {
            return;
        }
        HnPrefUtils.setString(NetConstant.User.USER_IMSIG, userSig);
        // identifier为用户名，userSig 为用户登录凭证
        V2TIMManager.getInstance().login(HnUserControl.getInstance().getUserId(), userSig, new V2TIMCallback() {
            @Override
            public void onError(int code, String desc) {
                if (6013 == code) {
                    HnImInit.ensureStarted(HnBaseApplication.getContext());
                }
                if (null != mTCLoginCallback)
                    mTCLoginCallback.onFailure(code, desc);
            }

            @Override
            public void onSuccess() {
                if (null != mTCLoginCallback)
                    mTCLoginCallback.onSuccess();
            }
        });

    }

    public void imLogin(String userSig, final TCLoginCallback callback) {
        if (TextUtils.isEmpty(userSig)) {
            if (null != callback)
                callback.onFailure(-1, "登录失败，请重试");
            return;
        }
        if (!ensureImSdkReady(callback)) {
            return;
        }
        if (!HnUserControl.getInstance().isImNotLogin()) {
            if (null != callback) callback.onSuccess();
            return;
        }
        HnPrefUtils.setString(NetConstant.User.USER_IMSIG, userSig);
        // identifier为用户名，userSig 为用户登录凭证
        V2TIMManager.getInstance().login(HnUserControl.getInstance().getUserId(), userSig, new V2TIMCallback() {
            @Override
            public void onError(int code, String desc) {
                if (6013 == code) {
                    HnImInit.ensureStarted(HnBaseApplication.getContext());
                }
                if (null != callback)
                    callback.onFailure(code, desc);
            }

            @Override
            public void onSuccess() {
                if (null != callback)
                    callback.onSuccess();
            }
        });

    }

    /**
     * imsdk登出
     */
    public void imLogout() {
        if (!HnImInit.isSdkAvailable()) {
            return;
        }
        try {
            V2TIMManager.getInstance().logout(null);
        } catch (Exception ignored) {
        }
    }


    public void joinGroup(String roomId, V2TIMCallback callback) {
        if (TextUtils.isEmpty(roomId)) return;
        if (!ensureImSdkReady(callback)) {
            return;
        }
        V2TIMManager.getInstance().joinGroup(roomId, "", new V2TIMCallback() {
            @Override
            public void onError(int i, String s) {
                if (6014 == i) {
                    HnUserControl.getInstance().checkImLoginIn();
                } else if (10013 != i) {
                    HnToastUtils.showToastShort("房间服务加入失败，将无法获取最新消息，请重新进入房间");
                }
                if (null != callback)
                    callback.onError(i, s);
                HnWriteLogSDCard.writeLog("加入群组Error", "roomId=" + roomId + ",code=" + i + ",msg=" + s, null);
            }

            @Override
            public void onSuccess() {

                //加入群组成功后，发送加入消息
                if (null != callback) {
                    callback.onSuccess();
                }
                HnWriteLogSDCard.writeLog("加入群组Success", "roomId=" + roomId, null);
            }
        });
    }


    public void clearUnReadMsg(String userId) {
        V2TIMManager.getConversationManager()
                .cleanConversationUnreadMessageCount(String.format("c2c_%1s", userId), 0, 0, new V2TIMCallback() {
                    @Override
                    public void onSuccess() {
                    }


                    @Override
                    public void onError(int code, String desc) {
                    }
                });

    }

    private boolean ensureImSdkReady(TCLoginCallback callback) {
        if (HnImInit.ensureStarted(HnBaseApplication.getContext())) {
            return true;
        }
        if (callback != null) {
            callback.onFailure(HnImInit.ERROR_CODE_SDK_NOT_INIT, HnImInit.getSdkUnavailableMessage());
        }
        return false;
    }

    private boolean ensureImSdkReady(V2TIMCallback callback) {
        if (HnImInit.ensureStarted(HnBaseApplication.getContext())) {
            return true;
        }
        if (callback != null) {
            callback.onError(HnImInit.ERROR_CODE_SDK_NOT_INIT, HnImInit.getSdkUnavailableMessage());
        }
        return false;
    }
}
