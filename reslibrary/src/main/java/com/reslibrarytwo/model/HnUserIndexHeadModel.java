package com.reslibrarytwo.model;

import java.util.List;

/**
 */

public class HnUserIndexHeadModel extends BaseResponseModel {

    /**
     * d : {"rank":[{"user_id":"17","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/image/2019/06/04/0eb5c42c9b.jpg"},{"user_id":"18","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/image/2019/05/21/1558404577974.png"},{"user_id":"14","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/image/2019/05/20/1558355015792.png"}],"posts":[{"user_id":"17","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/image/2019/06/04/0eb5c42c9b.jpg"},{"user_id":"13","user_avatar":"1255651273.image.myqcloud.com/static/images/head/sex1.png"},{"user_id":"14","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/image/2019/05/20/1558355015792.png"}]}
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        private List<UserBean> rank;
        private List<UserBean> posts;

        public List<UserBean> getRank() {
            return rank;
        }

        public void setRank(List<UserBean> rank) {
            this.rank = rank;
        }

        public List<UserBean> getPosts() {
            return posts;
        }

        public void setPosts(List<UserBean> posts) {
            this.posts = posts;
        }

        public static class UserBean {
            /**
             * user_id : 17
             * user_avatar : https://lebolive-1255651273.image.myqcloud.com/image/2019/06/04/0eb5c42c9b.jpg
             */

            private String user_id;
            private String user_avatar;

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
        }


    }
}
