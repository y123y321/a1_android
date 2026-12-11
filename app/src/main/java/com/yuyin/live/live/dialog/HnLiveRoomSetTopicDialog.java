package com.yuyin.live.live.dialog;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.core.content.ContextCompat;
import androidx.appcompat.app.AppCompatDialogFragment;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.yuyin.live.R;

/**
 * 直播房间设置话题弹窗
 **/
public class HnLiveRoomSetTopicDialog extends AppCompatDialogFragment {

    private final int MAX_INPUT_SIZE = 500;//最大输入字符

    private BaseActivity mActivity;
    private static HnLiveRoomSetTopicDialog dialog;
    private String topic;


    public static HnLiveRoomSetTopicDialog newInstance(String topic) {
        dialog = new HnLiveRoomSetTopicDialog();
        Bundle bundle = new Bundle();
        bundle.putString("topic", topic);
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
        if (getArguments() != null){
            topic = getArguments().getString("topic");
        }
        View view = View.inflate(mActivity, R.layout.dialog_live_room_set_message_topic, null);
        initView(view);
        return initDialog(view);
    }

    private Dialog initDialog(View view) {
        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        dialog.setContentView(view);
        Window window = dialog.getWindow();
        window.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (mActivity.getWindowManager().getDefaultDisplay().getWidth());
        window.setAttributes(params);
        return dialog;
    }

    private void initView(View view) {
        TextView tvCancel = view.findViewById(R.id.tvCancel);
        TextView tvSure = view.findViewById(R.id.tvSure);
        EditText mEtContent = view.findViewById(R.id.mEtContent);
        TextView mTvNum = view.findViewById(R.id.mTvNum);
        if (!TextUtils.isEmpty(topic)){
            mEtContent.setText(topic);
            mTvNum.setText(topic.length() + "/" + MAX_INPUT_SIZE + "字");
        }
        tvCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismissAllowingStateLoss();
            }
        });

        tvSure.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (TextUtils.isEmpty(mEtContent.getText().toString())){
                    return;
                }
                if (mEtContent.getText().toString().equals(topic)){
                    return;
                }
                dismissAllowingStateLoss();
                if (listener != null){
                    listener.onSureClick(mEtContent.getText().toString());
                }
            }
        });

        mEtContent.addTextChangedListener(new TextWatcher() {
            CharSequence temp = null;
            int editStart = 0;
            int editEnd = 0;

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                temp = s;
            }

            @SuppressLint("SetTextI18n")
            @Override
            public void afterTextChanged(Editable s) {
                editStart = mEtContent.getSelectionStart();
                editEnd = mEtContent.getSelectionEnd();
                if (temp != null && temp.length() <= MAX_INPUT_SIZE)
                    mTvNum.setText(temp.length() + "/" + MAX_INPUT_SIZE);
                if (temp != null && temp.length() > MAX_INPUT_SIZE) {
                    s.delete(editStart - 1, editEnd);
                    int tempSelection = editStart;
                    mEtContent.setText(s);
                    mEtContent.setSelection(tempSelection);
                }
                if (!TextUtils.isEmpty(s) && !s.toString().equals(topic)) {
                    tvSure.setTextColor(ContextCompat.getColor(mActivity, R.color.comm_text_color_black));
                } else {
                    tvSure.setTextColor(ContextCompat.getColor(mActivity, R.color.comm_text_color_black_s));
                }
            }
        });
    }


    private OnItemClickListener listener;

    public HnLiveRoomSetTopicDialog setOnItemClickListener(HnLiveRoomSetTopicDialog.OnItemClickListener listener) {
        this.listener = listener;
        return dialog;
    }

    public interface OnItemClickListener {
        void onSureClick(String text);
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
}