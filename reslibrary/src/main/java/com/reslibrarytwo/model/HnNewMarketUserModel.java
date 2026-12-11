package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

import java.util.List;

public class HnNewMarketUserModel extends BaseResponseModel {


    /**
     * d : {"list":[{"user_id":"443","user_nickname":"443","user_avatar":"https://thirdwx.qlogo.cn/mmopen/vi_32/VQbYgY2h5iaCd0ATObJIDBEfibovhm1zGo0T0Uu5U9o8jicLH1vlYWatKd2DOibOuYzNvjoicia9LSttIGoScOKDnLxA/132","user_gender":"female","user_birth":"1997-05-15","user_sound_type":"","user_online_flg":"Y","market_user_desc":"哈哈哈哈哈哈","market_user_voice_url":"","market_user_duration":"0","skill_list":[{"skill_id":"26","skill_name":"虚拟恋人","skill_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20210521/1621568144135078.png","skill_icon_v2":"https://tiantong-1259630769.image.myqcloud.com/image/20210407/1617800736407973.png","skill_icon_v3":"https://tiantong-1259630769.image.myqcloud.com/image/20210407/1617800740144841.png","skill_market_accompany":"连麦","skill_market_unit":"1小时","skill_market_coin":"1"}],"sort":15},{"user_id":"429","user_nickname":"别偷我头像111","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","user_gender":"male","user_birth":"2002-01-1","user_sound_type":"","user_online_flg":"Y","market_user_desc":"哈哈哈哈哈哈","market_user_voice_url":"","market_user_duration":"0","skill_list":[{"skill_id":"26","skill_name":"虚拟恋人","skill_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20210521/1621568144135078.png","skill_icon_v2":"https://tiantong-1259630769.image.myqcloud.com/image/20210407/1617800736407973.png","skill_icon_v3":"https://tiantong-1259630769.image.myqcloud.com/image/20210407/1617800740144841.png","skill_market_accompany":"连麦","skill_market_unit":"1小时","skill_market_coin":"1"}],"sort":16}]}
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        private List<ListBean> list;

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean implements Parcelable {
            /**
             * user_id : 443
             * user_nickname : 443
             * user_avatar : https://thirdwx.qlogo.cn/mmopen/vi_32/VQbYgY2h5iaCd0ATObJIDBEfibovhm1zGo0T0Uu5U9o8jicLH1vlYWatKd2DOibOuYzNvjoicia9LSttIGoScOKDnLxA/132
             * user_gender : female
             * user_birth : 1997-05-15
             * user_sound_type :
             * user_online_flg : Y
             * market_user_desc : 哈哈哈哈哈哈
             * market_user_voice_url :
             * market_user_duration : 0
             * skill_list : [{"skill_id":"26","skill_name":"虚拟恋人","skill_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20210521/1621568144135078.png","skill_icon_v2":"https://tiantong-1259630769.image.myqcloud.com/image/20210407/1617800736407973.png","skill_icon_v3":"https://tiantong-1259630769.image.myqcloud.com/image/20210407/1617800740144841.png","skill_market_accompany":"连麦","skill_market_unit":"1小时","skill_market_coin":"1"}]
             * sort : 15
             */

            private String user_id;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String user_gender;
            private String user_birth;
            private String user_sound_type;
            private String user_online_flg;
            private String market_user_desc;
            private String market_user_voice_url;
            private String market_user_duration;
            private int sort;
            private List<SkillListBean> skill_list;

