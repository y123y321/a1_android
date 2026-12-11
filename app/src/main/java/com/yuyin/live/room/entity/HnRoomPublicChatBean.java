package com.yuyin.live.room.entity;

import android.text.TextUtils;

import com.chad.library.adapter.base.entity.MultiItemEntity;


import com.hn.library.config.LyRedpacketContents;
import com.hn.library.utils.HnUiUtils;
import com.reslibrarytwo.bean.HnColorfulNicknameBean;
import com.yuyin.live.R;
import com.yuyin.live.room.TtRoomConstans;

import java.util.List;

/**
 */

public class HnRoomPublicChatBean implements MultiItemEntity {
    public static final int MSG_NOTICE = 1;//公告
    public static final int MSG_SYSTEM = 2;//系统消息
    public static final int MSG_ENTER_ROOM = 3;//进入房间
    public static final int MSG_NOMAL_MSG = 4;//聊天消息
    public static final int MSG_AUTO_WELCOME = 19;//自动欢迎
    public static final int MSG_COLLECT_ROOM = 5;//关注房间
    public static final int MSG_SEND_GIFT = 6;//送礼
    public static final int MSG_WELCOME_WORD = 7;//欢迎语
    public static final int MSG_OVERALL_GIFT = 8;//礼物全局
//    public static final int MSG_EGG_HAMMER = 9;//金蛋
    public static final int MSG_COLLECT_ROOM_HINT = 10;//收藏房间提示
    public static final int MSG_RADIO_GUARD = 11;//电台房守护
    public static final int MSG_ENTER_ROOM_TREAD = 12;//踩人进房
    public static final int MSG_REDPACKET_OPEN = 13;//红包打开
    public static final int MSG_REDPACKET_GET = 14;//红包状态改变
    public static final int MSG_REDPACKET_ALL_NOTIFY = 15;//全局红包
    public static final int MSG_REDPACKET_ALL_NOTIFY_OTHER_ROOM = 16;//全局红包其他房间提示
    public static final int MSG_SEND_TREASURE_OPEN = 17;//宝箱
    public static final int MSG_HINT_TO_SEAT = 18;//上麦提示
    public static final int MSG_EXIT_ROOM = 20;//离开房间
    public static final int MSG_FOLLOW_HOST = 21;//关注主播
    public static final int MSG_LIVE_ROOM_TOPIC = 22;//进入直播间公聊显示话题
    public static final int MSG_LIVE_ROOM_FOLLOW_HOST = 23;//关注主播窗口
    public static final int MSG_NOMAL_EMOTION_MSG = 24;//表情
    public static final int MSG_ONE_MINUTE_LATER_REMIND = 25;//进房一分钟上麦提醒
//    public static final int MSG_ROOM_TURNTABLE = 26;//转盘消息
    public static final int MSG_ROOM_PK_INVITE = 27;//pk邀请
    public static final int MSG_ROOM_DOWN_OR_UP_SEAT = 28;//上下麦
    public static final int MSG_ROOM_JOIN_FANS_GROUP = 29;//加入粉丝团
//    public static final int MSG_ROOM_NUGGET = 30;//挖矿
    public static final int MSG_ROOM_SYSTEM_NOTICE = 31;//新的房间公告
    public static final int MSG_ROOM_RELATION_ENTER_ROOM = 32;//亲密关系进房
    public static final int MSG_ROOM_SEND_TREASURE = 33;//送宝箱
//    public static final int MSG_ROOM_FOREST_BOSS = 34;//森林茶会boss即将出现
//    public static final int MSG_ROOM_FOREST_GIFT = 35;//森林茶会获得大奖
    public static final int MSG_ROOM_LOTS = 36;//抽签
//    public static final int MSG_ROOM_SPACE_TRAVEL_GIFT = 37;//星空环游获得大奖
//    public static final int MSG_ROOM_LASSO_CATTLE = 38;//荒漠捕牛
//    public static final int MSG_ROOM_CAPSULE = 39;//摩天轮
//    public static final int MSG_ROOM_DRAGON_GIFT = 40;//神龙秘宝
//    public static final int MSG_ROOM_DRAGONBOUNS_GIFT = 41;//神龙秘宝(彩金)
    public static final int MSG_ROOM_GAMEREWARD = 42;//所有游戏的大礼物消息
    public static final int MSG_ROOM_PK_RESULT_MSG = 43;//pk结果消息
    public static final int MSG_FRAGMENT_COLLECT_BOOST = 44;//碎片集换限时加成预告

    private int itemType;

    public HnRoomPublicChatBean(Builder builder){
        this.itemType = builder.itemType;
        this.treasureIcon = builder.treasureIcon;
        this.treasureNum = builder.treasureNum;
        this.treasureName = builder.treasureName;
        this.content = builder.content;
        this.contentNickname = builder.contentNickname;
        this.contentColorfulNickname = builder.contentColorfulNickname;
        this.color_word = builder.color_word;
        this.word_color = builder.word_color;
        this.userId = builder.userId;
        this.userNumber = builder.userNumber;
        this.userName = builder.userName;
        this.userColorfulNickname = builder.userColorfulNickname;
        this.userAvater = builder.userAvater;
        this.userSex = builder.userSex;
        this.userRichLv = builder.userRichLv;
        this.userCharmLv = builder.userCharmLv;
        this.userNobilitySource = builder.userNobilitySource;
        this.userTitleSource = builder.userTitleSource;
        this.userType = builder.userType;
        this.userMicId = builder.userMicId;
        this.userMicName = builder.userMicName;
        this.userMicAvatar = builder.userMicAvatar;
        this.userMicSex = builder.userMicSex;
        this.giftName = builder.giftName;
        this.giftNumber = builder.giftNumber;
        this.giftLogo = builder.giftLogo;
        this.giftCoin = builder.giftCoin;
        this.guardType = builder.guardType;
        this.guardName = builder.guardName;
        this.roomId = builder.roomId;
        this.roomName = builder.roomName;
        this.isHouse = builder.isHouse;
        this.userShowNew = builder.userShowNew;
        this.collectFlg = builder.collectFlg;
        this.followFlg = builder.followFlg;
        this.isUpSeat = builder.isUpSeat;
        this.repacketType = builder.repacketType;
        this.bouns = builder.bouns;
        this.repacketId = builder.repacketId;
        this.redpacketMsg = builder.redpacketMsg;
        this.enter_room_day_number = builder.enter_room_day_number;
        this.msg = builder.msg;
        this.fans_group_user_level = builder.fans_group_user_level;
        this.fans_group_name = builder.fans_group_name;
        this.user_agent_category = builder.user_agent_category;
        this.send_gift_text = builder.send_gift_text;
        this.isForbidden = builder.isForbidden;
        this.forbidden_msg = builder.forbidden_msg;
        this.gift_list = builder.gift_list;
        this.isLuck = builder.isLuck;
        this.obj = builder.obj;
        this.user_bubble_source = builder.user_bubble_source;
        this.cattleName = builder.cattleName;
        this.cattleOdd = builder.cattleOdds;
        this.gameId = builder.gameId;
        this.treasure_combo_times = builder.treasure_combo_times;

        this.count_down_time = builder.count_down_time;
        this.createTime = builder.createTime;

        this.floatUrl = builder.floatUrl;
        this.floatText = builder.floatText;
        this.conversationText = builder.conversationText;
    }

