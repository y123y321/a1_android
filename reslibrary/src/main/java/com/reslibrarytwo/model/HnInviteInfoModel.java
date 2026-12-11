package com.reslibrarytwo.model;

import java.util.List;

/**
 */

public class HnInviteInfoModel extends BaseResponseModel {

    /**
     * d : {"activity_title":"一起赚现金","user_invite_total":"2","user_cash":"0.00","rule":[{"content":"邀请成功后，你可以永久获取好友充值金额的10%奖励，奖励以现金形式发放，可提现至支付宝，每个好友最多可为邀请者带来500元收益"},{"content":"可邀请的好友数量无上限，可获得的现金分享收益总额无上限"},{"content":"相同设备下载、注册、将视为同一用户，仅计为1次邀请，如发现恶意注册，将收回奖励"}],"share":{"title":"邀请好友","content":"邀请好友来一起玩吧","image":"http://static.greenlive.1booker.com/upload/image/20171122/1511316465443506.png","url":"http://dev.h5.yuyin-tv.com?invite_code=M66299"}}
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
         * activity_title : 一起赚现金
         * user_invite_total : 2
         * user_cash : 0.00
         * rule : [{"content":"邀请成功后，你可以永久获取好友充值金额的10%奖励，奖励以现金形式发放，可提现至支付宝，每个好友最多可为邀请者带来500元收益"},{"content":"可邀请的好友数量无上限，可获得的现金分享收益总额无上限"},{"content":"相同设备下载、注册、将视为同一用户，仅计为1次邀请，如发现恶意注册，将收回奖励"}]
         * share : {"title":"邀请好友","content":"邀请好友来一起玩吧","image":"http://static.greenlive.1booker.com/upload/image/20171122/1511316465443506.png","url":"http://dev.h5.yuyin-tv.com?invite_code=M66299"}
         */

        private String activity_title;
        private String user_invite_total;
        private String user_cash;
        private ShareBean share;
        private List<RuleBean> rule;

        public String getActivity_title() {
            return activity_title;
        }

        public void setActivity_title(String activity_title) {
            this.activity_title = activity_title;
        }

        public String getUser_invite_total() {
            return user_invite_total;
        }

        public void setUser_invite_total(String user_invite_total) {
            this.user_invite_total = user_invite_total;
        }

        public String getUser_cash() {
            return user_cash;
        }

        public void setUser_cash(String user_cash) {
            this.user_cash = user_cash;
        }

        public ShareBean getShare() {
            return share;
        }

        public void setShare(ShareBean share) {
            this.share = share;
        }

        public List<RuleBean> getRule() {
            return rule;
        }

        public void setRule(List<RuleBean> rule) {
            this.rule = rule;
        }

        public static class ShareBean {
            /**
             * title : 邀请好友
             * content : 邀请好友来一起玩吧
             * image : http://static.greenlive.1booker.com/upload/image/20171122/1511316465443506.png
             * url : http://dev.h5.yuyin-tv.com?invite_code=M66299
             */

            private String title;
            private String content;
            private String image;
            private String url;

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

            public String getImage() {
                return image;
            }

            public void setImage(String image) {
                this.image = image;
            }

            public String getUrl() {
                return url;
            }

            public void setUrl(String url) {
                this.url = url;
            }
        }

        public static class RuleBean {
            /**
             * content : 邀请成功后，你可以永久获取好友充值金额的10%奖励，奖励以现金形式发放，可提现至支付宝，每个好友最多可为邀请者带来500元收益
             */

            private String content;

            public String getContent() {
                return content;
            }

            public void setContent(String content) {
                this.content = content;
            }
        }
    }
}
