package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import java.util.List;

public class HnRoomChatRecordModel extends BaseResponseModel {


    /**
     * d : {"list":[{"user_id":"429","user_number":"66666666","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20210408/1617865878744188.gif","user_nickname":"429","user_gender":"male","content":"[微笑]","user_group_flg":"S","user_rich_level":"55","user_charm_level":"56","user_nobility_level":"6","user_title_id":"0","user_nobility_flg":"Y","chat_type":"word","user_title_source":"","user_role_flg":"super_admin","user_show_new":"N","user_radio_guard_top_flg":"","user_nobility_source":"https://tiantong-1259630769.image.myqcloud.com/image/20200816/1597542949737984.png"},{"user_id":"429","user_number":"66666666","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20210408/1617865878744188.gif","user_nickname":"429","user_gender":"male","content":"就这样吧","user_group_flg":"S","user_rich_level":"55","user_charm_level":"56","user_nobility_level":"6","user_title_id":"0","user_nobility_flg":"Y","chat_type":"word","user_title_source":"","user_role_flg":"super_admin","user_show_new":"N","user_radio_guard_top_flg":"","user_nobility_source":"https://tiantong-1259630769.image.myqcloud.com/image/20200816/1597542949737984.png"},{"user_id":"429","user_number":"66666666","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20210408/1617865878744188.gif","user_nickname":"429","user_gender":"male","content":"https://tiantong-1259630769.image.myqcloud.com/image/20201126/1606361017128453.gif","user_group_flg":"S","user_rich_level":"55","user_charm_level":"56","user_nobility_level":"6","user_title_id":"0","user_nobility_flg":"Y","chat_type":"expression","user_title_source":"","user_role_flg":"super_admin","user_show_new":"N","user_radio_guard_top_flg":"","user_nobility_source":"https://tiantong-1259630769.image.myqcloud.com/image/20200816/1597542949737984.png"},{"user_id":"429","user_number":"66666666","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20210408/1617865878744188.gif","user_nickname":"429","user_gender":"male","content":"111111","user_group_flg":"S","user_rich_level":"55","user_charm_level":"56","user_nobility_level":"6","user_title_id":"0","user_nobility_flg":"Y","chat_type":"word","user_title_source":"","user_role_flg":"super_admin","user_show_new":"N","user_radio_guard_top_flg":"","user_nobility_source":"https://tiantong-1259630769.image.myqcloud.com/image/20200816/1597542949737984.png"},{"user_id":"71","user_number":"66767212","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2020/11/24/e96b11cc45.jpg","user_nickname":"小丸子喜欢麦兜❤","user_gender":"female","content":"你好啊","user_group_flg":"N","user_rich_level":"65","user_charm_level":"59","user_nobility_level":"8","user_title_id":"368","user_nobility_flg":"Y","chat_type":"word","user_title_source":"https://tiantong-1259630769.image.myqcloud.com/image/20210531/1622435455360240.gif","user_role_flg":"normal","user_show_new":"N","user_radio_guard_top_flg":"","user_nobility_source":"https://tiantong-1259630769.image.myqcloud.com/image/20200816/1597542743558705.png"},{"user_id":"432","user_number":"66766971","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/23/1619149741205.png","user_nickname":"432","user_gender":"female","content":"https://tiantong-1259630769.image.myqcloud.com/image/20201126/1606360963439694.gif","user_group_flg":"S","user_rich_level":"53","user_charm_level":"37","user_nobility_level":"5","user_title_id":"0","user_nobility_flg":"Y","chat_type":"expression","user_title_source":"","user_role_flg":"super_admin","user_show_new":"N","user_radio_guard_top_flg":"","user_nobility_source":"https://tiantong-1259630769.image.myqcloud.com/image/20200816/1597543086283065.png"},{"user_id":"26","user_number":"66733024","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/01/15/1610678225252.png","user_nickname":"26","user_gender":"male","content":"12312321","user_group_flg":"N","user_rich_level":"19","user_charm_level":"37","user_nobility_level":"1","user_title_id":"365","user_nobility_flg":"Y","chat_type":"word","user_title_source":"https://tiantong-1259630769.image.myqcloud.com/file/20210531/1622424394520441.gif","user_role_flg":"normal","user_show_new":"N","user_radio_guard_top_flg":"","user_nobility_source":""},{"user_id":"413","user_number":"66760784","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","user_nickname":"413","user_gender":"male","content":"你好啊","user_group_flg":"N","user_rich_level":"52","user_charm_level":"54","user_nobility_level":"5","user_title_id":"0","user_nobility_flg":"Y","chat_type":"word","user_title_source":"","user_role_flg":"normal","user_show_new":"N","user_radio_guard_top_flg":"","user_nobility_source":"https://tiantong-1259630769.image.myqcloud.com/image/20200816/1597543086283065.png"},{"user_id":"408","user_number":"66769035","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2020/11/13/0a2f58b14c.jpg","user_nickname":"408","user_gender":"female","content":"推荐","user_group_flg":"N","user_rich_level":"54","user_charm_level":"25","user_nobility_level":"5","user_title_id":"238","user_nobility_flg":"Y","chat_type":"word","user_title_source":"https://tiantong-1259630769.image.myqcloud.com/file/20200820/1597889681556877.gif","user_role_flg":"normal","user_show_new":"N","user_radio_guard_top_flg":"","user_nobility_source":"https://tiantong-1259630769.image.myqcloud.com/image/20200816/1597543086283065.png"},{"user_id":"487","user_number":"66765234","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/05/21/1621587600060.png","user_nickname":"啦啦啦啦能见你你","user_gender":"female","content":"1","user_group_flg":"N","user_rich_level":"24","user_charm_level":"6","user_nobility_level":"2","user_title_id":"0","user_nobility_flg":"Y","chat_type":"word","user_title_source":"","user_role_flg":"normal","user_show_new":"N","user_radio_guard_top_flg":"","user_nobility_source":"https://tiantong-1259630769.image.myqcloud.com/image/20200816/1597544337550381.png"},{"user_id":"429","user_number":"66666666","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20210408/1617865878744188.gif","user_nickname":"429","user_gender":"male","content":"https://tiantong-1259630769.image.myqcloud.com/image/20201126/1606361017128453.gif","user_group_flg":"S","user_rich_level":"55","user_charm_level":"56","user_nobility_level":"6","user_title_id":"0","user_nobility_flg":"Y","chat_type":"expression","user_title_source":"","user_role_flg":"super_admin","user_show_new":"N","user_radio_guard_top_flg":"","user_nobility_source":"https://tiantong-1259630769.image.myqcloud.com/image/20200816/1597542949737984.png"},{"user_id":"401","user_number":"66754370","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/28/1619602875152.png","user_nickname":"四零一","user_gender":"female","content":"陌陌","user_group_flg":"S","user_rich_level":"55","user_charm_level":"34","user_nobility_level":"6","user_title_id":"238","user_nobility_flg":"Y","chat_type":"word","user_title_source":"https://tiantong-1259630769.image.myqcloud.com/file/20200820/1597889681556877.gif","user_role_flg":"super_admin","user_show_new":"N","user_radio_guard_top_flg":"","user_nobility_source":"https://tiantong-1259630769.image.myqcloud.com/image/20200816/1597542949737984.png"},{"user_id":"432","user_number":"66766971","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/23/1619149741205.png","user_nickname":"432","user_gender":"female","content":"111","user_group_flg":"S","user_rich_level":"53","user_charm_level":"37","user_nobility_level":"5","user_title_id":"0","user_nobility_flg":"Y","chat_type":"word","user_title_source":"","user_role_flg":"super_admin","user_show_new":"N","user_radio_guard_top_flg":"","user_nobility_source":"https://tiantong-1259630769.image.myqcloud.com/image/20200816/1597543086283065.png"},{"user_id":"432","user_number":"66766971","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/23/1619149741205.png","user_nickname":"432","user_gender":"female","content":"你好啊","user_group_flg":"S","user_rich_level":"53","user_charm_level":"37","user_nobility_level":"5","user_title_id":"0","user_nobility_flg":"Y","chat_type":"word","user_title_source":"","user_role_flg":"super_admin","user_show_new":"N","user_radio_guard_top_flg":"","user_nobility_source":"https://tiantong-1259630769.image.myqcloud.com/image/20200816/1597543086283065.png"},{"user_id":"432","user_number":"66766971","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/23/1619149741205.png","user_nickname":"432","user_gender":"female","content":"1111","user_group_flg":"S","user_rich_level":"53","user_charm_level":"37","user_nobility_level":"5","user_title_id":"0","user_nobility_flg":"Y","chat_type":"word","user_title_source":"","user_role_flg":"super_admin","user_show_new":"N","user_radio_guard_top_flg":"","user_nobility_source":"https://tiantong-1259630769.image.myqcloud.com/image/20200816/1597543086283065.png"},{"user_id":"429","user_number":"66666666","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20210408/1617865878744188.gif","user_nickname":"429","user_gender":"male","content":"1111","user_group_flg":"S","user_rich_level":"55","user_charm_level":"56","user_nobility_level":"6","user_title_id":"0","user_nobility_flg":"Y","chat_type":"word","user_title_source":"","user_role_flg":"super_admin","user_show_new":"N","user_radio_guard_top_flg":"","user_nobility_source":"https://tiantong-1259630769.image.myqcloud.com/image/20200816/1597542949737984.png"}]}
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        private List<ListBean> list;

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean {
            /**
             * user_id : 429
             * user_number : 66666666
             * user_avatar : https://tiantong-1259630769.image.myqcloud.com/image/20210408/1617865878744188.gif
             * user_nickname : 429
             * user_gender : male
             * content : [微笑]
             * user_group_flg : S
             * user_rich_level : 55
             * user_charm_level : 56
             * user_nobility_level : 6
             * user_title_id : 0
             * user_nobility_flg : Y
             * chat_type : word
             * user_title_source :
             * user_role_flg : super_admin
             * user_show_new : N
             * user_radio_guard_top_flg :
             * user_nobility_source : https://tiantong-1259630769.image.myqcloud.com/image/20200816/1597542949737984.png
             */

