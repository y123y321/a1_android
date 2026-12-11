package com.yuyin.live.room.game.turntable.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

import com.reslibrarytwo.model.BaseResponseModel;

import org.w3c.dom.Text;

import java.util.List;

public class HnTurntableExchangeShopModel extends BaseResponseModel {


    /**
     * d : {"oUserStatProfile":{"user_id":"278","user_gift_patch":"0","user_ornament_patch":"0"},"giftPatchData":[{"gift_patch_id":"5","gift_patch_number":"38663","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20200430/1588247451774233.png","gift_name":"麦霸","gift_coin":"888"},{"gift_patch_id":"6","gift_patch_number":"20262","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20200701/1593600611330540.png","gift_name":"欣恋之匣","gift_coin":"666"},{"gift_patch_id":"7","gift_patch_number":"9836","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20200206/1580973780131064.png","gift_name":"口罩","gift_coin":"300"},{"gift_patch_id":"11","gift_patch_number":"3865","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20191121/1574320875304178.png","gift_name":"一生一世","gift_coin":"13140"},{"gift_patch_id":"8","gift_patch_number":"30","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20200701/1593601442903475.png","gift_name":"梦幻城堡","gift_coin":"28888"}],"ornamentPatchData":[{"ornament_patch_id":"7","ornament_patch_number":"20","ornament_name":"财神帽","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20200117/1579242727825405.jpg","ornament_sale_coin":"1666"},{"ornament_patch_id":"8","ornament_patch_number":"20","ornament_name":"最佳男友","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20200213/1581564886174658.jpg","ornament_sale_coin":"2999"},{"ornament_patch_id":"11","ornament_patch_number":"10","ornament_name":"蓝色保时捷911","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20191104/1572836173951718.png","ornament_sale_coin":"9000"},{"ornament_patch_id":"13","ornament_patch_number":"8","ornament_name":"2020","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20200102/1577930691490877.png","ornament_sale_coin":"500000"},{"ornament_patch_id":"12","ornament_patch_number":"5","ornament_name":"南瓜车","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20191104/1572836388907412.png","ornament_sale_coin":"99999"},{"ornament_patch_id":"16","ornament_patch_number":"4","ornament_name":"南瓜车（7天）","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20191104/1572836388907412.png","ornament_sale_coin":"99999"},{"ornament_patch_id":"15","ornament_patch_number":"3","ornament_name":"电音","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20191104/1572835728774998.png","ornament_sale_coin":"1888"},{"ornament_patch_id":"6","ornament_patch_number":"2","ornament_name":"蓝色保时捷（7天）","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20191104/1572836173951718.png","ornament_sale_coin":"88888"},{"ornament_patch_id":"10","ornament_patch_number":"2","ornament_name":"黄色法拉利（7天）","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20200311/1583893064597453.png","ornament_sale_coin":"99999"},{"ornament_patch_id":"9","ornament_patch_number":"2","ornament_name":"炫彩琉晶（紫）","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20200117/1579234912732989.jpg","ornament_sale_coin":"1999"}]}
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
         * oUserStatProfile : {"user_id":"278","user_gift_patch":"0","user_ornament_patch":"0"}
         * giftPatchData : [{"gift_patch_id":"5","gift_patch_number":"38663","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20200430/1588247451774233.png","gift_name":"麦霸","gift_coin":"888"},{"gift_patch_id":"6","gift_patch_number":"20262","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20200701/1593600611330540.png","gift_name":"欣恋之匣","gift_coin":"666"},{"gift_patch_id":"7","gift_patch_number":"9836","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20200206/1580973780131064.png","gift_name":"口罩","gift_coin":"300"},{"gift_patch_id":"11","gift_patch_number":"3865","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20191121/1574320875304178.png","gift_name":"一生一世","gift_coin":"13140"},{"gift_patch_id":"8","gift_patch_number":"30","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20200701/1593601442903475.png","gift_name":"梦幻城堡","gift_coin":"28888"}]
         * ornamentPatchData : [{"ornament_patch_id":"7","ornament_patch_number":"20","ornament_name":"财神帽","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20200117/1579242727825405.jpg","ornament_sale_coin":"1666"},{"ornament_patch_id":"8","ornament_patch_number":"20","ornament_name":"最佳男友","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20200213/1581564886174658.jpg","ornament_sale_coin":"2999"},{"ornament_patch_id":"11","ornament_patch_number":"10","ornament_name":"蓝色保时捷911","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20191104/1572836173951718.png","ornament_sale_coin":"9000"},{"ornament_patch_id":"13","ornament_patch_number":"8","ornament_name":"2020","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20200102/1577930691490877.png","ornament_sale_coin":"500000"},{"ornament_patch_id":"12","ornament_patch_number":"5","ornament_name":"南瓜车","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20191104/1572836388907412.png","ornament_sale_coin":"99999"},{"ornament_patch_id":"16","ornament_patch_number":"4","ornament_name":"南瓜车（7天）","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20191104/1572836388907412.png","ornament_sale_coin":"99999"},{"ornament_patch_id":"15","ornament_patch_number":"3","ornament_name":"电音","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20191104/1572835728774998.png","ornament_sale_coin":"1888"},{"ornament_patch_id":"6","ornament_patch_number":"2","ornament_name":"蓝色保时捷（7天）","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20191104/1572836173951718.png","ornament_sale_coin":"88888"},{"ornament_patch_id":"10","ornament_patch_number":"2","ornament_name":"黄色法拉利（7天）","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20200311/1583893064597453.png","ornament_sale_coin":"99999"},{"ornament_patch_id":"9","ornament_patch_number":"2","ornament_name":"炫彩琉晶（紫）","ornament_static_img":"https://tiantong-1259630769.image.myqcloud.com/image/20200117/1579234912732989.jpg","ornament_sale_coin":"1999"}]
         */

