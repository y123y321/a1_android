package com.yuyin.live.room.entity;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.text.TextUtils;

import com.reslibrarytwo.bean.FuserBean;
import com.reslibrarytwo.bean.HnRoomWelcomeUserBean;
import com.reslibrarytwo.model.HnRoomIntimacyRelationModel;
import com.yuyin.live.room.model.BidingSet;
import com.yuyin.live.room.model.HnRoomPattedGxResultModel;
import com.yuyin.live.room.model.HnRoomPattedValueBean;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;
import com.reslibrarytwo.bean.TtRoomWaitNumBean;

import java.io.Serializable;
import java.util.List;

/**
 * 房间IM消息类
 */

public class HnRoomImMsgEntity {


    /**
     * type : add_room_seat
     * msg :
     * data : {"seat_number":"1","action_user_id":"1","fuser":{"user_id":"100","user_avatar":"","user_avatar_frame":"1","user_charm_level":"1","user_rich_level":"1","user_nickname":"1111","user_is_member":"N","user_gender":"male","user_birth":"1997-05-21"}}
     */

    private String type;
    private String msg;
    /** 服务端发送时间，部分自定义活动消息使用 Unix 秒时间戳。 */
    private Long time;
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

    public long getTime() {
        return time == null ? 0L : time;
    }

