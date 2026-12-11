package com.yuyin.live.widget.voice;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;

import com.yuyin.live.R;

/**
 * 文件描述:再次建议一定要UI切图即使你会画?,因为各司其职,你切你的图,
 * 用不用是我的事情?
 *
 * @author :feilong on 2018/10/22
 */
public class VchatAudioStateView extends View {
    private PorterDuffXfermode xFermode = new PorterDuffXfermode(PorterDuff.Mode.MULTIPLY);

    /**
     * 默认宽度(宽位比例基准)
     * 高度为绘制基准(从底部小尾巴开始绘制)
     */
    private static final float VIEW_DEF_WIDTH = 176.F;
    /**
     * 默认高度
     */
    private static final float VIEW_DEF_HEIGHT = 145.F;

    /**
     * 话筒大碗的半径比例
     */
    private static final float SCALE_OF_BIG_CIRCLE_RADIO = 60.F / 580;
    /**
     * 话筒小尾巴的宽度比例
     */
    private static final float SCALE_OF_TAIL_WIDTH = 8.F / 580;
    /**
     * 话筒小尾巴的高度比例
     */
    private static final float SCALE_OF_TAIL_HEIGHT = 20.F / 580;
    /**
     * 话筒的倒角比例
     */
    private static final float SCALE_OF_TUBE_RECT_RADIO = 40.F / 580;
    /**
     * 话筒的高度比例
     */
    private static final float SCALE_OF_TUBE_RECT_HEIGHT = 114.F / 580;
    /**
     * 话筒的宽度比例
     */
    private static final float SCALE_OF_TUBE_RECT_WIDTH = 80.F / 580;
    /**
     * 开始绘制的y坐标比例
     */
    private static final float SCALE_OF_AUDIO_START = 274.F / 580;
    /**
     * 话筒开始绘制的比例起点y坐标
     */
    private static final float SCALE_OF_TUBE_RECT_START = 238.F / 580;
    /**
     * 文字开始绘制的y坐标比例
     */
    private static final float SCALE_OF_DESC_START = 370.F / 580;

    /**
     * 取消箭头的总高度 40.F / 140 (高度比例基准dp)
     */
    private static final float SCALE_OF_CANCEL_HEIGHT = 40.F / 140;
    /**
     * 取消箭头的总宽度比例
     */
    private static final float SCALE_OF_CANCEL_WIDTH = 24.F / 140;


    private float bigCircleRadio;
    private float tailWidth;
    private float tailHeight;
    private float tubeRectRadio;
    private float tubeRectHeight;
    private float tubeRectWidth;
    private float cancelTotalHeight;
    private float cancelTotalWidth;
    /**
     * 高度为基准,开始绘制的小尾巴中间点坐标
     */
    private AudioPoint startPoint;
    private AudioPoint audioTextPoint;
    private AudioPoint tuebRectStartPoint;

    private int audioTextColor;
    private int audioTextSize;
    private int audioBackgroundColor;
    private int audioCorners;
    private int audioStrokeColor;
    private int audioStrokeWidth;
    private int audioTubeFillColor;
    private int audioTextCancelColor;
    private int audioTubeColor;
    private int audioViewHeight;
    private int audioViewWidth;
    private int audioTubeLineWidth;

    private Paint audioFillPaint;
    private Paint audioTextPaint;
    private Paint audioTextCancelPaint;
    private Paint audioStrokePaint;
    private Paint audioTubePaint;
    private Paint audioTubeFillPaint;
    private Paint audioTailPaint;

    private RectF fillRoundRect;
    private RectF strokeRoundRect;
    private RectF tailRectF;
    private RectF bigCircleRectF;
    private RectF tubeRect;
    private RectF tubeFillRect;
    private RectF cancelLeftRectF;
    private RectF cancelArcRectF;
    private RectF cancelRightRectF;
    private Path arrowPath;

    private String audioNormalDesc;
    private String audioCancelDesc;

    /**
     * 绘制的模式取消或者正常
     */
    private boolean cancelMode;
    /**
     * 音量输入的大小转变成距离
     */
    private float volumeHeight;
    /**
     * 最大音量的高度
     */
    private float volumeMaxHeight;
    private float tubeFillTop;


    public VchatAudioStateView(Context context) {
        this(context, null);
    }

