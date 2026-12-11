package com.yuyin.live.widget.marqueetext;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

/**
 */

public class HnMarqueeBean {
    public static final String GUARD = "guard";
    public static final String CONTRIBUTE = "contribute";

    private String content;
    private String type;
    private String num = "0";
    private String nickname;
    private HnColorfulNicknameBean colorfulNickname;


    public HnMarqueeBean() {
    }

    public HnMarqueeBean(String content) {
        this.content = content;
    }

    public HnMarqueeBean(String content, String nickname, HnColorfulNicknameBean colorfulNickname) {
        this.content = content;
        this.nickname = nickname;
        this.colorfulNickname = colorfulNickname;
    }

    public HnMarqueeBean(String content, String type, String num) {
        this.content = content;
        this.type = type;
        this.num = num;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getNum() {
        return num;
    }

    public void setNum(String num) {
        this.num = num;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getItemStr() {
        return getContent();
    }

    public String getNickname() {
        return nickname;
    }

    public HnColorfulNicknameBean getColorfulNickname() {
        return colorfulNickname;
    }
}
