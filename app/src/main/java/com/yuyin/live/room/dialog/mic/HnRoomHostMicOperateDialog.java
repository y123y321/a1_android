package com.yuyin.live.room.dialog.mic;

import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatDialogFragment;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

import com.yuyin.live.R;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;


/**
 * 类描述：主持麦操作
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnRoomHostMicOperateDialog extends AppCompatDialogFragment {

    @BindView(R.id.mTvTimer)
    TextView mTvTimer;
    @BindView(R.id.mTvClearHeartbeat)
    TextView mTvClearHeartbeat;
    private Activity mActivity;
    private static HnRoomHostMicOperateDialog dialog;
    private String mCloseHeart;
    private boolean isStart = true;
    private Unbinder mUnbinder;
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if(mUnbinder!=null)mUnbinder.unbind();
    }
    public static HnRoomHostMicOperateDialog newInstance(String closeHeart, int time) {
        dialog = new HnRoomHostMicOperateDialog();
        Bundle bundle = new Bundle();
        bundle.putString("closeHeart", closeHeart);
        bundle.putInt("time", time);
        dialog.setArguments(bundle);
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        mCloseHeart = getArguments().getString("closeHeart");


        View view = View.inflate(mActivity, R.layout.dialog_room_host_mic_operate, null);
        mUnbinder=ButterKnife.bind(this, view);
        if (getArguments().getInt("time", 0) > 0) {
            isStart = false;
            mTvTimer.setText(R.string.stop_countdown);
        } else {
            mTvTimer.setText(R.string.start_countdown);
            isStart = true;
        }
        if ("Y".equals(mCloseHeart)) {
            mTvClearHeartbeat.setVisibility(View.VISIBLE);
        } else {
            mTvClearHeartbeat.setVisibility(View.GONE);
        }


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
            super.show(manager, "micOperate");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }

    @OnClick({R.id.mTvDownMic, R.id.mTvCancel, R.id.mTvClearHeartbeat, R.id.mTvTimer})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvTimer:

                if (mListener != null) mListener.onTimer(isStart);

                break;
            case R.id.mTvClearHeartbeat:
                if (mListener != null) mListener.onClearHeartbeat();

                break;

            case R.id.mTvDownMic:
                if (mListener != null) mListener.onDownHostMic();
                break;
            case R.id.mTvCancel:
                break;
        }
        dismissAllowingStateLoss();
    }

    public interface OnItemClickListener {
        void onDownHostMic();

        void onClearHeartbeat();

        void onTimer(boolean isStart);
    }

    private OnItemClickListener mListener;

    public HnRoomHostMicOperateDialog setOnItemClickListener(OnItemClickListener listener) {
        this.mListener = listener;
        return dialog;
    }
}