            private String user_id;
            private String user_number;
            private String user_avatar;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_gender;
            private String content;
            private String user_group_flg;
            private String user_rich_level;
            private String user_charm_level;
            private String user_nobility_level;
            private String user_title_id;
            private String user_nobility_flg;
            private String chat_type;
            private String user_title_source;
            private String user_role_flg;
            private String user_show_new;
            private String user_radio_guard_top_flg;
            private String user_nobility_source;
            private String fans_group_user_level;
            private String fans_group_name;
            private String user_agent_category;
            private String is_last_month_super_user;
            private String user_bubble_source;

            public String getUser_bubble_source() {
                return user_bubble_source;
            }

            public void setUser_bubble_source(String user_bubble_source) {
                this.user_bubble_source = user_bubble_source;
            }

            public String getIs_last_month_super_user() {
                return is_last_month_super_user;
            }

            public void setIs_last_month_super_user(String is_last_month_super_user) {
                this.is_last_month_super_user = is_last_month_super_user;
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

            public String getUser_avatar() {
                return user_avatar;
            }

            public void setUser_avatar(String user_avatar) {
                this.user_avatar = user_avatar;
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

            public String getUser_gender() {
                return user_gender;
            }

            public void setUser_gender(String user_gender) {
                this.user_gender = user_gender;
            }

            public String getContent() {
                return content;
            }

            public void setContent(String content) {
                this.content = content;
            }

            public String getUser_group_flg() {
                return user_group_flg;
            }

            public void setUser_group_flg(String user_group_flg) {
                this.user_group_flg = user_group_flg;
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

            public String getUser_nobility_level() {
                return user_nobility_level;
            }

            public void setUser_nobility_level(String user_nobility_level) {
                this.user_nobility_level = user_nobility_level;
            }

            public String getUser_title_id() {
                return user_title_id;
            }

            public void setUser_title_id(String user_title_id) {
                this.user_title_id = user_title_id;
            }

            public String getUser_nobility_flg() {
                return user_nobility_flg;
            }

            public void setUser_nobility_flg(String user_nobility_flg) {
                this.user_nobility_flg = user_nobility_flg;
            }

            public String getChat_type() {
                return chat_type;
            }

            public void setChat_type(String chat_type) {
                this.chat_type = chat_type;
            }

            public String getUser_title_source() {
                return user_title_source;
            }

            public void setUser_title_source(String user_title_source) {
                this.user_title_source = user_title_source;
            }

            public String getUser_role_flg() {
                return user_role_flg;
            }

            public void setUser_role_flg(String user_role_flg) {
                this.user_role_flg = user_role_flg;
            }

            public String getUser_show_new() {
                return user_show_new;
            }

            public void setUser_show_new(String user_show_new) {
                this.user_show_new = user_show_new;
            }

            public String getUser_radio_guard_top_flg() {
                return user_radio_guard_top_flg;
            }

            public void setUser_radio_guard_top_flg(String user_radio_guard_top_flg) {
                this.user_radio_guard_top_flg = user_radio_guard_top_flg;
            }

            public String getUser_nobility_source() {
                return user_nobility_source;
            }

            public void setUser_nobility_source(String user_nobility_source) {
                this.user_nobility_source = user_nobility_source;
            }
        }
    }
}
