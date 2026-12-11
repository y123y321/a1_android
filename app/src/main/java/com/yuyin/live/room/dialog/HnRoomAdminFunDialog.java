package com.yuyin.live.room.dialog;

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

import com.hn.library.utils.HnUiUtils;
import com.yuyin.live.R;
import com.yuyin.live.room.TtRoomConstans;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;


/**
 * 类描述：房间管理者权限弹窗
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnRoomAdminFunDialog extends AppCompatDialogFragment {

    public static final String Admin = "admin";//管理
    public static final String ShutUp = "shutUp";//禁言
    public static final String KickOut = "kickOut";//踢出房间
    public static final String Black = "black";//拉黑


    @BindView(R.id.mTvAdmin)
    TextView mTvAdmin;
    @BindView(R.id.mTvCanChat)
    TextView mTvCanChat;
    private Activity mActivity;
    private static HnRoomAdminFunDialog dialog;
    private String mUserIsAdmin = "N", mUserIsShutUp = "N";
    private String mMineRole;
    private Unbinder mUnbinder;
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if(mUnbinder!=null)mUnbinder.unbind();
    }
    public static HnRoomAdminFunDialog newInstance(String role, String userIsAdmin, String userIsShutUp) {
        dialog = new HnRoomAdminFunDialog();
        Bundle bundle = new Bundle();

        bundle.putString("role", role);
        bundle.putString("userIsAdmin", userIsAdmin);
        bundle.putString("userIsShutUp", userIsShutUp);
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
        mMineRole = getArguments().getString("role");
        mUserIsAdmin = getArguments().getString("userIsAdmin");
        mUserIsShutUp = getArguments().getString("userIsShutUp");


        View view = View.inflate(mActivity, R.layout.dialog_room_admin_fun, null);
        mUnbinder= ButterKnife.bind(this, view);

        if(!TtRoomConstans.userIsOwner(mMineRole)){
            mTvAdmin.setVisibility(View.GONE);
        }
        mUserIsAdmin=  TtRoomConstans.userIsAdmin(mUserIsAdmin) ?"Y":"N";
        mTvAdmin.setText("Y".equals(mUserIsAdmin) ? HnUiUtils.getString(R.string.room_admin_cancel) : HnUiUtils.getString(R.string.room_admin_set));
        mTvCanChat.setText("Y".equals(mUserIsShutUp) ? HnUiUtils.getString(R.string.prohibit_to_speak_cancel) : HnUiUtils.getString(R.string.prohibit_to_speak_set));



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
            super.show(manager, "roomAdminFun");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }

    @OnClick({R.id.mTvAdmin, R.id.mTvCanChat, R.id.mTvKickOut, R.id.mTvBlack, R.id.mTvCancel})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvAdmin:
                if (mListener != null)
                    mListener.onClick(Admin, "Y".equals(mUserIsAdmin) ? true : false);
                break;
            case R.id.mTvCanChat:
                if (mListener != null)
                    mListener.onClick(ShutUp, "Y".equals(mUserIsShutUp) ? true : false);

                break;
            case R.id.mTvKickOut:
                if (mListener != null) mListener.onClick(KickOut, false);
                break;
            case R.id.mTvBlack:
                if (mListener != null) mListener.onClick(Black, false);
                break;
            case R.id.mTvCancel:

                break;

        }
        dismissAllowingStateLoss();
    }

    public interface OnAdminFunClickListener {
        void onClick(String type, boolean isCancle);
    }

    private OnAdminFunClickListener mListener;

    public HnRoomAdminFunDialog setOnAdminFunClickListener(OnAdminFunClickListener listener) {
        this.mListener = listener;
        return dialog;
    }
}
