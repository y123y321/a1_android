package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import com.chad.library.adapter.base.entity.MultiItemEntity;

import java.util.List;

/**
 * 创建日期：2022/4/20 3:08 下午
 *
 * @author lixiaodong
 * @version 1.0
 * 类说明：
 */
public class HnLiveRoomLuckyBagLogModel extends BaseResponseModel {

    private DDTO d;
    private String r;

    public DDTO getD() {
        return d;
    }

    public void setD(DDTO d) {
        this.d = d;
    }

    public String getR() {
        return r;
    }

    public void setR(String r) {
        this.r = r;
    }

    public static class DDTO {
        private List<ListDTO> list;
        private String total_star_num = "";

        public List<ListDTO> getList() {
            return list;
        }

        public void setList(List<ListDTO> list) {
            this.list = list;
        }

        public String getTotal_star_num() {
            return total_star_num;
        }

        public void setTotal_star_num(String total_star_num) {
            this.total_star_num = total_star_num;
        }
    }

    public static class ListDTO {
        private String user_id;
        private String user_jungle_star_log_times;
        private List<UserJungleStarLogDetailDTO> user_jungle_star_log_detail;
        private String user_jungle_star_log_create_time;
        private String user_avatar;
        private String user_nickname;
        private HnColorfulNicknameBean user_colorful_nickname;

        public String getUser_id() {
            return user_id;
        }

        public void setUser_id(String user_id) {
            this.user_id = user_id;
        }

        public String getUser_jungle_star_log_times() {
            return user_jungle_star_log_times;
        }

        public void setUser_jungle_star_log_times(String user_jungle_star_log_times) {
            this.user_jungle_star_log_times = user_jungle_star_log_times;
        }

        public List<UserJungleStarLogDetailDTO> getUser_jungle_star_log_detail() {
            return user_jungle_star_log_detail;
        }

        public void setUser_jungle_star_log_detail(List<UserJungleStarLogDetailDTO> user_jungle_star_log_detail) {
            this.user_jungle_star_log_detail = user_jungle_star_log_detail;
        }

        public String getUser_jungle_star_log_create_time() {
            return user_jungle_star_log_create_time;
        }

        public void setUser_jungle_star_log_create_time(String user_jungle_star_log_create_time) {
            this.user_jungle_star_log_create_time = user_jungle_star_log_create_time;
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

        public void setUser_nickname(String user_nickname) {
            this.user_nickname = user_nickname;
        }

        public HnColorfulNicknameBean getUser_colorful_nickname() {
            return user_colorful_nickname;
        }

        public void setUser_colorful_nickname(HnColorfulNicknameBean user_colorful_nickname) {
            this.user_colorful_nickname = user_colorful_nickname;
        }
    }

    public static class UserJungleStarLogDetailDTO implements MultiItemEntity {
        private String gift_id;
        private String gift_coin;
        private String gift_logo;
        private String gift_name;
        private String gift_number;

        private int itemType =0;

        public String getGift_id() {
            return gift_id;
        }

        public void setGift_id(String gift_id) {
            this.gift_id = gift_id;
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

        public String getGift_name() {
            return gift_name;
        }

        public void setGift_name(String gift_name) {
            this.gift_name = gift_name;
        }

        public String getGift_number() {
            return gift_number;
        }

        public void setGift_number(String gift_number) {
            this.gift_number = gift_number;
        }

        @Override
        public int getItemType() {
            return itemType;
        }

        public void setItemType(int itemType) {
            this.itemType = itemType;
        }
    }
}
