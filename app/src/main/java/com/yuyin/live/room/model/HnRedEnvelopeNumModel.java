package com.yuyin.live.room.model;

import android.os.Parcel;
import android.os.Parcelable;

import com.reslibrarytwo.model.BaseResponseModel;

import java.util.List;

public class HnRedEnvelopeNumModel extends BaseResponseModel {

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        ///红包数量
        private Integer  red_number;

        public Integer getRed_number() {
            return red_number;
        }

        public void setRed_number(Integer red_number) {
            this.red_number = red_number;
        }
    }
}
