package com.yuyin.live.ui.user.dialog;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.reslibrarytwo.model.HnSignAddModel;
import com.yuyin.live.R;

/**
 * 类描述：宝箱开启
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnSignBoxOpenDialog extends DialogFragment {

    private BaseActivity mActivity;


    public static HnSignBoxOpenDialog getInstance(HnSignAddModel.DBean bean) {
        HnSignBoxOpenDialog dialog = new HnSignBoxOpenDialog();
        Bundle bundle = new Bundle();
        bundle.putSerializable("bean", bean);
        dialog.setArguments(bundle);
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {

        HnSignAddModel.DBean bean = (HnSignAddModel.DBean) getArguments().getSerializable("bean");

        View view = View.inflate(mActivity, R.layout.dialog_sign_box_open, null);
        FrescoImageView mIvImg = view.findViewById(R.id.mIvImg);
        TextView mTvName = view.findViewById(R.id.mTvName);

        FrescoExtKt.setControllerDefUrl(mIvImg, bean.getSpecial_goods_image());
        //'avatar_frame(头饰)', 'mount(座驾)', 'score(积分)', 'bubble(气泡)'
        if ("avatar_frame".equals(bean.getSpecial_goods_category())) {
            mTvName.setText("【头饰】 " + bean.getSpecial_goods_name());
        } else if ("mount".equals(bean.getSpecial_goods_category())) {
            mTvName.setText("【座驾】 " + bean.getSpecial_goods_name());
        } else if ("bubble".equals(bean.getSpecial_goods_category())) {
            mTvName.setText("【气泡】 " + bean.getSpecial_goods_name());
        } else {
            FrescoExtKt.setControllerDefRes(mIvImg,R.drawable.icon_sign_box_open_integral);
            mTvName.setText("【积分】 获得积分+" + bean.getScore());
        }

        Dialog dialog = new Dialog(mActivity, R.style.PXRightDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(true);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.CENTER);
        //初始化组件
        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth() * 0.8f);
        alertWindow.setAttributes(params);

        return dialog;
    }


    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "boxOpen");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }

    @Override
    public void dismiss() {
        super.dismiss();
        if (mListener != null) {
            mListener.onDismiss();
        }
    }

    private OnDismissDialogListener mListener;

    public interface OnDismissDialogListener {
        void onDismiss();
    }

    public HnSignBoxOpenDialog setOnDismissDialogListener(OnDismissDialogListener listener) {
        this.mListener = listener;
        return this;
    }
}

