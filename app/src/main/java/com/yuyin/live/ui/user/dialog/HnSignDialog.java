package com.yuyin.live.ui.user.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnConstants;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.utils.HnDateUtils;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.HnSignAddModel;
import com.reslibrarytwo.model.HnSignDetailModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;
import com.yuyin.live.ui.user.adapter.HnSignDayAdapter;
import com.yuyin.live.biz.HnSignBiz;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;


/**
 */

public class HnSignDialog extends DialogFragment implements BaseRequestStateListener {


    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mTvSign)
    ImageView mTvSign;
    private BaseActivity mActivity;
    private List<HnSignDetailModel.DBean.SigninConfigBean> mData = new ArrayList<>();
    private HnSignDayAdapter mAdapter;
    private HnSignBiz mSignBiz;
    private HnSignDetailModel.DBean mDbean;


    public static HnSignDialog newInstance(HnSignDetailModel.DBean bean) {
        HnSignDialog fragment = new HnSignDialog();
        Bundle bundle = new Bundle();
        bundle.putSerializable("bean", bean);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();


    }

    private Unbinder mUnbinder;

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (mUnbinder != null) mUnbinder.unbind();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        mSignBiz = new HnSignBiz(mActivity);
        mSignBiz.setListener(this);
        mDbean = (HnSignDetailModel.DBean) getArguments().getSerializable("bean");

        View rootView = View.inflate(mActivity, R.layout.dialog_sign, null);
        mUnbinder = ButterKnife.bind(this, rootView);

        initAdapter();
        if (mDbean == null) {
            mSignBiz.getSignDetail();
        } else {
            setMessage();
        }
        Dialog dialog = new Dialog(mActivity, R.style.PXRightDialog);
        dialog.setContentView(rootView);
        dialog.setCanceledOnTouchOutside(false);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.CENTER);
        WindowManager.LayoutParams params = alertWindow.getAttributes();

        params.width = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth() * 0.75);
//        params.width = HnDimenUtil.dp2px(mActivity, 280);
//        params.height = (mActivity.getWindowManager().getDefaultDisplay().getHeight());
        alertWindow.setAttributes(params);

        return dialog;
    }


    private void initAdapter() {
        mAdapter = new HnSignDayAdapter(mData);
        mRecycler.setAdapter(mAdapter);
        GridLayoutManager layoutManager = new GridLayoutManager(mActivity, 4);
        layoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() {
            @Override
            public int getSpanSize(int position) {
                if (position >= mData.size()) {
                    return 1;
                } else if (HnSignDetailModel.SIGN_DAYEND == mData.get(position).getItemType()) {
                    return 2;
                } else {
                    return 1;//独占一行
                }
            }
        });
        mRecycler.setLayoutManager(layoutManager);
        mRecycler.setHasFixedSize(true);
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "signDialog");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }


    @OnClick({R.id.mTvSign, R.id.mIvClose})
    public void onViewClicked(View v) {

        switch (v.getId()) {
            case R.id.mIvClose:
                dialogDismiss();
                break;
            case R.id.mTvSign:
                if (mDbean == null) return;
                if (!"Y".equals(mDbean.getToday_is_signin())) {
                    mSignBiz.addSign();
                }
                break;
        }

    }

    /**
     * dialog消失
     */
    private void dialogDismiss() {
        if (getDialog().isShowing()) {
            dismissAllowingStateLoss();
        }
    }


    private void setMessage() {
        setSignState();
        if (mDbean.getSignin_config() != null) {
            mData.addAll(mDbean.getSignin_config());
            if (mAdapter != null) {
                mAdapter.setTodaySign(mDbean.getToday_is_signin(), mDbean.getUser_signin_serial_total());
                mAdapter.notifyDataSetChanged();
            }
        }
    }

    private void setSignState() {
        if (mTvSign == null) return;
        if (!"Y".equals(mDbean.getToday_is_signin())) {
//            mTvSign.setText(R.string.sign);
//            mTvSign.setBackgroundResource(R.drawable.shape_gradient_main_max);
//            mTvSign.setAlpha(1);
        } else {
//            mTvSign.setText(R.string.signed);
//            mTvSign.setEnabled(false);
//            mTvSign.setBackgroundResource(R.drawable.shape_gradient_main_max);
//            mTvSign.setAlpha(0.5f);
        }
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mSignBiz == null) return;
        if (mSignBiz.SignDetail.equals(type)) {
            HnSignDetailModel model = (HnSignDetailModel) obj;
            if (model.getD() != null) {
                mDbean = model.getD();
                setMessage();
            }
        } else if (mSignBiz.SignAdd.equals(type)) {
            HnSignAddModel model = (HnSignAddModel) obj;
            mDbean.setToday_is_signin("Y");
            mDbean.setUser_signin_serial_total(mDbean.getUser_signin_serial_total() + 1);
            if (mAdapter != null) {
                mAdapter.setTodaySign(mDbean.getToday_is_signin(), mDbean.getUser_signin_serial_total());
                mAdapter.notifyDataSetChanged();
            }
            setSignState();
            if (model.getD() != null) {
                if ("Y".equals(model.getD().getSpecial_goods_flg())) {
                    HnSignBoxOpenDialog.getInstance(model.getD()).setOnDismissDialogListener(new HnSignBoxOpenDialog.OnDismissDialogListener() {
                        @Override
                        public void onDismiss() {
                            dismissAllowingStateLoss();
                        }
                    }).show(mActivity.getSupportFragmentManager(), "boxOpen");
                } else {
                    HnToastUtils.showToastShort(HnUiUtils.getString(R.string.sign_success));
                    dismissAllowingStateLoss();
                }
            } else {
                HnToastUtils.showToastShort(HnUiUtils.getString(R.string.sign_success));
                dismissAllowingStateLoss();
            }
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mSignBiz == null) return;

        if (HnServiceErrorUtil.NOT_BIND_PHONE == code) {
            HnBindPhoneHintActivity.luncher(mActivity, HnUiUtils.getString(R.string.sign_need_bind_phone));
        } else {
            HnToastUtils.showToastShort(msg);
        }
    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        super.onDismiss(dialog);
        mSignBiz = null;
    }

    public static void getSignDetail(BaseActivity activity) {
        if (!TextUtils.isEmpty(HnPrefUtils.getString(HnConstants.Setting.SIGN_DIALOG, ""))
                && HnDateUtils.dateFormat(System.currentTimeMillis() / 1000 + "").equals(HnPrefUtils.getString(HnConstants.Setting.SIGN_DIALOG, ""))) {
            return;
        }
        OkGo.<HnSignDetailModel>post(NetConstant.setHttpUrl(HnUrl.USER_TASK_SIGNINDETAIL))
                .execute(new JsonCallback<HnSignDetailModel>() {
                    @Override
                    public void onRequestSuccess(HnSignDetailModel model, String response) {
                        if (activity == null || activity.isFinishing()) return;
                        if (model.getD() != null && "N".equals(model.getD().getToday_is_signin())) {
                            HnPrefUtils.setString(HnConstants.Setting.SIGN_DIALOG, HnDateUtils.dateFormat(System.currentTimeMillis() / 1000 + ""));
                            HnSignDialog.newInstance(model.getD()).show(activity.getSupportFragmentManager(), "signDetail");
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {

                    }
                });
    }
}
