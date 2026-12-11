package com.reslibrarytwo.model;

import java.util.List;

public class HnRoomSoundEffectModel extends BaseResponseModel {

    /**
     * d : {"list":[{"sound_effect_id":"1","sound_effect_name":"啊啊啊","sound_effect_image":"https://tiantong-1259630769.image.myqcloud.com/image/20201117/1605621583701134.png","sound_effect_source":"https://tiantong-1259630769.image.myqcloud.com/image/20201117/1605621595447428.png","sound_effect_sort":"1","sound_effect_status":"0","sound_effect_update_time":"1605621599","sound_effect_create_time":"1605621599"},{"sound_effect_id":"2","sound_effect_name":"哈哈哈","sound_effect_image":"https://tiantong-1259630769.image.myqcloud.com/image/20201117/1605621610169197.png","sound_effect_source":"https://tiantong-1259630769.image.myqcloud.com/image/20201117/1605621615686004.png","sound_effect_sort":"2","sound_effect_status":"0","sound_effect_update_time":"1605621617","sound_effect_create_time":"1605621617"}]}
     * r : 376.56688690186ms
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

            private String sound_effect_id;
            private String sound_effect_name;
            private String sound_effect_image;
            private String sound_effect_source;

            private boolean isSelect = false;//选择状态

            public boolean isSelect() {
                return isSelect;
            }

            public void setSelect(boolean select) {
                isSelect = select;
            }

            public String getSound_effect_id() {
                return sound_effect_id;
            }

            public void setSound_effect_id(String sound_effect_id) {
                this.sound_effect_id = sound_effect_id;
            }

            public String getSound_effect_name() {
                return sound_effect_name;
            }

            public void setSound_effect_name(String sound_effect_name) {
                this.sound_effect_name = sound_effect_name;
            }

            public String getSound_effect_image() {
                return sound_effect_image;
            }

            public void setSound_effect_image(String sound_effect_image) {
                this.sound_effect_image = sound_effect_image;
            }

            public String getSound_effect_source() {
                return sound_effect_source;
            }

            public void setSound_effect_source(String sound_effect_source) {
                this.sound_effect_source = sound_effect_source;
            }
        }
    }
}
