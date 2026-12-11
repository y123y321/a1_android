package com.yuyin.live.live.bean.topic;

/**
 * 进房和推送里面重新组装的model，adapter所需
 */
public class HnRoomTopicRebindModel {

    private String headerUrl;
    private String categoryName;
    private String content;
    private String waitNum;

    public HnRoomTopicRebindModel(String headerUrl, String categoryName, String content, String waitNum) {
        this.headerUrl = headerUrl;
        this.categoryName = categoryName;
        this.content = content;
        this.waitNum = waitNum;
    }

    public String getHeaderUrl() {
        return headerUrl;
    }

    public void setHeaderUrl(String headerUrl) {
        this.headerUrl = headerUrl;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getWaitNum() {
        return waitNum;
    }

    public void setWaitNum(String waitNum) {
        this.waitNum = waitNum;
    }
}
