package com.yuyin.live.ui.heartbeat.dialog;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import com.yuyin.live.R;
import com.yuyin.live.base.dialog.BaseDialogFragment;
import com.yuyin.live.base.dialog.DialogBuilder;

/**
 * 创建日期：2022/3/25 7:10 下午
 *
 * @author lixiaodong
 * @version 1.0
 * 类说明：心动页面警告弹窗
 */
public class HnHeartbeatAlertDialog extends BaseDialogFragment {
    private static final String DESCRIPTION_TEXT = "descriptionText";
    private static final String CANCEL_TEXT = "cancelText";
    private static final String CONFIRM_TEXT = "confirmText";

    public HnHeartbeatAlertDialog() {
        super();
    }

    public HnHeartbeatAlertDialog(DialogBuilder builder) {
        super(builder);
    }

    /**
     * 创建弹窗
     *
     * @param descriptionText 描述的文字
     * @param cancelText      取消按钮的文字
     * @param confirmText     确认按钮的文字
     * @return
     */
    public static HnHeartbeatAlertDialog getInstance(String descriptionText, String cancelText, String confirmText) {
        Bundle args = new Bundle();
        args.putString(DESCRIPTION_TEXT, descriptionText);
        args.putString(CANCEL_TEXT, cancelText);
        args.putString(CONFIRM_TEXT, confirmText);

        DialogBuilder builder = new DialogBuilder();
        builder.setResId(R.layout.dialog_heartbeat_alert);
        builder.setShowBottomEnable(false);
        builder.setBundle(args);
        builder.setMargin(40);
        return new HnHeartbeatAlertDialog(builder);
    }


    @Override
    protected void initView(View rootView) {
        super.initView(rootView);
        TextView tvDes = rootView.findViewById(R.id.tv_des);
        TextView tvCancel = rootView.findViewById(R.id.tv_cancel);
        TextView tvConfirm = rootView.findViewById(R.id.tv_confirm);
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            String descriptionText = arguments.getString(DESCRIPTION_TEXT);
            String cancelText = arguments.getString(CANCEL_TEXT);
            String confirmText = arguments.getString(CONFIRM_TEXT);
            tvDes.setText(descriptionText);
            tvCancel.setText(cancelText);
            tvConfirm.setText(confirmText);
        }

        tvCancel.setOnClickListener((view) -> {
            dismissAllowingStateLoss();
            if (mOnConfirmListener != null) mOnConfirmListener.onCancel();
        });
        tvConfirm.setOnClickListener((view) -> {
            dismissAllowingStateLoss();
            if (mOnConfirmListener != null) mOnConfirmListener.onConfirm();
        });

    }

    private OnConfirmListener mOnConfirmListener;

    public void setOnConfirmListener(OnConfirmListener listener) {
        mOnConfirmListener = listener;
    }

    public interface OnConfirmListener {
        void onConfirm();

        default void onCancel() {

        }
    }
    @Override
    public void onStart() {
        super.onStart();
        if (getDialog() != null) {
            getDialog().getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        }
    }
}
