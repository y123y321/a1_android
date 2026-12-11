package com.reslibrarytwo.model;

import java.util.List;

/**
 * 创建日期：2022/5/9 10:57 上午
 *
 * @author lixiaodong
 * @version 1.0
 * 类说明：
 */
public class HnCollectInfoListModel extends BaseResponseModel {


    private CollectInfoDetail d;

    public CollectInfoDetail getD() {
        return d;
    }

    public void setD(CollectInfoDetail d) {
        this.d = d;
    }

    public static class CollectInfoDetail {
        private List<CollectInfo> list;

        public List<CollectInfo> getList() {
            return list;
        }

        public void setList(List<CollectInfo> list) {
            this.list = list;
        }
    }

    public static class CollectInfo {
        private String collect_info_id;
        private String collect_info_title;
        private String collect_info_purpose;
        private List<CollectInfoScene> collect_info_scene;

        public String getCollect_info_id() {
            return collect_info_id;
        }

        public void setCollect_info_id(String collect_info_id) {
            this.collect_info_id = collect_info_id;
        }

        public String getCollect_info_title() {
            return collect_info_title;
        }

        public void setCollect_info_title(String collect_info_title) {
            this.collect_info_title = collect_info_title;
        }

        public String getCollect_info_purpose() {
            return collect_info_purpose;
        }

        public void setCollect_info_purpose(String collect_info_purpose) {
            this.collect_info_purpose = collect_info_purpose;
        }

        public List<CollectInfoScene> getCollect_info_scene() {
            return collect_info_scene;
        }

        public void setCollect_info_scene(List<CollectInfoScene> collect_info_scene) {
            this.collect_info_scene = collect_info_scene;
        }
    }

    public static class CollectInfoScene {
        private String collect_info_scene_remark;
        private String collect_info_times;

        public String getCollect_info_scene_remark() {
            return collect_info_scene_remark;
        }

        public void setCollect_info_scene_remark(String collect_info_scene_remark) {
            this.collect_info_scene_remark = collect_info_scene_remark;
        }

        public String getCollect_info_times() {
            return collect_info_times;
        }

        public void setCollect_info_times(String collect_info_times) {
            this.collect_info_times = collect_info_times;
        }
    }

}
