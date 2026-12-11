package com.yuyin.live.ui.skill.activity;

import com.hn.library.utils.HnColorfulNicknameUtil;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import com.coorchice.library.SuperTextView;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnConstants;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.CommDialog;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.utils.DataTimeUtils;
import com.hn.library.utils.HnDateUtils;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.view.edit.HnSkinTextView;
import com.rance.chatui.util.ChatUiUtils;
import com.reslibrarytwo.bean.HnChatFriendMsgBean;
import com.reslibrarytwo.model.HnOrderPrepareDetailModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.account.activity.HnRechargeDiamondActivity;
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity;
import com.yuyin.live.ui.chat.activity.HnChatActivity;
import com.yuyin.live.biz.HnSkillBiz;
import com.yuyin.live.ui.skill.dialog.HnSkillSureOrderDialog;
import com.yuyin.live.ui.skill.dialog.HnSkillSureOrderSkillDialog;
import com.yuyin.live.ui.skill.dialog.HnSkillSureOrderTimeDialog;

import androidx.appcompat.app.AppCompatActivity;
import butterknife.BindView;
import butterknife.OnClick;

/**
 */

public class HnSkillSureOrderActivity extends BaseActivity implements BaseRequestStateListener {

    @BindView(R.id.mIvHead)
    FrescoImageView mIvHead;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadingLayout;
    @BindView(R.id.mTvCoinNameAndTime)
    TextView mTvCoinNameAndTime;
    @BindView(R.id.mTvUnitPrice)
    TextView mTvUnitPrice;
    @BindView(R.id.mTvName)
    HnSkinTextView mTvName;
    @BindView(R.id.mTvId)
    TextView mTvId;
    @BindView(R.id.mTvSkillName)
    TextView mTvSkillName;
    @BindView(R.id.mTvServiceTime)
    TextView mTvServiceTime;
    @BindView(R.id.mTvSingularNum)
    SuperTextView mTvSingularNum;
    @BindView(R.id.mTvDetailedList)
    TextView mTvDetailedList;
    @BindView(R.id.mEtRemark)
    EditText mEtRemark;
    @BindView(R.id.mTvRemarkNum)
    TextView mTvRemarkNum;
    @BindView(R.id.mTvAllPrice)
    TextView mTvAllPrice;
    @BindView(R.id.mTvCoinName)
    TextView mTvCoinName;
    @BindView(R.id.mTvHint)
    TextView mTvHint;
    @BindView(R.id.mEtPhone)
    EditText mEtPhone;

    private long mBuyNum = 1;
    private long mUnitPrice = 0;//单价
    private long mTotalPrice = 0;//总计
    private String mSelectTime;

    private int mRemarkNum = 50;
    private HnOrderPrepareDetailModel.DBean mBean;
    private HnSkillBiz mSkillBiz;
    private String mUserId, mSkillId;

    public static void luncher(AppCompatActivity activity, String userId, String skillId) {
        if (HnUserControl.getInstance().isMe(userId)) {
            HnToastUtils.showToastShort("不能给自己下单哦~");
            return;
        }
        HnSkillSureOrderDialog.newInstance(userId,skillId).show(activity.getSupportFragmentManager(),"");

//        activity.startActivity(new Intent(activity, HnSkillSureOrderActivity.class)
//                .putExtra("userId", userId).putExtra("skillId", skillId));
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_skill_sure_order;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setTitle(R.string.sure_order);
        setShowBack(true);
        mSkillBiz = new HnSkillBiz(this);
        mSkillBiz.setListener(this);
        mUserId = getIntent().getStringExtra("userId");
        mSkillId = getIntent().getStringExtra("skillId");

        ChatUiUtils.saveKeyboardHeight(this);

        mTvRemarkNum.setText("（0/" + mRemarkNum + ")");
        mEtRemark.addTextChangedListener(mTextWatcher);

        mLoadingLayout.setErrorText("该技能暂不支持接单");
        mLoadingLayout.setOnReloadListener(new HnLoadingLayout.OnReloadListener() {
            @Override
            public void onReload(View v) {
                getInitData();
            }
        });


    }

