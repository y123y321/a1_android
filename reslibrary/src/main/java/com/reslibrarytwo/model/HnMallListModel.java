package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnUserBubbleGifListBean;
import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import java.io.Serializable;
import java.util.List;

/**
 */

public class HnMallListModel extends BaseResponseModel {
        //'coin','score'
    public static final String BuyTypeCoin="coin";
    public static final String BuyTypeScore="score";
    public static final String BuyTypeActivity="activity";

    /**
     * d : {"list":[{"ornament_id":"1","ornament_name":"锦鲤","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/static/avatar_frame/avatar_frame20191021155251.png","ornament_source":"https://tiantong-1259630769.image.myqcloud.com/static/avatar_frame/avatar_frame20191021155251.png","ornament_effective_day":"7","ornament_sale_coin":"10000"},{"ornament_id":"2","ornament_name":"国庆","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/static/avatar_frame/avatar_frame20191021155259.png","ornament_source":"https://tiantong-1259630769.image.myqcloud.com/static/avatar_frame/avatar_frame20191021155259.png","ornament_effective_day":"-1","ornament_sale_coin":"100000"},{"ornament_id":"3","ornament_name":"虹","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/static/avatar_frame/avatar_frame20191021155327.png","ornament_source":"https://tiantong-1259630769.image.myqcloud.com/static/avatar_frame/avatar_frame20191021155327.png","ornament_effective_day":"30","ornament_sale_coin":"29999"}]}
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
        private HnMyDressUpModel.DBean.UserAvatarFrameBean user_avatar_frame;
        private HnMyDressUpModel.DBean.UserAvatarFrameBean user_mount;
        private HnMyDressUpModel.DBean.UserAvatarFrameBean user_bubble;
        private HnMyDressUpModel.DBean.UserAvatarFrameBean user_sound_wave;
        private HnMyDressUpModel.DBean.UserAvatarFrameBean user_entrance_effects;
        private HnMyDressUpModel.DBean.UserAvatarFrameBean user_title_id;
        private HnMyDressUpModel.DBean.UserAvatarFrameBean user_profile_effects;
        private HnMyDressUpModel.DBean.UserAvatarFrameBean user_host_seat;
        private UserColorfulNicknameBean user_colorful_nickname;

        public UserColorfulNicknameBean getUser_colorful_nickname() {
            return user_colorful_nickname;
        }

        public void setUser_colorful_nickname(UserColorfulNicknameBean user_colorful_nickname) {
            this.user_colorful_nickname = user_colorful_nickname;
        }

        /** ownerList 返回的彩色昵称是装扮对象，实际配置位于 user_ornament_attributes。 */
        public static class UserColorfulNicknameBean {
            private String ornament_id;
            private String user_ornament_id;
            private String ornament_name;
            private String ornament_static_img;
            private String ornament_source;
            private HnColorfulNicknameBean ornament_attributes;
            private HnColorfulNicknameBean user_ornament_attributes;
            private String show_time;

            public String getUser_ornament_id() {
                return user_ornament_id;
            }

            public void setUser_ornament_id(String user_ornament_id) {
                this.user_ornament_id = user_ornament_id;
            }

            public String getOrnament_id() {
                return ornament_id;
            }

            public void setOrnament_id(String ornament_id) {
                this.ornament_id = ornament_id;
            }

            public HnColorfulNicknameBean getOrnament_attributes() {
                return ornament_attributes;
            }

            public void setOrnament_attributes(HnColorfulNicknameBean ornament_attributes) {
                this.ornament_attributes = ornament_attributes;
            }

            public HnColorfulNicknameBean getUser_ornament_attributes() {
                return user_ornament_attributes;
            }

            public void setUser_ornament_attributes(HnColorfulNicknameBean user_ornament_attributes) {
                this.user_ornament_attributes = user_ornament_attributes;
            }

            public HnColorfulNicknameBean getColorfulAttributes() {
                if (hasColorfulAttributes(user_ornament_attributes)) {
                    return user_ornament_attributes;
                }
                return hasColorfulAttributes(ornament_attributes) ? ornament_attributes : null;
            }

