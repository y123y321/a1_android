package com.hn.library.utils;

import android.graphics.Color;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.google.gson.Gson;
import com.reslibrarytwo.bean.HnColorfulNicknameBean;
import com.hn.library.view.text.ColorfulNicknameSpan;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class HnColorfulNicknameUtil {
    public static final String TYPE_SOLID = "solid";
    public static final String TYPE_GRADIENT = "gradient";
    public static final String DIRECTION_LEFT_TO_RIGHT = "left_to_right";
    public static final String DIRECTION_RIGHT_TO_LEFT = "right_to_left";
    public static final String DIRECTION_TOP_TO_BOTTOM = "top_to_bottom";
    public static final String DIRECTION_BOTTOM_TO_TOP = "bottom_to_top";

    private static final int MAX_COLOR_COUNT = 8;
    private static final Gson GSON = new Gson();

    private HnColorfulNicknameUtil() {
    }

    public static void setNickname(@Nullable TextView textView, @Nullable CharSequence nickname,
                                   @Nullable Object colorfulNickname) {
        if (textView != null) {
            textView.setText(buildNickname(nickname, colorfulNickname));
        }
    }

    @NonNull
    public static CharSequence buildNickname(@Nullable CharSequence nickname,
                                             @Nullable Object colorfulNickname) {
        SpannableString result = new SpannableString(nickname == null ? "" : nickname);
        applyNicknameSpan(result, 0, result.length(), colorfulNickname);
        return result;
    }

    public static void setNicknameInText(@Nullable TextView textView, @Nullable CharSequence text,
                                         @Nullable CharSequence nickname,
                                         @Nullable Object colorfulNickname) {
        if (textView != null) {
            textView.setText(buildNicknameInText(text, nickname, colorfulNickname));
        }
    }

    @NonNull
    public static CharSequence buildNicknameInText(@Nullable CharSequence text,
                                                    @Nullable CharSequence nickname,
                                                    @Nullable Object colorfulNickname) {
        SpannableStringBuilder result = new SpannableStringBuilder(text == null ? "" : text);
        if (TextUtils.isEmpty(nickname)) {
            return result;
        }
        int start = result.toString().indexOf(nickname.toString());
        if (start >= 0) {
            applyNicknameSpan(result, start, start + nickname.length(), colorfulNickname);
        }
        return result;
    }

    @NonNull
    public static SpannableStringBuilder applyNickname(@Nullable CharSequence text, int start, int end,
                                                        @Nullable Object colorfulNickname) {
        SpannableStringBuilder result = new SpannableStringBuilder(text == null ? "" : text);
        int safeStart = Math.max(0, start);
        int safeEnd = Math.min(result.length(), end);
        if (safeStart < safeEnd) {
            applyNicknameSpan(result, safeStart, safeEnd, colorfulNickname);
        }
        return result;
    }

    private static void applyNicknameSpan(Spannable text, int start, int end, Object source) {
        HnColorfulNicknameBean config = parseConfig(source);
        int[] colors = parseColors(config);
        if (colors.length == 0 || start >= end) {
            return;
        }

        String type = normalize(config.getType());
        if (TYPE_SOLID.equals(type) || colors.length == 1) {
            text.setSpan(new ForegroundColorSpan(colors[0]), start, end,
                    Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
            return;
        }

        applyGradientColors(text, start, end, colors, parseDirection(config.getDirection()));
    }

    /**
     * 使用普通前景色 Span 逐字符绘制渐变，避免 ReplacementSpan 在 wrap_content 文本上的测量兼容问题。
     */
    private static void applyGradientColors(Spannable text, int start, int end,
                                            int[] colors, int direction) {
        String content = text.toString();
        int codePointCount = content.codePointCount(start, end);
        if (codePointCount <= 0) {
            return;
        }

        int codePointIndex = 0;
        for (int index = start; index < end; codePointIndex++) {
            int codePointLength = Character.charCount(content.codePointAt(index));
            int spanEnd = Math.min(index + codePointLength, end);
            float fraction = codePointCount == 1
                    ? 0f : codePointIndex / (float) (codePointCount - 1);
            if (direction == ColorfulNicknameSpan.RIGHT_TO_LEFT
                    || direction == ColorfulNicknameSpan.BOTTOM_TO_TOP) {
                fraction = 1f - fraction;
            }
            text.setSpan(new ForegroundColorSpan(interpolateColor(colors, fraction)),
                    index, spanEnd, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
            index = spanEnd;
        }
    }

    private static int interpolateColor(int[] colors, float fraction) {
        if (colors.length == 1) {
            return colors[0];
        }
        float position = Math.max(0f, Math.min(1f, fraction)) * (colors.length - 1);
        int leftIndex = Math.min(colors.length - 2, (int) position);
        float localFraction = position - leftIndex;
        int left = colors[leftIndex];
        int right = colors[leftIndex + 1];
        int alpha = Math.round(Color.alpha(left)
                + (Color.alpha(right) - Color.alpha(left)) * localFraction);
        int red = Math.round(Color.red(left)
                + (Color.red(right) - Color.red(left)) * localFraction);
        int green = Math.round(Color.green(left)
                + (Color.green(right) - Color.green(left)) * localFraction);
        int blue = Math.round(Color.blue(left)
                + (Color.blue(right) - Color.blue(left)) * localFraction);
        return Color.argb(alpha, red, green, blue);
    }

    @Nullable
    private static HnColorfulNicknameBean parseConfig(@Nullable Object source) {
        if (source == null) {
            return null;
        }
        if (source instanceof HnColorfulNicknameBean) {
            return (HnColorfulNicknameBean) source;
        }
        try {
            if (source instanceof String) {
                String json = ((String) source).trim();
                if (TextUtils.isEmpty(json)) {
                    return null;
                }
                return GSON.fromJson(json, HnColorfulNicknameBean.class);
            }
            return GSON.fromJson(GSON.toJsonTree(source), HnColorfulNicknameBean.class);
        } catch (Exception ignored) {
            return null;
        }
    }

    @NonNull
    private static int[] parseColors(@Nullable HnColorfulNicknameBean config) {
        if (config == null || config.getColor() == null || config.getColor().isEmpty()) {
            return new int[0];
        }

        List<Integer> parsed = new ArrayList<>();
        for (String value : config.getColor()) {
            if (parsed.size() >= MAX_COLOR_COUNT) {
                break;
            }
            try {
                if (!TextUtils.isEmpty(value)) {
                    String normalized = value.trim();
                    if (normalized.regionMatches(true, 0, "0x", 0, 2)) {
                        normalized = "#" + normalized.substring(2);
                    }
                    parsed.add(Color.parseColor(normalized));
                }
            } catch (Exception ignored) {
            }
        }

        int[] colors = new int[parsed.size()];
        for (int index = 0; index < parsed.size(); index++) {
            colors[index] = parsed.get(index);
        }
        return colors;
    }

    private static int parseDirection(@Nullable String direction) {
        String normalized = normalize(direction);
        if (DIRECTION_RIGHT_TO_LEFT.equals(normalized)) {
            return ColorfulNicknameSpan.RIGHT_TO_LEFT;
        }
        if (DIRECTION_TOP_TO_BOTTOM.equals(normalized)) {
            return ColorfulNicknameSpan.TOP_TO_BOTTOM;
        }
        if (DIRECTION_BOTTOM_TO_TOP.equals(normalized)) {
            return ColorfulNicknameSpan.BOTTOM_TO_TOP;
        }
        return ColorfulNicknameSpan.LEFT_TO_RIGHT;
    }

    @NonNull
    private static String normalize(@Nullable String value) {
        return value == null ? "" : value.trim().toLowerCase(Locale.US);
    }
}
