package com.hn.library.anim.danmaku;

/**
 */

public interface ISDPropertyAnim  extends ISDAnim {
    String X = "x";
    String Y = "y";
    String TRANSLATION_X = "translationX";
    String TRANSLATION_Y = "translationY";
    String ALPHA = "alpha";
    String SCALE_X = "scaleX";
    String SCALE_Y = "scaleY";
    String ROTATION = "rotation";
    String ROTATION_X = "rotationX";
    String ROTATION_Y = "rotationY";

    ISDPropertyAnim x(float... var1);

    ISDPropertyAnim y(float... var1);

    ISDPropertyAnim translationX(float... var1);

    ISDPropertyAnim translationY(float... var1);

    ISDPropertyAnim alpha(float... var1);

    ISDPropertyAnim scaleX(float... var1);

    ISDPropertyAnim scaleY(float... var1);

    ISDPropertyAnim rotation(float... var1);

    ISDPropertyAnim rotationX(float... var1);

    ISDPropertyAnim rotationY(float... var1);

    boolean isEmptyProperty();
}
