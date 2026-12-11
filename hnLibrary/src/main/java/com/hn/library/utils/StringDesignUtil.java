package com.hn.library.utils;

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;


public class StringDesignUtil {

    public static SpannableStringBuilder getSpannableStringBuilder(String text, String texts[], int color[]) {
        SpannableStringBuilder builder = new SpannableStringBuilder(text);
        if (TextUtils.isEmpty(text))return builder;
        if (texts != null) {
            for (int i = 0; i < texts.length; i++) {
                String value = texts[i];
                if (!TextUtils.isEmpty(value) && text.contains(value)) {
                    if (color != null && color.length > i) {
                        int startIndex = text.indexOf(value);
                        int entIndex = startIndex + value.length();
                        if (entIndex > startIndex && entIndex <= text.length()) {
                            builder.setSpan(new ForegroundColorSpan(color[i]), startIndex, entIndex, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
                        }
                    }
                }
            }
        }
        return builder;
    }
}