package com.yuyin.live.live.dialog.pk;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.widget.RelativeLayout;

import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;

import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.yuyin.live.R;


/**
 * 类描述：PK结果
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */
public class HnLiveRoomPkResultDialog extends AppCompatDialogFragment {

    private Activity mActivity;
    private static HnLiveRoomPkResultDialog dialog;

    public static HnLiveRoomPkResultDialog newInstance(String success_room_id,
                                                       String mMyRoomId,
                                                       String mOtherRoomId,
                                                       String mRoomCover) {
        dialog = new HnLiveRoomPkResultDialog();
        Bundle bundle = new Bundle();
        bundle.putString("success_room_id", success_room_id);
        bundle.putString("mMyRoomId", mMyRoomId);
        bundle.putString("mOtherRoomId", mOtherRoomId);
        bundle.putString("mRoomCover", mRoomCover);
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
        String success_room_id = getArguments().getString("success_room_id");
        String mMyRoomId = getArguments().getString("mMyRoomId");
        String mOtherRoomId = getArguments().getString("mOtherRoomId");
        String mRoomCover = getArguments().getString("mRoomCover");

        View view = View.inflate(mActivity, R.layout.dialog_live_room_pk_result, null);
        FrescoImageView mIvRedHead = view.findViewById(R.id.mIvRedHead);
        FrescoExtKt.setControllerDefUrlNoPlace( mIvRedHead, mRoomCover);
        RelativeLayout rlRoot = view.findViewById(R.id.rlRoot);

        if (!TextUtils.isEmpty(success_room_id)&&success_room_id.equals(mMyRoomId)) {//我方赢了
            rlRoot.setBackground(ContextCompat.getDrawable(mActivity,R.drawable.icon_live_room_result_victory));
        } else if (!TextUtils.isEmpty(success_room_id)&&success_room_id.equals(mOtherRoomId)) {//敌方赢了
            rlRoot.setBackground(ContextCompat.getDrawable(mActivity,R.drawable.icon_live_room_result_smooth));
        } else {//平局
            rlRoot.setBackground(ContextCompat.getDrawable(mActivity,R.drawable.icon_live_room_result_defalt));
        }
        rlRoot.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dismiss();
            }
        });
        Dialog dialog = new Dialog(mActivity, R.style.PXCenterDialog);
        dialog.setContentView(view);
        Window window = dialog.getWindow();
        window.setGravity(Gravity.CENTER);
        return dialog;
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "RoomPkResult");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        super.onDismiss(dialog);
        if (onPkResultDismiss != null){
            onPkResultDismiss.dismiss();
        }
    }

    private OnPkResultDismiss onPkResultDismiss;
    public HnLiveRoomPkResultDialog setOnPkResultDismiss(OnPkResultDismiss onPkResultDismiss) {
        this.onPkResultDismiss = onPkResultDismiss;
        return this;
    }
    public interface OnPkResultDismiss{
        void dismiss();
    }
}
