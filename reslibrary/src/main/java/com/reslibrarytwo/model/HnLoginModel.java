package com.reslibrarytwo.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

import com.reslibrarytwo.bean.HnUserBubbleBean;
import com.reslibrarytwo.bean.HnUserBubbleGifListBean;
import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * 类描述：基本用户字段
 * 修改备注：
 * Version:  1.0.0
 */
public class HnLoginModel extends BaseResponseModel {


    /**
     * d : {"user_id":"13","user_number":"66694249","user_nickname":"绥化的阿施","user_avatar":"","user_avatar_frame":"0","user_gender":"unset","user_birth":"","user_rich_level":"1","user_charm_level":"1","user_follow_total":"0","user_fans_total":"0","user_posts_total":"0","user_coin":"0","user_dot":"0.00","user_own_room_id":"0","user_phone":"0","access_token":"7uIxD.P66y1HhbFDtTgGqcl1uga1TqKHCy5S2nUp2ZvhksgQ_s_uQdcEU35f2UAo6CviqKrlJuVi5rGVhw8","tim":{"sign":"eJxNjV9PwjAUR79LXzHS7tIwTHhY5oy4GkSMUUPSjLWVIpSuq5VB-O5O-kRfz-mde-foiU0vi7LcfBrPfWMlukIYXRywFtJ4rbR0LSRwooW1WvDCc3Di37gWH-ygfrc9jAmFHsQnKbdWO8kL5Y*3KKURxuc0SFfrjWlF1GYkAoz-pNdreUz6MeCIDM7-9HuL77NJOkorD9eMxl*5Lckcap*x0XyXq*pWbZv*8wCaRWfWXa4D3LFEJ7Pu2IjdNITadd5ePQsrpxK6BFzlN2n2uHKLB2NyO2bJy2Q4RN8-F65XbQ__","account":"13","account_type":"36862","app_id":"1400153438"}}
     */

    private DBean d;

    public DBean  getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        private String key_id;

        public String getKey_id() {
            return key_id;
        }



        /**
         * user_id : 13
         * user_number : 66694249
         * user_nickname : 绥化的阿施
         * user_avatar :
         * user_avatar_frame : 0
         * user_gender : unset
         * user_birth :
         * user_rich_level : 1
         * user_charm_level : 1
         * user_follow_total : 0
         * user_fans_total : 0
         * user_posts_total : 0
         * user_coin : 0
         * user_dot : 0.00
         * user_own_room_id : 0
         * user_phone : 0
         * access_token : 7uIxD.P66y1HhbFDtTgGqcl1uga1TqKHCy5S2nUp2ZvhksgQ_s_uQdcEU35f2UAo6CviqKrlJuVi5rGVhw8
         * tim : {"sign":"eJxNjV9PwjAUR79LXzHS7tIwTHhY5oy4GkSMUUPSjLWVIpSuq5VB-O5O-kRfz-mde-foiU0vi7LcfBrPfWMlukIYXRywFtJ4rbR0LSRwooW1WvDCc3Di37gWH-ygfrc9jAmFHsQnKbdWO8kL5Y*3KKURxuc0SFfrjWlF1GYkAoz-pNdreUz6MeCIDM7-9HuL77NJOkorD9eMxl*5Lckcap*x0XyXq*pWbZv*8wCaRWfWXa4D3LFEJ7Pu2IjdNITadd5ePQsrpxK6BFzlN2n2uHKLB2NyO2bJy2Q4RN8-F65XbQ__","account":"13","account_type":"36862","app_id":"1400153438"}
         */

        private String user_id;
        private String user_number;
        private String user_nickname;
        private HnColorfulNicknameBean user_colorful_nickname;
        private String user_avatar;
        private String user_coin;
        private String user_technician_coin;//钻石
        private String user_score;//用户积分
        private String user_dot;//礼物等收益
        private String user_cash;//推广收益
        private String user_total_dot;//总收益
        private String user_frozen_dot;//结算中收益

        private String user_avatar_frame;//头像框标识
        private String user_gender;//允许值: 'male(男)', 'female(女)', 'unset(未设置)'
        private String user_birth;
        private String user_rich_level;
        private String user_charm_level;
        private String user_nobility_source;
        private String user_follow_total;
        private String user_fans_total;
        private String has_not_get_reward;
        private String user_posts_total;
        private String user_room_collect_total;

