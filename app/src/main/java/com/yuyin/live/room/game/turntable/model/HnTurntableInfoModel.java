package com.yuyin.live.room.game.turntable.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.reslibrarytwo.model.BaseResponseModel;

import java.util.ArrayList;
import java.util.List;

public class HnTurntableInfoModel extends BaseResponseModel {


    /**
     * d : {"oUserStatProfile":{"user_id":"278","user_coin":"90270140","user_free_coin":"0","user_gift_patch":"0","user_ornament_patch":"0","user_turntable_coupon_number":"0"},"rewardList":[{"turntable_detail_id":"19","turntable_detail_turntable_id":"3","turntable_detail_extra_id":"-1","turntable_detail_extra_category":"gift_patch","turntable_detail_odds":"43.7500","turntable_detail_sort":"1","turntable_detail_extra_number":"20","turntable_detail_extra_icon":"https://tiantong-1259630769.image.myqcloud.com/static/turntable/gift-patch.png","turntable_detail_extra_detail":"","turntable_detail_total_number":"4375","turntable_detail_extra_name":"礼物碎片"},{"turntable_detail_id":"20","turntable_detail_turntable_id":"3","turntable_detail_extra_id":"474","turntable_detail_extra_category":"gift","turntable_detail_odds":"0.0100","turntable_detail_sort":"2","turntable_detail_extra_number":"1","turntable_detail_extra_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20201028/1603854343396216.png","turntable_detail_extra_detail":"价值1314520玩柚","turntable_detail_total_number":"1","turntable_detail_extra_name":"天作之合"},{"turntable_detail_id":"21","turntable_detail_turntable_id":"3","turntable_detail_extra_id":"-1","turntable_detail_extra_category":"gift_patch","turntable_detail_odds":"20.0000","turntable_detail_sort":"3","turntable_detail_extra_number":"66","turntable_detail_extra_icon":"https://tiantong-1259630769.image.myqcloud.com/static/turntable/gift-patch.png","turntable_detail_extra_detail":"","turntable_detail_total_number":"2000","turntable_detail_extra_name":"礼物碎片"},{"turntable_detail_id":"22","turntable_detail_turntable_id":"3","turntable_detail_extra_id":"462","turntable_detail_extra_category":"gift","turntable_detail_odds":"0.3500","turntable_detail_sort":"4","turntable_detail_extra_number":"1","turntable_detail_extra_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20201020/1603165743503800.png","turntable_detail_extra_detail":"价值50000玩柚","turntable_detail_total_number":"35","turntable_detail_extra_name":"女神降临"},{"turntable_detail_id":"23","turntable_detail_turntable_id":"3","turntable_detail_extra_id":"-2","turntable_detail_extra_category":"ornament_patch","turntable_detail_odds":"3.0000","turntable_detail_sort":"5","turntable_detail_extra_number":"1","turntable_detail_extra_icon":"https://tiantong-1259630769.image.myqcloud.com/static/turntable/ornament-patch.png","turntable_detail_extra_detail":"","turntable_detail_total_number":"300","turntable_detail_extra_name":"饰品碎片"},{"turntable_detail_id":"24","turntable_detail_turntable_id":"3","turntable_detail_extra_id":"463","turntable_detail_extra_category":"gift","turntable_detail_odds":"0.9800","turntable_detail_sort":"6","turntable_detail_extra_number":"1","turntable_detail_extra_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20201020/1603165787954648.png","turntable_detail_extra_detail":"价值10000玩柚","turntable_detail_total_number":"98","turntable_detail_extra_name":"帝王宝座"},{"turntable_detail_id":"25","turntable_detail_turntable_id":"3","turntable_detail_extra_id":"-2","turntable_detail_extra_category":"ornament_patch","turntable_detail_odds":"2.1000","turntable_detail_sort":"7","turntable_detail_extra_number":"3","turntable_detail_extra_icon":"https://tiantong-1259630769.image.myqcloud.com/static/turntable/ornament-patch.png","turntable_detail_extra_detail":"","turntable_detail_total_number":"210","turntable_detail_extra_name":"饰品碎片"},{"turntable_detail_id":"26","turntable_detail_turntable_id":"3","turntable_detail_extra_id":"464","turntable_detail_extra_category":"gift","turntable_detail_odds":"8.1800","turntable_detail_sort":"8","turntable_detail_extra_number":"1","turntable_detail_extra_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20201020/1603165844410396.png","turntable_detail_extra_detail":"价值2000玩柚","turntable_detail_total_number":"818","turntable_detail_extra_name":"梦幻都市"},{"turntable_detail_id":"27","turntable_detail_turntable_id":"3","turntable_detail_extra_id":"465","turntable_detail_extra_category":"gift","turntable_detail_odds":"19.6300","turntable_detail_sort":"9","turntable_detail_extra_number":"1","turntable_detail_extra_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20201020/1603167614131537.png","turntable_detail_extra_detail":"价值1000玩柚","turntable_detail_total_number":"1963","turntable_detail_extra_name":"七彩飞碟"},{"turntable_detail_id":"28","turntable_detail_turntable_id":"3","turntable_detail_extra_id":"461","turntable_detail_extra_category":"gift","turntable_detail_odds":"2.0000","turntable_detail_sort":"10","turntable_detail_extra_number":"1","turntable_detail_extra_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20201020/1603165405153706.png","turntable_detail_extra_detail":"价值5000玩柚","turntable_detail_total_number":"200","turntable_detail_extra_name":"星际漂流"}],"rewardNameList":["礼物碎片*20","天作之合*1","礼物碎片*66","女神降临*1","饰品碎片*1","帝王宝座*1","饰品碎片*3","梦幻都市*1","七彩飞碟*1","星际漂流*1"],"rewardIcon":["https://tiantong-1259630769.image.myqcloud.com/static/turntable/gift-patch.png","https://tiantong-1259630769.image.myqcloud.com/image/20201028/1603854343396216.png","https://tiantong-1259630769.image.myqcloud.com/static/turntable/gift-patch.png","https://tiantong-1259630769.image.myqcloud.com/image/20201020/1603165743503800.png","https://tiantong-1259630769.image.myqcloud.com/static/turntable/ornament-patch.png","https://tiantong-1259630769.image.myqcloud.com/image/20201020/1603165787954648.png","https://tiantong-1259630769.image.myqcloud.com/static/turntable/ornament-patch.png","https://tiantong-1259630769.image.myqcloud.com/image/20201020/1603165844410396.png","https://tiantong-1259630769.image.myqcloud.com/image/20201020/1603167614131537.png","https://tiantong-1259630769.image.myqcloud.com/image/20201020/1603165405153706.png"],"rewardDetail":["","价值1314520玩柚","","价值50000玩柚","","价值10000玩柚","","价值2000玩柚","价值1000玩柚","价值5000玩柚"],"rewardOdds":"礼物碎片*20 43.75%、天作之合*1 0.01%、礼物碎片*66 20.00%、女神降临*1 0.35%、饰品碎片*1 3.00%、帝王宝座*1 0.98%、饰品碎片*3 2.10%、梦幻都市*1 8.18%、七彩飞碟*1 19.63%、星际漂流*1 2.00%","rewardTitle":"活力大转盘中奖概率","singleCouponCoin":"200","globalRewardMaxTimes":"500","globalRewardCurrentTimes":87,"notify":"Y"}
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
         * oUserStatProfile : {"user_id":"278","user_coin":"90270140","user_free_coin":"0","user_gift_patch":"0","user_ornament_patch":"0","user_turntable_coupon_number":"0"}
         * rewardList : [{"turntable_detail_id":"19","turntable_detail_turntable_id":"3","turntable_detail_extra_id":"-1","turntable_detail_extra_category":"gift_patch","turntable_detail_odds":"43.7500","turntable_detail_sort":"1","turntable_detail_extra_number":"20","turntable_detail_extra_icon":"https://tiantong-1259630769.image.myqcloud.com/static/turntable/gift-patch.png","turntable_detail_extra_detail":"","turntable_detail_total_number":"4375","turntable_detail_extra_name":"礼物碎片"},{"turntable_detail_id":"20","turntable_detail_turntable_id":"3","turntable_detail_extra_id":"474","turntable_detail_extra_category":"gift","turntable_detail_odds":"0.0100","turntable_detail_sort":"2","turntable_detail_extra_number":"1","turntable_detail_extra_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20201028/1603854343396216.png","turntable_detail_extra_detail":"价值1314520玩柚","turntable_detail_total_number":"1","turntable_detail_extra_name":"天作之合"},{"turntable_detail_id":"21","turntable_detail_turntable_id":"3","turntable_detail_extra_id":"-1","turntable_detail_extra_category":"gift_patch","turntable_detail_odds":"20.0000","turntable_detail_sort":"3","turntable_detail_extra_number":"66","turntable_detail_extra_icon":"https://tiantong-1259630769.image.myqcloud.com/static/turntable/gift-patch.png","turntable_detail_extra_detail":"","turntable_detail_total_number":"2000","turntable_detail_extra_name":"礼物碎片"},{"turntable_detail_id":"22","turntable_detail_turntable_id":"3","turntable_detail_extra_id":"462","turntable_detail_extra_category":"gift","turntable_detail_odds":"0.3500","turntable_detail_sort":"4","turntable_detail_extra_number":"1","turntable_detail_extra_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20201020/1603165743503800.png","turntable_detail_extra_detail":"价值50000玩柚","turntable_detail_total_number":"35","turntable_detail_extra_name":"女神降临"},{"turntable_detail_id":"23","turntable_detail_turntable_id":"3","turntable_detail_extra_id":"-2","turntable_detail_extra_category":"ornament_patch","turntable_detail_odds":"3.0000","turntable_detail_sort":"5","turntable_detail_extra_number":"1","turntable_detail_extra_icon":"https://tiantong-1259630769.image.myqcloud.com/static/turntable/ornament-patch.png","turntable_detail_extra_detail":"","turntable_detail_total_number":"300","turntable_detail_extra_name":"饰品碎片"},{"turntable_detail_id":"24","turntable_detail_turntable_id":"3","turntable_detail_extra_id":"463","turntable_detail_extra_category":"gift","turntable_detail_odds":"0.9800","turntable_detail_sort":"6","turntable_detail_extra_number":"1","turntable_detail_extra_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20201020/1603165787954648.png","turntable_detail_extra_detail":"价值10000玩柚","turntable_detail_total_number":"98","turntable_detail_extra_name":"帝王宝座"},{"turntable_detail_id":"25","turntable_detail_turntable_id":"3","turntable_detail_extra_id":"-2","turntable_detail_extra_category":"ornament_patch","turntable_detail_odds":"2.1000","turntable_detail_sort":"7","turntable_detail_extra_number":"3","turntable_detail_extra_icon":"https://tiantong-1259630769.image.myqcloud.com/static/turntable/ornament-patch.png","turntable_detail_extra_detail":"","turntable_detail_total_number":"210","turntable_detail_extra_name":"饰品碎片"},{"turntable_detail_id":"26","turntable_detail_turntable_id":"3","turntable_detail_extra_id":"464","turntable_detail_extra_category":"gift","turntable_detail_odds":"8.1800","turntable_detail_sort":"8","turntable_detail_extra_number":"1","turntable_detail_extra_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20201020/1603165844410396.png","turntable_detail_extra_detail":"价值2000玩柚","turntable_detail_total_number":"818","turntable_detail_extra_name":"梦幻都市"},{"turntable_detail_id":"27","turntable_detail_turntable_id":"3","turntable_detail_extra_id":"465","turntable_detail_extra_category":"gift","turntable_detail_odds":"19.6300","turntable_detail_sort":"9","turntable_detail_extra_number":"1","turntable_detail_extra_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20201020/1603167614131537.png","turntable_detail_extra_detail":"价值1000玩柚","turntable_detail_total_number":"1963","turntable_detail_extra_name":"七彩飞碟"},{"turntable_detail_id":"28","turntable_detail_turntable_id":"3","turntable_detail_extra_id":"461","turntable_detail_extra_category":"gift","turntable_detail_odds":"2.0000","turntable_detail_sort":"10","turntable_detail_extra_number":"1","turntable_detail_extra_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20201020/1603165405153706.png","turntable_detail_extra_detail":"价值5000玩柚","turntable_detail_total_number":"200","turntable_detail_extra_name":"星际漂流"}]
         * rewardNameList : ["礼物碎片*20","天作之合*1","礼物碎片*66","女神降临*1","饰品碎片*1","帝王宝座*1","饰品碎片*3","梦幻都市*1","七彩飞碟*1","星际漂流*1"]
         * rewardIcon : ["https://tiantong-1259630769.image.myqcloud.com/static/turntable/gift-patch.png","https://tiantong-1259630769.image.myqcloud.com/image/20201028/1603854343396216.png","https://tiantong-1259630769.image.myqcloud.com/static/turntable/gift-patch.png","https://tiantong-1259630769.image.myqcloud.com/image/20201020/1603165743503800.png","https://tiantong-1259630769.image.myqcloud.com/static/turntable/ornament-patch.png","https://tiantong-1259630769.image.myqcloud.com/image/20201020/1603165787954648.png","https://tiantong-1259630769.image.myqcloud.com/static/turntable/ornament-patch.png","https://tiantong-1259630769.image.myqcloud.com/image/20201020/1603165844410396.png","https://tiantong-1259630769.image.myqcloud.com/image/20201020/1603167614131537.png","https://tiantong-1259630769.image.myqcloud.com/image/20201020/1603165405153706.png"]
         * rewardDetail : ["","价值1314520玩柚","","价值50000玩柚","","价值10000玩柚","","价值2000玩柚","价值1000玩柚","价值5000玩柚"]
         * rewardOdds : 礼物碎片*20 43.75%、天作之合*1 0.01%、礼物碎片*66 20.00%、女神降临*1 0.35%、饰品碎片*1 3.00%、帝王宝座*1 0.98%、饰品碎片*3 2.10%、梦幻都市*1 8.18%、七彩飞碟*1 19.63%、星际漂流*1 2.00%
         * rewardTitle : 活力大转盘中奖概率
         * singleCouponCoin : 200
         * globalRewardMaxTimes : 500
         * globalRewardCurrentTimes : 87
         * notify : Y
         */

