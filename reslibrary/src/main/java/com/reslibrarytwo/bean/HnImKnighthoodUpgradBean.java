package com.reslibrarytwo.bean;

import android.os.Parcel;
import android.os.Parcelable;

import java.util.List;

public class HnImKnighthoodUpgradBean {


    /**
     * type : my_nobility_level_up
     * msg :
     * data : {"nobility_name":"男爵","nobility_show_img":"https://tiantong-1259630769.image.myqcloud.com/image/20191225/1577244414126792.jpg","rule":[{"nobility_rule_show_img":"https://tiantong-1259630769.image.myqcloud.com/image/20191225/1577244414126792.jpg","nobility_rule_name":"爵位勋章","nobility_rule_subtitle":""}]}
     */

    private String type;
    private String msg;
    private DataBean data;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public DataBean getData() {
        return data;
    }

    public void setData(DataBean data) {
        this.data = data;
    }

    public static class DataBean implements Parcelable {
        /**
         * nobility_name : 男爵
         * nobility_show_img : https://tiantong-1259630769.image.myqcloud.com/image/20191225/1577244414126792.jpg
         * rule : [{"nobility_rule_show_img":"https://tiantong-1259630769.image.myqcloud.com/image/20191225/1577244414126792.jpg","nobility_rule_name":"爵位勋章","nobility_rule_subtitle":""}]
         */

        private String nobility_name;
        private String nobility_show_img;
        private boolean failure=false;
        private List<RuleBean> rule;

        public boolean isFailure() {
            return failure;
        }

        public void setFailure(boolean failure) {
            this.failure = failure;
        }

        public String getNobility_name() {
            return nobility_name;
        }

        public void setNobility_name(String nobility_name) {
            this.nobility_name = nobility_name;
        }

        public String getNobility_show_img() {
            return nobility_show_img;
        }

        public void setNobility_show_img(String nobility_show_img) {
            this.nobility_show_img = nobility_show_img;
        }

        public List<RuleBean> getRule() {
            return rule;
        }

        public void setRule(List<RuleBean> rule) {
            this.rule = rule;
        }

        public static class RuleBean implements Parcelable{
            /**
             * nobility_rule_show_img : https://tiantong-1259630769.image.myqcloud.com/image/20191225/1577244414126792.jpg
             * nobility_rule_name : 爵位勋章
             * nobility_rule_subtitle :
             */

            private String nobility_rule_show_img;
            private String show_img;
            private String nobility_rule_name;
            private String nobility_rule_subtitle;

            public String getNobility_rule_show_img() {
                if (nobility_rule_show_img == null || nobility_rule_show_img.length() == 0) {
                    return show_img;
                }
                return nobility_rule_show_img;
            }

            public void setNobility_rule_show_img(String nobility_rule_show_img) {
                this.nobility_rule_show_img = nobility_rule_show_img;
            }

            public String getShow_img() {
                return show_img;
            }

            public void setShow_img(String show_img) {
                this.show_img = show_img;
            }

            public String getNobility_rule_name() {
                return nobility_rule_name;
            }

            public void setNobility_rule_name(String nobility_rule_name) {
                this.nobility_rule_name = nobility_rule_name;
            }

            public String getNobility_rule_subtitle() {
                return nobility_rule_subtitle;
            }

            public void setNobility_rule_subtitle(String nobility_rule_subtitle) {
                this.nobility_rule_subtitle = nobility_rule_subtitle;
            }

            @Override
            public int describeContents() {
                return 0;
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(this.nobility_rule_show_img);
                dest.writeString(this.show_img);
                dest.writeString(this.nobility_rule_name);
                dest.writeString(this.nobility_rule_subtitle);
            }

            public RuleBean() {
            }

            protected RuleBean(Parcel in) {
                this.nobility_rule_show_img = in.readString();
                this.show_img = in.readString();
                this.nobility_rule_name = in.readString();
                this.nobility_rule_subtitle = in.readString();
            }

            public static final Creator<RuleBean> CREATOR = new Creator<RuleBean>() {
                @Override
                public RuleBean createFromParcel(Parcel source) {
                    return new RuleBean(source);
                }

                @Override
                public RuleBean[] newArray(int size) {
                    return new RuleBean[size];
                }
            };
        }

        public DataBean() {
        }

        @Override
        public int describeContents() {
            return 0;
        }

        @Override
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.nobility_name);
            dest.writeString(this.nobility_show_img);
            dest.writeByte(this.failure ? (byte) 1 : (byte) 0);
            dest.writeTypedList(this.rule);
        }

        protected DataBean(Parcel in) {
            this.nobility_name = in.readString();
            this.nobility_show_img = in.readString();
            this.failure = in.readByte() != 0;
            this.rule = in.createTypedArrayList(RuleBean.CREATOR);
        }

        public static final Creator<DataBean> CREATOR = new Creator<DataBean>() {
            @Override
            public DataBean createFromParcel(Parcel source) {
                return new DataBean(source);
            }

            @Override
            public DataBean[] newArray(int size) {
                return new DataBean[size];
            }
        };
    }
}
