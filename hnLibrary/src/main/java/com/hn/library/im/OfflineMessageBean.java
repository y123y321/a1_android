package com.hn.library.im;

import com.tencent.imsdk.v2.V2TIMConversation;

import io.reactivex.annotations.NonNull;

public class OfflineMessageBean {

    public int version = 1;
    public int chatType = V2TIMConversation.V2TIM_C2C;
    public int action = 1;
    public String sender = "";
    public String nickname = "";
    public String faceUrl = "";
    public String content = "";
    // 发送时间戳，单位秒
    // seconds
    public long sendTime = 0;

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    @NonNull
    @Override
    public String toString() {
        return "OfflineMessageBean{"
                + "version=" + version + ", chatType='" + chatType + '\'' + ", action=" + action + ", sender=" + sender + ", nickname=" + nickname
                + ", faceUrl=" + faceUrl + ", content=" + content + ", sendTime=" + sendTime + '}';
    }
}
