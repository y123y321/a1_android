package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import com.reslibrarytwo.model.BaseResponseModel;

import java.util.List;

/**
 */

public class HnCommunityMessageModel extends BaseResponseModel {

    /**
     * d : {"items":[{"id":"3","short_posts_id":"20","message_type":"gift","create_time":"1548154108","update_time":"1548154108","user_id":"186","message_content":"收到礼物","message_target_extra":{"extra_content":"还不放假密码看看i","user_nickname":"用户昵称","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/image/20180904/1536053280549579.png","gift_id":"40","gift_num":"2","gift_name":"么么哒","gift_logo":"https://lebolive-1255651273.image.myqcloud.com/image/20180904/1536053280549579.png"}}],"page":1,"pagesize":100,"pagetotal":1,"total":4,"prev":1,"next":1}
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
         * items : [{"id":"3","short_posts_id":"20","message_type":"gift","create_time":"1548154108","update_time":"1548154108","user_id":"186","message_content":"收到礼物","message_target_extra":{"extra_content":"还不放假密码看看i","user_nickname":"用户昵称","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/image/20180904/1536053280549579.png","gift_id":"40","gift_num":"2","gift_name":"么么哒","gift_logo":"https://lebolive-1255651273.image.myqcloud.com/image/20180904/1536053280549579.png"}}]
         * page : 1
         * pagesize : 100
         * pagetotal : 1
         * total : 4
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
             * id : 3
             * short_posts_id : 20
             * message_type : gift
             * create_time : 1548154108
             * update_time : 1548154108
             * user_id : 186
             * message_content : 收到礼物
             * message_target_extra : {"extra_content":"还不放假密码看看i","user_nickname":"用户昵称","user_avatar":"https://lebolive-1255651273.image.myqcloud.com/image/20180904/1536053280549579.png","gift_id":"40","gift_num":"2","gift_name":"么么哒","gift_logo":"https://lebolive-1255651273.image.myqcloud.com/image/20180904/1536053280549579.png"}
             */

            private String id;
            private String short_posts_id;

            private String send_user_id;
            private String send_user_nickname;
            private String send_user_avatar;

            private String send_rich_level;
            private String send_charm_level;
            private String send_user_number;
            private String send_user_gender;

            private String send_user_is_member;
            private String send_user_birth;



            private String message_type;//允许值: 'gift(送礼)', 'reply(评论回复)', 'comment(评论)', 'posts_delete(动态删除)'  reply_delete(评论删除)
            private String create_time;
            private String update_time;
            private String user_id;
            private String message_content;
            private MessageTargetExtraBean message_target_extra;

            public String getSend_rich_level() {
                return send_rich_level;
            }

            public void setSend_rich_level(String send_rich_level) {
                this.send_rich_level = send_rich_level;
            }

            public String getSend_charm_level() {
                return send_charm_level;
            }

            public void setSend_charm_level(String send_charm_level) {
                this.send_charm_level = send_charm_level;
            }

            public String getSend_user_number() {
                return send_user_number;
            }

            public void setSend_user_number(String send_user_number) {
                this.send_user_number = send_user_number;
            }

            public String getSend_user_gender() {
                return send_user_gender;
            }

            public void setSend_user_gender(String send_user_gender) {
                this.send_user_gender = send_user_gender;
            }

            public String getSend_user_birth() {
                return send_user_birth;
            }

            public void setSend_user_birth(String send_user_birth) {
                this.send_user_birth = send_user_birth;
            }

            public String getSend_user_id() {
                return send_user_id;
            }

            public void setSend_user_id(String send_user_id) {
                this.send_user_id = send_user_id;
            }

            public String getSend_user_nickname() {
                return send_user_nickname;
            }

            public void setSend_user_nickname(String send_user_nickname) {
                this.send_user_nickname = send_user_nickname;
            }

            public String getSend_user_avatar() {
                return send_user_avatar;
            }

            public void setSend_user_avatar(String send_user_avatar) {
                this.send_user_avatar = send_user_avatar;
            }



            public String getSend_user_is_member() {
                return send_user_is_member;
            }

            public void setSend_user_is_member(String send_user_is_member) {
                this.send_user_is_member = send_user_is_member;
            }

            public String getId() {
                return id;
            }

            public void setId(String id) {
                this.id = id;
            }

            public String getShort_posts_id() {
                return short_posts_id;
            }

            public void setShort_posts_id(String short_posts_id) {
                this.short_posts_id = short_posts_id;
            }

            public String getMessage_type() {
                return message_type;
            }

            public void setMessage_type(String message_type) {
                this.message_type = message_type;
            }

            public String getCreate_time() {
                return create_time;
            }

            public void setCreate_time(String create_time) {
                this.create_time = create_time;
            }

            public String getUpdate_time() {
                return update_time;
            }

            public void setUpdate_time(String update_time) {
                this.update_time = update_time;
            }

            public String getUser_id() {
                return user_id;
            }

            public void setUser_id(String user_id) {
                this.user_id = user_id;
            }

            public String getMessage_content() {
                return message_content;
            }

            public void setMessage_content(String message_content) {
                this.message_content = message_content;
            }

            public MessageTargetExtraBean getMessage_target_extra() {
                return message_target_extra;
            }

            public void setMessage_target_extra(MessageTargetExtraBean message_target_extra) {
                this.message_target_extra = message_target_extra;
            }

            public static class MessageTargetExtraBean {
                /**
                 * extra_content : 还不放假密码看看i
                 * user_nickname : 用户昵称
                 * user_avatar : https://lebolive-1255651273.image.myqcloud.com/image/20180904/1536053280549579.png
                 * gift_id : 40
                 * gift_num : 2
                 * gift_name : 么么哒
                 * gift_logo : https://lebolive-1255651273.image.myqcloud.com/image/20180904/1536053280549579.png
                 */

                private String extra_content;
                private String extra_time;
                private String user_nickname;
                private HnColorfulNicknameBean user_colorful_nickname;
                private String user_avatar;
                private String comment_id;
                private String gift_id;
                private String gift_num;
                private String gift_name;
                private String gift_logo;

                public String getExtra_time() {
                    return extra_time;
                }

                public void setExtra_time(String extra_time) {
                    this.extra_time = extra_time;
                }

                public String getComment_id() {
                    return comment_id;
                }

                public void setComment_id(String comment_id) {
                    this.comment_id = comment_id;
                }

                public String getExtra_content() {
                    return extra_content;
                }

                public void setExtra_content(String extra_content) {
                    this.extra_content = extra_content;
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

                public String getGift_id() {
                    return gift_id;
                }

                public void setGift_id(String gift_id) {
                    this.gift_id = gift_id;
                }

                public String getGift_num() {
                    return gift_num;
                }

                public void setGift_num(String gift_num) {
                    this.gift_num = gift_num;
                }

                public String getGift_name() {
                    return gift_name;
                }

                public void setGift_name(String gift_name) {
                    this.gift_name = gift_name;
                }

                public String getGift_logo() {
                    return gift_logo;
                }

                public void setGift_logo(String gift_logo) {
                    this.gift_logo = gift_logo;
                }
            }
        }
    }
}
