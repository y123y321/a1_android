package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.os.Parcel;
import android.os.Parcelable;

import com.reslibrarytwo.model.BaseResponseModel;

import java.util.List;

/**
 */

public class HnCommunityCommentModle extends BaseResponseModel {


    /**
     * d : {"items":[{"comment_id":"1","user_id":"313","user_avatar":"http://thirdqq.qlogo.cn/qqapp/1106652113/9E3CD73EA8A959B6B2C44F9C7EA5FD27/100","user_nickname":"雨晴👄👄👄","user_level":"5","user_member_expire_time":"0","user_is_member":"Y","create_time":"1546426245","comment_content":"好贴","at_user_id":"317","at_user_nickname":"Dawn11261527320","comment_like_num":"0","show_reply_user_id":"0","show_reply_content":"","show_reply_user_nickname":"","reply_num":"0","comment_like_id":"0"}],"page":1,"pagesize":20,"pagetotal":1,"total":1,"prev":1,"next":1}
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
         * items : [{"comment_id":"1","user_id":"313","user_avatar":"http://thirdqq.qlogo.cn/qqapp/1106652113/9E3CD73EA8A959B6B2C44F9C7EA5FD27/100","user_nickname":"雨晴👄👄👄","user_level":"5","user_member_expire_time":"0","user_is_member":"Y","create_time":"1546426245","comment_content":"好贴","at_user_id":"317","at_user_nickname":"Dawn11261527320","comment_like_num":"0","show_reply_user_id":"0","show_reply_content":"","show_reply_user_nickname":"","reply_num":"0","comment_like_id":"0"}]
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

        public static class ItemsBean implements Parcelable{
            /**
             * comment_id : 1
             * user_id : 313
             * user_avatar : http://thirdqq.qlogo.cn/qqapp/1106652113/9E3CD73EA8A959B6B2C44F9C7EA5FD27/100
             * user_nickname : 雨晴👄👄👄
             * user_level : 5
             * user_member_expire_time : 0
             * user_is_member : Y
             * create_time : 1546426245
             * comment_content : 好贴
             * at_user_id : 317
             * at_user_nickname : Dawn11261527320
             * comment_like_num : 0
             * show_reply_user_id : 0
             * show_reply_content :
             * show_reply_user_nickname :
             * reply_num : 0
             * comment_like_id : 0
             */

            private String comment_id;
            private String user_id;
            private String user_avatar;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_rich_level;
            private String user_charm_level;
            private String  user_nobility_source;
            private String user_number;
            private String user_gender;
            private String user_birth;
            private String user_member_expire_time;
            private String user_is_member;
            private String create_time;
            private String comment_content;
            private String at_user_id;
            private String at_user_nickname;
            private int comment_like_num;
            private String show_reply_user_id;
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

            public String getUser_birth() {
                return user_birth;
            }

            public void setUser_birth(String user_birth) {
                this.user_birth = user_birth;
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


            public String getUser_member_expire_time() {
                return user_member_expire_time;
            }

            public void setUser_member_expire_time(String user_member_expire_time) {
                this.user_member_expire_time = user_member_expire_time;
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

            public int getComment_like_num() {
                return comment_like_num;
            }

            public void setComment_like_num(int comment_like_num) {
                this.comment_like_num = comment_like_num;
            }

            public String getShow_reply_user_id() {
                return show_reply_user_id;
            }

            public void setShow_reply_user_id(String show_reply_user_id) {
                this.show_reply_user_id = show_reply_user_id;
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

            @Override
            public int describeContents() {
                return 0;
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(this.comment_id);
                dest.writeString(this.user_id);
                dest.writeString(this.user_avatar);
                dest.writeString(this.user_nickname);
                dest.writeSerializable(user_colorful_nickname);
                dest.writeString(this.user_rich_level);
                dest.writeString(this.user_charm_level);
                dest.writeString(this.user_nobility_source);
                dest.writeString(this.user_number);
                dest.writeString(this.user_gender);
                dest.writeString(this.user_birth);
                dest.writeString(this.user_member_expire_time);
                dest.writeString(this.user_is_member);
                dest.writeString(this.create_time);
                dest.writeString(this.comment_content);
                dest.writeString(this.at_user_id);
                dest.writeString(this.at_user_nickname);
                dest.writeInt(this.comment_like_num);
                dest.writeString(this.show_reply_user_id);
                dest.writeString(this.show_reply_content);
                dest.writeString(this.show_reply_user_nickname);
                dest.writeInt(this.reply_num);
                dest.writeString(this.comment_like_id);
            }

            public ItemsBean() {
            }

            protected ItemsBean(Parcel in) {
                this.comment_id = in.readString();
                this.user_id = in.readString();
                this.user_avatar = in.readString();
                this.user_nickname = in.readString();
                user_colorful_nickname = (HnColorfulNicknameBean) in.readSerializable();
                this.user_rich_level = in.readString();
                this.user_charm_level = in.readString();
                this.user_nobility_source = in.readString();
                this.user_number = in.readString();
                this.user_gender = in.readString();
                this.user_birth = in.readString();
                this.user_member_expire_time = in.readString();
                this.user_is_member = in.readString();
                this.create_time = in.readString();
                this.comment_content = in.readString();
                this.at_user_id = in.readString();
                this.at_user_nickname = in.readString();
                this.comment_like_num = in.readInt();
                this.show_reply_user_id = in.readString();
                this.show_reply_content = in.readString();
                this.show_reply_user_nickname = in.readString();
                this.reply_num = in.readInt();
                this.comment_like_id = in.readString();
            }

            public static final Creator<ItemsBean> CREATOR = new Creator<ItemsBean>() {
                @Override
                public ItemsBean createFromParcel(Parcel source) {
                    return new ItemsBean(source);
                }

                @Override
                public ItemsBean[] newArray(int size) {
                    return new ItemsBean[size];
                }
            };
        }
    }
}
