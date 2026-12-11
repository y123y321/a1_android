package com.hn.library.fresco;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.util.AttributeSet;

import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.SimpleDraweeView;
import com.opensource.svgaplayer.utils.AnimationTargetSize;
import com.hn.library.utils.RoomPerformanceTrace;

/**
 * Copyright (C) 2016,  All rights reserved.
 * 项目名称：
 * 类描述：继承Freso的 SimpleDraweeView 的图片类，再次封装。
 * Fresco中文试用文档 http://fresco-cn.org/docs/getting-started.html
 * 创建人：Kevin
 * 创建时间：2016/8/8 16:23
 * 修改人：Kevin
 * 修改时间：2016/8/8 16:23
 * 修改备注：
 * Version:  1.0.0
 */
public class FrescoImageView extends SimpleDraweeView {

    public FrescoImageView(Context context) {
        super(context);
    }

    public FrescoImageView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public FrescoImageView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }

    public FrescoImageView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
    }

    public FrescoImageView(Context context, GenericDraweeHierarchy hierarchy) {
        super(context, hierarchy);
    }

    @Override
    public void setController(DraweeController controller) {
        AnimationTargetSize.cancel(this);
        super.setController(controller);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        long started = RoomPerformanceTrace.begin("room.image.draw");
        int saveCount = canvas.save();
        try {
            RoundingParams roundingParams = getHierarchy().getRoundingParams();
            if (roundingParams != null && roundingParams.getRoundAsCircle()
                    && getWidth() > 0 && getHeight() > 0) {
                float radius = Math.min(getWidth(), getHeight()) / 2f;
                Path circlePath = new Path();
                circlePath.addCircle(getWidth() / 2f, getHeight() / 2f, radius, Path.Direction.CW);
                canvas.clipPath(circlePath);
            }
            super.onDraw(canvas);
        } catch (Exception e) {
        } finally {
            canvas.restoreToCount(saveCount);
            RoomPerformanceTrace.end("room.image.draw", started, this);
        }
    }

    @Override
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override
    protected void onVisibilityChanged(android.view.View changedView, int visibility) {
        super.onVisibilityChanged(changedView, visibility);
        if (getController() instanceof RoomImageController) {
            getController().onViewportVisibilityHint(getWindowVisibility() == VISIBLE && isShown());
        }
    }

    @Override
    protected void onWindowVisibilityChanged(int visibility) {
        super.onWindowVisibilityChanged(visibility);
        if (getController() instanceof RoomImageController) {
            getController().onViewportVisibilityHint(visibility == VISIBLE && isShown());
        }
    }
}