    @Override
    public void getInitData() {
        mSkillBiz.getOrderPrepareDetail(mSkillId);
    }

    @OnClick({R.id.mTvSkillName, R.id.mTvServiceTime, R.id.mTvAddNum, R.id.mTvSubtractNum, R.id.mTvSure})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvSkillName:
                HnSkillSureOrderSkillDialog.newInstance( mUserId).setOnItemClickListener(new HnSkillSureOrderSkillDialog.OnItemClickListener() {
                    @Override
                    public void sureClick(String skillId) {
                        if (!TextUtils.isEmpty(mSkillId) && mSkillId.equals(skillId)) return;
                        mSkillId = skillId;
                        showDoing("", null);
                        getInitData();
                    }
                }).show(getSupportFragmentManager(), "orderSkill");

                break;
            case R.id.mTvServiceTime:
                HnSkillSureOrderTimeDialog.newInstance().setOnServiceTimeSelectListener(new HnSkillSureOrderTimeDialog.OnServiceTimeSelectListener() {
                    @Override
                    public void sureClick(String day, String time, long timeMillis) {
                        mSelectTime = day + " " + time + ":00";
                        mTvServiceTime.setText((DataTimeUtils.IsToday(timeMillis) ? "今天" : "明天") + "（" + HnDateUtils.getChinaDayOfWeek(day) + "）" + time);
                    }
                }).show(getSupportFragmentManager(), "time");
                break;
            case R.id.mTvAddNum:

                mBuyNum++;
                if (mBuyNum > 99) {
                    mBuyNum = 99;
                    HnToastUtils.showToastShort("最多能下99单哦~");
                }
                setTotalPrice();
                break;
            case R.id.mTvSubtractNum:
                if (mBuyNum > 1) mBuyNum--;
                if (mBuyNum < 1) mBuyNum = 1;
                setTotalPrice();

                break;

            case R.id.mTvSure:
                if(HnUserControl.getInstance().isTouristUser()){
                    HnBindPhoneHintActivity.luncher(this);
                    return;
                }

