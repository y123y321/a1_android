package com.reslibrarytwo.bean;

import com.reslibrarytwo.model.HnGiftListModel;

public class HnGiftScrawlSendBean {

    private float x;
    private float y;
    private float w;
    private float h;
    private HnGiftListModel.DBean.GiftBean.ItemsBean model;
    public HnGiftScrawlSendBean() {
    }
    public HnGiftScrawlSendBean(float x, float y,float w,float h, HnGiftListModel.DBean.GiftBean.ItemsBean model) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h =h;
        this.model = model;
    }
    public HnGiftScrawlSendBean(float x, float y, HnGiftListModel.DBean.GiftBean.ItemsBean model) {
        this.x = x;
        this.y = y;
        this.model = model;
    }
    public float getW() {
        return w;
    }

    public void setW(float w) {
        this.w = w;
    }

    public float getH() {
        return h;
    }

    public void setH(float h) {
        this.h = h;
    }

    public float getX() {
        return x;
    }

    public void setX(float x) {
        this.x = x;
    }

    public float getY() {
        return y;
    }

    public void setY(float y) {
        this.y = y;
    }

    public HnGiftListModel.DBean.GiftBean.ItemsBean getModel() {
        return model;
    }

    public void setModel(HnGiftListModel.DBean.GiftBean.ItemsBean model) {
        this.model = model;
    }
}
