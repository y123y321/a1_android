package com.yuyin.live.ui.music.dialog;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;

import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnUiUtils;
import com.yuyin.live.R;
import com.hn.library.ext.ExtKt;

public class HnAddMusicPop extends PopupWindow {

    public HnAddMusicPop(Context context) {
        super(context);
        initView(context);
        setPopConfig();
    }

    private void setPopConfig() {
        this.setWidth(HnDimenUtil.dp2px(HnUiUtils.getContext(), 96));
        this.setHeight(ViewGroup.LayoutParams.WRAP_CONTENT);
        // 设置弹出窗体可点击
        this.setFocusable(true);
        this.setOutsideTouchable(true);// 设置外部触摸会关闭窗口
        // 允许点击外部消失
        this.setBackgroundDrawable(new BitmapDrawable());//注意这里如果不设置，下面的setOutsideTouchable(true);允许点击外部消失会失效
    }

    private void initView(Context context) {
        View parentView = View.inflate(context, R.layout.pop_music_add, null);
        TextView tvMyList = parentView.findViewById(R.id.tvMyList);
        TextView tvUploadMusic = parentView.findViewById(R.id.tvUploadMusic);
        if (tvMyList != null) {
            ExtKt.onClick(tvMyList, 1000, textView -> {
                if (onPopClickListener != null) {
                    onPopClickListener.onMyListClick();
                }
                dismiss();
                return null;
            });
            ExtKt.onClick(tvUploadMusic, 1000, textView -> {
                if (onPopClickListener != null) {
                    onPopClickListener.onUploadMusicClick();
                }
                dismiss();
                return null;
            });
        }
        setContentView(parentView);
    }

    public void showUp(View v) {
        //在控件上方显示
        this.showAsDropDown(v, 0, -HnDimenUtil.dp2px(HnUiUtils.getContext(), 2));
    }

    interface OnPopClickListener {
        void onMyListClick();

        void onUploadMusicClick();
    }

    private OnPopClickListener onPopClickListener;

    public void setOnPopClickListener(OnPopClickListener onPopClickListener) {
        this.onPopClickListener = onPopClickListener;
    }
}
