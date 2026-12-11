package com.yuyin.live.room.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.TextView;


import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.utils.HnSystemUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.edit.HnEditText;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnRoomBiz;

import butterknife.BindView;

/**
 * 房间公告设置
 */

public class HnRoomNoticeSetActivity extends BaseActivity implements BaseRequestStateListener {
    @BindView(R.id.mEtTitle)
    HnEditText mEtTitle;
    @BindView(R.id.mTvTitleNum)
    TextView mTvTitleNum;
    @BindView(R.id.mEtContent)
    HnEditText mEtContent;
    @BindView(R.id.mTvContentNum)
    TextView mTvContentNum;

    private int TITLE_NUM = 12;
    private int CONTENT_NUM = 500;
    private HnRoomBiz mRoomBiz;


    public static void luncher(Activity activity, String roomId, String title, String content) {
        activity.startActivity(new Intent(activity, HnRoomNoticeSetActivity.class)
                .putExtra("roomId", roomId)
                .putExtra("title", title)
                .putExtra("content", content));
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_room_notice_set;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setTitle(R.string.notice_setting);
        setShowBack(true);
        setShowSubTitle(true);
        mRoomBiz = new HnRoomBiz(this);
        mRoomBiz.setListener(this);
        mSubtitle.setText(R.string.save);
        mSubtitle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (TextUtils.isEmpty(mEtTitle.getText().toString().trim())) {
                    HnToastUtils.showCenterToast(  HnUiUtils.getString(R.string.please_input_room_notice_title));
                    return;
                }
                if (TextUtils.isEmpty(mEtContent.getText().toString().trim())) {
                    HnToastUtils.showCenterToast(  HnUiUtils.getString(R.string.please_input_notice_content));
                    return;
                }
                mRoomBiz.setRoomNotice(getIntent().getStringExtra("roomId"),
                        mEtTitle.getText().toString().trim(),
                        mEtContent.getText().toString().trim());
            }
        });
        mEtTitle.setText(getIntent().getStringExtra("title"));
        mEtContent.setText(getIntent().getStringExtra("content"));

        mEtContent.addTextChangedListener(new TextWatcher() {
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
                editStart = mEtContent.getSelectionStart();
                editEnd = mEtContent.getSelectionEnd();
                if (temp.length() <= CONTENT_NUM)
                    mTvContentNum.setText(temp.length() + "/" + CONTENT_NUM);
                if (temp.length() > CONTENT_NUM) {
                    try {
                        s.delete(editStart - 1, editEnd);
                        int tempSelection = editStart;
                        mEtContent.setText(s);
                        mEtContent.setSelection(tempSelection);
                    } catch (Exception e) {
                    }
                }
            }
        });

        mEtTitle.addTextChangedListener(new TextWatcher() {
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
                editStart = mEtTitle.getSelectionStart();
                editEnd = mEtTitle.getSelectionEnd();
                if (temp.length() <= TITLE_NUM)
                    mTvTitleNum.setText(temp.length() + "/" + TITLE_NUM);
                if (temp.length() > TITLE_NUM) {
                    try {
                        s.delete(editStart - 1, editEnd);
                        int tempSelection = editStart;
                        mEtTitle.setText(s);
                        mEtTitle.setSelection(tempSelection);
                    } catch (Exception e) {
                    }
                }
            }
        });
    }

    @Override
    public void getInitData() {

    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mEtContent != null) HnSystemUtils.hideSoftInput(mEtContent);
        if (mEtTitle != null) HnSystemUtils.hideSoftInput(mEtTitle);
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mRoomBiz == null) return;
        if (mRoomBiz.RoomSetNotice.equals(type)) {
            HnToastUtils.showToastShort(response);
            finish();
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mRoomBiz == null) return;
        if (mRoomBiz.RoomSetNotice.equals(type)) {
            HnToastUtils.showToastShort(msg);
        }
    }
}
