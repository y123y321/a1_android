package com.yuyin.live.room.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

import com.hn.library.utils.HnUtils;
import com.reslibrarytwo.bean.HnEnterRoomRedpacketBean;
import com.reslibrarytwo.bean.HnRoomWelcomeUserBean;
import com.reslibrarytwo.bean.TtRoomWaitNumBean;
import com.reslibrarytwo.model.BaseResponseModel;

import java.util.ArrayList;
import java.util.List;

/**
 */

public class TtEnterRoomMessageModel extends BaseResponseModel {


    /**
     * d : {"room_owner_info":{"user_id":"13","user_number":"1311111","user_nickname":"绥化的阿施","user_avatar":"","user_avatar_frame":"0","user_birth":"","user_gender":"unset","user_rich_level":"1","user_charm_level":"1","user_on_room_flg":"Y"},"room_id":"1","room_name":"我的小房间","room_number":"22011581","room_online_count":"0","room_background":"1","room_category":"normal","room_live_model":"auth","room_notice_word":"","room_notice_title":"","room_welcome_word":"","room_seat":[{"user_id":"13","user_nickname":"绥化的阿施","user_avatar":"","user_avatar_frame":"0","room_seat_number":"0","room_seat_voice_flg":"Y"}],"room_total_coin":"0","owner_flg":"Y","admin_flg":"N","collect_flg":"N","fast_chat":[{"fast_chat_content":"绥化的阿施"}]}
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean implements Parcelable {
        /**
         * room_owner_info : {"user_id":"13","user_number":"1311111","user_nickname":"绥化的阿施","user_avatar":"","user_avatar_frame":"0","user_birth":"","user_gender":"unset","user_rich_level":"1","user_charm_level":"1","user_on_room_flg":"Y"}
         * room_id : 1
         * room_name : 我的小房间
         * room_number : 22011581
         * room_online_count : 0
         * room_background : 1
         * room_category : normal
         * room_live_model : auth
         * room_notice_word :
         * room_notice_title :
         * room_welcome_word :
         * room_seat : [{"user_id":"13","user_nickname":"绥化的阿施","user_avatar":"","user_avatar_frame":"0","room_seat_number":"0","room_seat_voice_flg":"Y"}]
         * room_total_coin : 0
         * owner_flg : Y
         * admin_flg : N
         * collect_flg : N
         * fast_chat : [{"fast_chat_content":"绥化的阿施"}]
         */
        private boolean isFirstJoin = true;

        private RoomOwnerInfoBean room_owner_info;
        private String room_id;
        private String room_name;
        private String room_number;
        private int room_online_count;
        private String room_cover;
        private int room_background;
        private String room_category;
        private String room_live_model;
        private String room_notice_word;
        private String room_notice_title;
        private String room_welcome_word;
        private TtRoomWaitNumBean new_room_seat_wait_count;
        private String room_sign_flg;
        private String agora_token;
        private String zego_token;
        private int heart_gift_duration;
        private int fans_group_gift_duration;
        private String room_party_flg;
        private String inviteUserId;
        private String enterType;
        private String treasure_float_creen_time ;
        /**
         * 飘屏最低等级
         */
        private String user_enter_room_scroll_rich_level;
        private String user_enter_room_scroll_charm_level;

        private String first_recharge_reward_flg;
        private String first_recharge_reward_href;


        private String room_total_coin;
        private String room_total_rich;
        private int room_total_radio_guard;
        private String user_radio_guard_top_flg;//最高守护等级 允许值: '(普通用户)', 'gold(黄金守护)', 'silver(白银守护)', 'bronze(青铜守护)'
        private String collect_flg;
        private String wait_flg;//是否在等待
        private String new_wait_location;// boss(在等老板位)', 'ordinary(在等普通位)'
        private String room_auth_flg;//是否需要密码
        private String egg_open_flg;//是否开启金蛋功能
        private String room_heart_stat_open_flg;//是否开启金蛋功能
        private String system_notice;
        private String msg_show;
        private String user_role_flg;//允许值: 'normal(普通用户)', 'super_admin(超级管理员)', 'owner(房主)', 'admin(管理员)'
//        private String organization_flg;
        private String room_step = "0";//房间当前步骤  允许值: "0"
        private int room_step_duration;//心动选择剩余时间
        private int patted_count_down_duration;//心动选择剩余时间
        private int team_battles_duration;//团战时间
        private RoomTeamBattlesValueBean room_team_battles_value;//团战值

        public String getTreasure_float_creen_time() {
            return treasure_float_creen_time;
        }

        public void setTreasure_float_creen_time(String treasure_float_creen_time) {
            this.treasure_float_creen_time = treasure_float_creen_time;
        }

        public int getPatted_count_down_duration() {
            return patted_count_down_duration;
        }

        public void setPatted_count_down_duration(int patted_count_down_duration) {
            this.patted_count_down_duration = patted_count_down_duration;
        }

        private ShareBean share;
        private List<RoomSeatBean> room_seat;
        private List<FastChatBean> fast_chat;
        private List<CountDownListBean> count_down_list;
        private RoomFriendHatInfoBean room_friend_hat_info;
        private UserBean user;

        //红包
        private String rand_reward_id;
        private String rand_reward_end_duration;
        private String rand_reward_start_duration;
        private String week_rank_top_avatar;
        private OrderDemandBean order_demand;

        private String red_envelope_flg;
        private HnEnterRoomRedpacketBean red_envelope;

        private String top_recommend_room_flg = "N";//是特殊推荐房间
        private RoomHotInfoBean room_hot_info;
        private HnRoomWelcomeUserBean welcome_user;

        private String room_background_url;
        private String host_online_flg;//房主是否在线
        private String user_follow_flg;//是否关注房主 user_follow_flg
        private String on_live_flg;//是否开播中
        private long live_duration;//直播在线时长 秒
        private String can_use_seat_count;//当前房间可用麦位数
        private ArrayList<SeatConfig> seat_config;

        private NamingUserBean naming_user;//冠名信息

        private LikeCpBean like_cp;//cp信息

        private int enter_room_day_number = 0;//连续进房信息

        private RoomTopicBean room_topic;
        private String in_room_pk_flg;//房间是否有PK
        private String room_game_flg;//房间是否有互动玩法
        private String room_sound_effect_level ;//是否高音质  1高音质
        private String can_pk_flg;//PK是否开启
        private long say_hi_stay_duration;//页面停留时长触发打招呼
        private String is_certification_live;//是否认证主播
        private String host_seat_effects_source;//主持位特效框，如果有返回该字段则需要展示特效框
        private String room_background_img;//主持位特效框，如果有返回该字段则需要展示特效框
        private String room_background_source;//主持位特效框，如果有返回该字段则需要展示特效框
        private GameStatusBean game_status;
        private HnRoomPattedValueBean room_patted_info;

        public HnRoomPattedValueBean getRoom_patted_info() {
            return room_patted_info;
        }

        public void setRoom_patted_info(HnRoomPattedValueBean room_patted_info) {
            this.room_patted_info = room_patted_info;
        }

        public GameStatusBean getGame_status() {
            if(game_status==null)game_status=new GameStatusBean();
            return game_status;
        }

        public void setGame_status(GameStatusBean game_status) {
            this.game_status = game_status;
        }

        private String biding_count_down_duration;//拍卖厅剩余时间
        private BidingSet biding_set;//拍卖信息
        private HnRoomPattedValueBean room_intimacys;
        /** 中秋活动兔子加成时间窗口，单位为 Unix 秒。 */
        private long rabbit_start_time;
        private long rabbit_end_time;

        public String getBiding_count_down_duration() {
            return biding_count_down_duration;
        }

        public void setBiding_count_down_duration(String biding_count_down_duration) {
            this.biding_count_down_duration = biding_count_down_duration;
        }

        public BidingSet getBiding_set() {
            return biding_set;
        }

        public void setBiding_set(BidingSet biding_set) {
            this.biding_set = biding_set;
        }

        public HnRoomPattedValueBean getRoom_intimacys() {
            return room_intimacys;
        }

        public void setRoom_intimacys(HnRoomPattedValueBean room_intimacys) {
            this.room_intimacys = room_intimacys;
        }

