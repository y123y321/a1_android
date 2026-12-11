package com.yuyin.live.biz;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.HnInviteInfoModel;
import com.reslibrarytwo.model.HnInvitePeopleModel;
import com.reslibrarytwo.model.HnRichLevelModel;

/**
 * 首页接口类
 */

public class HnLevelBiz {


    public final String RichLevel = "RichLevel";//财富等级
    public final String CharmLevel = "CharmLevel";//魅力等级



    private BaseActivity context;
    private BaseRequestStateListener listener;

    public HnLevelBiz(BaseActivity context) {
        this.context = context;
    }

    public void setListener(BaseRequestStateListener listener) {
        this.listener = listener;
    }

    /**
     * 获取邀请信息
     */
    public void getRichLevel() {
        OkGo.<HnRichLevelModel>post(NetConstant.setHttpUrl(HnUrl.USER_PROFILE_RICHLEVEL))
                .execute(new JsonCallback<HnRichLevelModel>() {
                    @Override
                    public void onRequestSuccess(HnRichLevelModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RichLevel, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RichLevel, errCode, msg);
                        }
                    }
                });
    }
    /**
     * 获取邀请信息
     */
    public void getCharmLevel() {
        OkGo.<HnRichLevelModel>post(NetConstant.setHttpUrl(HnUrl.USER_PROFILE_CHARMLEVEL))
                .execute(new JsonCallback<HnRichLevelModel>() {
                    @Override
                    public void onRequestSuccess(HnRichLevelModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(CharmLevel, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(CharmLevel, errCode, msg);
                        }
                    }
                });
    }



}
