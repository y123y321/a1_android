package com.yuyin.live.room.dialog.pk;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.os.Bundle;

import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatDialogFragment;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.yuyin.live.R;
import com.yuyin.live.room.fragment.pk.HnPkNowFragment;

/**
 * 提前结束惩罚
 */
@SuppressLint("NewApi")
public class HnRoomPkEarlyTerminationDialog extends AppCompatDialogFragment {

    private BaseActivity mActivity;

    public static HnRoomPkEarlyTerminationDialog newInstance(boolean apply, int mStep) {
        HnRoomPkEarlyTerminationDialog fragment = new HnRoomPkEarlyTerminationDialog();
        Bundle bundle = new Bundle();
        bundle.putBoolean("apply", apply);
        bundle.putInt("step", mStep);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        View rootView = View.inflate(mActivity, R.layout.dialog_room_pk_early_termination, null);
        TextView mTvTitle = rootView.findViewById(R.id.mTvTitle);
        TextView mTvContent = rootView.findViewById(R.id.mTvContent);
        TextView mTvRight=   rootView.findViewById(R.id.mTvRight);
        TextView mTvLeft=   rootView.findViewById(R.id.mTvLeft);
        boolean mApply=getArguments().getBoolean("apply", true);
        if (mApply) {
            mTvTitle.setVisibility(View.GONE);
            switch (getArguments().getInt("step", HnPkNowFragment.PK_STEP_Finish)) {
                case HnPkNowFragment.PK_STEP_Penalty:
                    mTvContent.setText(R.string.apply_finish_penalty_hint);
                    mTvRight.setText(R.string.sure);
                    break;
                case HnPkNowFragment.PK_STEP_PK:
                    mTvContent.setText("是否申请提前结束pk？\n提前结束将按照当前pk值定胜负");
                    mTvRight.setText(R.string.pk_finish_over);
                    break;
                default:
                    mTvContent.setText("是否申请提前结束pk？\n结束pk将断开连麦");
                    mTvRight.setText(R.string.pk_finish_over);
                    break;
            }
        } else {
            mTvTitle.setVisibility(View.VISIBLE);
            mTvRight.setText(R.string.agree);
            mTvLeft.setText(R.string.refuse);
            switch (getArguments().getInt("step", HnPkNowFragment.PK_STEP_Finish)) {
                case HnPkNowFragment.PK_STEP_Penalty:
                    mTvTitle.setText("对方申请提前结束惩罚");
                    mTvContent.setText("惩罚结束后，将退出pk");
                    break;
                case HnPkNowFragment.PK_STEP_PK:
                    mTvTitle.setText("对方申请提前结束pk");
                    mTvContent.setText("提前结束将按照当前pk值定胜负");
                    break;
                default:
                    mTvTitle.setText("对方申请提前结束pk");
                    mTvContent.setText("结束pk将断开连麦");
                    break;
            }
        }

        mTvLeft.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listener != null) listener.itemCancel(mApply);
                dismissAllowingStateLoss();
            }
        });
        mTvRight.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listener != null) listener.itemSure(mApply);
                dismissAllowingStateLoss();
            }
        });
        Dialog dialog = new Dialog(mActivity, R.style.PXCenterDialog);
        if (getView() != null) {
            dialog.setContentView(getView());
        }
        dialog.setContentView(rootView);
        Window window = dialog.getWindow();
        window.setGravity(Gravity.CENTER);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth() * 0.8);
        dialog.setCanceledOnTouchOutside(false);
//        params.height = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth() * 0.8);
        window.setAttributes(params);

        return dialog;
    }




    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "HnRoomPkEarlyTerminationDialog");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }


    private OnClickListener listener;

    public HnRoomPkEarlyTerminationDialog setOnClickListener(OnClickListener listener) {
        this.listener = listener;
        return this;
    }


    public interface OnClickListener {
        void itemSure(boolean apply);
        void itemCancel(boolean apply);
    }
}

