package com.reslibrarytwo.model;

public class HnSkillSayHiToGoldModel extends BaseResponseModel {


    /**
     * d : {"content":"","category":"","duration":""}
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
         * content :
         * category :
         * duration :
         */

        private String content;
        private String category;
        private String duration;

        //对方
        private String toUserId;
        private String userAvatar;
        private String userNickName;
        //点击打招呼的position
        private Integer pos;

        public Integer getPos() {
            if (pos == null){
                return -1;
            }
            return pos;
        }

        public void setPos(Integer pos) {
            this.pos = pos;
        }

        public String getToUserId() {
            return toUserId;
        }

        public void setToUserId(String toUserId) {
            this.toUserId = toUserId;
        }

        public String getUserAvatar() {
            return userAvatar;
        }

        public void setUserAvatar(String userAvatar) {
            this.userAvatar = userAvatar;
        }

        public String getUserNickName() {
            return userNickName;
        }

        public void setUserNickName(String userNickName) {
            this.userNickName = userNickName;
        }

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }

        public String getCategory() {
            return category;
        }

        public void setCategory(String category) {
            this.category = category;
        }

        public String getDuration() {
            return duration;
        }

        public void setDuration(String duration) {
            this.duration = duration;
        }
    }
}
