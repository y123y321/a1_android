package com.yuyin.live.room.dialog.allroom;

import android.app.Dialog;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentManager;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.dialog.CommDialog;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnSystemUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUtils;
import com.reslibrarytwo.model.HnAccreditsModel;
import com.reslibrarytwo.model.HnBroadCastConfigModel;
import com.rance.chatui.ui.HnCouponDetailActivity;
import com.yuyin.live.R;
import com.yuyin.live.ui.account.activity.HnRechargeCoinActivity;
import com.yuyin.live.biz.HnBroadCastBiz;
import com.hn.library.ext.ExtKt;

import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;


/**
 * 发送全服广播弹窗
 */
public class HnSendAllRoomDialog extends AppCompatDialogFragment implements BaseRequestStateListener {

    private static final int MAX_COUNT = 30;

    private static HnSendAllRoomDialog sDialog;
    private BaseActivity mActivity;
    private long addOrSubNum = 100;//递增或者递减值
    private long mCurrentPrice = 0;//当前价格
    private long limit = 0;//价格上限
    private long mMinPrice = 0;//价格下限

    private TextView tvCoinNum;
    private ScheduledExecutorService scheduledExecutor;

    private HnBroadCastBiz mBiz;
    private TextView tvTitle;
    private TextView tvToRecharge;

    private String roomId;

    private ImageView ivReduce;
    private ImageView ivAdd;
    private TextView tvSend;
    private EditText mEdContent;
    private View tvCoupon;
    private View couponContent;
    private TextView tvCouponDescription;
    private TextView tvCouponState;
    private View couponDetailAction;
    private final ArrayList<String> couponDetailNames = new ArrayList<>();
    private final ArrayList<String> couponDetailQuantities = new ArrayList<>();
    private final ArrayList<String> couponDetailExpires = new ArrayList<>();