    public HnRoomPublicChatBean() {

    }

    public HnRoomPublicChatBean(int itemType) {
        this.itemType = itemType;
    }

//    /**
//     * Room_Turntable_Reward
//     */
//    public HnRoomPublicChatBean(int itemType, String userName, String gift_name, String gift_number) {
//        this.itemType = itemType;
//        this.userName = userName;
//        this.giftName = gift_name;
//        this.giftNumber = gift_number;
//    }


    public HnRoomPublicChatBean(int itemType, String floatUrl, String floatText, String conversationText) {
        this.itemType = itemType;
        this.floatUrl = floatUrl;
        this.floatText = floatText;
        this.conversationText = conversationText;
    }


    /**
     * MSG_NOTICE    MSG_SYSTEM    MSG_WELCOME_WORD MSG_ROOM_PK_INVITE  MSG_ROOM_JOIN_FANS_GROUP
     */
    public HnRoomPublicChatBean(int itemType, String content) {
        this.itemType = itemType;
        this.content = content;
    }


    /**
     * MSG_CATTLE
     */
    public HnRoomPublicChatBean(int itemType, String userId, String userName, String userAvater,
                                String userSex, String giftName, String giftNumber, String giftLogo,
                                String giftCoin, String roomId, boolean a, String msg,String cattleName,String cattleOdd) {
        this.itemType = itemType;
        this.userId = userId;
        this.userName = userName;
        this.userAvater = userAvater;
        this.userSex = userSex;
        this.giftName = giftName;
        this.giftNumber = giftNumber;
        this.giftLogo = giftLogo;
        this.giftCoin = giftCoin;
        this.roomId = roomId;
        this.cattleName = cattleName;
        this.cattleOdd = cattleOdd;
        this.msg = msg;
    }

    /**
     * MSG_FOLLOW_HOST
     */
    public HnRoomPublicChatBean(int itemType, String content, String user_agent_category, int aaa) {
        this.itemType = itemType;
        this.content = content;
        this.user_agent_category = user_agent_category;
    }

    /**
     * Live_Room_Invite_On_Seat
     */
    public HnRoomPublicChatBean(int itemType, String userId, String userName) {
        this.itemType = itemType;
        this.userId = userId;
        this.userName = userName;
    }

    /**
     * MSG_COLLECT_ROOM_HINT
     */
    public HnRoomPublicChatBean(int itemType, boolean collectFlg) {
        this.itemType = itemType;
        this.collectFlg = collectFlg;
    }

    /**
     * MSG_SYSTEM       MSG_COLLECT_ROOM
     */
    public HnRoomPublicChatBean(int itemType, String content, String userSex, String userId, boolean userShowNew) {
        this.itemType = itemType;
        this.content = content;
        this.userSex = userSex;
        this.userId = userId;
        this.userShowNew = userShowNew;
    }

    /**
     * MSG_ROOM_DOWN_OR_UP_SEAT
     */
    public HnRoomPublicChatBean(int itemType, String userName, String seatNum, boolean isUpSeat) {
        this.itemType = itemType;
        this.userName = userName;
        this.content = seatNum;
        this.isUpSeat = isUpSeat;
    }

    /**
     * MSG_ENTER_ROOM
     */
    @Deprecated
    public HnRoomPublicChatBean(int itemType, String content, String userSex, String userId, String userRichLv, String userCharmLv, boolean userShowNew,
                                String userNobilitySource) {
        this.itemType = itemType;
        this.content = content;
        this.userSex = userSex;
        this.userId = userId;
        this.userShowNew = userShowNew;
        this.userRichLv = userRichLv;
        this.userNobilitySource = userNobilitySource;
        this.userCharmLv = userCharmLv;
    }

    public HnRoomPublicChatBean(int itemType, String content, String userSex, String userId, String userRichLv, String userCharmLv, boolean userShowNew,
                                String userNobilitySource, int enter_room_day_number, String user_agent_category) {
        this.itemType = itemType;
        this.content = content;
        this.userSex = userSex;
        this.userId = userId;
        this.userShowNew = userShowNew;
        this.userRichLv = userRichLv;
        this.userNobilitySource = userNobilitySource;
        this.userCharmLv = userCharmLv;
        this.enter_room_day_number = enter_room_day_number;
        this.user_agent_category = user_agent_category;
    }

    public HnRoomPublicChatBean(int itemType, String content, String userSex, String userId, String userRichLv, String userCharmLv, boolean userShowNew,
                                String userNobilitySource, int enter_room_day_number, String fans_group_user_level, String fans_group_name, String user_agent_category) {
        this.itemType = itemType;
        this.content = content;
        this.userSex = userSex;
        this.userId = userId;
        this.userShowNew = userShowNew;
        this.userRichLv = userRichLv;
        this.userNobilitySource = userNobilitySource;
        this.userCharmLv = userCharmLv;
        this.enter_room_day_number = enter_room_day_number;
        this.fans_group_user_level = fans_group_user_level;
        this.fans_group_name = fans_group_name;
        this.user_agent_category = user_agent_category;
    }

    /**
     * MSG_RADIO_GUARD
     */

    public HnRoomPublicChatBean(int itemType, String userId, String userName, String userSex, String userRichLv, boolean userShowNew,
                                String userMicName, String userMicSex) {
        this.itemType = itemType;
        this.userId = userId;
        this.userName = userName;
        this.userSex = userSex;
        this.userRichLv = userRichLv;
        this.userShowNew = userShowNew;
        this.userMicName = userMicName;
        this.userMicSex = userMicSex;
    }

    public HnRoomPublicChatBean(int itemType, String userId, String userName, String userSex, String userRichLv, boolean userShowNew,
                                String userMicName, String userMicSex, String user_agent_category) {
        this.itemType = itemType;
        this.userId = userId;
        this.userName = userName;
        this.userSex = userSex;
        this.userRichLv = userRichLv;
        this.userShowNew = userShowNew;
        this.userMicName = userMicName;
        this.userMicSex = userMicSex;
        this.user_agent_category = user_agent_category;
    }

