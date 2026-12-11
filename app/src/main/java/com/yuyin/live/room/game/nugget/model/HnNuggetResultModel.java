package com.yuyin.live.room.game.nugget.model;

import com.reslibrarytwo.bean.HnColorfulNicknameBean;

import android.os.Parcel;
import android.os.Parcelable;

import com.reslibrarytwo.model.BaseResponseModel;

import java.util.ArrayList;
import java.util.List;

public class HnNuggetResultModel extends BaseResponseModel {

    /**
     * d : {"gift":[{"gift_id":"60","gift_name":"玫瑰花盒","gift_coin":4888,"gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566184444823389.png","gift_number":"1"},{"gift_id":"114","gift_name":"桃花","gift_coin":4889,"gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20191107/1573129321450391.png","gift_number":"9"},{"gift_id":"150","gift_name":"冰淇淋","gift_coin":4890,"gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20210531/1622442137195645.png","gift_number":"90"}],"noticeSpecialGiftArr":[],"noticeGiftArr":[{"gift_id":"60","gift_name":"玫瑰花盒","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566184444823389.png","gift_coin":"4888","gift_number":"1"}],"shovel_number":409,"mining_change":"N","mining_flg":"mining_dream","mining_progress":330,"mining_value_config":1000,"msg_push_data":""}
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
         * gift : [{"gift_id":"60","gift_name":"玫瑰花盒","gift_coin":4888,"gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566184444823389.png","gift_number":"1"},{"gift_id":"114","gift_name":"桃花","gift_coin":4889,"gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20191107/1573129321450391.png","gift_number":"9"},{"gift_id":"150","gift_name":"冰淇淋","gift_coin":4890,"gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20210531/1622442137195645.png","gift_number":"90"}]
         * noticeSpecialGiftArr : []
         * noticeGiftArr : [{"gift_id":"60","gift_name":"玫瑰花盒","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566184444823389.png","gift_coin":"4888","gift_number":"1"}]
         * shovel_number : 409
         * mining_change : N
         * mining_flg : mining_dream
         * mining_progress : 330
         * mining_value_config : 1000
         * msg_push_data :
         */

        private ArrayList<GiftBean> gift;
        private int shovel_number;
        private ProgressPushDataBean progress_push_data;
        private GiftPushDataBean gift_push_data;

        public GiftPushDataBean getGift_push_data() {
            return gift_push_data;
        }

        public void setGift_push_data(GiftPushDataBean gift_push_data) {
            this.gift_push_data = gift_push_data;
        }

        public ProgressPushDataBean getProgress_push_data() {
            return progress_push_data;
        }

        public void setProgress_push_data(ProgressPushDataBean progress_push_data) {
            this.progress_push_data = progress_push_data;
        }

        public int getShovel_number() {
            return shovel_number;
        }

        public void setShovel_number(int shovel_number) {
            this.shovel_number = shovel_number;
        }

        public ArrayList<GiftBean> getGift() {
            return gift;
        }

        public void setGift(ArrayList<GiftBean> gift) {
            this.gift = gift;
        }

        public static class GiftBean implements Parcelable {
            /**
             * gift_id : 60
             * gift_name : 玫瑰花盒
             * gift_coin : 4888
             * gift_logo : https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566184444823389.png
             * gift_number : 1
             */

            private String gift_id;
            private String gift_name;
            private int gift_coin;
            private String gift_logo;
            private String gift_number;

            protected GiftBean(Parcel in) {
                gift_id = in.readString();
                gift_name = in.readString();
                gift_coin = in.readInt();
                gift_logo = in.readString();
                gift_number = in.readString();
            }

            @Override
            public void writeToParcel(Parcel dest, int flags) {
                dest.writeString(gift_id);
                dest.writeString(gift_name);
                dest.writeInt(gift_coin);
                dest.writeString(gift_logo);
                dest.writeString(gift_number);
            }

            @Override
            public int describeContents() {
                return 0;
            }

            public static final Creator<GiftBean> CREATOR = new Creator<GiftBean>() {
                @Override
                public GiftBean createFromParcel(Parcel in) {
                    return new GiftBean(in);
                }

                @Override
                public GiftBean[] newArray(int size) {
                    return new GiftBean[size];
                }
            };

            public String getGift_id() {
                return gift_id;
            }

