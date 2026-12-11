package com.reslibrarytwo.model;

import java.util.List;

public class HnMusicRecommendModel extends BaseResponseModel {

    /**
     * d : {"list":[{"music_id":"1","music_name":"青花瓷","music_original_singer":"周杰伦","music_recommend_category":"music"},{"music_id":"1","music_name":"青花瓷","music_original_singer":"周杰伦","music_recommend_category":"singer"}]}
     * r : 23.540019989014ms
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

        public static class ListBean {
            /**
             * music_id : 1
             * music_name : 青花瓷
             * music_original_singer : 周杰伦
             * music_recommend_category : music
             */

            private String music_id;
            private String music_name;
            private String music_original_singer;
            private String music_recommend_category;

            public String getMusic_id() {
                return music_id;
            }

            public void setMusic_id(String music_id) {
                this.music_id = music_id;
            }

            public String getMusic_name() {
                return music_name;
            }

            public void setMusic_name(String music_name) {
                this.music_name = music_name;
            }

            public String getMusic_original_singer() {
                return music_original_singer;
            }

            public void setMusic_original_singer(String music_original_singer) {
                this.music_original_singer = music_original_singer;
            }

            public String getMusic_recommend_category() {
                return music_recommend_category;
            }

            public void setMusic_recommend_category(String music_recommend_category) {
                this.music_recommend_category = music_recommend_category;
            }
        }
    }
}