        private OUserStatProfileBean oUserStatProfile;
        private List<GiftPatchDataBean> giftPatchData;
        private List<GiftPatchDataBean> ornamentPatchData;

        public OUserStatProfileBean getOUserStatProfile() {
            return oUserStatProfile;
        }

        public void setOUserStatProfile(OUserStatProfileBean oUserStatProfile) {
            this.oUserStatProfile = oUserStatProfile;
        }

        public List<GiftPatchDataBean> getGiftPatchData() {
            return giftPatchData;
        }

        public void setGiftPatchData(List<GiftPatchDataBean> giftPatchData) {
            this.giftPatchData = giftPatchData;
        }

        public List<GiftPatchDataBean> getOrnamentPatchData() {
            return ornamentPatchData;
        }

        public void setOrnamentPatchData(List<GiftPatchDataBean> ornamentPatchData) {
            this.ornamentPatchData = ornamentPatchData;
        }

        public static class OUserStatProfileBean {
            /**
             * user_id : 278
             * user_gift_patch : 0
             * user_ornament_patch : 0
             */

            private String user_id;
            private String user_gift_patch;
            private String user_ornament_patch;

            public String getUser_id() {
                return user_id;
            }

            public void setUser_id(String user_id) {
                this.user_id = user_id;
            }

            public String getUser_gift_patch() {
                if (TextUtils.isEmpty(user_gift_patch)){
                    user_gift_patch = "0";
                }
                return user_gift_patch;
            }

            public void setUser_gift_patch(String user_gift_patch) {
                this.user_gift_patch = user_gift_patch;
            }

            public String getUser_ornament_patch() {
                if (TextUtils.isEmpty(user_ornament_patch)){
                    user_ornament_patch = "0";
                }
                return user_ornament_patch;
            }

            public void setUser_ornament_patch(String user_ornament_patch) {
                this.user_ornament_patch = user_ornament_patch;
            }
        }

        public static class GiftPatchDataBean implements Parcelable {
            /**
             * gift_patch_id : 5
             * gift_patch_number : 38663
             * gift_logo : https://tiantong-1259630769.image.myqcloud.com/image/20200430/1588247451774233.png
             * gift_name : 麦霸
             * gift_coin : 888
             */

            private String patch_id;
            private String patch_number;
            private String patch_logo;
            private String patch_name;
            private String patch_coin;

            protected GiftPatchDataBean(Parcel in) {
                patch_id = in.readString();
                patch_number = in.readString();
                patch_logo = in.readString();
                patch_name = in.readString();
                patch_coin = in.readString();
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(patch_id);
                dest.writeString(patch_number);
                dest.writeString(patch_logo);
                dest.writeString(patch_name);
                dest.writeString(patch_coin);
            }

            @Override
            public int describeContents() {
                return 0;
            }

            public static final Creator<GiftPatchDataBean> CREATOR = new Creator<GiftPatchDataBean>() {
                @Override
                public GiftPatchDataBean createFromParcel(Parcel in) {
                    return new GiftPatchDataBean(in);
                }

                @Override
                public GiftPatchDataBean[] newArray(int size) {
                    return new GiftPatchDataBean[size];
                }
            };

            public String getPatch_id() {
                return patch_id;
            }

            public void setPatch_id(String patch_id) {
                this.patch_id = patch_id;
            }

            public String getPatch_number() {
                if (TextUtils.isEmpty(patch_number)){
                    patch_number = "0";
                }
                return patch_number;
            }

            public void setPatch_number(String patch_number) {
                this.patch_number = patch_number;
            }

            public String getPatch_logo() {
                return patch_logo;
            }

            public void setPatch_logo(String patch_logo) {
                this.patch_logo = patch_logo;
            }

            public String getPatch_name() {
                return patch_name;
            }

            public void setPatch_name(String patch_name) {
                this.patch_name = patch_name;
            }

            public String getPatch_coin() {
                return patch_coin;
            }

            public void setPatch_coin(String patch_coin) {
                this.patch_coin = patch_coin;
            }
        }
    }
}
