package com.reslibrarytwo.model;

import java.util.List;

public class RelationDetailModel extends BaseResponseModel {
    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        private Category intimacy_category;
        private List<Level> intimacy_category_levels;

        public Category getIntimacy_category() {
            return intimacy_category;
        }

        public void setIntimacy_category(Category intimacy_category) {
            this.intimacy_category = intimacy_category;
        }

        public List<Level> getIntimacy_category_levels() {
            return intimacy_category_levels;
        }

        public void setIntimacy_category_levels(List<Level> intimacy_category_levels) {
            this.intimacy_category_levels = intimacy_category_levels;
        }
    }

    public static class Category {
        private String intimacy_category_id;
        private String intimacy_category_name;
        private String intimacy_category_icon_1;
        private String intimacy_category_declaration;
        private String intimacy_category_caption;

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

        public String getIntimacy_category_icon_1() {
            return intimacy_category_icon_1;
        }

        public void setIntimacy_category_icon_1(String intimacy_category_icon_1) {
            this.intimacy_category_icon_1 = intimacy_category_icon_1;
        }

        public String getIntimacy_category_declaration() {
            return intimacy_category_declaration;
        }

        public void setIntimacy_category_declaration(String intimacy_category_declaration) {
            this.intimacy_category_declaration = intimacy_category_declaration;
        }

        public String getIntimacy_category_caption() {
            return intimacy_category_caption;
        }

        public void setIntimacy_category_caption(String intimacy_category_caption) {
            this.intimacy_category_caption = intimacy_category_caption;
        }
    }

    public static class Level {
        private String intimacy_category_id;
        private String level;
        private String title;
        private String intimacy;
        private String icon;
        private List<Effect> ornaments;

        public String getIntimacy_category_id() {
            return intimacy_category_id;
        }

        public void setIntimacy_category_id(String intimacy_category_id) {
            this.intimacy_category_id = intimacy_category_id;
        }

        public String getLevel() {
            return level;
        }

        public void setLevel(String level) {
            this.level = level;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getIntimacy() {
            return intimacy;
        }

        public void setIntimacy(String intimacy) {
            this.intimacy = intimacy;
        }

        public String getIcon() {
            return icon;
        }

        public void setIcon(String icon) {
            this.icon = icon;
        }

        public List<Effect> getOrnaments() {
            return ornaments;
        }

        public void setOrnaments(List<Effect> ornaments) {
            this.ornaments = ornaments;
        }
    }

    public static class Effect{
        private String ornament_name;
        private String ornament_activity_img;
        private String ornament_static_img;
        private String level;

        public String getOrnament_name() {
            return ornament_name;
        }

        public void setOrnament_name(String ornament_name) {
            this.ornament_name = ornament_name;
        }

        public String getOrnament_activity_img() {
            return ornament_activity_img;
        }

        public void setOrnament_activity_img(String ornament_activity_img) {
            this.ornament_activity_img = ornament_activity_img;
        }

        public String getOrnament_static_img() {
            return ornament_static_img;
        }

        public void setOrnament_static_img(String ornament_static_img) {
            this.ornament_static_img = ornament_static_img;
        }

        public String getLevel() {
            return level;
        }

        public void setLevel(String level) {
            this.level = level;
        }
    }
}
