package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import com.reslibrarytwo.model.BaseResponseModel;

import java.util.List;

/**
 */

public class HnCommunityMyCommentModel extends BaseResponseModel {


    /**
     * d : {"items":[{"short_posts_id":"1","user_id":"318","user_avatar":"http://thirdqq.qlogo.cn/qqapp/1107915107/63F3F098E6FAC4B5C210CA2458C66BE6/100","user_nickname":"渐入佳境","user_member_expire_time":"0","user_level":"1","user_sex":"2","user_birth":"1995-07-11","create_time":"1546412208","short_posts_position":"深圳","short_posts_word":"美女美女","short_posts_images":"https://lebolive-1255651273.image.myqcloud.com/image/2018/12/30/6656bb25f764335232179e893ff65afe,https://lebolive-1255651273.image.myqcloud.com/image/2018/12/28/1546006714328.png","short_posts_video":"","short_posts_type":"image","short_posts_watch_num":"0","short_posts_comment_num":"1","short_posts_gift_num":"0","short_posts_like_num":"0","short_posts_status":"Y","comment_content":"好贴","comment_create_time":"1546426245","comment_status":"N","comment_reply_num":"0","comment_like_num":"0","user_is_member":"N","comment_user_id":"313","comment_user_avatar":"http://thirdqq.qlogo.cn/qqapp/1106652113/9E3CD73EA8A959B6B2C44F9C7EA5FD27/100","comment_user_nickname":"雨晴👄👄👄","comment_user_is_member":"N","comment_user_level":"1","comment_user_sex":"2","comment_user_birth":""}],"page":1,"pagesize":20,"pagetotal":1,"total":1,"prev":1,"next":1}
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
         * items : [{"short_posts_id":"1","user_id":"318","user_avatar":"http://thirdqq.qlogo.cn/qqapp/1107915107/63F3F098E6FAC4B5C210CA2458C66BE6/100","user_nickname":"渐入佳境","user_member_expire_time":"0","user_level":"1","user_sex":"2","user_birth":"1995-07-11","create_time":"1546412208","short_posts_position":"深圳","short_posts_word":"美女美女","short_posts_images":"https://lebolive-1255651273.image.myqcloud.com/image/2018/12/30/6656bb25f764335232179e893ff65afe,https://lebolive-1255651273.image.myqcloud.com/image/2018/12/28/1546006714328.png","short_posts_video":"","short_posts_type":"image","short_posts_watch_num":"0","short_posts_comment_num":"1","short_posts_gift_num":"0","short_posts_like_num":"0","short_posts_status":"Y","comment_content":"好贴","comment_create_time":"1546426245","comment_status":"N","comment_reply_num":"0","comment_like_num":"0","user_is_member":"N","comment_user_id":"313","comment_user_avatar":"http://thirdqq.qlogo.cn/qqapp/1106652113/9E3CD73EA8A959B6B2C44F9C7EA5FD27/100","comment_user_nickname":"雨晴👄👄👄","comment_user_is_member":"N","comment_user_level":"1","comment_user_sex":"2","comment_user_birth":""}]
         * page : 1
         * pagesize : 20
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
             * short_posts_id : 1
             * user_id : 318
             * user_avatar : http://thirdqq.qlogo.cn/qqapp/1107915107/63F3F098E6FAC4B5C210CA2458C66BE6/100
             * user_nickname : 渐入佳境
             * user_member_expire_time : 0
             * user_level : 1
             * user_sex : 2
             * user_birth : 1995-07-11
             * create_time : 1546412208
             * short_posts_position : 深圳
             * short_posts_word : 美女美女
             * short_posts_images : https://lebolive-1255651273.image.myqcloud.com/image/2018/12/30/6656bb25f764335232179e893ff65afe,https://lebolive-1255651273.image.myqcloud.com/image/2018/12/28/1546006714328.png
             * short_posts_video :
             * short_posts_type : image
             * short_posts_watch_num : 0
             * short_posts_comment_num : 1
             * short_posts_gift_num : 0
             * short_posts_like_num : 0
             * short_posts_status : Y
             * comment_content : 好贴
             * comment_create_time : 1546426245
             * comment_status : N
             * comment_reply_num : 0
             * comment_like_num : 0
             * user_is_member : N
             * comment_user_id : 313
             * comment_user_avatar : http://thirdqq.qlogo.cn/qqapp/1106652113/9E3CD73EA8A959B6B2C44F9C7EA5FD27/100
             * comment_user_nickname : 雨晴👄👄👄
             * comment_user_is_member : N
             * comment_user_level : 1
             * comment_user_sex : 2
             * comment_user_birth :
             */

            private String short_posts_id;
            private String user_id;
            private String user_avatar;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_member_expire_time;

            private String user_rich_level;
            private String user_charm_level;
            private String user_number;
            private String user_gender;
            private String user_birth;
            private String create_time;
            private String short_posts_position;
            private String short_posts_word;
            private String short_posts_images;
            private String short_posts_video;
            private String short_posts_type;
            private String short_posts_watch_num;
            private String short_posts_comment_num;
            private String short_posts_gift_num;
            private String short_posts_like_num;
            private String short_posts_status;
            private String comment_content;
            private String comment_create_time;
            private String comment_status;
            private String comment_reply_num;
            private String comment_like_num;
            private String user_is_member;
            private String comment_user_id;
            private String comment_user_avatar;
            private String comment_user_nickname;
            private String comment_user_is_member;
            private String comment_user_level;
            private String comment_user_sex;
            private String comment_user_birth;
            private String comment_id;
            private String is_comment;//Y 为评论 N 为评论回复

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

