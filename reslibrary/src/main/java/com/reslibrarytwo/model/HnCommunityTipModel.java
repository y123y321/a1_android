package com.reslibrarytwo.model;

import java.util.List;

public class HnCommunityTipModel extends BaseResponseModel {


    /**
     * d : {"list":["穿搭小心机","高考加油！！","端午情节","冰凉一夏","周年活动"]}
     * r : 17.263174057007ms
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }


    public static class DBean {
        private List<String> list;

        public List<String> getList() {
            return list;
        }

        public void setList(List<String> list) {
            this.list = list;
        }
    }
}
