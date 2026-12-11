package com.yuyin.live.ui.gift;

import android.text.TextUtils;

import com.google.gson.Gson;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.lzy.okgo.OkGo;
import com.yuyin.live.ui.gift.model.HnBlindBoxV2DetailModel;
import com.yuyin.live.ui.gift.model.HnBlindBoxV2DrawModel;

import java.util.List;

public class HnBlindBoxV2Biz {

    public static final String Detail = "BlindBoxV2Detail";
    public static final String Draw = "BlindBoxV2Draw";

    private final BaseRequestStateListener listener;

    public HnBlindBoxV2Biz(BaseRequestStateListener listener) {
        this.listener = listener;
    }

    public void getDetail(String configId) {
        if (listener != null) listener.requesting();
        HnHashMap params = new HnHashMap();
        params.put("blind_box_v2_config_id", configId);
        OkGo.<HnBlindBoxV2DetailModel>get(NetConstant.setHttpUrl(HnUrl.LIVE_BLIND_BOX_V2_DETAIL))
                .tag(this)
                .params(params)
                .execute(new JsonCallback<HnBlindBoxV2DetailModel>() {
                    @Override
                    public void onRequestSuccess(HnBlindBoxV2DetailModel model, String response) {
                        if (listener != null) listener.requestSuccess(Detail, response, model);
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) listener.requestFail(Detail, errCode, msg);
                    }
                });
    }

    public void draw(String requestId, String configId, String scene, String roomId, String recipientUserId) {
        draw(requestId, configId, scene, roomId, recipientUserId, 1);
    }

    /**
     * 按盲盒配置抽取一个收礼人的多个盲盒。
     */
    public void draw(String requestId, String configId, String scene, String roomId, String recipientUserId,
                     int drawCount) {
        if (listener != null) listener.requesting();
        boolean room = "room".equals(scene);
        int safeDrawCount = Math.max(1, drawCount);
        if ((!room && !"mall".equals(scene))
                || (room && (TextUtils.isEmpty(roomId) || "0".equals(roomId)
                || TextUtils.isEmpty(recipientUserId)))
                || (!room && !TextUtils.isEmpty(recipientUserId))) {
            if (listener != null) listener.requestFail(Draw, -1, "请选择单个房间收礼人");
            return;
        }
        HnHashMap params = new HnHashMap();
        params.put("request_id", requestId);
        params.put("blind_box_v2_config_id", configId);
        params.put("scene", scene);
        params.put("room_id", room ? roomId : "0");
        if (room) {
            params.put("recipient_user_id", recipientUserId);
        }
        if (safeDrawCount > 1) {
            params.put("draw_count", String.valueOf(safeDrawCount));
        }
        executeDraw(params);
    }

    public void drawInRoom(String requestId, String configId, String roomId, List<Recipient> recipients) {
        if (listener != null) listener.requesting();
        if (TextUtils.isEmpty(roomId) || "0".equals(roomId)
                || recipients == null || recipients.isEmpty()) {
            if (listener != null) listener.requestFail(Draw, -1, "请选择房间收礼人");
            return;
        }
        for (Recipient recipient : recipients) {
            if (recipient == null || recipient.user_id <= 0 || recipient.count <= 0) {
                if (listener != null) listener.requestFail(Draw, -1, "房间收礼人或赠送数量无效");
                return;
            }
        }
        HnHashMap params = new HnHashMap();
        params.put("request_id", requestId);
        params.put("blind_box_v2_config_id", configId);
        params.put("scene", "room");
        params.put("room_id", roomId);
        params.put("recipients", new Gson().toJson(recipients));
        executeDraw(params);
    }

    public static class Recipient {
        private final long user_id;
        private final int count;

        public Recipient(long userId, int count) {
            this.user_id = userId;
            this.count = count;
        }
    }

    private void executeDraw(HnHashMap params) {
        OkGo.<HnBlindBoxV2DrawModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_BLIND_BOX_V2_DRAW))
                .tag(this)
                .params(params)
                .isMultipart(true)
                .execute(new JsonCallback<HnBlindBoxV2DrawModel>() {
                    @Override
                    public void onRequestSuccess(HnBlindBoxV2DrawModel model, String response) {
                        if (listener != null) listener.requestSuccess(Draw, response, model);
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (listener != null) listener.requestFail(Draw, errCode, msg);
                    }
                });
    }

    public void cancel() {
        OkGo.getInstance().cancelTag(this);
    }
}
