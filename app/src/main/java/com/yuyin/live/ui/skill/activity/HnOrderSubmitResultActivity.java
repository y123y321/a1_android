package com.yuyin.live.ui.skill.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.config.HnConstants;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUserControl;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.view.edit.HnSkinTextView;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnOrderDetailModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.skill.dialog.HnSkillSelectOrderNumDialog;
import com.hn.library.config.HnSkillConstans;

import org.greenrobot.eventbus.EventBus;

import butterknife.BindView;
import butterknife.OnClick;

public class HnOrderSubmitResultActivity extends BaseActivity {

    @BindView(R.id.mIvImg)
    FrescoImageView mIvImg;
    @BindView(R.id.mTvSkillPrice)
    TextView mTvSkillPrice;
    @BindView(R.id.mTvCoinName)
    TextView mTvCoinName;
    @BindView(R.id.mTvName)
    HnSkinTextView mTvName;
    @BindView(R.id.mTvId)
    TextView mTvId;
    @BindView(R.id.mTvSkillName)
    TextView mTvSkillName;
    @BindView(R.id.mTvAllOrderNum)
    TextView mTvAllOrderNum;
    @BindView(R.id.mTvFinishOrderNum)
    TextView mTvFinishOrderNum;
    @BindView(R.id.mTvUnFinishOrderNum)
    TextView mTvUnFinishOrderNum;
    @BindView(R.id.mTvAllPrice)
    TextView mTvAllPrice;
    @BindView(R.id.mTvBottomCoinName)
    TextView mTvBottomCoinName;

    private HnOrderDetailModel.DBean mBean;
    private String mOrderId;
    private int mAllNum = 1, mFinishNum = 1;

    public static void luncher(Activity activity, String orderId, HnOrderDetailModel.DBean bean) {
        luncher(activity, orderId, bean, -1);
    }

    public static void luncher(Activity activity, String orderId, HnOrderDetailModel.DBean bean, int pos) {
        if (bean == null) return;
        activity.startActivity(new Intent(activity, HnOrderSubmitResultActivity.class)
                .putExtra("orderId", orderId)
                .putExtra("bean", bean)
                .putExtra("pos", pos));
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_order_submit_result;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        mBean = getIntent().getParcelableExtra("bean");
        mOrderId = getIntent().getStringExtra("orderId");
        setShowBack(true);
        setTitle(R.string.submit_result);
        setColorStatue(R.color.main_color, true);
        setToolbarColor(R.color.main_color);
        setContentLayoutColor(R.color.main_color);
        FrescoExtKt.setControllerDefUrl(mIvImg, HnUserControl.getInstance().getUserAvatar());
        mTvName.setText(HnUserControl.getInstance().getUserName());
        if (HnConstants.BOY.equals(HnUserControl.getInstance().getUserGender())) {
            mTvName.setRightDrawable(R.drawable.icon_boy_single);
        } else {
            mTvName.setRightDrawable(R.drawable.icon_gril_single);
        }
        mTvId.setText("ID：" + HnUserControl.getInstance().getUserNumber());
        if (mBean == null){
            HnToastUtils.showCenterToast("系统开小差了，请稍后重试~");
            finish();
            return;
        }
        mTvSkillPrice.setText(mBean.getOrder_coin());
        mTvCoinName.setText(HnAppConfigUtil.getDiamondName());
        mTvBottomCoinName.setText(HnAppConfigUtil.getDiamondName());
        mTvSkillName.setText(mBean.getSkill_name());
        mTvAllOrderNum.setText(mBean.getOrder_count());

        mFinishNum = mAllNum = Integer.parseInt(mBean.getOrder_count());
        setOrderNumAndPrice();
    }

    @Override
    public void getInitData() {

    }


    private void setOrderNumAndPrice() {
        mTvFinishOrderNum.setText(mFinishNum + "");
        mTvUnFinishOrderNum.setText((mAllNum - mFinishNum) + "（" + mBean.getSkill_single_unit() + "）");
        mTvAllPrice.setText((mFinishNum * Integer.parseInt(mBean.getOrder_single_coin())) + "");
    }

    @OnClick({R.id.mTvFinishOrderNum, R.id.mTvSure})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvFinishOrderNum:
                HnSkillSelectOrderNumDialog.newInstance(mAllNum, mFinishNum).setOnItemClickListener(new HnSkillSelectOrderNumDialog.OnItemClickListener() {
                    @Override
                    public void sureClick(int num) {
                        mFinishNum = num;
                        setOrderNumAndPrice();
                    }
                }).show(getSupportFragmentManager(), "orderSelectNum");
                break;
            case R.id.mTvSure:
                OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_ORDER_ACCOUNTING))
                        .params("order_id", mOrderId)
                        .params("finish_count", mFinishNum + "")
                        .isMultipart(true)
                        .execute(new JsonCallback<BaseResponseModel>() {
                            @Override
                            public void onRequestSuccess(BaseResponseModel model, String response) {
                                if (isFinishing()) return;
                                EventBus.getDefault().post(new EventBusBean(getIntent().getIntExtra("pos",-1), HnSkillConstans.EventBus_SubmitResult, mOrderId));
                                HnToastUtils.showToastShort("提交成功，等待老板确认");
                                finish();
                            }

                            @Override
                            public void onRequestFailure(int errCode, String msg) {
                                if (isFinishing()) return;
                                HnToastUtils.showToastShort(msg);
                            }
                        });
                break;
        }
    }
}