    private MyHandler myHandler = new MyHandler(this);

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mActivity.isFinishing() || mBiz == null) return;
        mActivity.done();
        if (mBiz.BroadCastConfig.equals(type)){
            HnBroadCastConfigModel model = (HnBroadCastConfigModel) obj;
            if (model == null || model.getD() == null){
                return;
            }
            if (tvTitle != null){
                ExtKt.onClick(tvTitle,1000,textView -> {
                    HnSendAllRoomRuleDialog.newInstance(model.getD().getDesc()).show(getFragmentManager(),"");
                    return null;
                });
            }
            mMinPrice = Long.parseLong(model.getD().getUnit_price());
            mCurrentPrice = Long.parseLong(model.getD().getCurrent_price());
            limit = Long.parseLong(model.getD().getLimit());
            setCoinText();
            addOrSubNum = Long.parseLong(model.getD().getIncr());
            if (tvToRecharge != null){
                tvToRecharge.setText(model.getD().getUser_coin() + "");
            }
            bindEvent();
        } else if (mBiz.BroadCastAccredits.equals(type)) {
            updateBroadCastCoupon((HnAccreditsModel) obj);
        }else if (mBiz.BroadCastSend.equals(type)){
            dismissAllowingStateLoss();
            HnToastUtils.showBottomToast("发送成功");
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mActivity.isFinishing() || mBiz == null) return;
        mActivity.done();
        if (mBiz.BroadCastAccredits.equals(type)) {
            hideBroadCastCoupon();
            return;
        }
        if (mBiz.BroadCastSend.equals(type)){
            if (HnServiceErrorUtil.USER_COIN_NOT_ENOUGH == code){
                CommDialog
                        .newInstance(mActivity)
                        .setContent(msg)
                        .setRightText("去充值")
                        .setLeftText("取消")
                        .setClickTwoListener(new CommDialog.TwoSelDialog() {
                            @Override
                            public void leftClick() { }
                            @Override
                            public void rightClick() {
                                if (mActivity != null){
                                    HnRechargeCoinActivity.luncher(mActivity);
                                }
                            }
                        })
                        .show();
            }else {
                if (!TextUtils.isEmpty(msg)){
                    HnToastUtils.showBottomToast(msg);
                }
            }
        }
        if (!TextUtils.isEmpty(msg)){
            HnToastUtils.showBottomToast(msg);
        }
    }

    private static class MyHandler extends Handler{
        final WeakReference<HnSendAllRoomDialog> dialogWeakReference;
        MyHandler(HnSendAllRoomDialog dialog){
            dialogWeakReference = new WeakReference<>(dialog);
        }
        @Override
        public void handleMessage(Message msg) {
            HnSendAllRoomDialog dialog = dialogWeakReference.get();
            int viewId = msg.what;
            switch (viewId) {
                case R.id.ivReduce:
                    if (dialog.mCurrentPrice <= 0){
                        break;
                    }
                    dialog.mCurrentPrice -= dialog.addOrSubNum;
                    if (dialog.mCurrentPrice < dialog.mMinPrice){
                        dialog.mCurrentPrice = dialog.mMinPrice;
                        HnToastUtils.showBottomToast("全服广播最低" + dialog.mCurrentPrice + "钻石");
                        dialog.stopAddOrSubtract();
                    }
                    dialog.setCoinText();
                    break;
                case R.id.ivAdd:
                    dialog.mCurrentPrice += dialog.addOrSubNum;
                    if (dialog.limit > 0 && dialog.mCurrentPrice > dialog.limit){
                        dialog.mCurrentPrice = dialog.limit;
                        HnToastUtils.showBottomToast("全服广播最高" + dialog.limit + "钻石");
                        dialog.stopAddOrSubtract();
                    }
                    dialog.setCoinText();
                    break;
            }
        }
    }


    public static HnSendAllRoomDialog newInstance(String mRoomId) {
        Bundle args = new Bundle();
        if (sDialog == null){
            sDialog = new HnSendAllRoomDialog();
        }
        args.putString("roomId",mRoomId);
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
        roomId = getArguments().getString("roomId","");
        mBiz = new HnBroadCastBiz(mActivity);
        mBiz.setListener(this);
        View view = View.inflate(mActivity, R.layout.dialog_send_all_room, null);
        tvCoupon = view.findViewById(R.id.tvCoupon);
        View rlMid = view.findViewById(R.id.rlMid);
        couponContent = view.findViewById(R.id.rlCouponContent);
        tvCouponDescription = view.findViewById(R.id.tvCouponDescription);
        tvCouponState = view.findViewById(R.id.tvCouponState);
        couponDetailAction = view.findViewById(R.id.ivCouponDetailAction);
        tvCoinNum = view.findViewById(R.id.tvCoinNum);
        tvToRecharge = view.findViewById(R.id.tvToRecharge);
        if (tvToRecharge != null){
            ExtKt.onClick(tvToRecharge,1000,textView -> {
                if (mActivity != null){
                    HnRechargeCoinActivity.luncher(mActivity);
                }
                return null;
            });
        }
        tvTitle = view.findViewById(R.id.tvTitle);
        TextView mTvNum = view.findViewById(R.id.mTvNum);
        mEdContent = view.findViewById(R.id.mEdContent);
        mEdContent.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                return (event.getKeyCode()==KeyEvent.KEYCODE_ENTER);
            }
        });
        mTvNum.setText(mEdContent.getText().toString().length() + "/" + MAX_COUNT);
        initEditListener(mEdContent,mTvNum);