        private OUserStatProfileBean oUserStatProfile;
        private String rewardOdds;
        private String rewardTitle;
        private String singleCouponCoin;
        private String globalRewardMaxTimes;
        private int globalRewardCurrentTimes;
        private String notify;
        private List<RewardListBean> rewardList;
        private RuleTextBean rule_text;

        public RuleTextBean getRule_text() {
            return rule_text;
        }

        public void setRule_text(RuleTextBean rule_text) {
            this.rule_text = rule_text;
        }

        public OUserStatProfileBean getOUserStatProfile() {
            return oUserStatProfile;
        }

        public void setOUserStatProfile(OUserStatProfileBean oUserStatProfile) {
            this.oUserStatProfile = oUserStatProfile;
        }

        public String getRewardOdds() {
            return rewardOdds;
        }

        public void setRewardOdds(String rewardOdds) {
            this.rewardOdds = rewardOdds;
        }

        public String getRewardTitle() {
            return rewardTitle;
        }

        public void setRewardTitle(String rewardTitle) {
            this.rewardTitle = rewardTitle;
        }

        public String getSingleCouponCoin() {
            if (TextUtils.isEmpty(singleCouponCoin)){
                singleCouponCoin = "0";
            }
            return singleCouponCoin;
        }

        public void setSingleCouponCoin(String singleCouponCoin) {
            this.singleCouponCoin = singleCouponCoin;
        }

