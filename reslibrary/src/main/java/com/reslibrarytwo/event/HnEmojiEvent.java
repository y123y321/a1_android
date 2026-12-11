package com.reslibrarytwo.event;

/**
 */

public class HnEmojiEvent {

    private String emojiId;
    private String emojiSource;
    public HnEmojiEvent() {
    }

    public HnEmojiEvent(String emojiId,String emojiSource) {
        this.emojiId = emojiId;
        this.emojiSource = emojiSource;
    }

    public String getEmojiId() {
        return emojiId;
    }

    public void setEmojiId(String emojiId) {
        this.emojiId = emojiId;
    }


    public String getEmojiSource() {
        return emojiSource;
    }

    public void setEmojiSource(String emojiSource) {
        this.emojiSource = emojiSource;
    }
}
