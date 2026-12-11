package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.reslibrarytwo.bean.HnUserBubbleBean;
import com.reslibrarytwo.bean.HnUserBubbleGifListBean;

import java.util.List;

/**
 */

public class HnMessageListDataModel extends BaseResponseModel {

    /**
     * d : {"user_dialog":[{"user_id":"21","user_nickname":"鹰潭的小卢","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/static/images/head/sex1.png","content":"**你好**1231","unread":"3","update_time":"1561436080"}]}
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        private List<UserDialogBean> user_dialog;
        private HnPublicChatTopModel.DBean.TopMsgBean top_message;
        private StrangerBean stranger;

        public StrangerBean getStranger() {
            return stranger;
        }

        public void setStranger(StrangerBean stranger) {
            this.stranger = stranger;
        }

        public HnPublicChatTopModel.DBean.TopMsgBean getTop_message() {
            return top_message;
        }

        public void setTop_message(HnPublicChatTopModel.DBean.TopMsgBean top_message) {
            this.top_message = top_message;
        }

        public List<UserDialogBean> getUser_dialog() {
            return user_dialog;
        }

        public void setUser_dialog(List<UserDialogBean> user_dialog) {
            this.user_dialog = user_dialog;
        }

        public static class UserDialogBean implements MultiItemEntity {

            public static final int TYPE_NORMAL = 0;
            public static final int TYPE_STRANGER = 1;

            public UserDialogBean() {
            }
            public UserDialogBean(int itemType) {
                this.itemType = itemType;
            }
            public UserDialogBean(String user_id, String user_nickname, String content, int unread,String update_time) {
                this.user_id = user_id;
                this.user_nickname = user_nickname;
                this.content = content;
                this.unread = unread;
                this.update_time = update_time;

            }

            /**
             * user_id : 21
             * user_nickname : 鹰潭的小卢
             * user_avatar : https://lebolive-1255651273.image.myqcloud.com/static/images/head/sex1.png
             * content : **你好**1231
             * unread : 3
             * update_time : 1561436080
             */

            private String user_id;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String content;
            private String user_chat_dialog_top_time;
            private int unread;
            private String update_time;
            private String user_show_new = "N";

            private String user_frame_source;
            private HnUserBubbleBean user_bubble_info;

            private String user_agent_category;
            private int itemType;
            private boolean last_forbid;
            private String is_last_month_super_user;
            //（N=普通用户、S=超管、R=机器人）
            private String user_group_flg;

            public String getUser_group_flg() {
                return user_group_flg;
            }

            public void setUser_group_flg(String user_group_flg) {
                this.user_group_flg = user_group_flg;
            }

            public String getIs_last_month_super_user() {
                return is_last_month_super_user;
            }

            public void setIs_last_month_super_user(String is_last_month_super_user) {
                this.is_last_month_super_user = is_last_month_super_user;
            }

            public boolean isLast_forbid() {
                return last_forbid;
            }

            public void setLast_forbid(boolean last_forbid) {
                this.last_forbid = last_forbid;
            }

            public void setItemType(int itemType) {
                this.itemType = itemType;
            }

            public String getUser_agent_category() {
                return user_agent_category;
            }

            public void setUser_agent_category(String user_agent_category) {
                this.user_agent_category = user_agent_category;
            }

            public String getUser_chat_dialog_top_time() {
                return user_chat_dialog_top_time;
            }

            public void setUser_chat_dialog_top_time(String user_chat_dialog_top_time) {
                this.user_chat_dialog_top_time = user_chat_dialog_top_time;
            }

            public HnUserBubbleBean getUser_bubble_info() {
                return user_bubble_info;
            }

            public void setUser_bubble_info(HnUserBubbleBean user_bubble_info) {
                this.user_bubble_info = user_bubble_info;
            }

            public String getUser_frame_source() {
                return user_frame_source;
            }

            public void setUser_frame_source(String user_frame_source) {
                this.user_frame_source = user_frame_source;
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

            public String getContent() {
                return content;
            }

            public void setContent(String content) {
                this.content = content;
            }

            public int getUnread() {
                return unread;
            }

            public void setUnread(int unread) {
                this.unread = unread;
            }

            public String getUpdate_time() {
                return update_time;
            }

            public void setUpdate_time(String update_time) {
                this.update_time = update_time;
            }

            @Override
            public int getItemType() {
                return itemType;
            }
        }

        public static class StrangerBean {
            private String content;
            private String time;
            private String user_id;
            private int unread_num;//大于0有未读陌生人消息，否则没有

            public String getUser_id() {
                return user_id;
            }

            public void setUser_id(String user_id) {
                this.user_id = user_id;
            }

            public String getTime() {
                return time;
            }

            public void setTime(String time) {
                this.time = time;
            }

            public String getContent() {
                return content;
            }

            public void setContent(String content) {
                this.content = content;
            }

            public int getUnread_num() {
                return unread_num;
            }

            public void setUnread_num(int unread_num) {
                this.unread_num = unread_num;
            }
        }
    }
}
