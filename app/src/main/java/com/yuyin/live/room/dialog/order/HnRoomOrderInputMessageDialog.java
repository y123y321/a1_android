package com.yuyin.live.room.dialog.order;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.FragmentManager;
import androidx.core.content.ContextCompat;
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

import com.coorchice.library.SuperTextView;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnConstants;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.view.nicespinner.NiceSpinner;
import com.hn.library.view.nicespinner.OnSpinnerItemSelectedListener;
import com.reslibrarytwo.model.HnRoomOrderSkillModel;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnSkillBiz;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;


/**
 * 类描述：房间管理者权限弹窗
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnRoomOrderInputMessageDialog extends AppCompatDialogFragment implements BaseRequestStateListener {


    @BindView(R.id.mSpinnerSkill)
    NiceSpinner mSpinnerSkill;
    @BindView(R.id.mSpinnerSex)
    NiceSpinner mSpinnerSex;
    @BindView(R.id.mSpinnerType)
    NiceSpinner mSpinnerType;//陪伴方式
    @BindView(R.id.mSpinnerTime)
    NiceSpinner mSpinnerTime;//陪伴时长
    @BindView(R.id.mEtMin)
    EditText mEtMin;
    @BindView(R.id.mEtMax)
    EditText mEtMax;
    @BindView(R.id.mEtRemark)
    EditText mEtRemark;
    @BindView(R.id.mTvRemarkNum)
    TextView mTvRemarkNum;
    @BindView(R.id.mTvSure)
    SuperTextView mTvSure;
    Unbinder unbinder;
    private BaseActivity mActivity;
    private static HnRoomOrderInputMessageDialog dialog;
    private List<String> mSexData = new ArrayList<>();
    private List<HnRoomOrderSkillModel.DBean.ListBean> mSkillData = new ArrayList<>();
    private List<HnRoomOrderSkillModel.DBean.ListBean.SkillTypeBean> mTypeData = new ArrayList<>();
    private List<HnRoomOrderSkillModel.DBean.ListBean.SkillUnitBean> mTimeData = new ArrayList<>();

    private HnSkillBiz mSkillBiz;
    private String mBossId,mRoomId,mOrderId="-1";
    private int mMaxPrice=100,mMinPrice=1;
    private String mSelectSkillId,mSelectSex= HnConstants.UNSET,mSelectType = "",mSelectTime = "";
    private   TtEnterRoomMessageModel.DBean.OrderDemandBean mOrderBean;
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (unbinder != null) unbinder.unbind();
    }

    public static HnRoomOrderInputMessageDialog newInstance(String bossId, String roomId, List<HnRoomOrderSkillModel.DBean.ListBean> d,
                                                            TtEnterRoomMessageModel.DBean.OrderDemandBean order) {
        dialog = new HnRoomOrderInputMessageDialog();
        Bundle bundle = new Bundle();
        bundle.putString("bossId",bossId);
        bundle.putString("roomId",roomId);
        bundle.putParcelable("order",order);
        bundle.putParcelableArrayList("data", (ArrayList<? extends Parcelable>) d);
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
        mSkillBiz=new HnSkillBiz(mActivity);
        mSkillBiz.setListener(this);
        mRoomId=getArguments().getString("roomId");
        mBossId=getArguments().getString("bossId");

        mOrderBean=  getArguments().getParcelable("order");
        mSkillData.clear();
        mSkillData.addAll(getArguments().getParcelableArrayList("data"));
        View view = View.inflate(mActivity, R.layout.dialog_room_order_input_message, null);
        unbinder = ButterKnife.bind(this, view);
        mEtRemark.addTextChangedListener(mTextWatcher);

        initSpinnerSex();
        initSpinnerSkill();
        initSpinnerType();
        initSpinnerTime();

        if(mOrderBean!=null&&mOrderBean.haveId()){
            mOrderId=mOrderBean.getId();

            mSelectSkillId=mOrderBean.getSkill_id();
            mSpinnerSkill.setText(mOrderBean.getSkill_name());

            mSelectSex=mOrderBean.getGender();
            mSpinnerSex.setText((HnConstants.BOY.equals(mOrderBean.getGender()) ? "男" : (HnConstants.GIRL.equals(mOrderBean.getGender()) ? "女" : "不限")));

            mEtMax.setText(mOrderBean.getMax_price()+"");
            mEtMin.setText(mOrderBean.getMin_price()+"");

            mEtRemark.setText(mOrderBean.getRemark());

            setPublishState();
        }else {
            mEtMax.setHint(mMaxPrice+"");
            mEtMin.setHint(mMinPrice+"");
        }

        addTextChanged();
        Dialog dialog = new Dialog(mActivity, R.style.PXCenterDialog);
        dialog.setContentView(view);
        Window window = dialog.getWindow();
        window.setGravity(Gravity.CENTER);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth() * 0.8);
        window.setAttributes(params);
        return dialog;
    }

    private void initSpinnerTime() {
        if (mTimeData.size() > 0){
            mSelectTime = mTimeData.get(0).getSkill_unit_name();
            mSpinnerTime.attachDataSource(mTimeData);
            mSpinnerTime.setOnSpinnerItemSelectedListener(new OnSpinnerItemSelectedListener() {
                @Override
                public void onItemSelected(NiceSpinner parent, View view, int position, long id) {
                    mSelectTime = mTimeData.get(position).getSkill_unit_name();
                }
            });
        }
    }

    private void updateTypeAndTimeData(int position) {
        if (mTypeData.size() > 0){
            mTypeData.clear();
        }
        if (mTimeData.size() > 0){
            mTimeData.clear();
        }
        if (mSkillData != null && position < mSkillData.size()){
            if (mSkillData.get(position).getSkill_accompany_type() != null){
                mTypeData.addAll(mSkillData.get(position).getSkill_accompany_type());
            }
            if (mSkillData.get(position).getSkill_unit() != null){
                mTimeData.addAll(mSkillData.get(position).getSkill_unit());
            }
        }

        if (mTypeData.size() > 0){
            mSpinnerType.setSelectItem(0,mTypeData.get(0).getName());

        }
        if (mTimeData.size() > 0){
            mSpinnerTime.setSelectItem(0,mTimeData.get(0).getSkill_unit_name());
        }
    }

    private void initSpinnerType() {
        if (mTypeData.size() > 0){
            mSelectType = mTypeData.get(0).getName();
            mSpinnerType.attachDataSource(mTypeData);
            mSpinnerType.setOnSpinnerItemSelectedListener(new OnSpinnerItemSelectedListener() {
                @Override
                public void onItemSelected(NiceSpinner parent, View view, int position, long id) {
                    mSelectType = mTypeData.get(position).getName();
                }
            });
        }
    }

    private void initSpinnerSex() {
        mSexData.add("不限");
        mSexData.add("男");
        mSexData.add("女");
        mSpinnerSex.attachDataSource(mSexData);
        mSpinnerSex.setOnSpinnerItemSelectedListener(new OnSpinnerItemSelectedListener() {
            @Override
            public void onItemSelected(NiceSpinner parent, View view, int position, long id) {
                switch (position){
                    case 0:
                        mSelectSex= HnConstants.UNSET;
                        break;
                    case 1:
                        mSelectSex= HnConstants.BOY;
                        break;
                    case 2:
                        mSelectSex= HnConstants.GIRL;
                        break;
                }
            }
        });
    }

    private void initSpinnerSkill() {
        mSpinnerSkill.attachDataSource(mSkillData);
        updateTypeAndTimeData(0);
        mSelectSkillId=mSkillData.get(0).getSkill_id();
        mMaxPrice=Integer.parseInt(mSkillData.get(0).getMax_price());
        mMinPrice=Integer.parseInt(mSkillData.get(0).getMin_price());
        mSpinnerSkill.setOnSpinnerItemSelectedListener(new OnSpinnerItemSelectedListener() {
            @Override
            public void onItemSelected(NiceSpinner parent, View view, int position, long id) {
                mSelectSkillId=mSkillData.get(position).getSkill_id();
                if (TextUtils.isEmpty(mSkillData.get(position).getMax_price())){
                    mMaxPrice = 0;
                }else {
                    mMaxPrice = Integer.parseInt(mSkillData.get(position).getMax_price());
                }
                if (TextUtils.isEmpty(mSkillData.get(position).getMin_price())){
                    mMinPrice = 0;
                }else {
                    mMinPrice = Integer.parseInt(mSkillData.get(position).getMin_price());
                }
                mEtMax.setHint(mMaxPrice+"");
                mEtMin.setHint(mMinPrice+"");
                setPublishState();
                updateTypeAndTimeData(position);
            }
        });
    }



    private void addTextChanged(){
        mEtMax.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {
                setPublishState();
            }
        });
        mEtMin.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {
                setPublishState();
            }
        });
    }

    private void setPublishState(){
        if(!TextUtils.isEmpty(mSelectSkillId)
        &&!TextUtils.isEmpty(mEtMin.getText())&&Integer.parseInt(mEtMin.getText().toString().trim())>=mMinPrice
        &&!TextUtils.isEmpty(mEtMax.getText())&&Integer.parseInt(mEtMax.getText().toString().trim())<=mMaxPrice) {
            mTvSure.setSolid(ContextCompat.getColor(mActivity,R.color.main_color_theme));
        }else {
            mTvSure.setSolid(ContextCompat.getColor(mActivity,R.color.comm_bg_ddd));
        }
    }
    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "roomOrderMessageInput");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }


    @OnClick({R.id.mIvCancel, R.id.mTvSure,R.id.tvCancel})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.tvCancel:
            case R.id.mIvCancel:
                dismissAllowingStateLoss();
                break;
            case R.id.mTvSure:
                if(TextUtils.isEmpty(mSelectSkillId)){
                    HnToastUtils.showToastShort("请选择技能品类");
                    return;
                }
                if(TextUtils.isEmpty(mEtMin.getText())||Integer.parseInt(mEtMin.getText().toString().trim())<mMinPrice){
                    HnToastUtils.showToastShort("技能单价不能小于" + mMinPrice);
                    return;
                }
                if(TextUtils.isEmpty(mEtMax.getText())||Integer.parseInt(mEtMax.getText().toString().trim())>mMaxPrice){
                    HnToastUtils.showToastShort("技能单价不能大于" + mMaxPrice);
                    return;
                }
                if(Integer.parseInt(mEtMin.getText().toString().trim())>Integer.parseInt(mEtMax.getText().toString().trim())){
                    HnToastUtils.showToastShort("技能单价最小值不能大于最大值");
                    return;
                }
                mSkillBiz.addOrderMessage(mOrderId,mBossId,mRoomId,mSelectSkillId,mSelectSex,
                        mEtMin.getText().toString().trim(),
                        mEtMax.getText().toString().trim(),
                        mEtRemark.getText().toString().trim(),
                        mSelectType,mSelectTime);
                break;
        }
    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        super.onDismiss(dialog);
        if(mEtRemark!=null)mEtRemark.addTextChangedListener(null);
        if(mEtMin!=null)mEtMin.addTextChangedListener(null);
        if(mEtMax!=null)mEtMax.addTextChangedListener(null);
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if(getActivity()==null||mSkillBiz==null)return;
        if(mSkillBiz.OrderMessageAdd.equals(type)){
            if(mActivity!=null)
            mActivity.setTipDialog("发单成功", HnTipDialog.Builder.ICON_TYPE_SUCCESS,
                    new BaseActivity.OnTipDismissListener() {
                        @Override
                        public void onTipDisMiss() {
                            if (getActivity() == null) return;
                            dismissAllowingStateLoss();
                        }
                    });
            else {
                HnToastUtils.showToastShort("发单成功");
                dismissAllowingStateLoss();
            }
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if(getActivity()==null||mSkillBiz==null)return;
        HnToastUtils.showToastShort(msg);
    }

    public interface OnAdminFunClickListener {
        void onClick(String type, boolean isCancle);
    }

    private OnAdminFunClickListener mListener;

    public HnRoomOrderInputMessageDialog setOnAdminFunClickListener(OnAdminFunClickListener listener) {
        this.mListener = listener;
        return dialog;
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
            if (mTvRemarkNum != null)
                mTvRemarkNum.setText(temp.length() + "/" + 20);

        }
    };

}
