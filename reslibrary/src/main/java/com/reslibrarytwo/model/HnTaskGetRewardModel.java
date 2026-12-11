package com.reslibrarytwo.model;

/**
 */

public class HnTaskGetRewardModel extends BaseResponseModel {


    /**
     * d : {"score":"18","user_score":"18"}
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        /**
         * score : 18
         * user_score : 18
         */

        private String score;
        private String user_score;
        private boolean isNewUserTask=false;
        private int pos;

        public boolean isNewUserTask() {
            return isNewUserTask;
        }

        public void setNewUserTask(boolean newUserTask) {
            isNewUserTask = newUserTask;
        }

        public int getPos() {
            return pos;
        }

        public void setPos(int pos) {
            this.pos = pos;
        }

        public String getScore() {
            return score;
        }

        public void setScore(String score) {
            this.score = score;
        }

        public String getUser_score() {
            return user_score;
        }

        public void setUser_score(String user_score) {
            this.user_score = user_score;
        }
    }
}
