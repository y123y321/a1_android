package com.yuyin.live.room.model.pk;

import com.reslibrarytwo.model.BaseResponseModel;

public class HnRoomGameDetailtModel extends BaseResponseModel {


    /*

    {
    "c": "0",
    "m": "请求成功",
    "d": {
      "gameId": 1,
      "gameUrl": "https://www.baidu.com",
    }
}
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {

        private String gameId;
        private String gameUrl;
        private String version;

        public String getVersion() {
            return version;
        }

        public void setVersion(String version) {
            this.version = version;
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
    }
}
