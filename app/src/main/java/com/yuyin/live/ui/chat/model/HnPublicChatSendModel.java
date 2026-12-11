package com.yuyin.live.ui.chat.model;

import com.rance.chatui.enity.IMMessageImpl;
import com.rance.chatui.enity.MessageInfo;
import com.reslibrarytwo.model.BaseResponseModel;

/**
 */

public class HnPublicChatSendModel extends BaseResponseModel {

    /**
     * d : {"user_coin":"100","fromUser":{"user_id":"63","user_nickname":"hhhhh","user_avatar":"http://thirdwx.qlogo.cn/mmopen/vi_32/XN5JWV1ScFoSgrVLRTicVFaM233UtlRNtSRMsfER9S6RUO3x5I3N2QpbjJqUQGfribp14qpjxEyMoTxkMrjqPovQ/132","user_avatar_frame":"","user_frame_source":"","user_bubble":"","user_bubble_info":{"user_bubble_source":"https://tiantong-1259630769.image.myqcloud.com/file/20191108/1573196094728015@2x.png","user_bubble_9patch":"https://tiantong-1259630769.image.myqcloud.com/file/20191104/1572865547417513.png","user_bubble_gif_list":{"left_top":"","right_top":"","left_bottom":"","right_bottom":"https://tiantong-1259630769.image.myqcloud.com/image/20191104/1572866317805627.gif","left_bottom_2":"https://tiantong-1259630769.image.myqcloud.com/image/20191104/1572865571804691.png","right_bottom_2":""}}},"toUser":{"user_id":"0","user_nickname":"","user_avatar":""},"content":"123123331231","readType":"normal","msgType":"public_chat_word","time":1574334335,"original_content":6003}
     * r : 368.901014328ms
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {

        /**
         * user_coin : 100
         * fromUser : {"user_id":"63","user_nickname":"hhhhh","user_avatar":"http://thirdwx.qlogo.cn/mmopen/vi_32/XN5JWV1ScFoSgrVLRTicVFaM233UtlRNtSRMsfER9S6RUO3x5I3N2QpbjJqUQGfribp14qpjxEyMoTxkMrjqPovQ/132","user_avatar_frame":"","user_frame_source":"","user_bubble":"","user_bubble_info":{"user_bubble_source":"https://tiantong-1259630769.image.myqcloud.com/file/20191108/1573196094728015@2x.png","user_bubble_9patch":"https://tiantong-1259630769.image.myqcloud.com/file/20191104/1572865547417513.png","user_bubble_gif_list":{"left_top":"","right_top":"","left_bottom":"","right_bottom":"https://tiantong-1259630769.image.myqcloud.com/image/20191104/1572866317805627.gif","left_bottom_2":"https://tiantong-1259630769.image.myqcloud.com/image/20191104/1572865571804691.png","right_bottom_2":""}}}
         * toUser : {"user_id":"0","user_nickname":"","user_avatar":""}
         * content : 123123331231
         * readType : normal
         * msgType : public_chat_word
         * time : 1574334335
         * original_content : 6003
         */


        private String user_coin;
        private IMMessageImpl.UserBean fromUser;
        private IMMessageImpl.UserBean toUser;
        private String content;
        private String readType;
        private String msgType;
        private int time;
        private int original_content;
        private int intervalSecond;

        public int getIntervalSecond() {
            return intervalSecond;
        }

        public void setIntervalSecond(int intervalSecond) {
            this.intervalSecond = intervalSecond;
        }

        public String getUser_coin() {
            return user_coin;
        }

        public void setUser_coin(String user_coin) {
            this.user_coin = user_coin;
        }

        public IMMessageImpl.UserBean getFromUser() {
            return fromUser;
        }

        public void setFromUser(IMMessageImpl.UserBean fromUser) {
            this.fromUser = fromUser;
        }

        public IMMessageImpl.UserBean getToUser() {
            return toUser;
        }

        public void setToUser(IMMessageImpl.UserBean toUser) {
            this.toUser = toUser;
        }

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }

        public String getReadType() {
            return readType;
        }

        public void setReadType(String readType) {
            this.readType = readType;
        }

        public String getMsgType() {
            return msgType;
        }

        public void setMsgType(String msgType) {
            this.msgType = msgType;
        }

        public int getTime() {
            return time;
        }

        public void setTime(int time) {
            this.time = time;
        }

        public int getOriginal_content() {
            return original_content;
        }

        public void setOriginal_content(int original_content) {
            this.original_content = original_content;
        }

    }
}
