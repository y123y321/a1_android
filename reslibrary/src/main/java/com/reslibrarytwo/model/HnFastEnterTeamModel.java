package com.reslibrarytwo.model;

/**
 * 快速匹配接口
 */
public class HnFastEnterTeamModel extends BaseResponseModel {

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        /**
         * music_team_id : 1360
         */

        private int music_team_id;

        public int getMusic_team_id() {
            return music_team_id;
        }

        public void setMusic_team_id(int music_team_id) {
            this.music_team_id = music_team_id;
        }
    }
}
