package com.reslibrarytwo.model;

import java.util.List;

public class HnDynamicsMoodModel extends BaseResponseModel {

    /**
     * {
     * "c": 0,
     * "m": "请求成功",
     * "d": {
     * "list": [
     * {
     * "mood_id": "2",
     * "mood_word": "开心",
     * "mood_icon": "https://tiantong-1259630769.image.myqcloud.com/image/20201102/1604287313244156.png"
     * },
     * {
     * "mood_id": "1",
     * "mood_word": "郁闷",
     * "mood_icon": "https://tiantong-1259630769.image.myqcloud.com/image/20201102/1604287157480005.png"
     * }
     * ]
     * },
     * "t": "1645179331",
     * "r": "785.2098941803ms"
     * }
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
             * "mood_id": "2",
             * "mood_word": "开心",
             * "mood_icon": "https://tiantong-1259630769.image.myqcloud.com/image/20201102/1604287313244156.png"
             */

            private String mood_id;
            private String mood_word;
            private String mood_icon;

            public String getMood_id() {
                return mood_id;
            }

            public void setMood_id(String mood_id) {
                this.mood_id = mood_id;
            }

            public String getMood_word() {
                return mood_word;
            }

            public void setMood_word(String mood_word) {
                this.mood_word = mood_word;
            }

            public String getMood_icon() {
                return mood_icon;
            }

            public void setMood_icon(String mood_icon) {
                this.mood_icon = mood_icon;
            }
        }
    }
}
