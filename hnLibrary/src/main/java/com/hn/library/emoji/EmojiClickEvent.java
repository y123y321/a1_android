package com.hn.library.emoji;

import com.hn.library.emoji.Emoji;

/**
 * @创建者 Administrator
 * @创建时间 2016/9/14 13:31
 * @描述 ${}
 */
public class EmojiClickEvent {

    private final Emoji emoji;

    public EmojiClickEvent(Emoji emoji) {
        this.emoji = emoji;
    }

    public Emoji getEmoji() {
        return emoji;
    }
}
