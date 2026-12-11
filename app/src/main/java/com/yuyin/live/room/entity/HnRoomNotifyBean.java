package com.yuyin.live.room.entity;

import java.util.List;

public class HnRoomNotifyBean {
    public static final String Notify_GiftAllRoom="giftAllRoom";//全服飘屏
    public static final String Notify_EggAllRoom="eggAllRoom";
    public static final String Notify_EggSingleRoom="eggSingleRoom";
    public static final String Notify_BoxGiftRoom="boxGiftRoom";
//    public static final String Notify_TurntableReward="turntableReward";//大转盘
    public static final String Notify_TreasureChest="TreasureChest";//宝箱
//    public static final String Notify_Nugget="Notify_Nugget";//挖矿
//    public static final String Notify_Alchemical="Notify_Alchemical";//炼金
//    public static final String Notify_Forest="Notify_Forest";//茶会
//    public static final String Notify_SpaceTravel="Notify_SpaceTravel";//星空环游
//    public static final String Notify_Cattle="Notify_Cattle";//荒漠捕牛
//    public static final String Notify_Capsule="Notify_Capsule";//摩天轮
//    public static final String Notify_Dragon="Notify_Dragon";//神龙秘宝
//    public static final String Notify_DragonBouns="Notify_DragonBouns";//神龙秘宝(彩金)

    public static final String Notify_GameReward="Notify_GameReward";//所有游戏的礼物消息
    public static final String SCROLL_SHOW_NOTIFY="scroll_show_notify";//所有游戏的礼物消息



    private String notifyType;

    private String userName;
    private String userId;
    private String userAvatar;

    private String otherUserName;
    private String otherUserId;

    private String giftName;
    private String giftIcon;
    private String giftNumber;
    private String giftCoin;
    private String bouns;
    private String boxIcon;
    private String boxNumber;

    private String roomId;

    private String treasureName;
    private String treasureNum;

    private String send_gift_text;
    private String msg;//金蛋文案

    private boolean isLuck;//是否幸运矿池

    private String cattleName;//捕牛名字
    private String cattleOdd;//捕牛倍率


    private String floatUrl;
    private String floatText;
    private String conversationText;
    private String showParam;


    public String getShowParam() {
        return showParam;
    }

