package com.reslibrarytwo.bean;

import java.io.Serializable;

/**
 * 礼物下载类
 */

public class HnGiftDownBean implements Serializable {
    /**
     * 礼物存储前缀
     */
    public static final String GIFT_ID = "gift_id_new_";
    /**
     * 礼物列表缓存
     */
    public static final String GIFT_LIST_DATA = "gift_list_data";
    public static final String GIFT_LIST_DATA_ROOM = "gift_list_data_room";
    public static final String GIFT_LIST_DATA_COMMUNITY = "gift_list_data_community";
    public static final String GIFT_LIST_DATA_OTHER = "gift_list_data_other";
    public static final String GIFT_LIST_LAST_SCENE = "gift_list_last_scene";
    public static final String GIFT_LIST_SCRAWL_DATA = "gift_list_scrawl_data";
    private String giftId;//礼物ID
    private String giftSourceUrl;//大礼物地址
    private String giftSourcePath;//大礼物路径

    public HnGiftDownBean() {
    }

    public HnGiftDownBean(String giftId, String giftSourceUrl) {
        this.giftId = giftId;
        this.giftSourceUrl = giftSourceUrl;
    }

    public HnGiftDownBean(String giftId, String giftSourceUrl, String giftSourcePath) {
        this.giftId = giftId;
        this.giftSourceUrl = giftSourceUrl;
        this.giftSourcePath = giftSourcePath;
    }


    public String getGiftId() {
        return giftId;
    }

    public void setGiftId(String giftId) {
        this.giftId = giftId;
    }

    public String getGiftSourceUrl() {
        return giftSourceUrl;
    }

    public void setGiftSourceUrl(String giftSourceUrl) {
        this.giftSourceUrl = giftSourceUrl;
    }

    public String getGiftSourcePath() {
        return giftSourcePath;
    }

    public void setGiftSourcePath(String giftSourcePath) {
        this.giftSourcePath = giftSourcePath;
    }
}
