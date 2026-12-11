package com.yuyin.live.ui.gift.dialog;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.utils.HnDimenUtil;
import com.yuyin.live.R;
import com.yuyin.live.ui.gift.HnSendGiftModel;
import com.yuyin.live.ui.web.HnWebActivity;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;


/**
 * 类描述：充值选择
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnGiftActivityDialog extends AppCompatDialogFragment {

    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mIvItemImg)
    FrescoImageView mIvItemImg;
    @BindView(R.id.mTvItemName)
    TextView mTvItemName;
    @BindView(R.id.mIvAnim)
    ImageView mIvAnim;
    @BindView(R.id.mLlItem)
    RelativeLayout mLlItem;

    @BindView(R.id.mIvHave)
    FrescoImageView mIvHave;
    @BindView(R.id.mIvTitle)
    FrescoImageView mIvTitle;
    private BaseActivity mActivity;
    private static HnGiftActivityDialog dialog;
    Unbinder mUnbinder;
    private List<HnSendGiftModel.DBean.RewardListBean> mData = new ArrayList<>();
    private CommRecyclerAdapter mAdapter;
    private String mToUrl;
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (mUnbinder != null) mUnbinder.unbind();
    }

    public static HnGiftActivityDialog newInstance(ArrayList<HnSendGiftModel.DBean.RewardListBean> bean,String titleUrl,String  btnUrl,String toUrl) {
        dialog = new HnGiftActivityDialog();
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("bean", bean);
        bundle.putString("titleUrl",titleUrl);
        bundle.putString("btnUrl",btnUrl);
        bundle.putString("toUrl",toUrl);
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
        View view = View.inflate(mActivity, R.layout.dialog_gift_activity, null);
        mUnbinder = ButterKnife.bind(this, view);
        if (getArguments().getParcelableArrayList("bean")!=null) {
            mData.clear();
            mData.addAll(getArguments().getParcelableArrayList("bean"));
        }
        String btnUrl=getArguments().getString("btnUrl");
        String titleUrl=getArguments().getString("titleUrl");
         mToUrl=getArguments().getString("toUrl");
        if(TextUtils.isEmpty(btnUrl)){
            FrescoExtKt.setControllerDefRes(mIvHave,R.drawable.icon_gift_activity_dialog_have);
        }else {
            FrescoExtKt.setControllerDefUrl(mIvHave,btnUrl);
        }
        if(TextUtils.isEmpty(titleUrl)){
            FrescoExtKt.setControllerDefRes(mIvTitle,R.drawable.icon_gift_activity_dialog_top);
        }else {
            FrescoExtKt.setControllerDefUrl(mIvTitle,titleUrl);
        }
        if(mData.size()==1){
            mLlItem.setVisibility(View.VISIBLE);
            mRecycler.setVisibility(View.GONE);
            FrescoExtKt.setControllerOriginal(mIvItemImg,mData.get(0).getIcon());
            mTvItemName.setText(mData.get(0).getName()+"X"+mData.get(0).getNumber());

            RotateAnimation anim = new RotateAnimation(0f, 360f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.5f);
            anim.setFillAfter(true); // 设置保持动画最后的状态
            anim.setDuration(2000); // 设置动画时间
            anim.setRepeatCount(-1);
            anim.setInterpolator(new LinearInterpolator()); // 设置插入器
             mIvAnim.startAnimation(anim);
        }else {
            mLlItem.setVisibility(View.GONE);
            mRecycler.setVisibility(View.VISIBLE);
            initAdapter();
        }

        Dialog dialog = new Dialog(mActivity, R.style.PXCenterDialog);
        dialog.setContentView(view);
        Window window = dialog.getWindow();
        window.setGravity(Gravity.CENTER);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (int) ((mActivity.getWindowManager().getDefaultDisplay().getWidth())*0.9);
        params.height =  HnDimenUtil.dp2px(getActivity(),380);
        window.setAttributes(params);
        return dialog;
    }

    private void initAdapter() {
        mAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if(position>=mData.size())return;
                FrescoExtKt.setControllerOriginal(holder.getView(R.id.mIvItemImg),mData.get(position).getIcon());
                holder.setTextViewText(R.id.mTvItemName,mData.get(position).getName()+"X"+mData.get(position).getNumber());

                RotateAnimation anim = new RotateAnimation(0f, 360f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.5f);
                anim.setFillAfter(true); // 设置保持动画最后的状态
                anim.setDuration(2000); // 设置动画时间
                anim.setRepeatCount(-1);
                anim.setInterpolator(new LinearInterpolator()); // 设置插入器
                holder.getView(R.id.mIvAnim).startAnimation(anim);
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_gift_activity_dialog;
            }

            @Override
            public int getItemCount() {
                return mData.size();
            }
        };
        mRecycler.setLayoutManager(new GridLayoutManager(mActivity, 2));
        mRecycler.setHasFixedSize(true);
        mRecycler.setAdapter(mAdapter);
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "giftActivity");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }


    @OnClick(R.id.mIvHave)
    public void onViewClicked() {
        if(!TextUtils.isEmpty(mToUrl)){
            HnWebActivity.luncher(getActivity(),"活动",mToUrl,HnWebActivity.Activity);
        }
        dismissAllowingStateLoss();
    }
}
