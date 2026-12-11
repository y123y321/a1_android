package com.yuyin.live.room.dialog;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatDialogFragment;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

import com.hn.library.base.BaseActivity;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.edit.HnEditText;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.BaseResponseModel;
import com.yuyin.live.R;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;


/**
 * Version:  1.0.0
 * <p>
 * 房间欢迎语
 */
public class HnRoomWelcomeSetDialog extends AppCompatDialogFragment {

    private static HnRoomWelcomeSetDialog sDialog;
    @BindView(R.id.mEtContent)
    HnEditText mEtContent;

    private BaseActivity mActivity;

    private String mContent, mRoomId;
    private int CONTENT_NUM = 150;
    private Unbinder mUnbinder;
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if(mUnbinder!=null)mUnbinder.unbind();
    }
    public static HnRoomWelcomeSetDialog newInstance(String roomId, String content) {

        Bundle args = new Bundle();
        if (sDialog == null)
            sDialog = new HnRoomWelcomeSetDialog();
        if (TextUtils.isEmpty(content)) content = "";
        args.putString("content", content);
        args.putString("roomId", roomId);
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
        mContent = getArguments().getString("content");
        mRoomId = getArguments().getString("roomId");


        View view = View.inflate(mActivity, R.layout.dialog_room_welcome_set, null);
       mUnbinder= ButterKnife.bind(this, view);

        mEtContent.setText(mContent);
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
//                    mEtContent.setText(temp.length() + "/" + CONTENT_NUM);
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

        Dialog dialog = new Dialog(mActivity, R.style.PXRightDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(false);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.CENTER);

        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth() * 0.8);
//        params.height = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth() * 0.8);
        alertWindow.setAttributes(params);

        return dialog;
    }


    /**
     * dialog消失
     */
    private void dialogDismiss() {
        if (sDialog != null) {
            sDialog.dismiss();
            sDialog = null;
        }
    }


    @OnClick({R.id.mIvClose, R.id.mTvSure})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mIvClose:
                dialogDismiss();
                break;
            case R.id.mTvSure:
                if (TextUtils.isEmpty(mEtContent.getText().toString().trim())) {
                    HnToastUtils.showToastShort(HnUiUtils.getString(R.string.please_input_welcome_content));
                    return;
                }
                if (!TextUtils.isEmpty(mContent) && mContent.equals(mEtContent.getText().toString().trim())) {
                    mActivity.setTipDialog(getString(R.string.set_success), HnTipDialog.Builder.ICON_TYPE_SUCCESS);
                    return;
                }
                setWelcome(mEtContent.getText().toString().trim());
                break;
        }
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

    private void setWelcome(String content) {
        HnHashMap map = new HnHashMap();
        map.put("room_id", mRoomId);
        map.put("welcome_word", content);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_SETWELCOME))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (getActivity() == null || mActivity == null) return;
                        mActivity.setTipDialog(getString(R.string.set_success), HnTipDialog.Builder.ICON_TYPE_SUCCESS, new BaseActivity.OnTipDismissListener() {
                            @Override
                            public void onTipDisMiss() {
                                if(getDialog()!=null&&getDialog().isShowing())
                                dismissAllowingStateLoss();
                            }
                        });

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (getActivity() == null || mActivity == null) return;
                        mActivity.setTipDialog(msg, HnTipDialog.Builder.ICON_TYPE_FAIL);
                    }
                });
    }
}