        private String user_own_room_id;//我的房间id 为0 则还未生成
        private String user_phone;
        private String access_token;
        private String user_certification_flg;//实名认证状态 允许值: 'Y(审核通过)', 'N(没有提交)', 'C(审核中)', 'R(被拒绝)'
        private String user_get_stranger_msg_flg;//是否接受陌生人消息允许值: 'Y', 'N'
        private String user_rank_show_flg;//是否在排行榜显示 允许值: 'Y', 'N'
        private String user_enter_room_show_flg;//是否对外展示进入的房间 允许值: 'Y', 'N'
        private String user_enter_room_info_show_flg;
        private String user_scan_profile_notice_flg;
        private String receive_order_demand_notice_flg;//是否接收派单通知
        private String b_chat_room;//广播大群
        private String forest_game_group;//茶会群
        private String register_flg;//
        private TimBean tim;
        private UnreadBean unread;//未读消息

        private String user_show_new = "N";
        private String user_teenagers_flg="N";//用户是否青少年模式允许值: 'Y', 'N'
        private String account_login_method_flg="Y" ;//  是否有登录方式
        private String user_frame_source;
        private String user_avatar_frame_svga;
        private String user_title_source;
        private String user_sound_wave_source;

        private HnUserBubbleBean user_bubble_info;

        private String zego_product;//    Y  生产环境   N 开发环境
        private String zego_app_id;
        private String zego_new_app_sign;


        private String technician_flg;
        private String technician_check_flg;//审核中 值Y或N
        private String technician_order_count;
        private String user_technician_total_dot;


        private String technician_show_flg="Y";//技能是否显示
        private String music_game_show_flg="N";//抢唱模块是否开启，N关闭，Y开启

        private String multi_media_flg;//是否能发多媒体消息
        private String multi_media_level;//发送多媒体消息需要的等级

        private String user_own_live_room_id;//我的直播间房间ID
        private String user_organization_id;//公会ID

        private String anchor_status;//主播状态：Y可进入或创建直播间，N可点击进入认证页面
        private String live_room_id;//主播直播间ID：为0则跳转创建，否则进入直播间
        private String invite_page_url;

        private String activity_invites_open_url;
        private String im_push_log_flg;
        private String first_recharge_reward_flg;//首充标识字段  Y=是首充，N=不是首充
        private String first_recharge_reward_href;//首充H5地址字段
        private String first_recharge_reward_img;//首充弹窗图片地址字段

        private String user_create_time;
        private String user_group_flg;//N=普通用户，S=超管，R=机器人
        private String say_hi_content;//用户打招呼文案
        private String say_hi_open_flg;//主动打招呼开关：Y=开，N=关
        private String customer_service_url;//主动打招呼开关：Y=开，N=关
        private String feedback;//意见反馈链接地址
        private String skill_intro_url;//申请技能H5介绍地址，空字符串则不用跳转
        private QuestionBean technician_answer;//回答问题地址
        private String is_perfect_data;//是否需要完善资料
        private String apply_desc ;//可选的申请陪玩原因
        private String user_register_device_first ;//可选的申请陪玩原因

        private String technician_user_five_response;//五分钟响应状态 Y=开启五分钟响应，N=可接单，R=休息中
        private String technician_user_status;//空字符串不是陪玩，Y=是陪玩并且陪玩身份开启，N=是陪玩但是陪玩身份被禁用
        private String technician_show_type;//首页显示类型：user=显示用户界面，technician=显示陪玩界面
        private String technician_user_cancel_desc;//取消陪玩身份说明
        private String user_sound_type;//用户音色
        private String device_first_recharge_url;//首冲地址
        private String show_fans_group;//N=没有粉丝团，Y=有粉丝团
        private String user_agent_category;
        private LiveRoomRuleBean open_live_room_rule;

        private String activity_open;//玩柚两周年 是否活动中
        private List<HnOrderStatusModel> accept_order_status_desc;//接单状态说明

        private String agreement_url;

        private ArrayList<AccountListBean> account_list;
        private String user_account;
        private String user_pwd;


