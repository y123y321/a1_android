package com.hn.library.anim.danmaku;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/**
 */

public class SDAnim implements ISDPropertyAnim, Cloneable {
    private ObjectAnimator mAnimator = new ObjectAnimator();
    private int[] mTargetLocation;
    private int[] mTempLocation;
    private SDAnim.AlignType mAlignType;

    public SDAnim(View target) {
        this.mAlignType = SDAnim.AlignType.TopLeft;
        this.setTarget(target);
        this.setDefaultValues();
        this.addListener(new OnStartVisible());
    }

    private void setDefaultValues() {
        this.mAnimator.setFloatValues(new float[]{0.0F});
    }

    public static SDAnim from(View target) {
        SDAnim anim = new SDAnim(target);
        return anim;
    }

    public SDAnim setTarget(View target) {
        this.mAnimator.setTarget(target);
        return this;
    }

    public View getTarget() {
        return (View)this.mAnimator.getTarget();
    }

    public SDAnim setDuration(long duration) {
        this.mAnimator.setDuration(duration);
        return this;
    }

    public long getDuration() {
        return this.mAnimator.getDuration();
    }

    public SDAnim setRepeatCount(int count) {
        if(count < 0) {
            this.mAnimator.setRepeatCount(-1);
        } else {
            this.mAnimator.setRepeatCount(count);
        }

        return this;
    }

    public int getRepeatCount() {
        return this.mAnimator.getRepeatCount();
    }

    public SDAnim setInterpolator(TimeInterpolator interpolator) {
        this.mAnimator.setInterpolator(interpolator);
        return this;
    }

    public TimeInterpolator getInterpolator() {
        return this.mAnimator.getInterpolator();
    }

    public SDAnim setStartDelay(long delay) {
        this.mAnimator.setStartDelay(delay);
        return this;
    }

    public long getStartDelay() {
        return this.mAnimator.getStartDelay();
    }

    public SDAnim addListener(Animator.AnimatorListener listener) {
        if(listener != null && !this.containsListener(listener)) {
            this.mAnimator.addListener(listener);
        }

        return this;
    }

    private boolean containsListener(Animator.AnimatorListener listener) {
        return this.mAnimator.getListeners() != null?this.mAnimator.getListeners().contains(listener):false;
    }

    public SDAnim removeListener(Animator.AnimatorListener listener) {
        this.mAnimator.removeListener(listener);
        return this;
    }

    public SDAnim clearListener() {
        if(this.mAnimator.getListeners() != null) {
            this.mAnimator.getListeners().clear();
        }

        return this;
    }

    public void start() {
        this.mAnimator.start();
    }

    public boolean isRunning() {
        return this.mAnimator.isRunning();
    }

    public boolean isStarted() {
        return this.mAnimator.isStarted();
    }

    public void cancel() {
        this.mAnimator.cancel();
    }

    public SDAnim x(float... values) {
        this.mAnimator.setPropertyName("x");
        this.mAnimator.setFloatValues(values);
        return this;
    }

    public SDAnim y(float... values) {
        this.mAnimator.setPropertyName("y");
        this.mAnimator.setFloatValues(values);
        return this;
    }

    public SDAnim translationX(float... values) {
        this.mAnimator.setPropertyName("translationX");
        this.mAnimator.setFloatValues(values);
        return this;
    }

    public SDAnim translationY(float... values) {
        this.mAnimator.setPropertyName("translationY");
        this.mAnimator.setFloatValues(values);
        return this;
    }

    public SDAnim alpha(float... values) {
        this.mAnimator.setPropertyName("alpha");
        this.mAnimator.setFloatValues(values);
        return this;
    }

    public SDAnim scaleX(float... values) {
        this.mAnimator.setPropertyName("scaleX");
        this.mAnimator.setFloatValues(values);
        return this;
    }

    public SDAnim scaleY(float... values) {
        this.mAnimator.setPropertyName("scaleY");
        this.mAnimator.setFloatValues(values);
        return this;
    }

    public SDAnim rotation(float... values) {
        this.mAnimator.setPropertyName("rotation");
        this.mAnimator.setFloatValues(values);
        this.setLinear();
        return this;
    }

    public SDAnim rotationX(float... values) {
        this.mAnimator.setPropertyName("rotationX");
        this.mAnimator.setFloatValues(values);
        this.setLinear();
        return this;
    }

    public SDAnim rotationY(float... values) {
        this.mAnimator.setPropertyName("rotationY");
        this.mAnimator.setFloatValues(values);
        this.setLinear();
        return this;
    }

    public boolean isEmptyProperty() {
        String propertyName = this.mAnimator.getPropertyName();
        return TextUtils.isEmpty(propertyName) || "null".equals(propertyName);
    }

