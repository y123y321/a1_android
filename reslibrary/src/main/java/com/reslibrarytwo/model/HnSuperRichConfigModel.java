package com.reslibrarytwo.model;

public class HnSuperRichConfigModel extends BaseResponseModel {


    /**
     * d : {"bubble_info":{"user_bubble_source":"https://tiantong-1259630769.image.myqcloud.com/image/20210926/1632641044958909.jpg","user_bubble_9patch":"https://tiantong-1259630769.image.myqcloud.com/image/20210926/1632640108305224.png","user_bubble_gif_list":{"left_top":"","right_top":"","left_bottom":"https://tiantong-1259630769.image.myqcloud.com/image/20210926/1632640771929248.gif","right_bottom":"","left_bottom_2":"https://tiantong-1259630769.image.myqcloud.com/image/20210926/1632640773858637.gif","right_bottom_2":"https://tiantong-1259630769.image.myqcloud.com/image/20210926/1632638105143467.png"}},"profile_svga":"https://tiantong-1259630769.image.myqcloud.com/image/20211222/1640159978480608.png","online_svga":"https://tiantong-1259630769.image.myqcloud.com/image/20211222/1640159978480608.png"}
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
         * bubble_info : {"user_bubble_source":"https://tiantong-1259630769.image.myqcloud.com/image/20210926/1632641044958909.jpg","user_bubble_9patch":"https://tiantong-1259630769.image.myqcloud.com/image/20210926/1632640108305224.png","user_bubble_gif_list":{"left_top":"","right_top":"","left_bottom":"https://tiantong-1259630769.image.myqcloud.com/image/20210926/1632640771929248.gif","right_bottom":"","left_bottom_2":"https://tiantong-1259630769.image.myqcloud.com/image/20210926/1632640773858637.gif","right_bottom_2":"https://tiantong-1259630769.image.myqcloud.com/image/20210926/1632638105143467.png"}}
         * profile_svga : https://tiantong-1259630769.image.myqcloud.com/image/20211222/1640159978480608.png
         * online_svga : https://tiantong-1259630769.image.myqcloud.com/image/20211222/1640159978480608.png
         */

        private BubbleInfoBean bubble_info;
        private String profile_svga;
        private String online_svga;
        private String h5_url;
        private String opinion_collection_url;
        private String anchor_center_url;
        //自己是否是超豪  标识：Y或N
        private String is_last_month_super_user;
        //（装饰资源网络地址前缀）
        private String ornament_source_prefix;

        public String getOrnament_source_prefix() {
            return ornament_source_prefix;
        }

        public void setOrnament_source_prefix(String ornament_source_prefix) {
            this.ornament_source_prefix = ornament_source_prefix;
        }

        public String getIs_last_month_super_user() {
            return is_last_month_super_user;
        }
        public void setIs_last_month_super_user(String is_last_month_super_user) {
            this.is_last_month_super_user = is_last_month_super_user;
        }
        public String getAnchor_center_url() {
            return anchor_center_url;
        }
        public void setAnchor_center_url(String anchor_center_url) {
            this.anchor_center_url = anchor_center_url;
        }

        public String getOpinion_collection_url() {
            return opinion_collection_url;
        }

        public void setOpinion_collection_url(String opinion_collection_url) {
            this.opinion_collection_url = opinion_collection_url;
        }

        public String getH5_url() {
            return h5_url;
        }

        public void setH5_url(String h5_url) {
            this.h5_url = h5_url;
        }

        public BubbleInfoBean getBubble_info() {
            return bubble_info;
        }

        public void setBubble_info(BubbleInfoBean bubble_info) {
            this.bubble_info = bubble_info;
        }

        public String getProfile_svga() {
            return profile_svga;
        }

        public void setProfile_svga(String profile_svga) {
            this.profile_svga = profile_svga;
        }

        public String getOnline_svga() {
            return online_svga;
        }

        public void setOnline_svga(String online_svga) {
            this.online_svga = online_svga;
        }

        public static class BubbleInfoBean {
            /**
             * user_bubble_source : https://tiantong-1259630769.image.myqcloud.com/image/20210926/1632641044958909.jpg
             * user_bubble_9patch : https://tiantong-1259630769.image.myqcloud.com/image/20210926/1632640108305224.png
             * user_bubble_gif_list : {"left_top":"","right_top":"","left_bottom":"https://tiantong-1259630769.image.myqcloud.com/image/20210926/1632640771929248.gif","right_bottom":"","left_bottom_2":"https://tiantong-1259630769.image.myqcloud.com/image/20210926/1632640773858637.gif","right_bottom_2":"https://tiantong-1259630769.image.myqcloud.com/image/20210926/1632638105143467.png"}
             */

            private String user_bubble_source;
            private String user_bubble_9patch;
            private UserBubbleGifListBean user_bubble_gif_list;

            public String getUser_bubble_source() {
                return user_bubble_source;
            }

            public void setUser_bubble_source(String user_bubble_source) {
                this.user_bubble_source = user_bubble_source;
            }

            public String getUser_bubble_9patch() {
                return user_bubble_9patch;
            }

            public void setUser_bubble_9patch(String user_bubble_9patch) {
                this.user_bubble_9patch = user_bubble_9patch;
            }

            public UserBubbleGifListBean getUser_bubble_gif_list() {
                return user_bubble_gif_list;
            }

            public void setUser_bubble_gif_list(UserBubbleGifListBean user_bubble_gif_list) {
                this.user_bubble_gif_list = user_bubble_gif_list;
            }

            public static class UserBubbleGifListBean {
                /**
                 * left_top :
                 * right_top :
                 * left_bottom : https://tiantong-1259630769.image.myqcloud.com/image/20210926/1632640771929248.gif
                 * right_bottom :
                 * left_bottom_2 : https://tiantong-1259630769.image.myqcloud.com/image/20210926/1632640773858637.gif
                 * right_bottom_2 : https://tiantong-1259630769.image.myqcloud.com/image/20210926/1632638105143467.png
                 */

                private String left_top;
                private String right_top;
                private String left_bottom;
                private String right_bottom;
                private String left_bottom_2;
                private String right_bottom_2;

                public String getLeft_top() {
                    return left_top;
                }

                public void setLeft_top(String left_top) {
                    this.left_top = left_top;
                }

                public String getRight_top() {
                    return right_top;
                }

                public void setRight_top(String right_top) {
                    this.right_top = right_top;
                }

                public String getLeft_bottom() {
                    return left_bottom;
                }

                public void setLeft_bottom(String left_bottom) {
                    this.left_bottom = left_bottom;
                }

                public String getRight_bottom() {
                    return right_bottom;
                }

                public void setRight_bottom(String right_bottom) {
                    this.right_bottom = right_bottom;
                }

                public String getLeft_bottom_2() {
                    return left_bottom_2;
                }

                public void setLeft_bottom_2(String left_bottom_2) {
                    this.left_bottom_2 = left_bottom_2;
                }

                public String getRight_bottom_2() {
                    return right_bottom_2;
                }

                public void setRight_bottom_2(String right_bottom_2) {
                    this.right_bottom_2 = right_bottom_2;
                }
            }
        }
    }
}