    public HnRoomPublicChatBean(int itemType, String userId, String userName, String userSex, String userRichLv, boolean userShowNew,
                                String userMicName, String userMicSex, String fans_group_user_level, String fans_group_name) {
        this.itemType = itemType;
        this.userId = userId;
        this.userName = userName;
        this.userSex = userSex;
        this.userRichLv = userRichLv;
        this.userShowNew = userShowNew;
        this.userMicName = userMicName;
        this.userMicSex = userMicSex;
        this.fans_group_user_level = fans_group_user_level;
        this.fans_group_name = fans_group_name;
    }

    public HnRoomPublicChatBean(int itemType, String userId, String userName, String userSex, String userRichLv, boolean userShowNew,
                                String userMicName, String userMicSex, String fans_group_user_level, String fans_group_name, String user_agent_category) {
        this.itemType = itemType;
        this.userId = userId;
        this.userName = userName;
        this.userSex = userSex;
        this.userRichLv = userRichLv;
        this.userShowNew = userShowNew;
        this.userMicName = userMicName;
        this.userMicSex = userMicSex;
        this.fans_group_user_level = fans_group_user_level;
        this.fans_group_name = fans_group_name;
        this.user_agent_category = user_agent_category;
    }

    /**
     * MSG_NOMAL_MSG
     */
    @Deprecated
    public HnRoomPublicChatBean(int itemType, String content, String userId, String userName, String userAvater, String userTitleSource,
                                String userSex, String userRichLv, String userType, boolean userShowNew, String guardType, String userNumber,
                                String userCharmLv, String userNobilitySource) {
        this.itemType = itemType;
        this.content = content;
        this.userId = userId;
        this.userName = userName;
        this.userAvater = userAvater;
        this.userSex = userSex;
        this.userType = userType;
        this.userShowNew = userShowNew;
        this.guardType = guardType;
        this.userRichLv = userRichLv;
        this.userNumber = userNumber;
        this.userCharmLv = userCharmLv;
        this.userNobilitySource = userNobilitySource;
        this.userTitleSource = userTitleSource;
    }

    /**
     * MSG_NOMAL_MSG
     */
    @Deprecated
    public HnRoomPublicChatBean(int itemType, String content, String userId, String userName, String userAvater, String userTitleSource,
                                String userSex, String userRichLv, String userType, boolean userShowNew, String guardType, String userNumber,
                                String userCharmLv, String userNobilitySource, String user_agent_category, String user_bubble_source, int sb) {
        this.itemType = itemType;
        this.content = content;
        this.userId = userId;
        this.userName = userName;
        this.userAvater = userAvater;
        this.userSex = userSex;
        this.userType = userType;
        this.userShowNew = userShowNew;
        this.guardType = guardType;
        this.userRichLv = userRichLv;
        this.userNumber = userNumber;
        this.userCharmLv = userCharmLv;
        this.userNobilitySource = userNobilitySource;
        this.userTitleSource = userTitleSource;
        this.user_agent_category = user_agent_category;
        this.user_bubble_source = user_bubble_source;
    }

    public HnRoomPublicChatBean(int itemType, String content, String userId, String userName, String userAvater, String userTitleSource,
                                String userSex, String userRichLv, String userType, boolean userShowNew, String guardType, String userNumber,
                                String userCharmLv, String userNobilitySource,
                                String fans_group_user_level, String fans_group_name, boolean a) {
        this.itemType = itemType;
        this.content = content;
        this.userId = userId;
        this.userName = userName;
        this.userAvater = userAvater;
        this.userSex = userSex;
        this.userType = userType;
        this.userShowNew = userShowNew;
        this.guardType = guardType;
        this.userRichLv = userRichLv;
        this.userNumber = userNumber;
        this.userCharmLv = userCharmLv;
        this.userNobilitySource = userNobilitySource;
        this.userTitleSource = userTitleSource;
        this.fans_group_user_level = fans_group_user_level;
        this.fans_group_name = fans_group_name;
    }

    public HnRoomPublicChatBean(int itemType, String content, String userId, String userName, String userAvater, String userTitleSource,
                                String userSex, String userRichLv, String userType, boolean userShowNew, String guardType, String userNumber,
                                String userCharmLv, String userNobilitySource,
                                String fans_group_user_level, String fans_group_name, boolean a, String user_agent_category) {
        this.itemType = itemType;
        this.content = content;
        this.userId = userId;
        this.userName = userName;
        this.userAvater = userAvater;
        this.userSex = userSex;
        this.userType = userType;
        this.userShowNew = userShowNew;
        this.guardType = guardType;
        this.userRichLv = userRichLv;
        this.userNumber = userNumber;
        this.userCharmLv = userCharmLv;
        this.userNobilitySource = userNobilitySource;
        this.userTitleSource = userTitleSource;
        this.fans_group_user_level = fans_group_user_level;
        this.fans_group_name = fans_group_name;
        this.user_agent_category = user_agent_category;
    }

    public HnRoomPublicChatBean(int itemType, String content, String userId,
                                String userName, String userAvater, String userTitleSource,
                                String userSex, String userRichLv, String userType,
                                boolean userShowNew, String guardType, String userNumber,
                                String userCharmLv, String userNobilitySource,
                                String color_word, String word_color) {
        this.itemType = itemType;
        this.content = content;
        this.userId = userId;
        this.userName = userName;
        this.userAvater = userAvater;
        this.userSex = userSex;
        this.userType = userType;
        this.userShowNew = userShowNew;
        this.guardType = guardType;
        this.userRichLv = userRichLv;
        this.userNumber = userNumber;
        this.userCharmLv = userCharmLv;
        this.userNobilitySource = userNobilitySource;
        this.userTitleSource = userTitleSource;
        this.color_word = color_word;
        this.word_color = word_color;
    }

    public HnRoomPublicChatBean(int itemType, String content, String userId,
                                String userName, String userAvater, String userTitleSource,
                                String userSex, String userRichLv, String userType,
                                boolean userShowNew, String guardType, String userNumber,
                                String userCharmLv, String userNobilitySource,
                                String color_word, String word_color, String user_agent_category) {
        this.itemType = itemType;
        this.content = content;
        this.userId = userId;
        this.userName = userName;
        this.userAvater = userAvater;
        this.userSex = userSex;
        this.userType = userType;
        this.userShowNew = userShowNew;
        this.guardType = guardType;
        this.userRichLv = userRichLv;
        this.userNumber = userNumber;
        this.userCharmLv = userCharmLv;
        this.userNobilitySource = userNobilitySource;
        this.userTitleSource = userTitleSource;
        this.color_word = color_word;
        this.word_color = word_color;
        this.user_agent_category = user_agent_category;
    }

