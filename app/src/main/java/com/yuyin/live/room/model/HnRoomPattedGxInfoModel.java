package com.yuyin.live.room.model;

import android.os.Parcel;
import android.os.Parcelable;

import com.reslibrarytwo.model.BaseResponseModel;

import java.util.ArrayList;
import java.util.List;

public class HnRoomPattedGxInfoModel extends BaseResponseModel {


    /**
     * d : {"users":[{"user_id":"24","avatar":"https://voicefiles.yushangls.top/image/20240711/1720633406867380.png","nickname":"瑞克2633"},{"user_id":"25","avatar":"https://voicefiles.yushangls.top/image/20240711/1720633391353848.png","nickname":"瑞克2644"}],"intimate_list":{"days":"1","category":[{"intimacy_category_id":"5","intimacy_category_name":"恋人","intimacy_category_price":"18800","intimacy_category_declaration":"遇见你，看万物都怦然心动。","intimacy_category_intimacy_sort":"0","intimacy_category_icon_1":"https://voicefiles.yushangls.top/image/20240711/1720702179225746.png","intimacy_category_icon_2":"https://voicefiles.yushangls.top/image/20240711/1720702230340899.png","intimacy_category_icon_3":"https://voicefiles.yushangls.top/image/20240711/1720702230340899.png","intimacy_category_space_bg":"https://file2.douxiangyue.com/image/20230607/1686131232667491.png","intimacy_category_enter_room_url":"","intimacy_category_seat_url":"","intimacy_category_gender":"all","intimacy_category_num":"1","intimacy_category_status":"0","intimacy_category_create_time":"1681116570","intimacy_category_update_time":"1720716272","intimacy_category_avatar":"https://file2.douxiangyue.com/image/20230410/1681117795766706.png","intimacy_category_text_color":"#FF79D2","intimacy_category_bg_color":"#FFFFFF","intimacy_category_split_coin":"0"},{"intimacy_category_id":"4","intimacy_category_name":"挚友","intimacy_category_price":"9900","intimacy_category_declaration":"友谊如音符，我们共同聆听","intimacy_category_intimacy_sort":"1","intimacy_category_icon_1":"https://voicefiles.yushangls.top/image/20240711/1720702186632067.png","intimacy_category_icon_2":"https://voicefiles.yushangls.top/image/20240711/1720702250316930.png","intimacy_category_icon_3":"https://voicefiles.yushangls.top/image/20240711/1720702250316930.png","intimacy_category_space_bg":"https://file2.douxiangyue.com/image/20230612/1686566314212012.png","intimacy_category_enter_room_url":"","intimacy_category_seat_url":"","intimacy_category_gender":"all","intimacy_category_num":"5","intimacy_category_status":"0","intimacy_category_create_time":"1685607290","intimacy_category_update_time":"1720702258","intimacy_category_avatar":"https://file2.douxiangyue.com/image/20230601/1685607277592188.png","intimacy_category_text_color":"#9575FF","intimacy_category_bg_color":"#F7F5FF","intimacy_category_split_coin":"0"},{"intimacy_category_id":"3","intimacy_category_name":"闺蜜","intimacy_category_price":"6600","intimacy_category_declaration":"这是属于我们的友谊","intimacy_category_intimacy_sort":"2","intimacy_category_icon_1":"https://voicefiles.yushangls.top/image/20240711/1720702193354080.png","intimacy_category_icon_2":"https://voicefiles.yushangls.top/image/20240711/1720702265648319.png","intimacy_category_icon_3":"https://voicefiles.yushangls.top/image/20240711/1720702265648319.png","intimacy_category_space_bg":"https://file2.douxiangyue.com/image/20230607/1686131265323146.png","intimacy_category_enter_room_url":"","intimacy_category_seat_url":"","intimacy_category_gender":"all","intimacy_category_num":"5","intimacy_category_status":"0","intimacy_category_create_time":"1685695352","intimacy_category_update_time":"1720716266","intimacy_category_avatar":"https://file2.douxiangyue.com/image/20230602/1685695342375807.png","intimacy_category_text_color":"#FF89B4","intimacy_category_bg_color":"#FFDDDE","intimacy_category_split_coin":"0"},{"intimacy_category_id":"2","intimacy_category_name":"死党","intimacy_category_price":"3300","intimacy_category_declaration":"既为兄弟，亦是知己","intimacy_category_intimacy_sort":"4","intimacy_category_icon_1":"https://voicefiles.yushangls.top/image/20240711/1720702286582817.png","intimacy_category_icon_2":"https://voicefiles.yushangls.top/image/20240711/1720702295634381.png","intimacy_category_icon_3":"https://voicefiles.yushangls.top/image/20240711/1720702295634381.png","intimacy_category_space_bg":"https://file2.douxiangyue.com/image/20230607/1686131291997572.png","intimacy_category_enter_room_url":"","intimacy_category_seat_url":"","intimacy_category_gender":"all","intimacy_category_num":"5","intimacy_category_status":"0","intimacy_category_create_time":"1685695800","intimacy_category_update_time":"1720702301","intimacy_category_avatar":"https://file2.douxiangyue.com/image/20230602/1685695789511154.png","intimacy_category_text_color":"#3EC6FF","intimacy_category_bg_color":"#EFF9FF","intimacy_category_split_coin":"0"}]}}
     * r : 2386.1560821533ms
     */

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
        /**
         * users : [{"user_id":"24","avatar":"https://voicefiles.yushangls.top/image/20240711/1720633406867380.png","nickname":"瑞克2633"},{"user_id":"25","avatar":"https://voicefiles.yushangls.top/image/20240711/1720633391353848.png","nickname":"瑞克2644"}]
         * intimate_list : {"days":"1","category":[{"intimacy_category_id":"5","intimacy_category_name":"恋人","intimacy_category_price":"18800","intimacy_category_declaration":"遇见你，看万物都怦然心动。","intimacy_category_intimacy_sort":"0","intimacy_category_icon_1":"https://voicefiles.yushangls.top/image/20240711/1720702179225746.png","intimacy_category_icon_2":"https://voicefiles.yushangls.top/image/20240711/1720702230340899.png","intimacy_category_icon_3":"https://voicefiles.yushangls.top/image/20240711/1720702230340899.png","intimacy_category_space_bg":"https://file2.douxiangyue.com/image/20230607/1686131232667491.png","intimacy_category_enter_room_url":"","intimacy_category_seat_url":"","intimacy_category_gender":"all","intimacy_category_num":"1","intimacy_category_status":"0","intimacy_category_create_time":"1681116570","intimacy_category_update_time":"1720716272","intimacy_category_avatar":"https://file2.douxiangyue.com/image/20230410/1681117795766706.png","intimacy_category_text_color":"#FF79D2","intimacy_category_bg_color":"#FFFFFF","intimacy_category_split_coin":"0"},{"intimacy_category_id":"4","intimacy_category_name":"挚友","intimacy_category_price":"9900","intimacy_category_declaration":"友谊如音符，我们共同聆听","intimacy_category_intimacy_sort":"1","intimacy_category_icon_1":"https://voicefiles.yushangls.top/image/20240711/1720702186632067.png","intimacy_category_icon_2":"https://voicefiles.yushangls.top/image/20240711/1720702250316930.png","intimacy_category_icon_3":"https://voicefiles.yushangls.top/image/20240711/1720702250316930.png","intimacy_category_space_bg":"https://file2.douxiangyue.com/image/20230612/1686566314212012.png","intimacy_category_enter_room_url":"","intimacy_category_seat_url":"","intimacy_category_gender":"all","intimacy_category_num":"5","intimacy_category_status":"0","intimacy_category_create_time":"1685607290","intimacy_category_update_time":"1720702258","intimacy_category_avatar":"https://file2.douxiangyue.com/image/20230601/1685607277592188.png","intimacy_category_text_color":"#9575FF","intimacy_category_bg_color":"#F7F5FF","intimacy_category_split_coin":"0"},{"intimacy_category_id":"3","intimacy_category_name":"闺蜜","intimacy_category_price":"6600","intimacy_category_declaration":"这是属于我们的友谊","intimacy_category_intimacy_sort":"2","intimacy_category_icon_1":"https://voicefiles.yushangls.top/image/20240711/1720702193354080.png","intimacy_category_icon_2":"https://voicefiles.yushangls.top/image/20240711/1720702265648319.png","intimacy_category_icon_3":"https://voicefiles.yushangls.top/image/20240711/1720702265648319.png","intimacy_category_space_bg":"https://file2.douxiangyue.com/image/20230607/1686131265323146.png","intimacy_category_enter_room_url":"","intimacy_category_seat_url":"","intimacy_category_gender":"all","intimacy_category_num":"5","intimacy_category_status":"0","intimacy_category_create_time":"1685695352","intimacy_category_update_time":"1720716266","intimacy_category_avatar":"https://file2.douxiangyue.com/image/20230602/1685695342375807.png","intimacy_category_text_color":"#FF89B4","intimacy_category_bg_color":"#FFDDDE","intimacy_category_split_coin":"0"},{"intimacy_category_id":"2","intimacy_category_name":"死党","intimacy_category_price":"3300","intimacy_category_declaration":"既为兄弟，亦是知己","intimacy_category_intimacy_sort":"4","intimacy_category_icon_1":"https://voicefiles.yushangls.top/image/20240711/1720702286582817.png","intimacy_category_icon_2":"https://voicefiles.yushangls.top/image/20240711/1720702295634381.png","intimacy_category_icon_3":"https://voicefiles.yushangls.top/image/20240711/1720702295634381.png","intimacy_category_space_bg":"https://file2.douxiangyue.com/image/20230607/1686131291997572.png","intimacy_category_enter_room_url":"","intimacy_category_seat_url":"","intimacy_category_gender":"all","intimacy_category_num":"5","intimacy_category_status":"0","intimacy_category_create_time":"1685695800","intimacy_category_update_time":"1720702301","intimacy_category_avatar":"https://file2.douxiangyue.com/image/20230602/1685695789511154.png","intimacy_category_text_color":"#3EC6FF","intimacy_category_bg_color":"#EFF9FF","intimacy_category_split_coin":"0"}]}
         */

