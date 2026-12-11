package com.yuyin.live.ui.login.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;

import com.hn.library.base.BaseActivity;
import com.hn.library.config.HnUrl;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.view.spantext.QMUISpanTouchFixTextView;
import com.hn.library.view.spantext.QMUITouchableSpan;
import com.yuyin.live.R;
import com.yuyin.live.ui.web.HnWebActivity;


/**
 * 类描述：金蛋
 * Version:  1.0.0
 */
public class HnLoginConfirmDialog extends AppCompatDialogFragment  {

    private static HnLoginConfirmDialog sDialog;
    private BaseActivity mActivity;

    public static HnLoginConfirmDialog newInstance() {

        Bundle args = new Bundle();
        if (sDialog == null){
            sDialog = new HnLoginConfirmDialog();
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
        View view = View.inflate(mActivity, R.layout.dialog_login_confirm, null);

        QMUISpanTouchFixTextView mTvHintContent = view.findViewById(R.id.mTvHintContent);
        TextView mTvLeft = view.findViewById(R.id.mTvLeft);
        TextView mTvRight = view.findViewById(R.id.mTvRight);
        mTvLeft.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismissAllowingStateLoss();
            }
        });
        mTvRight.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismissAllowingStateLoss();
                if (onSureClickListener != null){
                    onSureClickListener.sure();
                }
            }
        });

        mTvHintContent.setMovementMethodDefault();
        mTvHintContent.setNeedForceEventToParent(false);
        mTvHintContent.setText(generateSp());
        return initDialog(view);
    }

    private SpannableString generateSp() {
        String text1 = getString(R.string.login_user_agreement_name, HnAppConfigUtil.getAppName());
        String text2 = "《隐私政策》";
        String text = getString(R.string.login_confirm_agreements, text1, text2);
        SpannableString sp = new SpannableString(text);
        try {
            sp.setSpan(new QMUITouchableSpan(ContextCompat.getColor(mActivity, R.color.comm_text_color_main),
                    ContextCompat.getColor(mActivity, R.color.comm_text_color_main),
                    0x00000000, 0x00000000) {
                @Override
                public void onSpanClick(View widget) {
                    if (getActivity() == null) return;
                    HnWebActivity.luncher(getActivity(), HnUiUtils.getString(R.string.user_register_rule), HnUrl.REGISTER_AGREEMENT, HnWebActivity.Rule);
                }
            }, text.indexOf(text1), text.indexOf(text1) + text1.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
            sp.setSpan(new QMUITouchableSpan(ContextCompat.getColor(mActivity, R.color.comm_text_color_main),
                    ContextCompat.getColor(mActivity, R.color.comm_text_color_main),
                    0x00000000, 0x00000000) {
                @Override
                public void onSpanClick(View widget) {
                    if (getActivity() == null) return;
                    HnWebActivity.luncher(getActivity(), HnUiUtils.getString(R.string.private_rule_title), HnUrl.PRIVACY_AGREEMENT, HnWebActivity.Rule);

                }
            }, text.lastIndexOf(text2), text.lastIndexOf(text2) + text2.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
        } catch (Exception e) {
        }
        return sp;
    }

    private Dialog initDialog(View view){
        Dialog dialog = new Dialog(mActivity, R.style.PXCenterDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(false);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.CENTER);

        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width = (int) HnUtils.dp2px(getResources(),280.0f);
//        params.height = (int) (mActivity.getWindowManager().getDefaultDisplay().getHeight() * 0.5);
        alertWindow.setAttributes(params);
        return dialog;
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "loginConfirmDialog");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }
    }


    private OnSureClickListener onSureClickListener;

    public HnLoginConfirmDialog setOnSureClickListener(OnSureClickListener onSureClickListener) {
        this.onSureClickListener = onSureClickListener;
        return this;
    }

    public interface OnSureClickListener{
        void sure();
    }
}