    //直播间有粉丝牌子
    public HnRoomPublicChatBean(int itemType, String content, String userId,
                                String userName, String userAvater, String userTitleSource,
                                String userSex, String userRichLv, String userType,
                                boolean userShowNew, String guardType, String userNumber,
                                String userCharmLv, String userNobilitySource,
                                String color_word, String word_color,
                                String fans_group_user_level, String fans_group_name) {
        this.itemType = itemType;
        this.content = content;
        this.userId = userId;
        this.userName = userName;
        this.userAvater = userAvater;
        this.userSex = userSex;
        this.userType = userType;
        this.userShowNew = userShowNew;
        this.guardType = guardType;
        this.userRichLv = userRichLv;
        this.userNumber = userNumber;
        this.userCharmLv = userCharmLv;
        this.userNobilitySource = userNobilitySource;
        this.userTitleSource = userTitleSource;
        this.color_word = color_word;
        this.word_color = word_color;
        this.fans_group_user_level = fans_group_user_level;
        this.fans_group_name = fans_group_name;
    }

    //直播间有粉丝牌子
    public HnRoomPublicChatBean(int itemType, String content, String userId,
                                String userName, String userAvater, String userTitleSource,
                                String userSex, String userRichLv, String userType,
                                boolean userShowNew, String guardType, String userNumber,
                                String userCharmLv, String userNobilitySource,
                                String color_word, String word_color,
                                String fans_group_user_level, String fans_group_name, String user_agent_category) {
        this.itemType = itemType;
        this.content = content;
        this.userId = userId;
        this.userName = userName;
        this.userAvater = userAvater;
        this.userSex = userSex;
        this.userType = userType;
        this.userShowNew = userShowNew;
        this.guardType = guardType;
        this.userRichLv = userRichLv;
        this.userNumber = userNumber;
        this.userCharmLv = userCharmLv;
        this.userNobilitySource = userNobilitySource;
        this.userTitleSource = userTitleSource;
        this.color_word = color_word;
        this.word_color = word_color;
        this.fans_group_user_level = fans_group_user_level;
        this.fans_group_name = fans_group_name;
        this.user_agent_category = user_agent_category;
    }

    /**
     * MSG_AUTO_WELCOME
     */
    public HnRoomPublicChatBean(int itemType, String content, String userId, String userName, String userAvater, String userTitleSource,
                                String userSex, String userRichLv, String userType, boolean userShowNew, String guardType, String userNumber,
                                String userCharmLv, String userNobilitySource, boolean isHouse, String roomName) {
        this.itemType = itemType;
        this.content = content;
        this.userId = userId;
        this.userName = userName;
        this.userAvater = userAvater;
        this.userSex = userSex;
        this.userType = userType;
        this.userShowNew = userShowNew;
        this.guardType = guardType;
        this.userRichLv = userRichLv;
        this.userNumber = userNumber;
        this.userCharmLv = userCharmLv;
        this.userNobilitySource = userNobilitySource;
        this.userTitleSource = userTitleSource;
        this.userTitleSource = userTitleSource;
        this.roomName = roomName;
        this.isHouse = isHouse;
    }

    public HnRoomPublicChatBean(int itemType, String content, String userId, String userName, String userAvater, String userTitleSource,
                                String userSex, String userRichLv, String userType, boolean userShowNew, String guardType, String userNumber,
                                String userCharmLv, String userNobilitySource, boolean isHouse, String roomName, String user_agent_category) {
        this.itemType = itemType;
        this.content = content;
        this.userId = userId;
        this.userName = userName;
        this.userAvater = userAvater;
        this.userSex = userSex;
        this.userType = userType;
        this.userShowNew = userShowNew;
        this.guardType = guardType;
        this.userRichLv = userRichLv;
        this.userNumber = userNumber;
        this.userCharmLv = userCharmLv;
        this.userNobilitySource = userNobilitySource;
        this.userTitleSource = userTitleSource;
        this.userTitleSource = userTitleSource;
        this.roomName = roomName;
        this.isHouse = isHouse;
        this.user_agent_category = user_agent_category;
    }

    /**
     * MSG_SEND_GIFT
     */
    public HnRoomPublicChatBean(int itemType, String userId, String userName, String userSex, String userMicId,
                                String userMicName, String giftNumber, String giftLogo) {
        this.itemType = itemType;
        this.userId = userId;
        this.userName = userName;
        this.userSex = userSex;
        this.userMicId = userMicId;
        this.userMicName = userMicName;
        this.giftNumber = giftNumber;
        this.giftLogo = giftLogo;
    }

    /**
     * MSG_OVERALL_GIFT
     */
    @Deprecated
    public HnRoomPublicChatBean(int itemType, String userId, String userName, String userSex, String userMicId, String userMicName,
                                String giftNumber, String giftCoin, String giftName) {
        this.itemType = itemType;
        this.userId = userId;
        this.userName = userName;
        this.userSex = userSex;
        this.userMicId = userMicId;
        this.userMicName = userMicName;
        this.giftNumber = giftNumber;
        this.giftCoin = giftCoin;
        this.giftName = giftName;
    }

    /**
     * MSG_OVERALL_GIFT
     */
    public HnRoomPublicChatBean(int itemType, String userId, String userName, String userSex, String userMicId, String userMicName,
                                String giftNumber, String giftCoin, String giftName, String send_gift_text, long a) {
        this.itemType = itemType;
        this.userId = userId;
        this.userName = userName;
        this.userSex = userSex;
        this.userMicId = userMicId;
        this.userMicName = userMicName;
        this.giftNumber = giftNumber;
        this.giftCoin = giftCoin;
        this.giftName = giftName;
        this.send_gift_text = send_gift_text;
    }


    /**
     * MSG_RADIO_GUARD
     */
    public HnRoomPublicChatBean(int itemType, String userId, String userName, String userMicId, String userMicName, String guardType) {
        this.itemType = itemType;
        this.userId = userId;
        this.userName = userName;
        this.userMicId = userMicId;
        this.userMicName = userMicName;
        this.guardType = guardType;
    }

    /**
     * MSG_EGG_HAMMER
     */
    public HnRoomPublicChatBean(int itemType, String userId, String userName, String userAvater,
                                String userSex, String giftName, String giftNumber, String giftLogo,
                                String giftCoin, String roomId, boolean a, String msg) {
        this.itemType = itemType;
        this.userId = userId;
        this.userName = userName;
        this.userAvater = userAvater;
        this.userSex = userSex;
        this.giftName = giftName;
        this.giftNumber = giftNumber;
        this.giftLogo = giftLogo;
        this.giftCoin = giftCoin;
        this.roomId = roomId;
        this.msg = msg;
    }

