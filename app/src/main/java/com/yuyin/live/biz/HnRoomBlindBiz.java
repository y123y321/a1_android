package com.yuyin.live.biz;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.HnRoomBlindEnterFriendSelectModel;

/**
 * 首页接口类
 */

public class HnRoomBlindBiz {
    public final String EnterFriendSelect = "EnterFriendSelect";//进入心动选择
    public final String RestartFriendModel = "RestartFriendModel";//-重新开始
    public final String PublishFriendChange = "PublishFriendChange";//公布心动
    public final String StartTeamBallate = "StartTeamBallate";//开始PK
    public final String RestartTeamBallate = "RestartTeamBallate";//重新开始



    private BaseActivity context;
    private BaseRequestStateListener listener;

    public HnRoomBlindBiz(BaseActivity context) {
        this.context = context;
    }

    public void setListener(BaseRequestStateListener listener) {
        this.listener = listener;
    }

    /**
     * 进入心动选择
     */
    public void enterFriendSelect(String room_id) {
        if (listener != null) listener.requesting();
        HnHashMap param = new HnHashMap();
        param.put("room_id", room_id);
        OkGo.<HnRoomBlindEnterFriendSelectModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_ENTERFRIENDSELECT))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomBlindEnterFriendSelectModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomBlindEnterFriendSelectModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(EnterFriendSelect, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(EnterFriendSelect, errCode, msg);
                        }
                    }
                });
    }
    /**
     * 重新开始
     */
    public void restartFriendModel(String room_id) {
        if (listener != null) listener.requesting();
        HnHashMap param = new HnHashMap();
        param.put("room_id", room_id);
        OkGo.<HnRoomBlindEnterFriendSelectModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_RESTARTFRIENDMODEL))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomBlindEnterFriendSelectModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomBlindEnterFriendSelectModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RestartFriendModel, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RestartFriendModel, errCode, msg);
                        }
                    }
                });
    }
    /**
     * 公布心动
     */
    public void pubulishFriendChange(String room_id) {
        if (listener != null) listener.requesting();
        HnHashMap param = new HnHashMap();
        param.put("room_id", room_id);
        OkGo.<HnRoomBlindEnterFriendSelectModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_FRIENDCHANFGETOFINISH))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomBlindEnterFriendSelectModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomBlindEnterFriendSelectModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(PublishFriendChange, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(PublishFriendChange, errCode, msg);
                        }
                    }
                });
    }
    /**
     * 开始团战
     */
    public void startTeamBallate(String room_id) {
        if (listener != null) listener.requesting();
        HnHashMap param = new HnHashMap();
        param.put("room_id", room_id);
        OkGo.<HnRoomBlindEnterFriendSelectModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_STARTTEAMBATTLESSTAT))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomBlindEnterFriendSelectModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomBlindEnterFriendSelectModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(StartTeamBallate, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(StartTeamBallate, errCode, msg);
                        }
                    }
                });
    }
    /**
     * 开始团战
     */
    public void restartTeamBallate(String room_id) {
        if (listener != null) listener.requesting();
        HnHashMap param = new HnHashMap();
        param.put("room_id", room_id);
        OkGo.<HnRoomBlindEnterFriendSelectModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_RESTARTTEAMBATTLES))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomBlindEnterFriendSelectModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomBlindEnterFriendSelectModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RestartTeamBallate, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RestartTeamBallate, errCode, msg);
                        }
                    }
                });
    }


}
