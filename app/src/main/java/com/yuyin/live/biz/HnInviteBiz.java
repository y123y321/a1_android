package com.yuyin.live.biz;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnDotEaringLogModel;
import com.reslibrarytwo.model.HnExchangeCoinLogModel;
import com.reslibrarytwo.model.HnExchangeListModel;
import com.reslibrarytwo.model.HnInviteInfoModel;
import com.reslibrarytwo.model.HnInvitePeopleModel;
import com.reslibrarytwo.model.HnWithDrawLogModel;
import com.reslibrarytwo.model.HnWithdrawServiceChargeModel;

/**
 * 首页接口类
 */

public class HnInviteBiz {


    public final String InviteInfo = "InviteInfo";//邀请信息
    public final String InvitePeople = "InvitePeople";//邀请详情



    private BaseActivity context;
    private BaseRequestStateListener listener;

    public HnInviteBiz(BaseActivity context) {
        this.context = context;
    }

    public void setListener(BaseRequestStateListener listener) {
        this.listener = listener;
    }

    /**
     * 获取邀请信息
     */
    public void getInviteInfo() {
        OkGo.<HnInviteInfoModel>post(NetConstant.setHttpUrl(HnUrl.USER_PROFILE_INVITE_INFO))
                .execute(new JsonCallback<HnInviteInfoModel>() {
                    @Override
                    public void onRequestSuccess(HnInviteInfoModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(InviteInfo, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(InviteInfo, errCode, msg);
                        }
                    }
                });
    }
    /**
     * 获取邀请详情
     */
    public void getInvitePeopleInfo(int page) {
        HnHashMap map=new HnHashMap();
        map.put("page",page+"");
        map.put("pagesize","20");
        OkGo.<HnInvitePeopleModel>post(NetConstant.setHttpUrl(HnUrl.USER_PROFILE_INVITE_DETAIL))
                .execute(new JsonCallback<HnInvitePeopleModel>() {
                    @Override
                    public void onRequestSuccess(HnInvitePeopleModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(InvitePeople, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(InvitePeople, errCode, msg);
                        }
                    }
                });
    }


}
