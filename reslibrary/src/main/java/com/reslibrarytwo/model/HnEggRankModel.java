package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import java.util.List;

/**
 */

public class HnEggRankModel extends BaseResponseModel {


    /**
     * d : {"rank":[{"user_nickname":"哎哟不错👍👍","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2019/08/14/451081dd24.jpg","user_id":"17","user_rank_show_flg":"Y","total_coin":"9302000","total_number":"46510"}],"egg_gift_log":[{"user_id":"17","user_nickname":"哎哟不错👍👍","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2019/08/14/451081dd24.jpg","gift_name":"巧克力","gift_number":"1","gift_id":"112"}]}
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        private List<RankBean> rank;


        public List<RankBean> getRank() {
            return rank;
        }

        public void setRank(List<RankBean> rank) {
            this.rank = rank;
        }

        public static class RankBean {
            /**
             * user_nickname : 哎哟不错👍👍
             * user_avatar : https://tiantong-1259630769.image.myqcloud.com/image/2019/08/14/451081dd24.jpg
             * user_id : 17
             * user_rank_show_flg : Y
             * total_coin : 9302000
             * total_number : 46510
             */

            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String user_id;
            private String user_rank_show_flg;
            private String total_coin;
            private int total_coin_int;
            private String total_number;

            public int getTotal_coin_int() {
                return total_coin_int;
            }

            public void setTotal_coin_int(int total_coin_int) {
                this.total_coin_int = total_coin_int;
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

            public String getUser_id() {
                return user_id;
            }

            public void setUser_id(String user_id) {
                this.user_id = user_id;
            }

            public String getUser_rank_show_flg() {
                return user_rank_show_flg;
            }

            public void setUser_rank_show_flg(String user_rank_show_flg) {
                this.user_rank_show_flg = user_rank_show_flg;
            }

            public String getTotal_coin() {
                return total_coin;
            }

            public void setTotal_coin(String total_coin) {
                this.total_coin = total_coin;
            }

            public String getTotal_number() {
                return total_number;
            }

            public void setTotal_number(String total_number) {
                this.total_number = total_number;
            }
        }
    }
}
