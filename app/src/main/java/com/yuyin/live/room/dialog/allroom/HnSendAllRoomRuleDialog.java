package com.yuyin.live.room.dialog.allroom;

import android.app.Dialog;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.hn.library.base.BaseActivity;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnUtils;
import com.reslibrarytwo.model.HnBroadCastConfigModel;
import com.yuyin.live.R;
import com.yuyin.live.room.adapter.HnSendAllRoomRuleAdapter;

import java.util.ArrayList;


/**
 * 发送全服广播说明
 */
public class HnSendAllRoomRuleDialog extends AppCompatDialogFragment  {

    private static HnSendAllRoomRuleDialog sDialog;
    private BaseActivity mActivity;

    public static HnSendAllRoomRuleDialog newInstance(ArrayList<HnBroadCastConfigModel.DBean.DescBean> desc) {
        Bundle args = new Bundle();
        if (sDialog == null){
            sDialog = new HnSendAllRoomRuleDialog();
        }
        args.putParcelableArrayList("desc",desc);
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
        View view = View.inflate(mActivity, R.layout.dialog_send_all_room_rule, null);
        if (getArguments() == null){
            dismissAllowingStateLoss();
        }else {
            view.findViewById(R.id.ivCancel).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dismissAllowingStateLoss();
                }
            });
            RecyclerView rvRule = view.findViewById(R.id.rvRule);
            rvRule.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL,false));
            HnSendAllRoomRuleAdapter adapter = new HnSendAllRoomRuleAdapter();
            rvRule.setAdapter(adapter);
            ArrayList<HnBroadCastConfigModel.DBean.DescBean> desc = getArguments().getParcelableArrayList("desc");
            if (desc != null && desc.size() > 0){
                adapter.setList(desc);
            }
        }
        return initDialog(view);
    }

    private Dialog initDialog(View view){
        Dialog dialog = new Dialog(mActivity, R.style.PXCenterDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(true);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.CENTER);

        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width =  mActivity.getWindowManager().getDefaultDisplay().getWidth() - HnUtils.dip2px(mActivity,80.0f);
        params.height =  mActivity.getWindowManager().getDefaultDisplay().getHeight() - HnUtils.dip2px(mActivity,200.0f);
        alertWindow.setAttributes(params);
        return dialog;
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "sendAllRoomRuleDialog");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }
}
