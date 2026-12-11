package com.yuyin.live.live.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentManager;

import com.hn.library.base.BaseActivity;
import com.hn.library.control.HnUserControl;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUtils;
import com.reslibrarytwo.model.HnBannerModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.web.HnWebActivity;
import com.hn.library.ext.ExtKt;


/**
 * 开播实名认证提醒
 */
public class HnRealNameHintDialog extends AppCompatDialogFragment {

    private static HnRealNameHintDialog sDialog;
    private BaseActivity mActivity;
    private ImageView ivCheck;

    public static HnRealNameHintDialog newInstance() {
        Bundle args = new Bundle();
        if (sDialog == null){
            sDialog = new HnRealNameHintDialog();
        }
        sDialog.setArguments(args);
        return sDialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        View view = View.inflate(mActivity, R.layout.dialog_real_name_hint, null);
        ivCheck = view.findViewById(R.id.ivCheck);
        if (ivCheck != null){
            ivCheck.setSelected(false);
            ExtKt.onClick(ivCheck,500,imageView -> {
                ivCheck.setSelected(!ivCheck.isSelected());
                return null;
            });
        }
        view.findViewById(R.id.ivCancel).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismissAllowingStateLoss();
            }
        });
        TextView tvToRealNameAuth = view.findViewById(R.id.tvToRealNameAuth);
        if (tvToRealNameAuth != null){
            ExtKt.onClick(tvToRealNameAuth,800,textView -> {
                if (ivCheck != null){
                    if (ivCheck.isSelected()){
                        dismissAllowingStateLoss();
                        if (onRealAuthListener != null){
                            onRealAuthListener.toAuth();
                        }
                    }else {
                        HnToastUtils.showBottomToast("请先阅读并同意《开播协议》才能去认证哦~");
                    }
                }
                return null;
            });
        }

        if (HnUserControl.getInstance().getLiveRoomRuleBean() != null){
            ((TextView)view.findViewById(R.id.tvTitle)).setText(HnUserControl.getInstance().getLiveRoomRuleBean().getTitle() + "");
            ((TextView)view.findViewById(R.id.tvContent)).setText(HnUserControl.getInstance().getLiveRoomRuleBean().getContent() + "");
            ((TextView)view.findViewById(R.id.tvToRealNameAuth)).setText(HnUserControl.getInstance().getLiveRoomRuleBean().getBtn_text() + "");
            TextView tvRule = view.findViewById(R.id.tvRule);
            if (tvRule != null){
                ExtKt.onClick(tvRule,1000,textView -> {
                    if (mActivity != null){
                        HnWebActivity.luncher(
                                mActivity,
                                HnUserControl.getInstance().getLiveRoomRuleBean().getTitle(),
                                HnUserControl.getInstance().getLiveRoomRuleBean().getRule_url(),
                                HnBannerModel.Certificatio
                        );
                    }
                    return null;
                });
            }
        }else {
            dismissAllowingStateLoss();
        }
        return initDialog(view);
    }

    private Dialog initDialog(View view){
        Dialog dialog = new Dialog(mActivity, R.style.PXCenterDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(true);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.CENTER);

        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width =  mActivity.getWindowManager().getDefaultDisplay().getWidth() - HnUtils.dip2px(mActivity,80.0f);
//        params.height = HnUtils.dip2px(mActivity,247.0f);
        alertWindow.setAttributes(params);
        return dialog;
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "realNameHintDialog");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }

    private OnRealAuthListener onRealAuthListener;
    public HnRealNameHintDialog setOnRealAuthListener(OnRealAuthListener onRealAuthListener) {
        this.onRealAuthListener = onRealAuthListener;
        return this;
    }
    public interface OnRealAuthListener{
        void toAuth();
    }

}
