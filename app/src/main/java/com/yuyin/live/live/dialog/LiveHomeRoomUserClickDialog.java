package com.yuyin.live.live.dialog;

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


/**
 * 直播房房主点击用户
 */

public class LiveHomeRoomUserClickDialog extends AppCompatDialogFragment{

    private BaseActivity mActivity;
    private static LiveHomeRoomUserClickDialog dialog;
    private String mType;


    public static LiveHomeRoomUserClickDialog newInstance(String type) {
        dialog = new LiveHomeRoomUserClickDialog();
        Bundle bundle = new Bundle();
        bundle.putString("type", type);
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
        View view = View.inflate(mActivity, R.layout.dialog_live_home_room_bottom_enter_room, null);
        TextView tvHoldingCustomersToWheat = view.findViewById(R.id.tvHoldingCustomersToWheat);
        tvHoldingCustomersToWheat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismissAllowingStateLoss();
                if(listener != null){
                    listener.onHoldingCustomersToWheat();
                }
            }
        });

        mType = getArguments().getString("type");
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

    public LiveHomeRoomUserClickDialog setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
        return dialog;
    }

    public interface OnItemClickListener {
        //抱用户上麦
        void onHoldingCustomersToWheat();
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