        private IntimateListBean intimate_list;
        private List<UsersBean> users;

        public IntimateListBean getIntimate_list() {
            return intimate_list;
        }

        public void setIntimate_list(IntimateListBean intimate_list) {
            this.intimate_list = intimate_list;
        }

        public List<UsersBean> getUsers() {
            return users;
        }

        public void setUsers(List<UsersBean> users) {
            this.users = users;
        }

        public static class IntimateListBean implements Parcelable{
            /**
             * days : 1
             * category : [{"intimacy_category_id":"5","intimacy_category_name":"恋人","intimacy_category_price":"18800","intimacy_category_declaration":"遇见你，看万物都怦然心动。","intimacy_category_intimacy_sort":"0","intimacy_category_icon_1":"https://voicefiles.yushangls.top/image/20240711/1720702179225746.png","intimacy_category_icon_2":"https://voicefiles.yushangls.top/image/20240711/1720702230340899.png","intimacy_category_icon_3":"https://voicefiles.yushangls.top/image/20240711/1720702230340899.png","intimacy_category_space_bg":"https://file2.douxiangyue.com/image/20230607/1686131232667491.png","intimacy_category_enter_room_url":"","intimacy_category_seat_url":"","intimacy_category_gender":"all","intimacy_category_num":"1","intimacy_category_status":"0","intimacy_category_create_time":"1681116570","intimacy_category_update_time":"1720716272","intimacy_category_avatar":"https://file2.douxiangyue.com/image/20230410/1681117795766706.png","intimacy_category_text_color":"#FF79D2","intimacy_category_bg_color":"#FFFFFF","intimacy_category_split_coin":"0"},{"intimacy_category_id":"4","intimacy_category_name":"挚友","intimacy_category_price":"9900","intimacy_category_declaration":"友谊如音符，我们共同聆听","intimacy_category_intimacy_sort":"1","intimacy_category_icon_1":"https://voicefiles.yushangls.top/image/20240711/1720702186632067.png","intimacy_category_icon_2":"https://voicefiles.yushangls.top/image/20240711/1720702250316930.png","intimacy_category_icon_3":"https://voicefiles.yushangls.top/image/20240711/1720702250316930.png","intimacy_category_space_bg":"https://file2.douxiangyue.com/image/20230612/1686566314212012.png","intimacy_category_enter_room_url":"","intimacy_category_seat_url":"","intimacy_category_gender":"all","intimacy_category_num":"5","intimacy_category_status":"0","intimacy_category_create_time":"1685607290","intimacy_category_update_time":"1720702258","intimacy_category_avatar":"https://file2.douxiangyue.com/image/20230601/1685607277592188.png","intimacy_category_text_color":"#9575FF","intimacy_category_bg_color":"#F7F5FF","intimacy_category_split_coin":"0"},{"intimacy_category_id":"3","intimacy_category_name":"闺蜜","intimacy_category_price":"6600","intimacy_category_declaration":"这是属于我们的友谊","intimacy_category_intimacy_sort":"2","intimacy_category_icon_1":"https://voicefiles.yushangls.top/image/20240711/1720702193354080.png","intimacy_category_icon_2":"https://voicefiles.yushangls.top/image/20240711/1720702265648319.png","intimacy_category_icon_3":"https://voicefiles.yushangls.top/image/20240711/1720702265648319.png","intimacy_category_space_bg":"https://file2.douxiangyue.com/image/20230607/1686131265323146.png","intimacy_category_enter_room_url":"","intimacy_category_seat_url":"","intimacy_category_gender":"all","intimacy_category_num":"5","intimacy_category_status":"0","intimacy_category_create_time":"1685695352","intimacy_category_update_time":"1720716266","intimacy_category_avatar":"https://file2.douxiangyue.com/image/20230602/1685695342375807.png","intimacy_category_text_color":"#FF89B4","intimacy_category_bg_color":"#FFDDDE","intimacy_category_split_coin":"0"},{"intimacy_category_id":"2","intimacy_category_name":"死党","intimacy_category_price":"3300","intimacy_category_declaration":"既为兄弟，亦是知己","intimacy_category_intimacy_sort":"4","intimacy_category_icon_1":"https://voicefiles.yushangls.top/image/20240711/1720702286582817.png","intimacy_category_icon_2":"https://voicefiles.yushangls.top/image/20240711/1720702295634381.png","intimacy_category_icon_3":"https://voicefiles.yushangls.top/image/20240711/1720702295634381.png","intimacy_category_space_bg":"https://file2.douxiangyue.com/image/20230607/1686131291997572.png","intimacy_category_enter_room_url":"","intimacy_category_seat_url":"","intimacy_category_gender":"all","intimacy_category_num":"5","intimacy_category_status":"0","intimacy_category_create_time":"1685695800","intimacy_category_update_time":"1720702301","intimacy_category_avatar":"https://file2.douxiangyue.com/image/20230602/1685695789511154.png","intimacy_category_text_color":"#3EC6FF","intimacy_category_bg_color":"#EFF9FF","intimacy_category_split_coin":"0"}]
             */