            public void setGift_id(String gift_id) {
                this.gift_id = gift_id;
            }

            public String getGift_name() {
                return gift_name;
            }

            public void setGift_name(String gift_name) {
                this.gift_name = gift_name;
            }

            public int getGift_coin() {
                return gift_coin;
            }

            public void setGift_coin(int gift_coin) {
                this.gift_coin = gift_coin;
            }

            public String getGift_logo() {
                return gift_logo;
            }

            public void setGift_logo(String gift_logo) {
                this.gift_logo = gift_logo;
            }

            public String getGift_number() {
                return gift_number;
            }

            public void setGift_number(String gift_number) {
                this.gift_number = gift_number;
            }
        }

        public static class ProgressPushDataBean {


            /**
             * type : mining_change
             * msg : 矿池变更
             * data : {"mining_change":"N","mining_flg":"mining_lucky","mining_progress":130,"mining_value_config":"500"}
             */

            private String type;
            private String msg;
            private DataBean data;

            public String getType() {
                return type;
            }

            public void setType(String type) {
                this.type = type;
            }

            public String getMsg() {
                return msg;
            }

            public void setMsg(String msg) {
                this.msg = msg;
            }

            public DataBean getData() {
                return data;
            }

            public void setData(DataBean data) {
                this.data = data;
            }

            public static class DataBean {
                /**
                 * mining_change : N
                 * mining_flg : mining_lucky
                 * mining_progress : 130
                 * mining_value_config : 500
                 */

                private String mining_change;
                private String mining_flg;
                private int mining_progress;
                private int mining_value_config;

                public String getMining_change() {
                    return mining_change;
                }

                public void setMining_change(String mining_change) {
                    this.mining_change = mining_change;
                }

                public String getMining_flg() {
                    return mining_flg;
                }

                public void setMining_flg(String mining_flg) {
                    this.mining_flg = mining_flg;
                }

                public int getMining_progress() {
                    return mining_progress;
                }

                public void setMining_progress(int mining_progress) {
                    this.mining_progress = mining_progress;
                }

                public int getMining_value_config() {
                    return mining_value_config;
                }

                public void setMining_value_config(int mining_value_config) {
                    this.mining_value_config = mining_value_config;
                }
            }
        }

        public static class GiftPushDataBean {
            /**
             * type : mining_lucky_gift
             * msg :
             * data : {"fuser":{"user_id":"429","user_number":"66666666","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","user_avatar_frame":"0","user_charm_level":"58","user_rich_level":"56","user_nickname":"别偷我头像","user_is_member":"N","user_gender":"male","user_birth":"2008-01-1","user_show_new":"N","user_agent_category":"3","user_mount":"0","user_cp_flg":"","user_mount_name":"","user_mount_source":"","user_bubble":"0","user_bubble_source":"","user_frame_source":"","user_sound_wave_source":"","user_entrance_effects_source":"","user_title_source":"","user_nobility_source":"https://tiantong-1259630769.image.myqcloud.com/image/20200816/1597542949737984.png","user_nobility_level":"6"},"room_id":"109","gift_list":[{"gift_id":"127","gift_name":"我爱你","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566184523766520.png","gift_coin":"5200","gift_number":"1"}],"msg":"%notify_title% %nickname%在幸运矿场获得 %gift_name%（%coin_value%%coin_name%）"}
             */

            private String type;
            private String msg;
            private DataBean data;

            public String getType() {
                return type;
            }

            public void setType(String type) {
                this.type = type;
            }

            public String getMsg() {
                return msg;
            }

            public void setMsg(String msg) {
                this.msg = msg;
            }

            public DataBean getData() {
                return data;
            }

            public void setData(DataBean data) {
                this.data = data;
            }

            public static class DataBean {
                /**
                 * fuser : {"user_id":"429","user_number":"66666666","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif","user_avatar_frame":"0","user_charm_level":"58","user_rich_level":"56","user_nickname":"别偷我头像","user_is_member":"N","user_gender":"male","user_birth":"2008-01-1","user_show_new":"N","user_agent_category":"3","user_mount":"0","user_cp_flg":"","user_mount_name":"","user_mount_source":"","user_bubble":"0","user_bubble_source":"","user_frame_source":"","user_sound_wave_source":"","user_entrance_effects_source":"","user_title_source":"","user_nobility_source":"https://tiantong-1259630769.image.myqcloud.com/image/20200816/1597542949737984.png","user_nobility_level":"6"}
                 * room_id : 109
                 * gift_list : [{"gift_id":"127","gift_name":"我爱你","gift_logo":"https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566184523766520.png","gift_coin":"5200","gift_number":"1"}]
                 * msg : %notify_title% %nickname%在幸运矿场获得 %gift_name%（%coin_value%%coin_name%）
                 */