    /**
     * MSG_REDPACKET_OPEN
     */
    public HnRoomPublicChatBean(int itemType, String content, String repacketId, String repacketType, String userId, String userName, String userAvater,
                                String userSex, String userRichLv, String userType, boolean userShowNew, String guardType, String userNumber,
                                String userCharmLv, String userNobilitySource) {
        this.itemType = itemType;
        this.content = content;
        this.repacketId = repacketId;
        this.repacketType = repacketType;
        this.userId = userId;
        this.userName = userName;
        this.userAvater = userAvater;

        this.userSex = userSex;
        this.userType = userType;
        this.userShowNew = userShowNew;
        this.guardType = guardType;
        this.userRichLv = userRichLv;
        this.userNumber = userNumber;
        this.userCharmLv = userCharmLv;
        this.userNobilitySource = userNobilitySource;
    }

    public HnRoomPublicChatBean(int itemType, String content, String repacketId, String repacketType, String userId, String userName, String userAvater,
                                String userSex, String userRichLv, String userType, boolean userShowNew, String guardType, String userNumber,
                                String userCharmLv, String userNobilitySource, String user_agent_category) {
        this.itemType = itemType;
        this.content = content;
        this.repacketId = repacketId;
        this.repacketType = repacketType;
        this.userId = userId;
        this.userName = userName;
        this.userAvater = userAvater;

        this.userSex = userSex;
        this.userType = userType;
        this.userShowNew = userShowNew;
        this.guardType = guardType;
        this.userRichLv = userRichLv;
        this.userNumber = userNumber;
        this.userCharmLv = userCharmLv;
        this.userNobilitySource = userNobilitySource;
        this.user_agent_category = user_agent_category;
    }

    /**
     * MSG_REDPACKET_GET
     */
    public HnRoomPublicChatBean(int itemType, String userId, String userName, String userMicId, String userMicName, String userMicAvatar, String repacketId, String repacketType, String content, boolean flg) {
        this.itemType = itemType;
        this.userId = userId;
        this.userName = userName;
        this.userMicId = userMicId;
        this.userMicName = userMicName;
        this.userMicAvatar = userMicAvatar;
        this.repacketId = repacketId;
        this.repacketType = repacketType;
        this.content = content;
    }

    public HnRoomPublicChatBean(int itemType, String userId, String userName,
                                String userMicId, String userMicName,
                                String userMicAvatar, String repacketId,
                                String repacketType, String content, boolean flg, String fans_group_user_level, String fans_group_name) {
        this.itemType = itemType;
        this.userId = userId;
        this.userName = userName;
        this.userMicId = userMicId;
        this.userMicName = userMicName;
        this.userMicAvatar = userMicAvatar;
        this.repacketId = repacketId;
        this.repacketType = repacketType;
        this.content = content;
        this.fans_group_user_level = fans_group_user_level;
        this.fans_group_name = fans_group_name;
    }

    /**
     * * MSG_REDPACKET_ALL_NOTIFY
     */
    public HnRoomPublicChatBean(int itemType, String content, String userId, String userName, String userAvater,
                                String userSex, String userRichLv, String userType, boolean userShowNew, String guardType, String userNumber,
                                String userCharmLv, String userNobilitySource, String roomId) {
        this.itemType = itemType;
        this.content = content;
        this.userId = userId;
        this.userName = userName;
        this.userAvater = userAvater;
        this.userSex = userSex;
        this.userType = userType;
        this.userShowNew = userShowNew;
        this.guardType = guardType;
        this.userRichLv = userRichLv;
        this.userNumber = userNumber;
        this.userCharmLv = userCharmLv;
        this.userNobilitySource = userNobilitySource;
        this.roomId = roomId;
    }

    public HnRoomPublicChatBean(int itemType, String content, String userId, String userName, String userAvater,
                                String userSex, String userRichLv, String userType, boolean userShowNew, String guardType, String userNumber,
                                String userCharmLv, String userNobilitySource, String roomId, String user_agent_category) {
        this.itemType = itemType;
        this.content = content;
        this.userId = userId;
        this.userName = userName;
        this.userAvater = userAvater;
        this.userSex = userSex;
        this.userType = userType;
        this.userShowNew = userShowNew;
        this.guardType = guardType;
        this.userRichLv = userRichLv;
        this.userNumber = userNumber;
        this.userCharmLv = userCharmLv;
        this.userNobilitySource = userNobilitySource;
        this.roomId = roomId;
        this.user_agent_category = user_agent_category;
    }
    public HnRoomPublicChatBean(int itemType, String content, String userId, String userName, String userAvater,
                                String userSex, String userRichLv, String userType, boolean userShowNew, String guardType, String userNumber,
                                String userCharmLv, String userNobilitySource, String roomId,  String roomName,String user_agent_category) {
        this.itemType = itemType;
        this.content = content;
        this.userId = userId;
        this.userName = userName;
        this.userAvater = userAvater;
        this.userSex = userSex;
        this.userType = userType;
        this.userShowNew = userShowNew;
        this.guardType = guardType;
        this.userRichLv = userRichLv;
        this.userNumber = userNumber;
        this.userCharmLv = userCharmLv;
        this.userNobilitySource = userNobilitySource;
        this.roomId = roomId;
        this.roomName = roomName;
        this.user_agent_category = user_agent_category;
    }

    /**
     * * MSG_REDPACKET_ALL_NOTIFY_OTHER_ROOM
     */
    public HnRoomPublicChatBean(int itemType, String userId, String userName, String userAvater, String roomId, String roomName, boolean redpacket) {
        this.itemType = itemType;
        this.userId = userId;
        this.userName = userName;
        this.userAvater = userAvater;
        this.roomId = roomId;
        this.roomName = roomName;
    }

    /**
     * MSG_SEND_TREASURE_OPEN
     */
    public HnRoomPublicChatBean(int itemType, String userId, String userName, String userSex, String userMicId,
                                String userMicName, String giftNumber, String giftName, String treasureIcon,
                                String treasureNum, String treasureName) {
        this.itemType = itemType;
        this.userId = userId;
        this.userName = userName;
        this.userSex = userSex;
        this.userMicId = userMicId;
        this.userMicName = userMicName;
        this.giftNumber = giftNumber;
        this.giftName = giftName;
        this.treasureIcon = treasureIcon;
        this.treasureNum = treasureNum;
        this.treasureName = treasureName;
    }

    private String treasureIcon;
    private String treasureNum;
    private String treasureName;

    private String content;
    private String contentNickname;
    private HnColorfulNicknameBean contentColorfulNickname;
    private String color_word;
    private String word_color;
    private String userId;
    private String userNumber;
    private String userName;
    private HnColorfulNicknameBean userColorfulNickname;
    private String userAvater;
    private String userSex;
    private String userRichLv;
    private String userCharmLv;
    private String userNobilitySource;
    private String userTitleSource;
    private String userType;

    private String userMicId;
    private String userMicName;
    private String userMicAvatar;
    private String userMicSex;

    private String giftName;
    private String giftNumber;
    private String giftLogo;
    private String cattleName;
    private String cattleOdd;
    private String gameId;
    private String giftCoin;
    private String treasure_combo_times;
    private String bouns;