            private boolean hasColorfulAttributes(HnColorfulNicknameBean attributes) {
                return attributes != null
                        && ((attributes.getType() != null && attributes.getType().trim().length() > 0)
                        || (attributes.getDirection() != null && attributes.getDirection().trim().length() > 0)
                        || (attributes.getColor() != null && !attributes.getColor().isEmpty()));
            }
        }

        public HnMyDressUpModel.DBean.UserAvatarFrameBean getUser_host_seat() {
            return user_host_seat;
        }

        public void setUser_host_seat(HnMyDressUpModel.DBean.UserAvatarFrameBean user_host_seat) {
            this.user_host_seat = user_host_seat;
        }

        public HnMyDressUpModel.DBean.UserAvatarFrameBean getUser_profile_effects() {
            return user_profile_effects;
        }

        public void setUser_profile_effects(HnMyDressUpModel.DBean.UserAvatarFrameBean user_profile_effects) {
            this.user_profile_effects = user_profile_effects;
        }

        public HnMyDressUpModel.DBean.UserAvatarFrameBean getUser_title_id() {
            return user_title_id;
        }

        public void setUser_title_id(HnMyDressUpModel.DBean.UserAvatarFrameBean user_title_id) {
            this.user_title_id = user_title_id;
        }

        public HnMyDressUpModel.DBean.UserAvatarFrameBean getUser_sound_wave() {
            return user_sound_wave;
        }

        public void setUser_sound_wave(HnMyDressUpModel.DBean.UserAvatarFrameBean user_sound_wave) {
            this.user_sound_wave = user_sound_wave;
        }

        public HnMyDressUpModel.DBean.UserAvatarFrameBean getUser_entrance_effects() {
            return user_entrance_effects;
        }

        public void setUser_entrance_effects(HnMyDressUpModel.DBean.UserAvatarFrameBean user_entrance_effects) {
            this.user_entrance_effects = user_entrance_effects;
        }

        public HnMyDressUpModel.DBean.UserAvatarFrameBean getUser_avatar_frame() {
            return user_avatar_frame;
        }

        public void setUser_avatar_frame(HnMyDressUpModel.DBean.UserAvatarFrameBean user_avatar_frame) {
            this.user_avatar_frame = user_avatar_frame;
        }

        public HnMyDressUpModel.DBean.UserAvatarFrameBean getUser_mount() {
            return user_mount;
        }

        public void setUser_mount(HnMyDressUpModel.DBean.UserAvatarFrameBean user_mount) {
            this.user_mount = user_mount;
        }

        public HnMyDressUpModel.DBean.UserAvatarFrameBean getUser_bubble() {
            return user_bubble;
        }

