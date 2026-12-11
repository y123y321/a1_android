package com.hn.library.websocket;

import android.os.Handler;
import android.text.TextUtils;

import com.google.gson.Gson;
import com.hn.library.HnBaseApplication;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.websocket.model.WebSocketArriveModel;
import com.hn.library.websocket.model.WebSocketUrlModel;
import com.hn.library.writelog.HnWriteLogSDCard;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.utils.HttpUtils;

import androidx.annotation.Nullable;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;

import static com.hn.library.utils.HnUtils.checkConnectionOk;

public class WebSocketHandler extends WebSocketListener {
    private static final String TAG = "WebSocketHandler";
    private int mRoomHeartNum = 0, mResetNum = 0;
    private Gson mGson;
    private String wsUrl;

    private WebSocket webSocket;

    private WebSocketConnectStatus status;

    private OkHttpClient client = new OkHttpClient.Builder()
            .build();

    private WebSocketHandler() {

    }

    private static WebSocketHandler INST;

    public static WebSocketHandler getInstance() {
        if (INST == null) {
            synchronized (WebSocketHandler.class) {
                if (INST == null) {
                    INST = new WebSocketHandler();
                }
            }
        }
        return INST;
    }

    public WebSocketConnectStatus getStatus() {
        return status;
    }

    public void connect(String url) {
        if (!checkConnectionOk(HnBaseApplication.getContext())) {
            return;
        }
        this.wsUrl = url;
        //构造request对象
        Request request = new Request.Builder()
                .url(wsUrl)
                .build();

        webSocket = client.newWebSocket(request, this);
        status = WebSocketConnectStatus.Connecting;
    }

    public void reConnect() {
        HnWriteLogSDCard.writeLog(TAG, "reConnect: 重连");
        if (webSocket != null) {
            mResetNum++;
            webSocket = client.newWebSocket(webSocket.request(), this);
            HnWriteLogSDCard.writeLog(TAG, "reConnect: 重连mResetNum：" + mResetNum);
        }
    }

    public void send(String text) {
        if (webSocket != null) {
            HnWriteLogSDCard.writeLog(TAG, "send： " + text);
            webSocket.send(text);
        }
    }

    /**
     * 房间心跳
     *
     * @param tag
     * @param text
     */
    public void sendRoomHeart(String tag, String text, boolean clear) {
        if (clear) {
            mRoomHeartNum = 0;
        }
        if (mRoomHeartNum >= 5) {
            close();
            reConnect();
            HnWriteLogSDCard.writeLog(TAG + "：" + tag, "sendRoomHeart：roomId： " + text + "，mRoomHeartNum：" + mRoomHeartNum);
        } else if (webSocket != null) {
            HnWriteLogSDCard.writeLog(TAG + "：" + tag, "sendRoomHeart：roomId： " + text);
            webSocket.send(text);
            mRoomHeartNum++;
        }
    }

    public void cancel() {
        if (webSocket != null) {
            webSocket.cancel();
        }
    }

    public void close() {
        if (webSocket != null) {
            webSocket.close(1000, null);
        }
    }

    @Override
    public void onOpen(WebSocket webSocket, Response response) {
        super.onOpen(webSocket, response);
        HnWriteLogSDCard.writeLog(TAG, "onOpen");
        mResetNum = 0;
        mRoomHeartNum = 0;
        this.status = WebSocketConnectStatus.Open;
        if (mSocketIOCallBack != null) {
            mSocketIOCallBack.onOpen();
        }
    }

    @Override
    public void onMessage(WebSocket webSocket, String text) {
        super.onMessage(webSocket, text);
        status = WebSocketConnectStatus.Open;
        HnWriteLogSDCard.writeLog(TAG, "onMessageArrive: " + text);
        mResetNum = 0;
        if (!TextUtils.isEmpty(text)) {
            try {
                if (mGson == null) mGson = new Gson();
                WebSocketArriveModel model = mGson.fromJson(text, WebSocketArriveModel.class);
                if (model != null) {
                    if (mSocketIOCallBack != null) {
                        mSocketIOCallBack.onMessage(model.getCode(), model, text);
                    }
                    if (WebSocketCodeAndType.getInstance().CODE_Room_Heart == model.getCode() ||
                            WebSocketCodeAndType.getInstance().CODE_Room_NotIn == model.getCode() ||
                            WebSocketCodeAndType.getInstance().CODE_Room_Squeeze == model.getCode()) {
                        mRoomHeartNum--;
                    }
                } else {
                    if (mSocketIOCallBack != null) {
                        mSocketIOCallBack.onMessage(WebSocketCodeAndType.getInstance().CODE_ParamError, null, text);
                    }
                }
            } catch (Exception e) {

            }
        }

    }

    @Override
    public void onMessage(WebSocket webSocket, ByteString bytes) {
        super.onMessage(webSocket, bytes);
    }

    @Override
    public void onClosing(WebSocket webSocket, int code, String reason) {
        super.onClosing(webSocket, code, reason);
        this.status = WebSocketConnectStatus.Closing;
        mResetNum = 0;
        mRoomHeartNum = 0;
        HnWriteLogSDCard.writeLog(TAG, "onClosing");
    }

    @Override
    public void onClosed(WebSocket webSocket, int code, String reason) {
        super.onClosed(webSocket, code, reason);
        HnWriteLogSDCard.writeLog(TAG, "onClosed");
        this.status = WebSocketConnectStatus.Closed;
        mResetNum = 0;
        mRoomHeartNum = 0;
        if (mSocketIOCallBack != null) {
            mSocketIOCallBack.onClose();
        }
    }

    @Override
    public void onFailure(WebSocket webSocket, Throwable t, @Nullable Response response) {
        super.onFailure(webSocket, t, response);
        HnWriteLogSDCard.writeLog(TAG, "onFailure: " + t.toString() + "，mResetNum：" + mResetNum);
        t.printStackTrace();
        mRoomHeartNum = 0;
        this.status = WebSocketConnectStatus.Canceled;
        if (mSocketIOCallBack != null) {
            mSocketIOCallBack.onConnectError(t);
        }
        if (!TextUtils.isEmpty(wsUrl) && mResetNum < 5 && checkConnectionOk(HnBaseApplication.getContext())) {
            HttpUtils.runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    new Handler().postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            reConnect();
                        }
                    }, 1000 * 10);
                }
            });
        }
    }


    private WebSocketCallBack mSocketIOCallBack;

    public void setSocketIOCallBack(WebSocketCallBack callBack) {
        mSocketIOCallBack = callBack;
    }

    public void removeSocketIOCallBack() {
        mSocketIOCallBack = null;
    }

    public boolean haveWebSocket() {
        if (!TextUtils.isEmpty(wsUrl) && (this.status == WebSocketConnectStatus.Connecting || this.status == WebSocketConnectStatus.Open)) {
            return true;
        } else {
            return false;
        }
    }

    public void getWebSocketUrl(BaseRequestStateListener listener) {
        OkGo.<WebSocketUrlModel>post(NetConstant.setHttpUrl(HnUrl.USER_PROFILE_WEBSOCKETURL))
                .isMultipart(true)
                .execute(new JsonCallback<WebSocketUrlModel>() {
                    @Override
                    public void onRequestSuccess(WebSocketUrlModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess("", model.getD().getUrl(), model.getD());
                        }

                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail("", code, msg);
                        }
                    }
                });
    }
}
