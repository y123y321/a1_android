package com.reslibrarytwo.model;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;

import java.io.Serializable;
import java.util.List;

/**
 */

public class HnGiftListModel extends BaseResponseModel implements Serializable {


    /**
     * d : {"gift":[{"category_id":"1","category_name":"小礼物","items":[{"gift_id":"1","gift_name":"气球钻戒","gift_detail":"气球钻戒","gift_coin":"999","gift_logo":"https://lebolive-1255651273.image.myqcloud.com/image/20190529/1559114686570463.png","gift_source":"http://static.fireniao.com/upload/image/20171124/1511495819923586.gif"}]}],"time":"1561535812"}
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean implements Serializable {
        /**
         * gift : [{"category_id":"1","category_name":"小礼物","items":[{"gift_id":"1","gift_name":"气球钻戒","gift_detail":"气球钻戒","gift_coin":"999","gift_logo":"https://lebolive-1255651273.image.myqcloud.com/image/20190529/1559114686570463.png","gift_source":"http://static.fireniao.com/upload/image/20171124/1511495819923586.gif"}]}]
         * time : 1561535812
         */

        private String time;
        private String user_coin;
        private String user_score;
        private List<GiftBean> gift;

        public String getUser_score() {
            return user_score;
        }

        public void setUser_score(String user_score) {
            this.user_score = user_score;
        }

        public String getUser_coin() {
            return user_coin;
        }

        public void setUser_coin(String user_coin) {
            this.user_coin = user_coin;
        }

        public String getTime() {
            return time;
        }

        public void setTime(String time) {
            this.time = time;
        }

        public List<GiftBean> getGift() {
            return gift;
        }

        public void setGift(List<GiftBean> gift) {
            this.gift = gift;
        }

        public static class GiftBean implements Serializable {
            /**
             * category_id : 1
             * category_name : 小礼物
             * items : [{"gift_id":"1","gift_name":"气球钻戒","gift_detail":"气球钻戒","gift_coin":"999","gift_logo":"https://lebolive-1255651273.image.myqcloud.com/image/20190529/1559114686570463.png","gift_source":"http://static.fireniao.com/upload/image/20171124/1511495819923586.gif"}]
             */

            private String category_id;
            private String category_name;
            private List<ItemsBean> items;

            public String getCategory_id() {
                return category_id;
            }

            public void setCategory_id(String category_id) {
                this.category_id = category_id;
            }

            public String getCategory_name() {
                return category_name;
            }

            public void setCategory_name(String category_name) {
                this.category_name = category_name;
            }

            public List<ItemsBean> getItems() {
                return items;
            }

            public void setItems(List<ItemsBean> items) {
                this.items = items;
            }

            public static class ItemsBean implements Serializable {
                /**
                 * gift_id : 1
                 * gift_name : 气球钻戒
                 * gift_detail : 气球钻戒
                 * gift_coin : 999
                 * gift_logo : https://lebolive-1255651273.image.myqcloud.com/image/20190529/1559114686570463.png
                 * gift_source : http://static.fireniao.com/upload/image/20171124/1511495819923586.gif
                 */

                private String gift_id;
                private String gift_name;
                private String gift_detail;
                private String gift_coin = "0";
                private String gift_score;
                private String gift_logo;
                private String gift_source;
                private String gift_mp4_source;
                private String gift_buy_category;
                private String nobility_name;
                private String nobility_flg = "N";
                private String nobility_show_flg = "N";
                private String gift_draw_flg = "N";
                private String week_gift_flg = "N";
                private String gift_all_room_scroll_flg = "N";
                private String gift_activity_flg = "N";
                private String gift_love_wall_flg = "N";
                private String user_title_flg = "N";
                private String gift_love_wall_show_hour = "0";
                private String love_wall_show_time = "1天";
                private String goods_category;//允许值: 'gift(礼物）', 'red_envelope(红包)', 'treasure(宝箱)'
                private String title_show;//显示文案
                private String title_rule_url;//显示规则地址
                private String gift_continuous_flg;
                private String gift_magical_source;
                private String gift_magical_decr_heart_value_flg;
                private String gift_return_site_flg;//礼物返场标志
                private String title_gift_logo;
                private String gift_fans_group_level;//礼物粉丝团最低等级，0=不是粉团礼物
                private String blind_box_v2_flg;
                private String blind_box_v2_config_id;
                private String blind_box_v2_name;
                private String blind_box_v2_logo;
                private String blind_box_v2_open_url;
                private String blind_box_v2_rule_url;
                private String blind_box_v2_rule_image_url;
                private String blind_box_v2_draw_cost;
                private String blind_box_v2_sort;

