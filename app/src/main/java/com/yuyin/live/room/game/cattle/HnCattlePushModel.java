package com.yuyin.live.room.game.cattle;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import java.util.List;

public class HnCattlePushModel {
    /*
    {
	"type": "lasso_cattle_grand_prize",
	"msg": "荒漠捕牛大奖",
	"data": {
		"fuser": {
			"user_id": 397,
			"user_nickname": "玩偶人29sw426",
			"user_gender": "male",
			"user_avatar": "https:\/\/voicefiles1.shanhaihulian.top\/image\/20240812\/1723435043451549.png",
			"user_avatar_frame": 13,
			"user_charm_level": 7,
			"user_rich_level": 46
		},
		"gift_list": {
			"gift_id": 137,
			"gift_name": "幸运券",
			"gift_logo": "https:\/\/voicefiles1.shanhaihulian.top\/image\/20240917\/1726570609504609.png",
			"gift_coin": 10,
			"gift_number": null
		},
		"msg": "%notify_title% %nickname%在荒漠中捕捉到了一只大牛 %gift_name%（%coin_value%%coin_name%）"
	}
}
     */

    private String type;
    private String msg;
    private DataBean data;


    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public DataBean getData() {
        return data;
    }

    public void setData(DataBean data) {
        this.data = data;
    }

    public static class DataBean {

        private FuserBean fuser;
        private String msg;
        private List<GiftListBean> gift_list;

        private CattleInfoBean cattle_info;

        public CattleInfoBean getCattle_info() {
            return cattle_info;
        }

        private String game_id;

        public String getGame_id() {
            return game_id;
        }

        public void setGame_id(String game_id) {
            this.game_id = game_id;
        }

        public void setCattle_info(CattleInfoBean cattle_info) {
            this.cattle_info = cattle_info;
        }

        public FuserBean getFuser() {
            return fuser;
        }

        public void setFuser(FuserBean fuser) {
            this.fuser = fuser;
        }

        public String getMsg() {
            return msg;
        }

        public void setMsg(String msg) {
            this.msg = msg;
        }

        public List<GiftListBean> getGift_list() {
            return gift_list;
        }

        public void setGift_list(List<GiftListBean> gift_list) {
            this.gift_list = gift_list;
        }
    }
    public static class CattleInfoBean {
        private String cattle_name;
        private String cattle_odds;

        public String getCattle_name() {
            return cattle_name;
        }

        public void setCattle_name(String cattle_name) {
            this.cattle_name = cattle_name;
        }

        public String getCattle_odds() {
            return cattle_odds;
        }

        public void setCattle_odds(String cattle_odds) {
            this.cattle_odds = cattle_odds;
        }
    }

    public static class FuserBean {

        private String user_id;
        private String user_number;
        private String user_avatar;
        private String user_avatar_frame;
        private String user_charm_level;
        private String user_rich_level;
        private String user_nickname;
        private HnColorfulNicknameBean user_colorful_nickname;
        private String user_is_member;
        private String user_gender;
        private String user_birth;
        private String user_show_new;
        private String user_agent_category;
        private String user_mount;
        private String user_cp_flg;
        private String user_mount_name;
        private String user_mount_source;
        private String user_bubble;
        private String user_bubble_source;
        private String user_frame_source;
        private String user_sound_wave_source;
        private String user_entrance_effects_source;
        private String user_title_source;
        private String user_nobility_source;

        public String getUser_id() {
            return user_id;
        }

        public void setUser_id(String user_id) {
            this.user_id = user_id;
        }

        public String getUser_number() {
            return user_number;
        }

        public void setUser_number(String user_number) {
            this.user_number = user_number;
        }

        public String getUser_avatar() {
            return user_avatar;
        }

        public void setUser_avatar(String user_avatar) {
            this.user_avatar = user_avatar;
        }

        public String getUser_avatar_frame() {
            return user_avatar_frame;
        }

