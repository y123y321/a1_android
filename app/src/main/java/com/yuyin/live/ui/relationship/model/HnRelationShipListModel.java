package com.yuyin.live.ui.relationship.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

import com.reslibrarytwo.model.BaseResponseModel;

import java.util.List;

public class HnRelationShipListModel extends BaseResponseModel {

    /**
     * d : {"list":[{"user_intimacy_id":"11","user_intimacy_user_id":"443","user_intimacy_to_user_id":"429","user_intimacy_create_time":"0","user_intimacy_category_id":"2","user_intimacy_declaration":"哈哈哈哈哈-兄弟","user_intimacy_intimacy_value":"0","sort":"1","intimacy_category_name":"兄弟","user_nickname":"443","user_avatar":"https://thirdwx.qlogo.cn/mmopen/vi_32/VQbYgY2h5iaCd0ATObJIDBEfibovhm1zGo0T0Uu5U9o8jicLH1vlYWatKd2DOibOuYzNvjoicia9LSttIGoScOKDnLxA/132","build_duration":"1天","user_level":"1","level_exp_start":"0","level_exp_end":"1000","user_exp":"0","upgrade_progress":"0%"},{"user_intimacy_id":"10","user_intimacy_user_id":"446","user_intimacy_to_user_id":"429","user_intimacy_create_time":"0","user_intimacy_category_id":"3","user_intimacy_declaration":"哈哈哈哈哈-闺蜜","user_intimacy_intimacy_value":"0","sort":"2","intimacy_category_name":"闺蜜","user_nickname":"446","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20210716/1626434991679089.png","build_duration":"1天","user_level":"1","level_exp_start":"0","level_exp_end":"1000","user_exp":"0","upgrade_progress":"0%"},{"user_intimacy_id":"13","user_intimacy_user_id":"429","user_intimacy_to_user_id":"413","user_intimacy_create_time":"0","user_intimacy_category_id":"1","user_intimacy_declaration":"哈哈哈哈哈-小跟班","user_intimacy_intimacy_value":"0","sort":"3","intimacy_category_name":"小跟班","user_nickname":"413","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20210716/1626419993681599.png","build_duration":"1天","user_level":"1","level_exp_start":"0","level_exp_end":"1000","user_exp":"0","upgrade_progress":"0%"},{"user_intimacy_id":"12","user_intimacy_user_id":"429","user_intimacy_to_user_id":"403","user_intimacy_create_time":"0","user_intimacy_category_id":"1","user_intimacy_declaration":"哈哈哈哈哈-小跟班","user_intimacy_intimacy_value":"0","sort":"3","intimacy_category_name":"小跟班","user_nickname":"😁","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/08/26/1629969413367.png","build_duration":"1天","user_level":"1","level_exp_start":"0","level_exp_end":"1000","user_exp":"0","upgrade_progress":"0%"},{"user_intimacy_id":"9","user_intimacy_user_id":"401","user_intimacy_to_user_id":"429","user_intimacy_create_time":"0","user_intimacy_category_id":"4","user_intimacy_declaration":"哈哈哈哈哈-挚友","user_intimacy_intimacy_value":"0","sort":"4","intimacy_category_name":"挚友","user_nickname":"四零一","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/28/1619602875152.png","build_duration":"1天","user_level":"1","level_exp_start":"0","level_exp_end":"1000","user_exp":"0","upgrade_progress":"0%"},{"user_intimacy_id":"7","user_intimacy_user_id":"429","user_intimacy_to_user_id":"432","user_intimacy_create_time":"0","user_intimacy_category_id":"5","user_intimacy_declaration":"哈哈哈哈哈-情侣","user_intimacy_intimacy_value":"2000","sort":"5","intimacy_category_name":"情侣","user_nickname":"432浮球阀法发","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/23/1619149741205.png","build_duration":"1天","user_level":"3","level_exp_start":"2000","level_exp_end":"3000","user_exp":"2000","upgrade_progress":"0%"}],"has_relation":"Y"}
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
         * list : [{"user_intimacy_id":"11","user_intimacy_user_id":"443","user_intimacy_to_user_id":"429","user_intimacy_create_time":"0","user_intimacy_category_id":"2","user_intimacy_declaration":"哈哈哈哈哈-兄弟","user_intimacy_intimacy_value":"0","sort":"1","intimacy_category_name":"兄弟","user_nickname":"443","user_avatar":"https://thirdwx.qlogo.cn/mmopen/vi_32/VQbYgY2h5iaCd0ATObJIDBEfibovhm1zGo0T0Uu5U9o8jicLH1vlYWatKd2DOibOuYzNvjoicia9LSttIGoScOKDnLxA/132","build_duration":"1天","user_level":"1","level_exp_start":"0","level_exp_end":"1000","user_exp":"0","upgrade_progress":"0%"},{"user_intimacy_id":"10","user_intimacy_user_id":"446","user_intimacy_to_user_id":"429","user_intimacy_create_time":"0","user_intimacy_category_id":"3","user_intimacy_declaration":"哈哈哈哈哈-闺蜜","user_intimacy_intimacy_value":"0","sort":"2","intimacy_category_name":"闺蜜","user_nickname":"446","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20210716/1626434991679089.png","build_duration":"1天","user_level":"1","level_exp_start":"0","level_exp_end":"1000","user_exp":"0","upgrade_progress":"0%"},{"user_intimacy_id":"13","user_intimacy_user_id":"429","user_intimacy_to_user_id":"413","user_intimacy_create_time":"0","user_intimacy_category_id":"1","user_intimacy_declaration":"哈哈哈哈哈-小跟班","user_intimacy_intimacy_value":"0","sort":"3","intimacy_category_name":"小跟班","user_nickname":"413","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/20210716/1626419993681599.png","build_duration":"1天","user_level":"1","level_exp_start":"0","level_exp_end":"1000","user_exp":"0","upgrade_progress":"0%"},{"user_intimacy_id":"12","user_intimacy_user_id":"429","user_intimacy_to_user_id":"403","user_intimacy_create_time":"0","user_intimacy_category_id":"1","user_intimacy_declaration":"哈哈哈哈哈-小跟班","user_intimacy_intimacy_value":"0","sort":"3","intimacy_category_name":"小跟班","user_nickname":"😁","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/08/26/1629969413367.png","build_duration":"1天","user_level":"1","level_exp_start":"0","level_exp_end":"1000","user_exp":"0","upgrade_progress":"0%"},{"user_intimacy_id":"9","user_intimacy_user_id":"401","user_intimacy_to_user_id":"429","user_intimacy_create_time":"0","user_intimacy_category_id":"4","user_intimacy_declaration":"哈哈哈哈哈-挚友","user_intimacy_intimacy_value":"0","sort":"4","intimacy_category_name":"挚友","user_nickname":"四零一","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/28/1619602875152.png","build_duration":"1天","user_level":"1","level_exp_start":"0","level_exp_end":"1000","user_exp":"0","upgrade_progress":"0%"},{"user_intimacy_id":"7","user_intimacy_user_id":"429","user_intimacy_to_user_id":"432","user_intimacy_create_time":"0","user_intimacy_category_id":"5","user_intimacy_declaration":"哈哈哈哈哈-情侣","user_intimacy_intimacy_value":"2000","sort":"5","intimacy_category_name":"情侣","user_nickname":"432浮球阀法发","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/23/1619149741205.png","build_duration":"1天","user_level":"3","level_exp_start":"2000","level_exp_end":"3000","user_exp":"2000","upgrade_progress":"0%"}]
         * has_relation : Y
         */