    public VchatAudioStateView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public VchatAudioStateView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        initAttrs(context, attrs, defStyleAttr);
        setBackgroundColor(audioBackgroundColor);
        initPaints();

    }

    /**
     * 初始化画笔
     */
    private void initPaints() {
        audioTextPaint = creatPaint(audioTextColor, audioTextSize, Paint.Style.FILL, 0);
        audioTextCancelPaint = creatPaint(audioTextCancelColor, audioTextSize, Paint.Style.FILL, 0);
        audioStrokePaint = creatPaint(audioStrokeColor, 0, Paint.Style.FILL, 0);
        audioTubePaint = creatTubePaint(audioTubeColor, 0, Paint.Style.STROKE, 0);
        audioTubeFillPaint = creatPaint(audioTubeFillColor, 0, Paint.Style.FILL, 0);
        audioFillPaint = creatPaint(audioBackgroundColor, 0, Paint.Style.FILL, 0);
        audioTailPaint = creatTubePaint(audioTubeColor, 0, Paint.Style.FILL, 0);
    }

    /**
     * 初始化自定义属性
     *
     * @param context      上线文
     * @param attrs        属性
     * @param defStyleAttr 默认style
     */
    private void initAttrs(Context context, AttributeSet attrs, int defStyleAttr) {
        TypedArray typedArray = context.obtainStyledAttributes(attrs, R.styleable.VchatAudioStateView);
//        TypedArray typedArray = context.getTheme().obtainStyledAttributes(attrs, R.styleable.VchatAudioStateView, defStyleAttr, R.style.DefaultVchatAudioStateStyle);
        int count = typedArray.getIndexCount();
        for (int i = 0; i < count; i++) {
            int attr = typedArray.getIndex(i);
            switch (attr) {
                case R.styleable.VchatAudioStateView_audioTextColor:
                    audioTextColor = typedArray.getColor(attr, Color.BLACK);
                    break;
                case R.styleable.VchatAudioStateView_audioTextSize:
                    audioTextSize = typedArray.getDimensionPixelSize(attr, 0);
                    break;
                case R.styleable.VchatAudioStateView_audioBackgroundColor:
                    audioBackgroundColor = typedArray.getColor(attr, Color.BLACK);
                    break;
                case R.styleable.VchatAudioStateView_audioCorners:
                    audioCorners = typedArray.getDimensionPixelOffset(attr, 0);
                    break;
                case R.styleable.VchatAudioStateView_audioStrokeColor:
                    audioStrokeColor = typedArray.getColor(attr, Color.BLACK);
                    break;
                case R.styleable.VchatAudioStateView_audioStrokeWidth:
                    audioStrokeWidth = typedArray.getDimensionPixelOffset(attr, 0);
                    break;
                case R.styleable.VchatAudioStateView_audioTubeFillColor:
                    audioTubeFillColor = typedArray.getColor(attr, Color.BLACK);
                    break;
                case R.styleable.VchatAudioStateView_audioTubeColor:
                    audioTubeColor = typedArray.getColor(attr, Color.BLACK);
                    break;
                case R.styleable.VchatAudioStateView_audioTextCancelColor:
                    audioTextCancelColor = typedArray.getColor(attr, Color.BLACK);
                    break;
                case R.styleable.VchatAudioStateView_audioTubeLineWidth:
                    audioTubeLineWidth = typedArray.getDimensionPixelOffset(attr, Color.BLACK);
                    break;
                case R.styleable.VchatAudioStateView_audioNormalDesc:
                    audioNormalDesc = typedArray.getString(attr);
                    break;
                case R.styleable.VchatAudioStateView_audioCancelDesc:
                    audioCancelDesc = typedArray.getString(attr);
                    break;
                default:
                    break;
            }
        }
        typedArray.recycle();
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        audioViewHeight = h;
        audioViewWidth = w;

        bigCircleRadio = w * SCALE_OF_BIG_CIRCLE_RADIO;
        tailWidth = w * SCALE_OF_TAIL_WIDTH;
        tailHeight = w * SCALE_OF_TAIL_HEIGHT;
        tubeRectRadio = w * SCALE_OF_TUBE_RECT_RADIO;
        tubeRectWidth = w * SCALE_OF_TUBE_RECT_WIDTH;
        tubeRectHeight = w * SCALE_OF_TUBE_RECT_HEIGHT;
        cancelTotalHeight = h * SCALE_OF_CANCEL_HEIGHT;
        cancelTotalWidth = h * SCALE_OF_CANCEL_WIDTH;

        startPoint = new AudioPoint(w * 0.5F, w * SCALE_OF_AUDIO_START);
        audioTextPoint = new AudioPoint(w * 0.5F, w * SCALE_OF_DESC_START);
        tuebRectStartPoint = new AudioPoint(w * 0.5F, w * SCALE_OF_TUBE_RECT_START);

        // 给画笔设定宽度
        audioTubePaint.setStrokeWidth(tailWidth);
        audioTubeFillPaint.setXfermode(xFermode);

        strokeRoundRect = new RectF(0, 0, audioViewWidth, audioViewHeight);
        fillRoundRect = new RectF(audioStrokeWidth, audioStrokeWidth, audioViewWidth - audioStrokeWidth, audioViewHeight - audioStrokeWidth);

        float tailLeft = audioViewWidth * 0.5F - tailWidth * 0.5F;
        float tailTop = startPoint.y - tailHeight;
        float tailRight = audioViewWidth * 0.5F + tailWidth * 0.5F;
        float tailBottom = startPoint.y;
        tailRectF = new RectF(tailLeft, tailTop, tailRight, tailBottom);

        //组装外面的大碗
        float bigCircleLeft = audioViewWidth * 0.5F - bigCircleRadio;
        float bigCircleRight = audioViewWidth * 0.5F + bigCircleRadio;
        float bigCircleBottom = tailRectF.top;
        float bigCircleTop = bigCircleBottom - bigCircleRadio * 2;
        bigCircleRectF = new RectF(bigCircleLeft, bigCircleTop, bigCircleRight, bigCircleBottom);

        // 组装话筒的圆角矩形
        float tubeLeft = audioViewWidth * 0.5F - tubeRectWidth * 0.5F;
        float tubeRight = audioViewWidth * 0.5F + tubeRectWidth * 0.5F;
        float tubeBottom = tuebRectStartPoint.y;
        float tubeTop = tubeBottom - tubeRectHeight;
        tubeRect = new RectF(tubeLeft, tubeTop, tubeRight, tubeBottom);

        // 记录最大音量的距离
        volumeMaxHeight = tubeRect.bottom - tubeRect.top;

        // 组装话筒中根据语音音量大小要改变的灰色填充北京,其中要改变的是矩形的高度范围
        float tubeFillLeft = tubeLeft + tailWidth * 0.5F;
        float tubeFillRight = tubeRight - tailWidth * 0.5F;
        float tubeFillBottom = tubeBottom - tailWidth * 0.5F;

        tubeFillTop = (tubeTop + tailWidth * 0.5F) + volumeHeight;
        tubeFillRect = new RectF(tubeFillLeft, tubeFillTop, tubeFillRight, tubeFillBottom);

        // 组装取消模式左边的矩形区域
        float cancelLeft = audioViewWidth * 0.5F - cancelTotalWidth * 0.5F;
        float cancelRight = cancelLeft + tailWidth * 1.F;
        float cancelBottom = audioViewHeight * 0.5F;
        float cancelTop = cancelBottom - cancelTotalHeight + tubeRectRadio;
        cancelLeftRectF = new RectF(cancelLeft, cancelTop, cancelRight, cancelBottom);

        // 组织取消模式上面的弧形区域
        float cancelArcLeft = cancelLeftRectF.left + tailWidth * 0.5F;
        float cancelArcTop = audioViewHeight * 0.5F - cancelTotalHeight;
        float cancelArcRight = cancelArcLeft + tubeRectRadio * 2 + tailWidth * 0.5F;
        float cancelArcBottom = cancelArcTop + tubeRectRadio * 2;
        cancelArcRectF = new RectF(cancelArcLeft, cancelArcTop, cancelArcRight, cancelArcBottom);

        // 组装取消模式右边的矩形区域
        float cancelRightLeft = cancelArcRectF.right - tailWidth * 0.5F;
        float cancelRightTop = cancelLeftRectF.top;
        float cancelRightRight = cancelRightLeft + tailWidth;
        float cancelRightBottom = cancelLeftRectF.bottom - 0.5F * (cancelLeftRectF.bottom - cancelLeftRectF.top);
        cancelRightRectF = new RectF(cancelRightLeft, cancelRightTop, cancelRightRight, cancelRightBottom);

        // 组装箭头数据
        float arrowTopX = cancelRightRectF.left + tailWidth * 0.5F;
        float arrowTopY = cancelRightRectF.bottom + tailWidth * 0.5F;
        float cons = 2.5F;
        float startX = arrowTopX - tailWidth * cons;
        float startY = arrowTopY - tailWidth * cons;
        float endX = arrowTopX + tailWidth * cons;
        float endY = arrowTopY - tailWidth * cons;
        arrowPath = new Path();
        arrowPath.moveTo(startX, startY);
        arrowPath.lineTo(arrowTopX, arrowTopY);
        arrowPath.lineTo(endX, endY);

    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int widthMode = MeasureSpec.getMode(widthMeasureSpec);
        int heightMode = MeasureSpec.getMode(heightMeasureSpec);

        int widthMeasure = 0;
        int heightMeasure = 0;

        if (widthMode == MeasureSpec.AT_MOST || widthMode == MeasureSpec.UNSPECIFIED) {
            widthMeasure = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, VIEW_DEF_WIDTH, getContext().getResources().getDisplayMetrics());
            widthMeasureSpec = MeasureSpec.makeMeasureSpec(widthMeasure, MeasureSpec.EXACTLY);
        }

        if (heightMode == MeasureSpec.AT_MOST || heightMode == MeasureSpec.UNSPECIFIED) {
            heightMeasure = (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, VIEW_DEF_HEIGHT, getResources().getDisplayMetrics());
            heightMeasureSpec = MeasureSpec.makeMeasureSpec(heightMeasure, MeasureSpec.EXACTLY);
        }

        int viewMeasureSpec = widthMeasure - heightMeasure >= 0 ? heightMeasureSpec : widthMeasureSpec;
        super.onMeasure(viewMeasureSpec, viewMeasureSpec);
    }


    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        drawStrokeBg(canvas);
        drawFillBg(canvas);
        if (cancelMode) {
            drawTubeCancel(canvas);
            drawAudioCancelDesc(canvas, audioCancelDesc);
        } else {
            drawTube(canvas);
            drawAudioDesc(canvas, audioNormalDesc);
        }
    }

    /**
     * 创建画笔
     *
     * @return 画笔
     */
    private Paint creatPaint(int paintColor, int textSize, Paint.Style style, int lineWidth) {
        Paint paint = new Paint();
        paint.setColor(paintColor);
        paint.setAntiAlias(true);
        paint.setStrokeWidth(lineWidth);
        paint.setDither(true);
        paint.setTextSize(textSize);
        paint.setStyle(style);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        return paint;
    }


    private Paint creatTubePaint(int paintColor, int textSize, Paint.Style style, int lineWidth) {
        Paint paint = new Paint();
        paint.setColor(paintColor);
        paint.setAntiAlias(true);
        paint.setStrokeWidth(lineWidth);
        paint.setDither(true);
        paint.setTextSize(textSize);
        paint.setStyle(style);
        return paint;
    }


    /**
     * 绘制描述文案
     *
     * @param canvas    画不
     * @param audioDesc 文案描述
     */
    private void drawAudioDesc(Canvas canvas, String audioDesc) {
        AudioPoint audioPoint = measureTextSize(audioTextPaint, audioDesc);
        float textY = audioTextPoint.y + audioPoint.y;
        float textX = audioViewWidth * 0.5F - audioPoint.x * 0.5F;
        canvas.drawText(audioDesc, textX, textY, audioTextPaint);
    }


    private void drawAudioCancelDesc(Canvas canvas, String audioDesc) {
        AudioPoint audioPoint = measureTextSize(audioTextCancelPaint, audioDesc);
        float textY = audioTextPoint.y + audioPoint.y;
        float textX = audioViewWidth * 0.5F - audioPoint.x * 0.5F;
        canvas.drawText(audioDesc, textX, textY, audioTextCancelPaint);
    }

    /**
     * 绘制取消的图案
     *
     * @param canvas 画布
     */
    private void drawTubeCancel(Canvas canvas) {
        drawCancelLeftRect(canvas);
        drawCancelArc(canvas);
        drawCancelRightRect(canvas);
        drawCancelArrowPath(canvas);
    }

    /**
     * 绘制箭头
     *
     * @param canvas 画布
     */
    private void drawCancelArrowPath(Canvas canvas) {
        audioTailPaint.setStyle(Paint.Style.STROKE);
        audioTailPaint.setStrokeWidth(tailWidth);
        canvas.drawPath(arrowPath, audioTailPaint);
        audioTailPaint.setStrokeWidth(0);
        audioTailPaint.setStyle(Paint.Style.FILL);
    }

    /**
     * 绘制取消录音右边的矩形
     *
     * @param canvas 画布
     */
    private void drawCancelRightRect(Canvas canvas) {
        canvas.drawRect(cancelRightRectF, audioTailPaint);
    }

    /**
     * 绘制取消录音上面的半圆
     *
     * @param canvas 画布
     */
    private void drawCancelArc(Canvas canvas) {
        audioTailPaint.setStyle(Paint.Style.STROKE);
        audioTailPaint.setStrokeWidth(tailWidth);
        canvas.drawArc(cancelArcRectF, -180, 180, false, audioTailPaint);
        audioTailPaint.setStrokeWidth(0);
        audioTailPaint.setStyle(Paint.Style.FILL);

    }

    /**
     * 绘制取消录音左边的矩形
     *
     * @param canvas 画布
     */
    private void drawCancelLeftRect(Canvas canvas) {
        canvas.drawRect(cancelLeftRectF, audioTailPaint);
    }

    /**
     * 绘制话筒
     *
     * @param canvas 画布
     */
    private void drawTube(Canvas canvas) {
        drawTail(canvas);
        drawBigCircle(canvas);
        drawTubeRect(canvas);
        drawTubeFillRect(canvas);

    }

    /**
     * 绘制话筒填充
     * 利用画布模式.来取交集
     *
     * @param canvas 画布
     */
    private void drawTubeFillRect(Canvas canvas) {
        audioTubePaint.setXfermode(xFermode);
        audioTubePaint.setColor(audioTubeFillColor);
        audioTubePaint.setStyle(Paint.Style.FILL);
        canvas.drawRect(tubeFillRect, audioTubePaint);
        audioTubePaint.setXfermode(null);
        audioTubePaint.setColor(audioTubeColor);
        audioTubePaint.setStyle(Paint.Style.STROKE);
    }

    /**
     * 绘制话筒
     *
     * @param canvas 画布
     */
    private void drawTubeRect(Canvas canvas) {
        canvas.drawRoundRect(tubeRect, tubeRectRadio + tailWidth, tubeRectRadio, audioTubePaint);
    }

    /**
     * 绘制话筒下面 大碗
     *
     * @param canvas 画布
     */
    private void drawBigCircle(Canvas canvas) {
        canvas.drawArc(bigCircleRectF, 0, 180, false, audioTubePaint);
    }

    /**
     * 绘制小尾巴
     *
     * @param canvas 画布
     */
    private void drawTail(Canvas canvas) {
        canvas.drawRect(tailRectF, audioTailPaint);
    }

    /**
     * 绘制话筒填充色
     *
     * @param canvas 画布
     */
    private void drawFillBg(Canvas canvas) {
        canvas.drawRoundRect(fillRoundRect, audioCorners, audioCorners, audioFillPaint);
    }

    /**
     * 绘制描边背景
     *
     * @param canvas 画布
     */
    private void drawStrokeBg(Canvas canvas) {
        canvas.drawRoundRect(strokeRoundRect, audioCorners, audioCorners, audioStrokePaint);
    }


    /**
     * 坐标对象
     */
    class AudioPoint {
        public float x;
        public float y;

        AudioPoint() {
        }

        AudioPoint(float x, float y) {
            this.x = x;
            this.y = y;
        }
    }


    /**
     * 返回文字的宽和高,x代表宽,y代表高度
     *
     * @param textPaint 画笔
     * @param text      文字
     * @return 文字的宽和高
     */
    private AudioPoint measureTextSize(Paint textPaint, String text) {
        AudioPoint point = new AudioPoint();
        if (!TextUtils.isEmpty(text)) {
            point.x = textPaint.measureText(text);
            Paint.FontMetrics fm = textPaint.getFontMetrics();
            point.y = (float) Math.ceil(fm.descent - fm.top);
        }
        return point;
    }

    /**
     * 设置绘制的模式,是否为取消模式
     *
     * @param cancelMode 模式
     */
    public void setCancelMode(boolean cancelMode) {
        this.cancelMode = cancelMode;
        invalidate();
    }

    /**
     * 音量大小百分比
     *
     * @param percent 百分比
     */
    public void updateVolume(float percent) {
        volumeHeight = volumeMaxHeight - volumeMaxHeight * percent;
        tubeFillRect.top = tubeFillTop + volumeHeight;
        invalidate();
    }

    public void setAudioNormalDesc(String audioNormalDesc) {
        this.audioNormalDesc = audioNormalDesc;
        invalidate();
    }

    public void setAudioCancelDesc(String audioCancelDesc) {
        this.audioCancelDesc = audioCancelDesc;
    }
}

