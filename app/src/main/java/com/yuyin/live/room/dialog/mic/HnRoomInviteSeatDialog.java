package com.yuyin.live.room.dialog.mic;

import android.app.Dialog;
import android.content.Context;
import androidx.annotation.ColorRes;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;

import com.hn.library.R;
import com.hn.library.utils.HnDimenUtil;


public class HnRoomInviteSeatDialog extends Dialog {

    public Context context;
    private String seatNumber;
    public TextView mTvContent, mTvLeft, mTvRight;
    private ImageView mIvCancle;
    private TwoSelDialog mTwoSelDialog;
    private static HnRoomInviteSeatDialog dialog;

    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }

    public interface TwoSelDialog {
        void leftClick();

        void rightClick(String seatNumber);
    }


    public static HnRoomInviteSeatDialog newInstance(Context context, String seatNumber) {
        dialog = new HnRoomInviteSeatDialog(context, seatNumber);
        return dialog;
    }

    public HnRoomInviteSeatDialog(Context context, String seatNumber) {
        super(context, R.style.PXDialog);
        this.context = context;
        this.seatNumber = seatNumber;
        init();
    }


    public HnRoomInviteSeatDialog showDialog() {
        if (dialog != null) {
            dialog.show();
            return dialog;
        }
        return dialog;
    }


    private void init() {
        LayoutInflater inflater = LayoutInflater.from(context);
        View view = inflater.inflate(R.layout.comm_dialog, null);
        setContentView(view);
        mTvContent =  findViewById(R.id.mTvHintContent);
        mTvLeft =  findViewById(R.id.mTvLeft);
        mTvRight =  findViewById(R.id.mTvRight);
        mIvCancle =  findViewById(R.id.mIvCancle);
        mIvCancle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (HnRoomInviteSeatDialog.this.isShowing())
                    HnRoomInviteSeatDialog.this.dismiss();
            }
        });


        Window dialogWindow = this.getWindow();
        WindowManager.LayoutParams lp = dialogWindow.getAttributes();
        lp.width = HnDimenUtil.dp2px(context, 280); // 宽度
//        lp.height = HnDimenUtil.dp2px(context,  170); // 高度
        dialogWindow.setAttributes(lp);
    }


    public HnRoomInviteSeatDialog setCanceledOnOutside(boolean isCancle) {
        if (dialog != null) {
            this.setCanceledOnTouchOutside(isCancle);
            return dialog;
        }
        return null;
    }

    //设置内容
    public HnRoomInviteSeatDialog setContent(String content) {
        if (mTvContent != null) {
            mTvContent.setText(content);
            return dialog;
        }
        return null;
    }

    //设置标题
    public HnRoomInviteSeatDialog setCancleShow(boolean isShow) {
        if (mIvCancle != null) {
            mIvCancle.setVisibility(isShow ? View.VISIBLE : View.GONE);
            return dialog;
        }
        return null;
    }


    //设置左边文本 默认-取消
    public HnRoomInviteSeatDialog setLeftText(String leftText) {
        if (mTvLeft != null) {
            mTvLeft.setText(leftText);
            return dialog;
        }
        return null;
    }

    //设置右边文本 默认-确认
    public HnRoomInviteSeatDialog setRightText(String rightText) {
        if (mTvRight != null) {
            mTvRight.setText(rightText);
            return dialog;
        }
        return null;
    }

    //设置右边文本 默认-确认
    public HnRoomInviteSeatDialog setRightText(String rightText, @ColorRes int color) {
        if (mTvRight != null) {
            mTvRight.setText(rightText);
            mTvRight.setTextColor(context.getResources().getColor(color));
            return dialog;
        }
        return null;
    }


    public HnRoomInviteSeatDialog setClickListen(final TwoSelDialog mTwoSelDialog) {
        this.mTwoSelDialog = mTwoSelDialog;
        //取消
        mTvLeft.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mTwoSelDialog != null)
                    mTwoSelDialog.leftClick();
                if (HnRoomInviteSeatDialog.this.isShowing())
                    HnRoomInviteSeatDialog.this.dismiss();
            }
        });
        //确定
        mTvRight.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mTwoSelDialog != null)
                    mTwoSelDialog.rightClick(seatNumber);
                if (HnRoomInviteSeatDialog.this.isShowing())
                    HnRoomInviteSeatDialog.this.dismiss();
            }
        });
        return dialog;
    }
}
