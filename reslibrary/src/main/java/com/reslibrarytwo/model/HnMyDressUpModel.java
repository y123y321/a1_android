package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnUserBubbleGifListBean;
import com.reslibrarytwo.bean.HnColorfulNicknameBean;

/**
 */

public class HnMyDressUpModel extends BaseResponseModel {

    /**
     * d : {"user_avatar_frame":{"ornament_id":"2","ornament_name":"国庆","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/static/avatar_frame/avatar_frame20191021155259.png","ornament_source":"https://tiantong-1259630769.image.myqcloud.com/static/avatar_frame/avatar_frame20191021155259.png","show_time":"永久"},"user_mount":{"ornament_id":"5","ornament_name":"龙","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/static/mount/dragon_20191021161401.png","ornament_source":"https://tiantong-1259630769.file.myqcloud.com/static/mount/dragon.svga","show_time":"6天"},"user_bubble":{"ornament_id":"9","ornament_name":"bb2","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/static/bubble/bb3.png","ornament_source":"https://tiantong-1259630769.image.myqcloud.com/static/bubble/bb3.png","show_time":"永久"}}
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
         * user_avatar_frame : {"ornament_id":"2","ornament_name":"国庆","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/static/avatar_frame/avatar_frame20191021155259.png","ornament_source":"https://tiantong-1259630769.image.myqcloud.com/static/avatar_frame/avatar_frame20191021155259.png","show_time":"永久"}
         * user_mount : {"ornament_id":"5","ornament_name":"龙","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/static/mount/dragon_20191021161401.png","ornament_source":"https://tiantong-1259630769.file.myqcloud.com/static/mount/dragon.svga","show_time":"6天"}
         * user_bubble : {"ornament_id":"9","ornament_name":"bb2","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/static/bubble/bb3.png","ornament_source":"https://tiantong-1259630769.image.myqcloud.com/static/bubble/bb3.png","show_time":"永久"}
         */

        private UserAvatarFrameBean user_avatar_frame;
        private UserAvatarFrameBean user_mount;
        private UserAvatarFrameBean user_bubble;
        private UserAvatarFrameBean user_sound_wave;
        private UserAvatarFrameBean user_title_id;
        private UserAvatarFrameBean user_entrance_effects;
        private UserAvatarFrameBean user_profile_effects;
        private HnColorfulNicknameBean user_colorful_nickname;
        /**
         * user_host_seat : {"ornament_id":"587","ornament_name":"炫彩琉晶（红）","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20200117/1579234870912871.jpg","ornament_source":"https://tiantong-1259630769.image.myqcloud.com/image/20200117/1579234878520603.png","ornament_expire_time":"1631674800","show_time":"5天"}
         */

        private UserAvatarFrameBean user_host_seat;

        public UserAvatarFrameBean getUser_profile_effects() {
            return user_profile_effects;
        }

        public void setUser_profile_effects(UserAvatarFrameBean user_profile_effects) {
            this.user_profile_effects = user_profile_effects;
        }

        public UserAvatarFrameBean getUser_title_id() {
            return user_title_id;
        }

        public void setUser_title_id(UserAvatarFrameBean user_title_id) {
            this.user_title_id = user_title_id;
        }

        public UserAvatarFrameBean getUser_sound_wave() {
            return user_sound_wave;
        }

        public void setUser_sound_wave(UserAvatarFrameBean user_sound_wave) {
            this.user_sound_wave = user_sound_wave;
        }

        public UserAvatarFrameBean getUser_entrance_effects() {
            return user_entrance_effects;
        }

        public void setUser_entrance_effects(UserAvatarFrameBean user_entrance_effects) {
            this.user_entrance_effects = user_entrance_effects;
        }

        public UserAvatarFrameBean getUser_avatar_frame() {
            return user_avatar_frame;
        }

        public void setUser_avatar_frame(UserAvatarFrameBean user_avatar_frame) {
            this.user_avatar_frame = user_avatar_frame;
        }

        public UserAvatarFrameBean getUser_mount() {
            return user_mount;
        }

        public void setUser_mount(UserAvatarFrameBean user_mount) {
            this.user_mount = user_mount;
        }

        public UserAvatarFrameBean getUser_bubble() {
            return user_bubble;
        }

        public void setUser_bubble(UserAvatarFrameBean user_bubble) {
            this.user_bubble = user_bubble;
        }

        public UserAvatarFrameBean getUser_host_seat() {
            return user_host_seat;
        }

        public void setUser_host_seat(UserAvatarFrameBean user_host_seat) {
            this.user_host_seat = user_host_seat;
        }

        public HnColorfulNicknameBean getUser_colorful_nickname() {
            return user_colorful_nickname;
        }

        public void setUser_colorful_nickname(HnColorfulNicknameBean user_colorful_nickname) {
            this.user_colorful_nickname = user_colorful_nickname;
        }

        public static class UserAvatarFrameBean {
            /**
             * ornament_id : 2
             * ornament_name : 国庆
             * ornament_static_img : https://tiantong-1259630769.image.myqcloud.com/static/avatar_frame/avatar_frame20191021155259.png
             * ornament_source : https://tiantong-1259630769.image.myqcloud.com/static/avatar_frame/avatar_frame20191021155259.png
             * show_time : 永久
             */

            private String ornament_id;
            private String ornament_name;
            private String ornament_static_img;
            private String ornament_source;
            private String show_time;
            private String ornament_expire_time;

            private String ornament_9patch;
            private HnUserBubbleGifListBean bobble_gif_list;

            public String getOrnament_9patch() {
                return ornament_9patch;
            }

            public void setOrnament_9patch(String ornament_9patch) {
                this.ornament_9patch = ornament_9patch;
            }

            public HnUserBubbleGifListBean getBobble_gif_list() {
                return bobble_gif_list;
            }

            public void setBobble_gif_list(HnUserBubbleGifListBean bobble_gif_list) {
                this.bobble_gif_list = bobble_gif_list;
            }

            public String getOrnament_expire_time() {
                return ornament_expire_time;
            }

            public void setOrnament_expire_time(String ornament_expire_time) {
                this.ornament_expire_time = ornament_expire_time;
            }

            public String getOrnament_id() {
                return ornament_id;
            }

            public void setOrnament_id(String ornament_id) {
                this.ornament_id = ornament_id;
            }

            public String getOrnament_name() {
                return ornament_name;
            }

            public void setOrnament_name(String ornament_name) {
                this.ornament_name = ornament_name;
            }

            public String getOrnament_static_img() {
                return ornament_static_img;
            }

            public void setOrnament_static_img(String ornament_static_img) {
                this.ornament_static_img = ornament_static_img;
            }

            public String getOrnament_source() {
                return ornament_source;
            }

            public void setOrnament_source(String ornament_source) {
                this.ornament_source = ornament_source;
            }

            public String getShow_time() {
                return show_time;
            }

            public void setShow_time(String show_time) {
                this.show_time = show_time;
            }
        }




    }
}
