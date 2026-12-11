package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

import java.util.List;

public class HnWallModel extends BaseResponseModel {


    /**
     * d : {"rule_href":"https://cn.bing.com/","list":[{"love_wall_id":"1","user_id":"63","user_number":"111111","user_avatar":"http://thirdwx.qlogo.cn/mmopen/vi_32/XN5JWV1ScFoSgrVLRTicVFaM233UtlRNtSRMsfER9S6RUO3x5I3N2QpbjJqUQGfribp14qpjxEyMoTxkMrjqPovQ/132","user_nickname":"hhhhh","user_rich_level":"54","user_charm_level":"56","get_user_id":"255","get_user_number":"66769836","get_user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex2.png","get_user_nickname":"南宁的赫连","get_user_rich_level":"65","get_user_charm_level":"57","love_wall_gift_name":"十里桃花","love_wall_gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20191024/1571884472151182.jpg","love_wall_gift_number":"1","love_wall_total_coin":"1","love_wall_expire_time":"1590181463","love_wall_comment_number":"1","love_wall_like_number":"0","love_wall_create_time":"1590139384","love_wall_content":"每天都要开心呀","user_nobility_source":"https://tiantong-1259630769.image.myqcloud.com/image/20200514/1589448844501888.png","user_frame_source":"https://tiantong-1259630769.image.myqcloud.com/file/20200520/1589942845391940.png","get_user_nobility_source":"https://tiantong-1259630769.image.myqcloud.com/image/20200520/1589961396669410.png","get_user_frame_source":"https://tiantong-1259630769.image.myqcloud.com/file/20200520/1589942813643537.png"}]}
     * r : 20.52903175354ms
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
         * rule_href : https://cn.bing.com/
         * list : [{"love_wall_id":"1","user_id":"63","user_number":"111111","user_avatar":"http://thirdwx.qlogo.cn/mmopen/vi_32/XN5JWV1ScFoSgrVLRTicVFaM233UtlRNtSRMsfER9S6RUO3x5I3N2QpbjJqUQGfribp14qpjxEyMoTxkMrjqPovQ/132","user_nickname":"hhhhh","user_rich_level":"54","user_charm_level":"56","get_user_id":"255","get_user_number":"66769836","get_user_avatar":"https://tiantong-1259630769.image.myqcloud.com/static/sex2.png","get_user_nickname":"南宁的赫连","get_user_rich_level":"65","get_user_charm_level":"57","love_wall_gift_name":"十里桃花","love_wall_gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20191024/1571884472151182.jpg","love_wall_gift_number":"1","love_wall_total_coin":"1","love_wall_expire_time":"1590181463","love_wall_comment_number":"1","love_wall_like_number":"0","love_wall_create_time":"1590139384","love_wall_content":"每天都要开心呀","user_nobility_source":"https://tiantong-1259630769.image.myqcloud.com/image/20200514/1589448844501888.png","user_frame_source":"https://tiantong-1259630769.image.myqcloud.com/file/20200520/1589942845391940.png","get_user_nobility_source":"https://tiantong-1259630769.image.myqcloud.com/image/20200520/1589961396669410.png","get_user_frame_source":"https://tiantong-1259630769.image.myqcloud.com/file/20200520/1589942813643537.png"}]
         */

        private String rule_href;
        private List<ListBean> list;

        public String getRule_href() {
            return rule_href;
        }

