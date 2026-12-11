package com.yuyin.live.model;

import java.util.ArrayList;

public class HnHomeDialogModel {
    public final static int TYPE_SIGN = 1;
    public final static int TYPE_TEENAGER = 2;
    public final static int TYPE_ACTIVITY = 3;
    public final static int TYPE_BACK = 4;
    public final static int TYPE_COMMON = 5;

    private int type;
    private String arg_1;
    private String arg_2;
    private String arg_3;
    private Object arg_obj_4;

    public HnHomeDialogModel(int type) {
        this.type = type;
    }

    public int getType() {
        return type;
    }

    public Object getArg_obj_4() {
        return arg_obj_4;
    }

    public void setArg_obj_4(Object arg_obj_4) {
        this.arg_obj_4 = arg_obj_4;
    }

    public String getArg_1() {
        return arg_1;
    }

    public void setArg_1(String arg_1) {
        this.arg_1 = arg_1;
    }

    public String getArg_2() {
        return arg_2;
    }

    public void setArg_2(String arg_2) {
        this.arg_2 = arg_2;
    }

    public String getArg_3() {
        return arg_3;
    }

    public void setArg_3(String arg_3) {
        this.arg_3 = arg_3;
    }
}
