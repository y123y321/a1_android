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
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.yuyin.live.R;

/**
 * 玩柚房间替换冠名
 **/
public class HnRoomCamptionReplaceDialog extends AppCompatDialogFragment {


    private BaseActivity mActivity;
    private static HnRoomCamptionReplaceDialog dialog;

    private FrescoImageView mIvUserImg,mIvUserImg2;
    private TextView tvCancel,tvSure;

    private String header1 = "";
    private String headerWear1 = "";
    private String header2 = "";
    private String headerWear2 = "";


    public static HnRoomCamptionReplaceDialog newInstance(String header1,String headerWear1,String header2,String headerWear2) {
        dialog = new HnRoomCamptionReplaceDialog();
        Bundle bundle = new Bundle();
        bundle.putString("header1",header1);
        bundle.putString("headerWear1",headerWear1);
        bundle.putString("header2",header2);
        bundle.putString("headerWear2",headerWear2);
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
        View view = View.inflate(mActivity, R.layout.dialog_room_camption_replace, null);
        mIvUserImg = view.findViewById(R.id.mIvUserImg);
        mIvUserImg2 = view.findViewById(R.id.mIvUserImg2);
        tvCancel = view.findViewById(R.id.tvCancel);
        tvSure = view.findViewById(R.id.tvSure);
        tvCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismissAllowingStateLoss();
            }
        });
        tvSure.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismissAllowingStateLoss();
                if (listener != null){
                    listener.sure();
                }
            }
        });
        header1 = getArguments().getString("header1");
        headerWear1 = getArguments().getString("headerWear1");
        header2 = getArguments().getString("header2");
        headerWear2 = getArguments().getString("headerWear2");

        if (!TextUtils.isEmpty(header1)){
            FrescoExtKt.setControllerDefUrl(mIvUserImg, header1);
        }

        if (!TextUtils.isEmpty(header2)){
            FrescoExtKt.setControllerDefUrl(mIvUserImg2, header2);
        }


        return initDialog(view);
    }

    private OnSureClickListener listener;

    public HnRoomCamptionReplaceDialog setListener(OnSureClickListener listener) {
        this.listener = listener;
        return this;
    }

    public interface OnSureClickListener{
        void sure();
    }


    private Dialog initDialog(View view) {
        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        dialog.setContentView(view);
        Window window = dialog.getWindow();
        window.setGravity(Gravity.CENTER);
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
            super.show(manager, tag);
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }



}