package com.reslibrarytwo.model;

import java.io.Serializable;
import java.util.List;

/**
 * Banner类
 */

public class HnBannerModel extends BaseResponseModel {
    //允许值: "externally(外链),inviteFriend(邀请好友),recharge(充值),todaySignIn(签到),download(直接下载)"
    public static final String Externally="externally";
    public static final String InviteFriend="inviteFriend";
    public static final String Recharge="recharge";
    public static final String Room="room";
    public static final String call_technician = "call_technician";


    public static final String Room_Rand="rand_room";//随机进房
    public static final String TodaySignIn="todaySignIn";
    public static final String UserProfile="profile";
    public static final String SendPosts="send_posts";
    public static final String WebBack="web_back";//返回上一级
    public static final String WebBackWithShowTitle="web_back_with_show_title";//返回上一级并显示title
    public static final String UserDress="user_dress";
    public static final String Certificatio="certification";//主播认证
    public static final String AnchorCenter = "anchorCenter";//主播中心
    public static final String DynamicSquare ="dynamic_Square";//动态广场
    public static final String New_Market = "new_market";//萌新集市
    public static final String Party ="party";//玩柚页面
    public static final String Live_Room ="live_room";//直播间页面

    public static final String News ="news";//消息页面
    public static final String Invite_Dialog ="invite_dialog";//邀请弹窗
    public static final String Go_To_The_Wallet ="go_to_the_wallet";//去钱包
    public static final String Go_To_Knock_Money ="go_to_knock_money";//去提现
    public static final String Promotion_Income ="promotion_income";//推广收益
    public static final String MatchFriend="friend";//找朋友
    public static final String OnlineNewUserList="online_new_user_list";//在线萌新
    public static final String MusicGame="music_game";//抢唱
    public static final String Rob_Sing ="rob_sing";//抢唱大厅
    public static final String Skill="skill";//技能全部
    public static final String Skill_Item="skill_item";//技能单个
    public static final String Party_Room="party_room";//技能单个
    public static final String Banner_Org = "guild";//随机进房

    public static final String FeedBack="feed_back";//意见反馈
    public static final String REalName = "REalName";//意见反馈

    /**
     * d : {"carousel":[{"carousel_id":"12","carousel_url":"https://lebolive-1255651273.image.myqcloud.com/image/20180612/1528795861401611.jpg","carousel_href":"https://b.eqxiu.com/s/8LZ3LPT8?from=sqq","carousel_target_type":"externally"}]}
     * t : 1537242758
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }


    public static class DBean {
        private List<CarouselBean> carousel;
        private String svga_bg;

        public String getSvga_bg() {
            return svga_bg;
        }

        public void setSvga_bg(String svga_bg) {
            this.svga_bg = svga_bg;
        }

        public List<CarouselBean> getCarousel() {
            return carousel;
        }

        public void setCarousel(List<CarouselBean> carousel) {
            this.carousel = carousel;
        }

        public static class CarouselBean implements Serializable {
            public CarouselBean() {
            }

            public CarouselBean(String carousel_url) {
                this.carousel_url = carousel_url;
            }

            /**
             * carousel_id : 12
             * carousel_url : https://lebolive-1255651273.image.myqcloud.com/image/20180612/1528795861401611.jpg
             * carousel_href : https://b.eqxiu.com/s/8LZ3LPT8?from=sqq
             * carousel_target_type : externally
             */

            private String carousel_id;
            private String carousel_url;
            private String carousel_href;
            private String carousel_target_type;
            private String share_flg;

            public String getShare_flg() {
                return share_flg;
            }

            public void setShare_flg(String share_flg) {
                this.share_flg = share_flg;
            }

            public String getCarousel_id() {
                return carousel_id;
            }

            public void setCarousel_id(String carousel_id) {
                this.carousel_id = carousel_id;
            }

            public String getCarousel_url() {
                return carousel_url;
            }

            public void setCarousel_url(String carousel_url) {
                this.carousel_url = carousel_url;
            }

            public String getCarousel_href() {
                return carousel_href;
            }

            public void setCarousel_href(String carousel_href) {
                this.carousel_href = carousel_href;
            }

            public String getCarousel_target_type() {
                return carousel_target_type;
            }

            public void setCarousel_target_type(String carousel_target_type) {
                this.carousel_target_type = carousel_target_type;
            }
        }
    }
}
