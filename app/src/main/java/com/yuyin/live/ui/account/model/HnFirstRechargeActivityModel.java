package com.yuyin.live.ui.account.model;

import com.google.gson.annotations.SerializedName;
import com.reslibrarytwo.model.BaseResponseModel;

import java.io.Serializable;
import java.util.List;

public class HnFirstRechargeActivityModel extends BaseResponseModel {

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        private String activity_valid_flg;
        private long countdown_seconds = 30L;
        private List<UnreachedTierBean> unreached_tiers;
        @SerializedName(value = "pay_way_list", alternate = {"pay_way"})
        private List<PayWayBean> payWayList;

        public String getActivity_valid_flg() {
            return activity_valid_flg;
        }

        public void setActivity_valid_flg(String activity_valid_flg) {
            this.activity_valid_flg = activity_valid_flg;
        }

        public long getCountdown_seconds() {
            return countdown_seconds;
        }

        public void setCountdown_seconds(long countdown_seconds) {
            this.countdown_seconds = countdown_seconds;
        }

        public List<UnreachedTierBean> getUnreached_tiers() {
            return unreached_tiers;
        }

        public void setUnreached_tiers(List<UnreachedTierBean> unreached_tiers) {
            this.unreached_tiers = unreached_tiers;
        }

        public List<PayWayBean> getPayWayList() {
            return payWayList;
        }

        public void setPayWayList(List<PayWayBean> payWayList) {
            this.payWayList = payWayList;
        }
    }

    public static class PayWayBean implements Serializable {
        @SerializedName(value = "way_id", alternate = {"wayCode", "code"})
        private String wayId;
        @SerializedName(value = "way_name", alternate = {"name"})
        private String wayName;
        private String icon;
        @SerializedName(value = "isDefault", alternate = {"is_default", "default"})
        private String isDefault;
        private List<GoodsBean> goods_list;

        public String getWayId() {
            return wayId;
        }

        public void setWayId(String wayId) {
            this.wayId = wayId;
        }

        public String getWayName() {
            return wayName;
        }

        public void setWayName(String wayName) {
            this.wayName = wayName;
        }

        public String getIcon() {
            return icon;
        }

        public void setIcon(String icon) {
            this.icon = icon;
        }

        public String getIsDefault() {
            return isDefault;
        }

        public void setIsDefault(String isDefault) {
            this.isDefault = isDefault;
        }

        public List<GoodsBean> getGoods_list() {
            return goods_list;
        }

        public void setGoods_list(List<GoodsBean> goods_list) {
            this.goods_list = goods_list;
        }
    }

    public static class GoodsBean implements Serializable {
        @SerializedName(value = "id", alternate = {"comboId", "combo_id", "recharge_combo_id"})
        private String id;
        private String fee;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getFee() {
            return fee;
        }

        public void setFee(String fee) {
            this.fee = fee;
        }
    }

    public static class UnreachedTierBean implements Serializable {
        private String amount;
        private List<RewardBean> rewards;

        public String getAmount() {
            return amount;
        }

        public void setAmount(String amount) {
            this.amount = amount;
        }

        public List<RewardBean> getRewards() {
            return rewards;
        }

        public void setRewards(List<RewardBean> rewards) {
            this.rewards = rewards;
        }
    }

    public static class RewardBean implements Serializable {
        private String name;
        private int quantity;
        private String unit;
        private String image;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public int getQuantity() {
            return quantity;
        }

        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }

        public String getUnit() {
            return unit;
        }

        public void setUnit(String unit) {
            this.unit = unit;
        }

        public String getImage() {
            return image;
        }

        public void setImage(String image) {
            this.image = image;
        }
    }
}
