package com.rance.chatui.enity;

/**
 */

public class MessageFunctionEntity {

    private int type;
    private String name;
    private int imageId;

    public MessageFunctionEntity(int type, String name, int imageId) {
        this.type = type;
        this.name = name;
        this.imageId = imageId;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getImageId() {
        return imageId;
    }

    public void setImageId(int imageId) {
        this.imageId = imageId;
    }
}
