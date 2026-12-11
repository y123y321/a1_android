package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import com.reslibrarytwo.model.BaseResponseModel;

import java.util.List;

/**
 */

public class HnCommunityZanPeopleModel extends BaseResponseModel {


    /**
     * d : {"items":[{"like_id":"40","user_id":"315","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/image/2018/12/13/1544681627908.png","user_nickname":"LYXXMY","user_member_expire_time":"0","user_level":"2","user_sex":"2","create_time":"1547175586","user_is_member":"N"}],"page":1,"pagesize":100,"pagetotal":1,"total":1,"prev":1,"next":1}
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
         * items : [{"like_id":"40","user_id":"315","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/image/2018/12/13/1544681627908.png","user_nickname":"LYXXMY","user_member_expire_time":"0","user_level":"2","user_sex":"2","create_time":"1547175586","user_is_member":"N"}]
         * page : 1
         * pagesize : 100
         * pagetotal : 1
         * total : 1
         * prev : 1
         * next : 1
         */

        private int page;
        private int pagesize;
        private int pagetotal;
        private int total;
        private int prev;
        private int next;
        private List<ItemsBean> items;

        public int getPage() {
            return page;
        }

        public void setPage(int page) {
            this.page = page;
        }

        public int getPagesize() {
            return pagesize;
        }

        public void setPagesize(int pagesize) {
            this.pagesize = pagesize;
        }

        public int getPagetotal() {
            return pagetotal;
        }

        public void setPagetotal(int pagetotal) {
            this.pagetotal = pagetotal;
        }

        public int getTotal() {
            return total;
        }

        public void setTotal(int total) {
            this.total = total;
        }

        public int getPrev() {
            return prev;
        }

        public void setPrev(int prev) {
            this.prev = prev;
        }

        public int getNext() {
            return next;
        }

        public void setNext(int next) {
            this.next = next;
        }

        public List<ItemsBean> getItems() {
            return items;
        }

        public void setItems(List<ItemsBean> items) {
            this.items = items;
        }

        public static class ItemsBean {
            /**
             * like_id : 40
             * user_id : 315
             * user_avatar : https://lebolive-1255651273.image.myqcloud.com/image/2018/12/13/1544681627908.png
             * user_nickname : LYXXMY
             * user_member_expire_time : 0
             * user_level : 2
             * user_sex : 2
             * create_time : 1547175586
             * user_is_member : N
             */

            private String like_id;
            private String user_id;
            private String user_avatar;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_member_expire_time;
            private String create_time;
            private String user_is_member;
            private String user_rich_level;
            private String user_charm_level;
            private String user_nobility_source;
            private String user_number;
            private String user_gender;

            public String getUser_nobility_source() {
                return user_nobility_source;
            }

            public void setUser_nobility_source(String user_nobility_source) {
                this.user_nobility_source = user_nobility_source;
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

            public String getUser_number() {
                return user_number;
            }

            public void setUser_number(String user_number) {
                this.user_number = user_number;
            }

            public String getUser_gender() {
                return user_gender;
            }

            public void setUser_gender(String user_gender) {
                this.user_gender = user_gender;
            }

            public String getLike_id() {
                return like_id;
            }

            public void setLike_id(String like_id) {
                this.like_id = like_id;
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

            public String getUser_member_expire_time() {
                return user_member_expire_time;
            }

            public void setUser_member_expire_time(String user_member_expire_time) {
                this.user_member_expire_time = user_member_expire_time;
            }


            public String getCreate_time() {
                return create_time;
            }

            public void setCreate_time(String create_time) {
                this.create_time = create_time;
            }

            public String getUser_is_member() {
                return user_is_member;
            }

            public void setUser_is_member(String user_is_member) {
                this.user_is_member = user_is_member;
            }
        }
    }
}
