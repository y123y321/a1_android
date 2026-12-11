package com.yuyin.live.biz;

import android.app.Activity;
import android.text.TextUtils;

import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.permission.HnCheckPermissionUtil;
import com.hn.library.permission.RuntimeRationale;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnGameEnterModel;
import com.reslibrarytwo.model.HnLiveRoomIncomeModel;
import com.reslibrarytwo.model.HnRoomActivityBannerModel;
import com.reslibrarytwo.model.HnRoomCamptionModel;
import com.reslibrarytwo.model.HnRoomChatRecordModel;
import com.reslibrarytwo.model.HnRoomExitModel;
import com.reslibrarytwo.model.HnRoomGiftListModel;
import com.reslibrarytwo.model.HnRoomMicCoinModel;
import com.reslibrarytwo.model.HnRoomMicTimerModel;
import com.reslibrarytwo.model.HnRoomOrderSkillModel;
import com.reslibrarytwo.model.HnRoomPartyRandomModel;
import com.reslibrarytwo.model.HnRoomPubMsgModle;
import com.reslibrarytwo.model.HnRoomSetMessageModel;
import com.reslibrarytwo.model.HnStringModel;
import com.yanzhenjie.permission.Action;
import com.yanzhenjie.permission.AndPermission;
import com.yanzhenjie.permission.runtime.Permission;
import com.yuyin.live.R;
import com.yuyin.live.room.entity.HnRoomRecommendDailyBean;
import com.yuyin.live.room.model.BidingRoomConfigModel;
import com.yuyin.live.room.model.HnAcceptPkInviteModel;
import com.yuyin.live.room.model.HnRoomEnterInfoModel;
import com.yuyin.live.room.model.HnRoomMicSeatWaitModel;
import com.yuyin.live.room.model.HnRoomOnlineUserModel;
import com.yuyin.live.room.model.HnRoomPattedGxInfoModel;
import com.yuyin.live.room.model.HnRoomPattedGxResultModel;
import com.yuyin.live.room.model.HnSeatOperationModel;
import com.yuyin.live.room.model.TtRoomMessageInfoModel;
import com.yuyin.live.room.model.TtRoomMicOperateModel;
import com.yuyin.live.room.model.TtRoomOnlineUserModel;
import com.yuyin.live.room.model.TtRoomSendMessageModel;
import com.yuyin.live.room.model.pk.HnRoomGameDetailtModel;

import java.util.List;

/**
 * 首页接口类
 */

public class HnRoomBiz {
    public final String RoomSetMessage = "RoomSetMessage";//房间设置的信息
    public final String RoomUpdateMessage = "RoomUpdateMessage";//更新房间设置的信息
    public final String RoomGotoHostSeat = "RoomGotoHostSeat";//上主持位
    public final String RoomGotoSeat = "RoomGotoSeat";//上麦
    public final String RoomLeaveMicSeat = "RoomLeaveMicSeat";//下麦
    public final String RoomChangeMicSeat = "RoomChangeMicSeat";//自由麦修改座位
    public final String RoomSetNotice = "RoomSetNotice";//设置房间公告
    public final String RoomSetUserAdmin = "RoomSetUserAdmin";//房间用户管理员设置
    public final String RoomSetUserBlack = "RoomSetUserBlack";//房间用户拉黑设置
    public final String RoomHostInviteUserMic = "RoomHostInviteUserMic";//主持抱用户上麦
    public final String RoomHostLeaveUserMic = "RoomHostLeaveUserMic";//主持抱用户下麦
    public final String RoomMessageInfo = "RoomMessageInfo";//房间信息
    public final String RoomOnlineUser = "RoomOnlineUser";//房间在线用户
    public final String RoomShutUpUser = "RoomShutUpUser";//设置禁言
    public final String RoomKickOutUser = "RoomKickOutUser";//踢出房间
    public final String RoomMicSeatWaitList = "RoomMicSeatWaitList";//上麦等待列表
    public final String RoomCancelMicSeatWait = "RoomCancelMicSeatWait";//取消申请上麦
    public final String RoomClearMicSeatWait = "RoomClearMicSeatWait";//清空
    public final String RoomLeaveRoom = "RoomLeaveRoom";//退出房间
    public final String RoomSetSeatHaveVoice = "RoomSetSeatHaveVoice";//设置麦序声音
    public final String RoomSendRoomMsg = "RoomSendRoomMsg";//发送公屏
    public final String RoomPubMsg = "RoomPubMsg";//最近公屏消息
    public final String RoomMicLock = "RoomMicLock";//设置是否锁麦

    public final String RoomGiftList = "RoomGiftList";//房间收取礼物
    public final String RoomMicCoin = "RoomMicCoin";//房间心动值
    public final String RoomMicHeartCoinReset = "RoomMicHeartCoinReset";//清空心动值
    public final String RoomMicTimer = "RoomMicTimer";//倒计时

    public final String BlindSelectUser = "BlindSelectUser";//选择心动用户

    public final String ActivityBanner = "ActivityBanner";//房间活动

    public final String RoomOrderSkill = "RoomOrderSkill";//房间派单技能
    public final String RoomOrderChangeState = "RoomOrderChangeState";//房间派单技能
    public final String MusicExitGameRoom = "MusicExitGameRoom";

