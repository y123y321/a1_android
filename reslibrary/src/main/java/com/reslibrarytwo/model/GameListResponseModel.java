package com.reslibrarytwo.model;

import java.util.List;

public class GameListResponseModel extends BaseResponseModel {




    private List<DBean>  d;


    public List<DBean> getD() {
        return d;
    }

    public void setD(List<DBean> d) {
        this.d = d;
    }

    public static class DBean {
        private String gameId;
        private String gameName;
        private String gameCode;
        private String gameBigIcon;
        private String gameSmallIcon;
        /**
         * 游戏类型 1-内嵌 2-自有H5 3-三方H5
         */
        private String gameType;
        private String urlScheme;
        /**
         * 状态 0-未开启 1-已开启
         */
        private int status;
        private String noticeMessage;

        private String showRate; //显示比例

        public String getShowRate() {
            return showRate;
        }

        public void setShowRate(String showRate) {
            this.showRate = showRate;
        }

        public String getGameId() {
            return gameId;
        }

        public void setGameId(String gameId) {
            this.gameId = gameId;
        }

        public String getGameName() {
            return gameName;
        }

        public void setGameName(String gameName) {
            this.gameName = gameName;
        }

        public String getGameCode() {
            return gameCode;
        }

        public void setGameCode(String gameCode) {
            this.gameCode = gameCode;
        }

        public String getGameBigIcon() {
            return gameBigIcon;
        }

        public void setGameBigIcon(String gameBigIcon) {
            this.gameBigIcon = gameBigIcon;
        }

        public String getGameSmallIcon() {
            return gameSmallIcon;
        }

        public void setGameSmallIcon(String gameSmallIcon) {
            this.gameSmallIcon = gameSmallIcon;
        }

        public String getGameType() {
            return gameType;
        }

        public void setGameType(String gameType) {
            this.gameType = gameType;
        }

        public String getUrlScheme() {
            return urlScheme;
        }

        public void setUrlScheme(String urlScheme) {
            this.urlScheme = urlScheme;
        }

        public int getStatus() {
            return status;
        }

        public void setStatus(int status) {
            this.status = status;
        }

        public String getNoticeMessage() {
            return noticeMessage;
        }

        public void setNoticeMessage(String noticeMessage) {
            this.noticeMessage = noticeMessage;
        }
    }
}