        protected DBean(Parcel in) {
            isFirstJoin = in.readByte() != 0;
            room_owner_info = in.readParcelable(RoomOwnerInfoBean.class.getClassLoader());
            room_id = in.readString();
            room_name = in.readString();
            room_number = in.readString();
            room_online_count = in.readInt();
            room_cover = in.readString();
            room_background = in.readInt();
            room_category = in.readString();
            room_live_model = in.readString();
            room_notice_word = in.readString();
            room_notice_title = in.readString();
            room_welcome_word = in.readString();
            new_room_seat_wait_count = in.readParcelable(TtRoomWaitNumBean.class.getClassLoader());
            room_sign_flg = in.readString();
            agora_token = in.readString();
            zego_token = in.readString();
            heart_gift_duration = in.readInt();
            fans_group_gift_duration = in.readInt();
            room_party_flg = in.readString();
            inviteUserId = in.readString();
            enterType = in.readString();
            treasure_float_creen_time = in.readString();
            user_enter_room_scroll_rich_level = in.readString();
            user_enter_room_scroll_charm_level = in.readString();
            first_recharge_reward_flg = in.readString();
            first_recharge_reward_href = in.readString();
            room_total_coin = in.readString();
            room_total_rich = in.readString();
            room_total_radio_guard = in.readInt();
            user_radio_guard_top_flg = in.readString();
            collect_flg = in.readString();
            wait_flg = in.readString();
            new_wait_location = in.readString();
            room_auth_flg = in.readString();
            egg_open_flg = in.readString();
            room_heart_stat_open_flg = in.readString();
            system_notice = in.readString();
            msg_show = in.readString();
            user_role_flg = in.readString();
//            organization_flg = in.readString();
            room_step = in.readString();
            room_step_duration = in.readInt();
            patted_count_down_duration = in.readInt();
            team_battles_duration = in.readInt();
            room_team_battles_value = in.readParcelable(RoomTeamBattlesValueBean.class.getClassLoader());
            share = in.readParcelable(ShareBean.class.getClassLoader());
            room_seat = in.createTypedArrayList(RoomSeatBean.CREATOR);
            fast_chat = in.createTypedArrayList(FastChatBean.CREATOR);
            count_down_list = in.createTypedArrayList(CountDownListBean.CREATOR);
            room_friend_hat_info = in.readParcelable(RoomFriendHatInfoBean.class.getClassLoader());
            user = in.readParcelable(UserBean.class.getClassLoader());
            rand_reward_id = in.readString();
            rand_reward_end_duration = in.readString();
            rand_reward_start_duration = in.readString();
            week_rank_top_avatar = in.readString();
            order_demand = in.readParcelable(OrderDemandBean.class.getClassLoader());
            red_envelope_flg = in.readString();
            red_envelope = in.readParcelable(HnEnterRoomRedpacketBean.class.getClassLoader());
            top_recommend_room_flg = in.readString();
            room_hot_info = in.readParcelable(RoomHotInfoBean.class.getClassLoader());
            welcome_user = in.readParcelable(HnRoomWelcomeUserBean.class.getClassLoader());
            room_background_url = in.readString();
            host_online_flg = in.readString();
            user_follow_flg = in.readString();
            on_live_flg = in.readString();
            live_duration = in.readLong();
            can_use_seat_count = in.readString();
            seat_config = in.createTypedArrayList(SeatConfig.CREATOR);
            naming_user = in.readParcelable(NamingUserBean.class.getClassLoader());
            like_cp = in.readParcelable(LikeCpBean.class.getClassLoader());
            enter_room_day_number = in.readInt();
            room_topic = in.readParcelable(RoomTopicBean.class.getClassLoader());
            in_room_pk_flg = in.readString();
            room_game_flg = in.readString();
            room_sound_effect_level = in.readString();
            can_pk_flg = in.readString();
            say_hi_stay_duration = in.readLong();
            is_certification_live = in.readString();
            host_seat_effects_source = in.readString();
            room_background_img = in.readString();
            room_background_source = in.readString();
            game_status = in.readParcelable(GameStatusBean.class.getClassLoader());
            room_patted_info = in.readParcelable(HnRoomPattedValueBean.class.getClassLoader());
            biding_count_down_duration = in.readString();
            biding_set = in.readParcelable(BidingSet.class.getClassLoader());
            room_intimacys = in.readParcelable(HnRoomPattedValueBean.class.getClassLoader());
            rabbit_start_time = in.readLong();
            rabbit_end_time = in.readLong();
        }