    private String guardType;
    private String guardName;
    private String roomId;
    private String roomName;
    private boolean isHouse = false;//是否房主
    private boolean userShowNew = false;
    private boolean collectFlg = false;//收藏房间
    private boolean followFlg = false;//关注主播
    private boolean isUpSeat = false;//true:上麦  false:下麦

    private String repacketType;
    private String repacketId;
    private String redpacketMsg;

    private String floatUrl;
    private String floatText;
    private String conversationText;


    private int enter_room_day_number;

    private String msg;//金蛋文案

    private String fans_group_user_level;
    private String fans_group_name;

    private String user_agent_category;//渠道 1 2 3

    private boolean isForbidden = false;
    private String forbidden_msg = "";
    private Object obj;
    private boolean isLuck;//是否幸运矿池

    private String is_last_month_super_user;//是否是上月超豪用户；Y或N
    private List<HnRoomImGiftMsgEntity.DataBean.GiftBean> gift_list;

    public List<HnRoomImGiftMsgEntity.DataBean.GiftBean> getGift_list() {
        return gift_list;
    }

    public void setGift_list(List<HnRoomImGiftMsgEntity.DataBean.GiftBean> gift_list) {
        this.gift_list = gift_list;
    }

    public String getIs_last_month_super_user() {
        return is_last_month_super_user;
//        return "Y";
    }

    public String getFloatUrl() {
        return floatUrl;
    }

    public void setFloatUrl(String floatUrl) {
        this.floatUrl = floatUrl;
    }

    public String getFloatText() {
        return floatText;
    }

    public void setFloatText(String floatText) {
        this.floatText = floatText;
    }

    public String getConversationText() {
        return conversationText;
    }

    public void setConversationText(String conversationText) {
        this.conversationText = conversationText;
    }

    public String getTreasure_combo_times() {
        return treasure_combo_times;
    }

    public void setTreasure_combo_times(String treasure_combo_times) {
        this.treasure_combo_times = treasure_combo_times;
    }

    private String user_bubble_source;
    public String getUser_bubble_source() {
        return user_bubble_source;
    }

    public void setUser_bubble_source(String user_bubble_source) {
        this.user_bubble_source = user_bubble_source;
    }
    public String getCattleName() {
        return cattleName;
    }

    public void setCattleName(String cattleName) {
        this.cattleName = cattleName;
    }

    public String getCattleOdd() {
        return cattleOdd;
    }

    public String getBouns() {
        return bouns;
    }

    public void setBouns(String bouns) {
        this.bouns = bouns;
    }
    public String getGameId() {
        return gameId;
    }

    public void setGameId(String gameId) {
        this.gameId = gameId;
    }

    public void setCattleOdd(String cattleOdd) {
        this.cattleOdd = cattleOdd;
    }
    public boolean isLuck() {
        return isLuck;
    }

    public void setLuck(boolean luck) {
        isLuck = luck;
    }

    public Object getObj() {
        return obj;
    }

    public void setObj(Object obj) {
        this.obj = obj;
    }
    public boolean isForbidden() {
        return isForbidden;
    }

    public void setForbidden(boolean forbidden) {
        isForbidden = forbidden;
    }

    public String getForbidden_msg() {
        return forbidden_msg;
    }

    public void setForbidden_msg(String forbidden_msg) {
        this.forbidden_msg = forbidden_msg;
    }

    public String getUser_agent_category() {
        return user_agent_category;
    }

