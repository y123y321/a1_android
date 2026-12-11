package com.rance.chatui.enity;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.text.TextUtils;

import com.hn.library.config.LyRedpacketContents;
import com.reslibrarytwo.bean.HnUserBubbleBean;
import com.reslibrarytwo.bean.HnUserBubbleGifListBean;

import java.io.Serializable;

/**
 */

public class IMMessageImpl implements Serializable {
    private String sessionId;//对方ID  或者群组ID
    private String sessionType;//p2p或者群聊
    private String messageId;//消息唯一ID
    private String status;//发送状态  成功、失败、发送中
    private String direct;//发送方向
    private String msgType;//'word','img','voice','gift','video'

    private String readType;//'normal(普通)', 'once(阅后即焚)', 'destroy(已焚毁)'

    private UserBean fromUser;//发送对象
    private UserBean toUser;//接收对象
    private GiftBean gift;//礼物类
    private FileBean file;//文件类

    private long time;//发送时间
    private String content;//发送内容
    //技能相关
    private String title;//下单人标题
    private String user_content;//下单人内容
    private String technician_title;//接单人标题
    private String technician_content;//接单人内容
    private OrderBean order;

    private String clickType;//send_gift  follow
    private String room_name;
    private String room_id;
    private String team_room_id;
    private String emotionId;
    private String textType;//语音通话类型
    private String user_chat_duration="0";//语音通话时长
    private String extra_type;//technician_say_hi：陪玩打招呼
    public String  order_type;//normal=心动连麦，senior=挚爱连麦
    //亲密关系
    private RelationBean intimacy_relation;

    private String is_stranger;//是否是陌生人
    private String repacket_coin;//红包金额
    private String repacket_state;//领取状态
    private String repacket_content;//领取状态

    public String getRepacket_content() {
        return repacket_content;
    }

    public void setRepacket_content(String repacket_content) {
        this.repacket_content = repacket_content;
    }

    public String getRepacket_coin() {
        return repacket_coin;
    }

    public void setRepacket_coin(String repacket_coin) {
        this.repacket_coin = repacket_coin;
    }

    public String getRepacket_state() {
        if(TextUtils.isEmpty(repacket_state))repacket_state= LyRedpacketContents.Open_Have;
        return repacket_state;
    }

    public void setRepacket_state(String repacket_state) {
        this.repacket_state = repacket_state;
    }

    public void setOrder_type(String order_type) {
        this.order_type = order_type;
    }

    public String getOrder_type() {
        return order_type;
    }

    public String getIs_stranger() {
        return is_stranger;
    }

    public void setIs_stranger(String is_stranger) {
        this.is_stranger = is_stranger;
    }

    public RelationBean getIntimacy_relation() {
        return intimacy_relation;
    }

    public void setIntimacy_relation(RelationBean intimacy_relation) {
        this.intimacy_relation = intimacy_relation;
    }

    public String getExtra_type() {
        return extra_type;
    }

    public void setExtra_type(String extra_type) {
        this.extra_type = extra_type;
    }

    public String getTextType() {
        return textType;
    }

    public void setTextType(String textType) {
        this.textType = textType;
    }

    public String getUser_chat_duration() {
        if(TextUtils.isEmpty(user_chat_duration))return "0";
        return user_chat_duration;
    }

    public void setUser_chat_duration(String user_chat_duration) {
        this.user_chat_duration = user_chat_duration;
    }

    public String getEmotionId() {
        return emotionId;
    }

    public void setEmotionId(String emotionId) {
        this.emotionId = emotionId;
    }

    public String getTeam_room_id() {
        return team_room_id;
    }

    public void setTeam_room_id(String team_room_id) {
        this.team_room_id = team_room_id;
    }

    private boolean isTop=false;
    public  String getRoomNameMaxLength() {
        if ( !TextUtils.isEmpty(room_name)) {
            if (room_name.length() > 7) {
                return room_name.substring(0, 6) + "...";
            }
            return room_name;
        } else {
            return "";
        }
    }
    public String getUser_content() {
        return user_content;
    }

    public void setUser_content(String user_content) {
        this.user_content = user_content;
    }

    public OrderBean getOrder() {
        return order;
    }

