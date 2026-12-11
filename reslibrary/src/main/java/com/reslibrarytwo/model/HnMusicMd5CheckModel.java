package com.reslibrarytwo.model;

import java.util.ArrayList;
import java.util.List;

public class HnMusicMd5CheckModel extends BaseResponseModel {


    /**
     * d : {"list":[1,2]}
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        private ArrayList<String> list;

        public ArrayList<String> getList() {
            return list;
        }

        public void setList(ArrayList<String> list) {
            this.list = list;
        }
    }
}