            public String getComment_id() {
                return comment_id;
            }

            public void setComment_id(String comment_id) {
                this.comment_id = comment_id;
            }

            public String getIs_comment() {
                return is_comment;
            }

            public void setIs_comment(String is_comment) {
                this.is_comment = is_comment;
            }

            public String getShort_posts_id() {
                return short_posts_id;
            }

            public void setShort_posts_id(String short_posts_id) {
                this.short_posts_id = short_posts_id;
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


            public String getUser_birth() {
                return user_birth;
            }

            public void setUser_birth(String user_birth) {
                this.user_birth = user_birth;
            }

            public String getCreate_time() {
                return create_time;
            }

            public void setCreate_time(String create_time) {
                this.create_time = create_time;
            }

            public String getShort_posts_position() {
                return short_posts_position;
            }

            public void setShort_posts_position(String short_posts_position) {
                this.short_posts_position = short_posts_position;
            }

            public String getShort_posts_word() {
                return short_posts_word;
            }

            public void setShort_posts_word(String short_posts_word) {
                this.short_posts_word = short_posts_word;
            }

            public String getShort_posts_images() {
                return short_posts_images;
            }

            public void setShort_posts_images(String short_posts_images) {
                this.short_posts_images = short_posts_images;
            }

            public String getShort_posts_video() {
                return short_posts_video;
            }

            public void setShort_posts_video(String short_posts_video) {
                this.short_posts_video = short_posts_video;
            }

            public String getShort_posts_type() {
                return short_posts_type;
            }

            public void setShort_posts_type(String short_posts_type) {
                this.short_posts_type = short_posts_type;
            }

            public String getShort_posts_watch_num() {
                return short_posts_watch_num;
            }

            public void setShort_posts_watch_num(String short_posts_watch_num) {
                this.short_posts_watch_num = short_posts_watch_num;
            }

            public String getShort_posts_comment_num() {
                return short_posts_comment_num;
            }

            public void setShort_posts_comment_num(String short_posts_comment_num) {
                this.short_posts_comment_num = short_posts_comment_num;
            }

            public String getShort_posts_gift_num() {
                return short_posts_gift_num;
            }

            public void setShort_posts_gift_num(String short_posts_gift_num) {
                this.short_posts_gift_num = short_posts_gift_num;
            }

            public String getShort_posts_like_num() {
                return short_posts_like_num;
            }

            public void setShort_posts_like_num(String short_posts_like_num) {
                this.short_posts_like_num = short_posts_like_num;
            }

            public String getShort_posts_status() {
                return short_posts_status;
            }

            public void setShort_posts_status(String short_posts_status) {
                this.short_posts_status = short_posts_status;
            }

            public String getComment_content() {
                return comment_content;
            }

            public void setComment_content(String comment_content) {
                this.comment_content = comment_content;
            }

            public String getComment_create_time() {
                return comment_create_time;
            }

            public void setComment_create_time(String comment_create_time) {
                this.comment_create_time = comment_create_time;
            }

            public String getComment_status() {
                return comment_status;
            }

            public void setComment_status(String comment_status) {
                this.comment_status = comment_status;
            }

            public String getComment_reply_num() {
                return comment_reply_num;
            }

            public void setComment_reply_num(String comment_reply_num) {
                this.comment_reply_num = comment_reply_num;
            }

            public String getComment_like_num() {
                return comment_like_num;
            }

            public void setComment_like_num(String comment_like_num) {
                this.comment_like_num = comment_like_num;
            }

            public String getUser_is_member() {
                return user_is_member;
            }

            public void setUser_is_member(String user_is_member) {
                this.user_is_member = user_is_member;
            }

            public String getComment_user_id() {
                return comment_user_id;
            }

            public void setComment_user_id(String comment_user_id) {
                this.comment_user_id = comment_user_id;
            }

            public String getComment_user_avatar() {
                return comment_user_avatar;
            }

            public void setComment_user_avatar(String comment_user_avatar) {
                this.comment_user_avatar = comment_user_avatar;
            }

            public String getComment_user_nickname() {
                return comment_user_nickname;
            }

            public void setComment_user_nickname(String comment_user_nickname) {
                this.comment_user_nickname = comment_user_nickname;
            }

            public String getComment_user_is_member() {
                return comment_user_is_member;
            }

            public void setComment_user_is_member(String comment_user_is_member) {
                this.comment_user_is_member = comment_user_is_member;
            }

            public String getComment_user_level() {
                return comment_user_level;
            }

            public void setComment_user_level(String comment_user_level) {
                this.comment_user_level = comment_user_level;
            }

            public String getComment_user_sex() {
                return comment_user_sex;
            }

            public void setComment_user_sex(String comment_user_sex) {
                this.comment_user_sex = comment_user_sex;
            }

            public String getComment_user_birth() {
                return comment_user_birth;
            }

            public void setComment_user_birth(String comment_user_birth) {
                this.comment_user_birth = comment_user_birth;
            }
        }
    }
}
