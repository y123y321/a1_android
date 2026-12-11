package com.rance.chatui.enity;

import com.reslibrarytwo.model.BaseResponseModel;

import java.util.List;

public class EmojiCateEnity extends BaseResponseModel {


    /**
     * d : {"list":[{"expression_category_id":"1","expression_category_name":"小黄脸","expression_category_image":"https://tiantong-1259630769.image.myqcloud.com/image/20201117/1605616445453393.png","expression_category_sort":"1","expression_category_status":"0","expression_category_update_time":"0","expression_category_create_time":"0"},{"expression_category_id":"2","expression_category_name":"大白","expression_category_image":"https://tiantong-1259630769.image.myqcloud.com/image/20201117/1605616579553640.png","expression_category_sort":"2","expression_category_status":"0","expression_category_update_time":"1605616581","expression_category_create_time":"1605616581"},{"expression_category_id":"3","expression_category_name":"大白1","expression_category_image":"https://tiantong-1259630769.image.myqcloud.com/image/20201117/1605616579553640.png","expression_category_sort":"2","expression_category_status":"0","expression_category_update_time":"1605616581","expression_category_create_time":"1605616581"}]}
     * r : 301.35011672974ms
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
             * 分类Tab
             */
            private String expression_category_id;
            private String expression_category_name;
            private String expression_category_image;
            /**
             * item
             */
            private String expression_id;
            private String expression_name;
            private String expression_image;
            private String expression_gif_image;

            public String getExpression_id() {
                return expression_id;
            }

            public void setExpression_id(String expression_id) {
                this.expression_id = expression_id;
            }

            public String getExpression_name() {
                return expression_name;
            }

            public void setExpression_name(String expression_name) {
                this.expression_name = expression_name;
            }

            public String getExpression_image() {
                return expression_image;
            }

            public void setExpression_image(String expression_image) {
                this.expression_image = expression_image;
            }

            public String getExpression_gif_image() {
                return expression_gif_image;
            }

            public void setExpression_gif_image(String expression_gif_image) {
                this.expression_gif_image = expression_gif_image;
            }

            public String getExpression_category_id() {
                return expression_category_id;
            }

            public void setExpression_category_id(String expression_category_id) {
                this.expression_category_id = expression_category_id;
            }

            public String getExpression_category_name() {
                return expression_category_name;
            }

            public void setExpression_category_name(String expression_category_name) {
                this.expression_category_name = expression_category_name;
            }

            public String getExpression_category_image() {
                return expression_category_image;
            }

            public void setExpression_category_image(String expression_category_image) {
                this.expression_category_image = expression_category_image;
            }


        }
    }
}
