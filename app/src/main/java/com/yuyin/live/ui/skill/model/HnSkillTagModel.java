package com.yuyin.live.ui.skill.model;

public class HnSkillTagModel {

    private boolean isSelect;
    private String tagName;

    public HnSkillTagModel(boolean isSelect, String tagName) {
        this.isSelect = isSelect;
        this.tagName = tagName;
    }

    public boolean isSelect() {
        return isSelect;
    }

    public void setSelect(boolean select) {
        isSelect = select;
    }

    public String getTagName() {
        return tagName;
    }

    public void setTagName(String tagName) {
        this.tagName = tagName;
    }
}
