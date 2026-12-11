package com.yuyin.live.ui.fansgroup.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.dialog.CommDialog;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.view.text.LinearGradientFontSpan;
import com.reslibrarytwo.model.HnFansGroupInfoModel;
import com.reslibrarytwo.model.HnFansGroupSignModel;
import com.reslibrarytwo.model.HnSignDetailModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.account.activity.HnRechargeCoinActivity;
import com.yuyin.live.biz.HnFansGroupBiz;
import com.hn.library.ext.ExtKt;
import com.yuyin.live.ui.fansgroup.adapter.HnFansGroupSignAdapter;

/**
 * 粉丝团签到
 */
public class HnFansGroupSignDialog extends AppCompatDialogFragment implements BaseRequestStateListener {

    private static HnFansGroupSignDialog sDialog;
    private BaseActivity mActivity;
    private HnFansGroupBiz mFansBiz;

    private TextView tvTotalNum;
    private TextView tvFansGroupName;
    private TextView tvFansGiftText;
    private FrescoImageView ivHeader;
    private ImageView ivRule;
    private HnFansGroupSignAdapter mAdapter;
    private RecyclerView rvFansSign;
    private TextView tvFansGroupSign;

    private String userId;
    private String desUrl;
    private String hostName;
    private boolean meIsHost;

    private int sign_flg = -1;
    private HnFansGroupInfoModel.DBean.SignInInfoBean sign_info;
    private String user_coin;

    private boolean enter_flg = false;

