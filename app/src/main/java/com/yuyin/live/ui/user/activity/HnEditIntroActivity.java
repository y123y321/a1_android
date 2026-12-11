package com.yuyin.live.ui.user.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.rance.chatui.util.ChatUiUtils;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnEditBiz;

import butterknife.BindView;

/**
 * 类描述：编辑昵称或签名
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnEditIntroActivity extends BaseActivity implements BaseRequestStateListener {

    @BindView(R.id.mEdSign)
    EditText mEdSign;
    @BindView(R.id.mTvNum)
    TextView mTvNum;
    @BindView(R.id.mTvHint)
    TextView mTvHint;

    private int num = 0;

    private boolean mIsSkill = false;
    private int mType = 1;
    private HnEditBiz mEditBiz;

    public static void launcher(Activity activity, String hint, String content, int type, boolean isSkill) {

        Intent intent = new Intent(activity, HnEditIntroActivity.class);
        intent.putExtra("hint", hint);
        intent.putExtra("content", content);
        intent.putExtra("isSkill", isSkill);
        activity.startActivityForResult(intent, type);
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_edit_intro;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setShowBack(true);
        setMainColorTitleBar();
        mType = getIntent().getIntExtra("type", 1);
        mIsSkill = getIntent().getBooleanExtra("isSkill", false);
        setTitle("个性签名");
        mTvHint.setVisibility(View.GONE);
        setShowSubTitle(true);
        mEditBiz = new HnEditBiz(this);
        mEditBiz.setListener(this);

        mSubtitle.setText(R.string.save);
        mSubtitle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveMessage(mEdSign.getText().toString());
            }
        });

        ChatUiUtils.saveKeyboardHeight(this);
    }

    @Override
    public void getInitData() {


        mEdSign.setHint(getIntent().getStringExtra("hint"));
        mEdSign.setText(getIntent().getStringExtra("content") + "");
        mEdSign.setSelection((getIntent().getStringExtra("content") + "").length());

        num = 40;
        mTvNum.setText(mEdSign.getText().length() + "/" + num);
        mEdSign.addTextChangedListener(mTextWatcher);
    }

    /**
     * 创建人：Mr.Xu
     * 方法描述：字数监听
     */
    TextWatcher mTextWatcher = new TextWatcher() {
        private CharSequence temp;
        private int editStart;
        private int editEnd;

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            temp = s;
        }

        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            //TextView.setText(s);//将输入的内容实时显示
        }

        @Override
        public void afterTextChanged(Editable s) {
            editStart = mEdSign.getSelectionStart();
            editEnd = mEdSign.getSelectionEnd();

            if (temp.length() <= num)
                mTvNum.setText(temp.length() + "/" + num);
            if (temp.length() > num) {
                try {
                    s.delete(editStart - 1, editEnd);
                    int tempSelection = editStart;
                    mEdSign.setText(s);
                    mEdSign.setSelection(tempSelection);
                } catch (Exception e) {
                }
            }
        }
    };

    /**
     * 保存
     *
     * @param content 简介
     */
    public void saveMessage(final String content) {
        if (TextUtils.isEmpty(content) || content.trim().length() < 1) {
            HnToastUtils.showToastShort( getIntent().getStringExtra("hint"));
            return;
        }
        HnUtils.hideSoftInputFrom(mEdSign, this);
        if(mIsSkill){
            if (TextUtils.isEmpty(content) || content.trim().length() < 20) {
                HnToastUtils.showToastShort("请输入20字以上的技能说明");
                return;
            }
            setResult(1001, new Intent().putExtra("intro", content.trim()));
            finish();
            return;
        }
        mEditBiz.editUserIntro(content.trim());
    }


    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mEditBiz == null) return;
        if (mEditBiz.EditIntro.equals(type)) {
            setTipDialog(HnUiUtils.getString(R.string.save_success), HnTipDialog.Builder.ICON_TYPE_SUCCESS, new OnTipDismissListener() {
                @Override
                public void onTipDisMiss() {
                    setResult(1001, new Intent().putExtra("intro", response));
                    finish();
                }
            });
        }

    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mEditBiz == null) return;
        if (mEditBiz.EditIntro.equals(type)) {
            setTipDialog(msg, HnTipDialog.Builder.ICON_TYPE_FAIL);
        }
    }
}
