package com.reslibrarytwo.model;

import android.os.Parcel;
import android.os.Parcelable;

public class HnCommunityTagDetailModel extends BaseResponseModel {

    /**
     * d : {"list":{"short_posts_tag_id":"2","short_posts_tag_text":"冰凉一夏","short_posts_tag_bg":"","short_posts_tag_img":"","short_posts_num":2}}
     * r : 17.538070678711ms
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
         * list : {"short_posts_tag_id":"2","short_posts_tag_text":"冰凉一夏","short_posts_tag_bg":"","short_posts_tag_img":"","short_posts_num":2}
         */

        private ListBean list;

        public ListBean getList() {
            return list;
        }

        public void setList(ListBean list) {
            this.list = list;
        }

        public static class ListBean implements Parcelable {
            /**
             * short_posts_tag_id : 2
             * short_posts_tag_text : 冰凉一夏
             * short_posts_tag_bg :
             * short_posts_tag_img :
             * short_posts_num : 2
             */

            private String short_posts_tag_id;
            private String short_posts_tag_text;
            private String short_posts_tag_bg;
            private String short_posts_tag_img;
            private int short_posts_num;

            public String getShort_posts_tag_id() {
                return short_posts_tag_id;
            }

            public void setShort_posts_tag_id(String short_posts_tag_id) {
                this.short_posts_tag_id = short_posts_tag_id;
            }

            public String getShort_posts_tag_text() {
                return short_posts_tag_text;
            }

            public void setShort_posts_tag_text(String short_posts_tag_text) {
                this.short_posts_tag_text = short_posts_tag_text;
            }

            public String getShort_posts_tag_bg() {
                return short_posts_tag_bg;
            }

            public void setShort_posts_tag_bg(String short_posts_tag_bg) {
                this.short_posts_tag_bg = short_posts_tag_bg;
            }

            public String getShort_posts_tag_img() {
                return short_posts_tag_img;
            }

            public void setShort_posts_tag_img(String short_posts_tag_img) {
                this.short_posts_tag_img = short_posts_tag_img;
            }

            public int getShort_posts_num() {
                return short_posts_num;
            }

            public void setShort_posts_num(int short_posts_num) {
                this.short_posts_num = short_posts_num;
            }

            @Override
            public int describeContents() {
                return 0;
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(this.short_posts_tag_id);
                dest.writeString(this.short_posts_tag_text);
                dest.writeString(this.short_posts_tag_bg);
                dest.writeString(this.short_posts_tag_img);
                dest.writeInt(this.short_posts_num);
            }

            public ListBean() {
            }

            protected ListBean(Parcel in) {
                this.short_posts_tag_id = in.readString();
                this.short_posts_tag_text = in.readString();
                this.short_posts_tag_bg = in.readString();
                this.short_posts_tag_img = in.readString();
                this.short_posts_num = in.readInt();
            }

            public static final Creator<ListBean> CREATOR = new Creator<ListBean>() {
                @Override
                public ListBean createFromParcel(Parcel source) {
                    return new ListBean(source);
                }

                @Override
                public ListBean[] newArray(int size) {
                    return new ListBean[size];
                }
            };
        }
    }
}
