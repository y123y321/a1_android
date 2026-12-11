package com.reslibrarytwo.model;

import android.text.TextUtils;

import java.util.List;

public class HnGuildRankModel extends BaseResponseModel {

    /**
     * d : {"list":[{"organization_id":"4","organization_name":"青青草原","organization_cover":"","organization_level":"1","score":3000,"organization_level_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20220112/1641956712339636.png"}]}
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
        private String apply_for_create_url;
        private String organization_power_url;
        private String organization_boot_url;

        public String getApply_for_create_url() {
            return apply_for_create_url;
        }

        public void setApply_for_create_url(String apply_for_create_url) {
            this.apply_for_create_url = apply_for_create_url;
        }

        public String getOrganization_power_url() {
            return organization_power_url;
        }

        public void setOrganization_power_url(String organization_power_url) {
            this.organization_power_url = organization_power_url;
        }

        public String getOrganization_boot_url() {
            return organization_boot_url;
        }

        public void setOrganization_boot_url(String organization_boot_url) {
            this.organization_boot_url = organization_boot_url;
        }

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class SubscriptBean {
            private String live_image;
            private String party_image;

            public String getLive_image() {
                return live_image;
            }

            public void setLive_image(String live_image) {
                this.live_image = live_image;
            }

            public String getParty_image() {
                return party_image;
            }

            public void setParty_image(String party_image) {
                this.party_image = party_image;
            }
        }
        public static class ListBean {
            /**
             * organization_id : 4
             * organization_name : 青青草原
             * organization_cover :
             * organization_level : 1
             * score : 3000
             * organization_level_icon : https://tiantong-1259630769.image.myqcloud.com/image/20220112/1641956712339636.png
             */

            private String organization_id;
            private String organization_name;
            private String organization_cover;
            private String organization_level;
            private long score;
            private String organization_level_icon;
            private String nian_du_corner_marker;

            public String getNian_du_corner_marker() {
                return nian_du_corner_marker;
            }

            public void setNian_du_corner_marker(String nian_du_corner_marker) {
                this.nian_du_corner_marker = nian_du_corner_marker;
            }
            //            private SubscriptBean subscript;

//            public SubscriptBean getSubscript() {
//                return subscript;
//            }

//            public void setSubscript(SubscriptBean subscript) {
//                this.subscript = subscript;
//            }

            public String getOrganization_id() {
                if (TextUtils.isEmpty(organization_id)) {
                    organization_id = "";
                }
                return organization_id;
            }

            public void setOrganization_id(String organization_id) {
                this.organization_id = organization_id;
            }

            public String getOrganization_name() {
                return organization_name;
            }

            public void setOrganization_name(String organization_name) {
                this.organization_name = organization_name;
            }

            public String getOrganization_cover() {
                return organization_cover;
            }

            public void setOrganization_cover(String organization_cover) {
                this.organization_cover = organization_cover;
            }

            public String getOrganization_level() {
                return organization_level;
            }

            public void setOrganization_level(String organization_level) {
                this.organization_level = organization_level;
            }

            public long getScore() {
                return score;
            }

            public void setScore(long score) {
                this.score = score;
            }

            public String getOrganization_level_icon() {
                return organization_level_icon;
            }

            public void setOrganization_level_icon(String organization_level_icon) {
                this.organization_level_icon = organization_level_icon;
            }
        }
    }
}