    public SDAnim setDecelerate() {
        this.setInterpolator(new DecelerateInterpolator());
        return this;
    }

    public SDAnim setAccelerate() {
        this.setInterpolator(new AccelerateInterpolator());
        return this;
    }

    public SDAnim setAccelerateDecelerate() {
        this.setInterpolator(new AccelerateDecelerateInterpolator());
        return this;
    }

    public SDAnim setLinear() {
        this.setInterpolator(new LinearInterpolator());
        return this;
    }

    public ObjectAnimator get() {
        return this.mAnimator;
    }

    public void setAnimator(ObjectAnimator animator) {
        this.mAnimator = animator;
    }

    public SDAnim clone() {
        try {
            SDAnim clone = (SDAnim)super.clone();
            clone.setAnimator(this.mAnimator.clone());
            clone.clearListener();
            clone.addListener(new OnStartVisible());
            return clone;
        } catch (Exception var2) {
            var2.printStackTrace();
            return null;
        }
    }

    private void updateTargetLocation() {
        if(this.getTarget() != null) {
            if(this.mTargetLocation == null) {
                this.mTargetLocation = new int[]{0, 0};
            }

            this.getTarget().getLocationOnScreen(this.mTargetLocation);
        }
    }

    private void updateTempLocation(View view) {
        if(view != null) {
            if(this.mTempLocation == null) {
                this.mTempLocation = new int[]{0, 0};
            }

            view.getLocationOnScreen(this.mTempLocation);
        }
    }

    public SDAnim moveToX(float... values) {
        if(values != null && values.length > 0) {
            this.updateTargetLocation();
            float[] realValues = new float[values.length];

            for(int i = 0; i < values.length; ++i) {
                float real = values[i] - (float)this.mTargetLocation[0] + this.getTarget().getTranslationX();
                realValues[i] = real;
            }

            return this.translationX(realValues);
        } else {
            return this.translationX(values);
        }
    }

    public SDAnim moveToY(float... values) {
        if(values != null && values.length > 0) {
            this.updateTargetLocation();
            float[] realValues = new float[values.length];
            realValues[0] = this.getTarget().getTranslationY();

            for(int i = 0; i < values.length; ++i) {
                float real = values[i] - (float)this.mTargetLocation[1] + this.getTarget().getTranslationY();
                realValues[i] = real;
            }

            return this.translationY(realValues);
        } else {
            return this.translationY(values);
        }
    }

    public SDAnim moveToX(View... views) {
        if(views != null && views.length > 0) {
            float[] values = new float[views.length];

            for(int i = 0; i < views.length; ++i) {
                View view = views[i];
                this.updateTempLocation(view);
                values[i] = (float)this.mTempLocation[0];
                if(this.mAlignType == SDAnim.AlignType.Center) {
                    int delta = view.getWidth() / 2 - this.getTarget().getWidth() / 2;
                    float result = (float)(this.mTempLocation[0] + delta);
                    values[i] = result;
                }
            }

            return this.moveToX(values);
        } else {
            return this;
        }
    }

    public SDAnim moveToY(View... views) {
        if(views != null && views.length > 0) {
            float[] values = new float[views.length];

            for(int i = 0; i < views.length; ++i) {
                View view = views[i];
                this.updateTempLocation(view);
                values[i] = (float)this.mTempLocation[1];
                if(this.mAlignType == SDAnim.AlignType.Center) {
                    int delta = view.getHeight() / 2 - this.getTarget().getHeight() / 2;
                    float result = (float)(this.mTempLocation[1] + delta);
                    values[i] = result;
                }
            }

            return this.moveToY(values);
        } else {
            return this;
        }
    }

    public SDAnim scaleX(View... views) {
        if(views != null && views.length > 0) {
            float[] values = new float[views.length];

            for(int i = 0; i < views.length; ++i) {
                View view = views[i];
                float value = (float)view.getWidth() / (float)this.getTarget().getWidth();
                values[i] = value;
            }

            return this.scaleX(values);
        } else {
            return this;
        }
    }

    public SDAnim scaleY(View... views) {
        if(views != null && views.length > 0) {
            float[] values = new float[views.length];

            for(int i = 0; i < views.length; ++i) {
                View view = views[i];
                float value = (float)view.getHeight() / (float)this.getTarget().getHeight();
                values[i] = value;
            }

            return this.scaleY(values);
        } else {
            return this;
        }
    }

    public SDAnim setAlignType(SDAnim.AlignType alignType) {
        if(alignType != null) {
            this.mAlignType = alignType;
        }

        return this;
    }

    public static enum AlignType {
        TopLeft,
        Center;

        private AlignType() {
        }
    }
}
