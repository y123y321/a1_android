package com.reslibrarytwo.bean;

/**
 * 类描述：视频分类
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnSkillFilterBean {

    private int sexPos=0;
    private int sortPos=0;
    private int pricePos=0;

    public HnSkillFilterBean(int sexPos, int sortPos, int pricePos) {
        this.sexPos = sexPos;
        this.sortPos = sortPos;
        this.pricePos = pricePos;
    }

    public int getSexPos() {
        return sexPos;
    }

    public void setSexPos(int sexPos) {
        this.sexPos = sexPos;
    }

    public int getSortPos() {
        return sortPos;
    }

    public void setSortPos(int sortPos) {
        this.sortPos = sortPos;
    }

    public int getPricePos() {
        return pricePos;
    }

    public void setPricePos(int pricePos) {
        this.pricePos = pricePos;
    }
}