    public final String PartyRoomCamption = "PartyRoomCamption";//用户列表（包含冠名）
    public final String PartyRoomSetCamption = "PartyRoomSetCamption";//设置冠名
    public final String OneMinuteLaterInvite = "OneMinuteLaterInvite";//给房主发送邀请上麦通知
    public final String RoomRecommendDaily = "RoomRecommendDaily";//每日推荐进房
    public final String RoomRejectHostInvite = "RoomRejectHostInvite";
    public final String RoomPKInfo = "RoomPKInfo";//房间PK信息
    public final String RoomEnterInfo = "RoomEnterInfo";//获取进房推送信息
    public final String LiveRoomIncome = "LiveRoomIncome";//直播房收益统计
    public final String RoomChatRecord = "RoomChatRecord";//房间内聊天记录
    public final String RoomSendSuspendNotify = "RoomSendSuspendNotify";
    public final String RoomPartyRandom = "RoomPartyRandom";
    public final String RoomPattedStart = "RoomPattedStart";
    public final String RoomPattedAddTime = "RoomPattedAddTime";
    public final String RoomPattedGXInfo = "RoomPattedGXInfo";
    public final String RoomPattedGXSet = "RoomPattedGXSet";
    public final String RoomPattedFinishTime= "RoomPattedFinishTime";
    public final String BidingRoomConfig = "BidingRoomConfig";

    public final String ROOM_GAMES_LIST_DETAIL = "ROOM_GAMES_LIST_DETAIL";//房间游戏详情


    private Activity context;
    private BaseRequestStateListener listener;

    public HnRoomBiz(Activity context) {
        this.context = context;
    }

    public void setListener(BaseRequestStateListener listener) {
        this.listener = listener;
    }

