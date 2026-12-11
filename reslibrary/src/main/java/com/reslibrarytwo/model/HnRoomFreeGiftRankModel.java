package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.text.TextUtils;

import java.util.List;

public class HnRoomFreeGiftRankModel extends BaseResponseModel {

    /**
     * d : {"rank_time":"10:00-11:00","room_info":{"room_name":"可了了了了3的房间啦啦啦啦啦啦啦啦啦啦啦","room_cover":"https://tiantong-1259630769.image.myqcloud.com/image/20200324/1585045848541160.png","room_online_count":"0","hot_value":"0","change_number":1,"rank_index":"4"},"list":[{"room_id":"2","room_name":"小二的训练营","room_cover":"https://cskj-1257854899.image.myqcloud.com/image/2019/04/27/1556348689477.png","room_online_count":"2","room_hot_rank_total_value":0,"room_hot_rank_online_value":"0","change_number":1},{"room_id":"4","room_name":"哎哟不错哟啦啦噜啦啦哈哈哈😄！你的手机","room_cover":"https://tiantong-1259630769.image.myqcloud.com/image/20200629/1593422721199695.png","room_online_count":"0","room_hot_rank_total_value":0,"room_hot_rank_online_value":"0","change_number":1},{"room_id":"5","room_name":"丽江的可口可乐了可口可乐","room_cover":"https://lebolive-1255651273.image.myqcloud.com/image/2019/06/05/4d940f178a.jpg","room_online_count":"0","room_hot_rank_total_value":0,"room_hot_rank_online_value":"0","change_number":1},{"room_id":"6","room_name":"可了了了了3的房间啦啦啦啦啦啦啦啦啦啦啦","room_cover":"https://tiantong-1259630769.image.myqcloud.com/image/20200324/1585045848541160.png","room_online_count":"0","room_hot_rank_total_value":0,"room_hot_rank_online_value":"0","change_number":1},{"room_id":"19","room_name":"濮阳的板豆腐的房间","room_cover":"https://tiantong-1259630769.image.myqcloud.com/image/20200324/1585045805465941.png","room_online_count":"0","room_hot_rank_total_value":0,"room_hot_rank_online_value":"0","change_number":1},{"room_id":"20","room_name":"锦州的小颜的房间","room_cover":"https://tiantong-1259630769.image.myqcloud.com/image/20200601/1590984074157132.png","room_online_count":"0","room_hot_rank_total_value":0,"room_hot_rank_online_value":"0","change_number":1},{"room_id":"32","room_name":"🙃HZ的房间","room_cover":"https://tiantong-1259630769.image.myqcloud.com/image/20190813/1565668815610588.jpg","room_online_count":"1","room_hot_rank_total_value":0,"room_hot_rank_online_value":"0","change_number":1},{"room_id":"33","room_name":"官方123","room_cover":"https://lebolive-1255651273.image.myqcloud.com/image/2019/07/31/1564544675266.png","room_online_count":"1","room_hot_rank_total_value":0,"room_hot_rank_online_value":"0","change_number":1},{"room_id":"34","room_name":"🙃HZ脑子🧠泡","room_cover":"https://tiantong-1259630769.image.myqcloud.com/image/2019/08/06/8cf456b856.jpg","room_online_count":"1","room_hot_rank_total_value":0,"room_hot_rank_online_value":"0","change_number":1},{"room_id":"36","room_name":"一只小喵喵的房间","room_cover":"https://tiantong-1259630769.image.myqcloud.com/image/20200324/1585045714668253.png","room_online_count":"0","room_hot_rank_total_value":0,"room_hot_rank_online_value":"0","change_number":1},{"room_id":"37","room_name":"鸡你太美","room_cover":"https://lebolive-1255651273.image.myqcloud.com/static/images/head/sex2.png","room_online_count":"0","room_hot_rank_total_value":0,"room_hot_rank_online_value":"0","change_number":1},{"room_id":"55","room_name":"红浪漫歌舞厅","room_cover":"https://tiantong-1259630769.image.myqcloud.com/image/20200601/1590984019627327.png","room_online_count":"0","room_hot_rank_total_value":0,"room_hot_rank_online_value":"0","change_number":1},{"room_id":"56","room_name":"哈哈哈哈哈哈哈哈哈","room_cover":"https://tiantong-1259630769.image.myqcloud.com/image/2019/08/16/1565948143837.png","room_online_count":"2","room_hot_rank_total_value":0,"room_hot_rank_online_value":"0","change_number":1},{"room_id":"72","room_name":"朗科直播平台。。我要我我我主播直播节目","room_cover":"https://tiantong-1259630769.image.myqcloud.com/image/2020/03/31/cbc00a39a7.heic","room_online_count":"0","room_hot_rank_total_value":0,"room_hot_rank_online_value":"0","change_number":1},{"room_id":"81","room_name":"玩柚小秘书的房间","room_cover":"http://thirdwx.qlogo.cn/mmopen/vi_32/MuBTa5KLibrcpG74MgIZf7QKnf4OnEBKSJRAp0eQjLmYXlpoIollClSgSvWw4Ope9X4vLibRvicqwQPiakq8pKWLBg/132","room_online_count":"0","room_hot_rank_total_value":0,"room_hot_rank_online_value":"0","change_number":1},{"room_id":"84","room_name":"派单厅啊","room_cover":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","room_online_count":"1","room_hot_rank_total_value":0,"room_hot_rank_online_value":"0","change_number":1}]}
     * r : 25.341033935547ms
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
         * rank_time : 10:00-11:00
         * room_info : {"room_name":"可了了了了3的房间啦啦啦啦啦啦啦啦啦啦啦","room_cover":"https://tiantong-1259630769.image.myqcloud.com/image/20200324/1585045848541160.png","room_online_count":"0","hot_value":"0","change_number":1,"rank_index":"4"}
         * list : [{"room_id":"2","room_name":"小二的训练营","room_cover":"https://cskj-1257854899.image.myqcloud.com/image/2019/04/27/1556348689477.png","room_online_count":"2","room_hot_rank_total_value":0,"room_hot_rank_online_value":"0","change_number":1},{"room_id":"4","room_name":"哎哟不错哟啦啦噜啦啦哈哈哈😄！你的手机","room_cover":"https://tiantong-1259630769.image.myqcloud.com/image/20200629/1593422721199695.png","room_online_count":"0","room_hot_rank_total_value":0,"room_hot_rank_online_value":"0","change_number":1},{"room_id":"5","room_name":"丽江的可口可乐了可口可乐","room_cover":"https://lebolive-1255651273.image.myqcloud.com/image/2019/06/05/4d940f178a.jpg","room_online_count":"0","room_hot_rank_total_value":0,"room_hot_rank_online_value":"0","change_number":1},{"room_id":"6","room_name":"可了了了了3的房间啦啦啦啦啦啦啦啦啦啦啦","room_cover":"https://tiantong-1259630769.image.myqcloud.com/image/20200324/1585045848541160.png","room_online_count":"0","room_hot_rank_total_value":0,"room_hot_rank_online_value":"0","change_number":1},{"room_id":"19","room_name":"濮阳的板豆腐的房间","room_cover":"https://tiantong-1259630769.image.myqcloud.com/image/20200324/1585045805465941.png","room_online_count":"0","room_hot_rank_total_value":0,"room_hot_rank_online_value":"0","change_number":1},{"room_id":"20","room_name":"锦州的小颜的房间","room_cover":"https://tiantong-1259630769.image.myqcloud.com/image/20200601/1590984074157132.png","room_online_count":"0","room_hot_rank_total_value":0,"room_hot_rank_online_value":"0","change_number":1},{"room_id":"32","room_name":"🙃HZ的房间","room_cover":"https://tiantong-1259630769.image.myqcloud.com/image/20190813/1565668815610588.jpg","room_online_count":"1","room_hot_rank_total_value":0,"room_hot_rank_online_value":"0","change_number":1},{"room_id":"33","room_name":"官方123","room_cover":"https://lebolive-1255651273.image.myqcloud.com/image/2019/07/31/1564544675266.png","room_online_count":"1","room_hot_rank_total_value":0,"room_hot_rank_online_value":"0","change_number":1},{"room_id":"34","room_name":"🙃HZ脑子🧠泡","room_cover":"https://tiantong-1259630769.image.myqcloud.com/image/2019/08/06/8cf456b856.jpg","room_online_count":"1","room_hot_rank_total_value":0,"room_hot_rank_online_value":"0","change_number":1},{"room_id":"36","room_name":"一只小喵喵的房间","room_cover":"https://tiantong-1259630769.image.myqcloud.com/image/20200324/1585045714668253.png","room_online_count":"0","room_hot_rank_total_value":0,"room_hot_rank_online_value":"0","change_number":1},{"room_id":"37","room_name":"鸡你太美","room_cover":"https://lebolive-1255651273.image.myqcloud.com/static/images/head/sex2.png","room_online_count":"0","room_hot_rank_total_value":0,"room_hot_rank_online_value":"0","change_number":1},{"room_id":"55","room_name":"红浪漫歌舞厅","room_cover":"https://tiantong-1259630769.image.myqcloud.com/image/20200601/1590984019627327.png","room_online_count":"0","room_hot_rank_total_value":0,"room_hot_rank_online_value":"0","change_number":1},{"room_id":"56","room_name":"哈哈哈哈哈哈哈哈哈","room_cover":"https://tiantong-1259630769.image.myqcloud.com/image/2019/08/16/1565948143837.png","room_online_count":"2","room_hot_rank_total_value":0,"room_hot_rank_online_value":"0","change_number":1},{"room_id":"72","room_name":"朗科直播平台。。我要我我我主播直播节目","room_cover":"https://tiantong-1259630769.image.myqcloud.com/image/2020/03/31/cbc00a39a7.heic","room_online_count":"0","room_hot_rank_total_value":0,"room_hot_rank_online_value":"0","change_number":1},{"room_id":"81","room_name":"玩柚小秘书的房间","room_cover":"http://thirdwx.qlogo.cn/mmopen/vi_32/MuBTa5KLibrcpG74MgIZf7QKnf4OnEBKSJRAp0eQjLmYXlpoIollClSgSvWw4Ope9X4vLibRvicqwQPiakq8pKWLBg/132","room_online_count":"0","room_hot_rank_total_value":0,"room_hot_rank_online_value":"0","change_number":1},{"room_id":"84","room_name":"派单厅啊","room_cover":"https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","room_online_count":"1","room_hot_rank_total_value":0,"room_hot_rank_online_value":"0","change_number":1}]
         */

