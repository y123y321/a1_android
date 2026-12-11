package com.yuyin.live.ui.skill.model;

public class HnSkillSimpleTextFilterModel {

    public static final int TYPE_SEX = 0x0;
    public static final int TYPE_OTHER = 0x1;

    private int pos;
    private String text;
    private boolean isCheck;
    private int type;
    private String flg;//需要传到接口的参数

    public HnSkillSimpleTextFilterModel(int pos,String text, boolean isCheck,int type,String flg) {
        this.pos = pos;
        this.text = text;
        this.isCheck = isCheck;
        this.type = type;
        this.flg = flg;
    }

    public String getFlg() {
        return flg;
    }

    public void setFlg(String flg) {
        this.flg = flg;
    }

    public int getType() {
        return type;
    }

    public int getPos() {
        return pos;
    }

    public void setPos(int pos) {
        this.pos = pos;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public boolean isCheck() {
        return isCheck;
    }

    public void setCheck(boolean check) {
        isCheck = check;
    }
}
