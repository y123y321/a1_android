package com.yuyin.live.room.model;

import android.os.Parcel;
import android.os.Parcelable;

import com.reslibrarytwo.model.BaseResponseModel;

import java.util.List;

public class BidingRoomConfigModel extends BaseResponseModel {

    private DBean d;
    private String r;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public String getR() {
        return r;
    }

    public void setR(String r) {
        this.r = r;
    }

    public static class DBean implements Parcelable {
        private List<RelationBean> intimacy_categorys;

        public List<RelationBean> getIntimacy_categorys() {
            return intimacy_categorys;
        }

        public void setIntimacy_categorys(List<RelationBean> intimacy_categorys) {
            this.intimacy_categorys = intimacy_categorys;
        }

        public static class RelationBean implements Parcelable {
            private String intimacy_category_id;
            private String intimacy_category_name;
            private String intimacy_category_price;
            private String intimacy_category_declaration;
            /**
             * 是否可选，1不可，0可选
             */
            private int disable;
            /**
             * 关系绑定数量
             */
            private int binds;
            private List<Days> intimacy_days;


            protected RelationBean(Parcel in) {
                intimacy_category_id = in.readString();
                intimacy_category_name = in.readString();
                intimacy_category_price = in.readString();
                intimacy_category_declaration = in.readString();
                disable = in.readInt();
                binds = in.readInt();
                intimacy_days = in.createTypedArrayList(Days.CREATOR);
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(intimacy_category_id);
                dest.writeString(intimacy_category_name);
                dest.writeString(intimacy_category_price);
                dest.writeString(intimacy_category_declaration);
                dest.writeInt(disable);
                dest.writeInt(binds);
                dest.writeTypedList(intimacy_days);
            }

            @Override
            public int describeContents() {
                return 0;
            }

            public static final Creator<RelationBean> CREATOR = new Creator<RelationBean>() {
                @Override
                public RelationBean createFromParcel(Parcel in) {
                    return new RelationBean(in);
                }

                @Override
                public RelationBean[] newArray(int size) {
                    return new RelationBean[size];
                }
            };

            public String getIntimacy_category_id() {
                return intimacy_category_id;
            }

            public void setIntimacy_category_id(String intimacy_category_id) {
                this.intimacy_category_id = intimacy_category_id;
            }

            public String getIntimacy_category_name() {
                return intimacy_category_name;
            }

            public void setIntimacy_category_name(String intimacy_category_name) {
                this.intimacy_category_name = intimacy_category_name;
            }

            public String getIntimacy_category_price() {
                return intimacy_category_price;
            }

            public void setIntimacy_category_price(String intimacy_category_price) {
                this.intimacy_category_price = intimacy_category_price;
            }

            public String getIntimacy_category_declaration() {
                return intimacy_category_declaration;
            }

            public void setIntimacy_category_declaration(String intimacy_category_declaration) {
                this.intimacy_category_declaration = intimacy_category_declaration;
            }

            public int getDisable() {
                return disable;
            }

            public void setDisable(int disable) {
                this.disable = disable;
            }

            public int getBinds() {
                return binds;
            }

            public void setBinds(int binds) {
                this.binds = binds;
            }

            public List<Days> getIntimacy_days() {
                return intimacy_days;
            }

            public void setIntimacy_days(List<Days> intimacy_days) {
                this.intimacy_days = intimacy_days;
            }
        }


        public static class Days implements Parcelable {
            private String id;
            private String days;
            private int min_price;
            private int max_price;

            protected Days(Parcel in) {
                id = in.readString();
                days = in.readString();
                min_price = in.readInt();
                max_price = in.readInt();
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(id);
                dest.writeString(days);
                dest.writeInt(min_price);
                dest.writeInt(max_price);
            }

            @Override
            public int describeContents() {
                return 0;
            }

            public static final Creator<Days> CREATOR = new Creator<Days>() {
                @Override
                public Days createFromParcel(Parcel in) {
                    return new Days(in);
                }

                @Override
                public Days[] newArray(int size) {
                    return new Days[size];
                }
            };

            public String getId() {
                return id;
            }

            public void setId(String id) {
                this.id = id;
            }

            public String getDays() {
                return days;
            }

            public void setDays(String days) {
                this.days = days;
            }

            public int getMin_price() {
                return min_price;
            }

            public void setMin_price(int min_price) {
                this.min_price = min_price;
            }

            public int getMax_price() {
                return max_price;
            }

            public void setMax_price(int max_price) {
                this.max_price = max_price;
            }
        }

        protected DBean(Parcel in) {
            intimacy_categorys = in.createTypedArrayList(RelationBean.CREATOR);
        }

        @Override
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeTypedList(intimacy_categorys);
        }

        @Override
        public int describeContents() {
            return 0;
        }

        public static final Creator<DBean> CREATOR = new Creator<DBean>() {
            @Override
            public DBean createFromParcel(Parcel in) {
                return new DBean(in);
            }

            @Override
            public DBean[] newArray(int size) {
                return new DBean[size];
            }
        };
    }

}
