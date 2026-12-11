package com.yuyin.live.ui.home.dailog;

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
 * 选择性别选项
 * 创建人：刘勇
 * 修改备注：
 * Version:  1.0.0
 */

public class HnMatchSelectPop extends PopupWindow implements View.OnClickListener {


    private View parentView;
    private TextView mTvOnlyGirl, mTvOnlyBoy, mTvLookAll;

    public HnMatchSelectPop(Context context) {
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
        parentView = View.inflate(context, R.layout.pop_match_select, null);

        mTvOnlyGirl = parentView.findViewById(R.id.mTvOnlyGirl);
        mTvOnlyGirl.setOnClickListener(this);
        mTvOnlyBoy = parentView.findViewById(R.id.mTvOnlyBoy);
        mTvOnlyBoy.setOnClickListener(this);
        mTvLookAll = parentView.findViewById(R.id.mTvLookAll);
        mTvLookAll.setOnClickListener(this);
        setContentView(parentView);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.mTvLookAll:
                if (listener != null)
                    listener.itemClick(HnConstants.ALLSEX);
                break;
            case R.id.mTvOnlyGirl:
                if (listener != null)
                    listener.itemClick(HnConstants.GIRL);
                break;
            case R.id.mTvOnlyBoy:
                if (listener != null)
                    listener.itemClick(HnConstants.BOY);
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
        this.setWidth(HnDimenUtil.dp2px(HnUiUtils.getContext(), 102));
        this.setHeight(ViewGroup.LayoutParams.WRAP_CONTENT);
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
    public void showUp(View v, String type) {
        if (HnConstants.GIRL.equals(type)) {
            if (mTvOnlyGirl != null) mTvOnlyGirl.setSelected(true);
            if (mTvOnlyBoy != null) mTvOnlyBoy.setSelected(false);
            if (mTvLookAll != null) mTvLookAll.setSelected(false);
        } else if (HnConstants.BOY.equals(type)) {
            if (mTvOnlyBoy != null) mTvOnlyBoy.setSelected(true);
            if (mTvLookAll != null) mTvLookAll.setSelected(false);
            if (mTvOnlyGirl != null) mTvOnlyGirl.setSelected(false);
        } else {
            if (mTvLookAll != null) mTvLookAll.setSelected(true);
            if (mTvOnlyGirl != null) mTvOnlyGirl.setSelected(false);
            if (mTvOnlyBoy != null) mTvOnlyBoy.setSelected(false);
        }

        //在控件上方显示
        this.showAsDropDown(v, 0, HnDimenUtil.dp2px(HnUiUtils.getContext(), 16));
    }

    private OnItemClickListener listener;

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    public interface OnItemClickListener {
        void itemClick(String type);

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