        public String getActivity_invites_open_url() {
            return activity_invites_open_url;
        }

        public void setActivity_invites_open_url(String activity_invites_open_url) {
            this.activity_invites_open_url = activity_invites_open_url;
        }

        public String getUser_register_device_first() {
            return user_register_device_first;
        }

        public void setUser_register_device_first(String user_register_device_first) {
            this.user_register_device_first = user_register_device_first;
        }

        public String getUser_avatar_frame_svga() {
            return user_avatar_frame_svga;
        }

        public void setUser_avatar_frame_svga(String user_avatar_frame_svga) {
            this.user_avatar_frame_svga = user_avatar_frame_svga;
        }

        public String getUser_account() {
            if (TextUtils.isEmpty(user_account)) {
                user_account = "";
            }
            return user_account;
        }

        public void setUser_account(String user_account) {
            this.user_account = user_account;
        }

        public String getUser_pwd() {
            if (TextUtils.isEmpty(user_pwd)) {
                user_pwd = "";
            }
            return user_pwd;
        }

        public void setUser_pwd(String user_pwd) {
            this.user_pwd = user_pwd;
        }

        public ArrayList<AccountListBean> getAccount_list() {
            return account_list;
        }

        public void setAccount_list(ArrayList<AccountListBean> account_list) {
            this.account_list = account_list;
        }

        public static class AccountListBean implements Parcelable {
            private String user_id;
            private String user_number;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String token;

            protected AccountListBean(Parcel in) {
                user_id = in.readString();
                user_number = in.readString();
                user_nickname = in.readString();
                user_colorful_nickname = (HnColorfulNicknameBean) in.readSerializable();
                user_avatar = in.readString();
                token = in.readString();
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(user_id);
                dest.writeString(user_number);
                dest.writeString(user_nickname);
                dest.writeSerializable(user_colorful_nickname);
                dest.writeString(user_avatar);
                dest.writeString(token);
            }

            @Override
            public int describeContents() {
                return 0;
            }

