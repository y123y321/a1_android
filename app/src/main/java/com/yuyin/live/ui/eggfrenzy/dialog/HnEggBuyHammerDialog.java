package com.yuyin.live.ui.eggfrenzy.dialog;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatDialogFragment;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.view.loading.ZLoadingView;
import com.reslibrarytwo.model.HnUserEggInfoModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.account.activity.HnRechargeCoinActivity;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;
import com.yuyin.live.biz.HnEggBiz;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;


/**
 * 类描述：金蛋
 * Version:  1.0.0
 */
public class HnEggBuyHammerDialog extends AppCompatDialogFragment implements BaseRequestStateListener {
    private final int MAX_NUM = 9999;
    private final int INTERVAL_NUM = 10;

    private static HnEggBuyHammerDialog sDialog;
    @BindView(R.id.mTvMinus)
    FrescoImageView mTvMinus;
    @BindView(R.id.mEtNum)
    EditText mEtNum;
    @BindView(R.id.mTvAdd)
    FrescoImageView mTvAdd;
    @BindView(R.id.mTvNeedCoin)
    TextView mTvNeedCoin;
    @BindView(R.id.mTvBuyHammer)
    TextView mTvBuyHammer;
    @BindView(R.id.mZLoadingView)
    ZLoadingView mZLoadingView;
    @BindView(R.id.tvCoin)
    TextView tvCoin;


    private BaseActivity mActivity;

    private String mRoomId;
    private int mPrice = 100, mBuyNum = 10;
    private HnEggBiz mEggBiz;

    private Unbinder mUnbinder;
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if(mUnbinder!=null)mUnbinder.unbind();
    }
    public static HnEggBuyHammerDialog newInstance(String roomId, int price) {

        Bundle args = new Bundle();
        if (sDialog == null)
            sDialog = new HnEggBuyHammerDialog();
        args.putString("roomId", roomId);
        args.putInt("price", price);
        sDialog.setArguments(args);
        return sDialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }

    @Override
    public void onResume() {
        super.onResume();
        if (tvCoin != null){
            tvCoin.setText(HnAppConfigUtil.getCoinName() + "余额：" + HnUserControl.getInstance().getUserCoin());
        }
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        mRoomId = getArguments().getString("roomId");
        mPrice = getArguments().getInt("price");

        mEggBiz = new HnEggBiz(mActivity);
        mEggBiz.setListener(this);

        View view = View.inflate(mActivity, R.layout.dialog_egg_buy_hammer, null);
        mUnbinder=  ButterKnife.bind(this, view);
        tvCoin.setText(HnAppConfigUtil.getCoinName() + "余额：" + HnUserControl.getInstance().getUserCoin());

        setNeedHammerCoin(true);

        setListener();

        Dialog dialog = new Dialog(mActivity, R.style.PXCenterDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(true);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.CENTER);

        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth()) - HnUtils.dip2px(mActivity,80);
