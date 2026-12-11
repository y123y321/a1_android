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
import com.reslibrarytwo.model.HnRoomFriendModel;
import com.reslibrarytwo.model.HnStringModel;
import com.reslibrarytwo.model.HnWithDrawLogModel;
import com.reslibrarytwo.model.HnWithdrawServiceChargeModel;

/**
 * 首页接口类
 */

public class HnAppFriendBiz {


    public final String FriendList = "FriendList";//好友列表
    public final String FriendInvite = "FriendInvite";//邀请好友


    private BaseActivity context;
    private BaseRequestStateListener listener;

    public HnAppFriendBiz(BaseActivity context) {
        this.context = context;
    }

    public void setListener(BaseRequestStateListener listener) {
        this.listener = listener;
    }

    /**
     * 获取好友列表
     */
    public void getFriendList(int page) {
        HnHashMap map = new HnHashMap();
        map.put("page", page + "");
        map.put("pagesize", "60");

        OkGo.<HnRoomFriendModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_INVITEUSERLIST))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomFriendModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomFriendModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(FriendList, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(FriendList, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 获取好友列表
     * <p>
     * 默认值: N
     * <p>
     * 允许值: 'Y(发送)', 'N'
     */
    public void sendInviteFriend(boolean all, String userId, int pos) {
        if (listener != null) {
            listener.requesting();
        }
        HnHashMap map = new HnHashMap();
        map.put("is_all", all ? "Y" : "N");
        if (!all)
            map.put("to_user_id", userId);

        OkGo.<HnStringModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_SEND_ROOMINVITE))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnStringModel>() {
                    @Override
                    public void onRequestSuccess(HnStringModel model, String response) {
                        if (listener != null) {
                            model.getD().setAll(all);
                            listener.requestSuccess(FriendInvite, pos + "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(FriendInvite, pos, msg);
                        }
                    }
                });
    }


}
