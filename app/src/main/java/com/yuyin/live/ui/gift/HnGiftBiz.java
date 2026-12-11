package com.yuyin.live.ui.gift;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;

import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.writelog.HnWriteLogSDCard;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.HnGiftBackpackModel;
import com.reslibrarytwo.model.HnGiftListModel;
import com.reslibrarytwo.model.HnGiftScrawlModel;
import com.reslibrarytwo.model.HnTreasureModel;
import com.yuyin.live.ui.gift.dialog.HnGiftDialog;

import org.greenrobot.eventbus.EventBus;


/**
 */

public class HnGiftBiz {

    public static final String GiftData = "GiftData";
    public static final String GiftIndexBlindBoxV2 = "GiftIndexBlindBoxV2";
    public static final String GiftScrawlData = "GiftScrawlData";
    public static final String GiftBackpack = "GiftBackpack";
    public static final String GiftSend = "GiftSend";
    public static final String GiftSendScrawl = "GiftSendScrawl";
    public static final String GiftSendBackpack = "GiftSendBackpack";
    private Context context;
    private BaseRequestStateListener listener;

    public HnGiftBiz(Activity context) {
        this.context = context;
    }

    public void setListener(BaseRequestStateListener listener) {
        this.listener = listener;
    }


    /**
     * 获取礼物
     */
    public void getGiftIndex(boolean inRoom,String roomId,boolean switchTreasure) {
        HnHashMap param = new HnHashMap();
        param.put("time", "0");
        param.put("is_all", "N");
        if (inRoom) {
            param.put("position", "room");
            param.put("room_id", roomId);
        }else {
            param.put("red_envelope_chat", "Y");
        }
        param.put("show_fans_group_gift", "Y");
        OkGo.<HnGiftListModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_GIFT_INDEX))
                .params(param)
