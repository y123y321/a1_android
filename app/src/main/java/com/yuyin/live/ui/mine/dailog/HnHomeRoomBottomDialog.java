package com.yuyin.live.ui.mine.dailog;

import static android.view.View.VISIBLE;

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
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUserControl;
import com.yuyin.live.R;


/**
 * 首页玩柚底部弹窗
 */

public class HnHomeRoomBottomDialog extends AppCompatDialogFragment{

    private BaseActivity mActivity;
    private static HnHomeRoomBottomDialog dialog;


    public static HnHomeRoomBottomDialog newInstance() {
        dialog = new HnHomeRoomBottomDialog();
        Bundle bundle = new Bundle();
        dialog.setArguments(bundle);
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        View view = View.inflate(mActivity, R.layout.dialog_home_room_bottom_enter_room, null);
        TextView tvMyLiveRoom = view.findViewById(R.id.tvMyLiveRoom);
        TextView tvPartyRoom = view.findViewById(R.id.tvPartyRoom);
        if(HnAppConfigUtil.getOpenlive()){
            tvMyLiveRoom.setVisibility(VISIBLE);
        }else {
            tvMyLiveRoom.setVisibility(View.GONE);
        }
        view.findViewById(R.id.mTvCancel).setOnClickListener(v -> dismissAllowingStateLoss());
        tvMyLiveRoom.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismissAllowingStateLoss();
                if(listener != null){
                    listener.onMyLiveRoomClick();
                }
            }
        });

        tvPartyRoom.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismissAllowingStateLoss();
                if (listener != null){
                    listener.onPartyRoomClick();
                }
            }
        });

        if (HnUserControl.getInstance().isUserHaveOrganization()){
            tvPartyRoom.setVisibility(VISIBLE);
        }else {
            tvPartyRoom.setVisibility(View.GONE);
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


    private OnItemClickListener listener;

    public HnHomeRoomBottomDialog setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
        return dialog;
    }

    public interface OnItemClickListener {
        void onMyLiveRoomClick();
        void onPartyRoomClick();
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
}