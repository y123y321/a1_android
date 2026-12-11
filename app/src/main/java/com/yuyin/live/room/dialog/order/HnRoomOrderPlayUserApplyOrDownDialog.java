package com.yuyin.live.room.dialog.order;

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

import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialogDismissLis.HnOnDialogDismissBean;
import com.hn.library.dialogDismissLis.HnOnDialogDismissListener;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.fresco.FrescoImageView;
import com.reslibrarytwo.event.HnRoomPushConst;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnRoomBiz;
import com.yuyin.live.room.model.TtRoomSendMessageModel;

import org.greenrobot.eventbus.EventBus;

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

public class HnRoomOrderPlayUserApplyOrDownDialog extends AppCompatDialogFragment implements BaseRequestStateListener {


    @BindView(R.id.mIvImg)
    FrescoImageView mIvImg;
    @BindView(R.id.mTvApply)
    TextView mTvApply;
    @BindView(R.id.mTvTitle)
    TextView mTvTitle;
    @BindView(R.id.mTvName)
    TextView mTvName;
    Unbinder mUnbinder;
    private Activity mActivity;
    private static HnRoomOrderPlayUserApplyOrDownDialog dialog;
    private String mRoomId;
    private boolean mUpMic=true;
    private HnRoomBiz mRoomBiz;
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (mUnbinder != null) mUnbinder.unbind();
    }

    public static HnRoomOrderPlayUserApplyOrDownDialog newInstance(String roomId, boolean up) {
        dialog = new HnRoomOrderPlayUserApplyOrDownDialog();
        Bundle bundle = new Bundle();

        bundle.putString("roomId", roomId);
        bundle.putBoolean("up", up);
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
        mRoomId = getArguments().getString("roomId");
        mUpMic = getArguments().getBoolean("up");
        mRoomBiz = new HnRoomBiz(mActivity);
        mRoomBiz.setListener(this);
        View view = View.inflate(mActivity, R.layout.dialog_room_playuser_apply_or_down, null);
        mUnbinder = ButterKnife.bind(this, view);
        if(mUpMic){
            mTvTitle.setText("上麦试音");
            mTvApply.setText("申请上麦");
//            FrescoExtKt.setControllerDefUrl(mIvImg, HnUserControl.getInstance().getUserAvatar());
        }else {
            mTvTitle.setText("正在麦上");
            mTvApply.setText("确定下麦");
            mIvImg.setVisibility(View.VISIBLE);
            FrescoExtKt.setControllerDefUrl(mIvImg, HnUserControl.getInstance().getUserAvatar());
        }
        mTvName.setText(HnUserControl.getInstance().getUserName());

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
            super.show(manager, "roomOrderPlayApply");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }


    @OnClick(R.id.mTvApply)
    public void onViewClicked() {
        mTvApply.setEnabled(false);
        if(mUpMic){
            mRoomBiz.setGoToSeat(mRoomId, "-1");
        }else {
            mRoomBiz.setLeaveMicSeat(mRoomId, -1);
        }
    }


    private HnOnDialogDismissListener mListener;

    public HnRoomOrderPlayUserApplyOrDownDialog setOnDismissListener(HnOnDialogDismissListener listener) {
        this.mListener = listener;
        return dialog;
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mRoomBiz == null) return;
        if(mTvApply!=null)mTvApply.setEnabled(true);
        if (mRoomBiz.RoomGotoSeat.equals(type)) {
            /**
             * 上麦
             */
            TtRoomSendMessageModel model= (TtRoomSendMessageModel) obj;
            EventBus.getDefault().post(new HnRoomPushConst(HnRoomPushConst.ROOM_ON_SEAT,model));
//            HnSeatOperationModel model = (HnSeatOperationModel) obj;
//            if (mListener != null)
//                mListener.onDismiss(new HnOnDialogDismissBean(model.getD().getNew_wait_count().getOrdinary()+"", "Y"));
            dismiss();
        } else if (mRoomBiz.RoomLeaveMicSeat.equals(type)) {//下麦
            if (mListener != null)
                mListener.onDismiss(new HnOnDialogDismissBean("0", "N"));
            dismiss();
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mRoomBiz == null) return;
        HnToastUtils.showBottomToast(msg);
        if(mTvApply!=null)mTvApply.setEnabled(true);
    }
}
