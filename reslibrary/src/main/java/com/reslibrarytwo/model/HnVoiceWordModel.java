package com.reslibrarytwo.model;

import java.util.List;

/**
 */

public class HnVoiceWordModel extends BaseResponseModel {


    /**
     * d : {"list":[{"voice_word_value":"莫文蔚的阴天，孙燕姿的雨天，周杰伦的晴天，都不如你和我聊天。"},{"voice_word_value":"茕茕孑立，沆瀣一气。踽踽独行，醍醐灌顶。绵绵瓜瓞，奉为圭臬。龙行龘龘，犄角旮旯。"},{"voice_word_value":"看见的都在消遣，特价卖出不管它贵贱,一个接着一个，一排接着一排的清点在消灭，关了门我们两不相欠。"},{"voice_word_value":"雪下得那么深，下得那么认真，倒映出我躺在雪中的伤痕，我并不在乎自己究竟多伤痕累累，可我在乎今后你有谁陪。"}]}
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
             * voice_word_value : 莫文蔚的阴天，孙燕姿的雨天，周杰伦的晴天，都不如你和我聊天。
             */

            private String voice_word_value;

            public String getVoice_word_value() {
                return voice_word_value;
            }

            public void setVoice_word_value(String voice_word_value) {
                this.voice_word_value = voice_word_value;
            }
        }
    }
}
