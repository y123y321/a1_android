package com.yuyin.live.ui.account.dailog;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;

import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnUiUtils;
import com.yuyin.live.R;
import com.yuyin.live.ui.account.activity.HnCoinBillActivity;

/**
 * 金币流水选项
 * 创建人：刘勇
 * 修改备注：
 * Version:  1.0.0
 */

public class HnCoinBillTypePop extends PopupWindow implements View.OnClickListener {
    //day：日，week：周，month：月，all：总


    private View parentView;

    public HnCoinBillTypePop(Context context) {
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
        parentView = View.inflate(context, R.layout.pop_coin_bill, null);
        parentView.findViewById(R.id.mTvAll).setOnClickListener(this);
        parentView.findViewById(R.id.mTvRecharge).setOnClickListener(this);
        parentView.findViewById(R.id.mTvExpense).setOnClickListener(this);
        setContentView(parentView);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.mTvAll:
                if (listener != null)
                    listener.itemClick("", HnCoinBillActivity.BILL_ALL);

                break;
            case R.id.mTvRecharge:
                if (listener != null)
                    listener.itemClick("", HnCoinBillActivity.BILL_INCR);
                break;
            case R.id.mTvExpense:
                if (listener != null)
                    listener.itemClick("", HnCoinBillActivity.BILL_DESC);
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
        this.setWidth(HnDimenUtil.dp2px(HnUiUtils.getContext(), 96));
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
    public void showUp(View v) {
        //在控件上方显示
        this.showAsDropDown(v, 0, -HnDimenUtil.dp2px(HnUiUtils.getContext(), 0));
    }

    private OnItemClickListener listener;

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    public interface OnItemClickListener {
        void itemClick(String name, String type);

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
