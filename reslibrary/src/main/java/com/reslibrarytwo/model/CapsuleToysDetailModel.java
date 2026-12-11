package com.reslibrarytwo.model;

public class CapsuleToysDetailModel extends BaseResponseModel {

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
//        private RuleBean rule_text;
        private ProfileBean oUserStatProfile;
        private String rule_url;
        private int singleCouponCoinM;
        private int singleCouponCoinS;

        public ProfileBean getoUserStatProfile() {
            return oUserStatProfile;
        }

        public void setoUserStatProfile(ProfileBean oUserStatProfile) {
            this.oUserStatProfile = oUserStatProfile;
        }

//        public RuleBean getRule_text() {
//            return rule_text;
//        }
//
//        public void setRule_text(RuleBean rule_text) {
//            this.rule_text = rule_text;
//        }

        public String getRule_url() {
            return rule_url;
        }

        public void setRule_url(String rule_url) {
            this.rule_url = rule_url;
        }

        public int getSingleCouponCoinM() {
            return singleCouponCoinM;
        }

        public void setSingleCouponCoinM(int singleCouponCoinM) {
            this.singleCouponCoinM = singleCouponCoinM;
        }

        public int getSingleCouponCoinS() {
            return singleCouponCoinS;
        }

        public void setSingleCouponCoinS(int singleCouponCoinS) {
            this.singleCouponCoinS = singleCouponCoinS;
        }
    }

    public static class ProfileBean{
        private int user_coin;

        public int getUser_coin() {
            return user_coin;
        }

        public void setUser_coin(int user_coin) {
            this.user_coin = user_coin;
        }
    }

//    public static class RuleBean {
//        private String title;
//        private String text;
//        private String capsule_toys_s;
//        private String capsule_toys_m;
//        /**
//         * 幸运奖池
//         */
//        private List<GiftBean> capsule_toys_s_gift;
//        /**
//         * 梦幻奖池
//         */
//        private List<GiftBean> capsule_toys_m_gift;
//
//        public String getTitle() {
//            return title;
//        }
//
//        public void setTitle(String title) {
//            this.title = title;
//        }
//
//        public String getText() {
//            return text;
//        }
//
//        public void setText(String text) {
//            this.text = text;
//        }
//
//        public String getCapsule_toys_s() {
//            return capsule_toys_s;
//        }
//
//        public void setCapsule_toys_s(String capsule_toys_s) {
//            this.capsule_toys_s = capsule_toys_s;
//        }
//
//        public String getCapsule_toys_m() {
//            return capsule_toys_m;
//        }
//
//        public void setCapsule_toys_m(String capsule_toys_m) {
//            this.capsule_toys_m = capsule_toys_m;
//        }
//
//        public List<GiftBean> getCapsule_toys_s_gift() {
//            return capsule_toys_s_gift;
//        }
//
//        public void setCapsule_toys_s_gift(List<GiftBean> capsule_toys_s_gift) {
//            this.capsule_toys_s_gift = capsule_toys_s_gift;
//        }
//
//        public List<GiftBean> getCapsule_toys_m_gift() {
//            return capsule_toys_m_gift;
//        }
//
//        public void setCapsule_toys_m_gift(List<GiftBean> capsule_toys_m_gift) {
//            this.capsule_toys_m_gift = capsule_toys_m_gift;
//        }
//    }

//    public static class GiftBean {
//        private String capsule_toys_detail_extra_icon;
//        private String capsule_toys_detail_total_number;
//        private String capsule_toys_detail_extra_name;
//        private String capsule_toys_detail_odds;
//
//        public String getCapsule_toys_detail_extra_icon() {
//            return capsule_toys_detail_extra_icon;
//        }
//
//        public void setCapsule_toys_detail_extra_icon(String capsule_toys_detail_extra_icon) {
//            this.capsule_toys_detail_extra_icon = capsule_toys_detail_extra_icon;
//        }
//
//        public String getCapsule_toys_detail_total_number() {
//            return capsule_toys_detail_total_number;
//        }
//
//        public void setCapsule_toys_detail_total_number(String capsule_toys_detail_total_number) {
//            this.capsule_toys_detail_total_number = capsule_toys_detail_total_number;
//        }
//
//        public String getCapsule_toys_detail_extra_name() {
//            return capsule_toys_detail_extra_name;
//        }
//
//        public void setCapsule_toys_detail_extra_name(String capsule_toys_detail_extra_name) {
//            this.capsule_toys_detail_extra_name = capsule_toys_detail_extra_name;
//        }
//
//        public String getCapsule_toys_detail_odds() {
//            return capsule_toys_detail_odds;
//        }
//
//        public void setCapsule_toys_detail_odds(String capsule_toys_detail_odds) {
//            this.capsule_toys_detail_odds = capsule_toys_detail_odds;
//        }
//    }
}
