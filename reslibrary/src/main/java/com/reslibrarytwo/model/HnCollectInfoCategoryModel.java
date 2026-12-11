package com.reslibrarytwo.model;

import java.util.List;

/**
 * 创建日期：2022/5/9 10:57 上午
 *
 * @author lixiaodong
 * @version 1.0
 * 类说明：
 */
public class HnCollectInfoCategoryModel extends BaseResponseModel{

    private CollectInfoCategory d;

    public CollectInfoCategory getD() {
        return d;
    }

    public void setD(CollectInfoCategory d) {
        this.d = d;
    }

    public static class CollectInfoCategory {
        private List<String> time_range;
        private List<CollectInfo> list;
        private String content_url;

        public List<String> getTime_range() {
            return time_range;
        }

        public void setTime_range(List<String> time_range) {
            this.time_range = time_range;
        }

        public List<CollectInfo> getList() {
            return list;
        }

        public void setList(List<CollectInfo> list) {
            this.list = list;
        }

        public String getContent_url() {
            return content_url;
        }

        public void setContent_url(String content_url) {
            this.content_url = content_url;
        }
    }

    public static class CollectInfo {
        private String collect_info_id;
        private String collect_info_title;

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
    }
}
