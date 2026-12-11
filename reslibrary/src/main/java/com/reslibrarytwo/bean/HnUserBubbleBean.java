package com.reslibrarytwo.bean;

import java.io.Serializable;

/**
 */

public class HnUserBubbleBean implements Serializable{
    private String user_bubble_source;
    private String user_bubble_9patch;
    private HnUserBubbleGifListBean user_bubble_gif_list;

    public HnUserBubbleBean() {
    }

    public HnUserBubbleBean(String user_bubble_source, String user_bubble_9patch, HnUserBubbleGifListBean user_bubble_gif_list) {
        this.user_bubble_source = user_bubble_source;
        this.user_bubble_9patch = user_bubble_9patch;
        this.user_bubble_gif_list = user_bubble_gif_list;
    }

    public String getUser_bubble_source() {
        return user_bubble_source;
    }

    public void setUser_bubble_source(String user_bubble_source) {
        this.user_bubble_source = user_bubble_source;
    }

    public String getUser_bubble_9patch() {
        return user_bubble_9patch;
    }

    public void setUser_bubble_9patch(String user_bubble_9patch) {
        this.user_bubble_9patch = user_bubble_9patch;
    }

    public HnUserBubbleGifListBean getUser_bubble_gif_list() {
        return user_bubble_gif_list;
    }

    public void setUser_bubble_gif_list(HnUserBubbleGifListBean user_bubble_gif_list) {
        this.user_bubble_gif_list = user_bubble_gif_list;
    }
}
