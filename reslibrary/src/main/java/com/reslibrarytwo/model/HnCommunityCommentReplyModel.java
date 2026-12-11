package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import com.reslibrarytwo.model.BaseResponseModel;

import java.util.List;

/**
 */

public class HnCommunityCommentReplyModel extends BaseResponseModel {


    /**
     * d : {"comment":{"comment_id":"2","user_id":"324","user_avatar":"http://thirdqq.qlogo.cn/qqapp/1106563075/BC33171CABF6130E37A9D94856724FB5/100","user_nickname":"倔强的小青虫丶12141616411","user_sex":"1","user_birth":"","user_level":"1","user_is_member":"N","create_time":"1547114639","comment_content":"这是第二条回复","at_user_id":"0","at_user_nickname":"","show_reply_user_id":"324","comment_like_num":0,"show_reply_content":"这是微信213213123复","show_reply_user_nickname":"倔强的小青虫丶12141616411","reply_num":2,"comment_like_id":"0"},"reply":{"items":[{"reply_id":"35","user_id":"324","user_avatar":"http://thirdqq.qlogo.cn/qqapp/1106563075/BC33171CABF6130E37A9D94856724FB5/100","user_nickname":"倔强的小青虫丶12141616411","user_member_expire_time":"0","user_level":"1","user_sex":"1","create_time":"1547545005","at_user_id":"0","at_user_nickname":"","reply_content":"这是微信213213123复"},{"reply_id":"9","user_id":"324","user_avatar":"http://thirdqq.qlogo.cn/qqapp/1106563075/BC33171CABF6130E37A9D94856724FB5/100","user_nickname":"倔强的小青虫丶12141616411","user_member_expire_time":"0","user_level":"1","user_sex":"1","create_time":"1547115895","at_user_id":"0","at_user_nickname":"","reply_content":"这是222bbbbbb复"}],"page":1,"pagesize":20,"pagetotal":1,"total":2,"prev":1,"next":1}}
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
         * comment : {"comment_id":"2","user_id":"324","user_avatar":"http://thirdqq.qlogo.cn/qqapp/1106563075/BC33171CABF6130E37A9D94856724FB5/100","user_nickname":"倔强的小青虫丶12141616411","user_sex":"1","user_birth":"","user_level":"1","user_is_member":"N","create_time":"1547114639","comment_content":"这是第二条回复","at_user_id":"0","at_user_nickname":"","show_reply_user_id":"324","comment_like_num":0,"show_reply_content":"这是微信213213123复","show_reply_user_nickname":"倔强的小青虫丶12141616411","reply_num":2,"comment_like_id":"0"}
         * reply : {"items":[{"reply_id":"35","user_id":"324","user_avatar":"http://thirdqq.qlogo.cn/qqapp/1106563075/BC33171CABF6130E37A9D94856724FB5/100","user_nickname":"倔强的小青虫丶12141616411","user_member_expire_time":"0","user_level":"1","user_sex":"1","create_time":"1547545005","at_user_id":"0","at_user_nickname":"","reply_content":"这是微信213213123复"},{"reply_id":"9","user_id":"324","user_avatar":"http://thirdqq.qlogo.cn/qqapp/1106563075/BC33171CABF6130E37A9D94856724FB5/100","user_nickname":"倔强的小青虫丶12141616411","user_member_expire_time":"0","user_level":"1","user_sex":"1","create_time":"1547115895","at_user_id":"0","at_user_nickname":"","reply_content":"这是222bbbbbb复"}],"page":1,"pagesize":20,"pagetotal":1,"total":2,"prev":1,"next":1}
         */

        private CommentBean comment;
        private ReplyBean reply;

        public CommentBean getComment() {
            return comment;
        }

        public void setComment(CommentBean comment) {
            this.comment = comment;
        }

        public ReplyBean getReply() {
            return reply;
        }

        public void setReply(ReplyBean reply) {
            this.reply = reply;
        }

        public static class CommentBean {
            /**
             * comment_id : 2
             * user_id : 324
             * user_avatar : http://thirdqq.qlogo.cn/qqapp/1106563075/BC33171CABF6130E37A9D94856724FB5/100
             * user_nickname : 倔强的小青虫丶12141616411
             * user_sex : 1
             * user_birth :
             * user_level : 1
             * user_is_member : N
             * create_time : 1547114639
             * comment_content : 这是第二条回复
             * at_user_id : 0
             * at_user_nickname :
             * show_reply_user_id : 324
             * comment_like_num : 0
             * show_reply_content : 这是微信213213123复
             * show_reply_user_nickname : 倔强的小青虫丶12141616411
             * reply_num : 2
             * comment_like_id : 0
             */

            private String comment_id;
            private String user_id;
            private String user_avatar;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_rich_level;
            private String user_charm_level;
            private String user_nobility_source;
            private String user_number;
            private String user_gender;
            private String user_birth;
            private String user_is_member;
            private String create_time;
            private String comment_content;
            private String at_user_id;
            private String at_user_nickname;
            private String show_reply_user_id;
            private int comment_like_num;
            private String show_reply_content;
            private String show_reply_user_nickname;
            private int reply_num;
            private String comment_like_id;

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

