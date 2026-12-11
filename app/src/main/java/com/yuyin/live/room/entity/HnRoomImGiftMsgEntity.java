package com.yuyin.live.room.entity;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.text.TextUtils;

import com.reslibrarytwo.bean.TtRoomWaitNumBean;
import com.yuyin.live.room.model.HnRoomPattedValueBean;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;

import java.io.Serializable;
import java.util.List;

/**
 * 房间IM消息类
 */

public class HnRoomImGiftMsgEntity {


    public HnRoomImGiftMsgEntity(String type, DataBean data) {
        this.type = type;
        this.data = data;
    }

    public HnRoomImGiftMsgEntity() {
    }

    /**
     * type : add_room_seat
     * msg :
     * data : {"seat_number":"1","action_user_id":"1","fuser":{"user_id":"100","user_avatar":"","user_avatar_frame":"1","user_charm_level":"1","user_rich_level":"1","user_nickname":"1111","user_is_member":"N","user_gender":"male","user_birth":"1997-05-21"}}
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
        /**
         * seat_number : 1
         * action_user_id : 1
         * fuser : {"user_id":"100","user_avatar":"","user_avatar_frame":"1","user_charm_level":"1","user_rich_level":"1","user_nickname":"1111","user_is_member":"N","user_gender":"male","user_birth":"1997-05-21"}
         */
        /**
         * 房间
         */
        private String room_id;
        private String  game_id;

        /**
         * 礼物
         */
        private String gift_id;
        private String gift_name;
        private String gift_logo;
        private String gift_number;
        private String gift_coin;
        private String gift_source;
        private String gift_mp4_source;
        private String gift_magical_source;
        private String special_gift_json_url;
        private int single_duration = 100;
        private String room_total_rich;
        private String  week_rank_top_avatar;
        private String  gift_group_log_id;

        private String treasure_icon;
        private String treasure_name;
        private String treasure_number;
        private HnRoomPattedValueBean room_patted_info;
        private HnRoomPattedValueBean room_intimacys;
        private List<UserListBean> user_list;
        private List<RoomSeatBean> room_seat;
        private List<GiftBean> gift_list;
        private int treasure_combo_times;
        private String user_coin;
        private String user_score;
        private String rich_exp;
        private String charm_exp;
        private String item_number;
        private long current_time;
        private String treasure_float_creen_time;
        public long getCurrent_time() {
            return current_time;
        }

        public void setCurrent_time(long current_time) {
            this.current_time = current_time;
        }

        private RoomTeamBattlesValueBean room_team_battles_value;
        /**
         * 团战相亲帽子
         */
        private TtEnterRoomMessageModel.DBean.RoomFriendHatInfoBean room_friend_hat_info;
        private FuserBean fuser;

        private String rank_index;
        private String hot_value;
        private String gift_all_room_scroll_flg;

        private NewCpBean new_cp;
        private TtEnterRoomMessageModel.DBean.RoomHotInfoBean room_hot_value;
        private String old_treasure_show;


        public String getTreasure_float_creen_time() {
            return treasure_float_creen_time;
        }

        public void setTreasure_float_creen_time(String treasure_float_creen_time) {
            this.treasure_float_creen_time = treasure_float_creen_time;
        }


        public HnRoomPattedValueBean getRoom_patted_info() {
            return room_patted_info;
        }

        public void setRoom_patted_info(HnRoomPattedValueBean room_patted_info) {
            this.room_patted_info = room_patted_info;
        }

        public HnRoomPattedValueBean getRoom_intimacys() {
            return room_intimacys;
        }

        public void setRoom_intimacys(HnRoomPattedValueBean room_intimacys) {
            this.room_intimacys = room_intimacys;
        }

        public String getOld_treasure_show() {
            return old_treasure_show;
        }

        public void setOld_treasure_show(String old_treasure_show) {
            this.old_treasure_show = old_treasure_show;
        }

