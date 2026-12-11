package com.reslibrarytwo.bean;

import java.io.Serializable;
import java.util.List;

public class HnColorfulNicknameBean implements Serializable {
    private String type;
    private String direction;
    private List<String> color;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDirection() {
        return direction;
    }

    public void setDirection(String direction) {
        this.direction = direction;
    }

    public List<String> getColor() {
        return color;
    }

    public void setColor(List<String> color) {
        this.color = color;
    }
}
