package com.hn.library.progressbar.progress;

/**
 */

public interface  ISmoothTarget {
    float getPercent();

    void setPercent(float percent);

    /**
     *
     * @param percent the aim percent
     */
    void setSmoothPercent(float percent);

    /**
     *
     * @param percent        The aim percent.
     * @param durationMillis Temporary duration for {@code percent}. If lesson than 0, it will be
     *                       ignored.
     */
    void setSmoothPercent(float percent, long durationMillis);
}
