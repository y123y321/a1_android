package com.reslibrarytwo.model;

import java.util.List;

public class HnMusicRoomListBean extends BaseResponseModel {

    /**
     * d : [{"music_team_id":"19","music_team_host_user_id":"354","music_team_create_time":"1598528350","music_team_update_time":"1598528350","music_team_user_number":"2","music_team_status":"wait","user_list":["https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","https://tiantong-1259630769.image.myqcloud.com/static/sex1.png"]},{"music_team_id":"39","music_team_host_user_id":"105","music_team_create_time":"1598584300","music_team_update_time":"1598584300","music_team_user_number":"1","music_team_status":"wait","user_list":["https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","https://tiantong-1259630769.image.myqcloud.com/static/sex1.png"]},{"music_team_id":"38","music_team_host_user_id":"104","music_team_create_time":"1598584298","music_team_update_time":"1598584298","music_team_user_number":"1","music_team_status":"wait","user_list":["https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","https://tiantong-1259630769.image.myqcloud.com/static/sex1.png"]},{"music_team_id":"37","music_team_host_user_id":"103","music_team_create_time":"1598584296","music_team_update_time":"1598584296","music_team_user_number":"1","music_team_status":"wait","user_list":["https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","https://tiantong-1259630769.image.myqcloud.com/static/sex1.png"]},{"music_team_id":"36","music_team_host_user_id":"102","music_team_create_time":"1598584293","music_team_update_time":"1598584293","music_team_user_number":"1","music_team_status":"wait","user_list":["https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","https://tiantong-1259630769.image.myqcloud.com/static/sex1.png"]},{"music_team_id":"35","music_team_host_user_id":"101","music_team_create_time":"1598584291","music_team_update_time":"1598584291","music_team_user_number":"1","music_team_status":"wait","user_list":["https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","https://tiantong-1259630769.image.myqcloud.com/static/sex1.png"]},{"music_team_id":"34","music_team_host_user_id":"100","music_team_create_time":"1598584289","music_team_update_time":"1598584289","music_team_user_number":"1","music_team_status":"wait","user_list":["https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","https://tiantong-1259630769.image.myqcloud.com/static/sex1.png"]},{"music_team_id":"21","music_team_host_user_id":"356","music_team_create_time":"1598528356","music_team_update_time":"1598528356","music_team_user_number":"1","music_team_status":"wait","user_list":["https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","https://tiantong-1259630769.image.myqcloud.com/static/sex1.png"]},{"music_team_id":"20","music_team_host_user_id":"355","music_team_create_time":"1598528353","music_team_update_time":"1598528353","music_team_user_number":"1","music_team_status":"wait","user_list":["https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","https://tiantong-1259630769.image.myqcloud.com/static/sex1.png"]},{"music_team_id":"18","music_team_host_user_id":"353","music_team_create_time":"1598524572","music_team_update_time":"1598524572","music_team_user_number":"1","music_team_status":"wait","user_list":["https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","https://tiantong-1259630769.image.myqcloud.com/static/sex1.png"]},{"music_team_id":"11","music_team_host_user_id":"390","music_team_create_time":"1598433069","music_team_update_time":"1598433069","music_team_user_number":"1","music_team_status":"wait","user_list":["https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","https://tiantong-1259630769.image.myqcloud.com/static/sex1.png"]},{"music_team_id":"10","music_team_host_user_id":"396","music_team_create_time":"1598406533","music_team_update_time":"1598406533","music_team_user_number":"1","music_team_status":"wait","user_list":["https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","https://tiantong-1259630769.image.myqcloud.com/static/sex1.png"]},{"music_team_id":"9","music_team_host_user_id":"395","music_team_create_time":"1598406529","music_team_update_time":"1598406529","music_team_user_number":"1","music_team_status":"wait","user_list":["https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","https://tiantong-1259630769.image.myqcloud.com/static/sex1.png"]},{"music_team_id":"8","music_team_host_user_id":"400","music_team_create_time":"1598406511","music_team_update_time":"1598406511","music_team_user_number":"1","music_team_status":"wait","user_list":["https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","https://tiantong-1259630769.image.myqcloud.com/static/sex1.png"]},{"music_team_id":"7","music_team_host_user_id":"399","music_team_create_time":"1598406389","music_team_update_time":"1598406389","music_team_user_number":"1","music_team_status":"wait","user_list":["https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","https://tiantong-1259630769.image.myqcloud.com/static/sex1.png"]}]
     * r : 16.293048858643ms
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {

        private List<ListBean> list;
        private String rule_href;

        public String getRule_href() {
            return rule_href;
        }

        public void setRule_href(String rule_href) {
            this.rule_href = rule_href;
        }

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }
        public static class ListBean {
            /**
             * music_team_id : 19
             * music_team_host_user_id : 354
             * music_team_create_time : 1598528350
             * music_team_update_time : 1598528350
             * music_team_user_number : 2
             * music_team_status : wait
             * user_list : ["https://tiantong-1259630769.image.myqcloud.com/static/sex1.png","https://tiantong-1259630769.image.myqcloud.com/static/sex1.png"]
             */

            private String music_team_id;
            private String music_team_host_user_id;
            private String music_team_user_number;
            private String music_team_status;

            private String music_game_id;
            private String music_game_room_number;
            private String music_game_music_question_id;
            private String music_game_question_id;
            private String music_game_status;
            private List<String> user_list;

            public String getMusic_game_id() {
                return music_game_id;
            }

            public void setMusic_game_id(String music_game_id) {
                this.music_game_id = music_game_id;
            }

            public String getMusic_game_room_number() {
                return music_game_room_number;
            }

            public void setMusic_game_room_number(String music_game_room_number) {
                this.music_game_room_number = music_game_room_number;
            }

            public String getMusic_game_music_question_id() {
                return music_game_music_question_id;
            }

            public void setMusic_game_music_question_id(String music_game_music_question_id) {
                this.music_game_music_question_id = music_game_music_question_id;
            }

            public String getMusic_game_question_id() {
                return music_game_question_id;
            }

            public void setMusic_game_question_id(String music_game_question_id) {
                this.music_game_question_id = music_game_question_id;
            }

            public String getMusic_game_status() {
                return music_game_status;
            }

            public void setMusic_game_status(String music_game_status) {
                this.music_game_status = music_game_status;
            }

            public String getMusic_team_id() {
                return music_team_id;
            }

            public void setMusic_team_id(String music_team_id) {
                this.music_team_id = music_team_id;
            }

            public String getMusic_team_host_user_id() {
                return music_team_host_user_id;
            }

            public void setMusic_team_host_user_id(String music_team_host_user_id) {
                this.music_team_host_user_id = music_team_host_user_id;
            }

            public String getMusic_team_user_number() {
                return music_team_user_number;
            }

            public void setMusic_team_user_number(String music_team_user_number) {
                this.music_team_user_number = music_team_user_number;
            }

            public String getMusic_team_status() {
                return music_team_status;
            }

            public void setMusic_team_status(String music_team_status) {
                this.music_team_status = music_team_status;
            }

            public List<String> getUser_list() {
                return user_list;
            }

            public void setUser_list(List<String> user_list) {
                this.user_list = user_list;
            }
        }
    }


}
