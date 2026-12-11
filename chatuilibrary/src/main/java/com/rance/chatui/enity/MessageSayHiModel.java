package com.rance.chatui.enity;

import com.reslibrarytwo.model.BaseResponseModel;

import java.util.List;

public class MessageSayHiModel extends BaseResponseModel {


    /**
     * d : {"list":[{"say_hi_content":"你好小哥哥/小姐姐，通用的。"},{"say_hi_content":"你好小哥哥/小姐姐，男发男女"},{"say_hi_content":"你好兄弟，男发男"},{"say_hi_content":"你一定是个小可爱，好想认识你"},{"say_hi_content":"赌球总会有输赢的，我想你一定会赢"},{"say_hi_content":"ε=(´ο｀*)))唉，你的东西掉了"},{"say_hi_content":"好听好听好听"}]}
     * r : 19.38009262085ms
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

        public List<ListBean> getList() {
            return list;
        }

        public void setList(List<ListBean> list) {
            this.list = list;
        }

        public static class ListBean {
            /**
             * say_hi_content : 你好小哥哥/小姐姐，通用的。
             */

            private String say_hi_content;

            public String getSay_hi_content() {
                return say_hi_content;
            }

            public void setSay_hi_content(String say_hi_content) {
                this.say_hi_content = say_hi_content;
            }
        }
    }
}
