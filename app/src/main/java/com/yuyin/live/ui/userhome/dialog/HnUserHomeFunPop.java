package com.yuyin.live.ui.userhome.dialog;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;

import com.hn.library.control.HnUserControl;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnUiUtils;
import com.yuyin.live.R;
import com.hn.library.ext.ExtKt;

/**
 * 用户主页功能弹窗
 * 创建人：刘勇
 * 修改备注：
 * Version:  1.0.0
 */

public class HnUserHomeFunPop extends PopupWindow implements View.OnClickListener {
    //day：日，week：周，month：月，all：总

    public static final String Black = "black";
    public static final String Report = "report";
    public static final String Share = "share";
    public static final String Ban = "ban";

    private View parentView, mViewLine1, mViewLine2;
    private TextView mTvBlack, mTvReport,tvBanAccount;

    public HnUserHomeFunPop(Context context) {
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
        parentView = View.inflate(context, R.layout.pop_user_home_fun, null);
        mTvBlack = parentView.findViewById(R.id.mTvBlack);
        mTvReport = parentView.findViewById(R.id.mTvReport);
        tvBanAccount = parentView.findViewById(R.id.tvBanAccount);
        mViewLine1 = parentView.findViewById(R.id.mViewLine1);
//        mViewLine2 = parentView.findViewById(R.id.mViewLine2);
        if (tvBanAccount != null){
            ExtKt.visible(tvBanAccount,HnUserControl.getInstance().meIsMaster());
        }
        mTvBlack.setOnClickListener(this);
        parentView.findViewById(R.id.mTvReport).setOnClickListener(this);
        parentView.findViewById(R.id.mTvShare).setOnClickListener(this);
        parentView.findViewById(R.id.tvBanAccount).setOnClickListener(this);
        setContentView(parentView);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.mTvBlack:
                if (listener != null)
                    listener.itemClick("", Black);

                break;
            case R.id.mTvReport:
                if (listener != null)
                    listener.itemClick("", Report);
                break;
            case R.id.mTvShare:
                if (listener != null)
                    listener.itemClick("", Share);
                break;
            case R.id.tvBanAccount:
                if (listener != null)
                    listener.itemClick("", Ban);
                break;
        }
        dismiss();
    }

    public void setBlack(String state, boolean isMe) {
        if (isMe) {
            if (mTvBlack != null) mTvBlack.setVisibility(View.GONE);
            if (mTvReport != null) mTvReport.setVisibility(View.GONE);
            if (mViewLine1 != null) mViewLine1.setVisibility(View.GONE);
            if (mViewLine2 != null) mViewLine2.setVisibility(View.GONE);
        } else {
            if (mTvBlack != null) mTvBlack.setVisibility(View.VISIBLE);
            if (mTvReport != null) mTvReport.setVisibility(View.VISIBLE);
            if (mViewLine1 != null) mViewLine1.setVisibility(View.VISIBLE);
            if (mViewLine2 != null) mViewLine2.setVisibility(View.VISIBLE);
        }
        if (mTvBlack != null) {
            mTvBlack.setText("Y".equals(state) ? R.string.room_black_cancel : R.string.room_black_set);
        }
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
    public void showUp(View v, String state) {
        if (mTvBlack != null)
            mTvBlack.setText("Y".equals(state) ? R.string.room_black_cancel : R.string.room_black_set);
        //在控件上方显示
        this.showAsDropDown(v, 0, -HnDimenUtil.dp2px(HnUiUtils.getContext(), 2));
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