        public String getGift_group_log_id() {
            return gift_group_log_id;
        }

        public void setGift_group_log_id(String gift_group_log_id) {
            this.gift_group_log_id = gift_group_log_id;
        }

        public List<GiftBean> getGift_list() {
            return gift_list;
        }

        public void setGift_list(List<GiftBean> gift_list) {
            this.gift_list = gift_list;
        }

        public String getGift_mp4_source() {
            return gift_mp4_source;
        }

        public void setGift_mp4_source(String gift_mp4_source) {
            this.gift_mp4_source = gift_mp4_source;
        }

        public TtEnterRoomMessageModel.DBean.RoomHotInfoBean getRoom_hot_value() {
            return room_hot_value;
        }

        public String getGift_all_room_scroll_flg() {
            return gift_all_room_scroll_flg;
        }

        public void setGift_all_room_scroll_flg(String gift_all_room_scroll_flg) {
            this.gift_all_room_scroll_flg = gift_all_room_scroll_flg;
        }

        public void setRoom_hot_value(TtEnterRoomMessageModel.DBean.RoomHotInfoBean room_hot_value) {
            this.room_hot_value = room_hot_value;
        }

        public NewCpBean getNew_cp() {
            return new_cp;
        }

        public void setNew_cp(NewCpBean new_cp) {
            this.new_cp = new_cp;
        }

        public String getGame_id() {
            return game_id;
        }

        public void setGame_id(String game_id) {
            this.game_id = game_id;
        }

        public String getGift_magical_source() {
            return gift_magical_source;
        }

        public void setGift_magical_source(String gift_magical_source) {
            this.gift_magical_source = gift_magical_source;
        }

        public int getTreasure_combo_times() {
            return treasure_combo_times;
        }

        public void setTreasure_combo_times(int treasure_combo_times) {
            this.treasure_combo_times = treasure_combo_times;
        }

        public String getItem_number() {
            return item_number;
        }

        public void setItem_number(String item_number) {
            this.item_number = item_number;
        }

        public String getUser_coin() {
            return user_coin;
        }

        public void setUser_coin(String user_coin) {
            this.user_coin = user_coin;
        }

        public String getUser_score() {
            return user_score;
        }

        public void setUser_score(String user_score) {
            this.user_score = user_score;
        }

        public String getRich_exp() {
            return rich_exp;
        }

        public void setRich_exp(String rich_exp) {
            this.rich_exp = rich_exp;
        }

        public String getCharm_exp() {
            return charm_exp;
        }

        public void setCharm_exp(String charm_exp) {
            this.charm_exp = charm_exp;
        }

        public String getRank_index() {
            return rank_index;
        }

        public void setRank_index(String rank_index) {
            this.rank_index = rank_index;
        }

        public String getHot_value() {
            return hot_value;
        }

        public void setHot_value(String hot_value) {
            this.hot_value = hot_value;
        }

        public String getTreasure_number() {
            return treasure_number;
        }

        public void setTreasure_number(String treasure_number) {
            this.treasure_number = treasure_number;
        }

        public String getTreasure_icon() {
            return treasure_icon;
        }

        public void setTreasure_icon(String treasure_icon) {
            this.treasure_icon = treasure_icon;
        }

        public String getTreasure_name() {
            return treasure_name;
        }

        public void setTreasure_name(String treasure_name) {
            this.treasure_name = treasure_name;
        }





        public String getWeek_rank_top_avatar() {
            return week_rank_top_avatar;
        }

        public void setWeek_rank_top_avatar(String week_rank_top_avatar) {
            this.week_rank_top_avatar = week_rank_top_avatar;
        }

        public String getSpecial_gift_json_url() {
            return special_gift_json_url;
        }

        public void setSpecial_gift_json_url(String special_gift_json_url) {
            this.special_gift_json_url = special_gift_json_url;
        }

