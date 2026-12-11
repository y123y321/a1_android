package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import java.util.List;

public class HnMusicRankModel extends BaseResponseModel {


    /**
     * d : {"list":[{"total_success_number":"4","total_get_number":"4","music_game_user_user_id":"14","user_nickname":"卡劵里看看了","user_avatar":"https://c-ssl.duitang.com/uploads/item/201912/19/20191219191743_hvyyu.gif"},{"total_success_number":"4","total_get_number":"5","music_game_user_user_id":"63","user_nickname":"hhhhh","user_avatar":"http://thirdwx.qlogo.cn/mmopen/vi_32/XN5JWV1ScFoSgrVLRTicVFaM233UtlRNtSRMsfER9S6RUO3x5I3N2QpbjJqUQGfribp14qpjxEyMoTxkMrjqPovQ/132"},{"total_success_number":"3","total_get_number":"3","music_game_user_user_id":"15","user_nickname":"佳木斯的煎酿三宝","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20191231/1577761887841097.png"},{"total_success_number":"2","total_get_number":"4","music_game_user_user_id":"17","user_nickname":"你慈禧慈禧的秘密","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2019/08/29/02529e926c.jpg"},{"total_success_number":"2","total_get_number":"4","music_game_user_user_id":"18","user_nickname":"咸宁的碰碰香太冷了家","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/image/2019/05/21/1558404577974.png"},{"total_success_number":"1","total_get_number":"3","music_game_user_user_id":"16","user_nickname":"中山的老元","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/static/images/head/sex1.png"}],"my_info":{"user_id":"63","user_avatar":"http://thirdwx.qlogo.cn/mmopen/vi_32/XN5JWV1ScFoSgrVLRTicVFaM233UtlRNtSRMsfER9S6RUO3x5I3N2QpbjJqUQGfribp14qpjxEyMoTxkMrjqPovQ/132","user_nickname":"hhhhh","user_rank_show":"2","total_success_number":4,"total_get_number":5}}
     * r : 19.756078720093ms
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
         * list : [{"total_success_number":"4","total_get_number":"4","music_game_user_user_id":"14","user_nickname":"卡劵里看看了","user_avatar":"https://c-ssl.duitang.com/uploads/item/201912/19/20191219191743_hvyyu.gif"},{"total_success_number":"4","total_get_number":"5","music_game_user_user_id":"63","user_nickname":"hhhhh","user_avatar":"http://thirdwx.qlogo.cn/mmopen/vi_32/XN5JWV1ScFoSgrVLRTicVFaM233UtlRNtSRMsfER9S6RUO3x5I3N2QpbjJqUQGfribp14qpjxEyMoTxkMrjqPovQ/132"},{"total_success_number":"3","total_get_number":"3","music_game_user_user_id":"15","user_nickname":"佳木斯的煎酿三宝","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20191231/1577761887841097.png"},{"total_success_number":"2","total_get_number":"4","music_game_user_user_id":"17","user_nickname":"你慈禧慈禧的秘密","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2019/08/29/02529e926c.jpg"},{"total_success_number":"2","total_get_number":"4","music_game_user_user_id":"18","user_nickname":"咸宁的碰碰香太冷了家","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/image/2019/05/21/1558404577974.png"},{"total_success_number":"1","total_get_number":"3","music_game_user_user_id":"16","user_nickname":"中山的老元","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/static/images/head/sex1.png"}]
         * my_info : {"user_id":"63","user_avatar":"http://thirdwx.qlogo.cn/mmopen/vi_32/XN5JWV1ScFoSgrVLRTicVFaM233UtlRNtSRMsfER9S6RUO3x5I3N2QpbjJqUQGfribp14qpjxEyMoTxkMrjqPovQ/132","user_nickname":"hhhhh","user_rank_show":"2","total_success_number":4,"total_get_number":5}
         */

        private MyInfoBean my_info;
        private List<ListBean> list;

        public MyInfoBean getMy_info() {
            return my_info;
        }

        public void setMy_info(MyInfoBean my_info) {
            this.my_info = my_info;
        }

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class MyInfoBean {
            /**
             * user_id : 63
             * user_avatar : http://thirdwx.qlogo.cn/mmopen/vi_32/XN5JWV1ScFoSgrVLRTicVFaM233UtlRNtSRMsfER9S6RUO3x5I3N2QpbjJqUQGfribp14qpjxEyMoTxkMrjqPovQ/132
             * user_nickname : hhhhh
             * user_rank_show : 2
             * total_success_number : 4
             * total_get_number : 5
             */

            private String user_id;
            private String user_avatar;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_rank_show;
            private String total_success_number;
            private String total_get_number;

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

            public void setUser_nickname(String user_nickname) {
                this.user_nickname = user_nickname;
            }

            public HnColorfulNicknameBean getUser_colorful_nickname() {
                return user_colorful_nickname;
            }

            public void setUser_colorful_nickname(HnColorfulNicknameBean user_colorful_nickname) {
                this.user_colorful_nickname = user_colorful_nickname;
            }

            public String getUser_rank_show() {
                return user_rank_show;
            }

            public void setUser_rank_show(String user_rank_show) {
                this.user_rank_show = user_rank_show;
            }

            public String getTotal_success_number() {
                return total_success_number;
            }

            public void setTotal_success_number(String total_success_number) {
                this.total_success_number = total_success_number;
            }

            public String getTotal_get_number() {
                return total_get_number;
            }

            public void setTotal_get_number(String total_get_number) {
                this.total_get_number = total_get_number;
            }
        }

        public static class ListBean {
            /**
             * total_success_number : 4
             * total_get_number : 4
             * music_game_user_user_id : 14
             * user_nickname : 卡劵里看看了
             * user_avatar : https://c-ssl.duitang.com/uploads/item/201912/19/20191219191743_hvyyu.gif
             */

            private String total_success_number;
            private String total_get_number;
            private String music_game_user_user_id;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String user_rank_show_flg;

            public String getUser_rank_show_flg() {
                return user_rank_show_flg;
            }

            public void setUser_rank_show_flg(String user_rank_show_flg) {
                this.user_rank_show_flg = user_rank_show_flg;
            }

            public String getTotal_success_number() {
                return total_success_number;
            }

            public void setTotal_success_number(String total_success_number) {
                this.total_success_number = total_success_number;
            }

            public String getTotal_get_number() {
                return total_get_number;
            }

            public void setTotal_get_number(String total_get_number) {
                this.total_get_number = total_get_number;
            }

            public String getMusic_game_user_user_id() {
                return music_game_user_user_id;
            }

            public void setMusic_game_user_user_id(String music_game_user_user_id) {
                this.music_game_user_user_id = music_game_user_user_id;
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
        }
    }
}
