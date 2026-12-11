package com.yuyin.live.room.dialog;

import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.ScrollingMovementMethod;
import android.view.Gravity;
import android.view.View;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import com.coorchice.library.SuperTextView;
import com.hn.library.base.BaseLoadingDialog;
import com.hn.library.config.HnConstants;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.TxBaseDialogBuilder;
import com.hn.library.dialog.TxBaseDialogFragment;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.view.edit.HnEditText;
import com.hn.library.view.spantext.QMUISpanTouchFixTextView;
import com.hn.library.view.spantext.QMUITouchableSpan;
import com.lzy.okgo.OkGo;
import com.rance.chatui.enity.MessageInfo;
import com.rance.chatui.imsdk.ChatSendMessageUtil;
import com.reslibrarytwo.model.BaseResponseModel;
import com.tencent.imsdk.v2.V2TIMMessage;
import com.yuyin.live.R;
import com.yuyin.live.room.entity.HnRoomImMsgEntity;

import butterknife.BindView;
import butterknife.OnClick;

public class HnRoomSuperHintInputDialog extends TxBaseDialogFragment {


    @BindView(R.id.mTvContent)
    QMUISpanTouchFixTextView mTvContent;
    @BindView(R.id.mEtInput)
    HnEditText mEtInput;
    @BindView(R.id.mTvCancel)
    TextView mTvCancel;
    @BindView(R.id.mTvSure)
    TextView mTvSure;
    @BindView(R.id.mTvKnow)
    SuperTextView mTvKnow;

    private boolean mIsInput = false;
    private String mRoomId;
    private String mRoomNumber;

    public static HnRoomSuperHintInputDialog newInstance(boolean input, String content, String roomId, String roomNumber) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("input", input);
        bundle.putString("content", content);
        bundle.putString("roomId", roomId);
        bundle.putString("roomNumber", roomNumber);
        HnRoomSuperHintInputDialog dialog = new HnRoomSuperHintInputDialog();
        dialog.setArguments(bundle);
        return dialog;
    }

    @Override
    public int getContentView() {
        return R.layout.dialog_room_super_hint_input;
    }

    @Override
    public TxBaseDialogBuilder getDialogBuilder() {
        return new TxBaseDialogBuilder()
                .setStyleId(R.style.PXCenterDialog)
                .setGravity(Gravity.CENTER)
                .setHeight(PARAMS_WrapContent)
                .setWidth(80)
                .setCanCancel(false)
                .setOutCancel(false)
                .setKeyIntercept(true)
                ;
    }

    @Override
    public void initView(View view) {

        mTvContent.setMovementMethodDefault();
        mTvContent.setNeedForceEventToParent(false);
        mTvContent.setMovementMethod(ScrollingMovementMethod.getInstance());

    }

    private SpannableString generateSp(String text, String text1) {
        SpannableString sp = new SpannableString(text);
        try {
            sp.setSpan(new QMUITouchableSpan(ContextCompat.getColor(getActivity(), R.color.message_audit_nopass),
                    ContextCompat.getColor(getActivity(), R.color.message_audit_nopass),
                    0x00000000, 0x00000000) {
                @Override
                public void onSpanClick(View widget) {
                }
            }, text.indexOf(text1), text.indexOf(text1) + text1.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
        } catch (Exception e) {
        }
        return sp;
    }

    @Override
    public void initData() {
        mIsInput = getArguments().getBoolean("input", false);
        String content = getArguments().getString("content");
        mRoomId = getArguments().getString("roomId");
        mRoomNumber = getArguments().getString("roomNumber");
        mEtInput.setVisibility(mIsInput ? View.VISIBLE : View.GONE);
        mTvCancel.setVisibility(mIsInput ? View.VISIBLE : View.GONE);
        mTvSure.setVisibility(mIsInput ? View.VISIBLE : View.GONE);
        mTvContent.setVisibility(mIsInput ? View.GONE : View.VISIBLE);
        mTvKnow.setVisibility(mIsInput ? View.GONE : View.VISIBLE);
        if (!mIsInput) {
            mTvContent.setText(generateSp(String.format(getString(R.string.room_violation_prompt_content),mRoomNumber, content), content));
        }

    }


    @OnClick({R.id.mTvCancel, R.id.mTvSure, R.id.mTvKnow})
    public void onBindClick(View view) {
        switch (view.getId()) {
            case R.id.mTvCancel:
            case R.id.mTvKnow:
                dismissDialog();
                break;
            case R.id.mTvSure:

                if (TextUtils.isEmpty(mEtInput.getText()) || TextUtils.isEmpty(mEtInput.getText().toString().trim())) {
                    HnToastUtils.showCenterToast(R.string.please_input_violation_prompt_content);
                    return;
                }


                sendContent(mEtInput.getText().toString().trim());

                break;
        }

    }

    public void sendContent(String content) {
        if(!isShowing())return;
        BaseLoadingDialog.getInstance().showDoing(getActivity(),"",null);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_WARNINFORM))
                .params("remark",content)
                .params("room_id",mRoomId)
                .params("admin_user_id", HnUserControl.getInstance().getUserId())
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel bean, String response) {
                        HnRoomImMsgEntity model = new HnRoomImMsgEntity();
                        model.setType(HnConstants.RoomImMsg.ROOM_VIOLATION_PROMPT);
                        HnRoomImMsgEntity.DataBean data = new HnRoomImMsgEntity.DataBean();
                        data.setRoom_id(mRoomId);
                        data.setContent(content);
                        model.setData(data);

                        ChatSendMessageUtil.getInstence().sendGroupMessage(mRoomId, model, new ChatSendMessageUtil.OnMessageSendListener() {
                            @Override
                            public void onSuccess(MessageInfo messageInfo, V2TIMMessage msg, String isStranger) {

                            }

                            @Override
                            public void onFailure(int code, String desc, V2TIMMessage msg, MessageInfo messageInfo, boolean forbid) {

                            }
                        });

                        if(!isShowing())return;
                        BaseLoadingDialog.getInstance().done();
                        dismissDialog();

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if(!isShowing())return;
                        BaseLoadingDialog.getInstance().done();
                        HnToastUtils.showCenterToast(msg);
                    }
                });
    }
}
