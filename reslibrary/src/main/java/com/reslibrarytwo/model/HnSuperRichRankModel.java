package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import java.util.List;

public class HnSuperRichRankModel extends BaseResponseModel {


    /**
     * d : {"list":[{"user_id":"26","user_nickname":"什么26卡拉什么","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/01/15/1610678225252.png","user_number":"66733024","score":"868397.7800","rank":1},{"user_id":"1244","user_nickname":"深圳-双龙测试","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/12/17/1639721470333.png","user_number":"66757365","score":"93040.0000","rank":2},{"user_id":"1168","user_nickname":"嘉义的小滑","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/10/26/1635213117298.png","user_number":"66763886","score":"68712.9300","rank":3},{"user_id":"923","user_nickname":"成全","user_avatar":"https://tiantong-1259630769.cos.ap-guangzhou.myqcloud.com/image/2021/8/5/1628145697257.jpg","user_number":"66765061","score":"58932.1700","rank":4},{"user_id":"1158","user_nickname":"我是大聪明","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/11/23/1637657248748.png","user_number":"66751181","score":"36216.8900","rank":5},{"user_id":"357","user_nickname":"阿拉丁","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/1619677221212.png","user_number":"66757659","score":"29982.5500","rank":6},{"user_id":"974","user_nickname":"星辰大海","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/09/22/1632303335371.png","user_number":"66763606","score":"12020.0000","rank":7},{"user_id":"1243","user_nickname":"桂林的老霍","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/12/15/1639563376106.png","user_number":"66750607","score":"7924.9300","rank":8},{"user_id":"408","user_nickname":"我的名字很长喔哦","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/12/08/408_ios/8a8f6f3da0.jpg","user_number":"66769035","score":"7845.5000","rank":9},{"user_id":"970","user_nickname":"好密的小双","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/07/16/1626429781066.png","user_number":"66757102","score":"4470.3900","rank":10},{"user_id":"740","user_nickname":"测试服霸","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/08/26/1629971950878.png","user_number":"66764918","score":"3959.0000","rank":11},{"user_id":"763","user_nickname":"西双版纳的老胥","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/05/17/1621234783807.png","user_number":"66758251","score":"1800.3600","rank":12},{"user_id":"875","user_nickname":"崇左的发发发发发","user_avatar":"https://tiantong-1259630769.file.myqcloud.com/image/2021/8/26/1629952451184.jpg","user_number":"66763441","score":"1237.0900","rank":13},{"user_id":"429","user_nickname":"别偷我头像111","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","user_number":"66666666","score":"1224.6000","rank":14},{"user_id":"1174","user_nickname":"游走的咸鱼","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/11/24/1637724377270.png","user_number":"66766193","score":"1058.9500","rank":15},{"user_id":"443","user_nickname":"443","user_avatar":"https://thirdwx.qlogo.cn/mmopen/vi_32/VQbYgY2h5iaCd0ATObJIDBEfibovhm1zGo0T0Uu5U9o8jicLH1vlYWatKd2DOibOuYzNvjoicia9LSttIGoScOKDnLxA/132","user_number":"66751557","score":"921.6200","rank":16},{"user_id":"1235","user_nickname":"绍兴的小奚涂涂乐","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20210527/1622097718142827.png","user_number":"66750728","score":"790.0000","rank":17},{"user_id":"1166","user_nickname":"大桃子","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20210527/1622097673132548.png","user_number":"66765857","score":"760.0000","rank":18},{"user_id":"729","user_nickname":"大理的阿范吉里吉","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/05/17/1621223395608.png","user_number":"66756304","score":"755.6600","rank":19},{"user_id":"1144","user_nickname":"佳木斯的老褚","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/10/25/1635136167517.png","user_number":"66762664","score":"731.8000","rank":20}],"user":{"user_id":"429","user_nickname":"别偷我头像111","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","user_number":"66666666","score":"1224.6000","rank":14}}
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
         * list : [{"user_id":"26","user_nickname":"什么26卡拉什么","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/01/15/1610678225252.png","user_number":"66733024","score":"868397.7800","rank":1},{"user_id":"1244","user_nickname":"深圳-双龙测试","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/12/17/1639721470333.png","user_number":"66757365","score":"93040.0000","rank":2},{"user_id":"1168","user_nickname":"嘉义的小滑","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/10/26/1635213117298.png","user_number":"66763886","score":"68712.9300","rank":3},{"user_id":"923","user_nickname":"成全","user_avatar":"https://tiantong-1259630769.cos.ap-guangzhou.myqcloud.com/image/2021/8/5/1628145697257.jpg","user_number":"66765061","score":"58932.1700","rank":4},{"user_id":"1158","user_nickname":"我是大聪明","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/11/23/1637657248748.png","user_number":"66751181","score":"36216.8900","rank":5},{"user_id":"357","user_nickname":"阿拉丁","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/1619677221212.png","user_number":"66757659","score":"29982.5500","rank":6},{"user_id":"974","user_nickname":"星辰大海","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/09/22/1632303335371.png","user_number":"66763606","score":"12020.0000","rank":7},{"user_id":"1243","user_nickname":"桂林的老霍","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/12/15/1639563376106.png","user_number":"66750607","score":"7924.9300","rank":8},{"user_id":"408","user_nickname":"我的名字很长喔哦","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/12/08/408_ios/8a8f6f3da0.jpg","user_number":"66769035","score":"7845.5000","rank":9},{"user_id":"970","user_nickname":"好密的小双","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/07/16/1626429781066.png","user_number":"66757102","score":"4470.3900","rank":10},{"user_id":"740","user_nickname":"测试服霸","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/08/26/1629971950878.png","user_number":"66764918","score":"3959.0000","rank":11},{"user_id":"763","user_nickname":"西双版纳的老胥","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/05/17/1621234783807.png","user_number":"66758251","score":"1800.3600","rank":12},{"user_id":"875","user_nickname":"崇左的发发发发发","user_avatar":"https://tiantong-1259630769.file.myqcloud.com/image/2021/8/26/1629952451184.jpg","user_number":"66763441","score":"1237.0900","rank":13},{"user_id":"429","user_nickname":"别偷我头像111","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","user_number":"66666666","score":"1224.6000","rank":14},{"user_id":"1174","user_nickname":"游走的咸鱼","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/11/24/1637724377270.png","user_number":"66766193","score":"1058.9500","rank":15},{"user_id":"443","user_nickname":"443","user_avatar":"https://thirdwx.qlogo.cn/mmopen/vi_32/VQbYgY2h5iaCd0ATObJIDBEfibovhm1zGo0T0Uu5U9o8jicLH1vlYWatKd2DOibOuYzNvjoicia9LSttIGoScOKDnLxA/132","user_number":"66751557","score":"921.6200","rank":16},{"user_id":"1235","user_nickname":"绍兴的小奚涂涂乐","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20210527/1622097718142827.png","user_number":"66750728","score":"790.0000","rank":17},{"user_id":"1166","user_nickname":"大桃子","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20210527/1622097673132548.png","user_number":"66765857","score":"760.0000","rank":18},{"user_id":"729","user_nickname":"大理的阿范吉里吉","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/05/17/1621223395608.png","user_number":"66756304","score":"755.6600","rank":19},{"user_id":"1144","user_nickname":"佳木斯的老褚","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/10/25/1635136167517.png","user_number":"66762664","score":"731.8000","rank":20}]
         * user : {"user_id":"429","user_nickname":"别偷我头像111","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","user_number":"66666666","score":"1224.6000","rank":14}
         */

