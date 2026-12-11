package com.reslibrarytwo.bean;

/**
 * 房间背景类
 */

public class HnRoomSetBean {
    private int imageBg;
    private String name;
    private String type;
    private boolean select = false;
    private int num;

    public HnRoomSetBean(int imageBg, String name, String type) {
        this.imageBg = imageBg;
        this.name = name;
        this.type = type;
    }
    public HnRoomSetBean(int imageBg, String name ) {
        this.imageBg = imageBg;
        this.name = name;
    }
    public HnRoomSetBean() {
    }

    public HnRoomSetBean(String name, int num) {
        this.name = name;
        this.num = num;
    }



    public HnRoomSetBean(String name, String type) {
        this.name = name;
        this.type = type;
    }


    public HnRoomSetBean(int imageBg, String name,String svgaPath,boolean isSvga ) {
        this.imageBg = imageBg;
        this.name = name;
        this.type = svgaPath;
        this.select = isSvga;
    }

    public boolean isSelect() {
        return select;
    }

    public void setSelect(boolean select) {
        this.select = select;
    }

    public int getNum() {
        return num;
    }

    public void setNum(int num) {
        this.num = num;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getImageBg() {
        return imageBg;
    }

    public void setImageBg(int imageBg) {
        this.imageBg = imageBg;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