        public String getGlobalRewardMaxTimes() {
            if (TextUtils.isEmpty(globalRewardMaxTimes)){
                globalRewardMaxTimes = "0";
            }
            return globalRewardMaxTimes;
        }

        public void setGlobalRewardMaxTimes(String globalRewardMaxTimes) {
            this.globalRewardMaxTimes = globalRewardMaxTimes;
        }

        public int getGlobalRewardCurrentTimes() {
            return globalRewardCurrentTimes;
        }

        public void setGlobalRewardCurrentTimes(int globalRewardCurrentTimes) {
            this.globalRewardCurrentTimes = globalRewardCurrentTimes;
        }

        public String getNotify() {
            return notify;
        }

        public void setNotify(String notify) {
            this.notify = notify;
        }

        public List<RewardListBean> getRewardList() {
            return rewardList;
        }

        public void setRewardList(List<RewardListBean> rewardList) {
            this.rewardList = rewardList;
        }

//        public List<String> getRewardNameList() {
//            return rewardNameList;
//        }
//
//        public void setRewardNameList(List<String> rewardNameList) {
//            this.rewardNameList = rewardNameList;
//        }
//
//        public List<String> getRewardIcon() {
//            return rewardIcon;
//        }
//
//        public void setRewardIcon(List<String> rewardIcon) {
//            this.rewardIcon = rewardIcon;
//        }
//
//        public List<String> getRewardDetail() {
//            return rewardDetail;
//        }
//
//        public void setRewardDetail(List<String> rewardDetail) {
//            this.rewardDetail = rewardDetail;
//        }