        public void setUser_bubble(HnMyDressUpModel.DBean.UserAvatarFrameBean user_bubble) {
            this.user_bubble = user_bubble;
        }

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean implements Serializable {
            /**
             * ornament_id : 1
             * ornament_name : 锦鲤
             * ornament_static_img : https://tiantong-1259630769.image.myqcloud.com/static/avatar_frame/avatar_frame20191021155251.png
             * ornament_source : https://tiantong-1259630769.image.myqcloud.com/static/avatar_frame/avatar_frame20191021155251.png
             * ornament_effective_day : 7
             * ornament_sale_coin : 10000
             */
            private String ornament_subtitle;
            private String ornament_id;
            private String user_ornament_id;
            private String ornament_name;
            private String ornament_static_img;
            private String ornament_source;
            private String ornament_svga_source;
            private String ornament_effective_day;
            private String ornament_sale_coin;
            private String ornament_sale_flg;//是否在售
            private String user_ornament_get_category;//获得方式允许值: 'buy(购买)', 'give(赠送)', 'admin(后台发放)'
            private String show_time;//剩余时间显示
            private String expire_flg="N";
            private String ornament_sale_score;
            private String ornament_buy_category;
            private String activity_target_info;
            private String ornament_9patch;
            private String ornament_category;
            private HnColorfulNicknameBean ornament_attributes;
            private UserOrnamentAttributesBean user_ornament_attributes;
            private HnUserBubbleGifListBean bobble_gif_list;

            private String buy_category;
            private String ornament_get_desc;

            public String getOrnament_svga_source() {
                return ornament_svga_source;
            }

            public void setOrnament_svga_source(String ornament_svga_source) {
                this.ornament_svga_source = ornament_svga_source;
            }

            public String getOrnament_category() {
                return ornament_category;
            }

            public void setOrnament_category(String ornament_category) {
                this.ornament_category = ornament_category;
            }

            public HnColorfulNicknameBean getOrnament_attributes() {
                return ornament_attributes;
            }

            public void setOrnament_attributes(HnColorfulNicknameBean ornament_attributes) {
                this.ornament_attributes = ornament_attributes;
            }

            public UserOrnamentAttributesBean getUser_ornament_attributes() {
                return user_ornament_attributes;
            }

            public void setUser_ornament_attributes(UserOrnamentAttributesBean user_ornament_attributes) {
                this.user_ornament_attributes = user_ornament_attributes;
            }

            public String getOrnament_get_desc() {
                return ornament_get_desc;
            }

            public void setOrnament_get_desc(String ornament_get_desc) {
                this.ornament_get_desc = ornament_get_desc;
            }

            public String getBuy_category() {
                return buy_category;
            }

            public void setBuy_category(String buy_category) {
                this.buy_category = buy_category;
            }

            public String getActivity_target_info() {
                return activity_target_info;
            }

            public void setActivity_target_info(String activity_target_info) {
                this.activity_target_info = activity_target_info;
            }

            public String getOrnament_subtitle() {
                return ornament_subtitle;
            }

            public void setOrnament_subtitle(String ornament_subtitle) {
                this.ornament_subtitle = ornament_subtitle;
            }

            public String getOrnament_buy_category() {
                return ornament_buy_category;
            }

            public void setOrnament_buy_category(String ornament_buy_category) {
                this.ornament_buy_category = ornament_buy_category;
            }

            public String getOrnament_sale_score() {
                return ornament_sale_score;
            }

            public void setOrnament_sale_score(String ornament_sale_score) {
                this.ornament_sale_score = ornament_sale_score;
            }

            public String getExpire_flg() {
                return expire_flg;
            }

            public void setExpire_flg(String expire_flg) {
                this.expire_flg = expire_flg;
            }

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

            public String getOrnament_sale_flg() {
                return ornament_sale_flg;
            }

            public void setOrnament_sale_flg(String ornament_sale_flg) {
                this.ornament_sale_flg = ornament_sale_flg;
            }

            public String getUser_ornament_get_category() {
                return user_ornament_get_category;
            }

            public void setUser_ornament_get_category(String user_ornament_get_category) {
                this.user_ornament_get_category = user_ornament_get_category;
            }

            public String getShow_time() {
                return show_time;
            }

            public void setShow_time(String show_time) {
                this.show_time = show_time;
            }

            public String getOrnament_id() {
                return ornament_id;
            }

            public void setOrnament_id(String ornament_id) {
                this.ornament_id = ornament_id;
            }

            public String getUser_ornament_id() {
                return user_ornament_id;
            }

            public void setUser_ornament_id(String user_ornament_id) {
                this.user_ornament_id = user_ornament_id;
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

            public String getOrnament_effective_day() {
                return ornament_effective_day;
            }

            public void setOrnament_effective_day(String ornament_effective_day) {
                this.ornament_effective_day = ornament_effective_day;
            }

            public String getOrnament_sale_coin() {
                return ornament_sale_coin;
            }

            public void setOrnament_sale_coin(String ornament_sale_coin) {
                this.ornament_sale_coin = ornament_sale_coin;
            }

            public static class UserOrnamentAttributesBean implements Serializable {
                private String amount;

                public String getAmount() {
                    return amount;
                }

                public void setAmount(String amount) {
                    this.amount = amount;
                }
            }
        }


    }
}