    public static HnFansGroupSignDialog newInstance(
            String userId,String desUrl,String hostName,boolean meIsHost
    ) {
        Bundle args = new Bundle();
        sDialog = new HnFansGroupSignDialog();
        args.putString("userId",userId);
        args.putString("desUrl",desUrl);
        args.putString("hostName",hostName);
        args.putBoolean("meIsHost",meIsHost);
        sDialog.setArguments(args);
        return sDialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
        //在配置变化的时候将这个fragment保存下来
//        setRetainInstance(true);
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        mFansBiz = new HnFansGroupBiz(mActivity);
        mFansBiz.setListener(this);
        if (getArguments() == null){
            userId = "-1";
            desUrl = "";
            hostName = "";
            meIsHost = false;
        }else {
            userId = getArguments().getString("userId");
            desUrl = getArguments().getString("desUrl");
            hostName = getArguments().getString("hostName");
            meIsHost = getArguments().getBoolean("meIsHost",false);
        }

        View view = View.inflate(mActivity, R.layout.dialog_fans_group_sign, null);
        initView(view);
        initSignRv();
        SpannableString spannableStringBuilder = new SpannableString("粉丝团专属特权");
        LinearGradientFontSpan span = new LinearGradientFontSpan(0);
        spannableStringBuilder.setSpan(span, 0, spannableStringBuilder.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        tvFansGiftText.setText(spannableStringBuilder);

        if (tvTotalNum != null){
            ExtKt.onClick(tvTotalNum,1000,textView -> {
                HnFansGroupRankDialog
                        .newInstance(userId,meIsHost)
                        .show(getFragmentManager(),"");
                return null;
            });
        }
        if (ivRule != null){
            ExtKt.onClick(ivRule,1000,imageView -> {
                if (!TextUtils.isEmpty(desUrl)){
                    HnFansGroupRuleDialog.newInstance(desUrl).show(getFragmentManager(),"");
                }
                return null;
            });
        }

        enter_flg = true;
        getData(userId);

        if (tvFansGroupSign != null){
            ExtKt.onClick(tvFansGroupSign,1000, textView -> {
                if (mActivity == null || sign_info == null || mFansBiz == null) return null;
                mActivity.showDoing("",null);
                if (!TextUtils.isEmpty(user_coin)
                        && !TextUtils.isEmpty(sign_info.getSign_in_coin())
                        && mFansBiz != null
                        && sign_info != null){
                    double my_coin = Double.parseDouble(user_coin);
                    double need_coin = Double.parseDouble(sign_info.getSign_in_coin());
                    if (need_coin <= 0.0f){
                        if (1 == sign_flg){
                            mFansBiz.signFansGroup(userId,false);
                        }else if (2 == sign_flg){
                            mFansBiz.signFansGroup(userId,true);
                        }
                    }else {
                        if (my_coin < need_coin){
                            mActivity.done();
                            CommDialog.newInstance(mActivity).setClickListen(new CommDialog.TwoSelDialog() {
                                @Override
                                public void leftClick() { }
                                @Override
                                public void rightClick() {
                                    if (mActivity != null){
                                        HnRechargeCoinActivity.luncher(mActivity);
                                    }
                                }
                            })
                                    .setContent((sign_flg == 1 ? "补签" : "签到") + "需要" + need_coin + "钻石，当前余额不足")
                                    .setCanceledOnOutside(true)
                                    .setRightText("去充值")
                                    .show();
                        }else {
                            if (1 == sign_flg){
                                mFansBiz.signFansGroup(userId,false);
                            }else if (2 == sign_flg){
                                mFansBiz.signFansGroup(userId,true);
                            }
                        }
                    }
                }

                return null;
            });
        }
        return initDialog(view);
    }

    private void getData(String userId){
        if (mActivity != null){
            mActivity.showDoing("",null);
        }
        if (mFansBiz != null){
            mFansBiz.getFansGroupInfo(userId,1,true);
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        if (enter_flg){
            enter_flg = false;
        }else {
            if (!TextUtils.isEmpty(userId)){
                getData(userId);
            }
        }
    }

    private void initSignRv(){
        mAdapter = new HnFansGroupSignAdapter();
        rvFansSign.setAdapter(mAdapter);
        GridLayoutManager layoutManager = new GridLayoutManager(mActivity, 4);
        layoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() {
            @Override
            public int getSpanSize(int position) {
                if (position >= mAdapter.getData().size()) {
                    return 1;
                } else if (HnSignDetailModel.SIGN_DAYEND == mAdapter.getData().get(position).getItemType()) {
                    return 2;
                } else {
                    return 1;//独占一行
                }
            }
        });
        rvFansSign.setLayoutManager(layoutManager);
    }

    private void updateSignRvData(HnFansGroupInfoModel.DBean.SignInInfoBean sign_in_info) {
        if (rvFansSign != null && mActivity != null && sign_in_info != null){
            for (int i = 0;i < sign_in_info.getList().size();i++){
                if (i == sign_in_info.getList().size() - 1){
                    sign_in_info.getList().get(i).setType_of_item(HnFansGroupInfoModel.DBean.SignInInfoBean.ListBean.SIGN_DAYEND);
                }else {
                    sign_in_info.getList().get(i).setType_of_item(HnFansGroupInfoModel.DBean.SignInInfoBean.ListBean.SIGN_DAYNOMAL);
                }
            }
            mAdapter.setToday(Integer.parseInt(sign_in_info.getToday_index()));
            mAdapter.setList(sign_in_info.getList());
        }
    }

    private void initView(View view) {
        tvTotalNum = view.findViewById(R.id.tvTotalNum);
        tvFansGroupName = view.findViewById(R.id.tvFansGroupName);
        tvFansGiftText = view.findViewById(R.id.tvFansGiftText);
        tvFansGroupSign = view.findViewById(R.id.tvFansGroupSign);
        rvFansSign = view.findViewById(R.id.rvFansSign);
        ivHeader = view.findViewById(R.id.ivHeader);
        ivRule = view.findViewById(R.id.ivRule);
    }

    private Dialog initDialog(View view){
        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(true);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width = (mActivity.getWindowManager().getDefaultDisplay().getWidth());
        params.height = HnUtils.dip2px(mActivity,490.0f);
        alertWindow.setAttributes(params);
        return dialog;
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "signFansGroupDialog");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }
    }


    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mActivity.isFinishing() || mFansBiz == null){
            return;
        }
        mActivity.done();
        if (mFansBiz.FansGroupInfo.equals(type)){
            HnFansGroupInfoModel model = (HnFansGroupInfoModel) obj;
            if (model == null || model.getD() == null){
                HnToastUtils.showBottomToast("程序出错啦，请稍后再试~");
                dismissAllowingStateLoss();
                return;
            }
            if (model.getD().getGroup_info() != null){
                if (tvTotalNum != null){
                    tvTotalNum.setText(model.getD().getGroup_info().getFans_total_number() + "");
                }
                if (tvFansGroupName != null){
                    if (!TextUtils.isEmpty(hostName)){
                        tvFansGroupName.setText(hostName + "的粉丝团");
                    }else {
                        tvFansGroupName.setText(model.getD().getGroup_info().getGroup_name());
                    }
                }
                if (mActivity != null && ivHeader != null){
                    FrescoExtKt.setControllerDefUrlNoPlace(ivHeader,model.getD().getGroup_info().getUser_avatar());
                }
                this.sign_info = model.getD().getSign_in_info();
            }

            if (model.getD().getSign_in_info() != null){
                updateSignRvData(model.getD().getSign_in_info());
                if (tvFansGroupSign != null){
                    int sign_flg = 0;
                    if ("Y".equals(model.getD().getSign_in_info().getToday_sign_flg())){
                        //是否有补签的
                        if (checkHasRepairSign()){
                            sign_flg = 1;
                            tvFansGroupSign.setEnabled(true);
                            tvFansGroupSign.setText("补签（" + model.getD().getSign_in_info().getSign_in_coin() + "）");
                        }else {
                            tvFansGroupSign.setEnabled(false);
                            tvFansGroupSign.setText("已签到");
                        }
                    }else {
                        sign_flg = 2;
                        tvFansGroupSign.setEnabled(true);
                        tvFansGroupSign.setText("签到");//（" + model.getD().getSign_in_info().getSign_in_coin() + "）
                    }
                    this.sign_flg = sign_flg;
                    this.user_coin = model.getD().getUser_coin();
                }
            }
        }else if (mFansBiz.FansGroupSign.equals(type)){
            HnFansGroupSignModel model = (HnFansGroupSignModel) obj;
            if (model == null || model.getD() == null){
                return;
            }
            if (tvFansGroupSign != null){
                tvFansGroupSign.setEnabled(false);
            }
            //弹出签到弹窗，改变按钮状态
            getData(userId);
            showSignSuccessDialog(model.getD());
        }
    }


    /**
     * 检查是否有补签的
     * @return true：有补签  false：没有补签
     */
    private boolean checkHasRepairSign(){
        boolean res = false;
        if (mAdapter != null){
            for (int i = 0;i < mAdapter.getData().size();i++){
                HnFansGroupInfoModel.DBean.SignInInfoBean.ListBean listBean = mAdapter.getData().get(i);
                if (i+1 < mAdapter.getToday()){
                    if (!"Y".equals(listBean.getSign_in_flg())){
                        res = true;
                        break;
                    }
                }else {
                    break;
                }
            }
        }
        return res;
    }

    private void showSignSuccessDialog(HnFansGroupSignModel.DBean d) {
        if (d != null && tvFansGroupSign != null){
            HnFansGroupSignSuccessDialog dialog = HnFansGroupSignSuccessDialog
                    .newInstance(d.getGift_logo(),d.getGift_name(),d.getGift_number()+"");
            dialog.show(getFragmentManager(),"");
            tvFansGroupSign.postDelayed(new Runnable() {
                @Override
                public void run() {
                    dialog.dismissAllowingStateLoss();
                }
            },2000);
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mActivity.isFinishing() || mFansBiz == null){
            return;
        }
        mActivity.done();
        if (mFansBiz.FansGroupSign.equals(type)){
            if (code == 10027){
                CommDialog.newInstance(mActivity).setClickListen(new CommDialog.TwoSelDialog() {
                    @Override
                    public void leftClick() { }
                    @Override
                    public void rightClick() {
                        if (mActivity != null){
                            HnRechargeCoinActivity.luncher(mActivity);
                        }
                    }
                })
                        .setContent(msg)
                        .setCanceledOnOutside(true)
                        .setRightText("去充值")
                        .show();
            }else {
                if (!TextUtils.isEmpty(msg)){
                    HnToastUtils.showBottomToast(msg);
                }
            }
        }else {
            if (!TextUtils.isEmpty(msg)){
                HnToastUtils.showBottomToast(msg);
            }
        }
    }

    @Override
    public void onDismiss(@NonNull DialogInterface dialog) {
        super.onDismiss(dialog);
        if (listener != null){
            listener.dismiss();
        }
    }

    private OnDismissEvent listener;
    public HnFansGroupSignDialog setListener(OnDismissEvent listener) {
        this.listener = listener;
        return this;
    }
    public interface OnDismissEvent{
        void dismiss();
    }
}
