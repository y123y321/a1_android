package com.reslibrarytwo.model;

import android.text.TextUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 */

public class HnProfileSelectModel extends BaseResponseModel{

    /**
     * d : {"name":"职业","select":"主播,导游,秘书,化妆师,护士,空姐,模特,公关,职业经理人,白领,自由职业"}
     * t : 1534926331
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
         * name : 职业
         * select : 主播,导游,秘书,化妆师,护士,空姐,模特,公关,职业经理人,白领,自由职业
         */

        private String name;
        private String select;
        private String user_sound_type;//用户可选音色
        private String release_order_tag;//可选的派单标签

        public List<String> getOrderTag(){
            if (TextUtils.isEmpty(release_order_tag)){
                return new ArrayList<>();
            }
            return Arrays.asList(release_order_tag.split(","));
        }

        public String getRelease_order_tag() {
            return release_order_tag;
        }

        public void setRelease_order_tag(String release_order_tag) {
            this.release_order_tag = release_order_tag;
        }

        public List<String> getSoundTypeList(){
            if (TextUtils.isEmpty(user_sound_type)){
                return new ArrayList<>();
            }
            return Arrays.asList(user_sound_type.split(","));
        }

        public String getUser_sound_type() {
            return user_sound_type;
        }

        public void setUser_sound_type(String user_sound_type) {
            this.user_sound_type = user_sound_type;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getSelect() {
            return select;
        }

        public void setSelect(String select) {
            this.select = select;
        }
    }
}