        @Override
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeByte((byte) (isFirstJoin ? 1 : 0));
            dest.writeParcelable(room_owner_info, flags);
            dest.writeString(room_id);
            dest.writeString(room_name);
            dest.writeString(room_number);
            dest.writeInt(room_online_count);
            dest.writeString(room_cover);
            dest.writeInt(room_background);
            dest.writeString(room_category);
            dest.writeString(room_live_model);
            dest.writeString(room_notice_word);
            dest.writeString(room_notice_title);
            dest.writeString(room_welcome_word);
            dest.writeParcelable(new_room_seat_wait_count, flags);
            dest.writeString(room_sign_flg);
            dest.writeString(agora_token);
            dest.writeString(zego_token);
            dest.writeInt(heart_gift_duration);
            dest.writeInt(fans_group_gift_duration);
            dest.writeString(room_party_flg);
            dest.writeString(inviteUserId);
            dest.writeString(enterType);
            dest.writeString(treasure_float_creen_time);
            dest.writeString(user_enter_room_scroll_rich_level);
            dest.writeString(user_enter_room_scroll_charm_level);
            dest.writeString(first_recharge_reward_flg);
            dest.writeString(first_recharge_reward_href);
            dest.writeString(room_total_coin);
            dest.writeString(room_total_rich);
            dest.writeInt(room_total_radio_guard);
            dest.writeString(user_radio_guard_top_flg);
            dest.writeString(collect_flg);
            dest.writeString(wait_flg);
            dest.writeString(new_wait_location);
            dest.writeString(room_auth_flg);
            dest.writeString(egg_open_flg);
            dest.writeString(room_heart_stat_open_flg);
            dest.writeString(system_notice);
            dest.writeString(msg_show);
            dest.writeString(user_role_flg);
//            dest.writeString(organization_flg);
            dest.writeString(room_step);
            dest.writeInt(room_step_duration);
            dest.writeInt(patted_count_down_duration);
            dest.writeInt(team_battles_duration);
            dest.writeParcelable(room_team_battles_value, flags);
            dest.writeParcelable(share, flags);
            dest.writeTypedList(room_seat);
            dest.writeTypedList(fast_chat);
            dest.writeTypedList(count_down_list);
            dest.writeParcelable(room_friend_hat_info, flags);
            dest.writeParcelable(user, flags);
            dest.writeString(rand_reward_id);
            dest.writeString(rand_reward_end_duration);
            dest.writeString(rand_reward_start_duration);
            dest.writeString(week_rank_top_avatar);
            dest.writeParcelable(order_demand, flags);
            dest.writeString(red_envelope_flg);
            dest.writeParcelable(red_envelope, flags);
            dest.writeString(top_recommend_room_flg);
            dest.writeParcelable(room_hot_info, flags);
            dest.writeParcelable(welcome_user, flags);
            dest.writeString(room_background_url);
            dest.writeString(host_online_flg);
            dest.writeString(user_follow_flg);
            dest.writeString(on_live_flg);
            dest.writeLong(live_duration);
            dest.writeString(can_use_seat_count);
            dest.writeTypedList(seat_config);
            dest.writeParcelable(naming_user, flags);
            dest.writeParcelable(like_cp, flags);
            dest.writeInt(enter_room_day_number);
            dest.writeParcelable(room_topic, flags);
            dest.writeString(in_room_pk_flg);
            dest.writeString(room_game_flg);
            dest.writeString(room_sound_effect_level);
            dest.writeString(can_pk_flg);
            dest.writeLong(say_hi_stay_duration);
            dest.writeString(is_certification_live);
            dest.writeString(host_seat_effects_source);
            dest.writeString(room_background_img);
            dest.writeString(room_background_source);
            dest.writeParcelable(game_status, flags);
            dest.writeParcelable(room_patted_info, flags);
            dest.writeString(biding_count_down_duration);
            dest.writeParcelable(biding_set, flags);
            dest.writeParcelable(room_intimacys, flags);
            dest.writeLong(rabbit_start_time);
            dest.writeLong(rabbit_end_time);
        }

        @Override
        public int describeContents() {
            return 0;
        }

        public static final Creator<DBean> CREATOR = new Creator<DBean>() {
            @Override
            public DBean createFromParcel(Parcel in) {
                return new DBean(in);
            }

            @Override
            public DBean[] newArray(int size) {
                return new DBean[size];
            }
        };

        public String getRoom_background_img() {
            return room_background_img;
        }

        public void setRoom_background_img(String room_background_img) {
            this.room_background_img = room_background_img;
        }

        public String getRoom_background_source() {
            return room_background_source;
        }

        public void setRoom_background_source(String room_background_source) {
            this.room_background_source = room_background_source;
        }

        public String getEnterType() {
            return enterType;
        }

        public void setEnterType(String enterType) {
            this.enterType = enterType;
        }

        public String getHost_seat_effects_source() {
            return host_seat_effects_source;
        }

        public void setHost_seat_effects_source(String host_seat_effects_source) {
            this.host_seat_effects_source = host_seat_effects_source;
        }

        public String getIs_certification_live() {
            return is_certification_live;
        }

        public void setIs_certification_live(String is_certification_live) {
            this.is_certification_live = is_certification_live;
        }

        public long getRabbit_start_time() {
            return rabbit_start_time;
        }

        public void setRabbit_start_time(long rabbit_start_time) {
            this.rabbit_start_time = rabbit_start_time;
        }

        public long getRabbit_end_time() {
            return rabbit_end_time;
        }

        public void setRabbit_end_time(long rabbit_end_time) {
            this.rabbit_end_time = rabbit_end_time;
        }

        public int getFans_group_gift_duration() {
            return fans_group_gift_duration;
        }

        public void setFans_group_gift_duration(int fans_group_gift_duration) {
            this.fans_group_gift_duration = fans_group_gift_duration;
        }

        public long getSay_hi_stay_duration() {
            return say_hi_stay_duration;
        }

        public void setSay_hi_stay_duration(long say_hi_stay_duration) {
            this.say_hi_stay_duration = say_hi_stay_duration;
        }

        public String getCan_pk_flg() {
            return can_pk_flg;
        }

        public void setCan_pk_flg(String can_pk_flg) {
            this.can_pk_flg = can_pk_flg;
        }

        public String getIn_room_pk_flg() {
            return in_room_pk_flg;
        }

        public void setIn_room_pk_flg(String in_room_pk_flg) {
            this.in_room_pk_flg = in_room_pk_flg;
        }

        public String getRoom_game_flg() {
            return room_game_flg;
        }

        public void setRoom_game_flg(String room_game_flg) {
            this.room_game_flg = room_game_flg;
        }


        public String getRoom_sound_effect_level() {
            return room_sound_effect_level;
        }

        public void setRoom_sound_effect_level(String room_sound_effect_level) {
            this.room_sound_effect_level = room_sound_effect_level;
        }

        public int getTeam_battles_duration() {
            return team_battles_duration;
        }

        public void setTeam_battles_duration(int team_battles_duration) {
            this.team_battles_duration = team_battles_duration;
        }

        public RoomTopicBean getRoom_topic() {
            return room_topic;
        }

        public void setRoom_topic(RoomTopicBean room_topic) {
            this.room_topic = room_topic;
        }

        public int getEnter_room_day_number() {
            return enter_room_day_number;
        }

        public void setEnter_room_day_number(int enter_room_day_number) {
            this.enter_room_day_number = enter_room_day_number;
        }

        public LikeCpBean getLike_cp() {
            return like_cp;
        }

        public void setLike_cp(LikeCpBean like_cp) {
            this.like_cp = like_cp;
        }

        public NamingUserBean getNaming_user() {
            return naming_user;
        }

        public void setNaming_user(NamingUserBean naming_user) {
            this.naming_user = naming_user;
        }

        public ArrayList<SeatConfig> getSeat_config() {
            return seat_config;
        }

        public void setSeat_config(ArrayList<SeatConfig> seat_config) {
            this.seat_config = seat_config;
        }

        public String getUser_follow_flg() {
            return user_follow_flg;
        }

        public void setUser_follow_flg(String user_follow_flg) {
            this.user_follow_flg = user_follow_flg;
        }


        public String getCan_use_seat_count() {
            return can_use_seat_count;
        }

        public void setCan_use_seat_count(String can_use_seat_count) {
            this.can_use_seat_count = can_use_seat_count;
        }

        public String getHost_online_flg() {
            return host_online_flg;
        }

        public void setHost_online_flg(String host_online_flg) {
            this.host_online_flg = host_online_flg;
        }

        public String getOn_live_flg() {
            return on_live_flg;
        }

        public void setOn_live_flg(String on_live_flg) {
            this.on_live_flg = on_live_flg;
        }

        public String getRoom_background_url() {
            return room_background_url;
        }

        public void setRoom_background_url(String room_background_url) {
            this.room_background_url = room_background_url;
        }

        public long getLive_duration() {
            return live_duration;
        }

        public void setLive_duration(long live_duration) {
            this.live_duration = live_duration;
        }

        public HnRoomWelcomeUserBean getWelcome_user() {
            return welcome_user;
        }

        public void setWelcome_user(HnRoomWelcomeUserBean welcome_user) {
            this.welcome_user = welcome_user;
        }

        public String getInviteUserId() {
            return inviteUserId;
        }

        public void setInviteUserId(String inviteUserId) {
            this.inviteUserId = inviteUserId;
        }

        public RoomHotInfoBean getRoom_hot_info() {
            return room_hot_info;
        }

        public String getRoomHotInfoValue() {
            if (room_hot_info == null) {
                return "未上榜  0";
            }
            if (TextUtils.isEmpty(room_hot_info.hot_value) && TextUtils.isEmpty(room_hot_info.rank_index)){
                return "未上榜";
            }
            if (TextUtils.isEmpty(room_hot_info.hot_value) && !TextUtils.isEmpty(room_hot_info.rank_index)){
                return room_hot_info.rank_index;
            }
            if (TextUtils.isEmpty(room_hot_info.rank_index) && !TextUtils.isEmpty(room_hot_info.hot_value)){
                return HnUtils.setTwoPoints(room_hot_info.hot_value);
            }
            return room_hot_info.rank_index + "  " + HnUtils.setTwoPoints(room_hot_info.hot_value);
        }

        public void setRoom_hot_info(RoomHotInfoBean room_hot_info) {
            this.room_hot_info = room_hot_info;
        }

        public String getRoom_party_flg() {
            return room_party_flg;
        }

        public void setRoom_party_flg(String room_party_flg) {
            this.room_party_flg = room_party_flg;
        }

        public String getTop_recommend_room_flg() {
            return top_recommend_room_flg;
        }

        public int getHeart_gift_duration() {
            return heart_gift_duration;
        }

        public void setHeart_gift_duration(int heart_gift_duration) {
            this.heart_gift_duration = heart_gift_duration;
        }

        public void setTop_recommend_room_flg(String top_recommend_room_flg) {
            this.top_recommend_room_flg = top_recommend_room_flg;
        }

        public String getRed_envelope_flg() {
            return red_envelope_flg;
        }

        public void setRed_envelope_flg(String red_envelope_flg) {
            this.red_envelope_flg = red_envelope_flg;
        }

        public HnEnterRoomRedpacketBean getRed_envelope() {
            return red_envelope;
        }

        public void setRed_envelope(HnEnterRoomRedpacketBean red_envelope) {
            this.red_envelope = red_envelope;
        }

        public String getWeek_rank_top_avatar() {
            return week_rank_top_avatar;
        }

        public void setWeek_rank_top_avatar(String week_rank_top_avatar) {
            this.week_rank_top_avatar = week_rank_top_avatar;
        }

        public OrderDemandBean getOrder_demand() {
            return order_demand;
        }

        public void setOrder_demand(OrderDemandBean order_demand) {
            this.order_demand = order_demand;
        }

        public String getNew_wait_location() {
            return new_wait_location;
        }

        public void setNew_wait_location(String new_wait_location) {
            this.new_wait_location = new_wait_location;
        }

        public TtRoomWaitNumBean getNew_room_seat_wait_count() {
            if (new_room_seat_wait_count == null)
                new_room_seat_wait_count = new TtRoomWaitNumBean();
            return new_room_seat_wait_count;
        }

        public void setNew_room_seat_wait_count(TtRoomWaitNumBean new_room_seat_wait_count) {
            this.new_room_seat_wait_count = new_room_seat_wait_count;
        }

        public String getFirst_recharge_reward_flg() {
            return first_recharge_reward_flg;
        }

        public void setFirst_recharge_reward_flg(String first_recharge_reward_flg) {
            this.first_recharge_reward_flg = first_recharge_reward_flg;
        }

        public String getFirst_recharge_reward_href() {
            return first_recharge_reward_href;
        }

        public void setFirst_recharge_reward_href(String first_recharge_reward_href) {
            this.first_recharge_reward_href = first_recharge_reward_href;
        }

        public String getRoom_sign_flg() {
            return room_sign_flg;
        }

        public void setRoom_sign_flg(String room_sign_flg) {
            this.room_sign_flg = room_sign_flg;
        }

        public String getRand_reward_end_duration() {
            return rand_reward_end_duration;
        }

        public void setRand_reward_end_duration(String rand_reward_end_duration) {
            this.rand_reward_end_duration = rand_reward_end_duration;
        }

        public String getRand_reward_start_duration() {
            return rand_reward_start_duration;
        }

        public void setRand_reward_start_duration(String rand_reward_start_duration) {
            this.rand_reward_start_duration = rand_reward_start_duration;
        }

        public String getMsg_show() {
            return msg_show;
        }

        public void setMsg_show(String msg_show) {
            this.msg_show = msg_show;
        }

        public String getRand_reward_id() {
            return rand_reward_id;
        }

        public void setRand_reward_id(String rand_reward_id) {
            this.rand_reward_id = rand_reward_id;
        }


        public UserBean getUser() {
            return user;
        }

        public void setUser(UserBean user) {
            this.user = user;
        }

        public String getUser_radio_guard_top_flg() {
            return user_radio_guard_top_flg;
        }

        public void setUser_radio_guard_top_flg(String user_radio_guard_top_flg) {
            this.user_radio_guard_top_flg = user_radio_guard_top_flg;
        }

        public int getRoom_total_radio_guard() {
            return room_total_radio_guard;
        }

        public void setRoom_total_radio_guard(int room_total_radio_guard) {
            this.room_total_radio_guard = room_total_radio_guard;
        }

        public RoomFriendHatInfoBean getRoom_friend_hat_info() {
            return room_friend_hat_info;
        }

        public void setRoom_friend_hat_info(RoomFriendHatInfoBean room_friend_hat_info) {
            this.room_friend_hat_info = room_friend_hat_info;
        }

        public RoomTeamBattlesValueBean getRoom_team_battles_value() {
            return room_team_battles_value;
        }

        public void setRoom_team_battles_value(RoomTeamBattlesValueBean room_team_battles_value) {
            this.room_team_battles_value = room_team_battles_value;
        }

        public String getRoom_step() {
            if(TextUtils.isEmpty(room_step)){
                room_step="0";
            }
            return room_step;
        }

        public void setRoom_step(String room_step) {
            this.room_step = room_step;
        }

        public int getRoom_step_duration() {
            return room_step_duration;
        }

        public void setRoom_step_duration(int room_step_duration) {
            this.room_step_duration = room_step_duration;
        }

        public List<CountDownListBean> getCount_down_list() {
            return count_down_list;
        }

        public void setCount_down_list(List<CountDownListBean> count_down_list) {
            this.count_down_list = count_down_list;
        }

        public String getRoom_heart_stat_open_flg() {
            return room_heart_stat_open_flg;
        }

        public void setRoom_heart_stat_open_flg(String room_heart_stat_open_flg) {
            this.room_heart_stat_open_flg = room_heart_stat_open_flg;
        }

        public String getRoom_auth_flg() {
            return room_auth_flg;
        }

        public void setRoom_auth_flg(String room_auth_flg) {
            this.room_auth_flg = room_auth_flg;
        }

        public String getEgg_open_flg() {
            return egg_open_flg;
        }

        public void setEgg_open_flg(String egg_open_flg) {
            this.egg_open_flg = egg_open_flg;
        }

        public boolean isFirstJoin() {
            return isFirstJoin;
        }

        public void setFirstJoin(boolean firstJoin) {
            isFirstJoin = firstJoin;
        }

        public String getAgora_token() {
            return agora_token;
        }

        public void setAgora_token(String agora_token) {
            this.agora_token = agora_token;
        }

        public String getZego_token() {
            return zego_token;
        }

        public void setZego_token(String zego_token) {
            this.zego_token = zego_token;
        }

        public String getRoom_total_rich() {
            return room_total_rich;
        }

        public void setRoom_total_rich(String room_total_rich) {
            this.room_total_rich = room_total_rich;
        }

        public String getUser_role_flg() {
            return user_role_flg;
        }

        public void setUser_role_flg(String user_role_flg) {
            this.user_role_flg = user_role_flg;
        }