    public void setTime(long time) {
        this.time = time;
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
        private String room_name;
        private String room_cover;
        private int room_background;
        private String room_live_model;
        private String room_open_flg;
        private String room_auth_flg;
        private String room_category;
        private int room_online_count;
        private String user_role_flg;//用户角色
        private String emoticon_id;
        private String seat_emoticon_gif;
        private String room_forbidden_flg;//是否被禁用
        private String room_heart_stat_open_flg;

        /**
         * 更换座位
         */
        private String old_seat_number;
        private String new_seat_number;
        private String seat_number;
        private String action_user_id;
        private String action_flg;
        private String open_flg;//是否打开锁麦

        /**
         * 公告
         */
        private String room_notice_word;
        private String room_notice_title;

        /**
         * 礼物
         */
        private String gift_id;
        private String gift_name;
        private String gift_logo;
        private String gift_number;
        private String gift_num;
        private String gift_coin;
        private String gift_source;
        private String special_gift_json_url;
        private String floatUrl;
        private int single_duration = 100;
        private String room_total_rich;
        private String  week_rank_top_avatar;
        private List<GiftListBean> gift_list;

        private String treasure_icon;
        private String treasure_name;
        private String treasure_number;

        private List<UserListBean> user_list;
        private List<TtEnterRoomMessageModel.DBean.RoomSeatBean> room_seat;
        private HnRoomPattedValueBean room_intimacys;
        private BidingSet biding_set;
        private String info;
        /**
         * 倒计时
         */
        private String count_down_open_flg;
        private int count_down_second;

        /**
         * 其他
         */
        private String user_id;
        private String is_all_notice;//是否全服广播进房
        private String user_nickname;
        private HnColorfulNicknameBean user_colorful_nickname;
        /**
         * 上麦
         */
        private String wait_user_id;//等待用户中的用户id
        private int wait_number;
        private TtRoomWaitNumBean new_wait_count;

        public HnRoomPattedValueBean getRoom_patted_info() {
            return room_patted_info;
        }


        public String getInfo() {
            return info;
        }

        public void setInfo(String info) {
            this.info = info;
        }

        public void setRoom_patted_info(HnRoomPattedValueBean room_patted_info) {
            this.room_patted_info = room_patted_info;
        }

        private HnRoomPattedValueBean room_patted_info;
        /**
         * 麦序声音变化
         */
        private String room_seat_voice_flg;//是否开麦
        /**
         * 离开房间
         */
        private String seat_flg;//是否有座位修改 Y 有修改
        private String seat_wait_flg;//是否有上麦排队修改 Y 有修改
        private String seat_wait_category;//是否有上麦排队修改 Y 有修改
        /**
         * 拉黑、踢出房间
         */
        private String action_black_flg; //踢出房间 加一个字段 Y 和N  Y 为黑名单

        /**
         * 公屏消息
         */
        private String content;//发送内容
        private String color_word;//需要使用指定颜色的文字
        private String word_color;//文字颜色
        private String content_type;
        private String user_radio_guard_top_flg;

        /**
         * 相亲
         */
        private String room_step = "0";//步骤


        private int duration;
        private String like_seat_number;//心动麦序
        private List<SuccessListBean> success_list;//公布心动

        private RoomTeamBattlesValueBean room_team_battles_value;

        private List<SuccessTeamBean> success_team;
        private String result_flg;

        /**
         * 批量下麦
         */
        private List<LeaveSeatNumberListBean> leave_seat_number_list;

        /**
         * 团战相亲帽子
         */
        private TtEnterRoomMessageModel.DBean.RoomFriendHatInfoBean room_friend_hat_info;

        /**
         * 守护
         * "guard_category": "gold",
         * "room_total_radio_guard": 100,
         */

        private String guard_user_id;
        private String guard_user_nickname;
        private String guard_category;
        private int room_total_radio_guard = 0;

        private FuserBean fuser;

        private String invite_user_id;
        private String invite_user_nickname;
        private String invite_user_gender;
        /**
         * 派单消息
         */
        private String id;
        private String skill_name;
        private String skill_id;
        private String gender;
        private String min_price;
        private String max_price;
        private String remark;
        private String state;

        private String category;

        /** 碎片集换限时加成消息字段。 */
        private String event;
        private String channel;
        private Integer activity_id;
        private String activity_code;
        private String activity_name;
        private Long boost_event_id;
        private String boost_name;
        private Long end_time;
        private Long rabbit_start_time;
        private Long rabbit_end_time;
        private Long remaining_seconds;
        private Double multiplier;
        private String progress_title;

        /** Fragment collection drop payload fields retained by buffered IM dispatch. */
        private Long event_id;
        private Integer drop_count;
        private List<com.yuyin.live.room.model.HnFragmentCollectDropMessage.DropBean> drops;
        private List<com.yuyin.live.room.model.HnFragmentCollectDropMessage.FragmentBean> fragments;
        private List<com.yuyin.live.room.model.HnFragmentCollectDropMessage.PoolBean> pools;

        public Long getRabbit_start_time() {
            return rabbit_start_time;
        }

        public Long getRabbit_end_time() {
            return rabbit_end_time;
        }

        public Long getEvent_id() {
            return event_id;
        }

        public Integer getDrop_count() {
            return drop_count;
        }

        public List<com.yuyin.live.room.model.HnFragmentCollectDropMessage.DropBean> getDrops() {
            return drops;
        }

        public List<com.yuyin.live.room.model.HnFragmentCollectDropMessage.FragmentBean> getFragments() {
            return fragments;
        }

        public List<com.yuyin.live.room.model.HnFragmentCollectDropMessage.PoolBean> getPools() {
            return pools;
        }


        private String t_id;
        private String start_time;
        private String get_type;
        private String get_user_id;
        private String get_user_nickname;
        private String to_user_id;
        private String to_user_avatar;
        private String to_user_nickname;


        private String rank_index;
        private String hot_value;
        private String countdown;
        private int change_number;

        private String send_gift_text;

        private HnRoomWelcomeUserBean welcome_user;

        private int enter_room_day_number;
        /**
         * PK
         */
        private int room_pk_step;//PK步骤
        private String change_category;//0 是自己 1是对方
        private String pk_value;//PK值
        private String pk_room_name;
        private List<HnRoomImPkEntity.DataBean.RoomThreeAvatar> send_gift_avatar;

        private String msg;//金蛋推送文案
        private int wait_count;

        private TtEnterRoomMessageModel.DBean.RoomHotInfoBean room_hot_value;
        private String change_room_host_value_flg;//是否房间热度进行改变
        private String live_status;

        /**
         * 粉丝团
         */
        private String fans_num;
        private String current_level;
        private String nameplate_level;

        //麦上表情推送新增
        private String user_avatar;
        private String user_title_source;
        private String user_gender;
        private String user_rich_level;
        private String user_show_new;
        private String user_number;
        private String user_charm_level;
        private String user_nobility_source;

        private String fans_group_user_level;
        private String fans_group_name;

        private String room_rank;//直播房房间排名

        private String title;
        private String btn_text;

        private String skill_unit;
        private String accompany_type;
        private String host_seat_effects_source;
        private String room_background_img;
        private String room_background_source;
        private String user_bubble_source;

        public String getUser_bubble_source() {
            return user_bubble_source;
        }

        public void setUser_bubble_source(String user_bubble_source) {
            this.user_bubble_source = user_bubble_source;
        }

        public String getDraw_info() {
            return draw_info;
        }

        public void setDraw_info(String draw_info) {
            this.draw_info = draw_info;
        }

        private String draw_info;


        public List<UsersBean> getWin_user() {
            return win_user;
        }

        public void setWin_user(List<UsersBean> win_user) {
            this.win_user = win_user;
        }

        private List<UsersBean> win_user;
        private HnIntimacyRelationEnterNotifyEntity intimacy_relation_enter_notify;//亲密关系进房通知，空字符串则不处理
        private HnRoomIntimacyRelationModel intimacy_relation;

        private String enter_room_notify;
        private String is_last_month_super_user; //是否是上月超豪用户；Y或N
        private HnRoomPattedGxResultModel.Dbean bind_info;

        public HnRoomPattedGxResultModel.Dbean getBind_info() {
            return bind_info;
        }

        public void setBind_info(HnRoomPattedGxResultModel.Dbean bind_info) {
            this.bind_info = bind_info;
        }

        public int getDuration() {
            return duration;
        }

        public void setDuration(int duration) {
            this.duration = duration;
        }

        public String getIs_last_month_super_user() {
            return is_last_month_super_user;
        }

        public void setIs_last_month_super_user(String is_last_month_super_user) {
            this.is_last_month_super_user = is_last_month_super_user;
        }

        public HnIntimacyRelationEnterNotifyEntity getIntimacy_relation_enter_notify() {
            return intimacy_relation_enter_notify;
        }

        public void setIntimacy_relation_enter_notify(HnIntimacyRelationEnterNotifyEntity intimacy_relation_enter_notify) {
            this.intimacy_relation_enter_notify = intimacy_relation_enter_notify;
        }

        public String getEnter_room_notify() {
            return enter_room_notify;
        }

        public void setEnter_room_notify(String enter_room_notify) {
            this.enter_room_notify = enter_room_notify;
        }

        public HnRoomIntimacyRelationModel getIntimacy_relation() {
            return intimacy_relation;
        }

        public void setIntimacy_relation(HnRoomIntimacyRelationModel intimacy_relation) {
            this.intimacy_relation = intimacy_relation;
        }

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

        private String user_agent_category;//渠道 1 2 3

        public String getIs_all_notice() {
            return is_all_notice;
        }

        public void setIs_all_notice(String is_all_notice) {
            this.is_all_notice = is_all_notice;
        }

        public String getHost_seat_effects_source() {
            return host_seat_effects_source;
        }

        public void setHost_seat_effects_source(String host_seat_effects_source) {
            this.host_seat_effects_source = host_seat_effects_source;
        }

        public String getCountdown() {
            return countdown;
        }

        public void setCountdown(String countdown) {
            this.countdown = countdown;
        }

        public String getUser_agent_category() {
            return user_agent_category;
        }

        public void setUser_agent_category(String user_agent_category) {
            this.user_agent_category = user_agent_category;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getBtn_text() {
            return btn_text;
        }

        public void setBtn_text(String btn_text) {
            this.btn_text = btn_text;
        }

        public String getRoom_rank() {
            return room_rank;
        }

        public void setRoom_rank(String room_rank) {
            this.room_rank = room_rank;
        }

        public String getSkill_unit() {
            return skill_unit;
        }

        public void setSkill_unit(String skill_unit) {
            this.skill_unit = skill_unit;
        }

        public String getAccompany_type() {
            return accompany_type;
        }

        public void setAccompany_type(String accompany_type) {
            this.accompany_type = accompany_type;
        }

        public String getFans_group_user_level() {
            return fans_group_user_level;
        }

        public void setFans_group_user_level(String fans_group_user_level) {
            this.fans_group_user_level = fans_group_user_level;
        }

        public String getFans_group_name() {
            return fans_group_name;
        }

        public void setFans_group_name(String fans_group_name) {
            this.fans_group_name = fans_group_name;
        }

        public String getNameplate_level() {
            return nameplate_level;
        }

        public void setNameplate_level(String nameplate_level) {
            this.nameplate_level = nameplate_level;
        }

        public String getCurrent_level() {
            return current_level;
        }

        public void setCurrent_level(String current_level) {
            this.current_level = current_level;
        }

        public String getUser_nobility_source() {
            return user_nobility_source;
        }

        public void setUser_nobility_source(String user_nobility_source) {
            this.user_nobility_source = user_nobility_source;
        }

        public String getUser_charm_level() {
            return user_charm_level;
        }

        public void setUser_charm_level(String user_charm_level) {
            this.user_charm_level = user_charm_level;
        }

        public String getUser_number() {
            return user_number;
        }

        public void setUser_number(String user_number) {
            this.user_number = user_number;
        }

        public boolean getUserShowNew() {
            if ("Y".equals(user_show_new))
                return true;
            return false;
        }

        public String getUser_show_new() {
            return user_show_new;
        }

        public void setUser_show_new(String user_show_new) {
            this.user_show_new = user_show_new;
        }

        public String getUser_rich_level() {
            return user_rich_level;
        }

        public void setUser_rich_level(String user_rich_level) {
            this.user_rich_level = user_rich_level;
        }

        public String getUser_gender() {
            return user_gender;
        }

        public void setUser_gender(String user_gender) {
            this.user_gender = user_gender;
        }

        public String getUser_title_source() {
            return user_title_source;
        }

        public void setUser_title_source(String user_title_source) {
            this.user_title_source = user_title_source;
        }

        public String getUser_avatar() {
            return user_avatar;
        }

        public void setUser_avatar(String user_avatar) {
            this.user_avatar = user_avatar;
        }

        public String getGift_num() {
            return gift_num;
        }

        public void setGift_num(String gift_num) {
            this.gift_num = gift_num;
        }

        public String getFans_num() {
            return fans_num;
        }

        public void setFans_num(String fans_num) {
            this.fans_num = fans_num;
        }

        public int getWait_count() {
            return wait_count;
        }

        public void setWait_count(int wait_count) {
            this.wait_count = wait_count;
        }

        public String getLive_status() {
            return live_status;
        }

        public void setLive_status(String live_status) {
            this.live_status = live_status;
        }

        public List<HnRoomImPkEntity.DataBean.RoomThreeAvatar> getSend_gift_avatar() {
            return send_gift_avatar;
        }

        public void setSend_gift_avatar(List<HnRoomImPkEntity.DataBean.RoomThreeAvatar> send_gift_avatar) {
            this.send_gift_avatar = send_gift_avatar;
        }

        public String getChange_room_host_value_flg() {
            return change_room_host_value_flg;
        }

        public void setChange_room_host_value_flg(String change_room_host_value_flg) {
            this.change_room_host_value_flg = change_room_host_value_flg;
        }

        public TtEnterRoomMessageModel.DBean.RoomHotInfoBean getRoom_hot_value() {
            return room_hot_value;
        }

        public void setRoom_hot_value(TtEnterRoomMessageModel.DBean.RoomHotInfoBean room_hot_value) {
            this.room_hot_value = room_hot_value;
        }

        public String getMsg() {
            return msg;
        }

        public void setMsg(String msg) {
            this.msg = msg;
        }

        public String getPk_room_name() {
            return pk_room_name;
        }

        public void setPk_room_name(String pk_room_name) {
            this.pk_room_name = pk_room_name;
        }

        /**
         * 是否是自己房间PK值变化
         * @return
         */
        public boolean getMyRoomPKValueChange() {
            return "0".endsWith(change_category);
        }

        public void setChange_category(String change_category) {
            this.change_category = change_category;
        }

        public String getPk_value() {
            return pk_value;
        }

        public void setPk_value(String pk_value) {
            this.pk_value = pk_value;
        }

        public int getRoom_pk_step() {
            return room_pk_step;
        }

        public void setRoom_pk_step(int room_pk_step) {
            this.room_pk_step = room_pk_step;
        }

        public String getColor_word() {
            return color_word;
        }

        public void setColor_word(String color_word) {
            this.color_word = color_word;
        }

        public String getWord_color() {
            return word_color;
        }

        public void setWord_color(String word_color) {
            this.word_color = word_color;
        }

        public String getContent_type() {
            return content_type;
        }

        public void setContent_type(String content_type) {
            this.content_type = content_type;
        }

        public int getEnter_room_day_number() {
            return enter_room_day_number;
        }

        public void setEnter_room_day_number(int enter_room_day_number) {
            this.enter_room_day_number = enter_room_day_number;
        }

        public String getSend_gift_text() {
            return send_gift_text;
        }

        public void setSend_gift_text(String send_gift_text) {
            this.send_gift_text = send_gift_text;
        }

        public String getFloatUrl() {
            return floatUrl;
        }

        public void setFloatUrl(String floatUrl) {
            this.floatUrl = floatUrl;
        }

        public HnRoomWelcomeUserBean getWelcome_user() {
            return welcome_user;
        }

        public void setWelcome_user(HnRoomWelcomeUserBean welcome_user) {
            this.welcome_user = welcome_user;
        }

        public int getChange_number() {
            return change_number;
        }

        public void setChange_number(int change_number) {
            this.change_number = change_number;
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

        public String getTo_user_avatar() {
            return to_user_avatar;
        }

        public void setTo_user_avatar(String to_user_avatar) {
            this.to_user_avatar = to_user_avatar;
        }

        public String getGet_user_id() {
            return get_user_id;
        }

        public void setGet_user_id(String get_user_id) {
            this.get_user_id = get_user_id;
        }

        public String getGet_user_nickname() {
            return get_user_nickname;
        }

        public void setGet_user_nickname(String get_user_nickname) {
            this.get_user_nickname = get_user_nickname;
        }

        public String getTo_user_id() {
            return to_user_id;
        }

        public void setTo_user_id(String to_user_id) {
            this.to_user_id = to_user_id;
        }

        public String getTo_user_nickname() {
            return to_user_nickname;
        }

        public void setTo_user_nickname(String to_user_nickname) {
            this.to_user_nickname = to_user_nickname;
        }

        public String getT_id() {
            return t_id;
        }

        public void setT_id(String t_id) {
            this.t_id = t_id;
        }


        public String getStart_time() {
            return start_time;
        }

        public void setStart_time(String start_time) {
            this.start_time = start_time;
        }

        public String getGet_type() {
            return get_type;
        }

        public void setGet_type(String get_type) {
            this.get_type = get_type;
        }

        public String getCategory() {
            return category;
        }

        public String getWeek_rank_top_avatar() {
            return week_rank_top_avatar;
        }

        public void setWeek_rank_top_avatar(String week_rank_top_avatar) {
            this.week_rank_top_avatar = week_rank_top_avatar;
        }

        public String getSeat_wait_category() {
            return seat_wait_category;
        }

        public void setSeat_wait_category(String seat_wait_category) {
            this.seat_wait_category = seat_wait_category;
        }

        public void setCategory(String category) {
            this.category = category;
        }

        public String getSkill_id() {
            return skill_id;
        }

        public void setSkill_id(String skill_id) {
            this.skill_id = skill_id;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getSkill_name() {
            return skill_name;
        }

        public void setSkill_name(String skill_name) {
            this.skill_name = skill_name;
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

        public int getWait_number() {
            return wait_number;
        }

        public void setWait_number(int wait_number) {
            this.wait_number = wait_number;
        }

        public TtRoomWaitNumBean getNew_wait_count() {
            return new_wait_count;
        }

        public void setNew_wait_count(TtRoomWaitNumBean new_wait_count) {
            this.new_wait_count = new_wait_count;
        }

        public String getSpecial_gift_json_url() {
            return special_gift_json_url;
        }

        public void setSpecial_gift_json_url(String special_gift_json_url) {
            this.special_gift_json_url = special_gift_json_url;
        }

        public String getInvite_user_gender() {
            return invite_user_gender;
        }

        public void setInvite_user_gender(String invite_user_gender) {
            this.invite_user_gender = invite_user_gender;
        }

        public String getInvite_user_id() {
            return invite_user_id;
        }

        public void setInvite_user_id(String invite_user_id) {
            this.invite_user_id = invite_user_id;
        }

        public String getInvite_user_nickname() {
            if (!TextUtils.isEmpty(invite_user_nickname) && invite_user_nickname.length() > 6) {
                invite_user_nickname = invite_user_nickname.substring(0, 6) + "...";
            }
            return invite_user_nickname;
        }

        public void setInvite_user_nickname(String invite_user_nickname) {
            this.invite_user_nickname = invite_user_nickname;
        }

        public String getUser_radio_guard_top_flg() {
            return user_radio_guard_top_flg;
        }

        public void setUser_radio_guard_top_flg(String user_radio_guard_top_flg) {
            this.user_radio_guard_top_flg = user_radio_guard_top_flg;
        }

        public String getGuard_user_id() {
            return guard_user_id;
        }

        public void setGuard_user_id(String guard_user_id) {
            this.guard_user_id = guard_user_id;
        }

        public String getGuard_user_nickname() {
            return guard_user_nickname;
        }

        public void setGuard_user_nickname(String guard_user_nickname) {
            this.guard_user_nickname = guard_user_nickname;
        }

        public String getGuard_category() {
            return guard_category;
        }

        public void setGuard_category(String guard_category) {
            this.guard_category = guard_category;
        }

        public int getRoom_total_radio_guard() {
            return room_total_radio_guard;
        }

        public void setRoom_total_radio_guard(int room_total_radio_guard) {
            this.room_total_radio_guard = room_total_radio_guard;
        }

        public TtEnterRoomMessageModel.DBean.RoomFriendHatInfoBean getRoom_friend_hat_info() {
            return room_friend_hat_info;
        }

        public void setRoom_friend_hat_info(TtEnterRoomMessageModel.DBean.RoomFriendHatInfoBean room_friend_hat_info) {
            this.room_friend_hat_info = room_friend_hat_info;
        }

        public List<SuccessTeamBean> getSuccess_team() {
            return success_team;
        }

        public void setSuccess_team(List<SuccessTeamBean> success_team) {
            this.success_team = success_team;
        }

        public String getResult_flg() {
            return result_flg;
        }

        public void setResult_flg(String result_flg) {
            this.result_flg = result_flg;
        }

        public RoomTeamBattlesValueBean getRoom_team_battles_value() {
            return room_team_battles_value;
        }

        public void setRoom_team_battles_value(RoomTeamBattlesValueBean room_team_battles_value) {
            this.room_team_battles_value = room_team_battles_value;
        }

        public List<SuccessListBean> getSuccess_list() {
            return success_list;
        }

        public void setSuccess_list(List<SuccessListBean> success_list) {
            this.success_list = success_list;
        }

        public List<LeaveSeatNumberListBean> getLeave_seat_number_list() {
            return leave_seat_number_list;
        }

        public void setLeave_seat_number_list(List<LeaveSeatNumberListBean> leave_seat_number_list) {
            this.leave_seat_number_list = leave_seat_number_list;
        }

        public String getRoom_step() {
            return room_step;
        }

        public void setRoom_step(String room_step) {
            this.room_step = room_step;
        }

        public String getLike_seat_number() {
            return like_seat_number;
        }

        public void setLike_seat_number(String like_seat_number) {
            this.like_seat_number = like_seat_number;
        }

        public List<TtEnterRoomMessageModel.DBean.RoomSeatBean> getRoom_seat() {
            return room_seat;
        }

        public void setRoom_seat(List<TtEnterRoomMessageModel.DBean.RoomSeatBean> room_seat) {
            this.room_seat = room_seat;
        }

        public String getCount_down_open_flg() {
            return count_down_open_flg;
        }

        public void setCount_down_open_flg(String count_down_open_flg) {
            this.count_down_open_flg = count_down_open_flg;
        }

        public int getCount_down_second() {
            return count_down_second;
        }

        public void setCount_down_second(int count_down_second) {
            this.count_down_second = count_down_second;
        }

        public String getRoom_heart_stat_open_flg() {
            return room_heart_stat_open_flg;
        }

        public void setRoom_heart_stat_open_flg(String room_heart_stat_open_flg) {
            this.room_heart_stat_open_flg = room_heart_stat_open_flg;
        }

        public String getRoom_forbidden_flg() {
            return room_forbidden_flg;
        }

        public void setRoom_forbidden_flg(String room_forbidden_flg) {
            this.room_forbidden_flg = room_forbidden_flg;
        }

        public String getRoom_auth_flg() {
            return room_auth_flg;
        }

        public void setRoom_auth_flg(String room_auth_flg) {
            this.room_auth_flg = room_auth_flg;
        }

        public List<GiftListBean> getGift_list() {
            return gift_list;
        }

        public void setGift_list(List<GiftListBean> gift_list) {
            this.gift_list = gift_list;
        }

        public String getGift_coin() {
            return gift_coin;
        }

        public void setGift_coin(String gift_coin) {
            this.gift_coin = gift_coin;
        }

        public String getOpen_flg() {
            return open_flg;
        }

        public void setOpen_flg(String open_flg) {
            this.open_flg = open_flg;
        }

        public int getSingle_duration() {
            return single_duration;
        }

        public void setSingle_duration(int single_duration) {
            this.single_duration = single_duration;
        }

        public String getEmoticon_id() {
            return emoticon_id;
        }

        public void setEmoticon_id(String emoticon_id) {
            this.emoticon_id = emoticon_id;
        }

        public String getSeat_emoticon_gif() {
            return seat_emoticon_gif;
        }

        public void setSeat_emoticon_gif(String seat_emoticon_gif) {
            this.seat_emoticon_gif = seat_emoticon_gif;
        }

        public int getRoom_online_count() {
            return room_online_count;
        }

        public void setRoom_online_count(int room_online_count) {
            this.room_online_count = room_online_count;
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


        public String getGift_source() {
            return gift_source;
        }

        public void setGift_source(String gift_source) {
            this.gift_source = gift_source;
        }

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }

        public String getAction_black_flg() {
            return action_black_flg;
        }

        public void setAction_black_flg(String action_black_flg) {
            this.action_black_flg = action_black_flg;
        }

        public String getSeat_wait_flg() {
            return seat_wait_flg;
        }

        public void setSeat_wait_flg(String seat_wait_flg) {
            this.seat_wait_flg = seat_wait_flg;
        }

        public String getSeat_flg() {
            return seat_flg;
        }

        public void setSeat_flg(String seat_flg) {
            this.seat_flg = seat_flg;
        }

        public String getWait_user_id() {
            return wait_user_id;
        }

        public void setWait_user_id(String wait_user_id) {
            this.wait_user_id = wait_user_id;
        }




        public String getRoom_seat_voice_flg() {
            return room_seat_voice_flg;
        }

        public void setRoom_seat_voice_flg(String room_seat_voice_flg) {
            this.room_seat_voice_flg = room_seat_voice_flg;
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

        public String getRoom_name() {
            return room_name;
        }

        public String getRoomNameLength() {
            if (!TextUtils.isEmpty(room_name) && room_name.length() > 9) {
                room_name = room_name.substring(0, 8) + "...";
            }
            return room_name;
        }
        public void setRoom_name(String room_name) {
            this.room_name = room_name;
        }

        public String getRoom_cover() {
            return room_cover;
        }

        public void setRoom_cover(String room_cover) {
            this.room_cover = room_cover;
        }

        public int getRoom_background() {
            return room_background;
        }

        public void setRoom_background(int room_background) {
            this.room_background = room_background;
        }

        public String getRoom_live_model() {
            return room_live_model;
        }

        public void setRoom_live_model(String room_live_model) {
            this.room_live_model = room_live_model;
        }

        public String getRoom_open_flg() {
            return room_open_flg;
        }

        public void setRoom_open_flg(String room_open_flg) {
            this.room_open_flg = room_open_flg;
        }

        public String getRoom_category() {
            return room_category;
        }

        public void setRoom_category(String room_category) {
            this.room_category = room_category;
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

        public String getOld_seat_number() {
            return old_seat_number;
        }

        public void setOld_seat_number(String old_seat_number) {
            this.old_seat_number = old_seat_number;
        }

        public String getNew_seat_number() {
            return new_seat_number;
        }

        public void setNew_seat_number(String new_seat_number) {
            this.new_seat_number = new_seat_number;
        }

        public String getAction_flg() {
            return action_flg;
        }

        public void setAction_flg(String action_flg) {
            this.action_flg = action_flg;
        }

        public String getRoom_id() {
            return room_id;
        }

        public void setRoom_id(String room_id) {
            this.room_id = room_id;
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

        public String getSeat_number() {
            return seat_number;
        }

        public void setSeat_number(String seat_number) {
            this.seat_number = seat_number;
        }

        public String getAction_user_id() {
            return action_user_id;
        }

        public void setAction_user_id(String action_user_id) {
            this.action_user_id = action_user_id;
        }

        public FuserBean getFuser() {
            return fuser;
        }

        public void setFuser(FuserBean fuser) {
            this.fuser = fuser;
        }

        public HnRoomPattedValueBean getRoom_intimacys() {
            return room_intimacys;
        }

        public void setRoom_intimacys(HnRoomPattedValueBean room_intimacys) {
            this.room_intimacys = room_intimacys;
        }

        public BidingSet getBiding_set() {
            return biding_set;
        }

        public void setBiding_set(BidingSet biding_set) {
            this.biding_set = biding_set;
        }

        public static class UserListBean {
            private String user_id;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;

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

//        public static class RoomSeatBean {
//            private String user_id;
//            private String user_nickname;
//            private String user_avatar;
//            private String user_avatar_frame;
//            private String room_seat_number;
//            private String room_seat_voice_flg;
//            private String room_seat_open_flg;
//            private String room_seat_count_down_duration;
//            private String room_seat_heart_value;
//
//            public String getUser_id() {
//                return user_id;
//            }
//
//            public void setUser_id(String user_id) {
//                this.user_id = user_id;
//            }
//
//            public String getUser_nickname() {
//                return user_nickname;
//            }
//
//            public void setUser_nickname(String user_nickname) {
//                this.user_nickname = user_nickname;
//            }
//
//            public String getUser_avatar() {
//                return user_avatar;
//            }
//
//            public void setUser_avatar(String user_avatar) {
//                this.user_avatar = user_avatar;
//            }
//
//            public String getUser_avatar_frame() {
//                return user_avatar_frame;
//            }
//
//            public void setUser_avatar_frame(String user_avatar_frame) {
//                this.user_avatar_frame = user_avatar_frame;
//            }
//
//            public String getRoom_seat_number() {
//                return room_seat_number;
//            }
//
//            public void setRoom_seat_number(String room_seat_number) {
//                this.room_seat_number = room_seat_number;
//            }
//
//            public String getRoom_seat_voice_flg() {
//                return room_seat_voice_flg;
//            }
//
//            public void setRoom_seat_voice_flg(String room_seat_voice_flg) {
//                this.room_seat_voice_flg = room_seat_voice_flg;
//            }
//
//            public String getRoom_seat_open_flg() {
//                return room_seat_open_flg;
//            }
//
//            public void setRoom_seat_open_flg(String room_seat_open_flg) {
//                this.room_seat_open_flg = room_seat_open_flg;
//            }
//
//            public String getRoom_seat_count_down_duration() {
//                return room_seat_count_down_duration;
//            }
//
//            public void setRoom_seat_count_down_duration(String room_seat_count_down_duration) {
//                this.room_seat_count_down_duration = room_seat_count_down_duration;
//            }
//
//            public String getRoom_seat_heart_value() {
//                return room_seat_heart_value;
//            }
//
//            public void setRoom_seat_heart_value(String room_seat_heart_value) {
//                this.room_seat_heart_value = room_seat_heart_value;
//            }
//        }

        public static class LeaveSeatNumberListBean {
            private String room_seat_number;
            private String room_seat_user_id;

            public String getRoom_seat_user_id() {
                return room_seat_user_id;
            }

            public void setRoom_seat_user_id(String room_seat_user_id) {
                this.room_seat_user_id = room_seat_user_id;
            }

            public String getRoom_seat_number() {
                return room_seat_number;
            }

            public void setRoom_seat_number(String room_seat_number) {
                this.room_seat_number = room_seat_number;
            }
        }
        public static class UsersBean {
            private  String user_id;
            private  String avatar;
            private  String nickname;

            public String getUser_id() {
                return user_id;
            }

            public void setUser_id(String user_id) {
                this.user_id = user_id;
            }

            public String getAvatar() {
                return avatar;
            }

            public void setAvatar(String avatar) {
                this.avatar = avatar;
            }

            public String getNickname() {
                return nickname;
            }

            public void setNickname(String nickname) {
                this.nickname = nickname;
            }
        }
        public static class SuccessListBean {
            private String first_user_id;
            private String first_user_nickname;
            private String first_user_avatar;
            private String first_heart_value;
            private String first_room_seat_number;
            private String second_user_id;
            private String second_user_nickname;
            private String second_user_avatar;
            private String second_heart_value;
            private String second_room_seat_number;
            private String animation_flg;

            public String getAnimation_flg() {
                return animation_flg;
            }

            public void setAnimation_flg(String animation_flg) {
                this.animation_flg = animation_flg;
            }

            public String getFirst_room_seat_number() {
                return first_room_seat_number;
            }

            public void setFirst_room_seat_number(String first_room_seat_number) {
                this.first_room_seat_number = first_room_seat_number;
            }

            public String getSecond_room_seat_number() {
                return second_room_seat_number;
            }

            public void setSecond_room_seat_number(String second_room_seat_number) {
                this.second_room_seat_number = second_room_seat_number;
            }

            public String getFirst_user_id() {
                return first_user_id;
            }

            public void setFirst_user_id(String first_user_id) {
                this.first_user_id = first_user_id;
            }

            public String getFirst_user_nickname() {
                if (TextUtils.isEmpty(first_user_nickname)) return first_user_nickname;
                if (first_user_nickname.length() > 4)
                    return first_user_nickname.substring(0, 4) + "...";
                return first_user_nickname;
            }

            public void setFirst_user_nickname(String first_user_nickname) {
                this.first_user_nickname = first_user_nickname;
            }

            public String getFirst_user_avatar() {
                return first_user_avatar;
            }

            public void setFirst_user_avatar(String first_user_avatar) {
                this.first_user_avatar = first_user_avatar;
            }

            public String getFirst_heart_value() {
                return first_heart_value;
            }

            public void setFirst_heart_value(String first_heart_value) {
                this.first_heart_value = first_heart_value;
            }

            public String getSecond_user_id() {
                return second_user_id;
            }

            public void setSecond_user_id(String second_user_id) {
                this.second_user_id = second_user_id;
            }

            public String getSecond_user_nickname() {
                if (TextUtils.isEmpty(second_user_nickname)) return second_user_nickname;
                if (second_user_nickname.length() > 4)
                    return second_user_nickname.substring(0, 4) + "...";
                return second_user_nickname;
            }

            public void setSecond_user_nickname(String second_user_nickname) {
                this.second_user_nickname = second_user_nickname;
            }

            public String getSecond_user_avatar() {
                return second_user_avatar;
            }

            public void setSecond_user_avatar(String second_user_avatar) {
                this.second_user_avatar = second_user_avatar;
            }

            public String getSecond_heart_value() {
                return second_heart_value;
            }

            public void setSecond_heart_value(String second_heart_value) {
                this.second_heart_value = second_heart_value;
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

        public static class SuccessTeamBean implements Serializable {
            private String user_id;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String user_avatar_frame;
            private String room_seat_number;
            private String room_seat_voice_flg;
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

            public String getRoom_seat_heart_value() {
                return room_seat_heart_value;
            }

            public void setRoom_seat_heart_value(String room_seat_heart_value) {
                this.room_seat_heart_value = room_seat_heart_value;
            }
        }


    }
}