    public void setOrder(OrderBean order) {
        this.order = order;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTechnician_title() {
        return technician_title;
    }

    public void setTechnician_title(String technician_title) {
        this.technician_title = technician_title;
    }

    public String getTechnician_content() {
        return technician_content;
    }

    public void setTechnician_content(String technician_content) {
        this.technician_content = technician_content;
    }

    public boolean isTop() {
        return isTop;
    }

    public void setTop(boolean top) {
        isTop = top;
    }

    public String getRoom_name() {
        return room_name;
    }

    public void setRoom_name(String room_name) {
        this.room_name = room_name;
    }

    public String getRoom_id() {
        return room_id;
    }

    public void setRoom_id(String room_id) {
        this.room_id = room_id;
    }

    public String getClickType() {
        return clickType;
    }

    public void setClickType(String clickType) {
        this.clickType = clickType;
    }

    public String getMessageId() {
        return messageId;
    }

    public void setMessageId(String messageId) {
        this.messageId = messageId;
    }

    public String getSessionType() {
        return sessionType;
    }

    public void setSessionType(String sessionType) {
        this.sessionType = sessionType;
    }

    public long getTime() {
        return time;
    }

    public void setTime(long time) {
        this.time = time;
    }

    public String getDirect() {
        return direct;
    }

    public void setDirect(String direct) {
        this.direct = direct;
    }

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public UserBean getFromUser() {
        return fromUser;
    }

    public void setFromUser(UserBean fromUser) {
        this.fromUser = fromUser;
    }

    public UserBean getToUser() {
        return toUser;
    }

    public void setToUser(UserBean toUser) {
        this.toUser = toUser;
    }

    public GiftBean getGift() {
        return gift;
    }

    public void setGift(GiftBean gift) {
        this.gift = gift;
    }

    public FileBean getFile() {
        return file;
    }

    public void setFile(FileBean file) {
        this.file = file;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMsgType() {
        return msgType;
    }

    public void setMsgType(String msgType) {
        this.msgType = msgType;
    }

    public String getReadType() {
        return readType;
    }

    public void setReadType(String readType) {
        this.readType = readType;
    }

    public static class UserBean implements Serializable{
        public UserBean() {
        }

        public UserBean(String user_avatar, String user_id, String user_nickname) {
            this.user_avatar = user_avatar;
            this.user_id = user_id;
            this.user_nickname = user_nickname;
        }

        public UserBean(String user_avatar, String user_id, String user_nickname,String user_number) {
            this.user_avatar = user_avatar;
            this.user_id = user_id;
            this.user_nickname = user_nickname;
            this.user_number = user_number;
        }


        private String user_frame_source;
        private HnUserBubbleBean user_bubble_info;

        private String user_show_new;
        private String user_avatar;
        private String user_id;
        private String user_number;
        private String user_nickname;
        private HnColorfulNicknameBean user_colorful_nickname;
        private String user_gender;
        private String user_rich_level;
        private String user_charm_level;
        private String user_nobility_source;
        private String user_title_source;
        private String user_agent_category;

        public String getUser_agent_category() {
            return user_agent_category;
        }

        public void setUser_agent_category(String user_agent_category) {
            this.user_agent_category = user_agent_category;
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

        public String getUser_number() {
            return user_number;
        }

        public void setUser_number(String user_number) {
            this.user_number = user_number;
        }

        public String getUser_gender() {
            return user_gender;
        }

        public void setUser_gender(String user_gender) {
            this.user_gender = user_gender;
        }

        public boolean getUserShowNew() {
            if ("Y".equals(user_show_new))
                return true;
            return false;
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

        public String getUser_show_new() {
            return user_show_new;
        }

        public void setUser_show_new(String user_show_new) {
            this.user_show_new = user_show_new;
        }

        public String getUser_frame_source() {
            return user_frame_source;
        }

        public void setUser_frame_source(String user_frame_source) {
            this.user_frame_source = user_frame_source;
        }

        public HnUserBubbleBean getUser_bubble_info() {
            return user_bubble_info;
        }

        public void setUser_bubble_info(HnUserBubbleBean user_bubble_info) {
            this.user_bubble_info = user_bubble_info;
        }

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

    public static class GiftBean implements Serializable{

        /*   "send_user_id": "63",
                   "send_user_nickname": "hhhhh",
                   "send_user_avatar": "http://thirdwx.qlogo.cn/mmopen/vi_32/XN5JWV1ScFoSgrVLRTicVFaM233UtlRNtSRMsfER9S6RUO3x5I3N2QpbjJqUQGfribp14qpjxEyMoTxkMrjqPovQ/132",
                   "get_user_id": "17",
                   "get_user_nickname": "u54ceu54dfu4e0du9519ud83dudc4dud83dudc4d",
                   "get_user_avatar": "https://tiantong-1259630769.image.myqcloud.com/image/2019/08/29/02529e926c.jpg"*/
        private String giftId;
        private String giftLogo;
        private String giftName;
        private String giftNum;
        private String gift_source;
        private String richAddNum;
        private String charmAddNum;

        private String send_user_id;
        private String send_user_nickname;
        private String send_user_avatar;
        private String get_user_id;
        private String get_user_nickname;
        private String get_user_avatar;

        public GiftBean() {
        }

        public GiftBean(String giftId, String giftLogo, String giftName, String giftNum) {
            this.giftId = giftId;
            this.giftLogo = giftLogo;
            this.giftName = giftName;
            this.giftNum = giftNum;
        }

        public GiftBean(String giftId, String giftLogo, String giftName, String giftNum, String richAddNum, String charmAddNum) {
            this.giftId = giftId;
            this.giftLogo = giftLogo;
            this.giftName = giftName;
            this.giftNum = giftNum;
            this.richAddNum = richAddNum;
            this.charmAddNum = charmAddNum;
        }

        public GiftBean(String giftId, String giftLogo, String giftName, String giftNum, String richAddNum, String charmAddNum, String send_user_id, String send_user_nickname, String send_user_avatar, String get_user_id, String get_user_nickname, String get_user_avatar) {
            this.giftId = giftId;
            this.giftLogo = giftLogo;
            this.giftName = giftName;
            this.giftNum = giftNum;
            this.richAddNum = richAddNum;
            this.charmAddNum = charmAddNum;
            this.send_user_id = send_user_id;
            this.send_user_nickname = send_user_nickname;
            this.send_user_avatar = send_user_avatar;
            this.get_user_id = get_user_id;
            this.get_user_nickname = get_user_nickname;
            this.get_user_avatar = get_user_avatar;
        }

        public String getGift_source() {
            return gift_source;
        }

        public void setGift_source(String gift_source) {
            this.gift_source = gift_source;
        }

        public String getSend_user_id() {
            return send_user_id;
        }

        public void setSend_user_id(String send_user_id) {
            this.send_user_id = send_user_id;
        }

        public String getSend_user_nickname() {
            return send_user_nickname;
        }

        public void setSend_user_nickname(String send_user_nickname) {
            this.send_user_nickname = send_user_nickname;
        }

        public String getSend_user_avatar() {
            return send_user_avatar;
        }

        public void setSend_user_avatar(String send_user_avatar) {
            this.send_user_avatar = send_user_avatar;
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

        public String getGet_user_avatar() {
            return get_user_avatar;
        }

        public void setGet_user_avatar(String get_user_avatar) {
            this.get_user_avatar = get_user_avatar;
        }

        public String getRichAddNum() {
            return richAddNum;
        }

        public void setRichAddNum(String richAddNum) {
            this.richAddNum = richAddNum;
        }

        public String getCharmAddNum() {
            return charmAddNum;
        }

        public void setCharmAddNum(String charmAddNum) {
            this.charmAddNum = charmAddNum;
        }

        public String getGiftId() {
            return giftId;
        }

        public void setGiftId(String giftId) {
            this.giftId = giftId;
        }

        public String getGiftLogo() {
            return giftLogo;
        }

        public void setGiftLogo(String giftLogo) {
            this.giftLogo = giftLogo;
        }

        public String getGiftName() {
            return giftName;
        }

        public void setGiftName(String giftName) {
            this.giftName = giftName;
        }

        public String getGiftNum() {
            return giftNum;
        }

        public void setGiftNum(String giftNum) {
            this.giftNum = giftNum;
        }
    }

    public static class FileBean implements Serializable{
        //时长
        private long duration;
        //文件链接
        private String fileUrl;
        //视频封面链接
        private String videoCoverUrl;
        //文件本地地址
        private String filePath;
        //视频封面本地地址
        private String videoCoverPath;

        public FileBean() {
        }

        public FileBean(String filePath) {
            this.filePath = filePath;
        }

        public FileBean(long duration, String filePath) {
            this.duration = duration;
            this.filePath = filePath;
        }


        public FileBean(long duration, String filePath, String videoCoverPath) {
            this.duration = duration;
            this.filePath = filePath;
            this.videoCoverPath = videoCoverPath;
        }

        public long getDuration() {
            return duration;
        }

        public void setDuration(long duration) {
            this.duration = duration;
        }

        public String getFileUrl() {
            return fileUrl;
        }

        public void setFileUrl(String fileUrl) {
            this.fileUrl = fileUrl;
        }

        public String getVideoCoverUrl() {
            return videoCoverUrl;
        }

        public void setVideoCoverUrl(String videoCoverUrl) {
            this.videoCoverUrl = videoCoverUrl;
        }

        public String getFilePath() {
            return filePath;
        }

        public void setFilePath(String filePath) {
            this.filePath = filePath;
        }

        public String getVideoCoverPath() {
            return videoCoverPath;
        }

        public void setVideoCoverPath(String videoCoverPath) {
            this.videoCoverPath = videoCoverPath;
        }
    }

    public static class OrderBean implements Serializable{
        private String order_id;
        private String order_dot;
        private String order_appointment_time;
        private String order_count;
        private String order_status;
        private String skill_name;
        private String skill_single_unit;
        private String order_single_coin;
        private String skill_id;
        private int action_status;
        private int order_count_down_duration;

        private String order_create_time;
        private String order_accompany_type;
        private String order_skill_unit;

        public String getOrder_create_time() {
            return order_create_time;
        }

        public void setOrder_create_time(String order_create_time) {
            this.order_create_time = order_create_time;
        }

        public String getOrder_accompany_type() {
            return order_accompany_type;
        }

        public void setOrder_accompany_type(String order_accompany_type) {
            this.order_accompany_type = order_accompany_type;
        }

        public String getOrder_skill_unit() {
            return order_skill_unit;
        }

        public void setOrder_skill_unit(String order_skill_unit) {
            this.order_skill_unit = order_skill_unit;
        }

        public String getSkill_id() {
            return skill_id;
        }

        public void setSkill_id(String skill_id) {
            this.skill_id = skill_id;
        }

        public int getAction_status() {
            return action_status;
        }

        public void setAction_status(int action_status) {
            this.action_status = action_status;
        }

        public int getOrder_count_down_duration() {
            return order_count_down_duration;
        }

        public void setOrder_count_down_duration(int order_count_down_duration) {
            this.order_count_down_duration = order_count_down_duration;
        }

        public String getOrder_single_coin() {
            return order_single_coin;
        }

        public void setOrder_single_coin(String order_single_coin) {
            this.order_single_coin = order_single_coin;
        }

        public String getOrder_id() {
            return order_id;
        }

        public void setOrder_id(String order_id) {
            this.order_id = order_id;
        }

        public String getOrder_dot() {
            return order_dot;
        }

        public void setOrder_dot(String order_dot) {
            this.order_dot = order_dot;
        }

        public String getOrder_appointment_time() {
            return order_appointment_time;
        }

        public void setOrder_appointment_time(String order_appointment_time) {
            this.order_appointment_time = order_appointment_time;
        }

        public String getOrder_count() {
            return order_count;
        }

        public void setOrder_count(String order_count) {
            this.order_count = order_count;
        }

        public String getOrder_status() {
            return order_status;
        }

        public void setOrder_status(String order_status) {
            this.order_status = order_status;
        }

        public String getSkill_name() {
            return skill_name;
        }

        public void setSkill_name(String skill_name) {
            this.skill_name = skill_name;
        }

        public String getSkill_single_unit() {
            return skill_single_unit;
        }

        public void setSkill_single_unit(String skill_single_unit) {
            this.skill_single_unit = skill_single_unit;
        }
    }

    public static class RelationBean implements Serializable{
        private String relation_name;//关系名称
        private String relation_gift_url;//关系信物图标
        private String declaration;//关系宣言
        private String operate_status;//关系状态:0=等待接受,1=已经接受,2=已经拒绝,3=超时失效,4=已经解散,5=已经重建
        private String intimacy_log_id;//申请关系记录ID
        private String end_time;
        private String intimacy_log_coin;

        public String getIntimacy_log_coin() {
            return intimacy_log_coin;
        }

        public void setIntimacy_log_coin(String intimacy_log_coin) {
            this.intimacy_log_coin = intimacy_log_coin;
        }

        public String getEnd_time() {
            return end_time;
        }

        public void setEnd_time(String end_time) {
            this.end_time = end_time;
        }

        public String getRelation_name() {
            return relation_name;
        }

        public void setRelation_name(String relation_name) {
            this.relation_name = relation_name;
        }

        public String getRelation_gift_url() {
            return relation_gift_url;
        }

        public void setRelation_gift_url(String relation_gift_url) {
            this.relation_gift_url = relation_gift_url;
        }

        public String getDeclaration() {
            return declaration;
        }

        public void setDeclaration(String declaration) {
            this.declaration = declaration;
        }

        public String getOperate_status() {
            return operate_status;
        }

        public void setOperate_status(String operate_status) {
            this.operate_status = operate_status;
        }

        public String getIntimacy_log_id() {
            return intimacy_log_id;
        }

        public void setIntimacy_log_id(String intimacy_log_id) {
            this.intimacy_log_id = intimacy_log_id;
        }
    }
}
