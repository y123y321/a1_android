package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import java.util.List;

public class HnSkillRankListModel extends BaseResponseModel {


    /**
     * d : {"list":[{"total_dot":"53.50","user_id":"401","user_number":"66754370","user_avatar":"https://tiantong-1259630769.cos.ap-guangzhou.myqcloud.com/image/2021/3/19/1616151557563.png","user_nickname":"四零一噗噗噗噗噗","ranking":"1"},{"total_dot":"21.75","user_id":"662","user_number":"66750491","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/08/1617866682369.png","user_nickname":"嘤嘤嘤","ranking":"2"},{"total_dot":"9.00","user_id":"429","user_number":"66759937","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20210408/1617865878744188.gif","user_nickname":"429","ranking":"3"},{"total_dot":"2.75","user_id":"731","user_number":"66762517","user_avatar":"https://thirdwx.qlogo.cn/mmopen/vi_32/23rYWB6cJVN0tPY1XeTL4KteKB4Ziatzia9CNV2hWGnavOmNg2q5G8EQUF2HgPmghRhPicbkdlhBvjlxz3vfKee6A/132","user_nickname":"大理的杰尼龟","ranking":"4"}],"user_info":{"user_id":"429","user_number":"66759937","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20210408/1617865878744188.gif","user_nickname":"429","ranking":"3"}}
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        /**
         * list : [{"total_dot":"53.50","user_id":"401","user_number":"66754370","user_avatar":"https://tiantong-1259630769.cos.ap-guangzhou.myqcloud.com/image/2021/3/19/1616151557563.png","user_nickname":"四零一噗噗噗噗噗","ranking":"1"},{"total_dot":"21.75","user_id":"662","user_number":"66750491","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/08/1617866682369.png","user_nickname":"嘤嘤嘤","ranking":"2"},{"total_dot":"9.00","user_id":"429","user_number":"66759937","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20210408/1617865878744188.gif","user_nickname":"429","ranking":"3"},{"total_dot":"2.75","user_id":"731","user_number":"66762517","user_avatar":"https://thirdwx.qlogo.cn/mmopen/vi_32/23rYWB6cJVN0tPY1XeTL4KteKB4Ziatzia9CNV2hWGnavOmNg2q5G8EQUF2HgPmghRhPicbkdlhBvjlxz3vfKee6A/132","user_nickname":"大理的杰尼龟","ranking":"4"}]
         * user_info : {"user_id":"429","user_number":"66759937","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20210408/1617865878744188.gif","user_nickname":"429","ranking":"3"}
         */

        private UserInfoBean user_info;
        private List<ListBean> list;

        public UserInfoBean getUser_info() {
            return user_info;
        }

        public void setUser_info(UserInfoBean user_info) {
            this.user_info = user_info;
        }

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class UserInfoBean {
            /**
             * user_id : 429
             * user_number : 66759937
             * user_avatar : https://tiantong-1259630769.image.myqcloud.com/image/20210408/1617865878744188.gif
             * user_nickname : 429
             * ranking : 3
             */

            private String user_id;
            private String user_number;
            private String user_avatar;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String ranking;
            private String total_dot;

            public String getTotal_dot() {
                return total_dot;
            }

            public void setTotal_dot(String total_dot) {
                this.total_dot = total_dot;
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

            public String getRanking() {
                return ranking;
            }

            public void setRanking(String ranking) {
                this.ranking = ranking;
            }
        }

        public static class ListBean {
            /**
             * total_dot : 53.50
             * user_id : 401
             * user_number : 66754370
             * user_avatar : https://tiantong-1259630769.cos.ap-guangzhou.myqcloud.com/image/2021/3/19/1616151557563.png
             * user_nickname : 四零一噗噗噗噗噗
             * ranking : 1
             */

            private String total_dot;
            private String user_id;
            private String user_number;
            private String user_avatar;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String ranking;

            public String getTotal_dot() {
                return total_dot;
            }

            public void setTotal_dot(String total_dot) {
                this.total_dot = total_dot;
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

            public String getRanking() {
                return ranking;
            }

            public void setRanking(String ranking) {
                this.ranking = ranking;
            }
        }
    }
}
