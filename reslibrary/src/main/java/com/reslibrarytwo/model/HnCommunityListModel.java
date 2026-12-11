package com.reslibrarytwo.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.reslibrarytwo.bean.HnUserBubbleBean;
import com.reslibrarytwo.model.BaseResponseModel;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 */

public class HnCommunityListModel extends BaseResponseModel {
    // 'word(纯文字)', 'image(图文)', 'video(视频文字)'
    public static final String CommunityWord = "word";
    public static final String CommunityImage = "image";
    public static final String CommunityVideo = "video";
    public static final String CommunityVoice = "voice";


    public static final int CommunityWordType = 0;
    public static final int CommunityImageType = 1;
    public static final int CommunityVideoType = 2;
    public static final int CommunityVoiceType = 3;

    /**
     * d : {"items":[{"short_posts_id":"1","user_id":"318","user_avatar":"http://thirdqq.qlogo.cn/qqapp/1107915107/63F3F098E6FAC4B5C210CA2458C66BE6/100","user_nickname":"渐入佳境","user_member_expire_time":"0","user_level":"1","user_sex":"2","create_time":"1546412208","short_posts_position":"深圳","short_posts_word":"美女美女","short_posts_images":"https://lebolive-1255651273.image.myqcloud.com/image/2018/12/30/6656bb25f764335232179e893ff65afe,https://lebolive-1255651273.image.myqcloud.com/image/2018/12/28/1546006714328.png","short_posts_video":"","short_posts_type":"image","short_posts_watch_num":"0","short_posts_comment_num":"0","short_posts_gift_num":"0","short_posts_like_num":"0","short_posts_collect_num":"0","posts_like_id":"0"}],"page":1,"pagesize":20,"pagetotal":1,"total":1,"prev":1,"next":1}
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
         * items : [{"short_posts_id":"1","user_id":"318","user_avatar":"http://thirdqq.qlogo.cn/qqapp/1107915107/63F3F098E6FAC4B5C210CA2458C66BE6/100","user_nickname":"渐入佳境","user_member_expire_time":"0","user_level":"1","user_sex":"2","create_time":"1546412208","short_posts_position":"深圳","short_posts_word":"美女美女","short_posts_images":"https://lebolive-1255651273.image.myqcloud.com/image/2018/12/30/6656bb25f764335232179e893ff65afe,https://lebolive-1255651273.image.myqcloud.com/image/2018/12/28/1546006714328.png","short_posts_video":"","short_posts_type":"image","short_posts_watch_num":"0","short_posts_comment_num":"0","short_posts_gift_num":"0","short_posts_like_num":"0","short_posts_collect_num":"0","posts_like_id":"0"}]
         * page : 1
         * pagesize : 20
         * pagetotal : 1
         * total : 1
         * prev : 1
         * next : 1
         */

        private int page;
        private int pagesize;
        private int pagetotal;
        private int total;
        private int prev;
        private int next;
        private List<ItemsBean> items;

        public int getPage() {
            return page;
        }

        public void setPage(int page) {
            this.page = page;
        }

        public int getPagesize() {
            return pagesize;
        }

        public void setPagesize(int pagesize) {
            this.pagesize = pagesize;
        }

        public int getPagetotal() {
            return pagetotal;
        }

        public void setPagetotal(int pagetotal) {
            this.pagetotal = pagetotal;
        }

        public int getTotal() {
            return total;
        }

        public void setTotal(int total) {
            this.total = total;
        }

        public int getPrev() {
            return prev;
        }

        public void setPrev(int prev) {
            this.prev = prev;
        }

        public int getNext() {
            return next;
        }

        public void setNext(int next) {
            this.next = next;
        }

        public List<ItemsBean> getItems() {
            return items;
        }

        public void setItems(List<ItemsBean> items) {
            this.items = items;
        }

