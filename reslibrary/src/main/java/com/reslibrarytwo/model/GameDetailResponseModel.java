package com.reslibrarytwo.model;

public class GameDetailResponseModel extends BaseResponseModel {
    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        private String gameId;

        private String gameType;

        private String gameUrl;
        private String noticeMessage;
        private String proxyFlag;
        private String proxyPath;
        private String code;
        private String uid;
        private int status;
        private long mgId;


        public long getMgId() {
            return mgId;
        }

        public void setMgId(long mgId) {
            this.mgId = mgId;
        }

        public String getGameType() {
            return gameType;
        }

        public void setGameType(String gameType) {
            this.gameType = gameType;
        }

        public String getProxyFlag() {
            return proxyFlag;
        }

        public void setProxyFlag(String proxyFlag) {
            this.proxyFlag = proxyFlag;
        }

        public String getProxyPath() {
            return proxyPath;
        }

        public void setProxyPath(String proxyPath) {
            this.proxyPath = proxyPath;
        }

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public String getUid() {
            return uid;
        }

        public void setUid(String uid) {
            this.uid = uid;
        }

        public String getGameId() {
            return gameId;
        }

        public void setGameId(String gameId) {
            this.gameId = gameId;
        }

        public String getGameUrl() {
            return gameUrl;
        }

        public void setGameUrl(String gameUrl) {
            this.gameUrl = gameUrl;
        }

        public String getNoticeMessage() {
            return noticeMessage;
        }

        public void setNoticeMessage(String noticeMessage) {
            this.noticeMessage = noticeMessage;
        }

        public int getStatus() {
            return status;
        }

        public void setStatus(int status) {
            this.status = status;
        }
    }
}