        private String has_relation;//Y=已经建立不可再建，N=没有建立可以再建，C=已经发出申请
        private String rule_url;//玩法说明
        private List<ListBean> list;
        private String space_url;

        public String getSpace_url() {
            if(TextUtils.isEmpty(space_url))space_url="-";
            return space_url;
        }

        public void setSpace_url(String space_url) {
            this.space_url = space_url;
        }

        public String getPlay_instructions() {
            if (TextUtils.isEmpty(rule_url)) {
                rule_url = "";
            }
            return rule_url;
        }

        public void setPlay_instructions(String play_instructions) {
            this.rule_url = play_instructions;
        }

        public String getHas_relation() {
            return has_relation;
        }

        public void setHas_relation(String has_relation) {
            this.has_relation = has_relation;
        }

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean implements Parcelable {
            /**
             * user_intimacy_id : 11
             * user_intimacy_user_id : 443
             * user_intimacy_to_user_id : 429
             * user_intimacy_create_time : 0
             * user_intimacy_category_id : 2
             * user_intimacy_declaration : 哈哈哈哈哈-兄弟
             * user_intimacy_intimacy_value : 0
             * sort : 1
             * intimacy_category_name : 兄弟
             * user_nickname : 443
             * user_avatar : https://thirdwx.qlogo.cn/mmopen/vi_32/VQbYgY2h5iaCd0ATObJIDBEfibovhm1zGo0T0Uu5U9o8jicLH1vlYWatKd2DOibOuYzNvjoicia9LSttIGoScOKDnLxA/132
             * build_duration : 1天
             * user_level : 1
             * level_exp_start : 0
             * level_exp_end : 1000
             * user_exp : 0
             * upgrade_progress : 0%
             */

            private String user_intimacy_id;
            private String user_intimacy_user_id;
            private String user_intimacy_to_user_id;

            private String user_intimacy_create_time;
            private String user_intimacy_category_id;
            private String user_intimacy_declaration;
            private String user_intimacy_intimacy_value;
            private String sort;
            private String intimacy_category_name;
            private String user_id;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String build_duration;
            private String build_day_duration;
            private String build_hour_duration;
            private String user_level;
            private String level_exp_start;
            private String level_exp_end;
            private String user_exp;
            private String upgrade_progress;

            private String intimacy_category_avatar;
            private String intimacy_category_text_color;
            private String intimacy_category_bg_color;
            private String intimacy_category_split_coin;

            public ListBean() {
            }

            public ListBean(String user_intimacy_id) {
                this.user_intimacy_id = user_intimacy_id;
            }

            protected ListBean(Parcel in) {
                user_intimacy_id = in.readString();
                user_intimacy_user_id = in.readString();
                user_intimacy_to_user_id = in.readString();
                user_intimacy_create_time = in.readString();
                user_intimacy_category_id = in.readString();
                user_intimacy_declaration = in.readString();
                user_intimacy_intimacy_value = in.readString();
                sort = in.readString();
                intimacy_category_name = in.readString();
                user_id = in.readString();
                user_nickname = in.readString();
                user_colorful_nickname = (HnColorfulNicknameBean) in.readSerializable();
                user_avatar = in.readString();
                build_duration = in.readString();
                build_day_duration = in.readString();
                build_hour_duration = in.readString();
                user_level = in.readString();
                level_exp_start = in.readString();
                level_exp_end = in.readString();
                user_exp = in.readString();
                upgrade_progress = in.readString();
                intimacy_category_avatar = in.readString();
                intimacy_category_text_color = in.readString();
                intimacy_category_bg_color = in.readString();
                intimacy_category_split_coin = in.readString();
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(user_intimacy_id);
                dest.writeString(user_intimacy_user_id);
                dest.writeString(user_intimacy_to_user_id);
                dest.writeString(user_intimacy_create_time);
                dest.writeString(user_intimacy_category_id);
                dest.writeString(user_intimacy_declaration);
                dest.writeString(user_intimacy_intimacy_value);
                dest.writeString(sort);
                dest.writeString(intimacy_category_name);
                dest.writeString(user_id);
                dest.writeString(user_nickname);
                dest.writeSerializable(user_colorful_nickname);
                dest.writeString(user_avatar);
                dest.writeString(build_duration);
                dest.writeString(build_day_duration);
                dest.writeString(build_hour_duration);
                dest.writeString(user_level);
                dest.writeString(level_exp_start);
                dest.writeString(level_exp_end);
                dest.writeString(user_exp);
                dest.writeString(upgrade_progress);
                dest.writeString(intimacy_category_avatar);
                dest.writeString(intimacy_category_text_color);
                dest.writeString(intimacy_category_bg_color);
                dest.writeString(intimacy_category_split_coin);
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

            public String getUser_id() {
                return user_id;
            }

            public void setUser_id(String user_id) {
                this.user_id = user_id;
            }

            public String getUser_intimacy_id() {
                return user_intimacy_id;
            }

            public void setUser_intimacy_id(String user_intimacy_id) {
                this.user_intimacy_id = user_intimacy_id;
            }

            public String getUser_intimacy_user_id() {
                return user_intimacy_user_id;
            }

            public void setUser_intimacy_user_id(String user_intimacy_user_id) {
                this.user_intimacy_user_id = user_intimacy_user_id;
            }

            public String getUser_intimacy_to_user_id() {
                return user_intimacy_to_user_id;
            }

            public void setUser_intimacy_to_user_id(String user_intimacy_to_user_id) {
                this.user_intimacy_to_user_id = user_intimacy_to_user_id;
            }

            public String getUser_intimacy_create_time() {
                return user_intimacy_create_time;
            }

            public void setUser_intimacy_create_time(String user_intimacy_create_time) {
                this.user_intimacy_create_time = user_intimacy_create_time;
            }

            public String getUser_intimacy_category_id() {
                return user_intimacy_category_id;
            }

            public void setUser_intimacy_category_id(String user_intimacy_category_id) {
                this.user_intimacy_category_id = user_intimacy_category_id;
            }

            public String getUser_intimacy_declaration() {
                return user_intimacy_declaration;
            }

            public void setUser_intimacy_declaration(String user_intimacy_declaration) {
                this.user_intimacy_declaration = user_intimacy_declaration;
            }

            public String getUser_intimacy_intimacy_value() {
                return user_intimacy_intimacy_value;
            }

            public void setUser_intimacy_intimacy_value(String user_intimacy_intimacy_value) {
                this.user_intimacy_intimacy_value = user_intimacy_intimacy_value;
            }

            public String getSort() {
                return sort;
            }

            public void setSort(String sort) {
                this.sort = sort;
            }

            public String getIntimacy_category_name() {
                return intimacy_category_name;
            }

            public void setIntimacy_category_name(String intimacy_category_name) {
                this.intimacy_category_name = intimacy_category_name;
            }

            public String getUser_nickname() {
                if (!TextUtils.isEmpty(user_nickname) && user_nickname.length() > 4){
                    user_nickname = user_nickname.substring(0,4) + "...";
                }
                return user_nickname;
            }

            public String getUserNickName() {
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
            public boolean isYongJiu(){
                return "-1".equals(build_hour_duration);
            }

            public String getDayShowText(boolean needG){
                if(isYongJiu()){
                   return needG?"-  永久  -":"永久";
                }
                if(needG){
                    return String.format("- 剩余%1s天%2s时 -",build_day_duration,build_hour_duration);
                }else {
                    return String.format("剩余%1s天%2s时",build_day_duration,build_hour_duration);
                }
            }

            public String getBuild_day_duration() {
                return build_day_duration;
            }

            public void setBuild_day_duration(String build_day_duration) {
                this.build_day_duration = build_day_duration;
            }

            public String getBuild_hour_duration() {
                return build_hour_duration;
            }

            public void setBuild_hour_duration(String build_hour_duration) {
                this.build_hour_duration = build_hour_duration;
            }

            public String getBuild_duration() {
                return build_duration;
            }

            public void setBuild_duration(String build_duration) {
                this.build_duration = build_duration;
            }

            public String getUser_level() {
                return user_level;
            }

            public void setUser_level(String user_level) {
                this.user_level = user_level;
            }

            public String getLevel_exp_start() {
                return level_exp_start;
            }

            public void setLevel_exp_start(String level_exp_start) {
                this.level_exp_start = level_exp_start;
            }

            public String getLevel_exp_end() {
                return level_exp_end;
            }

            public void setLevel_exp_end(String level_exp_end) {
                this.level_exp_end = level_exp_end;
            }

            public String getUser_exp() {
                return user_exp;
            }

            public void setUser_exp(String user_exp) {
                this.user_exp = user_exp;
            }

            public String getUpgrade_progress() {
                return upgrade_progress;
            }

            public void setUpgrade_progress(String upgrade_progress) {
                this.upgrade_progress = upgrade_progress;
            }
        }
    }
}