    public void setUser_agent_category(String user_agent_category) {
        this.user_agent_category = user_agent_category;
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

    public boolean isUpSeat() {
        return isUpSeat;
    }

    public void setUpSeat(boolean upSeat) {
        isUpSeat = upSeat;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    private String send_gift_text;

    public String getSend_gift_text() {
        return send_gift_text;
    }

    public void setSend_gift_text(String send_gift_text) {
        this.send_gift_text = send_gift_text;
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

    public int getEnter_room_day_number() {
        return enter_room_day_number;
    }

    public void setEnter_room_day_number(int enter_room_day_number) {
        this.enter_room_day_number = enter_room_day_number;
    }

    public boolean isFollowFlg() {
        return followFlg;
    }

    public void setFollowFlg(boolean followFlg) {
        this.followFlg = followFlg;
    }

    public boolean isHouse() {
        return isHouse;
    }

    public void setHouse(boolean house) {
        isHouse = house;
    }

    public String getUserTitleSource() {
        return userTitleSource;
    }

    public void setUserTitleSource(String userTitleSource) {
        this.userTitleSource = userTitleSource;
    }

    public String getTreasureIcon() {
        return treasureIcon;
    }

    public void setTreasureIcon(String treasureIcon) {
        this.treasureIcon = treasureIcon;
    }

    public String getTreasureNum() {
        return treasureNum;
    }

    public void setTreasureNum(String treasureNum) {
        this.treasureNum = treasureNum;
    }

    public String getTreasureName() {
        return treasureName;
    }

    public void setTreasureName(String treasureName) {
        this.treasureName = treasureName;
    }

    public String getRoomName() {
        return roomName;
    }

    public void setRoomName(String roomName) {
        this.roomName = roomName;
    }

    public String getRedpacketMsg() {
        return redpacketMsg;
    }

    public void setRedpacketMsg(String redpacketMsg) {
        this.redpacketMsg = redpacketMsg;
    }

    public String getRepacketId() {
        return repacketId;
    }

    public void setRepacketId(String repacketId) {
        this.repacketId = repacketId;
    }

    public String getRepacketType() {
        if (TextUtils.isEmpty(repacketType)) {
            return LyRedpacketContents.Open_Can;
        }
        return repacketType;
    }

    public String getUserMicAvatar() {
        return userMicAvatar;
    }

    public void setUserMicAvatar(String userMicAvatar) {
        this.userMicAvatar = userMicAvatar;
    }

    ///倒计时
    private String count_down_time;

    private long createTime;

    public long getCreateTime() {
        return createTime;
    }

    public void setCreateTime(long createTime) {
        this.createTime = createTime;
    }

    public String getCount_down_time() {
        return count_down_time;
    }

    public void setCount_down_time(String count_down_time) {
        this.count_down_time = count_down_time;
    }

    /**
     * 抢光
     *
     * @return
     */
    public boolean getRepacketSack() {
        if (LyRedpacketContents.Open_Sack.equals(repacketType)) return true;
        return false;
    }

    public void setRepacketType(String repacketType) {
        this.repacketType = repacketType;
    }

    public String getUserNobilitySource() {
        return userNobilitySource;
    }

    public void setUserNobilitySource(String userNobilitySource) {
        this.userNobilitySource = userNobilitySource;
    }

    public String getUserCharmLv() {
        return userCharmLv;
    }

    public void setUserCharmLv(String userCharmLv) {
        this.userCharmLv = userCharmLv;
    }

    public String getUserNumber() {
        return userNumber;
    }

    public void setUserNumber(String userNumber) {
        this.userNumber = userNumber;
    }

    public String getUserMicSex() {
        return userMicSex;
    }

    public void setUserMicSex(String userMicSex) {
        this.userMicSex = userMicSex;
    }

    public String getUserRichLv() {
        return userRichLv;
    }

    public void setUserRichLv(String userRichLv) {
        this.userRichLv = userRichLv;
    }

    public String getGuardName() {
//        'gold', 'silver', 'bronze'
        if (TtRoomConstans.GUARD_GOLD.equals(getGuardType())) {
            return HnUiUtils.getString(R.string.radio_guard_lv_3);
        } else if (TtRoomConstans.GUARD_SILVER.equals(getGuardType())) {
            return HnUiUtils.getString(R.string.radio_guard_lv_2);
        } else {
            return HnUiUtils.getString(R.string.radio_guard_lv_1);
        }
    }

    public void setGuardName(String guardName) {
        this.guardName = guardName;
    }

    public String getGuardType() {
        return guardType;
    }

    public void setGuardType(String guardType) {
        this.guardType = guardType;
    }

    public boolean isCollectFlg() {
        return collectFlg;
    }

    public void setCollectFlg(boolean collectFlg) {
        this.collectFlg = collectFlg;
    }

    public boolean isUserShowNew() {
        return userShowNew;
    }

    public void setUserShowNew(boolean userShowNew) {
        this.userShowNew = userShowNew;
    }

    public String getRoomId() {
        return roomId;
    }

    public void setRoomId(String roomId) {
        this.roomId = roomId;
    }

    public String getGiftCoin() {
        return giftCoin;
    }

    public void setGiftCoin(String giftCoin) {
        this.giftCoin = giftCoin;
    }

    public String getUserSex() {
        return userSex;
    }

    public void setUserSex(String userSex) {
        this.userSex = userSex;
    }

    public String getUserMicId() {
        return userMicId;
    }

    public void setUserMicId(String userMicId) {
        this.userMicId = userMicId;
    }

    public String getUserMicName() {
        return userMicName;
    }

    public void setUserMicName(String userMicName) {
        this.userMicName = userMicName;
    }

    public String getGiftNumber() {
        return giftNumber;
    }

    public void setGiftNumber(String giftNumber) {
        this.giftNumber = giftNumber;
    }

    public String getGiftName() {
        return giftName;
    }

    public void setGiftName(String giftName) {
        this.giftName = giftName;
    }


    public String getGiftLogo() {
        return giftLogo;
    }

    public void setGiftLogo(String giftLogo) {
        this.giftLogo = giftLogo;
    }

    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public HnColorfulNicknameBean getUserColorfulNickname() {
        return userColorfulNickname;
    }

    public void setUserColorfulNickname(HnColorfulNicknameBean userColorfulNickname) {
        this.userColorfulNickname = userColorfulNickname;
    }

    public String getUserAvater() {
        return userAvater;
    }

    public void setUserAvater(String userAvater) {
        this.userAvater = userAvater;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getContentNickname() {
        return contentNickname;
    }

    public HnColorfulNicknameBean getContentColorfulNickname() {
        return contentColorfulNickname;
    }

    public String getHintTrad() {
        return "  踩着  ";
    }

    public String getUserMicNameMaxLength() {
        if (!TextUtils.isEmpty(getUserMicName())) {
            if (getUserMicName().length() > 6) {
                return getUserMicName().substring(0, 5) + "...";
            }
            return getUserMicName();
        } else {
            return "";
        }
    }

    /**
     * 获取自己的昵称
     */
    public String getUserNameMaxLength() {
        if (!TextUtils.isEmpty(getUserName())) {
            if (getUserName().length() > 6) {
                return getUserName().substring(0, 5) + "...";
            }
            return getUserName();
        } else {
            return "";
        }
    }

    @Override
    public int getItemType() {
        return itemType;
    }


    public static class Builder{
        private int itemType;
        private String treasureIcon;
        private String treasureNum;
        private String treasureName;
        private String content;
        private String contentNickname;
        private HnColorfulNicknameBean contentColorfulNickname;
        private String color_word;
        private String word_color;
        private String userId;
        private String userNumber;
        private String userName;
        private HnColorfulNicknameBean userColorfulNickname;
        private String userAvater;
        private String userSex;
        private String userRichLv;
        private String userCharmLv;
        private String userNobilitySource;
        private String userTitleSource;
        private String userType;
        private String userMicId;
        private String userMicName;
        private String userMicAvatar;
        private String userMicSex;
        private String giftName;
        private String giftNumber;
        private String giftLogo;
        private String giftCoin;
        private String bouns;
        private String guardType;
        private String guardName;
        private String roomId;
        private String roomName;
        private boolean isHouse = false;//是否房主
        private boolean userShowNew = false;
        private boolean collectFlg = false;//收藏房间
        private boolean followFlg = false;//关注主播
        private boolean isUpSeat = false;//true:上麦  false:下麦
        private String repacketType;
        private String repacketId;
        private String redpacketMsg;
        private int enter_room_day_number;
        private String msg;//金蛋文案
        private String fans_group_user_level;
        private String fans_group_name;
        private String user_agent_category;//渠道 1 2 3
        private String send_gift_text;
        private boolean isLuck;//是否幸运矿池
        private Object obj;
        private List<Object> objectList;
        private String tread_on_text = "  踩着  ";//踩人
        private boolean isForbidden = false;
        private String forbidden_msg;
        private String is_last_month_super_user;//是否是上月超豪用户；Y或N
        private String user_bubble_source;
        ///倒计时显示时间
        private String count_down_time;
        private long createTime;

        private String cattleName;
        private String cattleOdds;
        private String gameId;
        private String treasure_combo_times;

        private String floatUrl;
        private String floatText;
        private String conversationText;

        private List<HnRoomImGiftMsgEntity.DataBean.GiftBean> gift_list;

        public Builder setGiftList(List<HnRoomImGiftMsgEntity.DataBean.GiftBean> gift_list) {
            this.gift_list = gift_list;
            return this;
        }


        public Builder setFloatUrl(String floatUrl) {
            this.floatUrl = floatUrl;
            return this;
        }

        public Builder setFloatText(String floatText) {
            this.floatText = floatText;
            return this;
        }
        public Builder setConversationText(String conversationText) {
            this.conversationText = conversationText;
            return this;
        }

        public Builder setCattleName(String cattleName) {
            this.cattleName = cattleName;
            return this;
        }
        public Builder setCattleOdd(String cattleOdds) {
            this.cattleOdds = cattleOdds;
            return this;
        }

        public Builder setGameId(String gameId) {
            this.gameId = gameId;
            return this;
        }

        public Builder setTreasure_Combo_Times(String treasure_combo_times) {
            this.treasure_combo_times = treasure_combo_times;
            return this;
        }



        public Builder setUser_bubble_source(String user_bubble_source) {
            this.user_bubble_source = user_bubble_source;
            return this;
        }

        public Builder setIs_last_month_super_user(String is_last_month_super_user) {
            this.is_last_month_super_user = is_last_month_super_user;
            return this;
        }

        public Builder setForbiddenMsg(String forbidden_msg) {
            this.forbidden_msg = forbidden_msg;
            return this;
        }

        public Builder setIsForbidden(boolean isForbidden) {
            this.isForbidden = isForbidden;
            return this;
        }

        public Builder setTread_on_text(String tread_on_text) {
            this.tread_on_text = tread_on_text;
            return this;
        }

        public void setObjectList(List<Object> objectList) {
            this.objectList = objectList;
        }
        public Object getObj() {
            return obj;
        }

        public Builder setObj(Object obj) {
            this.obj = obj;
            return this;
        }

        public boolean isLuck() {
            return isLuck;
        }

        public Builder setLuck(boolean luck) {
            isLuck = luck;
            return this;
        }

        public Builder setItemType(int itemType) {
            this.itemType = itemType;
            return this;
        }

        public Builder setTreasureIcon(String treasureIcon) {
            this.treasureIcon = treasureIcon;
            return this;
        }

        public Builder setTreasureNum(String treasureNum) {
            this.treasureNum = treasureNum;
            return this;
        }

        public Builder setTreasureName(String treasureName) {
            this.treasureName = treasureName;
            return this;
        }

        public Builder setContent(String content) {
            this.content = content;
            return this;
        }

        public Builder setContentNickname(String contentNickname) {
            this.contentNickname = contentNickname;
            return this;
        }

        public Builder setContentColorfulNickname(HnColorfulNicknameBean contentColorfulNickname) {
            this.contentColorfulNickname = contentColorfulNickname;
            return this;
        }

        public Builder setColor_word(String color_word) {
            this.color_word = color_word;
            return this;
        }
        public Builder setBouns(String bouns) {
            this.bouns = bouns;
            return this;
        }

        public Builder setWord_color(String word_color) {
            this.word_color = word_color;
            return this;
        }

        public Builder setUserId(String userId) {
            this.userId = userId;
            return this;
        }

        public Builder setUserNumber(String userNumber) {
            this.userNumber = userNumber;
            return this;
        }

        public Builder setUserName(String userName) {
            this.userName = userName;
            return this;
        }

        public Builder setUserColorfulNickname(HnColorfulNicknameBean userColorfulNickname) {
            this.userColorfulNickname = userColorfulNickname;
            return this;
        }

        public Builder setUserAvater(String userAvater) {
            this.userAvater = userAvater;
            return this;
        }

        public Builder setUserSex(String userSex) {
            this.userSex = userSex;
            return this;
        }

        public Builder setUserRichLv(String userRichLv) {
            this.userRichLv = userRichLv;
            return this;
        }

        public Builder setUserCharmLv(String userCharmLv) {
            this.userCharmLv = userCharmLv;
            return this;
        }

        public Builder setUserNobilitySource(String userNobilitySource) {
            this.userNobilitySource = userNobilitySource;
            return this;
        }

        public Builder setUserTitleSource(String userTitleSource) {
            this.userTitleSource = userTitleSource;
            return this;
        }

        public Builder setUserType(String userType) {
            this.userType = userType;
            return this;
        }

        public Builder setUserMicId(String userMicId) {
            this.userMicId = userMicId;
            return this;
        }

        public Builder setUserMicName(String userMicName) {
            this.userMicName = userMicName;
            return this;
        }

        public Builder setUserMicAvatar(String userMicAvatar) {
            this.userMicAvatar = userMicAvatar;
            return this;
        }

        public Builder setUserMicSex(String userMicSex) {
            this.userMicSex = userMicSex;
            return this;
        }

        public Builder setGiftName(String giftName) {
            this.giftName = giftName;
            return this;
        }

        public Builder setGiftNumber(String giftNumber) {
            this.giftNumber = giftNumber;
            return this;
        }

        public Builder setGiftLogo(String giftLogo) {
            this.giftLogo = giftLogo;
            return this;
        }

        public Builder setGiftCoin(String giftCoin) {
            this.giftCoin = giftCoin;
            return this;
        }

        public Builder setGuardType(String guardType) {
            this.guardType = guardType;
            return this;
        }

        public Builder setGuardName(String guardName) {
            this.guardName = guardName;
            return this;
        }

        public Builder setRoomId(String roomId) {
            this.roomId = roomId;
            return this;
        }

        public Builder setRoomName(String roomName) {
            this.roomName = roomName;
            return this;
        }

        public Builder setHouse(boolean house) {
            isHouse = house;
            return this;
        }

        public Builder setUserShowNew(boolean userShowNew) {
            this.userShowNew = userShowNew;
            return this;
        }

        public Builder setCollectFlg(boolean collectFlg) {
            this.collectFlg = collectFlg;
            return this;
        }

        public Builder setFollowFlg(boolean followFlg) {
            this.followFlg = followFlg;
            return this;
        }

        public Builder setUpSeat(boolean upSeat) {
            isUpSeat = upSeat;
            return this;
        }

        public Builder setRepacketType(String repacketType) {
            this.repacketType = repacketType;
            return this;
        }

        public Builder setRepacketId(String repacketId) {
            this.repacketId = repacketId;
            return this;
        }

        public Builder setRedpacketMsg(String redpacketMsg) {
            this.redpacketMsg = redpacketMsg;
            return this;
        }

        public Builder setEnter_room_day_number(int enter_room_day_number) {
            this.enter_room_day_number = enter_room_day_number;
            return this;
        }

        public Builder setMsg(String msg) {
            this.msg = msg;
            return this;
        }

        public Builder setFans_group_user_level(String fans_group_user_level) {
            this.fans_group_user_level = fans_group_user_level;
            return this;
        }

        public Builder setFans_group_name(String fans_group_name) {
            this.fans_group_name = fans_group_name;
            return this;
        }

        public Builder setUser_agent_category(String user_agent_category) {
            this.user_agent_category = user_agent_category;
            return this;
        }
        public Builder setSend_gift_text(String send_gift_text) {
            this.send_gift_text = send_gift_text;
            return this;
        }

        public Builder setCount_down_time(String count_down_time) {
            this.count_down_time = count_down_time;
            return this;
        }


        public Builder setCreateTime(long createTime) {
            this.createTime = createTime;
            return this;
        }

        public HnRoomPublicChatBean build() {
            return new HnRoomPublicChatBean(this);
        }
    }
}
