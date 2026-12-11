package com.yuyin.live.live.dialog;

import android.app.Dialog;
import android.os.Bundle;

import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;

import com.hn.library.base.BaseActivity;
import com.hn.library.utils.HnUtils;
import com.yuyin.live.R;
import com.yuyin.live.live.adapter.LiveRoomRuleAdapter;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;

import java.util.ArrayList;
import java.util.List;


/**
 * 直播间抱用户上麦规则
 */

public class LiveRoomCharmRuleDialog extends AppCompatDialogFragment{

    private BaseActivity mActivity;
    private static LiveRoomCharmRuleDialog dialog;
    private List<TtEnterRoomMessageModel.DBean.SeatConfig> seatConfig;

    private RecyclerView rvLiveRoomRule;
    private LiveRoomRuleAdapter mAdapter;

    public static LiveRoomCharmRuleDialog newInstance(ArrayList<TtEnterRoomMessageModel.DBean.SeatConfig> seatConfig) {
        dialog = new LiveRoomCharmRuleDialog();
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("seatConfig", seatConfig);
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
        seatConfig = getArguments().getParcelableArrayList("seatConfig");
        View view = View.inflate(mActivity, R.layout.dialog_live_room_rule, null);
        rvLiveRoomRule = view.findViewById(R.id.rvLiveRoomRule);
        ImageView ivClose = view.findViewById(R.id.ivClose);
        ivClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismissAllowingStateLoss();
            }
        });
        initRv();

        return initDialog(view);
    }

    private void initRv() {
        LinearLayoutManager layoutManager = new LinearLayoutManager(mActivity);
        layoutManager.setOrientation(LinearLayoutManager.VERTICAL);
        rvLiveRoomRule.setLayoutManager(layoutManager);

        mAdapter = new LiveRoomRuleAdapter(seatConfig);
        rvLiveRoomRule.setAdapter(mAdapter);

        if (mActivity != null){
            View headerView = mActivity.getLayoutInflater().inflate(R.layout.adapter_item_live_room_rule_header,null);
            mAdapter.addHeaderView(headerView);
        }
    }

    private Dialog initDialog(View view){
        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        dialog.setContentView(view);
        Window window = dialog.getWindow();
        window.setGravity(Gravity.CENTER);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (int) ((mActivity.getWindowManager().getDefaultDisplay().getWidth()) - HnUtils.dp2px(mActivity.getResources(),50));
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