        public void setUser_avatar_frame(String user_avatar_frame) {
            this.user_avatar_frame = user_avatar_frame;
        }

        public String getUser_charm_level() {
            return user_charm_level;
        }

        public void setUser_charm_level(String user_charm_level) {
            this.user_charm_level = user_charm_level;
        }

        public String getUser_rich_level() {
            return user_rich_level;
        }

        public void setUser_rich_level(String user_rich_level) {
            this.user_rich_level = user_rich_level;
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

        public String getUser_is_member() {
            return user_is_member;
        }

        public void setUser_is_member(String user_is_member) {
            this.user_is_member = user_is_member;
        }

        public String getUser_gender() {
            return user_gender;
        }

        public void setUser_gender(String user_gender) {
            this.user_gender = user_gender;
        }

        public String getUser_birth() {
            return user_birth;
        }

        public void setUser_birth(String user_birth) {
            this.user_birth = user_birth;
        }

        public String getUser_show_new() {
            return user_show_new;
        }

        public void setUser_show_new(String user_show_new) {
            this.user_show_new = user_show_new;
        }

        public String getUser_agent_category() {
            return user_agent_category;
        }

        public void setUser_agent_category(String user_agent_category) {
            this.user_agent_category = user_agent_category;
        }

        public String getUser_mount() {
            return user_mount;
        }

        public void setUser_mount(String user_mount) {
            this.user_mount = user_mount;
        }

        public String getUser_cp_flg() {
            return user_cp_flg;
        }

        public void setUser_cp_flg(String user_cp_flg) {
            this.user_cp_flg = user_cp_flg;
        }

        public String getUser_mount_name() {
            return user_mount_name;
        }

        public void setUser_mount_name(String user_mount_name) {
            this.user_mount_name = user_mount_name;
        }

        public String getUser_mount_source() {
            return user_mount_source;
        }

        public void setUser_mount_source(String user_mount_source) {
            this.user_mount_source = user_mount_source;
        }

        public String getUser_bubble() {
            return user_bubble;
        }

        public void setUser_bubble(String user_bubble) {
            this.user_bubble = user_bubble;
        }

        public String getUser_bubble_source() {
            return user_bubble_source;
        }

        public void setUser_bubble_source(String user_bubble_source) {
            this.user_bubble_source = user_bubble_source;
        }

        public String getUser_frame_source() {
            return user_frame_source;
        }

        public void setUser_frame_source(String user_frame_source) {
            this.user_frame_source = user_frame_source;
        }

        public String getUser_sound_wave_source() {
            return user_sound_wave_source;
        }

        public void setUser_sound_wave_source(String user_sound_wave_source) {
            this.user_sound_wave_source = user_sound_wave_source;
        }

        public String getUser_entrance_effects_source() {
            return user_entrance_effects_source;
        }

        public void setUser_entrance_effects_source(String user_entrance_effects_source) {
            this.user_entrance_effects_source = user_entrance_effects_source;
        }

        public String getUser_title_source() {
            return user_title_source;
        }

        public void setUser_title_source(String user_title_source) {
            this.user_title_source = user_title_source;
        }

        public String getUser_nobility_source() {
            return user_nobility_source;
        }

        public void setUser_nobility_source(String user_nobility_source) {
            this.user_nobility_source = user_nobility_source;
        }
    }


    public static class GiftListBean {

        private String gift_id;
        private String gift_name;
        private String gift_logo;
        private String gift_coin;
        private String gift_number;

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

        public String getGift_logo() {
            return gift_logo;
        }

        public void setGift_logo(String gift_logo) {
            this.gift_logo = gift_logo;
        }

        public String getGift_coin() {
            return gift_coin;
        }

        public void setGift_coin(String gift_coin) {
            this.gift_coin = gift_coin;
        }

        public String getGift_number() {
            return gift_number;
        }

        public void setGift_number(String gift_number) {
            this.gift_number = gift_number;
        }
    }
}