        public static class OUserStatProfileBean {
            /**
             * user_id : 278
             * user_coin : 90270140
             * user_free_coin : 0
             * user_gift_patch : 0
             * user_ornament_patch : 0
             * user_turntable_coupon_number : 0
             */

            private String user_id;
            private String user_coin;
            private String user_free_coin;
            private String user_gift_patch;
            private String user_ornament_patch;
            private String user_turntable_coupon_number;

            public String getUser_id() {
                return user_id;
            }

            public void setUser_id(String user_id) {
                this.user_id = user_id;
            }

            public String getUser_coin() {
                return user_coin;
            }

            public void setUser_coin(String user_coin) {
                this.user_coin = user_coin;
            }

            public String getUser_free_coin() {
                return user_free_coin;
            }

            public void setUser_free_coin(String user_free_coin) {
                this.user_free_coin = user_free_coin;
            }

            public String getUser_gift_patch() {
                return user_gift_patch;
            }

            public void setUser_gift_patch(String user_gift_patch) {
                this.user_gift_patch = user_gift_patch;
            }

            public String getUser_ornament_patch() {
                return user_ornament_patch;
            }

            public void setUser_ornament_patch(String user_ornament_patch) {
                this.user_ornament_patch = user_ornament_patch;
            }

            public String getUser_turntable_coupon_number() {
                if (TextUtils.isEmpty(user_turntable_coupon_number)){
                    user_turntable_coupon_number = "0";
                }
                return user_turntable_coupon_number;
            }