                mSkillBiz.addSkillOrder(mSkillId, mSelectTime, mBuyNum, mEtRemark.getText().toString(),mEtPhone.getText().toString());
                break;
        }
    }

    private void setTotalPrice() {
        mTvSingularNum.setText(mBuyNum + "");
        mTotalPrice = (mBuyNum * mUnitPrice);
        mTvAllPrice.setText(mTotalPrice + "");
        mTvDetailedList.setText(String.format(HnUiUtils.getString(R.string.order_detaile_list),
                mBuyNum, (mTotalPrice + HnAppConfigUtil.getDiamondName())));
    }

    TextWatcher mTextWatcher = new TextWatcher() {
        private CharSequence temp;
        private int editStart;
        private int editEnd;

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            temp = s;
        }

        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            //TextView.setText(s);//将输入的内容实时显示
        }

        @Override
        public void afterTextChanged(Editable s) {
            editStart = mEtRemark.getSelectionStart();
            editEnd = mEtRemark.getSelectionEnd();
            if (temp.length() <= mRemarkNum)
                mTvRemarkNum.setText("（" + temp.length() + "/" + mRemarkNum + ")");
            if (temp.length() > mRemarkNum) {
                try {
                    s.delete(editStart - 1, editEnd);
                    int tempSelection = editStart;
                    mEtRemark.setText(s);
                    mEtRemark.setSelection(tempSelection);
                } catch (Exception e) {
                }
            }
        }
    };


    private void setMessageDetail() {
        mTvHint.setText(String.format(HnUiUtils.getString(R.string.submit_order_time_out_hint), mBean.getAccept_minute()));
        mTvCoinName.setText(HnAppConfigUtil.getDiamondName());
        mTvCoinNameAndTime.setText(HnAppConfigUtil.getDiamondName() + "/" + mBean.getSkill_single_unit());
        if(!TextUtils.isEmpty(mBean.getUser_phone())){
            mEtPhone.setText(mBean.getUser_phone());
        }
        try {
            mUnitPrice = Integer.parseInt(mBean.getTechnician_coin());
        } catch (Exception e) {
            mUnitPrice = 30;
        }
        mTvUnitPrice.setText(mUnitPrice + "");
        FrescoExtKt.setControllerDefUrl(mIvHead, mBean.getUser_avatar());
        mTvName.setText( HnColorfulNicknameUtil.buildNickname(mBean.getUser_nickname(), mBean.getUser_colorful_nickname()));
        if (HnConstants.BOY.equals(mBean.getUser_gender())) {
            mTvName.setRightDrawable(R.drawable.icon_boy_single);
        } else {
            mTvName.setRightDrawable(R.drawable.icon_gril_single);
        }
        mTvId.setText("ID：" + mBean.getUser_number());
        mTvSkillName.setText(mBean.getSkill_name());

        mBuyNum = 1;
        long serviceTime = (System.currentTimeMillis() + 3600000) / 1000;

        mSelectTime = HnDateUtils.dateFormat(serviceTime + "", "yyyy-MM-dd HH") + ":00:00";
        if (DataTimeUtils.IsToday(serviceTime)) {
            mTvServiceTime.setText("今天（" + HnDateUtils.getChinaDayOfWeek(HnDateUtils.dateFormat(serviceTime + "", "yyyy-MM-dd")) + "）"
                    + HnDateUtils.dateFormat(serviceTime + "", "HH") + ":00");
        } else {
            mTvServiceTime.setText("明天（" + HnDateUtils.getChinaDayOfWeek(HnDateUtils.dateFormat(serviceTime + "", "yyyy-MM-dd")) + "）"
                    + HnDateUtils.dateFormat(serviceTime + "", "HH") + ":00");
        }

    }

    @Override
    public void requesting() {
        showDoing("", null);
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mSkillBiz == null) return;
        done();
        if (mSkillBiz.OrderPrepareDetail.equals(type)) {
            HnOrderPrepareDetailModel model = (HnOrderPrepareDetailModel) obj;
            if (model.getD() == null || TextUtils.isEmpty(model.getD().getUser_id())) {
                setLoadViewState(HnLoadingLayout.Error, mLoadingLayout);
            } else {
                setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
                mBean = model.getD();
                setMessageDetail();
                setTotalPrice();
            }
        } else if (mSkillBiz.OrderAdd.equals(type)) {

            setTipDialog("下单成功，请等待达人接单", HnTipDialog.Builder.ICON_TYPE_SUCCESS, new OnTipDismissListener() {
                @Override
                public void onTipDisMiss() {
                    if (isFinishing()) return;
                    if (mBean != null) {
                        HnChatActivity.luncher(HnSkillSureOrderActivity.this, new HnChatFriendMsgBean(mBean.getUser_id(),
                                mBean.getUser_avatar(),
                                mBean.getUser_nickname()), false);
                    } else {
                        HnSkillOrderLogActivity.luncher(HnSkillSureOrderActivity.this, false);
                    }
                    finish();
                }
            });

        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mSkillBiz == null) return;
        done();
        if (mSkillBiz.OrderPrepareDetail.equals(type)) {
            HnToastUtils.showToastShort(msg);
            setLoadViewState(HnLoadingLayout.Error, mLoadingLayout);
        } else if (mSkillBiz.OrderAdd.equals(type)) {
            if (HnServiceErrorUtil.USER_DIAMOND_NOT_ENOUGH == code||HnServiceErrorUtil.USER_COIN_NOT_ENOUGH == code) {
                CommDialog.newInstance(this).setClickListen(new CommDialog.TwoSelDialog() {
                    @Override
                    public void leftClick() {

                    }

                    @Override
                    public void rightClick() {
                        openActivity(HnRechargeDiamondActivity.class);
                    }
                })
                        .setContent(HnServiceErrorUtil.getUserCoinNotEnoughDialogContent(
                                code,
                                msg,
                                HnAppConfigUtil.getDiamondName() + "不足, 是否前去充值"))
                        .showDialog();
            } else {
                HnToastUtils.showToastShort(msg);
            }
        }
    }
}