                public String getBlind_box_v2_flg() {
                    return blind_box_v2_flg;
                }

                public void setBlind_box_v2_flg(String blind_box_v2_flg) {
                    this.blind_box_v2_flg = blind_box_v2_flg;
                }

                public String getBlind_box_v2_config_id() {
                    return blind_box_v2_config_id;
                }

                public void setBlind_box_v2_config_id(String blind_box_v2_config_id) {
                    this.blind_box_v2_config_id = blind_box_v2_config_id;
                }

                public String getBlind_box_v2_name() {
                    return blind_box_v2_name;
                }

                public void setBlind_box_v2_name(String blind_box_v2_name) {
                    this.blind_box_v2_name = blind_box_v2_name;
                }

                public String getBlind_box_v2_logo() {
                    return blind_box_v2_logo;
                }

                public void setBlind_box_v2_logo(String blind_box_v2_logo) {
                    this.blind_box_v2_logo = blind_box_v2_logo;
                }

                public String getBlind_box_v2_open_url() {
                    return blind_box_v2_open_url;
                }

                public String getBlind_box_v2_rule_url() { return blind_box_v2_rule_url; }
                public String getBlind_box_v2_rule_image_url() { return blind_box_v2_rule_image_url; }

                public void setBlind_box_v2_open_url(String blind_box_v2_open_url) {
                    this.blind_box_v2_open_url = blind_box_v2_open_url;
                }

                public String getBlind_box_v2_draw_cost() {
                    return blind_box_v2_draw_cost;
                }

                public void setBlind_box_v2_draw_cost(String blind_box_v2_draw_cost) {
                    this.blind_box_v2_draw_cost = blind_box_v2_draw_cost;
                }

                public String getBlind_box_v2_sort() {
                    return blind_box_v2_sort;
                }

                public void setBlind_box_v2_sort(String blind_box_v2_sort) {
                    this.blind_box_v2_sort = blind_box_v2_sort;
                }

                public String getGift_mp4_source() {
                    return gift_mp4_source;
                }

                public void setGift_mp4_source(String gift_mp4_source) {
                    this.gift_mp4_source = gift_mp4_source;
                }

                public String getGift_fans_group_level() {
                    return gift_fans_group_level;
                }

                public void setGift_fans_group_level(String gift_fans_group_level) {
                    this.gift_fans_group_level = gift_fans_group_level;
                }

                public String getTitle_gift_logo() {
                    return title_gift_logo;
                }

                public void setTitle_gift_logo(String title_gift_logo) {
                    this.title_gift_logo = title_gift_logo;
                }

                public String getGift_return_site_flg() {
                    return gift_return_site_flg;
                }

                public void setGift_return_site_flg(String gift_return_site_flg) {
                    this.gift_return_site_flg = gift_return_site_flg;
                }

                public String getGift_continuous_flg() {
                    return gift_continuous_flg;
                }

                public void setGift_continuous_flg(String gift_continuous_flg) {
                    this.gift_continuous_flg = gift_continuous_flg;
                }

                public String getGift_magical_source() {
                    return gift_magical_source;
                }

                public void setGift_magical_source(String gift_magical_source) {
                    this.gift_magical_source = gift_magical_source;
                }

                public String getGift_magical_decr_heart_value_flg() {
                    return gift_magical_decr_heart_value_flg;
                }

                public void setGift_magical_decr_heart_value_flg(String gift_magical_decr_heart_value_flg) {
                    this.gift_magical_decr_heart_value_flg = gift_magical_decr_heart_value_flg;
                }

                public String getUser_title_flg() {
                    return user_title_flg;
                }

