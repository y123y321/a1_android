package com.reslibrarytwo.bean;

import java.io.Serializable;

/**
 * 表情下载类
 */

public class HnEmojiDownBean implements Serializable{
    /**
     * 礼物存储前缀
     */
    public static final String EMOJI_ID = "emoji_id_";
    /**
     * 礼物列表缓存
     */
    public static final String EMOJI_LIST_DATA = "emoji_list_data";
    private String emojiId;//表情ID
    private String emojiSourceUrl;//表情地址
    private String emojiSourcePath;//表情本地路径

    public HnEmojiDownBean() {
    }

    public HnEmojiDownBean(String emojiId, String emojiSourceUrl) {
        this.emojiId = emojiId;
        this.emojiSourceUrl = emojiSourceUrl;
    }

    public HnEmojiDownBean(String emojiId, String emojiSourceUrl, String emojiSourcePath) {
        this.emojiId = emojiId;
        this.emojiSourceUrl = emojiSourceUrl;
        this.emojiSourcePath = emojiSourcePath;
    }

    public String getEmojiId() {
        return emojiId;
    }

    public void setEmojiId(String emojiId) {
        this.emojiId = emojiId;
    }

    public String getEmojiSourceUrl() {
        return emojiSourceUrl;
    }

    public void setEmojiSourceUrl(String emojiSourceUrl) {
        this.emojiSourceUrl = emojiSourceUrl;
    }

    public String getEmojiSourcePath() {
        return emojiSourcePath;
    }

    public void setEmojiSourcePath(String emojiSourcePath) {
        this.emojiSourcePath = emojiSourcePath;
    }
}
