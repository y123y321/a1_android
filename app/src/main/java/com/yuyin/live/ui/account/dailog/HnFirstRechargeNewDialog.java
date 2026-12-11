package com.yuyin.live.ui.account.dailog;

import android.app.Dialog;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.control.HnUserControl;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnUtils;
import com.yuyin.live.R;
import com.yuyin.live.ui.web.HnWebActivity;
import com.yuyin.live.ui.account.activity.HnRechargeCoinActivity;
import com.yuyin.live.ui.account.adapter.HnFirstRechargeAdapter;
import com.hn.library.ext.ExtKt;
import com.yuyin.live.ui.account.model.HnFirstRechargeModel;

import java.util.ArrayList;
import java.util.List;


/**
 * 最新的首冲有礼
 */
public class HnFirstRechargeNewDialog extends AppCompatDialogFragment {

    private BaseActivity mActivity;

    public static HnFirstRechargeNewDialog newInstance() {
        Bundle args = new Bundle();
        HnFirstRechargeNewDialog sDialog = new HnFirstRechargeNewDialog();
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
        View view = View.inflate(mActivity, R.layout.dialog_first_recharge_new, null);
        view.findViewById(R.id.ivClose).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismissAllowingStateLoss();
            }
        });
        ImageView ivGotoRecharge = view.findViewById(R.id.ivGotoRecharge);
        if (ivGotoRecharge != null){
            ExtKt.onClick(ivGotoRecharge,1000,imageView -> {
                if (mActivity != null){
                    HnRechargeCoinActivity.luncher(mActivity);
                }
                return null;
            });
        }
        ImageView ivReward = view.findViewById(R.id.ivReward);
        if (ivReward != null){
            ExtKt.onClick(ivReward,1000,imageView -> {
                if (mActivity != null){
                    HnWebActivity.luncher(mActivity,"抽奖",HnUserControl.getInstance().getDeviceRechargeUrl(),HnWebActivity.Other);
                }
                return null;
            });
        }
        //itemWidth = （屏幕宽-60*2-16*2）/4
        int itemWidth = (ExtKt.screenWidth(mActivity) - HnUtils.dip2px(mActivity,152.0f)) / 4;

        RecyclerView rvFirstRecharge = view.findViewById(R.id.rvFirstRecharge);
        rvFirstRecharge.setLayoutManager(new HnLinearLayoutManager(mActivity));
        rvFirstRecharge.setAdapter(new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (mActivity == null) return;
                RecyclerView rvSmall = holder.getView(R.id.rvSmall);
                List<HnFirstRechargeModel> modelList = new ArrayList<>();
                GridLayoutManager manager;
                RecyclerView.LayoutParams params = (RecyclerView.LayoutParams) holder.getView(R.id.rlRoot).getLayoutParams();
                params.topMargin = HnUtils.dip2px(mActivity,8.0f);
                params.leftMargin = HnUtils.dip2px(mActivity,8.0f);
                params.rightMargin = HnUtils.dip2px(mActivity,8.0f);
                switch (position){
                    case 0:
                        params.bottomMargin = 0;
                        manager = new GridLayoutManager(mActivity,3);
                        modelList.add(new HnFirstRechargeModel(R.drawable.icon_first_recharge_icon_1,"头像框"));
                        modelList.add(new HnFirstRechargeModel(R.drawable.icon_first_recharge_icon_2,"撒娇卡"));
                        modelList.add(new HnFirstRechargeModel(R.drawable.icon_first_recharge_icon_3,"抽奖"));
                        ((ImageView)holder.getView(R.id.ivTitle)).setImageResource(R.drawable.icon_first_recharge_title_6);
                        break;
                    case 1:
                        params.bottomMargin = 0;
                        manager = new GridLayoutManager(mActivity,4);
                        modelList.add(new HnFirstRechargeModel(R.drawable.icon_first_recharge_icon_4,"头像框"));
                        modelList.add(new HnFirstRechargeModel(R.drawable.icon_first_recharge_icon_5,"撒娇卡"));
                        modelList.add(new HnFirstRechargeModel(R.drawable.icon_first_recharge_icon_6,"表白卡"));
                        modelList.add(new HnFirstRechargeModel(R.drawable.icon_first_recharge_icon_7,"抽奖"));
                        ((ImageView)holder.getView(R.id.ivTitle)).setImageResource(R.drawable.icon_first_recharge_title_98);
                        break;
                    default:
                        params.bottomMargin = HnUtils.dip2px(mActivity,8.0f);
                        manager = new GridLayoutManager(mActivity,4);
                        modelList.add(new HnFirstRechargeModel(R.drawable.icon_first_recharge_icon_8,"头像框"));
                        modelList.add(new HnFirstRechargeModel(R.drawable.icon_first_recharge_icon_9,"撒娇卡"));
                        modelList.add(new HnFirstRechargeModel(R.drawable.icon_first_recharge_icon_10,"表白卡"));
                        modelList.add(new HnFirstRechargeModel(R.drawable.icon_first_recharge_icon_11,"抽奖"));
                        ((ImageView)holder.getView(R.id.ivTitle)).setImageResource(R.drawable.icon_first_recharge_title_298);
                        break;
                }
                rvSmall.setLayoutManager(manager);
                rvSmall.setAdapter(new HnFirstRechargeAdapter(itemWidth,modelList));
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_first_recharge_item;
            }

            @Override
            public int getItemCount() {
                return 3;
            }
        });

        return initDialog(view);
    }

    private Dialog initDialog(View view){
        Dialog dialog = new Dialog(mActivity, R.style.PXCenterDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(false);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.CENTER);

        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.dimAmount = 0.8f;
        params.width = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth() * 0.86);
//        params.height = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth() * 0.9);
        alertWindow.setAttributes(params);
        return dialog;
    }
    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "firstRecharge");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }
    }
}
