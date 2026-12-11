package com.yuyin.live.room.dialog.appredpacket;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.reslibrarytwo.model.HnGetRedpacketModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.account.activity.HnRechargeCoinActivity;
import com.yuyin.live.ui.user.activity.HnMineSignAndTaskActivity;
import com.yuyin.live.ui.mall.activity.HnMyDressUpActivity;

/**
 * 类描述：宝箱开启
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnRoomRedpacketOpenSuccessDialog extends DialogFragment {

    private BaseActivity mActivity;


    public static HnRoomRedpacketOpenSuccessDialog getInstance(HnGetRedpacketModel.DBean bean) {
        HnRoomRedpacketOpenSuccessDialog dialog = new HnRoomRedpacketOpenSuccessDialog();
        Bundle bundle = new Bundle();
        bundle.putSerializable("bean", bean);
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

        HnGetRedpacketModel.DBean bean = (HnGetRedpacketModel.DBean) getArguments().getSerializable("bean");

        View view = View.inflate(mActivity, R.layout.dialog_redpacket_open_success, null);
        FrescoImageView mIvImg = view.findViewById(R.id.mIvImg);
        TextView mTvName = view.findViewById(R.id.mTvName);
        FrescoExtKt.setControllerDefUrl(mIvImg, bean.getIcon());
        mTvName.setText(bean.getName());

        view.findViewById(R.id.mIvClose).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });
        view.findViewById(R.id.mLookGift).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //允许值: 'coin(金币)', 'score(积分)', 'avatar_frame(头像框)', 'mount(座驾)', 'bubble(气泡)'
                if ("avatar_frame".equals(bean.getCategory())
                        || "mount".equals(bean.getCategory())
                        || "bubble".equals(bean.getCategory())) {
                    HnMyDressUpActivity.luncher(mActivity,true);
                } else if ("score".equals(bean.getCategory())) {
                    HnMineSignAndTaskActivity.luncher(mActivity);
                } else {
                    HnRechargeCoinActivity.luncher(mActivity);
                }
                dismiss();
            }
        });

        Dialog dialog = new Dialog(mActivity, R.style.PXRightDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(true);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.CENTER);
        //初始化组件
        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth() * 0.9f);
        alertWindow.setAttributes(params);
        return dialog;
    }


    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "redpacketOpenSuccess");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }
    }

    @Override
    public void dismiss() {
        super.dismiss();
    }
}

