package com.reslibrarytwo.model;

import java.util.List;

/**
 * 创建日期：2022/3/30 5:07 下午
 *
 * @author lixiaodong
 * @version 1.0
 * 类说明：
 */
public class HnHeartbeatCardModel extends BaseResponseModel {


    private DBean d;

    public DBean getD() {
        return d;
    }

    public void setD(DBean d) {
        this.d = d;
    }


    public static class DBean {
        private List<Card> card_list;

        public List<Card> getCard_list() {
            return card_list;
        }

        public void setCard_list(List<Card> card_list) {
            this.card_list = card_list;
        }
    }

    public static class Card {
        //卡片ID
        private String heartbeat_card_id;
        //音色标签
        private String heartbeat_card_sound_tag;
        //卡片文案
        private String heartbeat_card_word;
        //卡片背景
        private String heartbeat_card_img;
        //音色标签图
        private String heartbeat_card_sound_img;
        //音色音频地址
        private String heartbeat_card_audio;
        //音频时长
        private int heartbeat_card_duration;

        public String getHeartbeat_card_id() {
            return heartbeat_card_id;
        }

        public void setHeartbeat_card_id(String heartbeat_card_id) {
            this.heartbeat_card_id = heartbeat_card_id;
        }

        public String getHeartbeat_card_sound_tag() {
            return heartbeat_card_sound_tag;
        }

        public void setHeartbeat_card_sound_tag(String heartbeat_card_sound_tag) {
            this.heartbeat_card_sound_tag = heartbeat_card_sound_tag;
        }

        public String getHeartbeat_card_word() {
            return heartbeat_card_word;
        }

        public void setHeartbeat_card_word(String heartbeat_card_word) {
            this.heartbeat_card_word = heartbeat_card_word;
        }

        public String getHeartbeat_card_img() {
            return heartbeat_card_img;
        }

        public void setHeartbeat_card_img(String heartbeat_card_img) {
            this.heartbeat_card_img = heartbeat_card_img;
        }

        public String getHeartbeat_card_sound_img() {
            return heartbeat_card_sound_img;
        }

        public void setHeartbeat_card_sound_img(String heartbeat_card_sound_img) {
            this.heartbeat_card_sound_img = heartbeat_card_sound_img;
        }

        public String getHeartbeat_card_audio() {
            return heartbeat_card_audio;
        }

        public void setHeartbeat_card_audio(String heartbeat_card_audio) {
            this.heartbeat_card_audio = heartbeat_card_audio;
        }

        public int getHeartbeat_card_duration() {
            return heartbeat_card_duration;
        }

        public void setHeartbeat_card_duration(int heartbeat_card_duration) {
            this.heartbeat_card_duration = heartbeat_card_duration;
        }

        @Override
        public String toString() {
            return "Card{" +
                    "heartbeat_card_id='" + heartbeat_card_id + '\'' +
                    ", heartbeat_card_word='" + heartbeat_card_word + '\'' +
                    ", heartbeat_card_duration=" + heartbeat_card_duration +
                    '}';
        }
    }
}
