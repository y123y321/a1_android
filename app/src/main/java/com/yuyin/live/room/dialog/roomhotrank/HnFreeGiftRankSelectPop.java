package com.yuyin.live.room.dialog.roomhotrank;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;

import com.hn.library.config.HnConstants;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnUiUtils;
import com.yuyin.live.R;

/**
 *实时热度排名 时间选择
 * 创建人：刘勇
 * 修改备注：
 * Version:  1.0.0
 */

public class HnFreeGiftRankSelectPop extends PopupWindow implements View.OnClickListener {


    private View parentView;
    private TextView mTvNow, mTvUp;

    public HnFreeGiftRankSelectPop(Context context) {
        super(context);
        initView(context);
        setPopConfig();
    }

    /**
     * 初始化控件
     *
     * @param context
     */
    private void initView(Context context) {
        parentView = View.inflate(context, R.layout.pop_free_gift_rank_select, null);

        mTvNow = parentView.findViewById(R.id.mTvNow);
        mTvNow.setOnClickListener(this);
        mTvUp = parentView.findViewById(R.id.mTvUp);
        mTvUp.setOnClickListener(this);
        setContentView(parentView);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.mTvNow:
                if (listener != null)
                    listener.itemClick(true,mTvNow.getText().toString());
                break;
            case R.id.mTvUp:
                if (listener != null)
                    listener.itemClick(false,mTvUp.getText().toString());
                break;

        }
        dismiss();
    }


    /**
     * 配置弹出框属性
     *
     * @updateInfo (此处输入修改内容, 若无修改可不写.)
     */
    private void setPopConfig() {
        this.setWidth(HnDimenUtil.dp2px(HnUiUtils.getContext(), 166));
        this.setHeight(HnDimenUtil.dp2px(HnUiUtils.getContext(), 81));
        // 设置弹出窗体可点击
        this.setFocusable(true);
        this.setOutsideTouchable(true);// 设置外部触摸会关闭窗口
        //添加pop窗口关闭事件
        this.setOnDismissListener(new poponDismissListener());
        // 允许点击外部消失
        this.setBackgroundDrawable(new BitmapDrawable());//注意这里如果不设置，下面的setOutsideTouchable(true);允许点击外部消失会失效
    }


    /**
     * 设置显示在v下方(以v的左边距为开始位置)
     *
     * @param v
     */
    public void showUp(View v, boolean  now) {
        if (now) {
            if (mTvNow != null) mTvNow.setSelected(true);
            if (mTvUp != null) mTvUp.setSelected(false);
        } else {
            if (mTvNow != null) mTvNow.setSelected(false);
            if (mTvUp != null) mTvUp.setSelected(true);
        }
        //在控件上方显示
        this.showAsDropDown(v, 0, 0);
    }

    private OnItemClickListener listener;

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    public interface OnItemClickListener {
        void itemClick(boolean now,String text);

        void dismissLis();
    }


    class poponDismissListener implements OnDismissListener {

        @Override
        public void onDismiss() {
            if (listener != null)
                listener.dismissLis();
        }

    }
}
