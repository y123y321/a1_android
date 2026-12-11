package com.reslibrarytwo.model;

import java.util.List;

/**
 * 类描述：配置信息
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnConfigModel extends BaseResponseModel {


    /**
     * d : {"coin_name":"金币","dot_name":"","user_change_nickname_interval_day":"7","rich_level_config":[{"level":"1","color_r":115,"color_g":174,"color_b":252},{"level":"60","color_r":20,"color_g":31,"color_b":255}],"charm_level_config":[{"level":"1","color_r":115,"color_g":174,"color_b":252},{"level":"60","color_r":20,"color_g":31,"color_b":255}]}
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
         * coin_name : 金币
         * dot_name :
         * user_change_nickname_interval_day : 7
         * rich_level_config : [{"level":"1","color_r":115,"color_g":174,"color_b":252},{"level":"60","color_r":20,"color_g":31,"color_b":255}]
         * charm_level_config : [{"level":"1","color_r":115,"color_g":174,"color_b":252},{"level":"60","color_r":20,"color_g":31,"color_b":255}]
         */

        private String app_name;
        private String coin_name;
        private String dot_name;
        private String customer_service_url;
        private String technician_coin_name;
        private String invite_view_show_flg;//Y 为显示 N 为隐藏
//        private String alipay_model;//支付宝支付模式允许值: 'APP(原生)', 'MWEB(H5支付)'
//        private String wechat_model;//微信支付模式允许值: 'APP(原生)', 'MWEB(H5支付)'
        private String withdraw_min_money = "100";//提现最小单位
        private String service_wechat;
        private String user_change_nickname_interval_day;
        private String search_key_words;
        private List<LevelConfigBean> rich_level_config;
        private List<LevelConfigBean> charm_level_config;
        private VersionBean version;
        private List<String> forbid_duration;

        private String fans_group_privilege_level;//粉丝团等级配置

        private String show_live_stream;//直播房开关

        private String examine_flg;
        private String show_activity_tab;
        private int redpacket_rate;
        private int private_redpacket_rate;
        private String mall_treasure_open;
        private String can_show_public_super  ;


        public String getApp_name() {
            return app_name;
        }

        public String getShow_live_stream() {
            return show_live_stream;
        }

        public void setShow_live_stream(String show_live_stream) {
            this.show_live_stream = show_live_stream;
        }

        public String getShow_activity_tab() {
            return show_activity_tab;
        }

        public void setShow_activity_tab(String show_activity_tab) {
            this.show_activity_tab = show_activity_tab;
        }

        public String getCustomer_service_url() {
            return customer_service_url;
        }

        public void setCustomer_service_url(String customer_service_url) {
            this.customer_service_url = customer_service_url;
        }

        public int getPrivate_redpacket_rate() {
            return private_redpacket_rate;
        }

        public void setPrivate_redpacket_rate(int private_redpacket_rate) {
            this.private_redpacket_rate = private_redpacket_rate;
        }

        public String getCan_show_public_super() {
            return can_show_public_super;
        }

        public void setCan_show_public_super(String can_show_public_super) {
            this.can_show_public_super = can_show_public_super;
        }

        public String getMall_treasure_open() {
            return mall_treasure_open;
        }

        public void setMall_treasure_open(String mall_treasure_open) {
            this.mall_treasure_open = mall_treasure_open;
        }

        public int getRedpacket_rate() {
            return redpacket_rate;
        }

        public void setRedpacket_rate(int redpacket_rate) {
            this.redpacket_rate = redpacket_rate;
        }

        public String getExamine_flg() {
            return examine_flg;
        }

        public void setExamine_flg(String examine_flg) {
            this.examine_flg = examine_flg;
        }
        public String getFans_group_privilege_level() {
            return fans_group_privilege_level;
        }

        public void setFans_group_privilege_level(String fans_group_privilege_level) {
            this.fans_group_privilege_level = fans_group_privilege_level;
        }

        public List<String> getForbid_duration() {
            return forbid_duration;
        }

        public void setForbid_duration(List<String> forbid_duration) {
            this.forbid_duration = forbid_duration;
        }

        public String getSearch_key_words() {
            return search_key_words;
        }

        public void setSearch_key_words(String search_key_words) {
            this.search_key_words = search_key_words;
        }

        public String getTechnician_coin_name() {
            return technician_coin_name;
        }

        public void setTechnician_coin_name(String technician_coin_name) {
            this.technician_coin_name = technician_coin_name;
        }

        public String getService_wechat() {
            return service_wechat;
        }

        public void setService_wechat(String service_wechat) {
            this.service_wechat = service_wechat;
        }

        public String getInvite_view_show_flg() {
            return invite_view_show_flg;
        }

        public void setInvite_view_show_flg(String invite_view_show_flg) {
            this.invite_view_show_flg = invite_view_show_flg;
        }

        public VersionBean getVersion() {
            return version;
        }

        public void setVersion(VersionBean version) {
            this.version = version;
        }

