package com.reslibrarytwo.bean;

import android.text.TextUtils;
import android.view.View;

import java.io.Serializable;

/**
 */

public class HnUserBubbleGifListBean  implements Serializable{
    private String left_top;
    private String right_top;
    private String left_bottom;
    private String right_bottom;
    private String left_bottom_2;
    private String right_bottom_2;

    public HnUserBubbleGifListBean() {
    }

    public HnUserBubbleGifListBean(String left_top, String right_top, String left_bottom, String right_bottom) {
        this.left_top = left_top;
        this.right_top = right_top;
        this.left_bottom = left_bottom;
        this.right_bottom = right_bottom;
    }

    public HnUserBubbleGifListBean(String left_top, String right_top, String left_bottom, String right_bottom, String left_bottom_2, String right_bottom_2) {
        this.left_top = left_top;
        this.right_top = right_top;
        this.left_bottom = left_bottom;
        this.right_bottom = right_bottom;
        this.left_bottom_2 = left_bottom_2;
        this.right_bottom_2 = right_bottom_2;
    }

    public String getLeft_bottom_2() {
        return left_bottom_2;
    }

    public void setLeft_bottom_2(String left_bottom_2) {
        this.left_bottom_2 = left_bottom_2;
    }

    public String getRight_bottom_2() {
        return right_bottom_2;
    }

    public void setRight_bottom_2(String right_bottom_2) {
        this.right_bottom_2 = right_bottom_2;
    }

    public String getLeft_top() {
        return left_top;
    }

    public void setLeft_top(String left_top) {
        this.left_top = left_top;
    }

    public String getRight_top() {
        return right_top;
    }

    public void setRight_top(String right_top) {
        this.right_top = right_top;
    }

    public String getLeft_bottom() {
        return left_bottom;
    }

    public void setLeft_bottom(String left_bottom) {
        this.left_bottom = left_bottom;
    }

    public String getRight_bottom() {
        return right_bottom;
    }

    public void setRight_bottom(String right_bottom) {
        this.right_bottom = right_bottom;
    }



}
