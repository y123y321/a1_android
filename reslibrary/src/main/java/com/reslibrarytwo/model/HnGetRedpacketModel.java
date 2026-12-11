package com.reslibrarytwo.model;

import java.io.Serializable;

/**
 */

public class HnGetRedpacketModel extends BaseResponseModel {


    /**
     * d : {"title":"恭喜获得大礼！！","icon":"https://tiantong-1259630769.image.myqcloud.com/image/20191225/1577244414126792.jpg","name":"【座驾】熊猫呆呆（7天）","category":"mount"}
     * r : 19.787788391113ms
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }



    public static class DBean implements Serializable{
        /**
         * title : 恭喜获得大礼！！
         * icon : https://tiantong-1259630769.image.myqcloud.com/image/20191225/1577244414126792.jpg
         * name : 【座驾】熊猫呆呆（7天）
         * category : mount
         */

        private String title;
        private String icon;
        private String name;
        private String category;

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getIcon() {
            return icon;
        }

        public void setIcon(String icon) {
            this.icon = icon;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getCategory() {
            return category;
        }

        public void setCategory(String category) {
            this.category = category;
        }
    }
}
