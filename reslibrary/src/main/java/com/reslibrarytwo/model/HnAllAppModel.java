package com.reslibrarytwo.model;

import java.util.List;

/**
 */

public class HnAllAppModel extends BaseResponseModel {
    /**
     * d : {"app_list":[],"message":[{"title":"永久注销，无法登录","content":"账号一旦注销，无法登录，且会解除第三方账号的绑定关系"}]}
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {

        private List<MessageBean> message;


        public List<MessageBean> getMessage() {
            return message;
        }

        public void setMessage(List<MessageBean> message) {
            this.message = message;
        }

        public static class MessageBean {
            /**
             * title : 永久注销，无法登录
             * content : 账号一旦注销，无法登录，且会解除第三方账号的绑定关系
             */

            private String title;
            private String content;

            public String getTitle() {
                return title;
            }

            public void setTitle(String title) {
                this.title = title;
            }

            public String getContent() {
                return content;
            }

            public void setContent(String content) {
                this.content = content;
            }
        }
    }

    /**
     {"c":0,"m":"请求成功","d":{"app_list":[],"message":[{"title":"永久注销，无法登录","content":"账号一旦注销，无法登录，且会解除第三方账号的绑定关系"}]},"t":"1606380088","r":"3.8249492645264ms"}
     */


}
