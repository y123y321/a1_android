package com.hn.library.svga;

public enum SvgaTaskPriority {
    CURRENT_USER(0),
    HOST(1),
    ON_SEAT(2),
    FIRST_SCREEN(3),
    VISIBLE(4),
    PRELOAD(5),
    GIFT(1);

    private final int value;

    SvgaTaskPriority(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}
