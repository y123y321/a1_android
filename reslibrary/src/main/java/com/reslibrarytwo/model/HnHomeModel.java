package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.text.TextUtils;

import java.util.List;

public class HnHomeModel extends BaseResponseModel {

    /**
     * d : {"room_id":"public001","top_msg_coin":1000,"top_msg":{"user_id":"0","user_number":"","user_nickname":"","user_rich_level":"","user_charm_level":"","user_avatar":"","user_avatar_frame":"","user_frame_source":"","msg_content":"","duration":0,"user_nobility_source":""},"technician_show_avatar":"http://thirdwx.qlogo.cn/mmopen/vi_32/XN5JWV1ScFoSgrVLRTicVFaM233UtlRNtSRMsfER9S6RUO3x5I3N2QpbjJqUQGfribp14qpjxEyMoTxkMrjqPovQ/132,http://thirdwx.qlogo.cn*   /mmopen/vi_32/XN5JWV1ScFoSgrVLRTicVFaM233UtlRNtSRMsfER9S6RUO3x5I3N2QpbjJqUQGfribp14qpjxEyMoTxkMrjqPovQ/132","love_wall_list":[{"love_wall_id":"76","user_id":"244","user_number":"66752257","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2020/05/09/c6514d6bf5.jpg","user_nickname":"双鸭山的阿韦","love_wall_content":"y\u2006r\u2006z\u2006r\u2006y\u2006s\u2006"}]}
     * r : 20.6139087677ms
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
         * room_id : public001
         * top_msg_coin : 1000
         * top_msg : {"user_id":"0","user_number":"","user_nickname":"","user_rich_level":"","user_charm_level":"","user_avatar":"","user_avatar_frame":"","user_frame_source":"","msg_content":"","duration":0,"user_nobility_source":""}
         * technician_show_avatar : http://thirdwx.qlogo.cn/mmopen/vi_32/XN5JWV1ScFoSgrVLRTicVFaM233UtlRNtSRMsfER9S6RUO3x5I3N2QpbjJqUQGfribp14qpjxEyMoTxkMrjqPovQ/132,http://thirdwx.qlogo.cn*   /mmopen/vi_32/XN5JWV1ScFoSgrVLRTicVFaM233UtlRNtSRMsfER9S6RUO3x5I3N2QpbjJqUQGfribp14qpjxEyMoTxkMrjqPovQ/132
         * love_wall_list : [{"love_wall_id":"76","user_id":"244","user_number":"66752257","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2020/05/09/c6514d6bf5.jpg","user_nickname":"双鸭山的阿韦","love_wall_content":"y\u2006r\u2006z\u2006r\u2006y\u2006s\u2006"}]
         */

        private String room_id;
        private String technician_room_id;
        private int top_msg_coin;
        private HnPublicChatTopModel.DBean.TopMsgBean top_msg;
        private String technician_show_avatar;
        private String music_game_show_avatar;
        private List<LoveWallListBean> love_wall_list;

        public String getMusic_game_show_avatar() {
            return music_game_show_avatar;
        }

        public void setMusic_game_show_avatar(String music_game_show_avatar) {
            this.music_game_show_avatar = music_game_show_avatar;
        }

        public String getTechnician_room_id() {
            return technician_room_id;
        }

        public void setTechnician_room_id(String technician_room_id) {
            this.technician_room_id = technician_room_id;
        }

        public String getRoom_id() {
            return room_id;
        }

        public void setRoom_id(String room_id) {
            this.room_id = room_id;
        }

        public int getTop_msg_coin() {
            return top_msg_coin;
        }

        public void setTop_msg_coin(int top_msg_coin) {
            this.top_msg_coin = top_msg_coin;
        }

        public HnPublicChatTopModel.DBean.TopMsgBean getTop_msg() {
            return top_msg;
        }

        public void setTop_msg(HnPublicChatTopModel.DBean.TopMsgBean top_msg) {
            this.top_msg = top_msg;
        }

        public String getTechnician_show_avatar() {
            return technician_show_avatar;
        }

        public void setTechnician_show_avatar(String technician_show_avatar) {
            this.technician_show_avatar = technician_show_avatar;
        }

        public List<LoveWallListBean> getLove_wall_list() {
            return love_wall_list;
        }

        public void setLove_wall_list(List<LoveWallListBean> love_wall_list) {
            this.love_wall_list = love_wall_list;
        }


        public static class LoveWallListBean {
            /**
             * love_wall_id : 76
             * user_id : 244
             * user_number : 66752257
             * user_avatar : https://tiantong-1259630769.image.myqcloud.com/image/2020/05/09/c6514d6bf5.jpg
             * user_nickname : 双鸭山的阿韦
             * love_wall_content : y r z r y s 
             */

            private String love_wall_id;
            private String user_id;
            private String user_number;
            private String user_avatar;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String love_wall_content;

            public String getLove_wall_id() {
                return love_wall_id;
            }

            public void setLove_wall_id(String love_wall_id) {
                this.love_wall_id = love_wall_id;
            }

            public String getUser_id() {
                return user_id;
            }

            public void setUser_id(String user_id) {
                this.user_id = user_id;
            }

            public String getUser_number() {
                return user_number;
            }

            public void setUser_number(String user_number) {
                this.user_number = user_number;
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
            public  String getUserNameMaxLength() {
                if (!TextUtils.isEmpty(user_nickname)) {
                    if (user_nickname.length() > 5) {
                        return user_nickname.substring(0, 5) + "...";
                    }
                    return user_nickname;
                } else {
                    return "";
                }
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

            public String getLove_wall_content() {
                return love_wall_content;
            }

            public void setLove_wall_content(String love_wall_content) {
                this.love_wall_content = love_wall_content;
            }
        }
    }
}
