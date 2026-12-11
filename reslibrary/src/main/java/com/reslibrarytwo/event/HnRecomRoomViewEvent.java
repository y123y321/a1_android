package com.reslibrarytwo.event;

import android.view.View;

public class HnRecomRoomViewEvent  {
    private View view;
    private String userId;
    private boolean  left;

    public HnRecomRoomViewEvent(View view, String userId,boolean left) {
        this.view = view;
        this.userId = userId;
        this.left = left;
    }

    public boolean isLeft() {
        return left;
    }

    public void setLeft(boolean left) {
        this.left = left;
    }

    public View getView() {
        return view;
    }

    public void setView(View view) {
        this.view = view;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }
}
