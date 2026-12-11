package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chad.library.adapter.base.entity.MultiItemEntity;

import java.util.ArrayList;
import java.util.List;

public class HnFansGroupInfoModel extends BaseResponseModel implements Parcelable {


    /**
     * d : {"list":[{"user_id":"63","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/avatar/against.png","user_nickname":"63","group_name":"","user_group_level":1}],"group_info":{"fans_total_number":1,"group_name":"","user_id":"680","user_avatar":"http://thirdqq.qlogo.cn/g?b=oidb&k=K3vacCLEBnFTcAPut39kSw&s=100&t=1614437014","user_nickname":"还热衷吗","my_exists_flg":"Y","fans_group_show":""},"sign_in_info":{"list":[{"gift_number":"10","sign_in_flg":"N"},{"gift_number":"10","sign_in_flg":"N"},{"gift_number":"20","sign_in_flg":"N"}],"today_sign_flg":"N"}}
     */

    private DBean d;

    protected HnFansGroupInfoModel(Parcel in) {
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<HnFansGroupInfoModel> CREATOR = new Creator<HnFansGroupInfoModel>() {
        @Override
        public HnFansGroupInfoModel createFromParcel(Parcel in) {
            return new HnFansGroupInfoModel(in);
        }

        @Override
        public HnFansGroupInfoModel[] newArray(int size) {
            return new HnFansGroupInfoModel[size];
        }
    };

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean implements Parcelable {
        /**
         * list : [{"user_id":"63","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/avatar/against.png","user_nickname":"63","group_name":"","user_group_level":1}]
         * group_info : {"fans_total_number":1,"group_name":"","user_id":"680","user_avatar":"http://thirdqq.qlogo.cn/g?b=oidb&k=K3vacCLEBnFTcAPut39kSw&s=100&t=1614437014","user_nickname":"还热衷吗","my_exists_flg":"Y","fans_group_show":""}
         * sign_in_info : {"list":[{"gift_number":"10","sign_in_flg":"N"},{"gift_number":"10","sign_in_flg":"N"},{"gift_number":"20","sign_in_flg":"N"}],"today_sign_flg":"N"}
         */

        private GroupInfoBean group_info;
        private SignInInfoBean sign_in_info;
        private String user_coin;
        private String fans_group_desc_url;
        private List<ListBeanX> list;

        public DBean() {
        }

        protected DBean(Parcel in) {
            group_info = in.readParcelable(GroupInfoBean.class.getClassLoader());
            sign_in_info = in.readParcelable(SignInInfoBean.class.getClassLoader());
            user_coin = in.readString();
            fans_group_desc_url = in.readString();
            list = in.createTypedArrayList(ListBeanX.CREATOR);
        }

        @Override
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeParcelable(group_info, flags);
            dest.writeParcelable(sign_in_info, flags);
            dest.writeString(user_coin);
            dest.writeString(fans_group_desc_url);
            dest.writeTypedList(list);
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

        public String getFans_group_desc_url() {
            return fans_group_desc_url;
        }

        public void setFans_group_desc_url(String fans_group_desc_url) {
            this.fans_group_desc_url = fans_group_desc_url;
        }

        public String getUser_coin() {
            return user_coin;
        }

        public void setUser_coin(String user_coin) {
            this.user_coin = user_coin;
        }

        public GroupInfoBean getGroup_info() {
            return group_info;
        }

        public void setGroup_info(GroupInfoBean group_info) {
            this.group_info = group_info;
        }

        public SignInInfoBean getSign_in_info() {
            return sign_in_info;
        }

        public void setSign_in_info(SignInInfoBean sign_in_info) {
            this.sign_in_info = sign_in_info;
        }

        public List<ListBeanX> getList() {
            if (list == null){
                list = new ArrayList<>();
            }
            return list;
        }

        public void setList(List<ListBeanX> list) {
            this.list = list;
        }

        public static class GroupInfoBean implements Parcelable {
            /**
             * fans_total_number : 1
             * group_name :
             * user_id : 680
             * user_avatar : http://thirdqq.qlogo.cn/g?b=oidb&k=K3vacCLEBnFTcAPut39kSw&s=100&t=1614437014
             * user_nickname : 还热衷吗
             * my_exists_flg : Y
             * fans_group_show :
             */

            private int fans_total_number;
            private String group_name;
            private String user_id;
            private String user_avatar;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String my_exists_flg;
            private String fans_group_show;
            private String join_need_coin;
            private String can_edit_name;//Y=可以修改名称，N=不可以修改名称

            public GroupInfoBean(
                    int fans_total_number,
                    String group_name,
                    String user_id,
                    String user_avatar,
                    String my_exists_flg,
                    String join_need_coin) {
                this.fans_total_number = fans_total_number;
                this.group_name = group_name;
                this.user_id = user_id;
                this.user_avatar = user_avatar;
                this.my_exists_flg = my_exists_flg;
                this.join_need_coin = join_need_coin;
            }

            protected GroupInfoBean(Parcel in) {
                fans_total_number = in.readInt();
                group_name = in.readString();
                user_id = in.readString();
                user_avatar = in.readString();
                user_nickname = in.readString();
                user_colorful_nickname = (HnColorfulNicknameBean) in.readSerializable();
                my_exists_flg = in.readString();
                fans_group_show = in.readString();
                join_need_coin = in.readString();
                can_edit_name = in.readString();
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeInt(fans_total_number);
                dest.writeString(group_name);
                dest.writeString(user_id);
                dest.writeString(user_avatar);
                dest.writeString(user_nickname);
                dest.writeSerializable(user_colorful_nickname);
                dest.writeString(my_exists_flg);
                dest.writeString(fans_group_show);
                dest.writeString(join_need_coin);
                dest.writeString(can_edit_name);
            }

            @Override
            public int describeContents() {
                return 0;
            }

            public static final Creator<GroupInfoBean> CREATOR = new Creator<GroupInfoBean>() {
                @Override
                public GroupInfoBean createFromParcel(Parcel in) {
                    return new GroupInfoBean(in);
                }

                @Override
                public GroupInfoBean[] newArray(int size) {
                    return new GroupInfoBean[size];
                }
            };

            public String getCan_edit_name() {
                return can_edit_name;
            }

            public void setCan_edit_name(String can_edit_name) {
                this.can_edit_name = can_edit_name;
            }

            public String getJoin_need_coin() {
                return join_need_coin;
            }

            public void setJoin_need_coin(String join_need_coin) {
                this.join_need_coin = join_need_coin;
            }

            public int getFans_total_number() {
                return fans_total_number;
            }

            public void setFans_total_number(int fans_total_number) {
                this.fans_total_number = fans_total_number;
            }

            public String getGroup_name() {
                return group_name;
            }

            public void setGroup_name(String group_name) {
                this.group_name = group_name;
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

            public String getMy_exists_flg() {
                return my_exists_flg;
            }

            public void setMy_exists_flg(String my_exists_flg) {
                this.my_exists_flg = my_exists_flg;
            }

            public String getFans_group_show() {
                return fans_group_show;
            }

            public void setFans_group_show(String fans_group_show) {
                this.fans_group_show = fans_group_show;
            }
        }

        public static class SignInInfoBean implements Parcelable {
            /**
             * list : [{"gift_number":"10","sign_in_flg":"N"},{"gift_number":"10","sign_in_flg":"N"},{"gift_number":"20","sign_in_flg":"N"}]
             * today_sign_flg : N
             */

            private String today_sign_flg;
            private String sign_in_coin;
            private String today_index;
            private List<ListBean> list;

            protected SignInInfoBean(Parcel in) {
                today_sign_flg = in.readString();
                sign_in_coin = in.readString();
                today_index = in.readString();
                list = in.createTypedArrayList(ListBean.CREATOR);
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(today_sign_flg);
                dest.writeString(sign_in_coin);
                dest.writeString(today_index);
                dest.writeTypedList(list);
            }

            @Override
            public int describeContents() {
                return 0;
            }

            public static final Creator<SignInInfoBean> CREATOR = new Creator<SignInInfoBean>() {
                @Override
                public SignInInfoBean createFromParcel(Parcel in) {
                    return new SignInInfoBean(in);
                }

                @Override
                public SignInInfoBean[] newArray(int size) {
                    return new SignInInfoBean[size];
                }
            };

            public String getSign_in_coin() {
                return sign_in_coin;
            }

            public void setSign_in_coin(String sign_in_coin) {
                this.sign_in_coin = sign_in_coin;
            }

            public String getToday_index() {
                return today_index;
            }

            public void setToday_index(String today_index) {
                this.today_index = today_index;
            }

            public String getToday_sign_flg() {
                return today_sign_flg;
            }

            public void setToday_sign_flg(String today_sign_flg) {
                this.today_sign_flg = today_sign_flg;
            }

            public List<ListBean> getList() {
                return list;
            }

            public void setList(List<ListBean> list) {
                this.list = list;
            }

            public static class ListBean implements Parcelable,MultiItemEntity {

                public static final int SIGN_DAYNOMAL = 1;
                public static final int SIGN_DAYEND = 2;

                /**
                 * gift_number : 10
                 * sign_in_flg : N
                 */

                private String gift_number;
                private String sign_in_flg;
                private int type_of_item;

                protected ListBean(Parcel in) {
                    gift_number = in.readString();
                    sign_in_flg = in.readString();
                    type_of_item = in.readInt();
                }

                @Override
                public void writeToParcel(Parcel dest, int flags) {
                    dest.writeString(gift_number);
                    dest.writeString(sign_in_flg);
                    dest.writeInt(type_of_item);
                }

                @Override
                public int describeContents() {
                    return 0;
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

                public int getType_of_item() {
                    return type_of_item;
                }

                public void setType_of_item(int type_of_item) {
                    this.type_of_item = type_of_item;
                }

                public String getGift_number() {
                    return gift_number;
                }

                public void setGift_number(String gift_number) {
                    this.gift_number = gift_number;
                }

                public String getSign_in_flg() {
                    return sign_in_flg;
                }

                public void setSign_in_flg(String sign_in_flg) {
                    this.sign_in_flg = sign_in_flg;
                }

                @Override
                public int getItemType() {
                    return type_of_item;
                }
            }
        }

        public static class ListBeanX implements Parcelable {
            /**
             * user_id : 63
             * user_avatar : https://tiantong-1259630769.image.myqcloud.com/static/avatar/against.png
             * user_nickname : 63
             * group_name :
             * user_group_level : 1
             */

            private String user_id;
            private String user_avatar;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String group_name;
            private String fans_value;
            private int user_group_level;

            protected ListBeanX(Parcel in) {
                user_id = in.readString();
                user_avatar = in.readString();
                user_nickname = in.readString();
                user_colorful_nickname = (HnColorfulNicknameBean) in.readSerializable();
                group_name = in.readString();
                fans_value = in.readString();
                user_group_level = in.readInt();
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(user_id);
                dest.writeString(user_avatar);
                dest.writeString(user_nickname);
                dest.writeSerializable(user_colorful_nickname);
                dest.writeString(group_name);
                dest.writeString(fans_value);
                dest.writeInt(user_group_level);
            }

            @Override
            public int describeContents() {
                return 0;
            }

            public static final Creator<ListBeanX> CREATOR = new Creator<ListBeanX>() {
                @Override
                public ListBeanX createFromParcel(Parcel in) {
                    return new ListBeanX(in);
                }

                @Override
                public ListBeanX[] newArray(int size) {
                    return new ListBeanX[size];
                }
            };

            public String getFans_value() {
                return fans_value;
            }

            public void setFans_value(String fans_value) {
                this.fans_value = fans_value;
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

            public String getGroup_name() {
                return group_name;
            }

            public void setGroup_name(String group_name) {
                this.group_name = group_name;
            }

            public int getUser_group_level() {
                return user_group_level;
            }

            public void setUser_group_level(int user_group_level) {
                this.user_group_level = user_group_level;
            }
        }
    }
}
