package com.reslibrarytwo.model;

import android.os.Parcel;
import android.os.Parcelable;

import java.util.ArrayList;
import java.util.List;

/**
 */

public class HnLoginTargetModel extends BaseResponseModel implements Parcelable {


    /**
     * d : {"target_type":"room","target_info":{"room_id":4}}
     * r : 23.36597442627ms
     */

    private DBean d;

    protected HnLoginTargetModel(Parcel in) {
    }

    public static final Creator<HnLoginTargetModel> CREATOR = new Creator<HnLoginTargetModel>() {
        @Override
        public HnLoginTargetModel createFromParcel(Parcel in) {
            return new HnLoginTargetModel(in);
        }

        @Override
        public HnLoginTargetModel[] newArray(int size) {
            return new HnLoginTargetModel[size];
        }
    };

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }


    public static class DBean implements Parcelable {
        /**
         * target_type : room
         * target_info : {"room_id":4}
         */

        private String target_type;
        private TargetInfoBean target_info;

        protected DBean(Parcel in) {
            target_type = in.readString();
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

        public String getTarget_type() {
            return target_type;
        }

        public void setTarget_type(String target_type) {
            this.target_type = target_type;
        }

        public TargetInfoBean getTarget_info() {
            return target_info;
        }

        public void setTarget_info(TargetInfoBean target_info) {
            this.target_info = target_info;
        }

        @Override
        public int describeContents() {
            return 0;
        }

        @Override
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(target_type);
        }

        public static class TargetInfoBean implements Parcelable {
            /**
             * room_id : 4
             */

            private String room_id;
            private ArrayList<ListBean> room_list;


            protected TargetInfoBean(Parcel in) {
                room_id = in.readString();
                room_list = in.createTypedArrayList(ListBean.CREATOR);
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(room_id);
                dest.writeTypedList(room_list);
            }

            @Override
            public int describeContents() {
                return 0;
            }

            public static final Creator<TargetInfoBean> CREATOR = new Creator<TargetInfoBean>() {
                @Override
                public TargetInfoBean createFromParcel(Parcel in) {
                    return new TargetInfoBean(in);
                }

                @Override
                public TargetInfoBean[] newArray(int size) {
                    return new TargetInfoBean[size];
                }
            };

            public ArrayList<ListBean> getRoom_list() {
                return room_list;
            }

            public void setRoom_list(ArrayList<ListBean> room_list) {
                this.room_list = room_list;
            }

            public String getRoom_id() {
                return room_id;
            }

            public void setRoom_id(String room_id) {
                this.room_id = room_id;
            }



            public static class ListBean implements Parcelable {


                /**
                 * room_cover : https://tiantong-1259630769.image.myqcloud.com/image/20201118/1605680199752705.png
                 * room_name : 可了了了了3的房间啦啦啦啦啦啦啦啦啦啦啦
                 * room_id : 6
                 */

                private String room_cover;
                private String room_name;
                private String room_id;

                protected ListBean(Parcel in) {
                    room_cover = in.readString();
                    room_name = in.readString();
                    room_id = in.readString();
                }

                public static final Creator<ListBean> CREATOR = new Creator<ListBean>() {
                    @Override
                    public ListBean createFromParcel(Parcel in) {
                        return new ListBean(in);
                    }

                    @Override
                    public ListBean[] newArray(int size) {
                        return new ListBean[size];
                    }
                };

                public String getRoom_cover() {
                    return room_cover;
                }

                public void setRoom_cover(String room_cover) {
                    this.room_cover = room_cover;
                }

                public String getRoom_name() {
                    return room_name;
                }

                public void setRoom_name(String room_name) {
                    this.room_name = room_name;
                }

                public String getRoom_id() {
                    return room_id;
                }

                public void setRoom_id(String room_id) {
                    this.room_id = room_id;
                }

                @Override
                public int describeContents() {
                    return 0;
                }

                @Override
                public void writeToParcel(Parcel dest, int flags) {
                    dest.writeString(room_cover);
                    dest.writeString(room_name);
                    dest.writeString(room_id);
                }
            }
        }
    }
}