            private String days;
            private List<CategoryBean> category;

            public String getDays() {
                return days;
            }

            public void setDays(String days) {
                this.days = days;
            }

            public List<CategoryBean> getCategory() {
                return category;
            }

            public void setCategory(List<CategoryBean> category) {
                this.category = category;
            }

            public static class CategoryBean implements Parcelable{
                /**
                 * intimacy_category_id : 5
                 * intimacy_category_name : 恋人
                 * intimacy_category_price : 18800
                 * intimacy_category_declaration : 遇见你，看万物都怦然心动。
                 * intimacy_category_intimacy_sort : 0
                 * intimacy_category_icon_1 : https://voicefiles.yushangls.top/image/20240711/1720702179225746.png
                 * intimacy_category_icon_2 : https://voicefiles.yushangls.top/image/20240711/1720702230340899.png
                 * intimacy_category_icon_3 : https://voicefiles.yushangls.top/image/20240711/1720702230340899.png
                 * intimacy_category_space_bg : https://file2.douxiangyue.com/image/20230607/1686131232667491.png
                 * intimacy_category_enter_room_url :
                 * intimacy_category_seat_url :
                 * intimacy_category_gender : all
                 * intimacy_category_num : 1
                 * intimacy_category_status : 0
                 * intimacy_category_create_time : 1681116570
                 * intimacy_category_update_time : 1720716272
                 * intimacy_category_avatar : https://file2.douxiangyue.com/image/20230410/1681117795766706.png
                 * intimacy_category_text_color : #FF79D2
                 * intimacy_category_bg_color : #FFFFFF
                 * intimacy_category_split_coin : 0
                 */