//                .isMultipart(true)
                .execute(new JsonCallback<HnGiftListModel>() {
                    @Override
                    public void onRequestSuccess(HnGiftListModel model, String response) {
                       if (listener != null) {
                            listener.requestSuccess(GiftData,switchTreasure?"Y":"N" , model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(GiftData, errCode, msg);
                        }
                    }
                });
    }

    /** 临时从礼物索引获取商城需要展示的新盲盒 v2。 */
    public void getGiftIndexBlindBoxV2ForMall() {
        HnHashMap param = new HnHashMap();
        param.put("time", "0");
        param.put("is_all", "N");
        param.put("red_envelope_chat", "Y");
        param.put("show_fans_group_gift", "Y");
        OkGo.<HnGiftListModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_GIFT_INDEX))
                .params(param)
                .execute(new JsonCallback<HnGiftListModel>() {
                    @Override
                    public void onRequestSuccess(HnGiftListModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(GiftIndexBlindBoxV2, response, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(GiftIndexBlindBoxV2, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 获取礼物
     */
    public void getGiftTreasure() {
        HnHashMap param = new HnHashMap();
        param.put("time", "0");
        param.put("is_all", "N");
        OkGo.<HnTreasureModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_GIFT_TREASURE_LIST))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnTreasureModel>() {
                    @Override
                    public void onRequestSuccess(HnTreasureModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(GiftData, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(GiftData, errCode, msg);
                        }
                    }
                });
    }

    public void getScrawlGiftIndex() {
        OkGo.<HnGiftScrawlModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_GIFT_DRAW_INDEX))
                .execute(new JsonCallback<HnGiftScrawlModel>() {
                    @Override
                    public void onRequestSuccess(HnGiftScrawlModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(GiftScrawlData, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(GiftScrawlData, errCode, msg);
                        }
                    }
                });
    }


    /**
     * 获取背包礼物
     *
     * @param mInRoom
     * @param mRoomOrPostId
     */
    public void getGiftBackpack(boolean mInRoom, String mRoomOrPostId,boolean needTreasure) {
        OkGo.<HnGiftBackpackModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_KNAPSACK_GIFT))
                .params("room_id", mInRoom ? mRoomOrPostId : "")
                .params("gift_treasure", needTreasure ? 1 : 0)
                .execute(new JsonCallback<HnGiftBackpackModel>() {
                    @Override
                    public void onRequestSuccess(HnGiftBackpackModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(GiftBackpack, null, model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(GiftBackpack, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 赠送礼物
     */
    public void sendGift(String roomId, String giftId, String userIds, long sendNum, String sendType, boolean publicChat, String giftType, boolean dismissDialog) {
        sendGift(roomId, giftId, userIds, sendNum, sendType, publicChat, null, giftType, dismissDialog);
    }

    public void sendGift(String roomId, String giftId, String userIds, long sendNum, String sendType, String wallContent, boolean publicChat) {
        sendGift(roomId, giftId, userIds, sendNum, sendType, publicChat, wallContent, HnGiftDialog.GIFT_Gift, false);
    }

    public void sendGift(String roomId, String giftId, String userIds, long sendNum, String sendType,
                         boolean publicChat, String wallContent, String giftType, boolean dismissDialog) {
        if (listener != null) listener.requesting();
        HnHashMap param = new HnHashMap();
        String sendUrl;
        if (HnGiftDialog.SendUserCommunity.equals(sendType)) {
            param.put("gift_number", sendNum + "");
            param.put("posts_id", roomId + "");
            param.put("gift_id", giftId);
            sendUrl = NetConstant.setHttpUrl(HnUrl.USER_SHORTPOSTS_SEND_GIFT);
        } else if (HnGiftDialog.GIFT_Treasure.equals(giftType)) {
            if (HnUserControl.getInstance().isMe(userIds)) {
                sendUrl = NetConstant.setHttpUrl(HnUrl.LIVE_GIFT_SEND_TREASURE_MINE);
            } else {
                sendUrl = NetConstant.setHttpUrl(HnUrl.LIVE_GIFT_SEND_TREASURE);
                param.put("user_ids", userIds);
                if (!TextUtils.isEmpty(roomId) &&!publicChat){
                    param.put("client_send_flg_new", "Y");
                    param.put("client_send_flg_user", "Y");
                }
            }
            if (!TextUtils.isEmpty(roomId)) {
                param.put(publicChat ? "public_chat_room_id" : "room_id", roomId);
            }
            param.put("category", giftId);
            param.put("gift_number", sendNum + "");
        } else {
            sendUrl = NetConstant.setHttpUrl(HnUrl.LIVE_GIFT_SEND);
            if (!TextUtils.isEmpty(roomId)) {
                param.put(publicChat ? "public_chat_room_id" : "room_id", roomId);
                if (!publicChat) {
                    param.put("client_send_flg", "Y");
                }
            }
            param.put("gift_id", giftId);
            param.put("gift_number", sendNum + "");
            param.put("user_ids", userIds);
        }
        if (!TextUtils.isEmpty(wallContent)) {
            param.put("love_wall_content", wallContent);
        }

        OkGo.<HnSendGiftModel>post(sendUrl)
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnSendGiftModel>() {
                    @Override
                    public void onRequestSuccess(HnSendGiftModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(GiftSend, dismissDialog && !HnGiftDialog.GIFT_Treasure.equals(giftType)? "Y" : "N", model);
                        }
                        if (param.containsKey("client_send_flg") || param.containsKey("client_send_flg_user")) {
                            EventBus.getDefault().post(model);
                            HnWriteLogSDCard.writeLog("发送礼物推送", param.toString());
                        }

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(GiftSend, errCode, msg);
                        }
                    }
                });
    }


    public void sendGift(String roomId, String userIds, String giftJson, String sendType) {
        if (listener != null) listener.requesting();
        HnHashMap param = new HnHashMap();

        param.put("room_id", roomId);
        param.put("special_gift_json", giftJson);
        param.put("user_ids", userIds);

        OkGo.<HnSendGiftModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_GIFT_SENDSPECIAL))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnSendGiftModel>() {
                    @Override
                    public void onRequestSuccess(HnSendGiftModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(GiftSendScrawl, null, model);
                        }

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(GiftSendScrawl, errCode, msg);
                        }
                    }
                });
    }

    /**
     * 赠送礼物
     */
    public void sendGiftBackpack(String roomId, String giftBackpackId, String userIds,
                                 long sendNum, String sendType, boolean publicChat,
                                 boolean dismissDialog,String giftType,String giftId,String knapsack_category) {
        if (listener != null) listener.requesting();
        HnHashMap param = new HnHashMap();
        String sendUrl = null;
        if (HnGiftDialog.SendUserCommunity.equals(sendType)) {
            param.put("gift_number", sendNum + "");
            param.put("posts_id", roomId + "");
            param.put("knapsack_item_id", giftBackpackId);
            sendUrl = NetConstant.setHttpUrl(HnUrl.USER_SHORTPOSTS_SEND_GIFT);
        }else if (HnGiftDialog.GIFT_Treasure.equals(giftType)) {
            if (HnUserControl.getInstance().isMe(userIds)) {
                sendUrl = NetConstant.setHttpUrl(HnUrl.LIVE_GIFT_SEND_TREASURE_MINE);
            } else {
                sendUrl = NetConstant.setHttpUrl(HnUrl.LIVE_GIFT_SEND_TREASURE);
                param.put("user_ids", userIds);
                if (!TextUtils.isEmpty(roomId) &&!publicChat){
                    param.put("client_send_flg_new", "Y");
                    param.put("client_send_flg_user", "Y");
                }
            }
            if (!TextUtils.isEmpty(roomId)) {
                param.put(publicChat ? "public_chat_room_id" : "room_id", roomId);
            }
            param.put("category", giftId);
            param.put("knapsack_category", knapsack_category);
            param.put("gift_number", sendNum + "");
        }  else {
            sendUrl = NetConstant.setHttpUrl(HnUrl.USER_KNAPSACK_SEND_GIFT);
            if (publicChat) {
                param.put("public_chat_room_id", roomId);
            } else if (!TextUtils.isEmpty(roomId)) {
                param.put("room_id", roomId);
                param.put("client_send_flg", "Y");

            }
            param.put("knapsack_item_id", giftBackpackId);
            param.put("gift_number", sendNum + "");
            param.put("user_ids", userIds);

        }
        OkGo.<HnSendGiftModel>post(sendUrl)
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnSendGiftModel>() {
                    @Override
                    public void onRequestSuccess(HnSendGiftModel model, String response) {
                        if (listener != null) {
                            model.getD().setGift_id(giftId);
                            listener.requestSuccess(GiftSendBackpack, dismissDialog ? "Y" : "N", model);
                        }


                        if (param.containsKey("client_send_flg") || param.containsKey("client_send_flg_user")) {
                            EventBus.getDefault().post(model);
                            HnWriteLogSDCard.writeLog("发送礼物推送22222", param.toString());
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) {
                            listener.requestFail(GiftSendBackpack, errCode, msg);
                        }
                    }
                });
    }

    public void sendGiftBackpack(String roomId, String giftBackpackId, String userIds, long sendNum, String sendType, boolean publicChat, BaseRequestStateListener mListener) {
        HnHashMap param = new HnHashMap();
        String sendUrl = null;
        if (HnGiftDialog.SendUserCommunity.equals(sendType)) {
            param.put("gift_number", sendNum + "");
            param.put("posts_id", roomId + "");
            param.put("knapsack_item_id", giftBackpackId);
            sendUrl = NetConstant.setHttpUrl(HnUrl.USER_SHORTPOSTS_SEND_GIFT);
        } else {
            sendUrl = NetConstant.setHttpUrl(HnUrl.USER_KNAPSACK_SEND_GIFT);
            if (publicChat) {
                param.put("public_chat_room_id", roomId);
            } else if (!TextUtils.isEmpty(roomId)) {
                param.put("room_id", roomId);
                param.put("client_send_flg", "Y");

            }
            param.put("knapsack_item_id", giftBackpackId);
            param.put("gift_number", sendNum + "");
            param.put("user_ids", userIds);

        }
        OkGo.<HnSendGiftModel>post(sendUrl)
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnSendGiftModel>() {
                    @Override
                    public void onRequestSuccess(HnSendGiftModel model, String response) {
                        if (mListener != null) {
                            mListener.requestSuccess(GiftSendBackpack, "", model);
                        }
                        if (param.containsKey("client_send_flg")) {
                            EventBus.getDefault().post(model);
                            HnWriteLogSDCard.writeLog("发送礼物推送22222", param.toString());
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (mListener != null) {
                            mListener.requestFail(GiftSendBackpack, errCode, msg);
                        }
                    }
                });
    }
}
