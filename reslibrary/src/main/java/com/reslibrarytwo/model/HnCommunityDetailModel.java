package com.reslibrarytwo.model;

import com.reslibrarytwo.model.BaseResponseModel;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 动态详情
 */

public class HnCommunityDetailModel extends BaseResponseModel {


    /**
     * d : {"posts_detail":{"user_id":"318","user_avatar":"http://thirdqq.qlogo.cn/qqapp/1107915107/63F3F098E6FAC4B5C210CA2458C66BE6/100","user_nickname":"渐入佳境","user_level":"1","user_member_expire_time":"0","user_sex":"2","create_time":"1546412208","short_posts_position":"深圳","short_posts_word":"美女美女","short_posts_images":"https://lebolive-1255651273.image.myqcloud.com/image/2018/12/30/6656bb25f764335232179e893ff65afe,https://lebolive-1255651273.image.myqcloud.com/image/2018/12/28/1546006714328.png","short_posts_video":"","short_posts_type":"image","short_posts_watch_num":"0","short_posts_comment_num":"1","short_posts_gift_num":"0","short_posts_like_num":"0","short_posts_collect_num":"0","posts_like_id":"0"},"gift_list":[{"user_id":"313","user_avatar":"http://thirdqq.qlogo.cn/qqapp/1106652113/9E3CD73EA8A959B6B2C44F9C7EA5FD27/100","user_nickname":"雨晴👄👄👄"}],"like_list":[{"user_id":"313","user_avatar":"http://thirdqq.qlogo.cn/qqapp/1106652113/9E3CD73EA8A959B6B2C44F9C7EA5FD27/100","user_nickname":"雨晴👄👄👄"}],"first_comment_page":{"items":[{"comment_id":"1","user_id":"313","user_avatar":"http://thirdqq.qlogo.cn/qqapp/1106652113/9E3CD73EA8A959B6B2C44F9C7EA5FD27/100","user_nickname":"雨晴👄👄👄","user_member_expire_time":"0","create_time":"1546426245","comment_content":"好贴","at_user_id":"317","at_user_nickname":"Dawn11261527320","user_level":"3","comment_like_num":"0","show_reply_user_id":"0","show_reply_content":"","show_reply_user_nickname":"","reply_num":"0","comment_like_id":"0"}],"page":1,"pagesize":20,"pagetotal":1,"total":1,"prev":1,"next":1},"is_like":"N","is_collect":"N","is_report":"N"}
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
         * posts_detail : {"user_id":"318","user_avatar":"http://thirdqq.qlogo.cn/qqapp/1107915107/63F3F098E6FAC4B5C210CA2458C66BE6/100","user_nickname":"渐入佳境","user_level":"1","user_member_expire_time":"0","user_sex":"2","create_time":"1546412208","short_posts_position":"深圳","short_posts_word":"美女美女","short_posts_images":"https://lebolive-1255651273.image.myqcloud.com/image/2018/12/30/6656bb25f764335232179e893ff65afe,https://lebolive-1255651273.image.myqcloud.com/image/2018/12/28/1546006714328.png","short_posts_video":"","short_posts_type":"image","short_posts_watch_num":"0","short_posts_comment_num":"1","short_posts_gift_num":"0","short_posts_like_num":"0","short_posts_collect_num":"0","posts_like_id":"0"}
         * gift_list : [{"user_id":"313","user_avatar":"http://thirdqq.qlogo.cn/qqapp/1106652113/9E3CD73EA8A959B6B2C44F9C7EA5FD27/100","user_nickname":"雨晴👄👄👄"}]
         * like_list : [{"user_id":"313","user_avatar":"http://thirdqq.qlogo.cn/qqapp/1106652113/9E3CD73EA8A959B6B2C44F9C7EA5FD27/100","user_nickname":"雨晴👄👄👄"}]
         * first_comment_page : {"items":[{"comment_id":"1","user_id":"313","user_avatar":"http://thirdqq.qlogo.cn/qqapp/1106652113/9E3CD73EA8A959B6B2C44F9C7EA5FD27/100","user_nickname":"雨晴👄👄👄","user_member_expire_time":"0","create_time":"1546426245","comment_content":"好贴","at_user_id":"317","at_user_nickname":"Dawn11261527320","user_level":"3","comment_like_num":"0","show_reply_user_id":"0","show_reply_content":"","show_reply_user_nickname":"","reply_num":"0","comment_like_id":"0"}],"page":1,"pagesize":20,"pagetotal":1,"total":1,"prev":1,"next":1}
         * is_like : N
         * is_collect : N
         * is_report : N
         */

        private HnCommunityListModel.DBean.ItemsBean posts_detail;
        private String is_like;
        private String is_like_user;
        private String is_collect;

        public String getIs_like_user() {
            return is_like_user;
        }

        public void setIs_like_user(String is_like_user) {
            this.is_like_user = is_like_user;
        }

        public HnCommunityListModel.DBean.ItemsBean getPosts_detail() {
            return posts_detail;
        }

        public void setPosts_detail(HnCommunityListModel.DBean.ItemsBean posts_detail) {
            this.posts_detail = posts_detail;
        }


        public String getIs_like() {
            return is_like;
        }

        public void setIs_like(String is_like) {
            this.is_like = is_like;
        }

        public String getIs_collect() {
            return is_collect;
        }

        public void setIs_collect(String is_collect) {
            this.is_collect = is_collect;
        }



    }
}
