package com.reslibrarytwo.model;

public class HnSkillCommentDataModel extends BaseResponseModel {

    /**
     * d : {"technician_evaluate_content":"快递很快，小哥很礼貌，多等了我几分钟也不介意。\n\n包装很完整，没有破损。迫不及待的拆开，发现完全超乎我的想象，入手以后竟然这么顺滑，没有一点褶皱，这种柔顺，一摸，就知道是我想要的。插入耳机插孔的时候，没有任何阻碍，一插到底，尽显我真男人本色。戴上耳机，听到 嗨啦 酷狗，我的心已经如痴如醉，整个世界没有了别的声音。顺利点开我最爱听的AV8D摇起来，尽情徜徉在音乐的海洋，我的能量，超乎你的想象。","technician_evaluate_title":"全服最强,逆风翻盘,会聊天","technician_evaluate_score":"5"}
     * r : 248.26598167419ms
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
         * technician_evaluate_content : 快递很快，小哥很礼貌，多等了我几分钟也不介意。

         包装很完整，没有破损。迫不及待的拆开，发现完全超乎我的想象，入手以后竟然这么顺滑，没有一点褶皱，这种柔顺，一摸，就知道是我想要的。插入耳机插孔的时候，没有任何阻碍，一插到底，尽显我真男人本色。戴上耳机，听到 嗨啦 酷狗，我的心已经如痴如醉，整个世界没有了别的声音。顺利点开我最爱听的AV8D摇起来，尽情徜徉在音乐的海洋，我的能量，超乎你的想象。
         * technician_evaluate_title : 全服最强,逆风翻盘,会聊天
         * technician_evaluate_score : 5
         */

        private String technician_evaluate_content;
        private String technician_evaluate_title;
        private String technician_evaluate_score;

        public String getTechnician_evaluate_content() {
            return technician_evaluate_content;
        }

        public void setTechnician_evaluate_content(String technician_evaluate_content) {
            this.technician_evaluate_content = technician_evaluate_content;
        }

        public String getTechnician_evaluate_title() {
            return technician_evaluate_title;
        }

        public void setTechnician_evaluate_title(String technician_evaluate_title) {
            this.technician_evaluate_title = technician_evaluate_title;
        }

        public String getTechnician_evaluate_score() {
            return technician_evaluate_score;
        }

        public void setTechnician_evaluate_score(String technician_evaluate_score) {
            this.technician_evaluate_score = technician_evaluate_score;
        }
    }
}
