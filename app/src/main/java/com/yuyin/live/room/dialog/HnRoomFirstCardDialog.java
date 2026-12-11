package com.yuyin.live.room.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentManager;

import com.bumptech.glide.Glide;
import com.hn.library.base.BaseActivity;
import com.hn.library.config.HnConstants;
import com.hn.library.control.HnUserControl;
import com.yuyin.live.R;
import com.hn.library.ext.ExtKt;


/**
 * 新人首次进房获取礼物卡
 */
public class HnRoomFirstCardDialog extends AppCompatDialogFragment {

    private static HnRoomFirstCardDialog sDialog;
    private BaseActivity mActivity;

    private String giftLogo;
    private String giftName;
    private String giftNum;

    public static HnRoomFirstCardDialog newInstance(String giftLogo,String giftName,String giftNum) {
        Bundle args = new Bundle();
        if (sDialog == null){
            sDialog = new HnRoomFirstCardDialog();
        }
        args.putString("giftLogo",giftLogo);
        args.putString("giftName",giftName);
        args.putString("giftNum",giftNum);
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
        View view = View.inflate(mActivity, R.layout.dialog_first_recharge_card, null);
        //转起来转起来
        Animation animation = AnimationUtils.loadAnimation(mActivity,R.anim.anim_rotate_from_self);
        animation.setInterpolator(new LinearInterpolator());
        animation.setRepeatCount(-1);
        animation.setDuration(3000);
        view.findViewById(R.id.ivLight).setAnimation(animation);
        if (getArguments() == null){
            dismissAllowingStateLoss();
        }else {
            giftLogo = getArguments().getString("giftLogo");
            giftNum = getArguments().getString("giftNum");
            giftName = getArguments().getString("giftName");
        }

        if (HnConstants.GIRL.equals(HnUserControl.getInstance().getUserGender())){
            //显示男的
            Glide.with(mActivity)
                    .load(TextUtils.isEmpty(giftLogo) ? R.drawable.icon_first_love : giftLogo)
                    .into((ImageView) view.findViewById(R.id.ivGiftLogo));
            ((TextView)view.findViewById(R.id.tvHintText)).setText("使用表白卡让麦上的小哥哥对你表白");
            ((ImageView)view.findViewById(R.id.ivFirstTitle)).setImageResource(R.drawable.icon_first_text_boy);
        }else {
            Glide.with(mActivity)
                    .load(TextUtils.isEmpty(giftLogo) ? R.drawable.icon_first_coquetry : giftLogo)
                    .into((ImageView) view.findViewById(R.id.ivGiftLogo));
            ((TextView)view.findViewById(R.id.tvHintText)).setText("使用撒娇卡让麦上的小姐姐对你撒娇");
            ((ImageView)view.findViewById(R.id.ivFirstTitle)).setImageResource(R.drawable.icon_first_text_girl);
        }
        ((TextView)view.findViewById(R.id.tvGiftName)).setText(giftName + " x " + giftNum);
        TextView tvUseRightNow = view.findViewById(R.id.tvUseRightNow);
        if (tvUseRightNow != null){
            ExtKt.onClick(tvUseRightNow,1000,textView -> {
                dismissAllowingStateLoss();
                if (listener != null){
                    listener.onUse();
                }
                return null;
            });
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
            super.show(manager, "roomFirstCardRecharge");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }
    }

    @Override
    public void onDismiss(@NonNull DialogInterface dialog) {
        super.onDismiss(dialog);
        if (listener != null){
            listener.dismiss();
        }
    }

    private OnUseListener listener;
    public HnRoomFirstCardDialog setListener(OnUseListener listener) {
        this.listener = listener;
        return this;
    }
    public interface OnUseListener{
        void onUse();
        void dismiss();
    }
}