        public static class ItemsBean implements Serializable, MultiItemEntity {
            /**
             * short_posts_id : 1
             * user_id : 318
             * user_avatar : http://thirdqq.qlogo.cn/qqapp/1107915107/63F3F098E6FAC4B5C210CA2458C66BE6/100
             * user_nickname : 渐入佳境
             * user_member_expire_time : 0
             * user_level : 1
             * user_sex : 2
             * create_time : 1546412208
             * short_posts_position : 深圳
             * short_posts_word : 美女美女
             * short_posts_images : https://lebolive-1255651273.image.myqcloud.com/image/2018/12/30/6656bb25f764335232179e893ff65afe,https://lebolive-1255651273.image.myqcloud.com/image/2018/12/28/1546006714328.png
             * short_posts_video :
             * short_posts_type : image
             * short_posts_watch_num : 0
             * short_posts_comment_num : 0
             * short_posts_gift_num : 0
             * short_posts_like_num : 0
             * short_posts_collect_num : 0
             * posts_like_id : 0
             */

            private String short_posts_id;
            private String user_id;

            private String user_avatar;
            private String user_birth;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_member_expire_time;
            private String user_is_member;
            private String user_nobility_source;
            private String user_rich_level;
            private String user_charm_level;
            private String user_number;
            private String user_gender;
            private String create_time;
            private String short_posts_selection_time;
            private String short_posts_update_time;
            private String short_posts_position;
            private String short_posts_word;
            private String short_posts_images;
            private String short_posts_video;
            private String short_posts_type;// 'word(纯文字)', 'image(图文)', 'video(视频文字)'
            private int short_posts_watch_num;
            private int short_posts_comment_num;
            private int short_posts_gift_num;
            private int short_posts_like_num;
            private int short_posts_collect_num;
            private String posts_like_id;
            private int content_state = -1;
            private String short_posts_is_top;//是否为置顶允许值: 'Y', 'N'
            private String user_is_superadmin;//Y为官方发布
            private String user_enter_room_id;//用户进入的房间ID

            private String short_posts_voice_url;
            private String short_posts_media_duration;

            private String user_online_flg;
            private String is_like_user;
            private String user_frame_source;
            private String user_avatar_frame_svga;
            private String short_posts_is_selection;//Y=精选，N=未精选
            private HnUserBubbleBean user_bubble_info;
            private List<TagBean> tag;
            private String is_last_month_super_user;

            private String short_posts_mood_icon;//动态心情图标地址
            private String short_posts_mood_word;//动态心情文案

            public String getUser_avatar_frame_svga() {
                return user_avatar_frame_svga;
            }

            public void setUser_avatar_frame_svga(String user_avatar_frame_svga) {
                this.user_avatar_frame_svga = user_avatar_frame_svga;
            }

            public String getShort_posts_mood_icon() {
                return short_posts_mood_icon;
            }

            public void setShort_posts_mood_icon(String short_posts_mood_icon) {
                this.short_posts_mood_icon = short_posts_mood_icon;
            }

            public String getShort_posts_mood_word() {
                return short_posts_mood_word;
            }

            public void setShort_posts_mood_word(String short_posts_mood_word) {
                this.short_posts_mood_word = short_posts_mood_word;
            }

            public String getIs_last_month_super_user() {
                return is_last_month_super_user;
            }

            public void setIs_last_month_super_user(String is_last_month_super_user) {
                this.is_last_month_super_user = is_last_month_super_user;
            }

            public String getShort_posts_is_selection() {
                return short_posts_is_selection;
            }

            public void setShort_posts_is_selection(String short_posts_is_selection) {
                this.short_posts_is_selection = short_posts_is_selection;
            }

            public String getShort_posts_update_time() {
                return short_posts_update_time;
            }

            public void setShort_posts_update_time(String short_posts_update_time) {
                this.short_posts_update_time = short_posts_update_time;
            }

            public List<TagBean> getTag() {
                return tag;
            }

            public void setTag(List<TagBean> tag) {
                this.tag = tag;
            }


            public String getIs_like_user() {
                return is_like_user;
            }

            public String getShort_posts_selection_time() {
                return short_posts_selection_time;
            }

            public void setShort_posts_selection_time(String short_posts_selection_time) {
                this.short_posts_selection_time = short_posts_selection_time;
            }

