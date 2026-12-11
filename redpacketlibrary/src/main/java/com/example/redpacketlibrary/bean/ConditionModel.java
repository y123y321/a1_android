package com.example.redpacketlibrary.bean;

public class ConditionModel {
    private String display;
    private int value;

    public ConditionModel(String display, int value) {
        this.display = display;
        this.value = value;
    }

    public String getDisplay() {
        return display;
    }

    public void setDisplay(String display) {
        this.display = display;
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }
}
