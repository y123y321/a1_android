package com.yuyin.live.live.bean;

import java.io.Serializable;

public class HnGuideModel implements Serializable {

    public static final int GUIDE_1 = 1;
    public static final int GUIDE_2 = 2;
    public static final int GUIDE_3 = 3;
    public static final int GUIDE_4 = 4;

    private int position[];
    private int height;
    private int width;

    private int step = -1;


    public HnGuideModel(int step,int[] position, int height, int width) {
        this.position = position;
        this.height = height;
        this.width = width;
        this.step = step;
    }

    public int getStep() {
        return step;
    }

    public void setStep(int step) {
        this.step = step;
    }

    public int[] getPosition() {
        return position;
    }

    public void setPosition(int[] position) {
        this.position = position;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

}