            public void setIs_like_user(String is_like_user) {
                this.is_like_user = is_like_user;
            }

            public String getUser_nobility_source() {
                return user_nobility_source;
            }

            public void setUser_nobility_source(String user_nobility_source) {
                this.user_nobility_source = user_nobility_source;
            }

            public String getUser_online_flg() {
                return user_online_flg;
            }

            public void setUser_online_flg(String user_online_flg) {
                this.user_online_flg = user_online_flg;
            }

            public HnUserBubbleBean getUser_bubble_info() {
                return user_bubble_info;
            }

            public void setUser_bubble_info(HnUserBubbleBean user_bubble_info) {
                this.user_bubble_info = user_bubble_info;
            }

            public String getUser_frame_source() {
                return user_frame_source;
            }

            public void setUser_frame_source(String user_frame_source) {
                this.user_frame_source = user_frame_source;
            }


            public String getShort_posts_voice_url() {
                return short_posts_voice_url;
            }

            public void setShort_posts_voice_url(String short_posts_voice_url) {
                this.short_posts_voice_url = short_posts_voice_url;
            }

            public String getShort_posts_media_duration() {
                return short_posts_media_duration;
            }

            public void setShort_posts_media_duration(String short_posts_media_duration) {
                this.short_posts_media_duration = short_posts_media_duration;
            }

            public String getUser_enter_room_id() {
                return user_enter_room_id;
            }

            public void setUser_enter_room_id(String user_enter_room_id) {
                this.user_enter_room_id = user_enter_room_id;
            }

            public String getUser_number() {
                return user_number;
            }

            public void setUser_number(String user_number) {
                this.user_number = user_number;
            }

            public String getUser_is_superadmin() {
                return user_is_superadmin;
            }

            public void setUser_is_superadmin(String user_is_superadmin) {
                this.user_is_superadmin = user_is_superadmin;
            }

            public String getShort_posts_is_top() {
                return short_posts_is_top;
            }

            public void setShort_posts_is_top(String short_posts_is_top) {
                this.short_posts_is_top = short_posts_is_top;
            }

            public int getContent_state() {
                if (content_state == 0) return -1;
                return content_state;
            }

            public void setContent_state(int content_state) {
                this.content_state = content_state;
            }

            public String getUser_birth() {
                return user_birth;
            }

            public void setUser_birth(String user_birth) {
                this.user_birth = user_birth;
            }

            public String getShort_posts_id() {
                return short_posts_id;
            }

            public void setShort_posts_id(String short_posts_id) {
                this.short_posts_id = short_posts_id;
            }

            public String getUser_is_member() {
                return user_is_member;
            }

            public void setUser_is_member(String user_is_member) {
                this.user_is_member = user_is_member;
            }

            public String getUser_id() {
                return user_id;
            }

            public void setUser_id(String user_id) {
                this.user_id = user_id;
            }

            public String getUser_avatar() {
                return user_avatar;
            }

            public void setUser_avatar(String user_avatar) {
                this.user_avatar = user_avatar;
            }

            public String getUser_nickname() {
                return user_nickname;
            }

            public void setUser_nickname(String user_nickname) {
                this.user_nickname = user_nickname;
            }

            public HnColorfulNicknameBean getUser_colorful_nickname() {
                return user_colorful_nickname;
            }

            public void setUser_colorful_nickname(HnColorfulNicknameBean user_colorful_nickname) {
                this.user_colorful_nickname = user_colorful_nickname;
            }

            public String getUser_member_expire_time() {
                return user_member_expire_time;
            }

            public void setUser_member_expire_time(String user_member_expire_time) {
                this.user_member_expire_time = user_member_expire_time;
            }

            public String getUser_rich_level() {
                return user_rich_level;
            }

            public void setUser_rich_level(String user_rich_level) {
                this.user_rich_level = user_rich_level;
            }

            public String getUser_charm_level() {
                return user_charm_level;
            }

            public void setUser_charm_level(String user_charm_level) {
                this.user_charm_level = user_charm_level;
            }

            public String getUser_gender() {
                return user_gender;
            }

