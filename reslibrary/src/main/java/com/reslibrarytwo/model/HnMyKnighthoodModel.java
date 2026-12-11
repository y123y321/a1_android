package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.os.Parcel;
import android.os.Parcelable;

import java.util.ArrayList;
import java.util.List;

public class HnMyKnighthoodModel extends BaseResponseModel {

    /**
     * d : {"list":[{"nobility_name":"普通","nobility_level":"1","level_exp":0,"nobility_show_img":"https://tiantong-1259630769.image.myqcloud.com/image/20200506/1588755234241553.png","rule":[{"nobility_rule_id":"1","nobility_rule_name":"爵位勋章","nobility_rule_subtitle":"","show_img":"https://tiantong-1259630769.image.myqcloud.com/image/20200507/1588821502460141.png"}],"title_show_status":"normal","top_word":"恭喜，您已获得目前最高荣耀！","invalid_word":"您的爵位特权已失效，消费任意金额激活","top_subtitle":"(敬请期待更多特权)","title_prefix":"距离升级至男爵还需","title_rich_exp":"848363财富值"}],"user_rich_exp":1140341,"user_avatar":"http://thirdwx.qlogo.cn/mmopen/vi_32/XN5JWV1ScFoSgrVLRTicVFaM233UtlRNtSRMsfER9S6RUO3x5I3N2QpbjJqUQGfribp14qpjxEyMoTxkMrjqPovQ/132","user_nickname":"hhhhh","rule_href":"http://www.baidu.com"}
     * r : 36.471843719482ms
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean implements Parcelable {
        /**
         * list : [{"nobility_name":"普通","nobility_level":"1","level_exp":0,"nobility_show_img":"https://tiantong-1259630769.image.myqcloud.com/image/20200506/1588755234241553.png","rule":[{"nobility_rule_id":"1","nobility_rule_name":"爵位勋章","nobility_rule_subtitle":"","show_img":"https://tiantong-1259630769.image.myqcloud.com/image/20200507/1588821502460141.png"}],"title_show_status":"normal","top_word":"恭喜，您已获得目前最高荣耀！","invalid_word":"您的爵位特权已失效，消费任意金额激活","top_subtitle":"(敬请期待更多特权)","title_prefix":"距离升级至男爵还需","title_rich_exp":"848363财富值"}]
         * user_rich_exp : 1140341
         * user_avatar : http://thirdwx.qlogo.cn/mmopen/vi_32/XN5JWV1ScFoSgrVLRTicVFaM233UtlRNtSRMsfER9S6RUO3x5I3N2QpbjJqUQGfribp14qpjxEyMoTxkMrjqPovQ/132
         * user_nickname : hhhhh
         * rule_href : http://www.baidu.com
         */

        private String user_rich_exp;
        private String user_avatar;
        private String user_nickname;
        private HnColorfulNicknameBean user_colorful_nickname;
        private String rule_href;
        private String current_level_exp;
        private String current_nobility_level;
        private String current_nobility_name;

        private List<ListBean> list;

        public String getCurrent_level_exp() {
            return current_level_exp;
        }

        public void setCurrent_level_exp(String current_level_exp) {
            this.current_level_exp = current_level_exp;
        }

        public String getCurrent_nobility_level() {
            return current_nobility_level;
        }

        public void setCurrent_nobility_level(String current_nobility_level) {
            this.current_nobility_level = current_nobility_level;
        }

        public String getCurrent_nobility_name() {
            return current_nobility_name;
        }

        public void setCurrent_nobility_name(String current_nobility_name) {
            this.current_nobility_name = current_nobility_name;
        }

        public String getUser_rich_exp() {
            return user_rich_exp;
        }

