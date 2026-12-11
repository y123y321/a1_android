package com.reslibrarytwo.model;

import java.util.List;

/**
 */

public class HnVoiceRecodContentModel extends BaseResponseModel {


    /**
     * d : {"voice_word":[{"voice_word_id":"1","voice_word_value":"莫文蔚的阴天，孙燕姿的雨天，周杰伦的晴天，都不如你和我聊天。","voice_word_title":"想认识一下你"}],"topic":[{"topic_id":"1","topic_name":"求勾搭"}]}
     */

    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }

    public static class DBean {
        private List<VoiceWordBean> voice_word;
        private List<TopicBean> topic;

        public List<VoiceWordBean> getVoice_word() {
            return voice_word;
        }

        public void setVoice_word(List<VoiceWordBean> voice_word) {
            this.voice_word = voice_word;
        }

        public List<TopicBean> getTopic() {
            return topic;
        }

        public void setTopic(List<TopicBean> topic) {
            this.topic = topic;
        }

        public static class VoiceWordBean {
            /**
             * voice_word_id : 1
             * voice_word_value : 莫文蔚的阴天，孙燕姿的雨天，周杰伦的晴天，都不如你和我聊天。
             * voice_word_title : 想认识一下你
             */

            private String voice_word_id;
            private String voice_word_value;
            private String voice_word_title;

            public String getVoice_word_id() {
                return voice_word_id;
            }

            public void setVoice_word_id(String voice_word_id) {
                this.voice_word_id = voice_word_id;
            }

            public String getVoice_word_value() {
                return voice_word_value;
            }

            public void setVoice_word_value(String voice_word_value) {
                this.voice_word_value = voice_word_value;
            }

            public String getVoice_word_title() {
                return voice_word_title;
            }

            public void setVoice_word_title(String voice_word_title) {
                this.voice_word_title = voice_word_title;
            }
        }

        public static class TopicBean {
            /**
             * topic_id : 1
             * topic_name : 求勾搭
             */

            private String topic_id;
            private String topic_name;

            public String getTopic_id() {
                return topic_id;
            }

            public void setTopic_id(String topic_id) {
                this.topic_id = topic_id;
            }

            public String getTopic_name() {
                return topic_name;
            }

            public void setTopic_name(String topic_name) {
                this.topic_name = topic_name;
            }
        }
    }
}