    /**
     * 获取房间设置的信息
     */
    public void getRoomSetMessage(String room_id) {
        HnHashMap param = new HnHashMap();
        if (!TextUtils.isEmpty(room_id)) {
            param.put("room_id", room_id);
        }
        param.put("room_background", "Y");
        OkGo.<HnRoomSetMessageModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_SETTING))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomSetMessageModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomSetMessageModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RoomSetMessage, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RoomSetMessage, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 更新房间设置的信息
     */
    public void updateRoomSetMessage(String room_id, String room_name, String room_cover, String room_background, String room_auth_flg,
                                     String room_auth_pass, String room_live_model, String room_open_flg, String room_category,
                                     String room_heart_stat_open_flg, String room_offline_mode_flg, String isCus) {
        if (listener != null) listener.requesting();
        HnHashMap param = new HnHashMap();
        param.put("room_id", room_id);
        param.put("room_name", room_name);
        param.put("room_cover", room_cover);

        param.put("room_background_image", isCus);
        param.put("room_background", room_background);

        param.put("room_auth_flg", room_auth_flg);
        param.put("room_live_model", room_live_model);
        param.put("room_open_flg", room_open_flg);
        param.put("room_category", room_category);
        param.put("room_heart_stat_open_flg", room_heart_stat_open_flg);
        param.put("room_offline_mode_flg", room_offline_mode_flg);
        if (!TextUtils.isEmpty(room_auth_pass)) {
            param.put("room_auth_pass", room_auth_pass);
        }
        OkGo.<HnRoomSetMessageModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_UPDATESETTING))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomSetMessageModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomSetMessageModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RoomUpdateMessage, model.getM(), model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RoomUpdateMessage, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 更新房间设置的信息
     */
    public void updateRoomSetMessage(String room_id, String room_category, int mBackGround) {
        if (listener != null) listener.requesting();
        HnHashMap param = new HnHashMap();
        param.put("room_id", room_id);
        param.put("room_category", room_category);
        param.put("room_background", mBackGround + "");
        param.put("only_room_category", "Y");

        OkGo.<HnRoomSetMessageModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_UPDATESETTING))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomSetMessageModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomSetMessageModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RoomUpdateMessage, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RoomUpdateMessage, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 上主持位
     */
    public void setGoToHostSeat(String room_id) {
        AndPermission.with(context)
                .runtime()
                .permission(Permission.Group.MICROPHONE, Permission.Group.STORAGE)
                .rationale(new RuntimeRationale())
                .onGranted(new Action<List<String>>() {
                    @Override
                    public void onAction(List<String> data) {
                        if (context == null) return;
                        HnHashMap param = new HnHashMap();
                        param.put("room_id", room_id);
                        OkGo.<HnStringModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_ENTER_HOSTSEAT))
                                .params(param)
                                .isMultipart(true)
                                .execute(new JsonCallback<HnStringModel>() {
                                    @Override
                                    public void onRequestSuccess(HnStringModel model, String response) {
                                        if (listener != null) {
                                            listener.requestSuccess(RoomGotoHostSeat, null, model);
                                        }
                                    }

                                    @Override
                                    public void onRequestFailure(int errCode, String msg) {
                                        if (listener != null) {
                                            listener.requestFail(RoomGotoHostSeat, errCode, msg);
                                        }
                                    }
                                });
                    }
                })
                .onDenied(new Action<List<String>>() {
                    @Override
                    public void onAction(List<String> permissions) {
                        // 这些权限被用户总是拒绝。
                        if (context == null) return;
                        HnCheckPermissionUtil.getInstance().showToSettingDialog(context, String.format(HnUiUtils.getString(R.string.message_permission_always_failed),
                                TextUtils.join("\n", Permission.transformText(context, permissions))));
                    }
                }).start();
    }

    /**
     * 上麦
     */
    public void setGoToSeat(String room_id, String seatNumber) {
        int p = HnUserControl.getInstance().canChangeSeatMic(0, Integer.parseInt(seatNumber));
        if (p == 1) {
            if (listener != null) {
                listener.requestFail(RoomGotoSeat, HnServiceErrorUtil.PARAM_ERROR, "该房间当前阶段不允许上麦");
            }
            return;
        }
        AndPermission.with(context)
                .runtime()
                .permission(Permission.Group.MICROPHONE, Permission.Group.STORAGE)
                .rationale(new RuntimeRationale())
                .onGranted(new Action<List<String>>() {
                    @Override
                    public void onAction(List<String> data) {
                        if (context == null) return;

                        HnHashMap param = new HnHashMap();
                        param.put("room_id", room_id);
                        if (!"-1".equals(seatNumber)) {
                            param.put("seat_number", seatNumber + "");//座位号
                        }
                        param.put("client_send_flg", "Y");
                        OkGo.<TtRoomSendMessageModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_ENTER_SEAT))
                                .params(param)
                                .isMultipart(true)
                                .execute(new JsonCallback<TtRoomSendMessageModel>() {
                                    @Override
                                    public void onRequestSuccess(TtRoomSendMessageModel model, String response) {
                                        if (listener != null) {
                                            listener.requestSuccess(RoomGotoSeat, seatNumber + "", model);
                                        }
                                    }

                                    @Override
                                    public void onRequestFailure(int errCode, String msg) {
                                        if (listener != null) {
                                            listener.requestFail(RoomGotoSeat, errCode, msg);
                                        }
                                    }
                                });

                    }
                })
                .onDenied(new Action<List<String>>() {
                    @Override
                    public void onAction(List<String> permissions) {
                        // 这些权限被用户总是拒绝。
                        if (context == null) return;
                        HnCheckPermissionUtil.getInstance().showToSettingDialog(context, String.format(HnUiUtils.getString(R.string.message_permission_always_failed),
                                TextUtils.join("\n", Permission.transformText(context, permissions))));
                    }
                }).start();
    }




    /**
     * 下麦
     * 主持位  0   其他位1-8   不知道位置-1
     */
    public void setLeaveMicSeat(String room_id, int position) {
        setLeaveMicSeat(room_id, position, false);
    }

    public void setLeaveMicSeat(String room_id, int position, boolean isUpHostSeat) {
        int p = HnUserControl.getInstance().canChangeSeatMic(1, -1);
        if (p == 1) {
            if (listener != null) {
                listener.requestFail(RoomGotoSeat, HnServiceErrorUtil.PARAM_ERROR, "该房间当前阶段不允许下麦");
            }
            return;
        }
        if (p == 2) {
            HnHashMap param = new HnHashMap();
            param.put("room_id", room_id);
            OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl("/live/biding_room/bidderApplyQuit"))
                    .params(param)
                    .execute(new JsonCallback<BaseResponseModel>() {
                        @Override
                        public void onRequestSuccess(BaseResponseModel model, String response) {
                        }

                        @Override
                        public void onRequestFailure(int errCode, String msg) {
                        }
                    });
            return;
        }
        HnHashMap param = new HnHashMap();
        param.put("room_id", room_id);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_LEAVESEAT))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RoomLeaveMicSeat, position + "", isUpHostSeat);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RoomLeaveMicSeat, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 更改座位（自由麦可用）
     */
    public void setChangeMicSeat(String room_id, int oldSeat, int newSeat) {
        int p = HnUserControl.getInstance().canChangeSeatMic(2, newSeat);
        if (p == 1) {
            if (listener != null) {
                listener.requestFail(RoomGotoSeat, HnServiceErrorUtil.PARAM_ERROR, "该房间当前阶段不允许变更麦位");
            }
            return;
        }
        HnHashMap param = new HnHashMap();
        param.put("room_id", room_id);
        param.put("new_seat_number", newSeat + "");//新座位序号
        OkGo.<HnSeatOperationModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_CHANGESEAT))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnSeatOperationModel>() {
                    @Override
                    public void onRequestSuccess(HnSeatOperationModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RoomChangeMicSeat, oldSeat + "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RoomChangeMicSeat, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 设置房间公告
     */
    public void setRoomNotice(String room_id, String notice_title, String notice_word) {
        HnHashMap param = new HnHashMap();
        param.put("room_id", room_id);
        param.put("notice_title", notice_title);
        param.put("notice_word", notice_word);
        HnLogUtils.e("RoomNotice----" + notice_word);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_SETNOTICE))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RoomSetNotice, model.getM(), model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RoomSetNotice, errCode, msg);
                        }
                    }
                });
    }


    /**
     * 管理员设置
     * 是否是删除 Y 删除 N 添加
     * 允许值: 'Y', 'N'
     */
    public void setRoomAdmin(String room_id, String userId, String state, int postion) {
        HnHashMap param = new HnHashMap();
        param.put("room_id", room_id);
        param.put("to_user_id", userId);
        param.put("remove_flg", state);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_SETADMIN))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RoomSetUserAdmin, userId, postion);
                        }

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RoomSetUserAdmin, errCode, msg);
                        }

                    }
                });
    }

    /**
     * 拉黑设置
     * 是否是删除 Y 删除 N 添加
     * 允许值: 'Y', 'N'
     */
    public void setRoomBlack(String room_id, String userId, String state, int postion) {
        HnHashMap param = new HnHashMap();
        param.put("room_id", room_id);
        param.put("to_user_id", userId);
        param.put("remove_flg", state);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_SETBLACK))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RoomSetUserBlack, userId, postion);
                        }

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RoomSetUserBlack, errCode, msg);
                        }

                    }
                });
    }

    /**
     * 抱上麦序
     *
     * @param micPos 1-8
     */
    public void setRoomInviteUserMic(String room_id, String userId, int micPos, int postion) {
        if (listener != null) listener.requesting();
        HnHashMap param = new HnHashMap();
        param.put("room_id", room_id);
        param.put("user_id", userId);
        if (HnUserControl.getInstance().isBidingRoom() && micPos != 9) {//拍卖房只有拍卖位和boss位可以抱上麦
            param.put("seat_number", "7");
        } else {
            if (micPos > 0) {
                param.put("seat_number", micPos + "");
            }
        }
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_INVITESEAT))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RoomHostInviteUserMic, userId, postion);
                        }

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RoomHostInviteUserMic, errCode, msg);
                        }

                    }
                });
    }

    /**
     * 抱下麦序
     *
     * @param postion 1-8
     */
    public void setRoomLeaveUserMic(String room_id, String userId, int postion) {
        HnHashMap param = new HnHashMap();
        param.put("room_id", room_id);
        param.put("user_id", userId);

        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_SETLEAVESEAT))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RoomHostLeaveUserMic, userId, postion);
                        }

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RoomHostLeaveUserMic, errCode, msg);
                        }

                    }
                });
    }

    /**
     * 获取房间信息
     */
    public void getRoomMessageInfo(String room_id) {
        HnHashMap param = new HnHashMap();
        param.put("room_id", room_id);
        OkGo.<TtRoomMessageInfoModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_INFO))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<TtRoomMessageInfoModel>() {
                    @Override
                    public void onRequestSuccess(TtRoomMessageInfoModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RoomMessageInfo, "", model);
                        }

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RoomMessageInfo, errCode, msg);
                        }

                    }
                });
    }

    /**
     * 获取房间信息
     */


    /**
     * 设置禁言
     */
    public void setRoomUserShutUp(String room_id, String userId, String state, int position) {
        HnHashMap param = new HnHashMap();
        param.put("room_id", room_id);
        param.put("to_user_id", userId);
        param.put("remove_flg", state);//是否是删除 Y 删除 N 添加允许值: 'Y', 'N'
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_SETCHAT_FORBIDDEN))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RoomShutUpUser, userId, position);
                        }

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RoomShutUpUser, errCode, msg);
                        }

                    }
                });
    }

    /**
     * 踢出房间
     */
    public void setRoomKickOutUser(String room_id, String userId, int position) {
        HnHashMap param = new HnHashMap();
        param.put("room_id", room_id);
        param.put("to_user_id", userId);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_SETKICK))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RoomKickOutUser, userId, position);
                        }

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RoomKickOutUser, errCode, msg);
                        }

                    }
                });
    }

    /**
     * 上麦等待列表
     */
    public void getRoomMicWaitList(String room_id, int page) {
        getRoomMicWaitList(room_id, page, null);
    }

    public void getRoomMicWaitList(String room_id, int page, String seat) {
        HnHashMap param = new HnHashMap();
        if (!TextUtils.isEmpty(seat)) {
            param.put("seat_number", seat);
        }
        param.put("room_id", room_id);
        param.put("page", page + "");
        param.put("pagesize", "100");
        OkGo.<HnRoomMicSeatWaitModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_SEATWAITLIST))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomMicSeatWaitModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomMicSeatWaitModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RoomMicSeatWaitList, "", model);
                        }

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RoomMicSeatWaitList, errCode, msg);
                        }

                    }
                });
    }

    /**
     * 取消申请上麦
     */
    public void setRoomCancelMicWaitList(String room_id) {
        HnHashMap param = new HnHashMap();
        param.put("room_id", room_id);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_CANCELWAITSEAT))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RoomCancelMicSeatWait, "", "");
                        }

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RoomCancelMicSeatWait, errCode, msg);
                        }

                    }
                });
    }

    /**
     * 清空等待位
     *
     * @param room_id
     */
    public void setRoomClearMicWaitList(String room_id, String category) {
        HnHashMap param = new HnHashMap();
        param.put("room_id", room_id);
        param.put("category", category);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_CLEANWAITSEAT))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RoomClearMicSeatWait, "", "");
                        }

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RoomClearMicSeatWait, errCode, msg);
                        }

                    }
                });
    }

    /**
     * 离开房间
     *
     * @param room_id
     */
    public void leaveRoom(String room_id) {
        HnHashMap map = new HnHashMap();
        map.put("room_id", room_id);
        OkGo.<HnRoomExitModel>post(NetConstant.setHttpUrl(TextUtils.isEmpty(room_id) ? HnUrl.USER_PROFILE_LEAVEROOM : HnUrl.LIVE_ROOM_LEAVEROOM))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomExitModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomExitModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RoomLeaveRoom, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RoomLeaveRoom, errCode, msg);
                        }
                    }
                });
    }

    public void leaveRoom(String room_id, BaseRequestStateListener ll) {
        HnHashMap map = new HnHashMap();
        map.put("room_id", room_id);
        OkGo.<HnRoomExitModel>post(NetConstant.setHttpUrl(TextUtils.isEmpty(room_id) ? HnUrl.USER_PROFILE_LEAVEROOM : HnUrl.LIVE_ROOM_LEAVEROOM))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomExitModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomExitModel model, String response) {
                        if (ll != null) {
                            ll.requestSuccess(RoomLeaveRoom, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (ll != null) {
                            ll.requestFail(RoomLeaveRoom, errCode, msg);
                        }
                    }
                });
    }

    public void exitMusicGameRoom(String id) {
        //ready准备，not_ready未准备
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_MUSICGAME_EXITGAMEROOM))
//                .params("game_id",id)
//                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(MusicExitGameRoom, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(MusicExitGameRoom, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 设置麦序声音
     *
     * @param room_id
     * @param voice_flg 是否是开启 Y N
     *                  允许值: 'Y', 'N'
     */
    public void setSeatHaveVoice(String room_id, String userID, String room_seat_number, String voice_flg, int pos) {
        HnHashMap map = new HnHashMap();
        map.put("room_id", room_id);
        map.put("room_seat_number", room_seat_number);
        map.put("voice_flg", voice_flg);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_SETVOICEFLG))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RoomSetSeatHaveVoice, userID, pos);
                        }

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RoomSetSeatHaveVoice, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 发送公屏
     */
    public void sendRoomPubMsg(String room_id, String content, boolean expression, BaseRequestStateListener ll) {
        HnHashMap map = new HnHashMap();
        map.put("room_id", room_id);
        map.put("content", content);
        map.put("client_send_flg", "Y");
        map.put("content_type", expression ? "expression" : "text");
        OkGo.<TtRoomSendMessageModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_SENDCHAT))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<TtRoomSendMessageModel>() {
                    @Override
                    public void onRequestSuccess(TtRoomSendMessageModel model, String response) {
                        if (ll != null) {
                            ll.requestSuccess(RoomSendRoomMsg, "", model);
                        }

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (ll != null) {
                            ll.requestFail(RoomSendRoomMsg, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 获取最近聊天公屏
     */
    public void getRoomPubMsg(String room_id) {
        HnHashMap map = new HnHashMap();
        map.put("room_id", room_id);
        OkGo.<HnRoomPubMsgModle>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_GETLASTROOMCHAT))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomPubMsgModle>() {
                    @Override
                    public void onRequestSuccess(HnRoomPubMsgModle model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RoomPubMsg, room_id, model);
                        }

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RoomPubMsg, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 设置是否锁麦
     * 是否开启允许值: 'Y(打开)', 'N(关闭)'
     */
    public void setRoomMicLock(String room_id, String seat_number, String seat_open_flg) {
        HnHashMap map = new HnHashMap();
        map.put("room_id", room_id);
        map.put("seat_number", seat_number);
        map.put("seat_open_flg", seat_open_flg);
        OkGo.<TtRoomMicOperateModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_SETSEATOPEN))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<TtRoomMicOperateModel>() {
                    @Override
                    public void onRequestSuccess(TtRoomMicOperateModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RoomMicLock, room_id, model);
                        }

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RoomMicLock, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 房间收礼列表
     */
    public void getRoomGiftList(String room_id, int page) {
        HnHashMap map = new HnHashMap();
        map.put("room_id", room_id);
        OkGo.<HnRoomGiftListModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_GIFTLIST))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomGiftListModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomGiftListModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RoomGiftList, room_id, model);
                        }

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RoomGiftList, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 房间心动值
     */
    public void getRoomMicCoin(String room_id) {
        HnHashMap map = new HnHashMap();
        map.put("room_id", room_id);
        OkGo.<HnRoomMicCoinModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_RESETHEARTVALUESTAT))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomMicCoinModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomMicCoinModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RoomMicCoin, "", model);
                        }

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RoomMicCoin, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 重置心动值
     */
    public void resetMicHeartCoin(String room_id, String seat_number) {
        HnHashMap map = new HnHashMap();
        map.put("room_id", room_id);
        map.put("seat_number", seat_number);
        map.put("client_send_flg", "Y");
        OkGo.<TtRoomSendMessageModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_RESETHEARTVALUE))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<TtRoomSendMessageModel>() {
                    @Override
                    public void onRequestSuccess(TtRoomSendMessageModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RoomMicHeartCoinReset, seat_number, model);
                        }
                        HnToastUtils.showToastShort(HnUiUtils.getString(R.string.clear_heart_success));

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RoomMicHeartCoinReset, errCode, msg);
                        }
                    }
                });
    }


    /**
     * 设置麦序倒计时
     *
     * @param room_id
     * @param seat_number
     * @param count_down_second
     * @param open_flg          是否开启允许值: 'Y(开启)', 'N(关闭)'
     */
    public void setMicTimerState(String room_id, String seat_number, String count_down_second, String open_flg) {
        HnHashMap map = new HnHashMap();
        map.put("room_id", room_id);
        map.put("seat_number", seat_number);
        map.put("count_down_second", count_down_second);
        map.put("open_flg", open_flg);
        OkGo.<HnRoomMicTimerModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_COUNTDOWN))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomMicTimerModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomMicTimerModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RoomMicTimer, null, model);
                        }

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RoomMicTimer, errCode, msg);
                        }
                    }
                });
    }


    /**
     * 选择心动对象
     */
    public void blindSelectUser(String room_id, String seat_number, String userId) {
        HnHashMap map = new HnHashMap();
        map.put("room_id", room_id);
        map.put("seat_number", seat_number);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_SELECTLIKEUSER))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(BlindSelectUser, userId, model);
                        }

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(BlindSelectUser, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 房间活动banner
     */
    public void getActivityBanner() {
        OkGo.<HnRoomActivityBannerModel>post(NetConstant.setHttpUrl(HnUrl.USER_ACTIVITY_LIST))
                .params("show_turntable", "N")
                .execute(new JsonCallback<HnRoomActivityBannerModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomActivityBannerModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(ActivityBanner, null, model);
                        }

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(ActivityBanner, errCode, msg);
                        }
                    }
                });
    }

    public void getOrderSkillList() {
        if (listener != null) listener.requesting();
        OkGo.<HnRoomOrderSkillModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_SKILL_ALL_CHILDLIST))
                .execute(new JsonCallback<HnRoomOrderSkillModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomOrderSkillModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RoomOrderSkill, null, model);
                        }

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RoomOrderSkill, errCode, msg);
                        }
                    }
                });
    }

    public void changeOrderState(String roomId, String id, String state) {
        if (listener != null) listener.requesting();
        HnHashMap map = new HnHashMap();
        map.put("id", id);
        map.put("room_id", roomId);
        map.put("state", state);//	允许值: 'underway(进行中)', 'over(结束)', 'cancel(取消)'
        OkGo.<HnRoomOrderSkillModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_CHANGEORDERDEMANDSTATE))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomOrderSkillModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomOrderSkillModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RoomOrderChangeState, state, model);
                        }

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RoomOrderChangeState, errCode, msg);
                        }
                    }
                });
    }

    //设置冠名信息
    public void setPartyRoomCamption(String to_user_id, String room_id, String effective_time) {
        if (listener != null) listener.requesting();
        HnHashMap map = new HnHashMap();
        map.put("to_user_id", to_user_id);
        map.put("room_id", room_id);
        if (!TextUtils.isEmpty(effective_time)) {
            map.put("effective_time", effective_time);
        }
        OkGo.<HnRoomOrderSkillModel>post(NetConstant.setHttpUrl(HnUrl.PARTY_ROOM_CAMPTION))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomOrderSkillModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomOrderSkillModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(PartyRoomSetCamption, response, model);
                        }

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(PartyRoomSetCamption, errCode, msg);
                        }
                    }
                });
    }

    //获取用户列表（和冠名）
    public void getPartyRoomCamption(String room_id, String keyword, int page, int pagesize) {
        if (listener != null) listener.requesting();
        HnHashMap map = new HnHashMap();
        map.put("room_id", room_id);
        if (!TextUtils.isEmpty(keyword)) {
            map.put("keyword", keyword);
        }
        map.put("page", page + "");
        map.put("pagesize", pagesize + "");
        OkGo.<HnRoomCamptionModel>post(NetConstant.setHttpUrl(HnUrl.PARTY_ROOMM_USER_LIST_AND_CAMPTION))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomCamptionModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomCamptionModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(PartyRoomCamption, keyword, model);
                        }

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(PartyRoomCamption, errCode, msg);
                        }
                    }
                });
    }

    //普通用户进房一分钟提醒
    public void sendRemindOneMinuteLater(String room_id) {
        if (listener != null) listener.requesting();
        OkGo.<HnRoomCamptionModel>post(NetConstant.setHttpUrl(HnUrl.INVITE_ONE_MINUTE_LATER))
                .params("room_id", room_id)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomCamptionModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomCamptionModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(OneMinuteLaterInvite, "", model);
                        }

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(OneMinuteLaterInvite, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 每日推荐进房
     */
    public void getDailyRoomRecommend() {
        if (listener != null) listener.requesting();
        OkGo.<HnRoomRecommendDailyBean>post(NetConstant.setHttpUrl(HnUrl.ROOM_RECOMMOND_DAILY))
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomRecommendDailyBean>() {
                    @Override
                    public void onRequestSuccess(HnRoomRecommendDailyBean model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RoomRecommendDaily, "", model);
                        }

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RoomRecommendDaily, errCode, msg);
                        }
                    }
                });
    }


    /**
     * 发送拒绝上麦给房主
     */
    public void sendRejectToHost(String room_id) {
        if (listener != null) listener.requesting();
        OkGo.<TtRoomSendMessageModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_SendReject))
                .params("room_id", room_id)
                .params("client_send_flg", "Y")
                .isMultipart(true)
                .execute(new JsonCallback<TtRoomSendMessageModel>() {
                    @Override
                    public void onRequestSuccess(TtRoomSendMessageModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RoomRejectHostInvite, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RoomRejectHostInvite, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 发送拒绝上麦给房主
     */
    public void getRoomPKInfo(String room_id) {
        OkGo.<HnAcceptPkInviteModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_PK_INFO))
                .params("room_id", room_id)
                .isMultipart(true)
                .execute(new JsonCallback<HnAcceptPkInviteModel>() {
                    @Override
                    public void onRequestSuccess(HnAcceptPkInviteModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RoomPKInfo, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RoomPKInfo, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 获取进房推送信息
     */
    public void getRoomEnterInfo(String room_id, String invite_user_id) {
        HnHashMap map = new HnHashMap();
        map.put("room_id", room_id);
        if (!TextUtils.isEmpty(invite_user_id)) {
            map.put("invite_user_id", invite_user_id);
        }
        OkGo.<HnRoomEnterInfoModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_ENTER_INFO))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomEnterInfoModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomEnterInfoModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RoomEnterInfo, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RoomEnterInfo, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 直播房收益统计
     */
    public void getLiveRoomIncomeData(String room_id, String year_month) {
        HnHashMap map = new HnHashMap();
        map.put("room_id", room_id);
        if (!TextUtils.isEmpty(year_month)) {
            map.put("year_month", year_month);
        }
        OkGo.<HnLiveRoomIncomeModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_INCOME))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnLiveRoomIncomeModel>() {
                    @Override
                    public void onRequestSuccess(HnLiveRoomIncomeModel model, String response) {
                        if (listener != null) {
                            if (!TextUtils.isEmpty(year_month)) {
                                listener.requestSuccess(LiveRoomIncome, "1", model);
                            } else {
                                listener.requestSuccess(LiveRoomIncome, "0", model);//初始化
                            }
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(LiveRoomIncome, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 房间内聊天记录
     */
    public void getRoomChatRecord(String room_id) {
        OkGo.<HnRoomChatRecordModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_CHAT_RECORD))
                .params("room_id", room_id)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomChatRecordModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomChatRecordModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RoomChatRecord, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RoomChatRecord, errCode, msg);
                        }
                    }
                });
    }

    public void sendSuspendNotify(String room_host_user_id, BaseRequestStateListener ll) {
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_SEND_SUSPEND_NOTIFY))
                .params("room_host_user_id", room_host_user_id)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (ll != null) {
                            ll.requestSuccess(RoomSendSuspendNotify, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (ll != null) {
                            ll.requestFail(RoomSendSuspendNotify, errCode, msg);
                        }
                    }
                });
    }

    public static void getTurnableUrl(BaseRequestStateListener ll) {
        OkGo.<HnGameEnterModel>post(NetConstant.setHttpUrl(HnUrl.ACTIVITY_TURNTABLE_URL))
                .isMultipart(true)
                .execute(new JsonCallback<HnGameEnterModel>() {
                    @Override
                    public void onRequestSuccess(HnGameEnterModel model, String response) {
                        if (ll != null) {
                            ll.requestSuccess("", "", model);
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

    public void getPartyRandomRoom() {
        OkGo.<HnRoomPartyRandomModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_PARTY_RANDOM_ROOM))
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomPartyRandomModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomPartyRandomModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RoomPartyRandom, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RoomPartyRandom, errCode, msg);
                        }
                    }
                });
    }

    public void getRoomOnlineUser(String room_id, int page) {
        HnHashMap param = new HnHashMap();
        param.put("room_id", room_id);
        param.put("page", page + "");
        param.put("pagesize", "20");
        OkGo.<TtRoomOnlineUserModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_USERS))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<TtRoomOnlineUserModel>() {
                    @Override
                    public void onRequestSuccess(TtRoomOnlineUserModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RoomOnlineUser, "", model);
                        }

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RoomOnlineUser, errCode, msg);
                        }

                    }
                });
    }

    public void getRoomOnlineUserNormal(String room_id, int page) {
        OkGo.<HnRoomOnlineUserModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_ONLINE_USER_NORMAL))
                .params("room_id", room_id)
                .params("page", page + "")
                .params("pagesize", "20")
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomOnlineUserModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomOnlineUserModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RoomOnlineUser, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RoomOnlineUser, errCode, msg);
                        }
                    }
                });
    }


    public void getRoomOnlineUserVip(String room_id, int page) {
        OkGo.<HnRoomOnlineUserModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_ONLINE_USER_VIP))
                .params("room_id", room_id)
                .params("page", page + "")
                .params("pagesize", "20")
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomOnlineUserModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomOnlineUserModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RoomOnlineUser, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RoomOnlineUser, errCode, msg);
                        }
                    }
                });
    }
    public void startPattedRoomStep(String room_id) {
        OkGo.<HnStringModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_PATTED_START))
                .params("room_id", room_id)
                .isMultipart(true)
                .execute(new JsonCallback<HnStringModel>() {
                    @Override
                    public void onRequestSuccess(HnStringModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RoomPattedStart, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RoomPattedStart, errCode, msg);
                        }
                    }
                });
    }
    public void addPattedRoomTime(String room_id) {
        OkGo.<HnStringModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_PATTED_ADD_TIME))
                .params("room_id", room_id)
                .isMultipart(true)
                .execute(new JsonCallback<HnStringModel>() {
                    @Override
                    public void onRequestSuccess(HnStringModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RoomPattedAddTime, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RoomPattedAddTime, errCode, msg);
                        }
                    }
                });
    }
    public void getPattedRoomGxInfo(String room_id) {
        OkGo.<HnRoomPattedGxInfoModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_PATTED_GET_GX_INFO))
                .params("room_id", room_id)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomPattedGxInfoModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomPattedGxInfoModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RoomPattedGXInfo, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RoomPattedGXInfo, errCode, msg);
                        }
                    }
                });
    }
    public void setPattedRoomGxInfo(String room_id,String intimacy_category_id,String bind_users) {

        OkGo.<HnRoomPattedGxResultModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_PATTED_SET_GX))
                .params("room_id", room_id)
                .params("bind_users", "-1".equals(intimacy_category_id)?"":bind_users)
                .params("intimacy_category_id", intimacy_category_id)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomPattedGxResultModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomPattedGxResultModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RoomPattedGXSet, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RoomPattedGXSet, errCode, msg);
                        }
                    }
                });
    }
    public void setPattedRoomFinishTime(String room_id) {
        OkGo.<HnRoomPattedGxResultModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_PATTED_SET_FINISH_TIME))
                .params("room_id", room_id)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomPattedGxResultModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomPattedGxResultModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(RoomPattedFinishTime, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(RoomPattedFinishTime, errCode, msg);
                        }
                    }
                });
    }

    /**获取拍卖关系参数*/
    public void getBidingRoomConfig(String room_id){
        OkGo.<BidingRoomConfigModel>post(NetConstant.setHttpUrl("/live/biding_room/getBidingConfig"))
                .params("room_id", room_id)
                .execute(new JsonCallback<BidingRoomConfigModel>() {
                    @Override
                    public void onRequestSuccess(BidingRoomConfigModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(BidingRoomConfig, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(BidingRoomConfig, errCode, msg);
                        }
                    }
                });
    }

    /**设置拍卖关系参数*/
    public void setBidingRoomConfig(String room_id, String relationId, String days, String price) {
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl("/live/biding_room/setBidingConfig"))
                .params("room_id", room_id)
                .params("intimacy_category_id", relationId)
                .params("intimacy_days", days)
                .params("biding_price", price)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