//        public String getOrganization_flg() {
//            return organization_flg;
//        }
//
//        public void setOrganization_flg(String organization_flg) {
//            this.organization_flg = organization_flg;
//        }

        public String getSystem_notice() {
            return system_notice;
        }

        public void setSystem_notice(String system_notice) {
            this.system_notice = system_notice;
        }

        public String getUser_enter_room_scroll_rich_level() {
            return user_enter_room_scroll_rich_level;
        }

        public void setUser_enter_room_scroll_rich_level(String user_enter_room_scroll_rich_level) {
            this.user_enter_room_scroll_rich_level = user_enter_room_scroll_rich_level;
        }

        public String getUser_enter_room_scroll_charm_level() {
            return user_enter_room_scroll_charm_level;
        }

        public void setUser_enter_room_scroll_charm_level(String user_enter_room_scroll_charm_level) {
            this.user_enter_room_scroll_charm_level = user_enter_room_scroll_charm_level;
        }


        public boolean getWait_flg() {
            if ("Y".equals(wait_flg)) {
                return true;
            } else {
                return false;
            }
        }

        public void setWait_flg(String wait_flg) {
            this.wait_flg = wait_flg;
        }

        public String getRoom_cover() {
            return room_cover;
        }

        public void setRoom_cover(String room_cover) {
            this.room_cover = room_cover;
        }

        public ShareBean getShare() {
            return share;
        }

        public void setShare(ShareBean share) {
            this.share = share;
        }


        public RoomOwnerInfoBean getRoom_owner_info() {
            return room_owner_info;
        }

        public void setRoom_owner_info(RoomOwnerInfoBean room_owner_info) {
            this.room_owner_info = room_owner_info;
        }

        public String getRoom_id() {
            return room_id;
        }

        public void setRoom_id(String room_id) {
            this.room_id = room_id;
        }

        public String getRoom_name() {
            return room_name;
        }

        public void setRoom_name(String room_name) {
            this.room_name = room_name;
        }

        public String getRoom_number() {
            return room_number;
        }

        public void setRoom_number(String room_number) {
            this.room_number = room_number;
        }

        public int getRoom_online_count() {
            return room_online_count;
        }

        public void setRoom_online_count(int room_online_count) {
            this.room_online_count = room_online_count;
        }

        public int getRoom_background() {
            return room_background;
        }

        public void setRoom_background(int room_background) {
            this.room_background = room_background;
        }

        public String getRoom_category() {
            return room_category;
        }

        public void setRoom_category(String room_category) {
            this.room_category = room_category;
        }

        public String getRoom_live_model() {
            return room_live_model;
        }

        public void setRoom_live_model(String room_live_model) {
            this.room_live_model = room_live_model;
        }

        public String getRoom_notice_word() {
            return room_notice_word;
        }

        public void setRoom_notice_word(String room_notice_word) {
            this.room_notice_word = room_notice_word;
        }

        public String getRoom_notice_title() {
            return room_notice_title;
        }

        public void setRoom_notice_title(String room_notice_title) {
            this.room_notice_title = room_notice_title;
        }

        public String getRoom_welcome_word() {
            return room_welcome_word;
        }

        public void setRoom_welcome_word(String room_welcome_word) {
            this.room_welcome_word = room_welcome_word;
        }

        public String getRoom_total_coin() {
            return room_total_coin;
        }

        public void setRoom_total_coin(String room_total_coin) {
            this.room_total_coin = room_total_coin;
        }


        public String getCollect_flg() {
            return collect_flg;
        }

        public void setCollect_flg(String collect_flg) {
            this.collect_flg = collect_flg;
        }

        public List<RoomSeatBean> getRoom_seat() {
            return room_seat;
        }

        public void setRoom_seat(List<RoomSeatBean> room_seat) {
            this.room_seat = room_seat;
        }

        public List<FastChatBean> getFast_chat() {
            return fast_chat;
        }

        public void setFast_chat(List<FastChatBean> fast_chat) {
            this.fast_chat = fast_chat;
        }

        public static class LikeCpBean implements Parcelable {
            private String cp_user_id;
            private String cp_user_name;
            private String cp_user_avatar;

            public LikeCpBean() {
            }

            public LikeCpBean(Parcel in) {
                cp_user_id = in.readString();
                cp_user_name = in.readString();
                cp_user_avatar = in.readString();
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(cp_user_id);
                dest.writeString(cp_user_name);
                dest.writeString(cp_user_avatar);
            }

            @Override
            public int describeContents() {
                return 0;
            }

            public static final Creator<LikeCpBean> CREATOR = new Creator<LikeCpBean>() {
                @Override
                public LikeCpBean createFromParcel(Parcel in) {
                    return new LikeCpBean(in);
                }

                @Override
                public LikeCpBean[] newArray(int size) {
                    return new LikeCpBean[size];
                }
            };

            public String getCp_user_id() {
                return cp_user_id;
            }

            public void setCp_user_id(String cp_user_id) {
                this.cp_user_id = cp_user_id;
            }

            public String getCp_user_name() {
                return cp_user_name;
            }

            public void setCp_user_name(String cp_user_name) {
                this.cp_user_name = cp_user_name;
            }

            public String getCp_user_avatar() {
                return cp_user_avatar;
            }

            public void setCp_user_avatar(String cp_user_avatar) {
                this.cp_user_avatar = cp_user_avatar;
            }
        }

        public static class SeatConfig implements Parcelable {

            private String charm_level_show;
            private int can_open_seat_number;
            private String can_open_seat_number_show;


            protected SeatConfig(Parcel in) {
                charm_level_show = in.readString();
                can_open_seat_number = in.readInt();
                can_open_seat_number_show = in.readString();
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(charm_level_show);
                dest.writeInt(can_open_seat_number);
                dest.writeString(can_open_seat_number_show);
            }

            @Override
            public int describeContents() {
                return 0;
            }

            public static final Creator<SeatConfig> CREATOR = new Creator<SeatConfig>() {
                @Override
                public SeatConfig createFromParcel(Parcel in) {
                    return new SeatConfig(in);
                }

                @Override
                public SeatConfig[] newArray(int size) {
                    return new SeatConfig[size];
                }
            };

            public String getCharm_level_show() {
                return charm_level_show;
            }

            public void setCharm_level_show(String charm_level_show) {
                this.charm_level_show = charm_level_show;
            }

            public int getCan_open_seat_number() {
                return can_open_seat_number;
            }

            public void setCan_open_seat_number(int can_open_seat_number) {
                this.can_open_seat_number = can_open_seat_number;
            }

            public String getCan_open_seat_number_show() {
                return can_open_seat_number_show;
            }

            public void setCan_open_seat_number_show(String can_open_seat_number_show) {
                this.can_open_seat_number_show = can_open_seat_number_show;
            }
        }

        public static class UserFollowFlg implements Parcelable {
            /**
             * :{
             * "user_follow_id":"527",
             * "user_id":"485",
             * "to_user_id":"437",
             * "user_follow_create_time":"1603274878",
             * "user_follow_update_time":"1603274878"
             * }
             */
            private String user_follow_id;
            private String user_id;
            private String to_user_id;
            private String user_follow_create_time;
            private String user_follow_update_time;

            protected UserFollowFlg(Parcel in) {
                user_follow_id = in.readString();
                user_id = in.readString();
                to_user_id = in.readString();
                user_follow_create_time = in.readString();
                user_follow_update_time = in.readString();
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(user_follow_id);
                dest.writeString(user_id);
                dest.writeString(to_user_id);
                dest.writeString(user_follow_create_time);
                dest.writeString(user_follow_update_time);
            }

            @Override
            public int describeContents() {
                return 0;
            }

            public static final Creator<UserFollowFlg> CREATOR = new Creator<UserFollowFlg>() {
                @Override
                public UserFollowFlg createFromParcel(Parcel in) {
                    return new UserFollowFlg(in);
                }

                @Override
                public UserFollowFlg[] newArray(int size) {
                    return new UserFollowFlg[size];
                }
            };

            public String getUser_follow_id() {
                return user_follow_id;
            }

            public void setUser_follow_id(String user_follow_id) {
                this.user_follow_id = user_follow_id;
            }

            public String getUser_id() {
                return user_id;
            }

            public void setUser_id(String user_id) {
                this.user_id = user_id;
            }

            public String getTo_user_id() {
                return to_user_id;
            }

            public void setTo_user_id(String to_user_id) {
                this.to_user_id = to_user_id;
            }

            public String getUser_follow_create_time() {
                return user_follow_create_time;
            }

            public void setUser_follow_create_time(String user_follow_create_time) {
                this.user_follow_create_time = user_follow_create_time;
            }

            public String getUser_follow_update_time() {
                return user_follow_update_time;
            }

            public void setUser_follow_update_time(String user_follow_update_time) {
                this.user_follow_update_time = user_follow_update_time;
            }
        }

        public static class GameStatusBean implements Parcelable {
            //         "mining_game_switch_open": "1","turntable_game_switch_open": "1", "eggs_game_switch_open": "1"
            private String mining_game_switch_open;
            private String turntable_game_switch_open;
            private String eggs_game_switch_open;
            private String forest_game_switch_0;
            private String mijinghanghai_game_switch_open;
            private String lasso_game_switch_open;
            private String spacetravel_game_switch_open;

            public boolean getSpacetravel_game_switch_open() {
                return "1".equals(spacetravel_game_switch_open);
            }

            public void setSpacetravel_game_switch_open(String spacetravel_game_switch_open) {
                this.spacetravel_game_switch_open = spacetravel_game_switch_open;
            }


            public boolean getLasso_game_switch_open() {
                return "1".equals(lasso_game_switch_open);
            }

            public void setLasso_game_switch_open(String lasso_game_switch_open) {
                this.lasso_game_switch_open = lasso_game_switch_open;
            }

            public boolean miningGameSwitchOpen(){
                return "1".equals(mining_game_switch_open);
            }
            public String getMining_game_switch_open() {
                return mining_game_switch_open;
            }

            public void setMining_game_switch_open(String mining_game_switch_open) {
                this.mining_game_switch_open = mining_game_switch_open;
            }

            public boolean turntableGameSwitchOpen(){
                return "1".equals(turntable_game_switch_open);
            }
            public String getTurntable_game_switch_open() {
                return turntable_game_switch_open;
            }

            public void setTurntable_game_switch_open(String turntable_game_switch_open) {
                this.turntable_game_switch_open = turntable_game_switch_open;
            }

            public boolean eggsGameSwitchOpen(){
                return "1".equals(eggs_game_switch_open);
            }
            public String getEggs_game_switch_open() {
                return eggs_game_switch_open;
            }

            public void setEggs_game_switch_open(String eggs_game_switch_open) {
                this.eggs_game_switch_open = eggs_game_switch_open;
            }

            public boolean getForest_game_switch_0() {
                return "1".equals(forest_game_switch_0);
            }

            public void setForest_game_switch_0(String forest_game_switch_0) {
                this.forest_game_switch_0 = forest_game_switch_0;
            }

            public void setMijinghanghai_game_switch_open(String mijinghanghai_game_switch_open) {
                this.mijinghanghai_game_switch_open = mijinghanghai_game_switch_open;
            }

            public boolean isMijinghanghaiOpen(){
                return "1".equals(mijinghanghai_game_switch_open);
            }

            @Override
            public int describeContents() {
                return 0;
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(this.mining_game_switch_open);
                dest.writeString(this.turntable_game_switch_open);
                dest.writeString(this.eggs_game_switch_open);
                dest.writeString(this.forest_game_switch_0);
                dest.writeString(this.mijinghanghai_game_switch_open);
                dest.writeString(this.lasso_game_switch_open);
                dest.writeString(this.spacetravel_game_switch_open);
            }

            public void readFromParcel(Parcel source) {
                this.mining_game_switch_open = source.readString();
                this.turntable_game_switch_open = source.readString();
                this.eggs_game_switch_open = source.readString();
                this.forest_game_switch_0 = source.readString();
                this.mijinghanghai_game_switch_open = source.readString();
                this.lasso_game_switch_open = source.readString();
                this.spacetravel_game_switch_open = source.readString();
            }

            public GameStatusBean() {
            }

            protected GameStatusBean(Parcel in) {
                this.mining_game_switch_open = in.readString();
                this.turntable_game_switch_open = in.readString();
                this.eggs_game_switch_open = in.readString();
                this.forest_game_switch_0 = in.readString();
                this.mijinghanghai_game_switch_open = in.readString();
                this.lasso_game_switch_open = in.readString();
                this.spacetravel_game_switch_open = in.readString();
            }

            public static final Creator<GameStatusBean> CREATOR = new Creator<GameStatusBean>() {
                @Override
                public GameStatusBean createFromParcel(Parcel source) {
                    return new GameStatusBean(source);
                }

                @Override
                public GameStatusBean[] newArray(int size) {
                    return new GameStatusBean[size];
                }
            };
        }
        public static class RoomOwnerInfoBean implements Parcelable {
            /**
             * user_id : 13
             * user_number : 1311111
             * user_nickname : 绥化的阿施
             * user_avatar :
             * user_avatar_frame : 0
             * user_birth :
             * user_gender : unset
             * user_rich_level : 1
             * user_charm_level : 1
             * user_on_room_flg : Y
             */

            private String user_id;
            private String user_number;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String user_avatar_frame;
            private String user_frame_source;
            private String user_sound_wave_source;
            private String user_birth;
            private String user_gender;
            private String user_rich_level;
            private String user_charm_level;
            private String user_on_room_flg;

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

            public String getUser_birth() {
                return user_birth;
            }

            public void setUser_birth(String user_birth) {
                this.user_birth = user_birth;
            }

            public String getUser_gender() {
                return user_gender;
            }

            public void setUser_gender(String user_gender) {
                this.user_gender = user_gender;
            }

            public String getUser_rich_level() {
                return user_rich_level;
            }

            public void setUser_rich_level(String user_rich_level) {
                this.user_rich_level = user_rich_level;
            }

            public String getUser_charm_level() {
                return user_charm_level;
            }

            public void setUser_charm_level(String user_charm_level) {
                this.user_charm_level = user_charm_level;
            }

            public String getUser_on_room_flg() {
                return user_on_room_flg;
            }

            public void setUser_on_room_flg(String user_on_room_flg) {
                this.user_on_room_flg = user_on_room_flg;
            }

            protected RoomOwnerInfoBean(Parcel in) {
                user_id = in.readString();
                user_number = in.readString();
                user_nickname = in.readString();
                user_colorful_nickname = (HnColorfulNicknameBean) in.readSerializable();
                user_avatar = in.readString();
                user_avatar_frame = in.readString();
                user_frame_source = in.readString();
                user_sound_wave_source = in.readString();
                user_birth = in.readString();
                user_gender = in.readString();
                user_rich_level = in.readString();
                user_charm_level = in.readString();
                user_on_room_flg = in.readString();
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(user_id);
                dest.writeString(user_number);
                dest.writeString(user_nickname);
                dest.writeSerializable(user_colorful_nickname);
                dest.writeString(user_avatar);
                dest.writeString(user_avatar_frame);
                dest.writeString(user_frame_source);
                dest.writeString(user_sound_wave_source);
                dest.writeString(user_birth);
                dest.writeString(user_gender);
                dest.writeString(user_rich_level);
                dest.writeString(user_charm_level);
                dest.writeString(user_on_room_flg);
            }

            @Override
            public int describeContents() {
                return 0;
            }

            public static final Creator<RoomOwnerInfoBean> CREATOR = new Creator<RoomOwnerInfoBean>() {
                @Override
                public RoomOwnerInfoBean createFromParcel(Parcel in) {
                    return new RoomOwnerInfoBean(in);
                }

                @Override
                public RoomOwnerInfoBean[] newArray(int size) {
                    return new RoomOwnerInfoBean[size];
                }
            };
        }

        public static class RoomSeatBean implements Parcelable {

            public RoomSeatBean() {
                this.user_id = "0";
            }

            public RoomSeatBean(String user_id, String user_avatar, String room_seat_number) {
                this.user_id = user_id;
                this.user_avatar = user_avatar;
                this.room_seat_number = room_seat_number;
            }

            public RoomSeatBean(String user_id, String user_avatar, String user_nickname, String room_seat_number) {
                this.user_id = user_id;
                this.user_avatar = user_avatar;
                this.room_seat_number = room_seat_number;
                this.user_nickname = user_nickname;
            }
            /**
             * user_id : 13
             * user_nickname : 绥化的阿施
             * user_avatar :
             * user_avatar_frame : 0
             * room_seat_number : 0
             * room_seat_voice_flg : Y
             */

            private String user_id = "0";
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_number;
            private String user_avatar;
            private String user_gender;
            private String user_avatar_frame;
            private String user_sound_wave_source;
            private String user_frame_source;
            private String user_hat_flg = "0";//帽子
            private String room_seat_number;
            private String room_seat_heart_value = "0";
            private int room_seat_count_down_duration = 0;
            private List<String> emojiEmojiIds = new ArrayList<>();
            private List<String> magicalUrls = new ArrayList<>();
            private String room_seat_voice_flg = "Y";//是否开了声音  服务器操作
            private String room_seat_open_flg = "Y";//位置是否被锁麦  服务器操作
            private String mine_seat_voice_flg = "Y";//是否开了声音 自己操作
            private String room_seat_like_number;//选择的心动用户

            private boolean isCp;//是否是cp
            private String is_last_month_super_user;
            private String user_avatar_frame_svga;
            public String getUser_avatar_frame_svga() {
                return user_avatar_frame_svga;
            }

            public void setUser_avatar_frame_svga(String user_avatar_frame_svga) {
                this.user_avatar_frame_svga = user_avatar_frame_svga;
            }

            public String getUser_number() {
                return user_number;
            }

            public void setUser_number(String user_number) {
                this.user_number = user_number;
            }

            public String getIs_last_month_super_user() {
                return is_last_month_super_user;
            }

            public void setIs_last_month_super_user(String is_last_month_super_user) {
                this.is_last_month_super_user = is_last_month_super_user;
            }

            public boolean isCp() {
                return isCp;
            }

            public void setCp(boolean cp) {
                isCp = cp;
            }

            public String getUser_sound_wave_source() {
                return user_sound_wave_source;
            }

            public void setUser_sound_wave_source(String user_sound_wave_source) {
                this.user_sound_wave_source = user_sound_wave_source;
            }

            public String getUser_frame_source() {
                return user_frame_source;
            }

            public void setUser_frame_source(String user_frame_source) {
                this.user_frame_source = user_frame_source;
            }

            private boolean check = false;

            public String getUser_hat_flg() {
                return user_hat_flg;
            }

            public void setUser_hat_flg(String user_hat_flg) {
                this.user_hat_flg = user_hat_flg;
            }

            public String getRoom_seat_like_number() {
                return room_seat_like_number;
            }

            public void setRoom_seat_like_number(String room_seat_like_number) {
                this.room_seat_like_number = room_seat_like_number;
            }



            public String getRoom_seat_heart_value() {
                return room_seat_heart_value;
            }

            public void setRoom_seat_heart_value(String room_seat_heart_value) {
                this.room_seat_heart_value = room_seat_heart_value;
            }

            public int getRoom_seat_count_down_duration() {
                return room_seat_count_down_duration;
            }

            public void setRoom_seat_count_down_duration(int room_seat_count_down_duration) {
                this.room_seat_count_down_duration = room_seat_count_down_duration;
            }


            public String getRoom_seat_open_flg() {
                return room_seat_open_flg;
            }

            public void setRoom_seat_open_flg(String room_seat_open_flg) {
                this.room_seat_open_flg = room_seat_open_flg;
            }

            public List<String> getEmojiEmojiIds() {
                return emojiEmojiIds;
            }

            public List<String> getMagicalUrls() {
                return magicalUrls;
            }


            public boolean isCheck() {
                return check;
            }

            public void setCheck(boolean check) {
                this.check = check;
            }

            public String getMine_seat_voice_flg() {
                return mine_seat_voice_flg;
            }

            public void setMine_seat_voice_flg(String mine_seat_voice_flg) {
                this.mine_seat_voice_flg = mine_seat_voice_flg;
            }

            public String getUser_gender() {
                return user_gender;
            }

            public void setUser_gender(String user_gender) {
                this.user_gender = user_gender;
            }

            public String getUser_id() {
                return user_id;
            }

            /**
             * 是否有用户
             *
             * @return
             */
            public boolean haveUser() {
                if (TextUtils.isEmpty(getUser_id()) || "0".equals(getUser_id())) {
                    return false;
                } else {
                    return true;
                }
            }

            public void setUser_id(String user_id) {
                this.user_id = user_id;
            }

            public String getUser_nickname() {
                if (TextUtils.isEmpty(user_nickname)) return "";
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
                if (TextUtils.isEmpty(room_seat_number)) return "0";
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

            @Override
            public int describeContents() {
                return 0;
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(this.user_id);
                dest.writeString(this.user_nickname);
                dest.writeSerializable(user_colorful_nickname);
                dest.writeString(this.user_number);
                dest.writeString(this.user_avatar);
                dest.writeString(this.user_gender);
                dest.writeString(this.user_avatar_frame);
                dest.writeString(this.user_sound_wave_source);
                dest.writeString(this.user_frame_source);
                dest.writeString(this.user_hat_flg);
                dest.writeString(this.room_seat_number);
                dest.writeString(this.room_seat_heart_value);
                dest.writeInt(this.room_seat_count_down_duration);
                dest.writeStringList(this.emojiEmojiIds);
                dest.writeStringList(this.magicalUrls);
                dest.writeString(this.room_seat_voice_flg);
                dest.writeString(this.room_seat_open_flg);
                dest.writeString(this.mine_seat_voice_flg);
                dest.writeString(this.room_seat_like_number);
                dest.writeByte(this.check ? (byte) 1 : (byte) 0);
                dest.writeString(this.is_last_month_super_user);
                dest.writeString(this.user_avatar_frame_svga);
            }

            protected RoomSeatBean(Parcel in) {
                this.user_id = in.readString();
                this.user_nickname = in.readString();
                user_colorful_nickname = (HnColorfulNicknameBean) in.readSerializable();
                this.user_number = in.readString();
                this.user_avatar = in.readString();
                this.user_gender = in.readString();
                this.user_avatar_frame = in.readString();
                this.user_sound_wave_source = in.readString();
                this.user_frame_source = in.readString();
                this.user_hat_flg = in.readString();
                this.room_seat_number = in.readString();
                this.room_seat_heart_value = in.readString();
                this.room_seat_count_down_duration = in.readInt();
                this.emojiEmojiIds = in.createStringArrayList();
                this.magicalUrls = in.createStringArrayList();
                this.room_seat_voice_flg = in.readString();
                this.room_seat_open_flg = in.readString();
                this.mine_seat_voice_flg = in.readString();
                this.room_seat_like_number = in.readString();
                this.check = in.readByte() != 0;
                this.is_last_month_super_user = in.readString();
                this.user_avatar_frame_svga = in.readString();
            }

            public static final Creator<RoomSeatBean> CREATOR = new Creator<RoomSeatBean>() {
                @Override
                public RoomSeatBean createFromParcel(Parcel source) {
                    return new RoomSeatBean(source);
                }

                @Override
                public RoomSeatBean[] newArray(int size) {
                    return new RoomSeatBean[size];
                }
            };
        }

        public static class FastChatBean implements Parcelable {
            /**
             * fast_chat_content : 绥化的阿施
             */

            private String fast_chat_content;

            public String getFast_chat_content() {
                return fast_chat_content;
            }

            public void setFast_chat_content(String fast_chat_content) {
                this.fast_chat_content = fast_chat_content;
            }

            @Override
            public int describeContents() {
                return 0;
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(this.fast_chat_content);
            }

            public FastChatBean() {
            }

            protected FastChatBean(Parcel in) {
                this.fast_chat_content = in.readString();
            }

            public static final Creator<FastChatBean> CREATOR = new Creator<FastChatBean>() {
                @Override
                public FastChatBean createFromParcel(Parcel source) {
                    return new FastChatBean(source);
                }

                @Override
                public FastChatBean[] newArray(int size) {
                    return new FastChatBean[size];
                }
            };
        }

        public static class ShareBean implements Parcelable {
            /**
             * fast_chat_content : 绥化的阿施
             */

            private String title;
            private String content;
            private String image;
            private String url;

            public String getTitle() {
                return title;
            }

            public void setTitle(String title) {
                this.title = title;
            }

            public String getContent() {
                return content;
            }

            public void setContent(String content) {
                this.content = content;
            }

            public String getImage() {
                return image;
            }

            public void setImage(String image) {
                this.image = image;
            }

            public String getUrl() {
                return url;
            }

            public void setUrl(String url) {
                this.url = url;
            }

            @Override
            public int describeContents() {
                return 0;
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(this.title);
                dest.writeString(this.content);
                dest.writeString(this.image);
                dest.writeString(this.url);
            }

            public ShareBean() {
            }

            protected ShareBean(Parcel in) {
                this.title = in.readString();
                this.content = in.readString();
                this.image = in.readString();
                this.url = in.readString();
            }

            public static final Creator<ShareBean> CREATOR = new Creator<ShareBean>() {
                @Override
                public ShareBean createFromParcel(Parcel source) {
                    return new ShareBean(source);
                }

                @Override
                public ShareBean[] newArray(int size) {
                    return new ShareBean[size];
                }
            };
        }

        public static class CountDownListBean implements Parcelable {
            private int duration;
            private String title;

            public String getTitle() {
                return title;
            }

            public void setTitle(String title) {
                this.title = title;
            }

            public int getDuration() {
                return duration;
            }

            public void setDuration(int duration) {
                this.duration = duration;
            }

            @Override
            public int describeContents() {
                return 0;
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeInt(this.duration);
                dest.writeString(this.title);
            }

            public CountDownListBean() {
            }

            protected CountDownListBean(Parcel in) {
                this.duration = in.readInt();
                this.title = in.readString();
            }

            public static final Creator<CountDownListBean> CREATOR = new Creator<CountDownListBean>() {
                @Override
                public CountDownListBean createFromParcel(Parcel source) {
                    return new CountDownListBean(source);
                }

                @Override
                public CountDownListBean[] newArray(int size) {
                    return new CountDownListBean[size];
                }
            };
        }

        public static class RoomTeamBattlesValueBean implements Parcelable {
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

            @Override
            public int describeContents() {
                return 0;
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeInt(this.red_value);
                dest.writeInt(this.blue_value);
            }

            public RoomTeamBattlesValueBean() {
            }

            protected RoomTeamBattlesValueBean(Parcel in) {
                this.red_value = in.readInt();
                this.blue_value = in.readInt();
            }

            public static final Creator<RoomTeamBattlesValueBean> CREATOR = new Creator<RoomTeamBattlesValueBean>() {
                @Override
                public RoomTeamBattlesValueBean createFromParcel(Parcel source) {
                    return new RoomTeamBattlesValueBean(source);
                }

                @Override
                public RoomTeamBattlesValueBean[] newArray(int size) {
                    return new RoomTeamBattlesValueBean[size];
                }
            };
        }

        public static class RoomFriendHatInfoBean implements Parcelable {
            private String male_hat_seat_number;
            private String male_hat_flg;
            private String female_hat_seat_number;
            private String female_hat_flg;

            public String getMale_hat_seat_number() {
                return male_hat_seat_number;
            }

            public void setMale_hat_seat_number(String male_hat_seat_number) {
                this.male_hat_seat_number = male_hat_seat_number;
            }

            public String getMale_hat_flg() {
                return male_hat_flg;
            }

            public void setMale_hat_flg(String male_hat_flg) {
                this.male_hat_flg = male_hat_flg;
            }

            public String getFemale_hat_seat_number() {
                return female_hat_seat_number;
            }

            public void setFemale_hat_seat_number(String female_hat_seat_number) {
                this.female_hat_seat_number = female_hat_seat_number;
            }

            public String getFemale_hat_flg() {
                return female_hat_flg;
            }

            public void setFemale_hat_flg(String female_hat_flg) {
                this.female_hat_flg = female_hat_flg;
            }

            @Override
            public int describeContents() {
                return 0;
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(this.male_hat_seat_number);
                dest.writeString(this.male_hat_flg);
                dest.writeString(this.female_hat_seat_number);
                dest.writeString(this.female_hat_flg);
            }

            public RoomFriendHatInfoBean() {
            }

            protected RoomFriendHatInfoBean(Parcel in) {
                this.male_hat_seat_number = in.readString();
                this.male_hat_flg = in.readString();
                this.female_hat_seat_number = in.readString();
                this.female_hat_flg = in.readString();
            }

            public static final Creator<RoomFriendHatInfoBean> CREATOR = new Creator<RoomFriendHatInfoBean>() {
                @Override
                public RoomFriendHatInfoBean createFromParcel(Parcel source) {
                    return new RoomFriendHatInfoBean(source);
                }

                @Override
                public RoomFriendHatInfoBean[] newArray(int size) {
                    return new RoomFriendHatInfoBean[size];
                }
            };
        }

        public static class UserBean implements Parcelable {
            private String user_mount;
            private String user_mount_source;
            private String user_mount_name;
            private String user_entrance_effects_source;

            public String getUser_entrance_effects_source() {
                return user_entrance_effects_source;
            }

            public void setUser_entrance_effects_source(String user_entrance_effects_source) {
                this.user_entrance_effects_source = user_entrance_effects_source;
            }

            public String getUser_mount() {
                return user_mount;
            }

            public void setUser_mount(String user_mount) {
                this.user_mount = user_mount;
            }

            public String getUser_mount_source() {
                return user_mount_source;
            }

            public void setUser_mount_source(String user_mount_source) {
                this.user_mount_source = user_mount_source;
            }

            public String getUser_mount_name() {
                return user_mount_name;
            }

            public void setUser_mount_name(String user_mount_name) {
                this.user_mount_name = user_mount_name;
            }

            @Override
            public int describeContents() {
                return 0;
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(this.user_mount);
                dest.writeString(this.user_mount_source);
                dest.writeString(this.user_mount_name);
                dest.writeString(this.user_entrance_effects_source);
            }

            public UserBean() {
            }

            protected UserBean(Parcel in) {
                this.user_mount = in.readString();
                this.user_mount_source = in.readString();
                this.user_mount_name = in.readString();
                this.user_entrance_effects_source = in.readString();
            }

            public static final Creator<UserBean> CREATOR = new Creator<UserBean>() {
                @Override
                public UserBean createFromParcel(Parcel source) {
                    return new UserBean(source);
                }

                @Override
                public UserBean[] newArray(int size) {
                    return new UserBean[size];
                }
            };
        }

        public static class OrderDemandBean implements Parcelable {
            private String id;
            private String user_id;
            private String skill_id;
            private String gender;
            private String min_price;
            private String max_price;
            private String remark;
            private String state;
            private String create_time;
            private String skill_name;
            private String accompany_type;
            private String skill_unit;

            protected OrderDemandBean(Parcel in) {
                id = in.readString();
                user_id = in.readString();
                skill_id = in.readString();
                gender = in.readString();
                min_price = in.readString();
                max_price = in.readString();
                remark = in.readString();
                state = in.readString();
                create_time = in.readString();
                skill_name = in.readString();
                accompany_type = in.readString();
                skill_unit = in.readString();
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(id);
                dest.writeString(user_id);
                dest.writeString(skill_id);
                dest.writeString(gender);
                dest.writeString(min_price);
                dest.writeString(max_price);
                dest.writeString(remark);
                dest.writeString(state);
                dest.writeString(create_time);
                dest.writeString(skill_name);
                dest.writeString(accompany_type);
                dest.writeString(skill_unit);
            }

            @Override
            public int describeContents() {
                return 0;
            }

            public static final Creator<OrderDemandBean> CREATOR = new Creator<OrderDemandBean>() {
                @Override
                public OrderDemandBean createFromParcel(Parcel in) {
                    return new OrderDemandBean(in);
                }

                @Override
                public OrderDemandBean[] newArray(int size) {
                    return new OrderDemandBean[size];
                }
            };

            public String getAccompany_type() {
                return accompany_type;
            }

            public void setAccompany_type(String accompany_type) {
                this.accompany_type = accompany_type;
            }

            public String getSkill_unit() {
                return skill_unit;
            }

            public void setSkill_unit(String skill_unit) {
                this.skill_unit = skill_unit;
            }

            public String getId() {
                return id;
            }

            public boolean haveId() {
                if (TextUtils.isEmpty(id) || "0".equals(id))
                    return false;
                else return true;
            }

            public void setId(String id) {
                this.id = id;
            }

            public String getUser_id() {
                return user_id;
            }

            public void setUser_id(String user_id) {
                this.user_id = user_id;
            }

            public String getSkill_id() {
                return skill_id;
            }

            public void setSkill_id(String skill_id) {
                this.skill_id = skill_id;
            }

            public String getGender() {
                return gender;
            }

            public void setGender(String gender) {
                this.gender = gender;
            }

            public String getMin_price() {
                return min_price;
            }

            public void setMin_price(String min_price) {
                this.min_price = min_price;
            }

            public String getMax_price() {
                return max_price;
            }

            public void setMax_price(String max_price) {
                this.max_price = max_price;
            }

            public String getRemark() {
                return remark;
            }

            public void setRemark(String remark) {
                this.remark = remark;
            }

            public String getState() {
                return state;
            }

            public void setState(String state) {
                this.state = state;
            }

            public String getCreate_time() {
                return create_time;
            }

            public void setCreate_time(String create_time) {
                this.create_time = create_time;
            }

            public String getSkill_name() {
                return skill_name;
            }

            public void setSkill_name(String skill_name) {
                this.skill_name = skill_name;
            }




            public OrderDemandBean() {
            }

        }

        public static class RoomHotInfoBean implements Parcelable {
            private String rank_index;
            private String hot_value;
            private String room_id;
            private String countdown;

            public RoomHotInfoBean() {
            }

            public RoomHotInfoBean(String rank_index, String hot_value) {
                this.rank_index = rank_index;
                this.hot_value = hot_value;
            }

            public String getCountdown() {
                return countdown;
            }

            public void setCountdown(String countdown) {
                this.countdown = countdown;
            }

            public String getRoom_id() {
                return room_id;
            }

            public void setRoom_id(String room_id) {
                this.room_id = room_id;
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

            @Override
            public int describeContents() {
                return 0;
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(this.rank_index);
                dest.writeString(this.hot_value);
                dest.writeString(this.room_id);
            }

            protected RoomHotInfoBean(Parcel in) {
                this.rank_index = in.readString();
                this.hot_value = in.readString();
                this.room_id = in.readString();
            }

            public static final Creator<RoomHotInfoBean> CREATOR = new Creator<RoomHotInfoBean>() {
                @Override
                public RoomHotInfoBean createFromParcel(Parcel source) {
                    return new RoomHotInfoBean(source);
                }

                @Override
                public RoomHotInfoBean[] newArray(int size) {
                    return new RoomHotInfoBean[size];
                }
            };
        }

        public static class NamingUserBean implements Parcelable {


            /**
             * room_id : 124
             * user_id : 0
             * user_number :
             * user_nickname :
             * user_avatar :
             */

            private String room_id;
            private String user_id;
            private String user_number;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;

            public NamingUserBean() {
            }

            protected NamingUserBean(Parcel in) {
                room_id = in.readString();
                user_id = in.readString();
                user_number = in.readString();
                user_nickname = in.readString();
                user_colorful_nickname = (HnColorfulNicknameBean) in.readSerializable();
                user_avatar = in.readString();
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(room_id);
                dest.writeString(user_id);
                dest.writeString(user_number);
                dest.writeString(user_nickname);
                dest.writeSerializable(user_colorful_nickname);
                dest.writeString(user_avatar);
            }

            @Override
            public int describeContents() {
                return 0;
            }

            public static final Creator<NamingUserBean> CREATOR = new Creator<NamingUserBean>() {
                @Override
                public NamingUserBean createFromParcel(Parcel in) {
                    return new NamingUserBean(in);
                }

                @Override
                public NamingUserBean[] newArray(int size) {
                    return new NamingUserBean[size];
                }
            };

            public String getRoom_id() {
                return room_id;
            }

            public void setRoom_id(String room_id) {
                this.room_id = room_id;
            }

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

        public static class RoomTopicBean implements Parcelable {
            private UserBean user;
            private List<TopicBean> topic;

            private String room_topic_status;
            private String wait_chat_count;

            protected RoomTopicBean(Parcel in) {
                user = in.readParcelable(UserBean.class.getClassLoader());
                topic = in.createTypedArrayList(TopicBean.CREATOR);
                room_topic_status = in.readString();
                wait_chat_count = in.readString();
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeParcelable(user, flags);
                dest.writeTypedList(topic);
                dest.writeString(room_topic_status);
                dest.writeString(wait_chat_count);
            }

            @Override
            public int describeContents() {
                return 0;
            }

            public static final Creator<RoomTopicBean> CREATOR = new Creator<RoomTopicBean>() {
                @Override
                public RoomTopicBean createFromParcel(Parcel in) {
                    return new RoomTopicBean(in);
                }

                @Override
                public RoomTopicBean[] newArray(int size) {
                    return new RoomTopicBean[size];
                }
            };

            public UserBean getUser() {
                return user;
            }

            public void setUser(UserBean user) {
                this.user = user;
            }

            public List<TopicBean> getTopic() {
                return topic;
            }

            public void setTopic(List<TopicBean> topic) {
                this.topic = topic;
            }

            public String getRoom_topic_status() {
                return room_topic_status;
            }

            public void setRoom_topic_status(String room_topic_status) {
                this.room_topic_status = room_topic_status;
            }

            public String getWait_chat_count() {
                return wait_chat_count;
            }

            public void setWait_chat_count(String wait_chat_count) {
                this.wait_chat_count = wait_chat_count;
            }

            public static class TopicBean implements Parcelable {
                /**
                 * room_topic_id : 4
                 * room_topic_category_id : 1
                 * room_topic_content : 对玩柚房表白并发到动态
                 * room_topic_category_title : 真心话大冒险
                 */

                private String room_topic_id;
                private String room_topic_category_id;
                private String room_topic_content;
                private String room_topic_category_title;

                public TopicBean() {
                }

                protected TopicBean(Parcel in) {
                    room_topic_id = in.readString();
                    room_topic_category_id = in.readString();
                    room_topic_content = in.readString();
                    room_topic_category_title = in.readString();
                }

                @Override
                public void writeToParcel(Parcel dest, int flags) {
                    dest.writeString(room_topic_id);
                    dest.writeString(room_topic_category_id);
                    dest.writeString(room_topic_content);
                    dest.writeString(room_topic_category_title);
                }

                @Override
                public int describeContents() {
                    return 0;
                }

                public static final Creator<TopicBean> CREATOR = new Creator<TopicBean>() {
                    @Override
                    public TopicBean createFromParcel(Parcel in) {
                        return new TopicBean(in);
                    }

                    @Override
                    public TopicBean[] newArray(int size) {
                        return new TopicBean[size];
                    }
                };

                public String getRoom_topic_id() {
                    return room_topic_id;
                }

                public void setRoom_topic_id(String room_topic_id) {
                    this.room_topic_id = room_topic_id;
                }

                public String getRoom_topic_category_id() {
                    return room_topic_category_id;
                }

                public void setRoom_topic_category_id(String room_topic_category_id) {
                    this.room_topic_category_id = room_topic_category_id;
                }

                public String getRoom_topic_content() {
                    return room_topic_content;
                }

                public void setRoom_topic_content(String room_topic_content) {
                    this.room_topic_content = room_topic_content;
                }

                public String getRoom_topic_category_title() {
                    return room_topic_category_title;
                }

                public void setRoom_topic_category_title(String room_topic_category_title) {
                    this.room_topic_category_title = room_topic_category_title;
                }
            }

            public static class UserBean implements Parcelable {
                /**
                 * user_id : 429
                 * user_number : 66759937
                 * user_nickname : 429
                 * user_avatar : https://tiantong-1259630769.image.myqcloud.com/static/sex1.png
                 */

                private String user_id;
                private String user_number;
                private String user_nickname;
                private HnColorfulNicknameBean user_colorful_nickname;
                private String user_avatar;

                public UserBean() {
                }

                protected UserBean(Parcel in) {
                    user_id = in.readString();
                    user_number = in.readString();
                    user_nickname = in.readString();
                    user_colorful_nickname = (HnColorfulNicknameBean) in.readSerializable();
                    user_avatar = in.readString();
                }

                public static final Creator<UserBean> CREATOR = new Creator<UserBean>() {
                    @Override
                    public UserBean createFromParcel(Parcel in) {
                        return new UserBean(in);
                    }

                    @Override
                    public UserBean[] newArray(int size) {
                        return new UserBean[size];
                    }
                };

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

                @Override
                public int describeContents() {
                    return 0;
                }

                @Override
                public void writeToParcel(Parcel dest, int flags) {
                    dest.writeString(user_id);
                    dest.writeString(user_number);
                    dest.writeString(user_nickname);
                    dest.writeSerializable(user_colorful_nickname);
                    dest.writeString(user_avatar);
                }
            }
        }


        public DBean() {
        }
    }
}
