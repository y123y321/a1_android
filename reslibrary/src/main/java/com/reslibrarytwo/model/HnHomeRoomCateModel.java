package com.reslibrarytwo.model;

import java.util.List;

/**
 */

public class HnHomeRoomCateModel extends BaseResponseModel {


    /**
     * d : {"list":[{"party_category_id":"1","party_name":"交友"},{"party_category_id":"2","party_name":"音乐"},{"party_category_id":"3","party_name":"派单"}]}
     * r : 56.416034698486ms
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
             * party_category_id : 1
             * party_name : 交友
             */

            private String party_category_id;
            private String party_name;
            private String party_tag_bg;

            public String getParty_tag_bg() {
                return party_tag_bg;
            }

            public void setParty_tag_bg(String party_tag_bg) {
                this.party_tag_bg = party_tag_bg;
            }

            public String getParty_category_id() {
                return party_category_id;
            }

            public void setParty_category_id(String party_category_id) {
                this.party_category_id = party_category_id;
            }

            public String getParty_name() {
                return party_name;
            }

            public void setParty_name(String party_name) {
                this.party_name = party_name;
            }
        }
    }
}