            public String getComment_id() {
                return comment_id;
            }

            public void setComment_id(String comment_id) {
                this.comment_id = comment_id;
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


            public String getUser_birth() {
                return user_birth;
            }

            public void setUser_birth(String user_birth) {
                this.user_birth = user_birth;
            }


            public String getUser_is_member() {
                return user_is_member;
            }

            public void setUser_is_member(String user_is_member) {
                this.user_is_member = user_is_member;
            }

            public String getCreate_time() {
                return create_time;
            }

            public void setCreate_time(String create_time) {
                this.create_time = create_time;
            }

            public String getComment_content() {
                return comment_content;
            }

            public void setComment_content(String comment_content) {
                this.comment_content = comment_content;
            }

            public String getAt_user_id() {
                return at_user_id;
            }

            public void setAt_user_id(String at_user_id) {
                this.at_user_id = at_user_id;
            }

            public String getAt_user_nickname() {
                return at_user_nickname;
            }

            public void setAt_user_nickname(String at_user_nickname) {
                this.at_user_nickname = at_user_nickname;
            }

            public String getShow_reply_user_id() {
                return show_reply_user_id;
            }

            public void setShow_reply_user_id(String show_reply_user_id) {
                this.show_reply_user_id = show_reply_user_id;
            }

            public int getComment_like_num() {
                return comment_like_num;
            }

            public void setComment_like_num(int comment_like_num) {
                this.comment_like_num = comment_like_num;
            }

            public String getShow_reply_content() {
                return show_reply_content;
            }

            public void setShow_reply_content(String show_reply_content) {
                this.show_reply_content = show_reply_content;
            }

            public String getShow_reply_user_nickname() {
                return show_reply_user_nickname;
            }

            public void setShow_reply_user_nickname(String show_reply_user_nickname) {
                this.show_reply_user_nickname = show_reply_user_nickname;
            }

            public int getReply_num() {
                return reply_num;
            }

            public void setReply_num(int reply_num) {
                this.reply_num = reply_num;
            }

            public String getComment_like_id() {
                return comment_like_id;
            }

            public void setComment_like_id(String comment_like_id) {
                this.comment_like_id = comment_like_id;
            }
        }

        public static class ReplyBean {
            /**
             * items : [{"reply_id":"35","user_id":"324","user_avatar":"http://thirdqq.qlogo.cn/qqapp/1106563075/BC33171CABF6130E37A9D94856724FB5/100","user_nickname":"倔强的小青虫丶12141616411","user_member_expire_time":"0","user_level":"1","user_sex":"1","create_time":"1547545005","at_user_id":"0","at_user_nickname":"","reply_content":"这是微信213213123复"},{"reply_id":"9","user_id":"324","user_avatar":"http://thirdqq.qlogo.cn/qqapp/1106563075/BC33171CABF6130E37A9D94856724FB5/100","user_nickname":"倔强的小青虫丶12141616411","user_member_expire_time":"0","user_level":"1","user_sex":"1","create_time":"1547115895","at_user_id":"0","at_user_nickname":"","reply_content":"这是222bbbbbb复"}]
             * page : 1
             * pagesize : 20
             * pagetotal : 1
             * total : 2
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
                 * reply_id : 35
                 * user_id : 324
                 * user_avatar : http://thirdqq.qlogo.cn/qqapp/1106563075/BC33171CABF6130E37A9D94856724FB5/100
                 * user_nickname : 倔强的小青虫丶12141616411
                 * user_member_expire_time : 0
                 * user_level : 1
                 * user_sex : 1
                 * create_time : 1547545005
                 * at_user_id : 0
                 * at_user_nickname :
                 * reply_content : 这是微信213213123复
                 */

                private String reply_id;
                private String user_id;
                private String user_avatar;
                private String user_nickname;
                private HnColorfulNicknameBean user_colorful_nickname;
                private String user_birth;
                private String user_is_member;
                private String user_member_expire_time;
                private String create_time;
                private String user_rich_level;
                private String user_charm_level;
                private String user_nobility_source;
                private String user_number;
                private String user_gender;
                private String at_user_id;
                private String at_user_nickname;
                private String reply_content;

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

                public String getUser_birth() {
                    return user_birth;
                }

                public void setUser_birth(String user_birth) {
                    this.user_birth = user_birth;
                }

                public String getUser_is_member() {
                    return user_is_member;
                }

                public void setUser_is_member(String user_is_member) {
                    this.user_is_member = user_is_member;
                }

                public String getReply_id() {
                    return reply_id;
                }

                public void setReply_id(String reply_id) {
                    this.reply_id = reply_id;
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

                public String getAt_user_id() {
                    return at_user_id;
                }

                public void setAt_user_id(String at_user_id) {
                    this.at_user_id = at_user_id;
                }

                public String getAt_user_nickname() {
                    return at_user_nickname;
                }

                public void setAt_user_nickname(String at_user_nickname) {
                    this.at_user_nickname = at_user_nickname;
                }

                public String getReply_content() {
                    return reply_content;
                }

                public void setReply_content(String reply_content) {
                    this.reply_content = reply_content;
                }
            }
        }
    }
}
