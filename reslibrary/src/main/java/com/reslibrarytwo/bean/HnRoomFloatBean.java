package com.reslibrarytwo.bean;

public class HnRoomFloatBean  {
    public static final String ROOM_Type_Party="party";

    private String roomId;
    private String roomCover;
    private String roomType;
    private String roomUserType;

    private boolean hostIsLive = false;

    public boolean isHostIsLive() {
        return hostIsLive;
    }

    public void setHostIsLive(boolean hostIsLive) {
        this.hostIsLive = hostIsLive;
    }

    public HnRoomFloatBean(String roomId, String roomType) {
        this.roomId = roomId;
        this.roomType = roomType;
    }

    public HnRoomFloatBean(String roomId, String roomCover, String roomType, String roomUserType) {
        this.roomId = roomId;
        this.roomCover = roomCover;
        this.roomType = roomType;
        this.roomUserType = roomUserType;
    }

    public String getRoomId() {
        return roomId;
    }

    public void setRoomId(String roomId) {
        this.roomId = roomId;
    }

    public String getRoomCover() {
        return roomCover;
    }

    public void setRoomCover(String roomCover) {
        this.roomCover = roomCover;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public String getRoomUserType() {
        return roomUserType;
    }

    public void setRoomUserType(String roomUserType) {
        this.roomUserType = roomUserType;
    }
}