                private String intimacy_category_id;
                private String intimacy_category_name;
                private String intimacy_category_price;
                private String intimacy_category_declaration;
                private String intimacy_category_intimacy_sort;
                private String intimacy_category_icon_1;
                private String intimacy_category_icon_2;
                private String intimacy_category_icon_3;
                private String intimacy_category_space_bg;
                private String intimacy_category_enter_room_url;
                private String intimacy_category_seat_url;
                private String intimacy_category_gender;
                private String intimacy_category_num;
                private String intimacy_category_status;
                private String intimacy_category_create_time;
                private String intimacy_category_update_time;
                private String intimacy_category_avatar;
                private String intimacy_category_text_color;
                private String intimacy_category_bg_color;
                private String intimacy_category_split_coin;

                @Override
                public int describeContents() {
                    return 0;
                }

                @Override
                public void writeToParcel(Parcel dest, int flags) {
                    dest.writeString(this.intimacy_category_id);
                    dest.writeString(this.intimacy_category_name);
                    dest.writeString(this.intimacy_category_price);
                    dest.writeString(this.intimacy_category_declaration);
                    dest.writeString(this.intimacy_category_intimacy_sort);
                    dest.writeString(this.intimacy_category_icon_1);
                    dest.writeString(this.intimacy_category_icon_2);
                    dest.writeString(this.intimacy_category_icon_3);
                    dest.writeString(this.intimacy_category_space_bg);
                    dest.writeString(this.intimacy_category_enter_room_url);
                    dest.writeString(this.intimacy_category_seat_url);
                    dest.writeString(this.intimacy_category_gender);
                    dest.writeString(this.intimacy_category_num);
                    dest.writeString(this.intimacy_category_status);
                    dest.writeString(this.intimacy_category_create_time);
                    dest.writeString(this.intimacy_category_update_time);
                    dest.writeString(this.intimacy_category_avatar);
                    dest.writeString(this.intimacy_category_text_color);
                    dest.writeString(this.intimacy_category_bg_color);
                    dest.writeString(this.intimacy_category_split_coin);
                }

