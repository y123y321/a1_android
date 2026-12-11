package com.yuyin.live.room.dialog;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatDialogFragment;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.view.roundbutton.RoundButton;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnRoomBiz;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.room.activity.HnRoomSetMessageActivity;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;


/**
 * 类描述：修改房间标签
 * Version:  1.0.0
 */
public class HnRoomChangeTipDialog extends AppCompatDialogFragment implements BaseRequestStateListener {

    private static HnRoomChangeTipDialog sDialog;
    @BindView(R.id.mTvRadio)
    RoundButton mTvRadio;
    @BindView(R.id.mTvChat)
    RoundButton mTvChat;
    @BindView(R.id.mTvMusic)
    RoundButton mTvMusic;
    @BindView(R.id.mTvMakeFriend)
    RoundButton mTvMakeFriend;
    @BindView(R.id.mTvTeam)
    RoundButton mTvTeam;
    @BindView(R.id.mTvSure)
    TextView mTvSure;

    private BaseActivity mActivity;

    private String mRoomTip, mOldRoomTip, roomId;
    private HnRoomBiz mRoomBiz;
    private int mBackGround;
    private Unbinder mUnbinder;
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if(mUnbinder!=null)mUnbinder.unbind();
    }
    public static HnRoomChangeTipDialog newInstance(String roomTip, String roomId, int backGround) {

        Bundle args = new Bundle();
        if (sDialog == null)
            sDialog = new HnRoomChangeTipDialog();
        args.putString("tip", roomTip);
        args.putString("roomId", roomId);
        args.putInt("backGround", backGround);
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
        mRoomTip = getArguments().getString("tip");
        roomId = getArguments().getString("roomId");
        mBackGround = getArguments().getInt("backGround");
        mOldRoomTip = mRoomTip;
        if (TextUtils.isEmpty(mRoomTip)) mRoomTip = TtRoomConstans.ROOM_CATE_NORMAL;
        mRoomBiz = new HnRoomBiz(mActivity);
        mRoomBiz.setListener(this);

        View view = View.inflate(mActivity, R.layout.dialog_change_room_tip, null);
        mUnbinder= ButterKnife.bind(this, view);
        setTipSelect();


        Dialog dialog = new Dialog(mActivity, R.style.PXRightDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(false);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.CENTER);

        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth() * 0.7);
        alertWindow.setAttributes(params);

        return dialog;
    }


    /**
     * dialog消失
     */
    private void dialogDismiss() {
        if (sDialog != null) {
            sDialog.dismissAllowingStateLoss();
            sDialog = null;
        }
    }

    @Override
    public void dismiss() {
        super.dismiss();
        mRoomBiz = null;
        sDialog = null;
    }

    private OnChangeSuccessListener mListener;


    @OnClick({R.id.mIvClose, R.id.mTvRadio, R.id.mTvChat, R.id.mTvMusic, R.id.mTvTeam, R.id.mTvMakeFriend, R.id.mTvSure, R.id.mTvMoreSet})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mIvClose:
                dialogDismiss();
                break;
            case R.id.mTvRadio:
                mRoomTip = TtRoomConstans.ROOM_CATE_RADIO;
                setTipSelect();

                break;
            case R.id.mTvChat:
                mRoomTip = TtRoomConstans.ROOM_CATE_NORMAL;
                setTipSelect();
                break;
            case R.id.mTvMusic:
                mRoomTip = TtRoomConstans.ROOM_CATE_MUSIC;
                setTipSelect();
                break;
            case R.id.mTvMakeFriend:
                mRoomTip = TtRoomConstans.ROOM_CATE_FRIEND;
                setTipSelect();
                break;
            case R.id.mTvTeam:
                mRoomTip = TtRoomConstans.ROOM_CATE_TEAMBATTLES;
                setTipSelect();
                break;
            case R.id.mTvSure:
                if (!mOldRoomTip.equals(mRoomTip)) {
                    if (mBackGround > 3) {
                        mBackGround = 1;
                    }
                }
                mRoomBiz.updateRoomSetMessage(roomId, mRoomTip, mBackGround);

                break;
            case R.id.mTvMoreSet:
                HnRoomSetMessageActivity.luncher(mActivity, roomId, true);
                dialogDismiss();
                break;
        }
    }

    private void setTipSelect() {

        if (TtRoomConstans.ROOM_CATE_RADIO.equals(mRoomTip)) {
            mTvChat.setSelected(false);
            mTvMakeFriend.setSelected(false);
            mTvMusic.setSelected(false);
            mTvRadio.setSelected(true);
            mTvTeam.setSelected(false);
        } else if (TtRoomConstans.ROOM_CATE_MUSIC.equals(mRoomTip)) {
            mTvChat.setSelected(false);
            mTvMakeFriend.setSelected(false);
            mTvMusic.setSelected(true);
            mTvRadio.setSelected(false);
            mTvTeam.setSelected(false);
        } else if (TtRoomConstans.ROOM_CATE_FRIEND.equals(mRoomTip)) {
            mTvChat.setSelected(false);
            mTvMakeFriend.setSelected(true);
            mTvMusic.setSelected(false);
            mTvRadio.setSelected(false);
            mTvTeam.setSelected(false);
        } else if (TtRoomConstans.ROOM_CATE_NORMAL.equals(mRoomTip)) {
            mTvChat.setSelected(true);
            mTvMakeFriend.setSelected(false);
            mTvMusic.setSelected(false);
            mTvRadio.setSelected(false);
            mTvTeam.setSelected(false);
        } else if (TtRoomConstans.ROOM_CATE_TEAMBATTLES.equals(mRoomTip)) {
            mTvChat.setSelected(false);
            mTvMakeFriend.setSelected(false);
            mTvMusic.setSelected(false);
            mTvRadio.setSelected(false);
            mTvTeam.setSelected(true);
        }
    }

    @Override
    public void requesting() {
        if (mTvSure != null) mTvSure.setEnabled(false);
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (getActivity() == null || mRoomBiz == null) return;
        if (mRoomBiz.RoomUpdateMessage.equals(type)) {

            if (mListener != null) mListener.changeSuccess(mRoomTip);
            mActivity.setTipDialog("修改成功", HnTipDialog.Builder.ICON_TYPE_SUCCESS, new BaseActivity.OnTipDismissListener() {
                @Override
                public void onTipDisMiss() {
                    if (mTvSure != null) mTvSure.setEnabled(true);
                    if (getActivity() == null || mRoomBiz == null) return;
                    dialogDismiss();
                }
            });
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (getActivity() == null || mRoomBiz == null) return;
        if (mRoomBiz.RoomUpdateMessage.equals(type)) {
            if (mTvSure != null) mTvSure.setEnabled(true);
            HnToastUtils.showToastShort(msg);
        }
    }

    public interface OnChangeSuccessListener {
        void changeSuccess(String type);
    }

    public HnRoomChangeTipDialog setOnChangeSuccessListener(OnChangeSuccessListener listener) {
        this.mListener = listener;
        return sDialog;
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "tip");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }
}
