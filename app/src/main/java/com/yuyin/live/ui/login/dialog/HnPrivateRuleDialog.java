package com.yuyin.live.ui.login.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;

import androidx.fragment.app.FragmentManager;
import androidx.core.content.ContextCompat;
import androidx.appcompat.app.AppCompatDialogFragment;

import android.text.SpannableString;
import android.text.Spanned;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

import com.hn.library.config.HnUrl;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.spantext.QMUISpanTouchFixTextView;
import com.hn.library.view.spantext.QMUITouchableSpan;
import com.yuyin.live.R;
import com.yuyin.live.ui.web.HnWebActivity;
import com.yuyin.live.ui.web.HnWebFirstActivity;

import java.util.regex.Matcher;
import java.util.regex.Pattern;


/**
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnPrivateRuleDialog extends AppCompatDialogFragment implements View.OnClickListener, DialogInterface.OnKeyListener {

    private Activity mActivity;
    private static HnPrivateRuleDialog dialog;


    public static HnPrivateRuleDialog newInstance() {
        dialog = new HnPrivateRuleDialog();
        dialog.setCancelable(false);
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {


        View view = View.inflate(mActivity, R.layout.tx_dialog_private_rule, null);
        QMUISpanTouchFixTextView mTvContent = view.findViewById(R.id.mTvContent);
        view.findViewById(R.id.mTvAgree).setOnClickListener(this);
        view.findViewById(R.id.mTvNoAgree).setOnClickListener(this);
        view.findViewById(R.id.mIvFinish).setOnClickListener(this);

        mTvContent.setMovementMethodDefault();
        mTvContent.setNeedForceEventToParent(false);
        mTvContent.setText(generateSp(getString(R.string.private_rule_hint, HnAppConfigUtil.getAppName())));


        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(false);
        Window window = dialog.getWindow();
        window.setGravity(Gravity.CENTER);

        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth()*0.8);
        params.height = (int) (mActivity.getWindowManager().getDefaultDisplay().getHeight() * 0.6);
        window.setAttributes(params);
        dialog.setOnKeyListener(this);
        return dialog;
    }

    private SpannableString generateSp(String text) {
        SpannableString sp = new SpannableString(text);
        String text1 = "《用户协议》";
        String text2 = "《隐私政策》";
        Pattern p = Pattern.compile(text1);
        Matcher m = p.matcher(text);
        while (m.find()) {
            sp.setSpan(new QMUITouchableSpan(ContextCompat.getColor(mActivity, R.color.comm_text_color_main),
                    ContextCompat.getColor(mActivity, R.color.comm_text_color_main),
                    0x00000000, 0x00000000) {
                @Override
                public void onSpanClick(View widget) {
                    if (getActivity() == null) return;
                    HnWebFirstActivity.luncher(getActivity(), HnUiUtils.getString(R.string.user_register_rule), HnUrl.REGISTER_AGREEMENT, HnWebActivity.Rule);
                }
            }, m.start(), m.end(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
        }
        Pattern p2 = Pattern.compile(text2);
        Matcher m2 = p2.matcher(text);
        while (m2.find()) {
            sp.setSpan(new QMUITouchableSpan(ContextCompat.getColor(mActivity, R.color.comm_text_color_main),
                    ContextCompat.getColor(mActivity, R.color.comm_text_color_main),
                    0x00000000, 0x00000000) {
                @Override
                public void onSpanClick(View widget) {
                    if (getActivity() == null) return;
                    HnWebFirstActivity.luncher(getActivity(), HnUiUtils.getString(R.string.private_rule_title), HnUrl.PRIVACY_AGREEMENT, HnWebActivity.Rule);

                }
            }, m2.start(), m2.end(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);

        }
        return sp;
    }

    public HnPrivateRuleDialog setOnClickDialogListener(OnClickDialogListener listener) {
        this.listener = listener;
        return dialog;
    }

    private OnClickDialogListener listener;

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.mTvAgree:
                if (listener != null) listener.sureClick();
                break;
            case R.id.mTvNoAgree:
            case R.id.mIvFinish:
                if (listener != null) listener.cancelClick();
                break;

        }
        dismissAllowingStateLoss();
    }


    public interface OnClickDialogListener {
        void sureClick();

        void cancelClick();
    }


    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "privateRule");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }

    @Override
    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (i == KeyEvent.KEYCODE_BACK) {
            return true;
        }
        return false;
    }

}