        private String rank_time;
        private String rule_href;
        private RoomInfoBean room_info;
        private List<ListBean> list;

        public String getRule_href() {
            return rule_href;
        }

        public void setRule_href(String rule_href) {
            this.rule_href = rule_href;
        }

        public String getRank_time() {
            return rank_time;
        }

        public void setRank_time(String rank_time) {
            this.rank_time = rank_time;
        }

        public RoomInfoBean getRoom_info() {
            return room_info;
        }

        public void setRoom_info(RoomInfoBean room_info) {
            this.room_info = room_info;
        }

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class RoomInfoBean {
            /**
             * room_name : 可了了了了3的房间啦啦啦啦啦啦啦啦啦啦啦
             * room_cover : https://tiantong-1259630769.image.myqcloud.com/image/20200324/1585045848541160.png
             * room_online_count : 0
             * hot_value : 0
             * change_number : 1
             * rank_index : 4
             */

            private String room_name;
            private String room_cover;
            private String room_online_count;
            private String hot_value;
            private int change_number;
            private String rank_index;
            private String top_user_id;
            private String top_user_avatar;
            private String top_user_nickname;

            public String getTop_user_id() {
                return top_user_id;
            }

            public void setTop_user_id(String top_user_id) {
                this.top_user_id = top_user_id;
            }

            public String getTop_user_avatar() {
                return top_user_avatar;
            }

            public void setTop_user_avatar(String top_user_avatar) {
                this.top_user_avatar = top_user_avatar;
            }

            public String getTop_user_nickname() {
                return top_user_nickname;
            }

            public void setTop_user_nickname(String top_user_nickname) {
                this.top_user_nickname = top_user_nickname;
            }

            public String getRoom_name() {
                return room_name;
            }

            public void setRoom_name(String room_name) {
                this.room_name = room_name;
            }

            public String getRoom_cover() {
                return room_cover;
            }

            public void setRoom_cover(String room_cover) {
                this.room_cover = room_cover;
            }

            public String getRoom_online_count() {
                return room_online_count;
            }

            public void setRoom_online_count(String room_online_count) {
                this.room_online_count = room_online_count;
            }

            public String getHot_value() {
                return hot_value;
            }

            public void setHot_value(String hot_value) {
                this.hot_value = hot_value;
            }

            public int getChange_number() {
                return change_number;
            }

            public void setChange_number(int change_number) {
                this.change_number = change_number;
            }

            public String getRank_index() {
                return rank_index;
            }
            public String getRankIndex() {
                if(TextUtils.isEmpty(rank_index)||"-1".equals(rank_index))return "-1";
                return rank_index;
            }

            public void setRank_index(String rank_index) {
                this.rank_index = rank_index;
            }
        }