//        public String getAlipay_model() {
//            return alipay_model;
//        }
//
//        public void setAlipay_model(String alipay_model) {
//            this.alipay_model = alipay_model;
//        }
//
//        public String getWechat_model() {
//            return wechat_model;
//        }
//
//        public void setWechat_model(String wechat_model) {
//            this.wechat_model = wechat_model;
//        }

        public String getWithdraw_min_money() {
            return withdraw_min_money;
        }

        public void setWithdraw_min_money(String withdraw_min_money) {
            this.withdraw_min_money = withdraw_min_money;
        }

        public String getCoin_name() {
            return coin_name;
        }

        public void setCoin_name(String coin_name) {
            this.coin_name = coin_name;
        }

        public String getDot_name() {
            return dot_name;
        }

        public void setDot_name(String dot_name) {
            this.dot_name = dot_name;
        }

        public String getUser_change_nickname_interval_day() {
            return user_change_nickname_interval_day;
        }

        public void setUser_change_nickname_interval_day(String user_change_nickname_interval_day) {
            this.user_change_nickname_interval_day = user_change_nickname_interval_day;
        }

        public List<LevelConfigBean> getRich_level_config() {
            return rich_level_config;
        }

        public void setRich_level_config(List<LevelConfigBean> rich_level_config) {
            this.rich_level_config = rich_level_config;
        }

        public List<LevelConfigBean> getCharm_level_config() {
            return charm_level_config;
        }

        public void setCharm_level_config(List<LevelConfigBean> charm_level_config) {
            this.charm_level_config = charm_level_config;
        }

        public static class LevelConfigBean {
            /**
             * level : 1
             * color_r : 115
             * color_g : 174
             * color_b : 252
             */

            private String level;
            private String exp;
            private int imageRes;

            public int getImageRes() {
                return imageRes;
            }

            public void setImageRes(int imageRes) {
                this.imageRes = imageRes;
            }

            public String getExp() {
                return exp;
            }

            public void setExp(String exp) {
                this.exp = exp;
            }

            public String getLevel() {
                return level;
            }

            public void setLevel(String level) {
                this.level = level;
            }


        }

        public static class VersionBean {
            private String app_version_name;
            private int app_version_code;
            private String app_version_content;
            private String app_version_is_force;
            private String app_version_download_url;
            private String app_version_create_time;

            public String getApp_version_name() {
                return app_version_name;
            }

            public void setApp_version_name(String app_version_name) {
                this.app_version_name = app_version_name;
            }

            public int getApp_version_code() {
                return app_version_code;
            }

            public void setApp_version_code(int app_version_code) {
                this.app_version_code = app_version_code;
            }

            public String getApp_version_content() {
                return app_version_content;
            }

            public void setApp_version_content(String app_version_content) {
                this.app_version_content = app_version_content;
            }

            public String getApp_version_is_force() {
                return app_version_is_force;
            }

            public void setApp_version_is_force(String app_version_is_force) {
                this.app_version_is_force = app_version_is_force;
            }

            public String getApp_version_download_url() {
                return app_version_download_url;
            }

            public void setApp_version_download_url(String app_version_download_url) {
                this.app_version_download_url = app_version_download_url;
            }

            public String getApp_version_create_time() {
                return app_version_create_time;
            }

            public void setApp_version_create_time(String app_version_create_time) {
                this.app_version_create_time = app_version_create_time;
            }
        }


    }
}
