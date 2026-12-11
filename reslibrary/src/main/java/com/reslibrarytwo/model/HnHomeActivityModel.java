package com.reslibrarytwo.model;

import android.os.Parcel;
import android.os.Parcelable;

public class HnHomeActivityModel extends BaseResponseModel {


    /**
     * d : {"popup":{"activity_popup_id":"3","activity_popup_img":"https://tiantong-1259630769.image.myqcloud.com/image/20211025/1635132929932115.png","activity_popup_url":"141"}}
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
         * popup : {"activity_popup_id":"3","activity_popup_img":"https://tiantong-1259630769.image.myqcloud.com/image/20211025/1635132929932115.png","activity_popup_url":"141"}
         */

        private PopupBean popup;

        public PopupBean getPopup() {
            return popup;
        }

        public void setPopup(PopupBean popup) {
            this.popup = popup;
        }

        public static class PopupBean implements Parcelable {
            /**
             * activity_popup_id : 3
             * activity_popup_img : https://tiantong-1259630769.image.myqcloud.com/image/20211025/1635132929932115.png
             * activity_popup_url : 141
             */

            private String activity_popup_id;
            private String activity_popup_img;
            private String activity_popup_url;
            private String activity_popup_type;

            protected PopupBean(Parcel in) {
                activity_popup_id = in.readString();
                activity_popup_img = in.readString();
                activity_popup_url = in.readString();
                activity_popup_type = in.readString();
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(activity_popup_id);
                dest.writeString(activity_popup_img);
                dest.writeString(activity_popup_url);
                dest.writeString(activity_popup_type);
            }

            @Override
            public int describeContents() {
                return 0;
            }

            public static final Creator<PopupBean> CREATOR = new Creator<PopupBean>() {
                @Override
                public PopupBean createFromParcel(Parcel in) {
                    return new PopupBean(in);
                }

                @Override
                public PopupBean[] newArray(int size) {
                    return new PopupBean[size];
                }
            };

            public String getActivity_popup_type() {
                return activity_popup_type;
            }

            public void setActivity_popup_type(String activity_popup_type) {
                this.activity_popup_type = activity_popup_type;
            }

            public String getActivity_popup_id() {
                return activity_popup_id;
            }

            public void setActivity_popup_id(String activity_popup_id) {
                this.activity_popup_id = activity_popup_id;
            }

            public String getActivity_popup_img() {
                return activity_popup_img;
            }

            public void setActivity_popup_img(String activity_popup_img) {
                this.activity_popup_img = activity_popup_img;
            }

            public String getActivity_popup_url() {
                return activity_popup_url;
            }

            public void setActivity_popup_url(String activity_popup_url) {
                this.activity_popup_url = activity_popup_url;
            }
        }
    }
}