            public static final Creator<AccountListBean> CREATOR = new Creator<AccountListBean>() {
                @Override
                public AccountListBean createFromParcel(Parcel in) {
                    return new AccountListBean(in);
                }

                @Override
                public AccountListBean[] newArray(int size) {
                    return new AccountListBean[size];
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

            public String getToken() {
                return token;
            }

            public void setToken(String token) {
                this.token = token;
            }
        }

        public String getAgreement_url() {
            return agreement_url;
        }

        public void setAgreement_url(String agreement_url) {
            this.agreement_url = agreement_url;
        }

        public List<HnOrderStatusModel> getAccept_order_status_desc() {
            return accept_order_status_desc;
        }

        public void setAccept_order_status_desc(List<HnOrderStatusModel> accept_order_status_desc) {
            this.accept_order_status_desc = accept_order_status_desc;
        }

        public String getActivity_open() {
            return activity_open;
        }

        public void setActivity_open(String activity_open) {
            this.activity_open = activity_open;
        }

        public LiveRoomRuleBean getOpen_live_room_rule() {
            return open_live_room_rule;
        }

        public void setOpen_live_room_rule(LiveRoomRuleBean open_live_room_rule) {
            this.open_live_room_rule = open_live_room_rule;
        }

        public String getUser_agent_category() {
            return user_agent_category;
        }

        public void setUser_agent_category(String user_agent_category) {
            this.user_agent_category = user_agent_category;
        }

        private String has_password;//N=没有设置密码，Y=已经设置密码（设置密码必须先绑定手机号）

        private String error_code;//0为登录成功，10082为更换设备


        public String getMulti_media_level() {
            return multi_media_level;
        }

        public void setMulti_media_level(String multi_media_level) {
            this.multi_media_level = multi_media_level;
        }

        public String getError_code() {
            return error_code;
        }

        public void setError_code(String error_code) {
            this.error_code = error_code;
        }

        public String getHas_password() {
            return has_password;
        }

        public void setHas_password(String has_password) {
            this.has_password = has_password;
        }

        public String getShow_fans_group() {
            return show_fans_group;
        }

        public void setShow_fans_group(String show_fans_group) {
            this.show_fans_group = show_fans_group;
        }

        public String getDevice_first_recharge_url() {
            return device_first_recharge_url;
        }

        public void setDevice_first_recharge_url(String device_first_recharge_url) {
            this.device_first_recharge_url = device_first_recharge_url;
        }

        public String getUser_sound_type() {
            return user_sound_type;
        }

        public void setUser_sound_type(String user_sound_type) {
            this.user_sound_type = user_sound_type;
        }

        public static class QuestionBean{
            private String title;
            private String question_url;

            public String getTitle() {
                return title;
            }

            public void setTitle(String title) {
                this.title = title;
            }

            public String getQuestion_url() {
                return question_url;
            }

            public void setQuestion_url(String question_url) {
                this.question_url = question_url;
            }
        }

        public String getTechnician_show_type() {
            return technician_show_type;
        }

        public void setTechnician_show_type(String technician_show_type) {
            this.technician_show_type = technician_show_type;
        }

        private ArrayList<HnSkillLevelSuperData.DBean.RuleBean> five_response_desc;

        public ArrayList<HnSkillLevelSuperData.DBean.RuleBean> getFive_response_desc() {
            if (five_response_desc == null){
                five_response_desc = new ArrayList<>();
            }
            return five_response_desc;
        }

        public void setFive_response_desc(ArrayList<HnSkillLevelSuperData.DBean.RuleBean> five_response_desc) {
            this.five_response_desc = five_response_desc;
        }

        public String getIs_perfect_data() {
            return is_perfect_data;
        }

        public void setIs_perfect_data(String is_perfect_data) {
            this.is_perfect_data = is_perfect_data;
        }

        public String getApply_desc() {
            return apply_desc;
        }

        public void setApply_desc(String apply_desc) {
            this.apply_desc = apply_desc;
        }

        public QuestionBean getTechnician_answer() {
            return technician_answer;
        }

        public void setTechnician_answer(QuestionBean technician_answer) {
            this.technician_answer = technician_answer;
        }

        public String getTechnician_user_five_response() {
            return technician_user_five_response;
        }

        public void setTechnician_user_five_response(String technician_user_five_response) {
            this.technician_user_five_response = technician_user_five_response;
        }

        public String getTechnician_user_status() {
            return technician_user_status;
        }

        public void setTechnician_user_status(String technician_user_status) {
            this.technician_user_status = technician_user_status;
        }

        public String getTechnician_user_cancel_desc() {
            return technician_user_cancel_desc;
        }

        public void setTechnician_user_cancel_desc(String technician_user_cancel_desc) {
            this.technician_user_cancel_desc = technician_user_cancel_desc;
        }

        public String getSkill_intro_url() {
            return skill_intro_url;
        }

        public void setSkill_intro_url(String skill_intro_url) {
            this.skill_intro_url = skill_intro_url;
        }

        public String getTechnician_check_flg() {
            return technician_check_flg;
        }

        public void setTechnician_check_flg(String technician_check_flg) {
            this.technician_check_flg = technician_check_flg;
        }

        public String getCustomer_service_url() {
            return customer_service_url;
        }

        public void setCustomer_service_url(String customer_service_url) {
            this.customer_service_url = customer_service_url;
        }

        public String getFeedback() {
            return feedback;
        }

        public void setFeedback(String feedback) {
            this.feedback = feedback;
        }

        public String getSay_hi_content() {
            return say_hi_content;
        }

        public void setSay_hi_content(String say_hi_content) {
            this.say_hi_content = say_hi_content;
        }

        public String getSay_hi_open_flg() {
            return say_hi_open_flg;
        }

        public void setSay_hi_open_flg(String say_hi_open_flg) {
            this.say_hi_open_flg = say_hi_open_flg;
        }

        public String getUser_group_flg() {
            return user_group_flg;
        }

        public void setUser_group_flg(String user_group_flg) {
            this.user_group_flg = user_group_flg;
        }

        public String getUser_create_time() {
            return user_create_time;
        }

        public void setUser_create_time(String user_create_time) {
            this.user_create_time = user_create_time;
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

        public String getFirst_recharge_reward_img() {
            return first_recharge_reward_img;
        }

        public void setFirst_recharge_reward_img(String first_recharge_reward_img) {
            this.first_recharge_reward_img = first_recharge_reward_img;
        }

        public String getIm_push_log_flg() {
            return im_push_log_flg;
        }

        public void setIm_push_log_flg(String im_push_log_flg) {
            this.im_push_log_flg = im_push_log_flg;
        }

        public String getZego_new_app_sign() {
            return zego_new_app_sign;
        }

        public void setZego_new_app_sign(String zego_new_app_sign) {
            this.zego_new_app_sign = zego_new_app_sign;
        }

        public String getInvite_page_url() {
            return invite_page_url;
        }

        public void setInvite_page_url(String invite_page_url) {
            this.invite_page_url = invite_page_url;
        }

        public String getAnchor_status() {
            return anchor_status;
        }

        public void setAnchor_status(String anchor_status) {
            this.anchor_status = anchor_status;
        }

        public String getLive_room_id() {
            return live_room_id;
        }

        public void setLive_room_id(String live_room_id) {
            this.live_room_id = live_room_id;
        }

        public String getUser_own_live_room_id() {
            return user_own_live_room_id;
        }

        public void setUser_own_live_room_id(String user_own_live_room_id) {
            this.user_own_live_room_id = user_own_live_room_id;
        }

        public String getUser_organization_id() {
            return user_organization_id;
        }

        public void setUser_organization_id(String user_organization_id) {
            this.user_organization_id = user_organization_id;
        }

        public String getMulti_media_flg() {
            return multi_media_flg;
        }

        public void setMulti_media_flg(String multi_media_flg) {
            this.multi_media_flg = multi_media_flg;
        }

        public String getMusic_game_show_flg() {
            return music_game_show_flg;
        }

        public void setMusic_game_show_flg(String music_game_show_flg) {
            this.music_game_show_flg = music_game_show_flg;
        }

        public String getUser_scan_profile_notice_flg() {
            return user_scan_profile_notice_flg;
        }

        public void setUser_scan_profile_notice_flg(String user_scan_profile_notice_flg) {
            this.user_scan_profile_notice_flg = user_scan_profile_notice_flg;
        }

        public String getTechnician_show_flg() {
            return technician_show_flg;
        }

        public void setTechnician_show_flg(String technician_show_flg) {
            this.technician_show_flg = technician_show_flg;
        }

        public String getAccount_login_method_flg() {
            return account_login_method_flg;
        }

        public void setAccount_login_method_flg(String account_login_method_flg) {
            this.account_login_method_flg = account_login_method_flg;
        }

        public String getUser_title_source() {
            return user_title_source;
        }

        public void setUser_title_source(String user_title_source) {
            this.user_title_source = user_title_source;
        }

        public String getReceive_order_demand_notice_flg() {
            return receive_order_demand_notice_flg;
        }

        public void setReceive_order_demand_notice_flg(String receive_order_demand_notice_flg) {
            this.receive_order_demand_notice_flg = receive_order_demand_notice_flg;
        }

        public String getUser_total_dot() {
            return user_total_dot;
        }

        public void setUser_total_dot(String user_total_dot) {
            this.user_total_dot = user_total_dot;
        }

        public String getUser_frozen_dot() {
            return user_frozen_dot;
        }

        public void setUser_frozen_dot(String user_frozen_dot) {
            this.user_frozen_dot = user_frozen_dot;
        }

        public String getUser_nobility_source() {
            return user_nobility_source;
        }

        public void setUser_nobility_source(String user_nobility_source) {
            this.user_nobility_source = user_nobility_source;
        }

        public String getUser_sound_wave_source() {
            return user_sound_wave_source;
        }

        public void setUser_sound_wave_source(String user_sound_wave_source) {
            this.user_sound_wave_source = user_sound_wave_source;
        }

        public String getUser_enter_room_info_show_flg() {
            return user_enter_room_info_show_flg;
        }

        public void setUser_enter_room_info_show_flg(String user_enter_room_info_show_flg) {
            this.user_enter_room_info_show_flg = user_enter_room_info_show_flg;
        }

        public String getUser_room_collect_total() {
            return user_room_collect_total;
        }

        public void setUser_room_collect_total(String user_room_collect_total) {
            this.user_room_collect_total = user_room_collect_total;
        }

        public String getUser_technician_total_dot() {
            return user_technician_total_dot;
        }

        public void setUser_technician_total_dot(String user_technician_total_dot) {
            this.user_technician_total_dot = user_technician_total_dot;
        }

        public String getTechnician_flg() {
            return technician_flg;
        }

        public void setTechnician_flg(String technician_flg) {
            this.technician_flg = technician_flg;
        }

        public String getTechnician_order_count() {
            return technician_order_count;
        }

        public void setTechnician_order_count(String technician_order_count) {
            this.technician_order_count = technician_order_count;
        }

        public String getHas_not_get_reward() {
            return has_not_get_reward;
        }


        public String getUser_technician_coin() {
            return user_technician_coin;
        }

        public void setUser_technician_coin(String user_technician_coin) {
            this.user_technician_coin = user_technician_coin;
        }

        public void setHas_not_get_reward(String has_not_get_reward) {
            this.has_not_get_reward = has_not_get_reward;
        }

        public String getUser_score() {
            return user_score;
        }

        public void setUser_score(String user_score) {
            this.user_score = user_score;
        }

        public String getZego_product() {
            return zego_product;
        }

        public void setZego_product(String zego_product) {
            this.zego_product = zego_product;
        }



        public String getZego_app_id() {
            return zego_app_id;
        }

        public void setZego_app_id(String zego_app_id) {
            this.zego_app_id = zego_app_id;
        }


        public HnUserBubbleBean getUser_bubble_info() {
            return user_bubble_info;
        }

        public void setUser_bubble_info(HnUserBubbleBean user_bubble_info) {
            this.user_bubble_info = user_bubble_info;
        }

        public String getUser_bubble_source() {
            if (user_bubble_info == null) return null;
            return user_bubble_info.getUser_bubble_source();
        }

        public String getUser_frame_source() {
            return user_frame_source;
        }

        public void setUser_frame_source(String user_frame_source) {
            this.user_frame_source = user_frame_source;
        }



        public String getUser_teenagers_flg() {
            return user_teenagers_flg;
        }

        public void setUser_teenagers_flg(String user_teenagers_flg) {
            this.user_teenagers_flg = user_teenagers_flg;
        }



        public String getUser_show_new() {

            return user_show_new;
        }

        public boolean getUserShowNew() {
            if ("Y".equals(user_show_new))
                return true;
            return false;
        }

        public void setUser_show_new(String user_show_new) {
            this.user_show_new = user_show_new;
        }

        public String getRegister_flg() {
            return register_flg;
        }


        public void setRegister_flg(String register_flg) {
            this.register_flg = register_flg;
        }

        public String getB_chat_room() {
            return b_chat_room;
        }

        public void setB_chat_room(String b_chat_room) {
            this.b_chat_room = b_chat_room;
        }

        public String getForest_game_group() {
            return forest_game_group;
        }

        public void setForest_game_group(String forest_game_group) {
            this.forest_game_group = forest_game_group;
        }

        public String getUser_cash() {
            return user_cash;
        }

        public void setUser_cash(String user_cash) {
            this.user_cash = user_cash;
        }

        public String getUser_certification_flg() {
            return user_certification_flg;
        }

        public void setUser_certification_flg(String user_certification_flg) {
            this.user_certification_flg = user_certification_flg;
        }

        public String getUser_get_stranger_msg_flg() {
            return user_get_stranger_msg_flg;
        }

        public void setUser_get_stranger_msg_flg(String user_get_stranger_msg_flg) {
            this.user_get_stranger_msg_flg = user_get_stranger_msg_flg;
        }

        public String getUser_rank_show_flg() {
            return user_rank_show_flg;
        }

        public void setUser_rank_show_flg(String user_rank_show_flg) {
            this.user_rank_show_flg = user_rank_show_flg;
        }

        public String getUser_enter_room_show_flg() {
            return user_enter_room_show_flg;
        }

        public void setUser_enter_room_show_flg(String user_enter_room_show_flg) {
            this.user_enter_room_show_flg = user_enter_room_show_flg;
        }

        public UnreadBean getUnread() {
            return unread;
        }

        public void setUnread(UnreadBean unread) {
            this.unread = unread;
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

        public String getUser_avatar_frame() {
            if (TextUtils.isEmpty(user_avatar_frame)) return user_avatar_frame;
            return user_avatar_frame.trim();
        }

        public void setUser_avatar_frame(String user_avatar_frame) {
            this.user_avatar_frame = user_avatar_frame;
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

        public String getUser_follow_total() {
            return user_follow_total;
        }

        public void setUser_follow_total(String user_follow_total) {
            this.user_follow_total = user_follow_total;
        }

        public String getUser_fans_total() {
            return user_fans_total;
        }

        public void setUser_fans_total(String user_fans_total) {
            this.user_fans_total = user_fans_total;
        }

        public String getUser_posts_total() {
            return user_posts_total;
        }

        public void setUser_posts_total(String user_posts_total) {
            this.user_posts_total = user_posts_total;
        }

        public String getUser_coin() {
            return user_coin;
        }

        public void setUser_coin(String user_coin) {
            this.user_coin = user_coin;
        }

        public String getUser_dot() {
            return user_dot;
        }

        public void setUser_dot(String user_dot) {
            this.user_dot = user_dot;
        }

        public String getUser_own_room_id() {
            return user_own_room_id;
        }

        public void setUser_own_room_id(String user_own_room_id) {
            this.user_own_room_id = user_own_room_id;
        }

        public String getUser_phone() {
            return user_phone;
        }

        public void setUser_phone(String user_phone) {
            this.user_phone = user_phone;
        }

        public String getAccess_token() {
            return access_token;
        }

        public void setAccess_token(String access_token) {
            this.access_token = access_token;
        }

        public TimBean getTim() {
            return tim;
        }

        public void setTim(TimBean tim) {
            this.tim = tim;
        }

        public static class TimBean {
            /**
             * sign : eJxNjV9PwjAUR79LXzHS7tIwTHhY5oy4GkSMUUPSjLWVIpSuq5VB-O5O-kRfz-mde-foiU0vi7LcfBrPfWMlukIYXRywFtJ4rbR0LSRwooW1WvDCc3Di37gWH-ygfrc9jAmFHsQnKbdWO8kL5Y*3KKURxuc0SFfrjWlF1GYkAoz-pNdreUz6MeCIDM7-9HuL77NJOkorD9eMxl*5Lckcap*x0XyXq*pWbZv*8wCaRWfWXa4D3LFEJ7Pu2IjdNITadd5ePQsrpxK6BFzlN2n2uHKLB2NyO2bJy2Q4RN8-F65XbQ__
             * account : 13
             * account_type : 36862
             * app_id : 1400153438
             */

            private String sign;
            private String account;
            private String account_type;
            private String app_id;

            public String getSign() {
                return sign;
            }

            public void setSign(String sign) {
                this.sign = sign;
            }

            public String getAccount() {
                return account;
            }

            public void setAccount(String account) {
                this.account = account;
            }

            public String getAccount_type() {
                return account_type;
            }

            public void setAccount_type(String account_type) {
                this.account_type = account_type;
            }

            public String getApp_id() {
                return app_id;
            }

            public void setApp_id(String app_id) {
                this.app_id = app_id;
            }
        }

        /**
         * 未读消息
         */
        public static class UnreadBean implements Serializable {

            private int system_message_unread = 0;//系统未读消息
            private String system_message_last_content;
            private long system_message_last_time=0;

            private int system_notify_unread = 0;//系统公告未读消息
            private String system_notify_last_content ;//
            private long system_notify_last_time =0;//

            private int dynamic_message_unread = 0;//互动未读消息
            private String dynamic_message_last_content;
            private long dynamic_message_last_time=0;
            private int follow_unread = 0;//关注未读消息
            private int posts_unread = 0;//关注未读消息
            private int total = 0;

            private int order_demand_unread;
            private String order_demand_last_content;
            private long order_demand_last_time;

            public int getOrder_demand_unread() {
                return order_demand_unread;
            }

            public void setOrder_demand_unread(int order_demand_unread) {
                this.order_demand_unread = order_demand_unread;
            }

            public String getOrder_demand_last_content() {
                return order_demand_last_content;
            }

            public void setOrder_demand_last_content(String order_demand_last_content) {
                this.order_demand_last_content = order_demand_last_content;
            }

            public long getOrder_demand_last_time() {
                return order_demand_last_time;
            }

            public void setOrder_demand_last_time(long order_demand_last_time) {
                this.order_demand_last_time = order_demand_last_time;
            }

            public long getSystem_message_last_time() {
                return system_message_last_time;
            }

            public void setSystem_message_last_time(long system_message_last_time) {
                this.system_message_last_time = system_message_last_time;
            }

            public long getSystem_notify_last_time() {
                return system_notify_last_time;
            }

            public void setSystem_notify_last_time(long system_notify_last_time) {
                this.system_notify_last_time = system_notify_last_time;
            }

            public long getDynamic_message_last_time() {
                return dynamic_message_last_time;
            }

            public void setDynamic_message_last_time(long dynamic_message_last_time) {
                this.dynamic_message_last_time = dynamic_message_last_time;
            }

            public String getSystem_message_last_content() {
                return system_message_last_content;
            }

            public void setSystem_message_last_content(String system_message_last_content) {
                this.system_message_last_content = system_message_last_content;
            }



            public String getSystem_notify_last_content() {
                return system_notify_last_content;
            }

            public void setSystem_notify_last_content(String system_notify_last_content) {
                this.system_notify_last_content = system_notify_last_content;
            }



            public String getDynamic_message_last_content() {
                return dynamic_message_last_content;
            }

            public void setDynamic_message_last_content(String dynamic_message_last_content) {
                this.dynamic_message_last_content = dynamic_message_last_content;
            }



            public int getSystem_message_unread() {
                return system_message_unread;
            }

            public void setSystem_message_unread(int system_message_unread) {
                this.system_message_unread = system_message_unread;
            }

            public int getSystem_notify_unread() {
                return system_notify_unread;
            }

            public void setSystem_notify_unread(int system_notify_unread) {
                this.system_notify_unread = system_notify_unread;
            }

            public int getDynamic_message_unread() {
                return dynamic_message_unread;
            }

            public void setDynamic_message_unread(int dynamic_message_unread) {
                this.dynamic_message_unread = dynamic_message_unread;
            }

            public int getFollow_unread() {
                return follow_unread;
            }

            public void setFollow_unread(int follow_unread) {
                this.follow_unread = follow_unread;
            }

            public int getPosts_unread() {
                return posts_unread;
            }

            public void setPosts_unread(int posts_unread) {
                this.posts_unread = posts_unread;
            }

            public int getTotal() {
                return getSystem_message_unread() + getSystem_notify_unread() + getSystem_message_unread();
            }

            public void setTotal(int total) {
                this.total = total;
            }
        }

        public static class FiveResponseDescBean implements Parcelable{
            private String title;
            private String text;

            protected FiveResponseDescBean(Parcel in) {
                title = in.readString();
                text = in.readString();
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(title);
                dest.writeString(text);
            }

            @Override
            public int describeContents() {
                return 0;
            }

            public static final Creator<FiveResponseDescBean> CREATOR = new Creator<FiveResponseDescBean>() {
                @Override
                public FiveResponseDescBean createFromParcel(Parcel in) {
                    return new FiveResponseDescBean(in);
                }

                @Override
                public FiveResponseDescBean[] newArray(int size) {
                    return new FiveResponseDescBean[size];
                }
            };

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
        }

        public static class LiveRoomRuleBean{

            private String title;
            private String content;
            private String btn_text;
            private String checkbox_text;
            private String rule_title;
            private String rule_url;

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

            public String getBtn_text() {
                return btn_text;
            }

            public void setBtn_text(String btn_text) {
                this.btn_text = btn_text;
            }

            public String getCheckbox_text() {
                return checkbox_text;
            }

            public void setCheckbox_text(String checkbox_text) {
                this.checkbox_text = checkbox_text;
            }

            public String getRule_title() {
                return rule_title;
            }

            public void setRule_title(String rule_title) {
                this.rule_title = rule_title;
            }

            public String getRule_url() {
                return rule_url;
            }

            public void setRule_url(String rule_url) {
                this.rule_url = rule_url;
            }
        }

    }
}
