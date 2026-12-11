package com.yuyin.live.room.model;

public class HnRoomSudGameEvent {
    private final String roomId;
    private final String gameId;
    private final String gameCode;
    private final String gameName;
    private final String uid;
    private final String code;

    private final long mgId;

    public HnRoomSudGameEvent(String roomId, String gameId, String gameCode, String gameName, String uid, String code, long mgId) {
        this.roomId = roomId;
        this.gameId = gameId;
        this.gameCode = gameCode;
        this.gameName = gameName;
        this.uid = uid;
        this.code = code;
        this.mgId = mgId;
    }

    public long getMgId() {
        return mgId;
    }

    public String getRoomId() {
        return roomId;
    }

    public String getGameId() {
        return gameId;
    }

    public String getGameCode() {
        return gameCode;
    }

    public String getGameName() {
        return gameName;
    }

    public String getUid() {
        return uid;
    }

    public String getCode() {
        return code;
    }
}