            public void setUser_turntable_coupon_number(String user_turntable_coupon_number) {
                this.user_turntable_coupon_number = user_turntable_coupon_number;
            }
        }

        public static class RewardListBean implements MultiItemEntity {
            /**
             * turntable_detail_id : 19
             * turntable_detail_turntable_id : 3
             * turntable_detail_extra_id : -1
             * turntable_detail_extra_category : gift_patch
             * turntable_detail_odds : 43.7500
             * turntable_detail_sort : 1
             * turntable_detail_extra_number : 20
             * turntable_detail_extra_icon : https://tiantong-1259630769.image.myqcloud.com/static/turntable/gift-patch.png
             * turntable_detail_extra_detail :
             * turntable_detail_total_number : 4375
             * turntable_detail_extra_name : 礼物碎片
             */

            private String turntable_detail_id;
            private String turntable_detail_turntable_id;
            private String turntable_detail_extra_id;
            private String turntable_detail_extra_category;
            private String turntable_detail_odds;
            private String turntable_detail_sort;
            private String turntable_detail_extra_number;
            private String turntable_detail_extra_icon;
            private String turntable_detail_extra_detail;
            private String turntable_detail_total_number;
            private String turntable_detail_extra_name;

            private boolean isPress = false;
            private int item_type = 0;
            private int currentProgress;
            private int maxProgress;

