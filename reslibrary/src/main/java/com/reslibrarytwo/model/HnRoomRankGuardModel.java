package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import java.util.List;

public class HnRoomRankGuardModel extends BaseResponseModel{


    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        private List<RowsBean> rows;

        public List<RowsBean> getRows() {
            return rows;
        }

        public void setRows(List<RowsBean> rows) {
            this.rows = rows;
        }

        public static class RowsBean {
            private String gift_log_user_id;
            private String gift_log_get_user_id;
            private String rank_score;
            private UserBean user;
            private UserBean get_user;

            public String getGift_log_user_id() {
                return gift_log_user_id;
            }

            public void setGift_log_user_id(String gift_log_user_id) {
                this.gift_log_user_id = gift_log_user_id;
            }

            public String getGift_log_get_user_id() {
                return gift_log_get_user_id;
            }

            public void setGift_log_get_user_id(String gift_log_get_user_id) {
                this.gift_log_get_user_id = gift_log_get_user_id;
            }

            public String getRank_score() {
                return rank_score;
            }

            public void setRank_score(String rank_score) {
                this.rank_score = rank_score;
            }

            public UserBean getUser() {
                return user;
            }

            public void setUser(UserBean user) {
                this.user = user;
            }

            public UserBean getGet_user() {
                return get_user;
            }

            public void setGet_user(UserBean get_user) {
                this.get_user = get_user;
            }

            public static class UserBean {
                private String user_id;
                private String user_nickname;
                private HnColorfulNicknameBean user_colorful_nickname;
                private String user_avatar;
                private String user_avatar_frame;
                private String user_rank_show_flg;
                private String user_nobility_level;
                private String user_nobility_flg;
                private String user_written_off_flg;
                private String user_rich_level;
                private String user_charm_level;
                private String user_nobility_source;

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

                public String getUser_avatar_frame() {
                    return user_avatar_frame;
                }

                public void setUser_avatar_frame(String user_avatar_frame) {
                    this.user_avatar_frame = user_avatar_frame;
                }

                public String getUser_rank_show_flg() {
                    return user_rank_show_flg;
                }

                public void setUser_rank_show_flg(String user_rank_show_flg) {
                    this.user_rank_show_flg = user_rank_show_flg;
                }

                public String getUser_nobility_level() {
                    return user_nobility_level;
                }

                public void setUser_nobility_level(String user_nobility_level) {
                    this.user_nobility_level = user_nobility_level;
                }

                public String getUser_nobility_flg() {
                    return user_nobility_flg;
                }

                public void setUser_nobility_flg(String user_nobility_flg) {
                    this.user_nobility_flg = user_nobility_flg;
                }

                public String getUser_written_off_flg() {
                    return user_written_off_flg;
                }

                public void setUser_written_off_flg(String user_written_off_flg) {
                    this.user_written_off_flg = user_written_off_flg;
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

                public String getUser_nobility_source() {
                    return user_nobility_source;
                }

                public void setUser_nobility_source(String user_nobility_source) {
                    this.user_nobility_source = user_nobility_source;
                }
            }

        }
    }
}