        public TtEnterRoomMessageModel.DBean.RoomFriendHatInfoBean getRoom_friend_hat_info() {
            return room_friend_hat_info;
        }

        public void setRoom_friend_hat_info(TtEnterRoomMessageModel.DBean.RoomFriendHatInfoBean room_friend_hat_info) {
            this.room_friend_hat_info = room_friend_hat_info;
        }

        public RoomTeamBattlesValueBean getRoom_team_battles_value() {
            return room_team_battles_value;
        }

        public void setRoom_team_battles_value(RoomTeamBattlesValueBean room_team_battles_value) {
            this.room_team_battles_value = room_team_battles_value;
        }




        public List<RoomSeatBean> getRoom_seat() {
            return room_seat;
        }

        public void setRoom_seat(List<RoomSeatBean> room_seat) {
            this.room_seat = room_seat;
        }






        public String getGift_coin() {
            return gift_coin;
        }

        public void setGift_coin(String gift_coin) {
            this.gift_coin = gift_coin;
        }



        public int getSingle_duration() {
            return single_duration;
        }

        public void setSingle_duration(int single_duration) {
            this.single_duration = single_duration;
        }





        public String getRoom_total_rich() {
            return room_total_rich;
        }

        public void setRoom_total_rich(String room_total_rich) {
            this.room_total_rich = room_total_rich;
        }




        public String getGift_source() {
            return gift_source;
        }

