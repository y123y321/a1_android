package com.yuyin.live.ui.gift;

public class HnGiftWallEvent  {

    private String type;
    private boolean show=false;
    private String hint="0";
    private String url;
    private String title_gift_logo;

    public HnGiftWallEvent() {
    }
    public HnGiftWallEvent(String type, String hint,boolean show,String url,String title_gift_logo) {
        this.hint = hint;
        this.show = show;
        this.type = type;
        this.url = url;
        this.title_gift_logo=title_gift_logo;
    }

    public String getTitle_gift_logo() {
        return title_gift_logo;
    }

    public void setTitle_gift_logo(String title_gift_logo) {
        this.title_gift_logo = title_gift_logo;
    }


    public boolean isShow() {
        return show;
    }

    public void setShow(boolean show) {
        this.show = show;
    }


    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getHint() {
        return hint;
    }

    public void setHint(String hint) {
        this.hint = hint;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
