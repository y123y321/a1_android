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

import com.bumptech.glide.Glide;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.dialog.CommDialog;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.view.text.LinearGradientFontSpan;
import com.reslibrarytwo.model.HnFansGroupInfoModel;
import com.reslibrarytwo.model.HnFansGroupJoinModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.account.activity.HnRechargeCoinActivity;
import com.yuyin.live.biz.HnFansGroupBiz;
import com.hn.library.ext.ExtKt;


/**
 * 用户还没加入粉丝团
 */
public class HnFansGroupUserNotJoinDialog extends AppCompatDialogFragment implements BaseRequestStateListener {

    private static HnFansGroupUserNotJoinDialog sDialog;
    private BaseActivity mActivity;
    private HnFansGroupBiz mFansBiz;

    private HnFansGroupInfoModel.DBean.GroupInfoBean group_info;
    private String fans_group_desc_url;
    private String user_coin;
    private String hostName;
    private boolean meIsHost;

    public static HnFansGroupUserNotJoinDialog newInstance(
            HnFansGroupInfoModel.DBean.GroupInfoBean group_info,
            boolean meIsHost,
            String user_coin,
            String fans_group_desc_url,
            String hostName
    ) {
        Bundle args = new Bundle();
        if (sDialog == null){
            sDialog = new HnFansGroupUserNotJoinDialog();
        }
        args.putParcelable("bean",group_info);
        args.putBoolean("meIsHost",meIsHost);
        args.putString("user_coin",user_coin);
        args.putString("hostName",hostName);
        args.putString("fans_group_desc_url",fans_group_desc_url);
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
        mFansBiz = new HnFansGroupBiz(mActivity);
        mFansBiz.setListener(this);
        if (getArguments() != null){
            group_info = getArguments().getParcelable("bean");
            meIsHost = getArguments().getBoolean("meIsHost");
            user_coin = getArguments().getString("user_coin","0.0");
            hostName = getArguments().getString("hostName","");
            fans_group_desc_url = getArguments().getString("fans_group_desc_url","");
        }
        View view = View.inflate(mActivity, R.layout.dialog_fans_group_user_not_join, null);
        TextView tvFansGiftText = view.findViewById(R.id.tvFansGiftText);
        TextView tvTotalNum = view.findViewById(R.id.tvTotalNum);
        TextView tvJoinFansGroup = view.findViewById(R.id.tvJoinFansGroup);
        ImageView ivRule = view.findViewById(R.id.ivRule);
        if (ivRule != null){
            ExtKt.onClick(ivRule,1000,imageView -> {
                if (!TextUtils.isEmpty(fans_group_desc_url)){
                    HnFansGroupRuleDialog.newInstance(fans_group_desc_url).show(getFragmentManager(),"");
                }
                return null;
            });
        }
        RecyclerView rvFansGift = view.findViewById(R.id.rvFansGift);
        initRvFansGift(rvFansGift);

        SpannableString spannableStringBuilder = new SpannableString("粉丝团专属特权");
        LinearGradientFontSpan span = new LinearGradientFontSpan(0);
        spannableStringBuilder.setSpan(span, 0, spannableStringBuilder.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        tvFansGiftText.setText(spannableStringBuilder);

        if (group_info != null){
            tvJoinFansGroup.setText("加入粉丝团（" + group_info.getJoin_need_coin() + "）");
            if (meIsHost){
                ExtKt.visible(tvJoinFansGroup,false);
            }else {
                ExtKt.visible(tvJoinFansGroup,!"Y".equals(group_info.getMy_exists_flg()));
            }

            tvTotalNum.setText(group_info.getFans_total_number() + "");
            if (!TextUtils.isEmpty(hostName)){
                ((TextView)view.findViewById(R.id.tvFansGroupName)).setText(hostName + "的粉丝团");
            }else {
                ((TextView)view.findViewById(R.id.tvFansGroupName)).setText(group_info.getGroup_name());
            }
            if (mActivity != null){
                FrescoExtKt.setControllerDefUrlNoPlace(view.findViewById(R.id.ivHeader),group_info.getUser_avatar());
            }
        }

        if (tvJoinFansGroup != null){
            ExtKt.onClick(tvJoinFansGroup,1000,textView -> {
                if (mActivity != null
                        && !TextUtils.isEmpty(user_coin)
                        && group_info != null
                        && !TextUtils.isEmpty(group_info.getJoin_need_coin())
                        && mFansBiz != null
                        ){
                    double my_coin = Double.parseDouble(user_coin);
                    double need_coin = Double.parseDouble(group_info.getJoin_need_coin());
                    if (need_coin <= 0.0f){
                        //免费加入
                        mFansBiz.joinFansGroup(group_info.getUser_id());
                    }else {
                        if (my_coin < need_coin){
                            CommDialog.newInstance(mActivity).setClickListen(new CommDialog.TwoSelDialog() {
                                @Override
                                public void leftClick() { }
                                @Override
                                public void rightClick() {
                                    if (mActivity != null){
                                        HnRechargeCoinActivity.luncher(mActivity);
                                        dismissAllowingStateLoss();
                                    }
                                }
                            })
                                    .setContent("加入粉丝团需" + need_coin + "钻石，当前余额不足")
                                    .setCanceledOnOutside(true)
                                    .setRightText("去充值")
                                    .show();
                        }else {
                            mFansBiz.joinFansGroup(group_info.getUser_id());
                        }
                    }
                }
                return null;
            });
        }
        if (tvTotalNum != null){
            ExtKt.onClick(tvTotalNum,1000,textView -> {
                if (group_info != null){
                    HnFansGroupRankDialog
                            .newInstance(group_info.getUser_id(),meIsHost)
                            .show(getFragmentManager(),"");
                }
                return null;
            });
        }

        return initDialog(view);
    }

    private void initRvFansGift(RecyclerView rvFansGift) {
        if (mActivity != null && rvFansGift != null){
            rvFansGift.setLayoutManager(new GridLayoutManager(mActivity,4));
            rvFansGift.setAdapter(new CommRecyclerAdapter() {
                @Override
                protected void onBindView(BaseViewHolder holder, int position) {
                    if (mActivity == null) return;
                    switch (position){
                        case 0:
                            Glide.with(HnUiUtils.getContext())
                                    .load(R.drawable.icon_fans_group_gift_1)
                                    .into((ImageView) holder.getView(R.id.ivGift));
                            ((TextView)holder.getView(R.id.tvGiftName)).setText("粉丝铭牌");

                            break;
                        case 1:
                            FrescoExtKt.setControllerDefRes(holder.getView(R.id.ivGift),R.drawable.icon_fans_group_gift_2);
                            ((TextView)holder.getView(R.id.tvGiftName)).setText("陪伴礼包");

                            break;
                        case 2:
                            FrescoExtKt.setControllerDefRes(holder.getView(R.id.ivGift),R.drawable.icon_fans_group_gift_3);
                            ((TextView)holder.getView(R.id.tvGiftName)).setText("进房特效");

                            break;
                        case 3:
                            FrescoExtKt.setControllerDefRes(holder.getView(R.id.ivGift),R.drawable.icon_fans_group_gift_4);
                            ((TextView)holder.getView(R.id.tvGiftName)).setText("粉团礼物");

                            break;
                    }
                }

                @Override
                protected int getLayoutID(int position) {
                    return R.layout.adapter_fans_group_no_join_gift;
                }

                @Override
                public int getItemCount() {
                    return 4;
                }
            });
        }
    }

    private Dialog initDialog(View view){
        Dialog dialog = new Dialog(mActivity, R.style.PXBottomTraDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(true);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width = (mActivity.getWindowManager().getDefaultDisplay().getWidth());
        params.height = HnUtils.dip2px(mActivity,382.0f);
        alertWindow.setAttributes(params);
        return dialog;
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "noJoinFansGroupDialog");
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
        if (mFansBiz.FansGroupJoin.equals(type)){
            HnFansGroupJoinModel model = (HnFansGroupJoinModel) obj;
            if (model == null || model.getD() == null) {
                return;
            }
            dismissAllowingStateLoss();
            if (onJoinFansGroupListener != null){
                onJoinFansGroupListener.joinSuccess(model.getD());
            }
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mActivity.isFinishing() || mFansBiz == null){
            return;
        }
        if (mFansBiz.FansGroupJoin.equals(type)){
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
            }
        }else{
            if (!TextUtils.isEmpty(msg)){
                HnToastUtils.showBottomToast(msg);
            }
        }
    }

    @Override
    public void onDismiss(@NonNull DialogInterface dialog) {
        super.onDismiss(dialog);
        if (onJoinFansGroupListener != null){
            onJoinFansGroupListener.onDismiss();
        }
    }

    private OnJoinFansGroupListener onJoinFansGroupListener;
    public HnFansGroupUserNotJoinDialog setOnJoinFansGroupListener(OnJoinFansGroupListener onJoinFansGroupListener) {
        this.onJoinFansGroupListener = onJoinFansGroupListener;
        return this;
    }
    public interface OnJoinFansGroupListener{
        void joinSuccess(HnFansGroupJoinModel.DBean d);
        void onDismiss();
    }
}