                private FuserBean fuser;
                private String room_id;
                private String msg;
                private List<GiftListBean> gift_list;

                public FuserBean getFuser() {
                    return fuser;
                }

                public void setFuser(FuserBean fuser) {
                    this.fuser = fuser;
                }

                public String getRoom_id() {
                    return room_id;
                }

                public void setRoom_id(String room_id) {
                    this.room_id = room_id;
                }

                public String getMsg() {
                    return msg;
                }

                public void setMsg(String msg) {
                    this.msg = msg;
                }

                public List<GiftListBean> getGift_list() {
                    return gift_list;
                }

                public void setGift_list(List<GiftListBean> gift_list) {
                    this.gift_list = gift_list;
                }

                public static class FuserBean {
                    /**
                     * user_id : 429
                     * user_number : 66666666
                     * user_avatar : https://tiantong-1259630769.image.myqcloud.com/image/2021/04/29/61356888c8.gif
                     * user_avatar_frame : 0
                     * user_charm_level : 58
                     * user_rich_level : 56
                     * user_nickname : 别偷我头像
                     * user_is_member : N
                     * user_gender : male
                     * user_birth : 2008-01-1
                     * user_show_new : N
                     * user_agent_category : 3
                     * user_mount : 0
                     * user_cp_flg :
                     * user_mount_name :
                     * user_mount_source :
                     * user_bubble : 0
                     * user_bubble_source :
                     * user_frame_source :
                     * user_sound_wave_source :
                     * user_entrance_effects_source :
                     * user_title_source :
                     * user_nobility_source : https://tiantong-1259630769.image.myqcloud.com/image/20200816/1597542949737984.png
                     * user_nobility_level : 6
                     */

                    private String user_id;
                    private String user_number;
                    private String user_avatar;
                    private String user_avatar_frame;
                    private String user_charm_level;
                    private String user_rich_level;
                    private String user_nickname;
                    private HnColorfulNicknameBean user_colorful_nickname;
                    private String user_is_member;
                    private String user_gender;
                    private String user_birth;
                    private String user_show_new;
                    private String user_agent_category;
                    private String user_mount;
                    private String user_cp_flg;
                    private String user_mount_name;
                    private String user_mount_source;
                    private String user_bubble;
                    private String user_bubble_source;
                    private String user_frame_source;
                    private String user_sound_wave_source;
                    private String user_entrance_effects_source;
                    private String user_title_source;
                    private String user_nobility_source;
                    private String user_nobility_level;

                    public String getUser_id() {
                        return user_id;
                    }

                    public void setUser_id(String user_id) {
                        this.user_id = user_id;
                    }

                    public String getUser_number() {
                        return user_number;
                    }

                    public void setUser_number(String user_number) {
                        this.user_number = user_number;
                    }

                    public String getUser_avatar() {
                        return user_avatar;
                    }

                    public void setUser_avatar(String user_avatar) {
                        this.user_avatar = user_avatar;
                    }

                    public String getUser_avatar_frame() {
                        return user_avatar_frame;
                    }

                    public void setUser_avatar_frame(String user_avatar_frame) {
                        this.user_avatar_frame = user_avatar_frame;
                    }

                    public String getUser_charm_level() {
                        return user_charm_level;
                    }

                    public void setUser_charm_level(String user_charm_level) {
                        this.user_charm_level = user_charm_level;
                    }

                    public String getUser_rich_level() {
                        return user_rich_level;
                    }