//                        if (listener != null) {
//                            listener.requestSuccess(SetBidingRoomConfig, "", model);
//                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
//                        if (listener != null) {
//                            listener.requestFail(SetBidingRoomConfig, errCode, msg);
//                        }
                    }
                });
    }

    /**取消设置拍卖关系参数*/
    public void cancelBidingRoomConfig(String room_id){
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl("/live/biding_room/cancelBidingConfig"))
                .params("room_id", room_id)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
//                        if (listener != null) {
//                            listener.requestSuccess(SetBidingRoomConfig, "", model);
//                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
//                        if (listener != null) {
//                            listener.requestFail(SetBidingRoomConfig, errCode, msg);
//                        }
                    }
                });
    }

    /**增加拍卖倒计时时间*/
    public void bidingRoomAddTime(String room_id){
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl("/live/biding_room/addBidingCountDown"))
                .params("room_id", room_id)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
//                        if (listener != null) {
//                            listener.requestSuccess(SetBidingRoomConfig, "", model);
//                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
//                        if (listener != null) {
//                            listener.requestFail(SetBidingRoomConfig, errCode, msg);
//                        }
                    }
                });
    }

    /**拍卖倒计时时间结束*/
    public void bidingRoomEnd(String room_id){
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl("/live/biding_room/endBidingCountDown"))
                .params("room_id", room_id)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
//                        if (listener != null) {
//                            listener.requestSuccess(SetBidingRoomConfig, "", model);
//                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
//                        if (listener != null) {
//                            listener.requestFail(SetBidingRoomConfig, errCode, msg);
//                        }
                    }
                });
    }

    /**主持拒绝拍卖人下麦申请*/
    public void bidingRoomRefuse(String room_id){
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl("/live/biding_room/hostRefuseQuit"))
                .params("room_id", room_id)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
//                        if (listener != null) {
//                            listener.requestSuccess(SetBidingRoomConfig, "", model);
//                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
//                        if (listener != null) {
//                            listener.requestFail(SetBidingRoomConfig, errCode, msg);
//                        }
                    }
                });
    }

    //获取游戏的详情
    public void getGameDetail(String gameId,String roomId) {
        OkGo.<HnRoomGameDetailtModel>get(NetConstant.setHttpUrl(HnUrl.ROOM_GAMES_DETAIL))
                .params("gameId", gameId)
                .params("roomId", roomId)
                .execute(new JsonCallback<HnRoomGameDetailtModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomGameDetailtModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(ROOM_GAMES_LIST_DETAIL, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(ROOM_GAMES_LIST_DETAIL, errCode, msg);
                        }
                    }
                });
    }

}