            protected ListBean(Parcel in) {
                user_id = in.readString();
                user_nickname = in.readString();
                user_colorful_nickname = (HnColorfulNicknameBean) in.readSerializable();
                user_avatar = in.readString();
                user_gender = in.readString();
                user_birth = in.readString();
                user_sound_type = in.readString();
                user_online_flg = in.readString();
                market_user_desc = in.readString();
                market_user_voice_url = in.readString();
                market_user_duration = in.readString();
                sort = in.readInt();
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(user_id);
                dest.writeString(user_nickname);
                dest.writeSerializable(user_colorful_nickname);
                dest.writeString(user_avatar);
                dest.writeString(user_gender);
                dest.writeString(user_birth);
                dest.writeString(user_sound_type);
                dest.writeString(user_online_flg);
                dest.writeString(market_user_desc);
                dest.writeString(market_user_voice_url);
                dest.writeString(market_user_duration);
                dest.writeInt(sort);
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

            public String getUser_id() {
                if (TextUtils.isEmpty(user_id)) {
                    user_id = "";
                }
                return user_id;
            }

            public void setUser_id(String user_id) {
                this.user_id = user_id;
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

            public String getUser_avatar() {
                return user_avatar;
            }

            public void setUser_avatar(String user_avatar) {
                this.user_avatar = user_avatar;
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

            public String getUser_sound_type() {
                return user_sound_type;
            }

            public void setUser_sound_type(String user_sound_type) {
                this.user_sound_type = user_sound_type;
            }

            public String getUser_online_flg() {
                return user_online_flg;
            }

            public void setUser_online_flg(String user_online_flg) {
                this.user_online_flg = user_online_flg;
            }

            public String getMarket_user_desc() {
                return market_user_desc;
            }

            public void setMarket_user_desc(String market_user_desc) {
                this.market_user_desc = market_user_desc;
            }

            public String getMarket_user_voice_url() {
                return market_user_voice_url;
            }

            public void setMarket_user_voice_url(String market_user_voice_url) {
                this.market_user_voice_url = market_user_voice_url;
            }

            public String getMarket_user_duration() {
                return market_user_duration;
            }

            public void setMarket_user_duration(String market_user_duration) {
                this.market_user_duration = market_user_duration;
            }

            public int getSort() {
                return sort;
            }

            public void setSort(int sort) {
                this.sort = sort;
            }

            public List<SkillListBean> getSkill_list() {
                return skill_list;
            }

            public void setSkill_list(List<SkillListBean> skill_list) {
                this.skill_list = skill_list;
            }

            public static class SkillListBean {
                /**
                 * skill_id : 26
                 * skill_name : 虚拟恋人
                 * skill_icon : https://tiantong-1259630769.image.myqcloud.com/image/20210521/1621568144135078.png
                 * skill_icon_v2 : https://tiantong-1259630769.image.myqcloud.com/image/20210407/1617800736407973.png
                 * skill_icon_v3 : https://tiantong-1259630769.image.myqcloud.com/image/20210407/1617800740144841.png
                 * skill_market_accompany : 连麦
                 * skill_market_unit : 1小时
                 * skill_market_coin : 1
                 */

                private String skill_id;
                private String skill_name;
                private String skill_icon;
                private String skill_icon_v2;
                private String skill_icon_v3;
                private String skill_market_accompany;
                private String skill_market_unit;
                private String skill_market_coin;
                private String technician_id;

                public String getSkill_id() {
                    if (TextUtils.isEmpty(skill_id)) {
                        skill_id = "";
                    }
                    return skill_id;
                }

                public String getTechnician_id() {
                    return technician_id;
                }

                public void setTechnician_id(String technician_id) {
                    this.technician_id = technician_id;
                }

                public void setSkill_id(String skill_id) {
                    this.skill_id = skill_id;
                }

                public String getSkill_name() {
                    return skill_name;
                }

                public void setSkill_name(String skill_name) {
                    this.skill_name = skill_name;
                }

                public String getSkill_icon() {
                    return skill_icon;
                }

                public void setSkill_icon(String skill_icon) {
                    this.skill_icon = skill_icon;
                }

                public String getSkill_icon_v2() {
                    return skill_icon_v2;
                }

                public void setSkill_icon_v2(String skill_icon_v2) {
                    this.skill_icon_v2 = skill_icon_v2;
                }

                public String getSkill_icon_v3() {
                    return skill_icon_v3;
                }

                public void setSkill_icon_v3(String skill_icon_v3) {
                    this.skill_icon_v3 = skill_icon_v3;
                }

                public String getSkill_market_accompany() {
                    return skill_market_accompany;
                }

                public void setSkill_market_accompany(String skill_market_accompany) {
                    this.skill_market_accompany = skill_market_accompany;
                }

                public String getSkill_market_unit() {
                    return skill_market_unit;
                }

                public void setSkill_market_unit(String skill_market_unit) {
                    this.skill_market_unit = skill_market_unit;
                }

                public String getSkill_market_coin() {
                    return skill_market_coin;
                }

                public void setSkill_market_coin(String skill_market_coin) {
                    this.skill_market_coin = skill_market_coin;
                }
            }
        }
    }
}