            public void setUser_gender(String user_gender) {
                this.user_gender = user_gender;
            }

            public String getCreate_time() {
                return create_time;
            }

            public void setCreate_time(String create_time) {
                this.create_time = create_time;
            }

            public String getShort_posts_position() {
                return short_posts_position;
            }

            public void setShort_posts_position(String short_posts_position) {
                this.short_posts_position = short_posts_position;
            }

            public String getShort_posts_word() {
                return short_posts_word;
            }

            public void setShort_posts_word(String short_posts_word) {
                this.short_posts_word = short_posts_word;
            }

            public String getShort_posts_images() {
                return short_posts_images;
            }

            public List<String> getShort_posts_images_list() {
                String[] split = getShort_posts_images().split(",");
                List<String> mImageData = Arrays.asList(split);
                split = null;
                return mImageData;
            }

            public List<String> getShort_posts_images_list_show() {
                String[] split = getShort_posts_images().split(",");
                if (split == null || split.length < 1) {
                    split = null;
                    return null;
                }
                List<String> mImageData = new ArrayList<String>();
                mImageData.addAll(Arrays.asList(split));
                if (mImageData.size() == 4) mImageData.add(2, "empty");
                split = null;
                return mImageData;
            }

            public void setShort_posts_images(String short_posts_images) {
                this.short_posts_images = short_posts_images;
            }

            public String getShort_posts_video() {
                return short_posts_video;
            }

            public void setShort_posts_video(String short_posts_video) {
                this.short_posts_video = short_posts_video;
            }

            public String getShort_posts_type() {
                return short_posts_type;
            }

            public void setShort_posts_type(String short_posts_type) {
                this.short_posts_type = short_posts_type;
            }

            public int getShort_posts_watch_num() {
                return short_posts_watch_num;
            }

            public void setShort_posts_watch_num(int short_posts_watch_num) {
                this.short_posts_watch_num = short_posts_watch_num;
            }

            public int getShort_posts_comment_num() {
                return short_posts_comment_num;
            }

            public void setShort_posts_comment_num(int short_posts_comment_num) {
                this.short_posts_comment_num = short_posts_comment_num;
            }

            public int getShort_posts_gift_num() {
                return short_posts_gift_num;
            }

            public void setShort_posts_gift_num(int short_posts_gift_num) {
                this.short_posts_gift_num = short_posts_gift_num;
            }

            public int getShort_posts_like_num() {
                return short_posts_like_num;
            }

            public void setShort_posts_like_num(int short_posts_like_num) {
                this.short_posts_like_num = short_posts_like_num;
            }

            public int getShort_posts_collect_num() {
                return short_posts_collect_num;
            }

            public void setShort_posts_collect_num(int short_posts_collect_num) {
                this.short_posts_collect_num = short_posts_collect_num;
            }

            public String getPosts_like_id() {
                return posts_like_id;
            }

            public void setPosts_like_id(String posts_like_id) {
                this.posts_like_id = posts_like_id;
            }

            @Override
            public int getItemType() {
                if (CommunityWord.equals(getShort_posts_type())) {
                    return CommunityWordType;
                } else if (CommunityImage.equals(getShort_posts_type())) {
                    return CommunityImageType;
                } else if (CommunityVideo.equals(getShort_posts_type())) {
                    return CommunityVideoType;
                } else if (CommunityVoice.equals(getShort_posts_type())) {
                    return CommunityVoiceType;
                } else {
                    return CommunityWordType;
                }
            }

            public static class TagBean implements Serializable {
                private String short_posts_tag_text;
                private String short_posts_tag_id;

                public String getShort_posts_tag_text() {
                    return short_posts_tag_text;
                }

                public void setShort_posts_tag_text(String short_posts_tag_text) {
                    this.short_posts_tag_text = short_posts_tag_text;
                }

                public String getShort_posts_tag_id() {
                    return short_posts_tag_id;
                }

                public void setShort_posts_tag_id(String short_posts_tag_id) {
                    this.short_posts_tag_id = short_posts_tag_id;
                }
            }
        }
    }
}
