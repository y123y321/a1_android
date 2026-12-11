package com.reslibrarytwo.model;

/**
 */

public class HnAdvertisingModel extends BaseResponseModel {
    public static final String ClickRoom="room";
    public static final String ClickBanner="externally";
    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        private String start_ad_id;
        private String start_ad_name;
        private String start_ad_source;
        private String start_ad_source_category;//image   video

        private String start_ad_target_category;//'room(房间)', 'externally(外链)'
        private String start_ad_target_info;
        private String share_flg;
        private int duration;

        private String new_device_flg;

        public String getNew_device_flg() {
            return new_device_flg;
        }

        public void setNew_device_flg(String new_device_flg) {
            this.new_device_flg = new_device_flg;
        }

        public String getStart_ad_target_category() {
            return start_ad_target_category;
        }

        public void setStart_ad_target_category(String start_ad_target_category) {
            this.start_ad_target_category = start_ad_target_category;
        }

        public String getStart_ad_target_info() {
            return start_ad_target_info;
        }

        public void setStart_ad_target_info(String start_ad_target_info) {
            this.start_ad_target_info = start_ad_target_info;
        }

        public String getShare_flg() {
            return share_flg;
        }

        public void setShare_flg(String share_flg) {
            this.share_flg = share_flg;
        }

        public int getDuration() {
            return duration;
        }

        public void setDuration(int duration) {
            this.duration = duration;
        }

        public String getStart_ad_id() {
            return start_ad_id;
        }

        public void setStart_ad_id(String start_ad_id) {
            this.start_ad_id = start_ad_id;
        }

        public String getStart_ad_name() {
            return start_ad_name;
        }

        public void setStart_ad_name(String start_ad_name) {
            this.start_ad_name = start_ad_name;
        }

        public String getStart_ad_source() {
            return start_ad_source;
        }

        public void setStart_ad_source(String start_ad_source) {
            this.start_ad_source = start_ad_source;
        }

        public String getStart_ad_source_category() {
            return start_ad_source_category;
        }

        public void setStart_ad_source_category(String start_ad_source_category) {
            this.start_ad_source_category = start_ad_source_category;
        }
    }
}
