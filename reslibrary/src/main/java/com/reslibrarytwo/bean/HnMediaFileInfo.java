package com.reslibrarytwo.bean;


import java.io.Serializable;

public class HnMediaFileInfo implements Serializable {
    private int fileId;
    private String filePath;
    private String fileName;
    private String thumbPath;
    private boolean isSelected = false;
    private long duration;
    //音乐播放状态  0未播放  1正在播放  2暂停播放
    private int musicState=0;

    private String authorName;
    private long fileSize;

    private int adapterPos;
    private String resId;

    public HnMediaFileInfo() {
    }

    public HnMediaFileInfo(int fileId, String filePath, String fileName, String thumbPath, int duration) {
        this.fileId = fileId;
        this.filePath = filePath;
        this.fileName = fileName;
        this.thumbPath = thumbPath;
        this.duration = duration;
    }

    public HnMediaFileInfo(String filePath, boolean isSelected, int adapterPos, String resId) {
        this.filePath = filePath;
        this.isSelected = isSelected;
        this.adapterPos = adapterPos;
        this.resId = resId;
    }

    public int getAdapterPos() {
        return adapterPos;
    }

    public String getResId() {
        return resId;
    }

    public long getFileSize() {
        return fileSize;
    }

    public void setFileSize(long fileSize) {
        this.fileSize = fileSize;
    }

    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public int getMusicState() {
        return musicState;
    }

    public void setMusicState(int musicState) {
        this.musicState = musicState;
    }

    public int getFileId() {
        return this.fileId;
    }

    public void setFileId(int fileId) {
        this.fileId = fileId;
    }

    public String getFilePath() {
         return this.filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public String getFileName() {
        return this.fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public void setSelected(boolean selected) {
        this.isSelected = selected;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setThumbPath(String thumbPath) {
        this.thumbPath = thumbPath;
    }

    public String getThumbPath() {
        return this.thumbPath;
    }

    public void setDuration(long duration) {
        this.duration = duration;
    }

    public long getDuration() {
        return duration;
    }

    @Override
    public String toString() {
        return "HnMediaFileInfo{" +
                "fileId=" + fileId +
                ", filePath='" + filePath + '\'' +
                ", fileName='" + fileName + '\'' +
                ", thumbPath='" + thumbPath + '\'' +
                ", isSelected=" + isSelected +
                ", duration=" + duration +
                '}';
    }
}
