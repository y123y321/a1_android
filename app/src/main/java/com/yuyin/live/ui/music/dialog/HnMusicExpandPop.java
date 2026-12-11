package com.yuyin.live.ui.music.dialog;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.PopupWindow;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.core.widget.PopupWindowCompat;

import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnUiUtils;
import com.reslibrarytwo.model.HnMusicListUserModel;
import com.yuramax.module_debug.ScreenUtils;
import com.yuyin.live.R;

public class HnMusicExpandPop extends PopupWindow {

    private int mWidth = ViewGroup.LayoutParams.WRAP_CONTENT;
    private int mHeight = ViewGroup.LayoutParams.WRAP_CONTENT;
    private View mAnchorView;

    private LinearLayout llRoot;
    private HnMusicListUserModel.DBean.ListBean item;
    private int pos;

    public HnMusicExpandPop(Context context) {
        super(context);
        initView(context);
        setPopConfig();
    }

    private void initView(Context context) {
        View parentView = View.inflate(context, R.layout.pop_music_private, null);
        parentView.findViewById(R.id.tvDelete).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listener != null) {
                    listener.onDelete(item, pos);
                }
            }
        });
        parentView.findViewById(R.id.tvReport).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listener != null && item != null) {
                    listener.onReport(item.getMusic_source_id());
                }
                dismiss();
            }
        });
        llRoot = parentView.findViewById(R.id.llRoot);
        setContentView(parentView);
    }

    private void setPopConfig() {
        this.setWidth(HnDimenUtil.dp2px(HnUiUtils.getContext(), 96));
//        this.setHeight(ViewGroup.LayoutParams.WRAP_CONTENT);
        this.setHeight(HnDimenUtil.dp2px(HnUiUtils.getContext(), 110));
        // 设置弹出窗体可点击
        this.setFocusable(true);
        this.setOutsideTouchable(true);// 设置外部触摸会关闭窗口
        // 允许点击外部消失
        this.setBackgroundDrawable(new BitmapDrawable());//注意这里如果不设置，下面的setOutsideTouchable(true);允许点击外部消失会失效
    }

    public void showUp(View v, HnMusicListUserModel.DBean.ListBean item, int pos) {
        this.item = item;
        this.pos = pos;
        mAnchorView = v;
        final View contentView = getContentView();
        contentView.getViewTreeObserver().addOnGlobalLayoutListener(mOnGlobalLayoutListener);
        setClippingEnabled(true);
        contentView.measure(makeDropDownMeasureSpec(getWidth()), makeDropDownMeasureSpec(getHeight()));
        final int measuredW = contentView.getMeasuredWidth();
        final int measuredH = contentView.getMeasuredHeight();
        int x = calculateX(v, measuredW, 0);

        int screenHeight = ScreenUtils.getScreenHeight(contentView.getContext());
        final int[] anchorLoc = new int[2];
        v.getLocationOnScreen(anchorLoc);
        final boolean isNeedShowUp = (screenHeight - anchorLoc[1] - v.getHeight() < measuredH);
        if (llRoot != null) {
            if (isNeedShowUp) {
                llRoot.setBackground(ContextCompat.getDrawable(llRoot.getContext(), R.drawable.icon_third_bg_reserve));
            } else {
                llRoot.setBackground(ContextCompat.getDrawable(llRoot.getContext(), R.drawable.icon_third_bg));
            }
        }

        PopupWindowCompat.showAsDropDown(this, v, x, 0, Gravity.NO_GRAVITY);
    }

    private static int makeDropDownMeasureSpec(int measureSpec) {
        return View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(measureSpec), getDropDownMeasureSpecMode(measureSpec));
    }

    private static int getDropDownMeasureSpecMode(int measureSpec) {
        switch (measureSpec) {
            case ViewGroup.LayoutParams.WRAP_CONTENT:
                return View.MeasureSpec.UNSPECIFIED;
            default:
                return View.MeasureSpec.EXACTLY;
        }
    }

    private final ViewTreeObserver.OnGlobalLayoutListener mOnGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() {
        @Override
        public void onGlobalLayout() {
            mWidth = getContentView().getWidth();
            mHeight = getContentView().getHeight();
            updateLocation(mWidth, mHeight, mAnchorView);
            removeGlobalLayoutListener();
        }
    };

    private void updateLocation(int width, int height, @NonNull View anchor) {
        int x = calculateX(anchor, width, 0);
        update(anchor, x, 0, width, height);
    }

    private int calculateX(View anchor, int measuredW, int x) {
        x += anchor.getWidth() / 2 - measuredW / 2;
        return x;
    }

    private void removeGlobalLayoutListener() {
        if (getContentView() != null) {
            getContentView().getViewTreeObserver().removeOnGlobalLayoutListener(mOnGlobalLayoutListener);
        }
    }

    @Override
    public void dismiss() {
        super.dismiss();
        removeGlobalLayoutListener();
    }

    private OnMoreClickListener listener;

    public void setListener(OnMoreClickListener listener) {
        this.listener = listener;
    }

    public interface OnMoreClickListener {
        void onDelete(HnMusicListUserModel.DBean.ListBean item, int pos);

        void onReport(String id);
    }
}
