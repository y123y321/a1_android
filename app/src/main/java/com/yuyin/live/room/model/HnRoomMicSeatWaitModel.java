package com.yuyin.live.room.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import com.reslibrarytwo.bean.TtRoomWaitNumBean;
import com.reslibrarytwo.model.BaseResponseModel;

import java.util.List;

/**
 */

public class HnRoomMicSeatWaitModel extends BaseResponseModel {

    /**
     * d : {"user_list":[{"user_id":"12","user_avatar":"","user_nickname":"阿拉尔的小曹"},{"user_id":"14","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/image/2019/05/20/1558355015792.png","user_nickname":"可了了了了了"}],"my_wait_index":2,"wait_count":2}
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
         * user_list : [{"user_id":"12","user_avatar":"","user_nickname":"阿拉尔的小曹"},{"user_id":"14","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/image/2019/05/20/1558355015792.png","user_nickname":"可了了了了了"}]
         * my_wait_index : 2
         * wait_count : 2
         */

        private List<UserListBean> user_list;
        private TtRoomWaitNumBean new_wait_count;
        private MyNewWaitIndexBean my_new_wait_index;

        public TtRoomWaitNumBean getNew_wait_count() {
            return new_wait_count;
        }

        public void setNew_wait_count(TtRoomWaitNumBean new_wait_count) {
            this.new_wait_count = new_wait_count;
        }

        public MyNewWaitIndexBean getMy_new_wait_index() {
            return my_new_wait_index;
        }

        public void setMy_new_wait_index(MyNewWaitIndexBean my_new_wait_index) {
            this.my_new_wait_index = my_new_wait_index;
        }

        public List<UserListBean> getUser_list() {
            return user_list;
        }

        public void setUser_list(List<UserListBean> user_list) {
            this.user_list = user_list;
        }

        public static class UserListBean {
            public UserListBean(String user_id, String user_avatar, String user_nickname) {
                this.user_id = user_id;
                this.user_avatar = user_avatar;
                this.user_nickname = user_nickname;
            }

            public UserListBean() {
            }

            /**
             * user_id : 12
             * user_avatar :
             * user_nickname : 阿拉尔的小曹
             */

            private String user_id;
            private String user_avatar;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String team_select;//'red(红队)', 'blue(蓝队)', 'rand(随机)'， 'gold_guard(黄金守护)', 'silver_guard(白银守护)', 'bronze_guard(青铜守护)'

            public String getTeam_select() {
                return team_select;
            }

            public void setTeam_select(String team_select) {
                this.team_select = team_select;
            }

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
        }
        public static class  MyNewWaitIndexBean{
            private int index;
            private String location;

            public int getIndex() {
                return index;
            }

            public void setIndex(int index) {
                this.index = index;
            }

            public String getLocation() {
                return location;
            }

            public void setLocation(String location) {
                this.location = location;
            }
        }
    }
}
