package com.reslibrarytwo.model;

import java.util.List;

public class HnMallPartyRoomLicenseModel extends BaseResponseModel {

    /**
     * d : {"list":[{"party_license_id":"1","party_license_name":"女友厅牌照","party_license_coin":"500000","party_license_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20211102/1635841527311822.png"},{"party_license_id":"2","party_license_name":"点单厅牌照","party_license_coin":"500000","party_license_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20211102/1635841536497623.png"},{"party_license_id":"3","party_license_name":"交友厅牌照","party_license_coin":"500000","party_license_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20211102/1635841543254689.png"},{"party_license_id":"4","party_license_name":"男友厅牌照","party_license_coin":"500000","party_license_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20211102/1635841606642570.png"},{"party_license_id":"5","party_license_name":"点唱厅牌照","party_license_coin":"500000","party_license_icon":"https://tiantong-1259630769.image.myqcloud.com/image/20211102/1635841613339390.png"}]}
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
             * party_license_id : 1
             * party_license_name : 女友厅牌照
             * party_license_coin : 500000
             * party_license_icon : https://tiantong-1259630769.image.myqcloud.com/image/20211102/1635841527311822.png
             */

            private String party_license_id;
            private String party_license_name;
            private String party_license_coin;
            private String party_license_icon;

            public String getParty_license_id() {
                return party_license_id;
            }

            public void setParty_license_id(String party_license_id) {
                this.party_license_id = party_license_id;
            }

            public String getParty_license_name() {
                return party_license_name;
            }

            public void setParty_license_name(String party_license_name) {
                this.party_license_name = party_license_name;
            }

            public String getParty_license_coin() {
                return party_license_coin;
            }

            public void setParty_license_coin(String party_license_coin) {
                this.party_license_coin = party_license_coin;
            }

            public String getParty_license_icon() {
                return party_license_icon;
            }

            public void setParty_license_icon(String party_license_icon) {
                this.party_license_icon = party_license_icon;
            }
        }
    }
}
