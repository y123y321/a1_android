package com.reslibrarytwo.model;

/**
 * 公共的 List<String> 带选择的model
 */
public class HnCommonStringSelectModel {

    private String tagName;
    private boolean isCheck = false;

    public HnCommonStringSelectModel(String tagName, boolean isCheck) {
        this.tagName = tagName;
        this.isCheck = isCheck;
    }

    public String getTagName() {
        return tagName;
    }

    public void setTagName(String tagName) {
        this.tagName = tagName;
    }

    public boolean isCheck() {
        return isCheck;
    }

    public void setCheck(boolean check) {
        isCheck = check;
    }
}
