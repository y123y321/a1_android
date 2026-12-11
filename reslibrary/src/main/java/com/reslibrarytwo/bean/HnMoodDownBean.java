package com.reslibrarytwo.bean;

import java.io.Serializable;

/**
 * 动态心情下载类
 */

public class HnMoodDownBean implements Serializable {

    /**
     * 心情存储前缀
     */
    public static final String MOOD_ID = "mood_id";

    /**
     * 心情列表缓存key
     */
    public static final String KEY_MOOD_ID = "key_mood_id";

    private String moodId;//心情ID
    private String moodSourceUrl;//心情uri
    private String moodSourcePath;//心情本地路径

    public HnMoodDownBean(String moodId, String moodSourceUrl, String moodSourcePath) {
        this.moodId = moodId;
        this.moodSourceUrl = moodSourceUrl;
        this.moodSourcePath = moodSourcePath;
    }

    public HnMoodDownBean(String moodId, String moodSourceUrl) {
        this.moodId = moodId;
        this.moodSourceUrl = moodSourceUrl;
    }

    public String getMoodId() {
        return moodId;
    }

    public void setMoodId(String moodId) {
        this.moodId = moodId;
    }

    public String getMoodSourceUrl() {
        return moodSourceUrl;
    }

    public void setMoodSourceUrl(String moodSourceUrl) {
        this.moodSourceUrl = moodSourceUrl;
    }

    public String getMoodSourcePath() {
        return moodSourcePath;
    }

    public void setMoodSourcePath(String moodSourcePath) {
        this.moodSourcePath = moodSourcePath;
    }
}
