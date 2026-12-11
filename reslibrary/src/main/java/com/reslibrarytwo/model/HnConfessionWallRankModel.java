package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.text.TextUtils;

import java.util.List;

public class HnConfessionWallRankModel extends BaseResponseModel {

    /**
     * d : {"list":[{"user_id":"63","user_nickname":"hhhhh","user_avatar":"http://thirdwx.qlogo.cn/mmopen/vi_32/XN5JWV1ScFoSgrVLRTicVFaM233UtlRNtSRMsfER9S6RUO3x5I3N2QpbjJqUQGfribp14qpjxEyMoTxkMrjqPovQ/132","gu_user_id":"255","gu_user_nickname":"南宁的赫连","gu_user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex2.png","total_coin":"3"},{"user_id":"63","user_nickname":"hhhhh","user_avatar":"http://thirdwx.qlogo.cn/mmopen/vi_32/XN5JWV1ScFoSgrVLRTicVFaM233UtlRNtSRMsfER9S6RUO3x5I3N2QpbjJqUQGfribp14qpjxEyMoTxkMrjqPovQ/132","gu_user_id":"14","gu_user_nickname":"啦啦啦啦啊啊啊hhh","gu_user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2020/05/18/1589785512873.png","total_coin":"1"},{"user_id":"63","user_nickname":"hhhhh","user_avatar":"http://thirdwx.qlogo.cn/mmopen/vi_32/XN5JWV1ScFoSgrVLRTicVFaM233UtlRNtSRMsfER9S6RUO3x5I3N2QpbjJqUQGfribp14qpjxEyMoTxkMrjqPovQ/132","gu_user_id":"244","gu_user_nickname":"双鸭山的阿韦","gu_user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2020/05/09/c6514d6bf5.jpg","total_coin":"1"}]}
     * r : 16.65186882019ms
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
        private String rule_href;

        public String getRule_href() {
            return rule_href;
        }

        public void setRule_href(String rule_href) {
            this.rule_href = rule_href;
        }

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean {
            /**
             * user_id : 63
             * user_nickname : hhhhh
             * user_avatar : http://thirdwx.qlogo.cn/mmopen/vi_32/XN5JWV1ScFoSgrVLRTicVFaM233UtlRNtSRMsfER9S6RUO3x5I3N2QpbjJqUQGfribp14qpjxEyMoTxkMrjqPovQ/132
             * gu_user_id : 255
             * gu_user_nickname : 南宁的赫连
             * gu_user_avatar : https://tiantong-1259630769.image.myqcloud.com/static/sex2.png
             * total_coin : 3
             */

            private String user_id;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String gu_user_id;
            private String gu_user_nickname;
            private String gu_user_avatar;
            private String total_coin;
            private int rank;

            public int getRank() {
                return rank;
            }

            public void setRank(int rank) {
                this.rank = rank;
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
            public  String getUserNameMaxLength() {
                if (!TextUtils.isEmpty(user_nickname)) {
                    if (user_nickname.length() > 6) {
                        return user_nickname.substring(0, 5) + "...";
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

            public String getUser_avatar() {
                return user_avatar;
            }

            public void setUser_avatar(String user_avatar) {
                this.user_avatar = user_avatar;
            }

            public String getGu_user_id() {
                return gu_user_id;
            }

            public void setGu_user_id(String gu_user_id) {
                this.gu_user_id = gu_user_id;
            }

            public String getGu_user_nickname() {
                return gu_user_nickname;
            }

            public void setGu_user_nickname(String gu_user_nickname) {
                this.gu_user_nickname = gu_user_nickname;
            }
            public  String getGuUserNameMaxLength() {
                if (!TextUtils.isEmpty(gu_user_nickname)) {
                    if (gu_user_nickname.length() > 6) {
                        return gu_user_nickname.substring(0, 5) + "...";
                    }
                    return gu_user_nickname;
                } else {
                    return "";
                }
            }

            public String getGu_user_avatar() {
                return gu_user_avatar;
            }

            public void setGu_user_avatar(String gu_user_avatar) {
                this.gu_user_avatar = gu_user_avatar;
            }

            public String getTotal_coin() {
                return total_coin;
            }

            public void setTotal_coin(String total_coin) {
                this.total_coin = total_coin;
            }
        }
    }
}