            public int getCurrentProgress() {
                return currentProgress;
            }

            public void setCurrentProgress(int currentProgress) {
                this.currentProgress = currentProgress;
            }

            public int getMaxProgress() {
                return maxProgress;
            }

            public void setMaxProgress(int maxProgress) {
                this.maxProgress = maxProgress;
            }

            public RewardListBean() {
            }

            public RewardListBean(int item_type) {
                this.item_type = item_type;
            }

            public boolean isPress() {
                return isPress;
            }

            public void setPress(boolean press) {
                isPress = press;
            }

            public void setItem_type(int item_type) {
                this.item_type = item_type;
            }

            @Override
            public int getItemType() {
                return item_type;
            }

            public String getTurntable_detail_id() {
                return turntable_detail_id;
            }

            public void setTurntable_detail_id(String turntable_detail_id) {
                this.turntable_detail_id = turntable_detail_id;
            }

            public String getTurntable_detail_turntable_id() {
                return turntable_detail_turntable_id;
            }

            public void setTurntable_detail_turntable_id(String turntable_detail_turntable_id) {
                this.turntable_detail_turntable_id = turntable_detail_turntable_id;
            }

            public String getTurntable_detail_extra_id() {
                return turntable_detail_extra_id;
            }

            public void setTurntable_detail_extra_id(String turntable_detail_extra_id) {
                this.turntable_detail_extra_id = turntable_detail_extra_id;
            }

            public String getTurntable_detail_extra_category() {
                return turntable_detail_extra_category;
            }

            public void setTurntable_detail_extra_category(String turntable_detail_extra_category) {
                this.turntable_detail_extra_category = turntable_detail_extra_category;
            }

            public String getTurntable_detail_odds() {
                return turntable_detail_odds;
            }

            public void setTurntable_detail_odds(String turntable_detail_odds) {
                this.turntable_detail_odds = turntable_detail_odds;
            }

            public String getTurntable_detail_sort() {
                return turntable_detail_sort;
            }

            public void setTurntable_detail_sort(String turntable_detail_sort) {
                this.turntable_detail_sort = turntable_detail_sort;
            }

            public String getTurntable_detail_extra_number() {
                if (TextUtils.isEmpty(turntable_detail_extra_number)){
                    turntable_detail_extra_number = "0";
                }
                return turntable_detail_extra_number;
            }

            public void setTurntable_detail_extra_number(String turntable_detail_extra_number) {
                this.turntable_detail_extra_number = turntable_detail_extra_number;
            }

            public String getTurntable_detail_extra_icon() {
                return turntable_detail_extra_icon;
            }

            public void setTurntable_detail_extra_icon(String turntable_detail_extra_icon) {
                this.turntable_detail_extra_icon = turntable_detail_extra_icon;
            }

            public String getTurntable_detail_extra_detail() {
                return turntable_detail_extra_detail;
            }

            public void setTurntable_detail_extra_detail(String turntable_detail_extra_detail) {
                this.turntable_detail_extra_detail = turntable_detail_extra_detail;
            }

            public String getTurntable_detail_total_number() {
                return turntable_detail_total_number;
            }

            public void setTurntable_detail_total_number(String turntable_detail_total_number) {
                this.turntable_detail_total_number = turntable_detail_total_number;
            }

