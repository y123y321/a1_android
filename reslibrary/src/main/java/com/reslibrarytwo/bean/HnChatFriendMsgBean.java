package com.reslibrarytwo.bean;

import java.io.Serializable;

/**
 */

public class HnChatFriendMsgBean  implements Serializable{

    private String friendUid="-1";
    private String friendHead;
    private String friendName;
    private HnColorfulNicknameBean user_colorful_nickname;
    private String content;

    private String user_frame_source;
    private HnUserBubbleBean user_bubble_info;

    public HnChatFriendMsgBean() {
    }

    public HnChatFriendMsgBean(String friendUid, String friendHead, String friendName) {
        this.friendUid = friendUid;
        this.friendHead = friendHead;
        this.friendName = friendName;
    }
    public HnChatFriendMsgBean(String friendUid, String friendHead, String friendName,String content) {
        this.friendUid = friendUid;
        this.friendHead = friendHead;
        this.friendName = friendName;
        this.content = content;
    }

    public HnChatFriendMsgBean(String friendUid, String friendHead, String friendName, String user_frame_source, HnUserBubbleBean user_bubble_info) {
        this.friendUid = friendUid;
        this.friendHead = friendHead;
        this.friendName = friendName;
        this.user_frame_source = user_frame_source;
        this.user_bubble_info = user_bubble_info;
    }

    public HnUserBubbleBean getUser_bubble_info() {
        return user_bubble_info;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setUser_bubble_info(HnUserBubbleBean user_bubble_info) {
        this.user_bubble_info = user_bubble_info;
    }

    public String getFriendUid() {
        return friendUid;
    }

    public void setFriendUid(String friendUid) {
        this.friendUid = friendUid;
    }

    public String getFriendHead() {
        return friendHead;
    }

    public void setFriendHead(String friendHead) {
        this.friendHead = friendHead;
    }

    public String getFriendName() {
        return friendName;
    }

    public void setFriendName(String friendName) {
        this.friendName = friendName;
    }

    public HnColorfulNicknameBean getUser_colorful_nickname() {
        return user_colorful_nickname;
    }

    public void setUser_colorful_nickname(HnColorfulNicknameBean user_colorful_nickname) {
        this.user_colorful_nickname = user_colorful_nickname;
    }

    public String getUser_frame_source() {
        return user_frame_source;
    }

    public void setUser_frame_source(String user_frame_source) {
        this.user_frame_source = user_frame_source;
    }


}