        public void setRule_href(String rule_href) {
            this.rule_href = rule_href;
        }

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean implements Parcelable {
            /**
             * love_wall_id : 1
             * user_id : 63
             * user_number : 111111
             * user_avatar : http://thirdwx.qlogo.cn/mmopen/vi_32/XN5JWV1ScFoSgrVLRTicVFaM233UtlRNtSRMsfER9S6RUO3x5I3N2QpbjJqUQGfribp14qpjxEyMoTxkMrjqPovQ/132
             * user_nickname : hhhhh
             * user_rich_level : 54
             * user_charm_level : 56
             * get_user_id : 255
             * get_user_number : 66769836
             * get_user_avatar : https://tiantong-1259630769.image.myqcloud.com/static/sex2.png
             * get_user_nickname : 南宁的赫连
             * get_user_rich_level : 65
             * get_user_charm_level : 57
             * love_wall_gift_name : 十里桃花
             * love_wall_gift_logo : https://tiantong-1259630769.image.myqcloud.com/image/20191024/1571884472151182.jpg
             * love_wall_gift_number : 1
             * love_wall_total_coin : 1
             * love_wall_expire_time : 1590181463
             * love_wall_comment_number : 1
             * love_wall_like_number : 0
             * love_wall_create_time : 1590139384
             * love_wall_content : 每天都要开心呀
             * user_nobility_source : https://tiantong-1259630769.image.myqcloud.com/image/20200514/1589448844501888.png
             * user_frame_source : https://tiantong-1259630769.image.myqcloud.com/file/20200520/1589942845391940.png
             * get_user_nobility_source : https://tiantong-1259630769.image.myqcloud.com/image/20200520/1589961396669410.png
             * get_user_frame_source : https://tiantong-1259630769.image.myqcloud.com/file/20200520/1589942813643537.png
             */

            private String love_wall_id;
            private String user_id;
            private String user_number;
            private String user_avatar;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_rich_level;
            private String user_charm_level;
            private String get_user_id;
            private String get_user_number;
            private String get_user_avatar;
            private String get_user_nickname;
            private String get_user_rich_level;
            private String get_user_charm_level;
            private String love_wall_gift_name;
            private String love_wall_gift_logo;
            private String love_wall_gift_number;
            private String love_wall_total_coin;
            private String love_wall_expire_time;
            private String love_wall_surplus_time;
            private String love_wall_comment_number;
            private String love_wall_like_number;
            private String love_wall_create_time;
            private String love_wall_content;
            private String user_nobility_source;
            private String user_frame_source;
            private String get_user_nobility_source;
            private String get_user_frame_source;
            private String my_like_flg;

            public String getLove_wall_surplus_time() {
                return love_wall_surplus_time;
            }

            public void setLove_wall_surplus_time(String love_wall_surplus_time) {
                this.love_wall_surplus_time = love_wall_surplus_time;
            }

            public String getMy_like_flg() {
                return my_like_flg;
            }

            public void setMy_like_flg(String my_like_flg) {
                this.my_like_flg = my_like_flg;
            }

            public String getLove_wall_id() {
                return love_wall_id;
            }

            public void setLove_wall_id(String love_wall_id) {
                this.love_wall_id = love_wall_id;
            }

            public String getUser_id() {
                return user_id;
            }

            public void setUser_id(String user_id) {
                this.user_id = user_id;
            }

            public String getUser_number() {
                return user_number;
            }

            public void setUser_number(String user_number) {
                this.user_number = user_number;
            }

            public String getUser_avatar() {
                return user_avatar;
            }

            public void setUser_avatar(String user_avatar) {
                this.user_avatar = user_avatar;
            }

            public String getUser_nickname() {
                if (!TextUtils.isEmpty(user_nickname) && user_nickname.length() > 4) {
                    user_nickname = user_nickname.substring(0, 4) + "...";
                }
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

            public String getGet_user_id() {
                return get_user_id;
            }

            public void setGet_user_id(String get_user_id) {
                this.get_user_id = get_user_id;
            }

            public String getGet_user_number() {
                return get_user_number;
            }

            public void setGet_user_number(String get_user_number) {
                this.get_user_number = get_user_number;
            }

            public String getGet_user_avatar() {
                return get_user_avatar;
            }

            public void setGet_user_avatar(String get_user_avatar) {
                this.get_user_avatar = get_user_avatar;
            }

            public String getGet_user_nickname() {
                if (!TextUtils.isEmpty(get_user_nickname) && get_user_nickname.length() > 4) {
                    get_user_nickname = get_user_nickname.substring(0, 4) + "...";
                }
                return get_user_nickname;
            }

            public void setGet_user_nickname(String get_user_nickname) {
                this.get_user_nickname = get_user_nickname;
            }

            public String getGet_user_rich_level() {
                return get_user_rich_level;
            }

            public void setGet_user_rich_level(String get_user_rich_level) {
                this.get_user_rich_level = get_user_rich_level;
            }

            public String getGet_user_charm_level() {
                return get_user_charm_level;
            }

            public void setGet_user_charm_level(String get_user_charm_level) {
                this.get_user_charm_level = get_user_charm_level;
            }

            public String getLove_wall_gift_name() {
                return love_wall_gift_name;
            }

            public void setLove_wall_gift_name(String love_wall_gift_name) {
                this.love_wall_gift_name = love_wall_gift_name;
            }

            public String getLove_wall_gift_logo() {
                return love_wall_gift_logo;
            }

            public void setLove_wall_gift_logo(String love_wall_gift_logo) {
                this.love_wall_gift_logo = love_wall_gift_logo;
            }

            public String getLove_wall_gift_number() {
                return love_wall_gift_number;
            }

            public void setLove_wall_gift_number(String love_wall_gift_number) {
                this.love_wall_gift_number = love_wall_gift_number;
            }

            public String getLove_wall_total_coin() {
                return love_wall_total_coin;
            }

            public void setLove_wall_total_coin(String love_wall_total_coin) {
                this.love_wall_total_coin = love_wall_total_coin;
            }

            public String getLove_wall_expire_time() {
                return love_wall_expire_time;
            }

            public void setLove_wall_expire_time(String love_wall_expire_time) {
                this.love_wall_expire_time = love_wall_expire_time;
            }

            public String getLove_wall_comment_number() {
                return love_wall_comment_number;
            }

            public void setLove_wall_comment_number(String love_wall_comment_number) {
                this.love_wall_comment_number = love_wall_comment_number;
            }

            public String getLove_wall_like_number() {
                return love_wall_like_number;
            }

            public void setLove_wall_like_number(String love_wall_like_number) {
                this.love_wall_like_number = love_wall_like_number;
            }

            public String getLove_wall_create_time() {
                return love_wall_create_time;
            }

            public void setLove_wall_create_time(String love_wall_create_time) {
                this.love_wall_create_time = love_wall_create_time;
            }

            public String getLove_wall_content() {
                return love_wall_content;
            }

            public void setLove_wall_content(String love_wall_content) {
                this.love_wall_content = love_wall_content;
            }

            public String getUser_nobility_source() {
                return user_nobility_source;
            }

            public void setUser_nobility_source(String user_nobility_source) {
                this.user_nobility_source = user_nobility_source;
            }

            public String getUser_frame_source() {
                return user_frame_source;
            }

            public void setUser_frame_source(String user_frame_source) {
                this.user_frame_source = user_frame_source;
            }

            public String getGet_user_nobility_source() {
                return get_user_nobility_source;
            }

            public void setGet_user_nobility_source(String get_user_nobility_source) {
                this.get_user_nobility_source = get_user_nobility_source;
            }

            public String getGet_user_frame_source() {
                return get_user_frame_source;
            }

            public void setGet_user_frame_source(String get_user_frame_source) {
                this.get_user_frame_source = get_user_frame_source;
            }

            @Override
            public int describeContents() {
                return 0;
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(this.love_wall_id);
                dest.writeString(this.user_id);
                dest.writeString(this.user_number);
                dest.writeString(this.user_avatar);
                dest.writeString(this.user_nickname);
                dest.writeSerializable(user_colorful_nickname);
                dest.writeString(this.user_rich_level);
                dest.writeString(this.user_charm_level);
                dest.writeString(this.get_user_id);
                dest.writeString(this.get_user_number);
                dest.writeString(this.get_user_avatar);
                dest.writeString(this.get_user_nickname);
                dest.writeString(this.get_user_rich_level);
                dest.writeString(this.get_user_charm_level);
                dest.writeString(this.love_wall_gift_name);
                dest.writeString(this.love_wall_gift_logo);
                dest.writeString(this.love_wall_gift_number);
                dest.writeString(this.love_wall_total_coin);
                dest.writeString(this.love_wall_expire_time);
                dest.writeString(this.love_wall_comment_number);
                dest.writeString(this.love_wall_like_number);
                dest.writeString(this.love_wall_create_time);
                dest.writeString(this.love_wall_content);
                dest.writeString(this.user_nobility_source);
                dest.writeString(this.user_frame_source);
                dest.writeString(this.get_user_nobility_source);
                dest.writeString(this.get_user_frame_source);
                dest.writeString(this.my_like_flg);
            }

            public ListBean() {
            }

            protected ListBean(Parcel in) {
                this.love_wall_id = in.readString();
                this.user_id = in.readString();
                this.user_number = in.readString();
                this.user_avatar = in.readString();
                this.user_nickname = in.readString();
                user_colorful_nickname = (HnColorfulNicknameBean) in.readSerializable();
                this.user_rich_level = in.readString();
                this.user_charm_level = in.readString();
                this.get_user_id = in.readString();
                this.get_user_number = in.readString();
                this.get_user_avatar = in.readString();
                this.get_user_nickname = in.readString();
                this.get_user_rich_level = in.readString();
                this.get_user_charm_level = in.readString();
                this.love_wall_gift_name = in.readString();
                this.love_wall_gift_logo = in.readString();
                this.love_wall_gift_number = in.readString();
                this.love_wall_total_coin = in.readString();
                this.love_wall_expire_time = in.readString();
                this.love_wall_comment_number = in.readString();
                this.love_wall_like_number = in.readString();
                this.love_wall_create_time = in.readString();
                this.love_wall_content = in.readString();
                this.user_nobility_source = in.readString();
                this.user_frame_source = in.readString();
                this.get_user_nobility_source = in.readString();
                this.get_user_frame_source = in.readString();
                this.my_like_flg = in.readString();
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
