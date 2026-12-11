package com.reslibrarytwo.model;

import android.text.TextUtils;

import java.util.List;

public class HnMusicListUserModel extends BaseResponseModel {


    /**
     * d : {"list":[{"music_source_id":"1","music_source_title":"说好了不见面1","music_source_url":"","music_source_size":"0B","upload_user_name":"灰灰11"}]}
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
             * music_source_id : 1
             * music_source_title : 说好了不见面1
             * music_source_url :
             * music_source_size : 0B
             * upload_user_name : 灰灰11
             */

            private String music_source_id;
            private String music_source_title;
            private String music_source_url;
            private String music_source_size;
            private String upload_user_name;
            private String added;
            private String tag;
            private String local_path;
            private int playGifStatus;

            public int getPlayGifStatus() {
                return playGifStatus;
            }

            public void setPlayGifStatus(int playGifStatus) {
                this.playGifStatus = playGifStatus;
            }

            public String getLocal_path() {
                return local_path;
            }

            public void setLocal_path(String local_path) {
                this.local_path = local_path;
            }

            public String getTag() {
                return tag;
            }

            public void setTag(String tag) {
                this.tag = tag;
            }

            public String getAdded() {
                return added;
            }

            public void setAdded(String added) {
                this.added = added;
            }

            public String getMusic_source_id() {
                return music_source_id;
            }

            public void setMusic_source_id(String music_source_id) {
                this.music_source_id = music_source_id;
            }

            public String getMusic_source_title() {
                return music_source_title;
            }

            public void setMusic_source_title(String music_source_title) {
                this.music_source_title = music_source_title;
            }

            public String getMusic_source_url() {
                return music_source_url;
            }

            public void setMusic_source_url(String music_source_url) {
                this.music_source_url = music_source_url;
            }

            public String getMusic_source_size() {
                return music_source_size;
            }

            public void setMusic_source_size(String music_source_size) {
                this.music_source_size = music_source_size;
            }

            public String getUpload_user_name() {
                if (!TextUtils.isEmpty(upload_user_name) && upload_user_name.length() > 6) {
                    upload_user_name = upload_user_name.substring(0, 6) + "..";
                }
                return upload_user_name;
            }

            public void setUpload_user_name(String upload_user_name) {
                this.upload_user_name = upload_user_name;
            }
        }
    }
}