//        params.height = (int) (mActivity.getWindowManager().getDefaultDisplay().getHeight() * 0.58);
        alertWindow.setAttributes(params);

        return dialog;
    }

    private void setNeedHammerCoin(boolean updateInput) {
        if (mEtNum != null && updateInput) mEtNum.setText(mBuyNum + "");
        if (mTvNeedCoin != null)
            mTvNeedCoin.setText(HnUtils.mulInt(Double.valueOf(mPrice), Double.valueOf(mBuyNum)) + "");
    }

    private void setListener() {
        mEtNum.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int start, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {

                if (TextUtils.isEmpty(editable.toString())) {
                    mBuyNum = 0;
                    setNeedHammerCoin(false);
                    HnToastUtils.showBottomToast(HnUiUtils.getString(R.string.please_input_sure_hammer_num));
//                    if (mTvBuyHammer != null)
//                        mTvBuyHammer.setBackgroundResource(R.drawable.shape_ddd_30);
                } else {
                    try {
//                        if (mTvBuyHammer != null)
//                            mTvBuyHammer.setBackgroundResource(R.drawable.shape_main_max);
                        mBuyNum = Integer.parseInt(editable.toString());
                        setNeedHammerCoin(false);
                    } catch (Exception e) {
                    }
                }
            }
        });
    }

    /**
     * dialog消失
     */
    private void dialogDismiss() {
        if (sDialog != null) {
            sDialog.dismissAllowingStateLoss();
            sDialog = null;
        }
    }

    @Override
    public void dismiss() {
        super.dismiss();
        sDialog = null;
    }


    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "eggFrenzy");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }


    @Override
    public void requesting() {
        if (mZLoadingView != null) mZLoadingView.setVisibility(View.VISIBLE);
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (getActivity() == null || mEggBiz == null) return;
        if (mEggBiz.UserEggBuyHammer.equals(type)) {
            if (mZLoadingView != null) mZLoadingView.setVisibility(View.GONE);
            HnUserEggInfoModel model = (HnUserEggInfoModel) obj;
            if (model.getD() != null) {
                if (mListener != null) mListener.buySuccess(model.getD().getHammer_number());
            } else {
                if (mListener != null) mListener.buySuccess(mBuyNum);
            }
            HnToastUtils.showBottomToast(HnUiUtils.getString(R.string.buy_success));
            dialogDismiss();
        }
    }


    @Override
    public void requestFail(String type, int code, String msg) {
        if (getActivity() == null || mEggBiz == null) return;
        if (mZLoadingView != null) mZLoadingView.setVisibility(View.GONE);
        if (HnServiceErrorUtil.USER_COIN_NOT_ENOUGH == code) {
            CommDialog
                    .newInstance(mActivity)
                    .setTitleHint("余额不足")
                    .setContent(HnServiceErrorUtil.getUserCoinNotEnoughDialogContent(
                            code, msg, "当前钻石不足，是否充值？"))
                    .setLeftText("取消")
                    .setRightText("充值")
                    .setClickTwoListener(new CommDialog.TwoSelDialog() {
                        @Override
                        public void leftClick() { }
                        @Override
                        public void rightClick() {
                            if (mActivity != null && !mActivity.isFinishing()){
                                mActivity.openActivity(HnRechargeCoinActivity.class);
                            }
                        }
                    })
                    .show();
        }else {
            HnToastUtils.showBottomToast(msg);
        }

    }


    @OnClick({R.id.mIvClose, R.id.mTvMinus, R.id.mTvAdd, R.id.mTvBuyHammer,R.id.tvRecharge})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.tvRecharge:
                if (mActivity != null){
                    HnRechargeCoinActivity.luncher(mActivity);
                }
                break;
            case R.id.mIvClose:
                dialogDismiss();
                break;
            case R.id.mTvMinus:
                mBuyNum = mBuyNum - INTERVAL_NUM;
                if (mBuyNum <= 10) mBuyNum = 10;
                setNeedHammerCoin(true);
                break;
            case R.id.mTvAdd:
                mBuyNum = mBuyNum + INTERVAL_NUM;
                if (mBuyNum >= MAX_NUM) mBuyNum = MAX_NUM;
                setNeedHammerCoin(true);
                break;
            case R.id.mTvBuyHammer:
                if(HnUserControl.getInstance().isTouristUser()){
                    HnBindPhoneHintActivity.luncher(getActivity());
                    return;
                }

                if (mBuyNum <= 0) {
                    HnToastUtils.showBottomToast(HnUiUtils.getString(R.string.please_input_sure_hammer_num));
                    return;
                }
                mEggBiz.buyEggHammer(mRoomId, mBuyNum);
                break;
        }
    }

    private OnBuySuccessListener mListener;

    public interface OnBuySuccessListener {
        void buySuccess(int num);
    }


    public HnEggBuyHammerDialog setOnBuySuccessListener(OnBuySuccessListener listener) {
        this.mListener = listener;
        return this;
    }
}