    public void setShowParam(String showParam) {
        this.showParam = showParam;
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

    public String getCattleName() {
        return cattleName;
    }

    public void setCattleName(String cattleName) {
        this.cattleName = cattleName;
    }

    public String getCattleOdd() {
        return cattleOdd;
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

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public String getSend_gift_text() {
        return send_gift_text;
    }

    public void setSend_gift_text(String send_gift_text) {
        this.send_gift_text = send_gift_text;
    }

    public String getTreasureName() {
        return treasureName;
    }

    public void setTreasureName(String treasureName) {
        this.treasureName = treasureName;
    }

    public String getTreasureNum() {
        return treasureNum;
    }

    public void setTreasureNum(String treasureNum) {
        this.treasureNum = treasureNum;
    }

    public HnRoomNotifyBean(String notifyType, String userName, String otherUserName,
                            String giftName, String giftIcon, String giftNumber,
                            String treasureName, String treasureNum, int a) {
        this.notifyType = notifyType;
        this.userName = userName;
        this.otherUserName = otherUserName;
        this.giftName = giftName;
        this.giftIcon = giftIcon;
        this.giftNumber = giftNumber;
        this.treasureName = treasureName;
        this.treasureNum = treasureNum;
    }

    @Deprecated
    public HnRoomNotifyBean(String notifyType, String userName, String userAvatar, String otherUserName, String giftName, String giftIcon, String giftNumber,String giftCoin) {
        this.notifyType = notifyType;
        this.userName = userName;
        this.userAvatar = userAvatar;
        this.otherUserName = otherUserName;
        this.giftName = giftName;
        this.giftIcon = giftIcon;
        this.giftNumber = giftNumber;
        this.giftCoin = giftCoin;
    }

    public HnRoomNotifyBean(String notifyType, String userName, String gift_name, String gift_logo, String gift_number,String cattleName,String cattleOdd) {
        this.notifyType = notifyType;
        this.userName = userName;
        this.giftName = gift_name;
        this.giftIcon = gift_logo;
        this.giftNumber = gift_number;
        this.cattleName = cattleName;
        this.cattleOdd = cattleOdd;
    }

    public HnRoomNotifyBean(String notifyType, String userName,
                            String userAvatar, String otherUserName,
                            String giftName, String giftIcon,
                            String giftNumber,String giftCoin,
                            String send_gift_text,boolean a) {
        this.notifyType = notifyType;
        this.userName = userName;
        this.userAvatar = userAvatar;
        this.otherUserName = otherUserName;
        this.giftName = giftName;
        this.giftIcon = giftIcon;
        this.giftNumber = giftNumber;
        this.giftCoin = giftCoin;
        this.send_gift_text = send_gift_text;
    }

    public HnRoomNotifyBean(String notifyType, String userName,
                            String userAvatar, String otherUserName,
                            String giftName, String giftIcon,
                            String giftNumber,String giftCoin,
                            String roomId,String send_gift_text,boolean a) {
        this.notifyType = notifyType;
        this.userName = userName;
        this.userAvatar = userAvatar;
        this.otherUserName = otherUserName;
        this.giftName = giftName;
        this.giftIcon = giftIcon;
        this.giftNumber = giftNumber;
        this.giftCoin = giftCoin;
        this.roomId = roomId;
        this.send_gift_text = send_gift_text;
    }

    @Deprecated
    public HnRoomNotifyBean(String notifyType, String userName, String userAvatar, String otherUserName, String giftName, String giftIcon, String giftNumber,String giftCoin,String roomId) {
        this.notifyType = notifyType;
        this.userName = userName;
        this.userAvatar = userAvatar;
        this.otherUserName = otherUserName;
        this.giftName = giftName;
        this.giftIcon = giftIcon;
        this.giftNumber = giftNumber;
        this.giftCoin = giftCoin;
        this.roomId = roomId;
    }

    public HnRoomNotifyBean(String notifyType, String userName, String userAvatar,
                            String giftName, String giftIcon, String giftNumber,
                            String giftCoin,boolean a,String msg) {
        this.notifyType = notifyType;
        this.userName = userName;
        this.userAvatar = userAvatar;
        this.giftName = giftName;
        this.giftIcon = giftIcon;
        this.giftNumber = giftNumber;
        this.giftCoin = giftCoin;
        this.msg = msg;
    }


    public HnRoomNotifyBean(String notifyType, String userName, String userAvatar, String otherUserName, String giftName, String giftIcon,
                            String giftNumber, String giftCoin, String boxIcon, String boxNumber) {
        this.notifyType = notifyType;
        this.userName = userName;
        this.userAvatar = userAvatar;
        this.otherUserName = otherUserName;
        this.giftName = giftName;
        this.giftIcon = giftIcon;
        this.giftNumber = giftNumber;
        this.giftCoin = giftCoin;
        this.boxIcon = boxIcon;
        this.boxNumber = boxNumber;
    }

    /**
     *
     */
    public HnRoomNotifyBean(String notifyType, String userName, String userAvatar, String otherUserName, String giftName, String giftIcon,
                            String giftNumber, String giftCoin, String boxIcon, String boxNumber,String roomId) {
        this.notifyType = notifyType;
        this.userName = userName;
        this.userAvatar = userAvatar;
        this.otherUserName = otherUserName;
        this.giftName = giftName;
        this.giftIcon = giftIcon;
        this.giftNumber = giftNumber;
        this.giftCoin = giftCoin;
        this.boxIcon = boxIcon;
        this.boxNumber = boxNumber;
        this.roomId = roomId;
    }

//    public HnRoomNotifyBean(String notifyType, String userName, String gift_name, String gift_logo, String gift_number) {
//        this.notifyType = notifyType;
//        this.userName = userName;
//        this.giftName = gift_name;
//        this.giftIcon = gift_logo;
//        this.giftNumber = gift_number;
//    }



    public HnRoomNotifyBean(
            String notifyType,
            String userName,
            String gift_name,
            String giftCoin,
            String gift_logo,
            boolean isLuck
    ) {
        this.notifyType = notifyType;
        this.userName = userName;
        this.giftName = gift_name;
        this.giftIcon = gift_logo;
        this.giftCoin = giftCoin;
        this.isLuck = isLuck;
    }
    public HnRoomNotifyBean(
            String notifyType,
            String floatUrl,
            String floatText,
            String conversationText,
            String showParam

    ) {
        this.notifyType = notifyType;
        this.floatUrl = floatUrl;
        this.floatText = floatText;
        this.conversationText = conversationText;
        this.showParam = showParam;
    }




    public List<HnRoomImGiftMsgEntity.DataBean.GiftBean> getGiftList() {
        return giftList;
    }

    private List<HnRoomImGiftMsgEntity.DataBean.GiftBean> giftList;
    private String gameName;

    public String getGameName() {
        return gameName;
    }

    public HnRoomNotifyBean(String notifyType, String userName, String gameName, List<HnRoomImGiftMsgEntity.DataBean.GiftBean> giftList) {
        this.notifyType = notifyType;
        this.userName = userName;
        this.gameName = gameName;
        this.giftList = giftList;
    }

    public HnRoomNotifyBean(String notifyType, String userName, String gameName, List<HnRoomImGiftMsgEntity.DataBean.GiftBean> giftList,String bouns) {
        this.notifyType = notifyType;
        this.userName = userName;
        this.gameName = gameName;
        this.giftList = giftList;
        this.bouns = bouns;
    }
    public String getBouns() {
        return bouns;
    }

    public void setBouns(String bouns) {
        this.bouns = bouns;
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

    public String getNotifyType() {
        return notifyType;
    }

    public void setNotifyType(String notifyType) {
        this.notifyType = notifyType;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUserAvatar() {
        return userAvatar;
    }

    public void setUserAvatar(String userAvatar) {
        this.userAvatar = userAvatar;
    }

    public String getOtherUserName() {
        return otherUserName;
    }

    public void setOtherUserName(String otherUserName) {
        this.otherUserName = otherUserName;
    }

    public String getOtherUserId() {
        return otherUserId;
    }

    public void setOtherUserId(String otherUserId) {
        this.otherUserId = otherUserId;
    }

    public String getGiftName() {
        return giftName;
    }

    public void setGiftName(String giftName) {
        this.giftName = giftName;
    }

    public String getGiftIcon() {
        return giftIcon;
    }

    public void setGiftIcon(String giftIcon) {
        this.giftIcon = giftIcon;
    }

    public String getGiftNumber() {
        return giftNumber;
    }

    public void setGiftNumber(String giftNumber) {
        this.giftNumber = giftNumber;
    }

    public String getBoxIcon() {
        return boxIcon;
    }

    public void setBoxIcon(String boxIcon) {
        this.boxIcon = boxIcon;
    }

    public String getBoxNumber() {
        return boxNumber;
    }

    public void setBoxNumber(String boxNumber) {
        this.boxNumber = boxNumber;
    }
}