            public String getTurntable_detail_extra_name() {
                return turntable_detail_extra_name;
            }

            public void setTurntable_detail_extra_name(String turntable_detail_extra_name) {
                this.turntable_detail_extra_name = turntable_detail_extra_name;
            }
        }

        public static class RuleTextBean implements Parcelable{

            private String title;
            private String text;
            private ArrayList<TurntableGiftBean> turntable_s_gift;
            private ArrayList<TurntableGiftBean> turntable_m_gift;

            protected RuleTextBean(Parcel in) {
                title = in.readString();
                text = in.readString();
                turntable_s_gift = in.createTypedArrayList(TurntableGiftBean.CREATOR);
                turntable_m_gift = in.createTypedArrayList(TurntableGiftBean.CREATOR);
            }

            public static final Creator<RuleTextBean> CREATOR = new Creator<RuleTextBean>() {
                @Override
                public RuleTextBean createFromParcel(Parcel in) {
                    return new RuleTextBean(in);
                }

                @Override
                public RuleTextBean[] newArray(int size) {
                    return new RuleTextBean[size];
                }
            };

            public ArrayList<TurntableGiftBean> getTurntable_s_gift() {
                if (turntable_s_gift == null){
                    turntable_s_gift = new ArrayList<>();
                }
                return turntable_s_gift;
            }

            public void setTurntable_s_gift(ArrayList<TurntableGiftBean> turntable_s_gift) {
                this.turntable_s_gift = turntable_s_gift;
            }

            public ArrayList<TurntableGiftBean> getTurntable_m_gift() {
                if (turntable_m_gift == null){
                    turntable_m_gift = new ArrayList<>();
                }
                return turntable_m_gift;
            }

            public void setTurntable_m_gift(ArrayList<TurntableGiftBean> turntable_m_gift) {
                this.turntable_m_gift = turntable_m_gift;
            }

            public String getTitle() {
                return title;
            }

            public void setTitle(String title) {
                this.title = title;
            }

            public String getText() {
                return text;
            }

            public void setText(String text) {
                this.text = text;
            }

            @Override
            public int describeContents() {
                return 0;
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(title);
                dest.writeString(text);
                dest.writeTypedList(turntable_s_gift);
                dest.writeTypedList(turntable_m_gift);
            }

            public static class TurntableGiftBean implements Parcelable {


                /**
                 * turntable_detail_id : 9
                 * turntable_detail_turntable_id : 2
                 * turntable_detail_extra_id : 456
                 * turntable_detail_extra_category : gift
                 * turntable_detail_odds : 0.0600
                 * turntable_detail_sort : 1
                 * turntable_detail_extra_number : 1
                 * turntable_detail_extra_icon : https://tiantong-1259630769.image.myqcloud.com/image/20201020/1603164375985534.png
                 * turntable_detail_extra_detail : 价值50000玩柚
                 * turntable_detail_total_number : 6
                 * turntable_detail_extra_name : 柯尼塞格
                 */

                private String turntable_detail_id;
                private String turntable_detail_turntable_id;
                private String turntable_detail_extra_id;
                private String turntable_detail_extra_category;
                private String turntable_detail_odds;
                private String turntable_detail_sort;
                private String turntable_detail_extra_number;
                private String turntable_detail_extra_icon;
                private String turntable_detail_extra_detail;
                private String turntable_detail_total_number;
                private String turntable_detail_extra_name;

                protected TurntableGiftBean(Parcel in) {
                    turntable_detail_id = in.readString();
                    turntable_detail_turntable_id = in.readString();
                    turntable_detail_extra_id = in.readString();
                    turntable_detail_extra_category = in.readString();
                    turntable_detail_odds = in.readString();
                    turntable_detail_sort = in.readString();
                    turntable_detail_extra_number = in.readString();
                    turntable_detail_extra_icon = in.readString();
                    turntable_detail_extra_detail = in.readString();
                    turntable_detail_total_number = in.readString();
                    turntable_detail_extra_name = in.readString();
                }

