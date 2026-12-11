package com.hn.library.anim.danmaku;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;


/**
 *弹幕类
 */

public class HnDanmakuSocketBean {
    public static final String Start_Snatch="start_snatch";//发动抢聊特权
    public static final String New_Guard="new_guard";//新守护
    public static final String Guard_Level_Up="guard_level_up";//守护等级提升
    public static final String High_Level_UserOnline="high_level_user_online";//高等级用户进入

    /**
     * type : scroll_msg
     * msg : 飘屏消息
     * data : {"type":"guard_level_up","info":{"user_nickname":"1181732245amxij11151741020","user_avatar":"http://tvax4.sinaimg.cn/crop.0.0.40.40.180/007dqVi7ly8ftm2u9xgx9j3014014a9t.jpg","anchor_user_nickname":"Steven09131112487","anchor_user_avatar":"http://thirdwx.qlogo.cn/mmopen/vi_32/DYAIOgq83eqiaMzLBn0wU7UqvVEsicpYunuqbxta3QKiaCBnpibBrCvluCDqH0ZJiaq7pue7DnC7yh2ZNMYaoVj9JCw/132","new_level_name":"土豪守护","content":"恭喜 Steven09131112487 的守护榜单等级到达 土豪守护，守护者是 1181732245amxij11151741020"}}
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
         * type : guard_level_up
         * info : {"user_nickname":"1181732245amxij11151741020","user_avatar":"http://tvax4.sinaimg.cn/crop.0.0.40.40.180/007dqVi7ly8ftm2u9xgx9j3014014a9t.jpg","anchor_user_nickname":"Steven09131112487","anchor_user_avatar":"http://thirdwx.qlogo.cn/mmopen/vi_32/DYAIOgq83eqiaMzLBn0wU7UqvVEsicpYunuqbxta3QKiaCBnpibBrCvluCDqH0ZJiaq7pue7DnC7yh2ZNMYaoVj9JCw/132","new_level_name":"土豪守护","content":"恭喜 Steven09131112487 的守护榜单等级到达 土豪守护，守护者是 1181732245amxij11151741020"}
         */

        private String type;
        private InfoBean info;

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public InfoBean getInfo() {
            return info;
        }

        public void setInfo(InfoBean info) {
            this.info = info;
        }

        public static class InfoBean {
            /**
             * user_nickname : 1181732245amxij11151741020
             * user_avatar : http://tvax4.sinaimg.cn/crop.0.0.40.40.180/007dqVi7ly8ftm2u9xgx9j3014014a9t.jpg
             * anchor_user_nickname : Steven09131112487
             * anchor_user_avatar : http://thirdwx.qlogo.cn/mmopen/vi_32/DYAIOgq83eqiaMzLBn0wU7UqvVEsicpYunuqbxta3QKiaCBnpibBrCvluCDqH0ZJiaq7pue7DnC7yh2ZNMYaoVj9JCw/132
             * new_level_name : 土豪守护
             * content : 恭喜 Steven09131112487 的守护榜单等级到达 土豪守护，守护者是 1181732245amxij11151741020
             */

            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String anchor_user_nickname;
            private String anchor_user_avatar;
            private String new_level_name;
            private String content;
            private String title;

            public String getTitle() {
                return title;
            }

            public void setTitle(String title) {
                this.title = title;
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

            public String getAnchor_user_nickname() {
                return anchor_user_nickname;
            }

            public void setAnchor_user_nickname(String anchor_user_nickname) {
                this.anchor_user_nickname = anchor_user_nickname;
            }

            public String getAnchor_user_avatar() {
                return anchor_user_avatar;
            }

            public void setAnchor_user_avatar(String anchor_user_avatar) {
                this.anchor_user_avatar = anchor_user_avatar;
            }

            public String getNew_level_name() {
                return new_level_name;
            }

            public void setNew_level_name(String new_level_name) {
                this.new_level_name = new_level_name;
            }

            public String getContent() {
                return content;
            }

            public void setContent(String content) {
                this.content = content;
            }
        }
    }
}