                    public void setUser_rich_level(String user_rich_level) {
                        this.user_rich_level = user_rich_level;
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

                    public String getUser_is_member() {
                        return user_is_member;
                    }

                    public void setUser_is_member(String user_is_member) {
                        this.user_is_member = user_is_member;
                    }

                    public String getUser_gender() {
                        return user_gender;
                    }

                    public void setUser_gender(String user_gender) {
                        this.user_gender = user_gender;
                    }

                    public String getUser_birth() {
                        return user_birth;
                    }

                    public void setUser_birth(String user_birth) {
                        this.user_birth = user_birth;
                    }

                    public String getUser_show_new() {
                        return user_show_new;
                    }

                    public void setUser_show_new(String user_show_new) {
                        this.user_show_new = user_show_new;
                    }

                    public String getUser_agent_category() {
                        return user_agent_category;
                    }

                    public void setUser_agent_category(String user_agent_category) {
                        this.user_agent_category = user_agent_category;
                    }

                    public String getUser_mount() {
                        return user_mount;
                    }

                    public void setUser_mount(String user_mount) {
                        this.user_mount = user_mount;
                    }

                    public String getUser_cp_flg() {
                        return user_cp_flg;
                    }

                    public void setUser_cp_flg(String user_cp_flg) {
                        this.user_cp_flg = user_cp_flg;
                    }

                    public String getUser_mount_name() {
                        return user_mount_name;
                    }

                    public void setUser_mount_name(String user_mount_name) {
                        this.user_mount_name = user_mount_name;
                    }

                    public String getUser_mount_source() {
                        return user_mount_source;
                    }

                    public void setUser_mount_source(String user_mount_source) {
                        this.user_mount_source = user_mount_source;
                    }

                    public String getUser_bubble() {
                        return user_bubble;
                    }

                    public void setUser_bubble(String user_bubble) {
                        this.user_bubble = user_bubble;
                    }

                    public String getUser_bubble_source() {
                        return user_bubble_source;
                    }

                    public void setUser_bubble_source(String user_bubble_source) {
                        this.user_bubble_source = user_bubble_source;
                    }

                    public String getUser_frame_source() {
                        return user_frame_source;
                    }

                    public void setUser_frame_source(String user_frame_source) {
                        this.user_frame_source = user_frame_source;
                    }

                    public String getUser_sound_wave_source() {
                        return user_sound_wave_source;
                    }

                    public void setUser_sound_wave_source(String user_sound_wave_source) {
                        this.user_sound_wave_source = user_sound_wave_source;
                    }

                    public String getUser_entrance_effects_source() {
                        return user_entrance_effects_source;
                    }

                    public void setUser_entrance_effects_source(String user_entrance_effects_source) {
                        this.user_entrance_effects_source = user_entrance_effects_source;
                    }

                    public String getUser_title_source() {
                        return user_title_source;
                    }

                    public void setUser_title_source(String user_title_source) {
                        this.user_title_source = user_title_source;
                    }

                    public String getUser_nobility_source() {
                        return user_nobility_source;
                    }

                    public void setUser_nobility_source(String user_nobility_source) {
                        this.user_nobility_source = user_nobility_source;
                    }

                    public String getUser_nobility_level() {
                        return user_nobility_level;
                    }

                    public void setUser_nobility_level(String user_nobility_level) {
                        this.user_nobility_level = user_nobility_level;
                    }
                }

                public static class GiftListBean {
                    /**
                     * gift_id : 127
                     * gift_name : 我爱你
                     * gift_logo : https://tiantong-1259630769.image.myqcloud.com/image/20190819/1566184523766520.png
                     * gift_coin : 5200
                     * gift_number : 1
                     */

                    private String gift_id;
                    private String gift_name;
                    private String gift_logo;
                    private String gift_coin;
                    private String gift_number;

                    public String getGift_id() {
                        return gift_id;
                    }

                    public void setGift_id(String gift_id) {
                        this.gift_id = gift_id;
                    }

                    public String getGift_name() {
                        return gift_name;
                    }

                    public void setGift_name(String gift_name) {
                        this.gift_name = gift_name;
                    }

                    public String getGift_logo() {
                        return gift_logo;
                    }

                    public void setGift_logo(String gift_logo) {
                        this.gift_logo = gift_logo;
                    }

                    public String getGift_coin() {
                        return gift_coin;
                    }

                    public void setGift_coin(String gift_coin) {
                        this.gift_coin = gift_coin;
                    }

                    public String getGift_number() {
                        return gift_number;
                    }

                    public void setGift_number(String gift_number) {
                        this.gift_number = gift_number;
                    }
                }
            }
        }
    }
}