        public void setGift_source(String gift_source) {
            this.gift_source = gift_source;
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

        public String getGift_logo() {
            return gift_logo;
        }

        public void setGift_logo(String gift_logo) {
            this.gift_logo = gift_logo;
        }

        public String getGift_number() {
            if(TextUtils.isEmpty(gift_number)){
                return "1";
            }
            return gift_number;
        }

        public void setGift_number(String gift_number) {
            this.gift_number = gift_number;
        }

        public List<UserListBean> getUser_list() {
            return user_list;
        }

        public void setUser_list(List<UserListBean> user_list) {
            this.user_list = user_list;
        }


        public String getRoom_id() {
            return room_id;
        }

        public void setRoom_id(String room_id) {
            this.room_id = room_id;
        }




        public FuserBean getFuser() {
            return fuser;
        }

        public void setFuser(FuserBean fuser) {
            this.fuser = fuser;
        }

        public static class FuserBean {
            /**
             * user_id : 100
             * user_avatar :
             * user_avatar_frame : 1
             * user_charm_level : 1
             * user_rich_level : 1
             * user_nickname : 1111
             * user_is_member : N
             * user_gender : male
             * user_birth : 1997-05-21
             */

            private String user_id;
            private String user_number;
            private String user_avatar;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_gender;








            public String getUser_number() {
                return user_number;
            }

            public void setUser_number(String user_number) {
                this.user_number = user_number;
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


            public String getUser_nickname() {
                return user_nickname;
            }

            public String getUser_nicknameLength() {
                if (!TextUtils.isEmpty(user_nickname) && user_nickname.length() > 6) {
                    user_nickname = user_nickname.substring(0, 5) + "...";
                }
                return user_nickname;
            }

            public String getUser_nickname8() {
                if (!TextUtils.isEmpty(user_nickname) && user_nickname.length() > 8) {
                    user_nickname = user_nickname.substring(0, 7) + "...";
                }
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


            public String getUser_gender() {
                return user_gender;
            }

            public void setUser_gender(String user_gender) {
                this.user_gender = user_gender;
            }


        }

        public static class UserListBean {
            private String user_id;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private int room_seat_number;
            private String intimacy_relation;

            public String getIntimacy_relation() {
                return intimacy_relation;
            }

            public void setIntimacy_relation(String intimacy_relation) {
                this.intimacy_relation = intimacy_relation;
            }

            public int getRoom_seat_number() {
                return room_seat_number;
            }

            public void setRoom_seat_number(int room_seat_number) {
                this.room_seat_number = room_seat_number;
            }

            public String getUser_id() {
                return user_id;
            }

            public void setUser_id(String user_id) {
                this.user_id = user_id;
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

            public String getUser_avatar() {
                return user_avatar;
            }

            public void setUser_avatar(String user_avatar) {
                this.user_avatar = user_avatar;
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

        public static class RoomSeatBean {
            private String user_id;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String user_avatar_frame;
            private String room_seat_number;
            private String room_seat_voice_flg;
            private String room_seat_open_flg;
            private String room_seat_count_down_duration;
            private String room_seat_heart_value;

            public String getUser_id() {
                return user_id;
            }

            public void setUser_id(String user_id) {
                this.user_id = user_id;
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

            public String getRoom_seat_number() {
                return room_seat_number;
            }

            public void setRoom_seat_number(String room_seat_number) {
                this.room_seat_number = room_seat_number;
            }

            public String getRoom_seat_voice_flg() {
                return room_seat_voice_flg;
            }

            public void setRoom_seat_voice_flg(String room_seat_voice_flg) {
                this.room_seat_voice_flg = room_seat_voice_flg;
            }

            public String getRoom_seat_open_flg() {
                return room_seat_open_flg;
            }

            public void setRoom_seat_open_flg(String room_seat_open_flg) {
                this.room_seat_open_flg = room_seat_open_flg;
            }

            public String getRoom_seat_count_down_duration() {
                return room_seat_count_down_duration;
            }

            public void setRoom_seat_count_down_duration(String room_seat_count_down_duration) {
                this.room_seat_count_down_duration = room_seat_count_down_duration;
            }

            public String getRoom_seat_heart_value() {
                return room_seat_heart_value;
            }

            public void setRoom_seat_heart_value(String room_seat_heart_value) {
                this.room_seat_heart_value = room_seat_heart_value;
            }
        }

        public static class RoomTeamBattlesValueBean {
            private int red_value;
            private int blue_value;

            public int getRed_value() {
                return red_value;
            }

            public void setRed_value(int red_value) {
                this.red_value = red_value;
            }

            public int getBlue_value() {
                return blue_value;
            }

            public void setBlue_value(int blue_value) {
                this.blue_value = blue_value;
            }
        }

        public static class NewCpBean{
            private String user_id;
            private String user_avatar;

            public String getUser_avatar() {
                return user_avatar;
            }

            public void setUser_avatar(String user_avatar) {
                this.user_avatar = user_avatar;
            }

            public String getUser_id() {
                return user_id;
            }

            public void setUser_id(String user_id) {
                this.user_id = user_id;
            }
        }
        public static class GiftBean{
            private String gift_id;
            private String gift_name;
            private String gift_logo;
            private String gift_coin;
            private String gift_number;
            private String gift_source;
            private String gift_mp4_source;
            private String gift_magical_source;
            private int single_duration;
            private String gift_score;
            public GiftBean() {
            }
            public GiftBean(String gift_id) {
                this.gift_id = gift_id;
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

            public String getGift_source() {
                return gift_source;
            }

            public void setGift_source(String gift_source) {
                this.gift_source = gift_source;
            }

            public String getGift_mp4_source() {
                return gift_mp4_source;
            }

            public void setGift_mp4_source(String gift_mp4_source) {
                this.gift_mp4_source = gift_mp4_source;
            }

            public String getGift_magical_source() {
                return gift_magical_source;
            }

            public void setGift_magical_source(String gift_magical_source) {
                this.gift_magical_source = gift_magical_source;
            }

            public int getSingle_duration() {
                return single_duration;
            }

            public void setSingle_duration(int single_duration) {
                this.single_duration = single_duration;
            }

            public String getGift_score() {
                return gift_score;
            }

            public void setGift_score(String gift_score) {
                this.gift_score = gift_score;
            }
        }

    }
}
