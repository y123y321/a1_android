package com.reslibrarytwo.model;

import android.os.Parcel;
import android.os.Parcelable;

import java.util.ArrayList;
import java.util.List;

public class HnBroadCastConfigModel extends BaseResponseModel {


    /**
     * d : {"current_price":"500","unit_price":"500","incr":"500","user_coin":"100000050","desc":[{"title":"1.如何发送全服广播","content":"需要用户在房间，且在麦上才能发布广播，否则别人点击将找不到你哦~"},{"title":"2.全服广播","content":"用户可花费钻石发布广播，广播会置顶一段时间。当然其他用户也可以花费钻石顶掉他人的广播。广播发布成功后有10s的保护时间不会被顶掉，若无人发布新的广播，则广播会持续展示10分钟。如有，则被新的广播顶掉"},{"title":"3.不允许发送什么内容","content":"\n1）涉及色情淫秽的字眼，包括但不限于大秀、大x、接污、kp等\n\n2）推广第三方充值，代充、礼物交易等\n\n3）各类商业广告，一切影响正常运营的内容\n\n4）恶意灌水，无意义重复频繁刷屏的\n\n5）含有辱骂性字眼的内容，或者在广播上进行恶意谩骂的\n\n6）涉及赌博，包括但不限于暴富、接盘或涉及其他的赌博形象图标等\n\n7）涉及竞品平台，推广第三方平台的\n\n8）涉毒涉证内容\n\n9）散布不实谣言\n\n10）恶意抨击平台，辱骂官方的"},{"title":"若发布不当的言论及内容，官方将视情节严重的程度进行以下的处罚：","content":"\n1）警告：情节轻微的违规行为，官方进行警告（警告达3次或以上，将禁言、禁止发布广播等处罚）\n\n2）禁言：视其规则情节严重的程度，禁言1小时/半天/3天/7天或更长时间\n\n3）禁止发布全服广播：视其违规严重的程度，禁止1小时/半天/3天/7天或更长时间\n\n4）封号：视其违规情节严重的程度，封号短时间/长久\n\n5）封IP：情节特严重中，封禁IP处理"}]}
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
         * current_price : 500
         * unit_price : 500
         * incr : 500
         * user_coin : 100000050
         * desc : [{"title":"1.如何发送全服广播","content":"需要用户在房间，且在麦上才能发布广播，否则别人点击将找不到你哦~"},{"title":"2.全服广播","content":"用户可花费钻石发布广播，广播会置顶一段时间。当然其他用户也可以花费钻石顶掉他人的广播。广播发布成功后有10s的保护时间不会被顶掉，若无人发布新的广播，则广播会持续展示10分钟。如有，则被新的广播顶掉"},{"title":"3.不允许发送什么内容","content":"\n1）涉及色情淫秽的字眼，包括但不限于大秀、大x、接污、kp等\n\n2）推广第三方充值，代充、礼物交易等\n\n3）各类商业广告，一切影响正常运营的内容\n\n4）恶意灌水，无意义重复频繁刷屏的\n\n5）含有辱骂性字眼的内容，或者在广播上进行恶意谩骂的\n\n6）涉及赌博，包括但不限于暴富、接盘或涉及其他的赌博形象图标等\n\n7）涉及竞品平台，推广第三方平台的\n\n8）涉毒涉证内容\n\n9）散布不实谣言\n\n10）恶意抨击平台，辱骂官方的"},{"title":"若发布不当的言论及内容，官方将视情节严重的程度进行以下的处罚：","content":"\n1）警告：情节轻微的违规行为，官方进行警告（警告达3次或以上，将禁言、禁止发布广播等处罚）\n\n2）禁言：视其规则情节严重的程度，禁言1小时/半天/3天/7天或更长时间\n\n3）禁止发布全服广播：视其违规严重的程度，禁止1小时/半天/3天/7天或更长时间\n\n4）封号：视其违规情节严重的程度，封号短时间/长久\n\n5）封IP：情节特严重中，封禁IP处理"}]
         */

        private String current_price;
        private String unit_price;
        private String incr;
        private String user_coin;
        private String limit;//上限
        private String broadcast_coupon;//上限
        private String total_broadcast_coupon;//上限
        private ArrayList<DescBean> desc;

        public String getTotal_broadcast_coupon() {
            return total_broadcast_coupon;
        }

        public void setTotal_broadcast_coupon(String total_broadcast_coupon) {
            this.total_broadcast_coupon = total_broadcast_coupon;
        }

        public String getBroadcast_coupon() {
            return broadcast_coupon;
        }

        public void setBroadcast_coupon(String broadcast_coupon) {
            this.broadcast_coupon = broadcast_coupon;
        }

        public String getLimit() {
            return limit;
        }

        public void setLimit(String limit) {
            this.limit = limit;
        }

        public String getCurrent_price() {
            return current_price;
        }

        public void setCurrent_price(String current_price) {
            this.current_price = current_price;
        }

        public String getUnit_price() {
            return unit_price;
        }

        public void setUnit_price(String unit_price) {
            this.unit_price = unit_price;
        }

        public String getIncr() {
            return incr;
        }

        public void setIncr(String incr) {
            this.incr = incr;
        }

        public String getUser_coin() {
            return user_coin;
        }

        public void setUser_coin(String user_coin) {
            this.user_coin = user_coin;
        }

        public ArrayList<DescBean> getDesc() {
            return desc;
        }

        public void setDesc(ArrayList<DescBean> desc) {
            this.desc = desc;
        }

        public static class DescBean implements Parcelable {
            /**
             * title : 1.如何发送全服广播
             * content : 需要用户在房间，且在麦上才能发布广播，否则别人点击将找不到你哦~
             */

            private String title;
            private String content;

            protected DescBean(Parcel in) {
                title = in.readString();
                content = in.readString();
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(title);
                dest.writeString(content);
            }

            @Override
            public int describeContents() {
                return 0;
            }

            public static final Creator<DescBean> CREATOR = new Creator<DescBean>() {
                @Override
                public DescBean createFromParcel(Parcel in) {
                    return new DescBean(in);
                }

                @Override
                public DescBean[] newArray(int size) {
                    return new DescBean[size];
                }
            };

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
}