                public void setUser_title_flg(String user_title_flg) {
                    this.user_title_flg = user_title_flg;
                }

                public String getGoods_category() {
                    return goods_category;
                }

                public void setGoods_category(String goods_category) {
                    this.goods_category = goods_category;
                }

                public String getTitle_show() {
                    return title_show;
                }

                public void setTitle_show(String title_show) {
                    this.title_show = title_show;
                }

                public String getTitle_rule_url() {
                    return title_rule_url;
                }

                public void setTitle_rule_url(String title_rule_url) {
                    this.title_rule_url = title_rule_url;
                }

                public String getGift_activity_flg() {
                    return gift_activity_flg;
                }

                public void setGift_activity_flg(String gift_activity_flg) {
                    this.gift_activity_flg = gift_activity_flg;
                }

                public String getGift_all_room_scroll_flg() {
                    return gift_all_room_scroll_flg;
                }

                public void setGift_all_room_scroll_flg(String gift_all_room_scroll_flg) {
                    this.gift_all_room_scroll_flg = gift_all_room_scroll_flg;
                }

                public String getWeek_gift_flg() {
                    return week_gift_flg;
                }

                public void setWeek_gift_flg(String week_gift_flg) {
                    this.week_gift_flg = week_gift_flg;
                }

                public String getLove_wall_show_time() {
                    return love_wall_show_time;
                }

                public void setLove_wall_show_time(String love_wall_show_time) {
                    this.love_wall_show_time = love_wall_show_time;
                }

                public String getGift_love_wall_flg() {
                    return gift_love_wall_flg;
                }

                public void setGift_love_wall_flg(String gift_love_wall_flg) {
                    this.gift_love_wall_flg = gift_love_wall_flg;
                }

                public String getGift_love_wall_show_hour() {
                    return gift_love_wall_show_hour;
                }

                public void setGift_love_wall_show_hour(String gift_love_wall_show_hour) {
                    this.gift_love_wall_show_hour = gift_love_wall_show_hour;
                }

                public String getGift_draw_flg() {
                    return gift_draw_flg;
                }

                public void setGift_draw_flg(String gift_draw_flg) {
                    this.gift_draw_flg = gift_draw_flg;
                }

                public String getNobility_name() {
                    return nobility_name;
                }

                public void setNobility_name(String nobility_name) {
                    this.nobility_name = nobility_name;
                }

                public String getNobility_flg() {
                    return nobility_flg;
                }

                public void setNobility_flg(String nobility_flg) {
                    this.nobility_flg = nobility_flg;
                }

                public String getNobility_show_flg() {
                    return nobility_show_flg;
                }

                public void setNobility_show_flg(String nobility_show_flg) {
                    this.nobility_show_flg = nobility_show_flg;
                }

                public String getGift_score() {
                    return gift_score;
                }

                public void setGift_score(String gift_score) {
                    this.gift_score = gift_score;
                }

                public String getGift_buy_category() {
                    return gift_buy_category;
                }

                public void setGift_buy_category(String gift_buy_category) {
                    this.gift_buy_category = gift_buy_category;
                }

                private boolean check = false;

                public boolean isCheck() {
                    return check;
                }

                public void setCheck(boolean check) {
                    this.check = check;
                }

                public String getGift_id() {
                    return gift_id;
                }

                public void setGift_id(String gift_id) {
                    this.gift_id = gift_id;
                }

                public String getGift_name() {
                    return gift_name;
                }

                public void setGift_name(String gift_name) {
                    this.gift_name = gift_name;
                }

                public String getGift_detail() {
                    return gift_detail;
                }

                public void setGift_detail(String gift_detail) {
                    this.gift_detail = gift_detail;
                }

                public String getGift_coin() {
                    return gift_coin;
                }

                public void setGift_coin(String gift_coin) {
                    this.gift_coin = gift_coin;
                }

                public String getGift_logo() {
                    return gift_logo;
                }

                public void setGift_logo(String gift_logo) {
                    this.gift_logo = gift_logo;
                }

                public String getGift_source() {
                    return gift_source;
                }

                public void setGift_source(String gift_source) {
                    this.gift_source = gift_source;
                }
            }
        }
    }
}