                public static final Creator<TurntableGiftBean> CREATOR = new Creator<TurntableGiftBean>() {
                    @Override
                    public TurntableGiftBean createFromParcel(Parcel in) {
                        return new TurntableGiftBean(in);
                    }

                    @Override
                    public TurntableGiftBean[] newArray(int size) {
                        return new TurntableGiftBean[size];
                    }
                };

                public String getTurntable_detail_id() {
                    return turntable_detail_id;
                }

                public void setTurntable_detail_id(String turntable_detail_id) {
                    this.turntable_detail_id = turntable_detail_id;
                }

                public String getTurntable_detail_turntable_id() {
                    return turntable_detail_turntable_id;
                }

                public void setTurntable_detail_turntable_id(String turntable_detail_turntable_id) {
                    this.turntable_detail_turntable_id = turntable_detail_turntable_id;
                }

                public String getTurntable_detail_extra_id() {
                    return turntable_detail_extra_id;
                }

                public void setTurntable_detail_extra_id(String turntable_detail_extra_id) {
                    this.turntable_detail_extra_id = turntable_detail_extra_id;
                }

                public String getTurntable_detail_extra_category() {
                    return turntable_detail_extra_category;
                }

                public void setTurntable_detail_extra_category(String turntable_detail_extra_category) {
                    this.turntable_detail_extra_category = turntable_detail_extra_category;
                }

                public String getTurntable_detail_odds() {
                    return turntable_detail_odds;
                }

                public void setTurntable_detail_odds(String turntable_detail_odds) {
                    this.turntable_detail_odds = turntable_detail_odds;
                }

                public String getTurntable_detail_sort() {
                    return turntable_detail_sort;
                }

                public void setTurntable_detail_sort(String turntable_detail_sort) {
                    this.turntable_detail_sort = turntable_detail_sort;
                }

                public String getTurntable_detail_extra_number() {
                    return turntable_detail_extra_number;
                }

                public void setTurntable_detail_extra_number(String turntable_detail_extra_number) {
                    this.turntable_detail_extra_number = turntable_detail_extra_number;
                }

                public String getTurntable_detail_extra_icon() {
                    return turntable_detail_extra_icon;
                }

                public void setTurntable_detail_extra_icon(String turntable_detail_extra_icon) {
                    this.turntable_detail_extra_icon = turntable_detail_extra_icon;
                }

                public String getTurntable_detail_extra_detail() {
                    return turntable_detail_extra_detail;
                }

                public void setTurntable_detail_extra_detail(String turntable_detail_extra_detail) {
                    this.turntable_detail_extra_detail = turntable_detail_extra_detail;
                }

                public String getTurntable_detail_total_number() {
                    return turntable_detail_total_number;
                }

                public void setTurntable_detail_total_number(String turntable_detail_total_number) {
                    this.turntable_detail_total_number = turntable_detail_total_number;
                }

                public String getTurntable_detail_extra_name() {
                    return turntable_detail_extra_name;
                }

                public void setTurntable_detail_extra_name(String turntable_detail_extra_name) {
                    this.turntable_detail_extra_name = turntable_detail_extra_name;
                }

                @Override
                public int describeContents() {
                    return 0;
                }

                @Override
                public void writeToParcel(Parcel dest, int flags) {
                    dest.writeString(turntable_detail_id);
                    dest.writeString(turntable_detail_turntable_id);
                    dest.writeString(turntable_detail_extra_id);
                    dest.writeString(turntable_detail_extra_category);
                    dest.writeString(turntable_detail_odds);
                    dest.writeString(turntable_detail_sort);
                    dest.writeString(turntable_detail_extra_number);
                    dest.writeString(turntable_detail_extra_icon);
                    dest.writeString(turntable_detail_extra_detail);
                    dest.writeString(turntable_detail_total_number);
                    dest.writeString(turntable_detail_extra_name);
                }
            }
        }
    }
}
