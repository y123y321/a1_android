package com.yuyin.live.ui.music;

public class HnMusicEventBusBean {

    private boolean isStop;
    private String fileName;
    private String path;

    public HnMusicEventBusBean(boolean isStop, String fileName, String path) {
        this.fileName = fileName;
        this.path = path;
        this.isStop = isStop;
    }

    public boolean isStop() {
        return isStop;
    }

    public void setStop(boolean stop) {
        isStop = stop;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }
}