                public CategoryBean() {
                }

                public CategoryBean(String intimacy_category_id) {
                    this.intimacy_category_id = intimacy_category_id;
                }

                protected CategoryBean(Parcel in) {
                    this.intimacy_category_id = in.readString();
                    this.intimacy_category_name = in.readString();
                    this.intimacy_category_price = in.readString();
                    this.intimacy_category_declaration = in.readString();
                    this.intimacy_category_intimacy_sort = in.readString();
                    this.intimacy_category_icon_1 = in.readString();
                    this.intimacy_category_icon_2 = in.readString();
                    this.intimacy_category_icon_3 = in.readString();
                    this.intimacy_category_space_bg = in.readString();
                    this.intimacy_category_enter_room_url = in.readString();
                    this.intimacy_category_seat_url = in.readString();
                    this.intimacy_category_gender = in.readString();
                    this.intimacy_category_num = in.readString();
                    this.intimacy_category_status = in.readString();
                    this.intimacy_category_create_time = in.readString();
                    this.intimacy_category_update_time = in.readString();
                    this.intimacy_category_avatar = in.readString();
                    this.intimacy_category_text_color = in.readString();
                    this.intimacy_category_bg_color = in.readString();
                    this.intimacy_category_split_coin = in.readString();
                }

                public static final Creator<CategoryBean> CREATOR = new Creator<CategoryBean>() {
                    @Override
                    public CategoryBean createFromParcel(Parcel source) {
                        return new CategoryBean(source);
                    }

                    @Override
                    public CategoryBean[] newArray(int size) {
                        return new CategoryBean[size];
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

                public String getIntimacy_category_intimacy_sort() {
                    return intimacy_category_intimacy_sort;
                }

                public void setIntimacy_category_intimacy_sort(String intimacy_category_intimacy_sort) {
                    this.intimacy_category_intimacy_sort = intimacy_category_intimacy_sort;
                }

                public String getIntimacy_category_icon_1() {
                    return intimacy_category_icon_1;
                }

                public void setIntimacy_category_icon_1(String intimacy_category_icon_1) {
                    this.intimacy_category_icon_1 = intimacy_category_icon_1;
                }

                public String getIntimacy_category_icon_2() {
                    return intimacy_category_icon_2;
                }

                public void setIntimacy_category_icon_2(String intimacy_category_icon_2) {
                    this.intimacy_category_icon_2 = intimacy_category_icon_2;
                }

                public String getIntimacy_category_icon_3() {
                    return intimacy_category_icon_3;
                }

                public void setIntimacy_category_icon_3(String intimacy_category_icon_3) {
                    this.intimacy_category_icon_3 = intimacy_category_icon_3;
                }

                public String getIntimacy_category_space_bg() {
                    return intimacy_category_space_bg;
                }

                public void setIntimacy_category_space_bg(String intimacy_category_space_bg) {
                    this.intimacy_category_space_bg = intimacy_category_space_bg;
                }

                public String getIntimacy_category_enter_room_url() {
                    return intimacy_category_enter_room_url;
                }

                public void setIntimacy_category_enter_room_url(String intimacy_category_enter_room_url) {
                    this.intimacy_category_enter_room_url = intimacy_category_enter_room_url;
                }

                public String getIntimacy_category_seat_url() {
                    return intimacy_category_seat_url;
                }

                public void setIntimacy_category_seat_url(String intimacy_category_seat_url) {
                    this.intimacy_category_seat_url = intimacy_category_seat_url;
                }

                public String getIntimacy_category_gender() {
                    return intimacy_category_gender;
                }

                public void setIntimacy_category_gender(String intimacy_category_gender) {
                    this.intimacy_category_gender = intimacy_category_gender;
                }

                public String getIntimacy_category_num() {
                    return intimacy_category_num;
                }

                public void setIntimacy_category_num(String intimacy_category_num) {
                    this.intimacy_category_num = intimacy_category_num;
                }

                public String getIntimacy_category_status() {
                    return intimacy_category_status;
                }

                public void setIntimacy_category_status(String intimacy_category_status) {
                    this.intimacy_category_status = intimacy_category_status;
                }

                public String getIntimacy_category_create_time() {
                    return intimacy_category_create_time;
                }

                public void setIntimacy_category_create_time(String intimacy_category_create_time) {
                    this.intimacy_category_create_time = intimacy_category_create_time;
                }

                public String getIntimacy_category_update_time() {
                    return intimacy_category_update_time;
                }

                public void setIntimacy_category_update_time(String intimacy_category_update_time) {
                    this.intimacy_category_update_time = intimacy_category_update_time;
                }

                public String getIntimacy_category_avatar() {
                    return intimacy_category_avatar;
                }

                public void setIntimacy_category_avatar(String intimacy_category_avatar) {
                    this.intimacy_category_avatar = intimacy_category_avatar;
                }

                public String getIntimacy_category_text_color() {
                    return intimacy_category_text_color;
                }

                public void setIntimacy_category_text_color(String intimacy_category_text_color) {
                    this.intimacy_category_text_color = intimacy_category_text_color;
                }

                public String getIntimacy_category_bg_color() {
                    return intimacy_category_bg_color;
                }

                public void setIntimacy_category_bg_color(String intimacy_category_bg_color) {
                    this.intimacy_category_bg_color = intimacy_category_bg_color;
                }

                public String getIntimacy_category_split_coin() {
                    return intimacy_category_split_coin;
                }

                public void setIntimacy_category_split_coin(String intimacy_category_split_coin) {
                    this.intimacy_category_split_coin = intimacy_category_split_coin;
                }
            }

            @Override
            public int describeContents() {
                return 0;
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(this.days);
                dest.writeList(this.category);
            }

            public IntimateListBean() {
            }

            protected IntimateListBean(Parcel in) {
                this.days = in.readString();
                this.category = new ArrayList<CategoryBean>();
                in.readList(this.category, CategoryBean.class.getClassLoader());
            }

            public static final Creator<IntimateListBean> CREATOR = new Creator<IntimateListBean>() {
                @Override
                public IntimateListBean createFromParcel(Parcel source) {
                    return new IntimateListBean(source);
                }

                @Override
                public IntimateListBean[] newArray(int size) {
                    return new IntimateListBean[size];
                }
            };
        }