        public static class ListBean {
            /**
             * room_id : 2
             * room_name : 小二的训练营
             * room_cover : https://cskj-1257854899.image.myqcloud.com/image/2019/04/27/1556348689477.png
             * room_online_count : 2
             * room_hot_rank_total_value : 0
             * room_hot_rank_online_value : 0
             * change_number : 1
             */

            private String room_id;
            private String room_name;
            private String room_cover;
            private String room_online_count;
            private int room_hot_rank_total_value;
            private String room_hot_rank_online_value;
            private int change_number;
            private String user_id;
            private String user_avatar;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String room_hot_rank_index;

            public String getUser_id() {
                return user_id;
            }

            public void setUser_id(String user_id) {
                this.user_id = user_id;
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
            public  String getUserNameMaxLength() {
                if (!TextUtils.isEmpty(user_nickname)) {
                    if (user_nickname.length() > 7) {
                        return user_nickname.substring(0, 6) + "...";
                    }
                    return user_nickname;
                } else {
                    return "";
                }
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

            public String getRoom_hot_rank_index() {
                return room_hot_rank_index;
            }

            public void setRoom_hot_rank_index(String room_hot_rank_index) {
                this.room_hot_rank_index = room_hot_rank_index;
            }

            public String getRoom_id() {
                return room_id;
            }

            public void setRoom_id(String room_id) {
                this.room_id = room_id;
            }

            public String getRoom_name() {
                return room_name;
            }
            public  String getRoomNameMaxLength() {
                if (!TextUtils.isEmpty(room_name)) {
                    if (room_name.length() > 10) {
                        return room_name.substring(0, 9) + "...";
                    }
                    return room_name;
                } else {
                    return "";
                }
            }
            public void setRoom_name(String room_name) {
                this.room_name = room_name;
            }

            public String getRoom_cover() {
                return room_cover;
            }

            public void setRoom_cover(String room_cover) {
                this.room_cover = room_cover;
            }

            public String getRoom_online_count() {
                return room_online_count;
            }

            public void setRoom_online_count(String room_online_count) {
                this.room_online_count = room_online_count;
            }

            public int getRoom_hot_rank_total_value() {
                return room_hot_rank_total_value;
            }

            public void setRoom_hot_rank_total_value(int room_hot_rank_total_value) {
                this.room_hot_rank_total_value = room_hot_rank_total_value;
            }

            public String getRoom_hot_rank_online_value() {
                return room_hot_rank_online_value;
            }

            public void setRoom_hot_rank_online_value(String room_hot_rank_online_value) {
                this.room_hot_rank_online_value = room_hot_rank_online_value;
            }

            public int getChange_number() {
                return change_number;
            }

            public void setChange_number(int change_number) {
                this.change_number = change_number;
            }
        }
    }
}
