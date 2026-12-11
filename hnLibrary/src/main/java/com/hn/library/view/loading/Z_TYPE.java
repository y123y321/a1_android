package com.hn.library.view.loading;


import com.hn.library.view.loading.circle.DoubleCircleBuilder;
import com.hn.library.view.loading.circle.RotateCircleBuilder;
import com.hn.library.view.loading.circle.SingleCircleBuilder;
import com.hn.library.view.loading.clock.ClockBuilder;
import com.hn.library.view.loading.rect.ChartRectBuilder;
import com.hn.library.view.loading.star.LeafBuilder;
import com.hn.library.view.loading.star.StarBuilder;

/**
 * Contact me at 305161066@qq.com or zyao89@gmail.com
 * For more projects: https://github.com/zyao89
 * My Blog: http://zyao89.me
 */
public enum Z_TYPE {
    CIRCLE_CLOCK(ClockBuilder.class),
    STAR_LOADING(StarBuilder.class),
    LEAF_ROTATE(LeafBuilder.class),
    DOUBLE_CIRCLE(DoubleCircleBuilder.class),
    ROTATE_CIRCLE(RotateCircleBuilder.class),
    SINGLE_CIRCLE(SingleCircleBuilder.class),
    CHART_RECT(ChartRectBuilder.class),;

    private final Class<?> mBuilderClass;

    Z_TYPE(Class<?> builderClass) {
        this.mBuilderClass = builderClass;
    }

    <T extends ZLoadingBuilder> T newInstance() {
        try {
            return (T) mBuilderClass.newInstance();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
