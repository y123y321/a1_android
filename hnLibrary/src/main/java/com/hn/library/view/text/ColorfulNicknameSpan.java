package com.hn.library.view.text;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.style.ReplacementSpan;

import androidx.annotation.NonNull;

public class ColorfulNicknameSpan extends ReplacementSpan {
    public static final int LEFT_TO_RIGHT = 0;
    public static final int RIGHT_TO_LEFT = 1;
    public static final int TOP_TO_BOTTOM = 2;
    public static final int BOTTOM_TO_TOP = 3;

    private final int[] colors;
    private final int direction;

    public ColorfulNicknameSpan(int[] colors, int direction) {
        this.colors = colors;
        this.direction = direction;
    }

    @Override
    public int getSize(@NonNull Paint paint, CharSequence text, int start, int end,
                       Paint.FontMetricsInt fontMetrics) {
        if (fontMetrics != null) {
            Paint.FontMetricsInt source = paint.getFontMetricsInt();
            fontMetrics.top = source.top;
            fontMetrics.ascent = source.ascent;
            fontMetrics.descent = source.descent;
            fontMetrics.bottom = source.bottom;
        }
        return Math.round(paint.measureText(text.subSequence(start, end).toString()));
    }

    @Override
    public void draw(@NonNull Canvas canvas, CharSequence text, int start, int end,
                     float x, int top, int y, int bottom, @NonNull Paint paint) {
        String nickname = text.subSequence(start, end).toString();
        float width = Math.max(1f, paint.measureText(nickname));
        float textTop = y + paint.ascent();
        float textBottom = y + paint.descent();
        float startX = x;
        float startY = 0f;
        float endX = x + width;
        float endY = 0f;

        if (direction == RIGHT_TO_LEFT) {
            startX = x + width;
            endX = x;
        } else if (direction == TOP_TO_BOTTOM) {
            startX = x;
            startY = textTop;
            endX = x;
            endY = textBottom;
        } else if (direction == BOTTOM_TO_TOP) {
            startX = x;
            startY = textBottom;
            endX = x;
            endY = textTop;
        }

        Shader oldShader = paint.getShader();
        paint.setShader(new LinearGradient(
                startX, startY, endX, endY, colors, null, Shader.TileMode.CLAMP));
        canvas.drawText(nickname, x, y, paint);
        paint.setShader(oldShader);
    }
}
