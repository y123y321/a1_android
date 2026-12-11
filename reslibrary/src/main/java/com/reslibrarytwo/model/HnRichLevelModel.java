package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import java.util.List;

/**
 */

public class HnRichLevelModel extends BaseResponseModel {

    /**
     * d : {"user_id":"311","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/image/2018/12/07/1544150678158.png","user_level":"4","user_nickname":"11111","user_exp":568990,"this_level_exp":24000,"next_level_exp":18880,"high_level_user_online":"4","coin_to_exp":"10","icon_rule":[{"icon":"http://youbo-1252571077.coscd.myqcloud.com/gift/cheers.png","title":"与小姐姐视频通话","detail":"提升等级最快方式"},{"icon":"http://youbo-1252571077.coscd.myqcloud.com/gift/love_beauty.png","title":"赠送礼物","detail":"可获得更多经验值"},{"icon":"http://static.greenlive.1booker.com/upload/image/20171122/1511316322286418.png","title":"成为会员","detail":"会员期间享受经验值200%加速"},{"icon":"http://youbo-1252571077.coscd.myqcloud.com/gift/crystal_shoes.png","title":"日常签到","detail":"每天签到可获得经验值，还有金币奖励哦"}],"level_reward":[{"level_value":"5","reward_coin":"10","reward_flg":"Y"},{"level_value":"10","reward_coin":"20","reward_flg":"C"},{"level_value":"15","reward_coin":"30","reward_flg":"N"}],"rule_href":"https://mail.163.com"}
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
         * user_id : 311
         * user_avatar : https://lebolive-1255651273.image.myqcloud.com/image/2018/12/07/1544150678158.png
         * user_level : 4
         * user_nickname : 11111
         * user_exp : 568990
         * this_level_exp : 24000
         * next_level_exp : 18880
         * high_level_user_online : 4
         * coin_to_exp : 10
         * icon_rule : [{"icon":"http://youbo-1252571077.coscd.myqcloud.com/gift/cheers.png","title":"与小姐姐视频通话","detail":"提升等级最快方式"},{"icon":"http://youbo-1252571077.coscd.myqcloud.com/gift/love_beauty.png","title":"赠送礼物","detail":"可获得更多经验值"},{"icon":"http://static.greenlive.1booker.com/upload/image/20171122/1511316322286418.png","title":"成为会员","detail":"会员期间享受经验值200%加速"},{"icon":"http://youbo-1252571077.coscd.myqcloud.com/gift/crystal_shoes.png","title":"日常签到","detail":"每天签到可获得经验值，还有金币奖励哦"}]
         * level_reward : [{"level_value":"5","reward_coin":"10","reward_flg":"Y"},{"level_value":"10","reward_coin":"20","reward_flg":"C"},{"level_value":"15","reward_coin":"30","reward_flg":"N"}]
         * rule_href : https://mail.163.com
         */

        private String user_id;
        private String user_avatar;
        private String user_level;
        private String user_nickname;
        private HnColorfulNicknameBean user_colorful_nickname;
        private long user_exp;
        private long this_level_exp;
        private long next_level_exp;
        private String high_level_user_online;
        private String coin_to_exp;
        private String technician_coin_to_exp;
        private String dot_to_exp;
        private String score_to_exp;
        private String rule_href;
        private List<IconRuleBean> icon_rule;

        public String getTechnician_coin_to_exp() {
            return technician_coin_to_exp;
        }

        public void setTechnician_coin_to_exp(String technician_coin_to_exp) {
            this.technician_coin_to_exp = technician_coin_to_exp;
        }

        public String getDot_to_exp() {
            return dot_to_exp;
        }

        public String getScore_to_exp() {
            return score_to_exp;
        }

        public void setScore_to_exp(String score_to_exp) {
            this.score_to_exp = score_to_exp;
        }

        public void setDot_to_exp(String dot_to_exp) {
            this.dot_to_exp = dot_to_exp;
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

        public String getUser_level() {
            return user_level;
        }

        public void setUser_level(String user_level) {
            this.user_level = user_level;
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

        public long getUser_exp() {
            return user_exp;
        }

        public void setUser_exp(long user_exp) {
            this.user_exp = user_exp;
        }

        public long getThis_level_exp() {
            return this_level_exp;
        }

        public void setThis_level_exp(long this_level_exp) {
            this.this_level_exp = this_level_exp;
        }

        public long getNext_level_exp() {
            return next_level_exp;
        }

        public void setNext_level_exp(long next_level_exp) {
            this.next_level_exp = next_level_exp;
        }

        public String getHigh_level_user_online() {
            return high_level_user_online;
        }

        public void setHigh_level_user_online(String high_level_user_online) {
            this.high_level_user_online = high_level_user_online;
        }

        public String getCoin_to_exp() {
            return coin_to_exp;
        }

        public void setCoin_to_exp(String coin_to_exp) {
            this.coin_to_exp = coin_to_exp;
        }

        public String getRule_href() {
            return rule_href;
        }

        public void setRule_href(String rule_href) {
            this.rule_href = rule_href;
        }

        public List<IconRuleBean> getIcon_rule() {
            return icon_rule;
        }

        public void setIcon_rule(List<IconRuleBean> icon_rule) {
            this.icon_rule = icon_rule;
        }



        public static class IconRuleBean {
            public IconRuleBean(String title, String detail) {
                this.title = title;
                this.detail = detail;
            }
            public IconRuleBean() {
            }
            /**
             * icon : http://youbo-1252571077.coscd.myqcloud.com/gift/cheers.png
             * title : 与小姐姐视频通话
             * detail : 提升等级最快方式
             */

            private String icon;
            private String title;
            private String detail;

            public String getIcon() {
                return icon;
            }

            public void setIcon(String icon) {
                this.icon = icon;
            }

            public String getTitle() {
                return title;
            }

            public void setTitle(String title) {
                this.title = title;
            }

            public String getDetail() {
                return detail;
            }

            public void setDetail(String detail) {
                this.detail = detail;
            }
        }

    }
}
