package com.yuyin.live.ui.community.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentManager;

import com.hn.library.base.BaseActivity;
import com.hn.library.utils.HnSystemUtils;
import com.yuyin.live.R;

public class HnRemarksDialog extends AppCompatDialogFragment implements View.OnClickListener {

    private static HnRemarksDialog dialog;
    private BaseActivity mActivity;
    private String remarks;

    public static HnRemarksDialog newInstance(String remarksText) {
        dialog = new HnRemarksDialog();
        Bundle bundle = new Bundle();
        bundle.putString("remarks", remarksText);
        dialog.setArguments(bundle);
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }

    private EditText mEtContent;

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            remarks = arguments.getString("remarks");
        }
        View view = View.inflate(mActivity, R.layout.popwind_remarks, null);
        view.findViewById(R.id.mIvClose).setOnClickListener(this);
        view.findViewById(R.id.mTvSubmit).setOnClickListener(this);
        TextView mTvNum = view.findViewById(R.id.mTvNum);
        mEtContent = view.findViewById(R.id.mEtContent);
        setEditTextInhibitInputSpace(mEtContent,8);
        mEtContent.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {
                if (mTvNum == null) return;
                mTvNum.setText(TextUtils.isEmpty(s) ? "0/8" : String.format("%1s/8", String.valueOf(s.length())));
            }
        });

        mEtContent.setText(remarks);

        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        dialog.setContentView(view);
        Window window = dialog.getWindow();
        window.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (mActivity.getWindowManager().getDefaultDisplay().getWidth());
        window.setAttributes(params);
        return dialog;
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, tag);
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }

    private HnRemarksDialog.OnSubmitClickListener listener;

    public HnRemarksDialog setOnItemClickListener(OnSubmitClickListener listener) {
        this.listener = listener;
        return dialog;
    }


    public interface OnSubmitClickListener {
        void itemClick(String remark);
    }


    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.ivClose:
                dismissAllowingStateLoss();
                break;
            case R.id.mTvSubmit:
                if (listener != null) {
                    listener.itemClick(mEtContent.getText().toString());
                }
                HnSystemUtils.hideSoftInput(v);
                dismissAllowingStateLoss();
                break;

        }
    }

    /**
     * EditText防止输入空格、换行、限制输入字符长度
     *
     * @param editText
     * @param len      长度限制
     */
    public void setEditTextInhibitInputSpace(EditText editText, int len) {
        InputFilter filter = new InputFilter() {
            @Override
            public CharSequence filter(CharSequence source, int start, int end,
                                       Spanned dest, int dstart, int dend) {
                //返回null表示接收输入的字符,返回空字符串表示不接受输入的字符
                if (" ".equals(source) || "\n".equals(source)) {
                    //空格和换行都转换为""
                    return "";
                } else {
                    return null;
                }
            }
        };
        editText.setFilters(new InputFilter[]{filter, new InputFilter.LengthFilter(len)});
    }
}