        private UserBean user;
        private List<ListBean> list;
        private String rule_url;

        public String getRule_url() {
            return rule_url;
        }

        public void setRule_url(String rule_url) {
            this.rule_url = rule_url;
        }

        public UserBean getUser() {
            return user;
        }

        public void setUser(UserBean user) {
            this.user = user;
        }

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class UserBean {
            /**
             * user_id : 429
             * user_nickname : 别偷我头像111
             * user_avatar : https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif
             * user_number : 66666666
             * score : 1224.6000
             * rank : 14
             */

            private String user_id;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String user_number;
            private String score;
            private String rank;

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

            public String getUser_number() {
                return user_number;
            }

            public void setUser_number(String user_number) {
                this.user_number = user_number;
            }

            public String getScore() {
                return score;
            }

            public void setScore(String score) {
                this.score = score;
            }

            public String getRank() {
                return rank;
            }

            public void setRank(String rank) {
                this.rank = rank;
            }
        }

        public static class ListBean {
            /**
             * user_id : 26
             * user_nickname : 什么26卡拉什么
             * user_avatar : https://tiantong-1259630769.image.myqcloud.com/image/2021/01/15/1610678225252.png
             * user_number : 66733024
             * score : 868397.7800
             * rank : 1
             */

            private String user_id;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String user_number;
            private String score;
            private String rank;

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

            public String getUser_number() {
                return user_number;
            }

            public void setUser_number(String user_number) {
                this.user_number = user_number;
            }

            public String getScore() {
                return score;
            }

            public void setScore(String score) {
                this.score = score;
            }

            public String getRank() {
                return rank;
            }

            public void setRank(String rank) {
                this.rank = rank;
            }
        }
    }
}
