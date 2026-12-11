package com.yuyin.live.ui.chat.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.text.TextUtils;

import com.rance.chatui.enity.IMMessageImpl;
import com.reslibrarytwo.model.BaseResponseModel;

import java.util.List;

/**
 */

public class HnPublicChatHistoryModel extends BaseResponseModel {

    /**
     * d : {"list":[{"user_id":"63","user_avatar":"http://thirdwx.qlogo.cn/mmopen/vi_32/XN5JWV1ScFoSgrVLRTicVFaM233UtlRNtSRMsfER9S6RUO3x5I3N2QpbjJqUQGfribp14qpjxEyMoTxkMrjqPovQ/132","user_nickname":"hhhhh","user_avatar_frame":"0","user_bubble":"53","public_chat_content":"123123331231","public_chat_extra":{"fromUser":{"user_id":"63","user_nickname":"hhhhh","user_avatar":"http://thirdwx.qlogo.cn/mmopen/vi_32/XN5JWV1ScFoSgrVLRTicVFaM233UtlRNtSRMsfER9S6RUO3x5I3N2QpbjJqUQGfribp14qpjxEyMoTxkMrjqPovQ/132","user_avatar_frame":"0","user_bubble_info":{"user_bubble_source":"https://tiantong-1259630769.image.myqcloud.com/file/20191108/1573196094728015@2x.png","user_bubble_9patch":"https://tiantong-1259630769.image.myqcloud.com/file/20191104/1572865547417513.png","user_bubble_gif_list":{"left_top":"","right_top":"","left_bottom":"","right_bottom":"https://tiantong-1259630769.image.myqcloud.com/image/20191104/1572866317805627.gif","left_bottom_2":"https://tiantong-1259630769.image.myqcloud.com/image/20191104/1572865571804691.png","right_bottom_2":""}},"user_frame_source":"","user_bubble":"53"},"toUser":{"user_id":"0","user_nickname":"","user_avatar":""},"content":"123123331231","readType":"normal","msgType":"public_chat_word","time":1574334335,"original_content":6003},"public_chat_create_time":"1574334335"}]}
     * r : 16.660928726196ms
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }


    public static class DBean {
        private List<ListBean> list;

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean {
            /**
             * user_id : 63
             * user_avatar : http://thirdwx.qlogo.cn/mmopen/vi_32/XN5JWV1ScFoSgrVLRTicVFaM233UtlRNtSRMsfER9S6RUO3x5I3N2QpbjJqUQGfribp14qpjxEyMoTxkMrjqPovQ/132
             * user_nickname : hhhhh
             * user_avatar_frame : 0
             * user_bubble : 53
             * public_chat_content : 123123331231
             * public_chat_extra : {"fromUser":{"user_id":"63","user_nickname":"hhhhh","user_avatar":"http://thirdwx.qlogo.cn/mmopen/vi_32/XN5JWV1ScFoSgrVLRTicVFaM233UtlRNtSRMsfER9S6RUO3x5I3N2QpbjJqUQGfribp14qpjxEyMoTxkMrjqPovQ/132","user_avatar_frame":"0","user_bubble_info":{"user_bubble_source":"https://tiantong-1259630769.image.myqcloud.com/file/20191108/1573196094728015@2x.png","user_bubble_9patch":"https://tiantong-1259630769.image.myqcloud.com/file/20191104/1572865547417513.png","user_bubble_gif_list":{"left_top":"","right_top":"","left_bottom":"","right_bottom":"https://tiantong-1259630769.image.myqcloud.com/image/20191104/1572866317805627.gif","left_bottom_2":"https://tiantong-1259630769.image.myqcloud.com/image/20191104/1572865571804691.png","right_bottom_2":""}},"user_frame_source":"","user_bubble":"53"},"toUser":{"user_id":"0","user_nickname":"","user_avatar":""},"content":"123123331231","readType":"normal","msgType":"public_chat_word","time":1574334335,"original_content":6003}
             * public_chat_create_time : 1574334335
             */

            private String user_id;
            private String user_avatar;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar_frame;
            private String user_bubble;
            private String user_show_new;
            private String public_chat_content;
            private PublicChatExtraBean public_chat_extra;
            private String public_chat_create_time;
            private int color;

            /**
             * 获取自己的昵称
             */
            public  String getUserNameMaxLength() {
                if ( !TextUtils.isEmpty(getUser_nickname())) {
                    if (getUser_nickname().length() > 6) {
                        return getUser_nickname().substring(0, 5) + "...";
                    }
                    return getUser_nickname();
                } else {
                    return "";
                }
            }

