package com.yuyin.live.room.dialog.team;

import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatDialogFragment;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

import com.yuyin.live.R;

import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;


/**
 * 类描述：团战申请上麦
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnRoomTeamApplyMicDialog extends AppCompatDialogFragment {


    private Activity mActivity;
    private static HnRoomTeamApplyMicDialog dialog;

    public static HnRoomTeamApplyMicDialog newInstance() {
        dialog = new HnRoomTeamApplyMicDialog();
        return dialog;
    }
    private Unbinder mUnbinder;
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if(mUnbinder!=null)mUnbinder.unbind();
    }
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {


        View view = View.inflate(mActivity, R.layout.dialog_room_team_apply_mic, null);
       mUnbinder= ButterKnife.bind(this, view);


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
            super.show(manager, "roomTeamApply");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }

    @OnClick({R.id.mTvOther, R.id.mTvRed, R.id.mTvBlue})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvOther:
                if (mListener != null)
                    mListener.onClick(-1);//随机
                break;
            case R.id.mTvRed:
                if (mListener != null)
                    mListener.onClick(1);//红

                break;
            case R.id.mTvBlue:
                if (mListener != null)
                    mListener.onClick(3);//蓝
                break;

        }
        dismissAllowingStateLoss();
    }

    public interface OnItemClickListener {
        void onClick(int pos);
    }

    private OnItemClickListener mListener;

    public HnRoomTeamApplyMicDialog setOnItemClickListener(OnItemClickListener listener) {
        this.mListener = listener;
        return dialog;
    }
}
