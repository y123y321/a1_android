package com.hn.library.dialogDismissLis;

/**
 */

public class HnOnDialogDismissBean {
    private String waitCount;
    private String myWaitFlg;
    public HnOnDialogDismissBean() {
    }

    public HnOnDialogDismissBean(String waitCount, String myWaitFlg) {
        this.waitCount = waitCount;
        this.myWaitFlg = myWaitFlg;
    }

    public String getWaitCount() {
        return waitCount;
    }

    public void setWaitCount(String waitCount) {
        this.waitCount = waitCount;
    }

    public String getMyWaitFlg() {
        return myWaitFlg;
    }

    public void setMyWaitFlg(String myWaitFlg) {
        this.myWaitFlg = myWaitFlg;
    }
}