        public static class UsersBean implements Parcelable{
            /**
             * user_id : 24
             * avatar : https://voicefiles.yushangls.top/image/20240711/1720633406867380.png
             * nickname : 瑞克2633
             */

            private String user_id;
            private String avatar;
            private String nickname;

            @Override
            public int describeContents() {
                return 0;
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(this.user_id);
                dest.writeString(this.avatar);
                dest.writeString(this.nickname);
            }

            public UsersBean() {
            }

            protected UsersBean(Parcel in) {
                this.user_id = in.readString();
                this.avatar = in.readString();
                this.nickname = in.readString();
            }

            public static final Creator<UsersBean> CREATOR = new Creator<UsersBean>() {
                @Override
                public UsersBean createFromParcel(Parcel source) {
                    return new UsersBean(source);
                }

                @Override
                public UsersBean[] newArray(int size) {
                    return new UsersBean[size];
                }
            };

            public String getUser_id() {
                return user_id;
            }

            public void setUser_id(String user_id) {
                this.user_id = user_id;
            }

            public String getAvatar() {
                return avatar;
            }

            public void setAvatar(String avatar) {
                this.avatar = avatar;
            }

            public String getNickname() {
                return nickname;
            }

            public void setNickname(String nickname) {
                this.nickname = nickname;
            }
        }

        @Override
        public int describeContents() {
            return 0;
        }

        @Override
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeParcelable(this.intimate_list, flags);
            dest.writeList(this.users);
        }

        public DBean() {
        }

        protected DBean(Parcel in) {
            this.intimate_list = in.readParcelable(IntimateListBean.class.getClassLoader());
            this.users = new ArrayList<UsersBean>();
            in.readList(this.users, UsersBean.class.getClassLoader());
        }

        public static final Creator<DBean> CREATOR = new Creator<DBean>() {
            @Override
            public DBean createFromParcel(Parcel source) {
                return new DBean(source);
            }

            @Override
            public DBean[] newArray(int size) {
                return new DBean[size];
            }
        };
    }
};
