package com.yuyin.live.room.model;

import com.google.gson.annotations.SerializedName;
import com.reslibrarytwo.model.BaseResponseModel;
import com.yuyin.live.room.entity.HnRoomImMsgEntity;

public class HnRoomEnterInfoModel extends BaseResponseModel {

    /**
     * d : {"send_flg":"Y","msg_push_data":{"type":"join","msg":"","data":{"fuser":{"user_id":"401","user_number":"66754370","user_avatar":"http://thirdwx.qlogo.cn/mmopen/vi_32/MIzuv46ubw4UovKndP6NolUmEX3RkWswo8TH5uIxEW1BxO2esZbTI0pJOBT1ekXA89vribseZFuMnL40j8bria8A/132","user_avatar_frame":"10","user_charm_level":"33","user_rich_level":"54","user_nickname":"四零一","user_is_member":"N","user_gender":"female","user_birth":"1997-05-15","user_show_new":"N","user_mount":"257","user_cp_flg":"","user_mount_name":"中秋座驾","user_mount_source":"https://tiantong-1259630769.image.myqcloud.com/file/20200925/1601018975671914.svga","user_bubble":"249","user_bubble_source":"https://tiantong-1259630769.image.myqcloud.com/image/20200826/1598409301675872.png","user_frame_source":"https://tiantong-1259630769.image.myqcloud.com/file/20191101/1572603842844801.png","user_sound_wave_source":"https://tiantong-1259630769.image.myqcloud.com/file/20200918/1600395829375272.svga","user_entrance_effects_source":"","user_title_source":"https://tiantong-1259630769.image.myqcloud.com/image/20200919/1600506396681057.gif","user_nobility_source":"https://tiantong-1259630769.image.myqcloud.com/image/20200816/1597543086283065.png","user_nobility_level":"5"},"room_id":"180","room_online_count":4,"user_radio_guard_top_flg":"","invite_user_id":"0","invite_user_nickname":"","invite_user_gender":"","enter_room_day_number":2,"welcome_user":{"user_id":"408","user_nickname":"408","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2020/11/13/0a2f58b14c.jpg","user_title_source":"https://tiantong-1259630769.image.myqcloud.com/file/20200820/1597889681556877.gif","user_gender":"female","user_rich_level":"54","user_role_flg":"owner","user_show_new":"N","user_radio_guard_top_flg":"","user_number":"66769035","user_charm_level":"23","user_nobility_source":"https://tiantong-1259630769.image.myqcloud.com/image/20200816/1597543086283065.png"}}}}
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
         * send_flg : Y
         * msg_push_data : {"type":"join","msg":"","data":{"fuser":{"user_id":"401","user_number":"66754370","user_avatar":"http://thirdwx.qlogo.cn/mmopen/vi_32/MIzuv46ubw4UovKndP6NolUmEX3RkWswo8TH5uIxEW1BxO2esZbTI0pJOBT1ekXA89vribseZFuMnL40j8bria8A/132","user_avatar_frame":"10","user_charm_level":"33","user_rich_level":"54","user_nickname":"四零一","user_is_member":"N","user_gender":"female","user_birth":"1997-05-15","user_show_new":"N","user_mount":"257","user_cp_flg":"","user_mount_name":"中秋座驾","user_mount_source":"https://tiantong-1259630769.image.myqcloud.com/file/20200925/1601018975671914.svga","user_bubble":"249","user_bubble_source":"https://tiantong-1259630769.image.myqcloud.com/image/20200826/1598409301675872.png","user_frame_source":"https://tiantong-1259630769.image.myqcloud.com/file/20191101/1572603842844801.png","user_sound_wave_source":"https://tiantong-1259630769.image.myqcloud.com/file/20200918/1600395829375272.svga","user_entrance_effects_source":"","user_title_source":"https://tiantong-1259630769.image.myqcloud.com/image/20200919/1600506396681057.gif","user_nobility_source":"https://tiantong-1259630769.image.myqcloud.com/image/20200816/1597543086283065.png","user_nobility_level":"5"},"room_id":"180","room_online_count":4,"user_radio_guard_top_flg":"","invite_user_id":"0","invite_user_nickname":"","invite_user_gender":"","enter_room_day_number":2,"welcome_user":{"user_id":"408","user_nickname":"408","user_avatar":"https://tiantong-1259630769.image.myqcloud.com/image/2020/11/13/0a2f58b14c.jpg","user_title_source":"https://tiantong-1259630769.image.myqcloud.com/file/20200820/1597889681556877.gif","user_gender":"female","user_rich_level":"54","user_role_flg":"owner","user_show_new":"N","user_radio_guard_top_flg":"","user_number":"66769035","user_charm_level":"23","user_nobility_source":"https://tiantong-1259630769.image.myqcloud.com/image/20200816/1597543086283065.png"}}}
         */

        @SerializedName("send_flg")
        private String send_flgX;
        @SerializedName("msg_push_data")
        private HnRoomImMsgEntity msg_push_dataX;

        public String getSend_flgX() {
            return send_flgX;
        }

        public void setSend_flgX(String send_flgX) {
            this.send_flgX = send_flgX;
        }

        public HnRoomImMsgEntity getMsg_push_dataX() {
            return msg_push_dataX;
        }

        public void setMsg_push_dataX(HnRoomImMsgEntity msg_push_dataX) {
            this.msg_push_dataX = msg_push_dataX;
        }

    }
}