        public void setUser_rich_exp(String user_rich_exp) {
            this.user_rich_exp = user_rich_exp;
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

        public static class ListBean implements Parcelable{
            /**
             * nobility_name : 普通
             * nobility_level : 1
             * level_exp : 0
             * nobility_show_img : https://tiantong-1259630769.image.myqcloud.com/image/20200506/1588755234241553.png
             * rule : [{"nobility_rule_id":"1","nobility_rule_name":"爵位勋章","nobility_rule_subtitle":"","show_img":"https://tiantong-1259630769.image.myqcloud.com/image/20200507/1588821502460141.png"}]
             * title_show_status : normal
             * top_word : 恭喜，您已获得目前最高荣耀！
             * invalid_word : 您的爵位特权已失效，消费任意金额激活
             * top_subtitle : (敬请期待更多特权)
             * title_prefix : 距离升级至男爵还需
             * title_rich_exp : 848363财富值
             */

            private String nobility_name;
            private String nobility_level;
            private String level_exp;
            private String nobility_show_img;
            private String nobility_svga;
            private String title_show_status;
            private String top_word;
            private String invalid_word;
            private String top_subtitle;
            private String title_prefix;
            private String title_rich_exp;
            private int activity_rule_number;
            private int all_rule_number;
            private List<RuleBean> rule;

            private String  progress_left_level_exp;
            private String  progress_left_nobility_name;
            private String  progress_right_level_exp;
            private String  progress_right_nobility_name;

            public String getNobility_svga() {
                return nobility_svga;
            }

            public void setNobility_svga(String nobility_svga) {
                this.nobility_svga = nobility_svga;
            }

            public String getProgress_left_level_exp() {
                return progress_left_level_exp;
            }

            public void setProgress_left_level_exp(String progress_left_level_exp) {
                this.progress_left_level_exp = progress_left_level_exp;
            }

            public String getProgress_left_nobility_name() {
                return progress_left_nobility_name;
            }

            public void setProgress_left_nobility_name(String progress_left_nobility_name) {
                this.progress_left_nobility_name = progress_left_nobility_name;
            }

            public String getProgress_right_level_exp() {
                return progress_right_level_exp;
            }

            public void setProgress_right_level_exp(String progress_right_level_exp) {
                this.progress_right_level_exp = progress_right_level_exp;
            }

            public String getProgress_right_nobility_name() {
                return progress_right_nobility_name;
            }

            public void setProgress_right_nobility_name(String progress_right_nobility_name) {
                this.progress_right_nobility_name = progress_right_nobility_name;
            }

            public int getActivity_rule_number() {
                return activity_rule_number;
            }

            public void setActivity_rule_number(int activity_rule_number) {
                this.activity_rule_number = activity_rule_number;
            }

            public int getAll_rule_number() {
                return all_rule_number;
            }

            public void setAll_rule_number(int all_rule_number) {
                this.all_rule_number = all_rule_number;
            }

            public String getNobility_name() {
                return nobility_name;
            }

            public void setNobility_name(String nobility_name) {
                this.nobility_name = nobility_name;
            }

            public String getNobility_level() {
                return nobility_level;
            }

            public void setNobility_level(String nobility_level) {
                this.nobility_level = nobility_level;
            }

            public String getLevel_exp() {
                return level_exp;
            }

            public void setLevel_exp(String level_exp) {
                this.level_exp = level_exp;
            }

            public String getNobility_show_img() {
                return nobility_show_img;
            }

            public void setNobility_show_img(String nobility_show_img) {
                this.nobility_show_img = nobility_show_img;
            }

            public String getTitle_show_status() {
                return title_show_status;
            }

            public void setTitle_show_status(String title_show_status) {
                this.title_show_status = title_show_status;
            }

            public String getTop_word() {
                return top_word;
            }

            public void setTop_word(String top_word) {
                this.top_word = top_word;
            }

            public String getInvalid_word() {
                return invalid_word;
            }

            public void setInvalid_word(String invalid_word) {
                this.invalid_word = invalid_word;
            }

            public String getTop_subtitle() {
                return top_subtitle;
            }

            public void setTop_subtitle(String top_subtitle) {
                this.top_subtitle = top_subtitle;
            }

            public String getTitle_prefix() {
                return title_prefix;
            }

            public void setTitle_prefix(String title_prefix) {
                this.title_prefix = title_prefix;
            }

            public String getTitle_rich_exp() {
                return title_rich_exp;
            }

            public void setTitle_rich_exp(String title_rich_exp) {
                this.title_rich_exp = title_rich_exp;
            }

            public List<RuleBean> getRule() {
                return rule;
            }

            public void setRule(List<RuleBean> rule) {
                this.rule = rule;
            }

            public static class RuleBean implements Parcelable{
                /**
                 * nobility_rule_id : 1
                 * nobility_rule_name : 爵位勋章
                 * nobility_rule_subtitle :
                 * show_img : https://tiantong-1259630769.image.myqcloud.com/image/20200507/1588821502460141.png
                 */

                private String nobility_rule_id;
                private String nobility_rule_name;
                private String nobility_rule_subtitle;
                private String show_img;

                public String getNobility_rule_id() {
                    return nobility_rule_id;
                }

                public void setNobility_rule_id(String nobility_rule_id) {
                    this.nobility_rule_id = nobility_rule_id;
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

                public String getShow_img() {
                    return show_img;
                }

                public void setShow_img(String show_img) {
                    this.show_img = show_img;
                }

                @Override
                public int describeContents() {
                    return 0;
                }

                @Override
                public void writeToParcel(Parcel dest, int flags) {
                    dest.writeString(this.nobility_rule_id);
                    dest.writeString(this.nobility_rule_name);
                    dest.writeString(this.nobility_rule_subtitle);
                    dest.writeString(this.show_img);
                }

                public RuleBean() {
                }

                protected RuleBean(Parcel in) {
                    this.nobility_rule_id = in.readString();
                    this.nobility_rule_name = in.readString();
                    this.nobility_rule_subtitle = in.readString();
                    this.show_img = in.readString();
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

            public ListBean() {
            }

            @Override
            public int describeContents() {
                return 0;
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(this.nobility_name);
                dest.writeString(this.nobility_level);
                dest.writeString(this.level_exp);
                dest.writeString(this.nobility_show_img);
                dest.writeString(this.title_show_status);
                dest.writeString(this.top_word);
                dest.writeString(this.invalid_word);
                dest.writeString(this.top_subtitle);
                dest.writeString(this.title_prefix);
                dest.writeString(this.title_rich_exp);
                dest.writeInt(this.activity_rule_number);
                dest.writeInt(this.all_rule_number);
                dest.writeTypedList(this.rule);
                dest.writeString(this.progress_left_level_exp);
                dest.writeString(this.progress_left_nobility_name);
                dest.writeString(this.progress_right_level_exp);
                dest.writeString(this.progress_right_nobility_name);
            }

            protected ListBean(Parcel in) {
                this.nobility_name = in.readString();
                this.nobility_level = in.readString();
                this.level_exp = in.readString();
                this.nobility_show_img = in.readString();
                this.title_show_status = in.readString();
                this.top_word = in.readString();
                this.invalid_word = in.readString();
                this.top_subtitle = in.readString();
                this.title_prefix = in.readString();
                this.title_rich_exp = in.readString();
                this.activity_rule_number = in.readInt();
                this.all_rule_number = in.readInt();
                this.rule = in.createTypedArrayList(RuleBean.CREATOR);
                this.progress_left_level_exp = in.readString();
                this.progress_left_nobility_name = in.readString();
                this.progress_right_level_exp = in.readString();
                this.progress_right_nobility_name = in.readString();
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

        @Override
        public int describeContents() {
            return 0;
        }

        @Override
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.user_rich_exp);
            dest.writeString(this.user_avatar);
            dest.writeString(this.user_nickname);
            dest.writeSerializable(user_colorful_nickname);
            dest.writeString(this.rule_href);
            dest.writeString(this.current_level_exp);
            dest.writeString(this.current_nobility_level);
            dest.writeString(this.current_nobility_name);
            dest.writeTypedList(this.list);
        }

        public DBean() {
        }

        protected DBean(Parcel in) {
            this.user_rich_exp = in.readString();
            this.user_avatar = in.readString();
            this.user_nickname = in.readString();
            user_colorful_nickname = (HnColorfulNicknameBean) in.readSerializable();
            this.rule_href = in.readString();
            this.current_level_exp = in.readString();
            this.current_nobility_level = in.readString();
            this.current_nobility_name = in.readString();
            this.list = in.createTypedArrayList(ListBean.CREATOR);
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
}
