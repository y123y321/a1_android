package com.hn.library.websocket;

import com.hn.library.websocket.model.WebSocketArriveModel;

public interface WebSocketCallBack {
    void onConnectError(Throwable t);

    void onClose();

    void onOpen();

    void onMessage(int code, WebSocketArriveModel bean, String content);
}
