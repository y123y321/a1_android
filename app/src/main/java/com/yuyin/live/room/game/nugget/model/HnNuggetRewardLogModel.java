package com.yuyin.live.room.game.nugget.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.text.TextUtils;
import android.widget.TextView;

import com.reslibrarytwo.model.BaseResponseModel;

import java.util.List;

public class HnNuggetRewardLogModel extends BaseResponseModel {


    /**
     * d : {"list":[{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"冰淇淋","gift_number":"97","gift_id":"150"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"孔明灯","gift_number":"2","gift_id":"158"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"我爱你","gift_number":"1","gift_id":"127"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"冰淇淋","gift_number":"98","gift_id":"150"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"孔明灯","gift_number":"1","gift_id":"158"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"爱心超跑","gift_number":"1","gift_id":"58"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"冰淇淋","gift_number":"98","gift_id":"150"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"孔明灯","gift_number":"1","gift_id":"158"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"爱心超跑","gift_number":"1","gift_id":"58"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"冰淇淋","gift_number":"90","gift_id":"150"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"桃花","gift_number":"9","gift_id":"114"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"玫瑰花盒","gift_number":"1","gift_id":"60"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"冰淇淋","gift_number":"99","gift_id":"150"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"跟我走","gift_number":"1","gift_id":"140"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"冰淇淋","gift_number":"96","gift_id":"150"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"孔明灯","gift_number":"3","gift_id":"158"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"没有PK值","gift_number":"1","gift_id":"153"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"冰淇淋","gift_number":"90","gift_id":"150"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"桃花","gift_number":"9","gift_id":"114"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"玫瑰花盒","gift_number":"1","gift_id":"60"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"冰淇淋","gift_number":"99","gift_id":"150"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"跟我走","gift_number":"1","gift_id":"140"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"冰淇淋","gift_number":"99","gift_id":"150"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"跟我走","gift_number":"1","gift_id":"140"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"冰淇淋","gift_number":"93","gift_id":"150"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"孔明灯","gift_number":"6","gift_id":"158"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"生日蛋糕","gift_number":"1","gift_id":"149"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"冰淇淋","gift_number":"97","gift_id":"150"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"孔明灯","gift_number":"2","gift_id":"158"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"我爱你","gift_number":"1","gift_id":"127"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"冰淇淋","gift_number":"97","gift_id":"150"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"孔明灯","gift_number":"2","gift_id":"158"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"我爱你","gift_number":"1","gift_id":"127"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"冰淇淋","gift_number":"82","gift_id":"150"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"桃花","gift_number":"10","gift_id":"114"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"孔明灯","gift_number":"7","gift_id":"158"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"我爱你","gift_number":"1","gift_id":"127"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"冰淇淋","gift_number":"99","gift_id":"150"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"跟我走","gift_number":"1","gift_id":"140"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"冰淇淋","gift_number":"93","gift_id":"150"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"孔明灯","gift_number":"6","gift_id":"158"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"生日蛋糕","gift_number":"1","gift_id":"149"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"冰淇淋","gift_number":"99","gift_id":"150"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"环游世界","gift_number":"1","gift_id":"50"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"冰淇淋","gift_number":"97","gift_id":"150"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"孔明灯","gift_number":"2","gift_id":"158"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"我爱你","gift_number":"1","gift_id":"127"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"冰淇淋","gift_number":"90","gift_id":"150"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"桃花","gift_number":"6","gift_id":"114"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"孔明灯","gift_number":"3","gift_id":"158"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"没有PK值","gift_number":"1","gift_id":"153"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"冰淇淋","gift_number":"99","gift_id":"150"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"跟我走","gift_number":"1","gift_id":"140"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"冰淇淋","gift_number":"9","gift_id":"150"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"招财猫","gift_number":"1","gift_id":"157"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"冰淇淋","gift_number":"1","gift_id":"150"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"桃花","gift_number":"9","gift_id":"114"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"冰淇淋","gift_number":"88","gift_id":"150"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"孔明灯","gift_number":"11","gift_id":"158"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"没有PK值","gift_number":"1","gift_id":"153"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"冰淇淋","gift_number":"96","gift_id":"150"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"孔明灯","gift_number":"3","gift_id":"158"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"没有PK值","gift_number":"1","gift_id":"153"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"冰淇淋","gift_number":"8","gift_id":"150"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"桃花","gift_number":"1","gift_id":"114"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"招财猫","gift_number":"1","gift_id":"157"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"冰淇淋","gift_number":"6","gift_id":"150"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"桃花","gift_number":"3","gift_id":"114"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"孔明灯","gift_number":"1","gift_id":"158"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"冰淇淋","gift_number":"8","gift_id":"150"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"桃花","gift_number":"1","gift_id":"114"},{"user_id":"429","user_nickname":"别偷我头像","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","gift_name":"孔明灯","gift_number":"1","gift_id":"158"}]}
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
             * user_id : 429
             * user_nickname : 别偷我头像
             * user_avatar : https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif
             * gift_name : 冰淇淋
             * gift_number : 97
             * gift_id : 150
             */

            private String user_id;
            private String user_nickname;
            private HnColorfulNicknameBean user_colorful_nickname;
            private String user_avatar;
            private String gift_name;
            private String gift_number;
            private String gift_id;

            public String getUser_id() {
                return user_id;
            }

            public void setUser_id(String user_id) {
                this.user_id = user_id;
            }

            public String getUser_nickname() {
                if (TextUtils.isEmpty(user_nickname)){
                    return "";
                }
                if (user_nickname.length() > 5){
                    String substring = user_nickname.substring(0, 5);
                    return substring + "...";
                }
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

            public String getUser_avatar() {
                return user_avatar;
            }

            public void setUser_avatar(String user_avatar) {
                this.user_avatar = user_avatar;
            }

            public String getGift_name() {
                if (TextUtils.isEmpty(gift_name)){
                    return "";
                }
                if (gift_name.length() > 4){
                    String substring = gift_name.substring(0, 4);
                    return substring + "...";
                }
                return gift_name;
            }

            public void setGift_name(String gift_name) {
                this.gift_name = gift_name;
            }

            public String getGift_number() {
                return gift_number;
            }

            public void setGift_number(String gift_number) {
                this.gift_number = gift_number;
            }

            public String getGift_id() {
                return gift_id;
            }

            public void setGift_id(String gift_id) {
                this.gift_id = gift_id;
            }
        }
    }
}