//        mEdContent.requestFocus();
//        HnSystemUtils.showKeyBoard(mEdContent);

        ivAdd = view.findViewById(R.id.ivAdd);
        tvSend = view.findViewById(R.id.tvSend);
        ivReduce = view.findViewById(R.id.ivReduce);

        view.findViewById(R.id.tvCancel).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismissAllowingStateLoss();
            }
        });

        if (couponContent != null) {
            ExtKt.onClick(couponContent, 500, textView -> {
                tvCoupon.setSelected(!tvCoupon.isSelected());
                updateCouponSelectedState();
                return null;
            });
        }
        if (rlMid != null) {
            ExtKt.onClick(rlMid, 500, midView -> {
                if (tvCoupon != null && tvCoupon.isSelected()) {
                    tvCoupon.setSelected(false);
                    updateCouponSelectedState();
                }
                return null;
            });
        }
        if (couponDetailAction != null) {
            ExtKt.onClick(couponDetailAction, 500, actionView -> {
                if (mActivity != null && !couponDetailNames.isEmpty()) {
                    HnCouponDetailActivity.launch(mActivity, false,
                            couponDetailNames, couponDetailQuantities, couponDetailExpires);
                }
                return null;
            });
        }
        return initDialog(view);
    }

    private void bindEvent(){
        if (ivReduce != null){
            ivReduce.setOnTouchListener(new View.OnTouchListener() {
                @Override
                public boolean onTouch(View v, MotionEvent event) {
                    if(event.getAction() == MotionEvent.ACTION_DOWN){
                        updateAddOrSubtract(v.getId());
                    }else if(event.getAction() == MotionEvent.ACTION_UP){
                        stopAddOrSubtract();
                    }
                    return true;
                }
            });
        }
        if (ivAdd != null){
            ivAdd.setOnTouchListener(new View.OnTouchListener() {
                @Override
                public boolean onTouch(View v, MotionEvent event) {
                    if(event.getAction() == MotionEvent.ACTION_DOWN){
                        updateAddOrSubtract(v.getId());
                    }else if(event.getAction() == MotionEvent.ACTION_UP){
                        stopAddOrSubtract();
                    }
                    return true;
                }
            });
        }
        if (tvSend != null){
            ExtKt.onClick(tvSend,1000,textView -> {
                if (mBiz != null && mEdContent != null){
                    String content = mEdContent.getText().toString();
                    if (TextUtils.isEmpty(content) || content.length() < 5){
                        HnToastUtils.showBottomToast("最少输入5个字哦");
                        return null;
                    }
                    mBiz.sendBroadCast(content, mCurrentPrice + "", roomId, tvCoupon.isSelected());
                }
                return null;
            });
        }
    }


    @Override
    public void onResume() {
        super.onResume();
        if (mBiz != null){
            mBiz.getBroadCastConfig();
            mBiz.getBroadCastAccredits();
        }
    }

    private void updateBroadCastCoupon(HnAccreditsModel model) {
        if (model == null || model.getD() == null || model.getD().getAccredits() == null) {
            hideBroadCastCoupon();
            return;
        }

        int couponCount = 0;
        long earliestExpireTime = Long.MAX_VALUE;
        long nowSeconds = System.currentTimeMillis() / 1000;
        List<HnAccreditsModel.ItemBean> validItems = new ArrayList<>();
        for (HnAccreditsModel.AccreditBean accredit : model.getD().getAccredits()) {
            if (accredit == null || !"broadcast".equals(accredit.getCategory()) || accredit.getItems() == null) {
                continue;
            }
            List<HnAccreditsModel.ItemBean> items = accredit.getItems();
            for (HnAccreditsModel.ItemBean item : items) {
                if (item == null) {
                    continue;
                }
                int itemCount = parseCouponCount(item.getNumber());
                if (itemCount <= 0) {
                    continue;
                }
                long expireTime = item.getExpire_time();
                if (expireTime > 0 && expireTime <= nowSeconds) {
                    continue;
                }
                validItems.add(item);
                couponCount += itemCount;
                if (expireTime > 0 && expireTime < earliestExpireTime) {
                    earliestExpireTime = expireTime;
                }
            }
        }

        if (couponCount <= 0 || tvCoupon == null || tvCouponDescription == null) {
            hideBroadCastCoupon();
            return;
        }

        StringBuilder description = new StringBuilder("可用 ")
                .append(couponCount)
                .append(" 张");
        if (earliestExpireTime != Long.MAX_VALUE) {
            SimpleDateFormat dateFormat = new SimpleDateFormat("M/d HH:mm", Locale.CHINA);
            description.append(" · 最早 ")
                    .append(dateFormat.format(new Date(earliestExpireTime * 1000L)))
                    .append(" 到期");
        }
        tvCouponDescription.setText(description.toString());
        bindCouponDetails(validItems);
        tvCoupon.setSelected(true);
        updateCouponSelectedState();
        tvCoupon.setVisibility(View.VISIBLE);
    }

    private void bindCouponDetails(List<HnAccreditsModel.ItemBean> items) {
        couponDetailNames.clear();
        couponDetailQuantities.clear();
        couponDetailExpires.clear();
        SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd HH:mm", Locale.CHINA);
        for (HnAccreditsModel.ItemBean item : items) {
            int itemCount = parseCouponCount(item.getNumber());
            String unit = TextUtils.isEmpty(item.getUnit()) ? "张" : item.getUnit();
            couponDetailNames.add(TextUtils.isEmpty(item.getName()) ? "广播券" : item.getName());
            couponDetailQuantities.add(itemCount + unit);
            if (item.getExpire_time() > 0) {
                couponDetailExpires.add(dateFormat.format(
                        new Date(item.getExpire_time() * 1000L)) + "到期");
            } else {
                couponDetailExpires.add("长期有效");
            }
        }
    }

    private int parseCouponCount(String number) {
        if (TextUtils.isEmpty(number)) {
            return 0;
        }
        try {
            return Integer.parseInt(number.trim());
        } catch (NumberFormatException ignored) {
            return 0;
        }
    }

    private void updateCouponSelectedState() {
        if (tvCoupon == null) {
            return;
        }
        boolean selected = tvCoupon.isSelected();
        if (tvCouponState != null) {
            tvCouponState.setText(selected ? "· 本次免费" : "· 使用钻石");
        }
    }

    private void hideBroadCastCoupon() {
        couponDetailNames.clear();
        couponDetailQuantities.clear();
        couponDetailExpires.clear();
        if (tvCoupon != null) {
            tvCoupon.setSelected(false);
            updateCouponSelectedState();
            tvCoupon.setVisibility(View.GONE);
        }
    }

    private void updateAddOrSubtract(int viewId) {
        final int vid = viewId;
        scheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        scheduledExecutor.scheduleWithFixedDelay(new Runnable() {
            @Override
            public void run() {
                Message msg = Message.obtain();
                msg.what = vid;
                myHandler.sendMessage(msg);
            }
        }, 0, 100, TimeUnit.MILLISECONDS);
    }

    private void stopAddOrSubtract() {
        if (scheduledExecutor != null) {
            scheduledExecutor.shutdownNow();
            scheduledExecutor = null;
        }
    }


    private void setCoinText(){
        if (tvCoinNum != null){
            if (mCurrentPrice < 0){
                mCurrentPrice = 0;
            }
            tvCoinNum.setText(mCurrentPrice + "");
        }
    }

    private Dialog initDialog(View view){
        Dialog dialog = new Dialog(mActivity, R.style.PXCenterDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(true);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.CENTER);

        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width =  mActivity.getWindowManager().getDefaultDisplay().getWidth() - HnUtils.dip2px(mActivity,80.0f);
//        params.height = HnUtils.dip2px(mActivity,247.0f);
        alertWindow.setAttributes(params);
        return dialog;
    }

    @Override
    public void dismiss() {
        super.dismiss();
        stopAddOrSubtract();    //手指抬起时停止发送
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "sendAllRoomDialog");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }

    private void initEditListener(EditText mEdContent, TextView mTvNum) {
        if (mEdContent == null || mTvNum == null) return;
        mEdContent.addTextChangedListener(new TextWatcher() {
            private CharSequence temp;
            private int editStart = 0;
            private int editEnd = 0;
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) { temp = s; }
            @Override
            public void afterTextChanged(Editable s) {
                editStart = mEdContent.getSelectionStart();
                editEnd = mEdContent.getSelectionEnd();
                if (mTvNum != null){
                    if (temp.length() <= MAX_COUNT){
                        mTvNum.setText(temp.length() + "/" + MAX_COUNT);
                    }
                }
                if (temp.length() > MAX_COUNT) {
                    try {
                        s.delete(editStart - 1, editEnd);
                        int tempSelection = editStart;
                        mEdContent.setText(s);
                        mEdContent.setSelection(tempSelection);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        });
    }
}
