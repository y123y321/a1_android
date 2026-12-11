package com.tt.pushlibrary;

public class PushNotifyBean  {
    /**
     * target : room
     * target_id : 0
     * title : 测试推送标题
     */

    private String target;
    private String target_id;
    private String title;

    public String getTarget() {
        return target;
    }

    public void setTarget(String target) {
        this.target = target;
    }

    public String getTarget_id() {
        return target_id;
    }

    public void setTarget_id(String target_id) {
        this.target_id = target_id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