            public int getColor() {
                return color;
            }

            public void setColor(int color) {
                this.color = color;
            }

            public String getUser_show_new() {
                return user_show_new;
            }

            public void setUser_show_new(String user_show_new) {
                this.user_show_new = user_show_new;
            }

            public String getUser_id() {
                return user_id;
            }

            public void setUser_id(String user_id) {
                this.user_id = user_id;
            }

            public String getUser_avatar() {
                return user_avatar;
            }

            public void setUser_avatar(String user_avatar) {
                this.user_avatar = user_avatar;
            }

            public String getUser_nickname() {
                return user_nickname;
            }

            public void setUser_nickname(String user_nickname) {
                this.user_nickname = user_nickname;
            }

            public HnColorfulNicknameBean getUser_colorful_nickname() {
                return user_colorful_nickname;
            }

            public void setUser_colorful_nickname(HnColorfulNicknameBean user_colorful_nickname) {
                this.user_colorful_nickname = user_colorful_nickname;
            }

            public String getUser_avatar_frame() {
                return user_avatar_frame;
            }

            public void setUser_avatar_frame(String user_avatar_frame) {
                this.user_avatar_frame = user_avatar_frame;
            }

            public String getUser_bubble() {
                return user_bubble;
            }

            public void setUser_bubble(String user_bubble) {
                this.user_bubble = user_bubble;
            }

            public String getPublic_chat_content() {
                return public_chat_content;
            }

            public void setPublic_chat_content(String public_chat_content) {
                this.public_chat_content = public_chat_content;
            }

            public PublicChatExtraBean getPublic_chat_extra() {
                return public_chat_extra;
            }

            public void setPublic_chat_extra(PublicChatExtraBean public_chat_extra) {
                this.public_chat_extra = public_chat_extra;
            }

            public String getPublic_chat_create_time() {
                return public_chat_create_time;
            }

            public void setPublic_chat_create_time(String public_chat_create_time) {
                this.public_chat_create_time = public_chat_create_time;
            }

            public static class PublicChatExtraBean {
                /**
                 * fromUser : {"user_id":"63","user_nickname":"hhhhh","user_avatar":"http://thirdwx.qlogo.cn/mmopen/vi_32/XN5JWV1ScFoSgrVLRTicVFaM233UtlRNtSRMsfER9S6RUO3x5I3N2QpbjJqUQGfribp14qpjxEyMoTxkMrjqPovQ/132","user_avatar_frame":"0","user_bubble_info":{"user_bubble_source":"https://tiantong-1259630769.image.myqcloud.com/file/20191108/1573196094728015@2x.png","user_bubble_9patch":"https://tiantong-1259630769.image.myqcloud.com/file/20191104/1572865547417513.png","user_bubble_gif_list":{"left_top":"","right_top":"","left_bottom":"","right_bottom":"https://tiantong-1259630769.image.myqcloud.com/image/20191104/1572866317805627.gif","left_bottom_2":"https://tiantong-1259630769.image.myqcloud.com/image/20191104/1572865571804691.png","right_bottom_2":""}},"user_frame_source":"","user_bubble":"53"}
                 * toUser : {"user_id":"0","user_nickname":"","user_avatar":""}
                 * content : 123123331231
                 * readType : normal
                 * msgType : public_chat_word
                 * time : 1574334335
                 * original_content : 6003
                 */

                private IMMessageImpl.UserBean fromUser;
                private IMMessageImpl.UserBean toUser;
                private IMMessageImpl.GiftBean gift;
                private String content;
                private String readType;
                private String msgType;
                private String activity_code;
                private String room_id;
                private String room_name;

                private long time;

                public String getRoom_name() {
                    return room_name;
                }

                public void setRoom_name(String room_name) {
                    this.room_name = room_name;
                }

                public String getRoom_id() {
                    return room_id;
                }

                public void setRoom_id(String room_id) {
                    this.room_id = room_id;
                }

                public IMMessageImpl.GiftBean getGift() {
                    return gift;
                }

                public void setGift(IMMessageImpl.GiftBean gift) {
                    this.gift = gift;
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

                public String getActivity_code() {
                    return activity_code;
                }

                public void setActivity_code(String activity_code) {
                    this.activity_code = activity_code;
                }

                public long getTime() {
                    return time;
                }

                public void setTime(long time) {
                    this.time = time;
                }




            }
        }
    }
}
