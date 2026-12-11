package com.yuyin.live.ui.skill.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.base.adapter.OnItemClickListener;
import com.hn.library.config.HnSkillConstans;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.recycler.FlowLayoutManager;
import com.hn.library.recycler.HnMeaRecyclerView;
import com.hn.library.recycler.HnSpacesFlowDecoration;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnSystemUtils;
import com.hn.library.utils.HnToastUtils;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnSkillCommentDataModel;
import com.reslibrarytwo.model.HnSkillCommentTipModel;
import com.yuyin.live.R;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.List;

import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentManager;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;


/**
 * 确认订单弹窗
 */
public class HnSkillOrderCommentDialog extends AppCompatDialogFragment {

    private static HnSkillOrderCommentDialog sDialog;
    @BindView(R.id.mIvImg)
    FrescoImageView mIvImg;
    @BindView(R.id.mTvName)
    TextView mTvName;
    @BindView(R.id.mTvSkillName)
    TextView mTvSkillName;
    @BindView(R.id.mRg)
    RadioGroup mRg;
    @BindView(R.id.mRbBad)
    RadioButton mRbBad;
    @BindView(R.id.mRbCommon)
    RadioButton mRbCommon;
    @BindView(R.id.mRbGood)
    RadioButton mRbGood;


    @BindView(R.id.mRecyclerTip)
    HnMeaRecyclerView mRecyclerTip;
    @BindView(R.id.mEdReason)
    EditText mEdReason;
    @BindView(R.id.mTvRemarkNum)
    TextView mTvRemarkNum;
    @BindView(R.id.mLlSubmit)
    RelativeLayout mLlSubmit;
    @BindView(R.id.mLlContent)
    LinearLayout mLlContent;
    @BindView(R.id.mCbNoPublic)
    CheckBox mCbNoPublic;
    @BindView(R.id.mTvSubmit)
    TextView mTvSubmit;
    private BaseActivity mActivity;
    private Unbinder mUnbinder;
    private String mOrderId, mSkillId;
    private int mStartSelectPos = 5;
    private int mGoodTipNum = 0, mRemarkNum = 100;
    private boolean mHaveComm;

    private CommRecyclerAdapter mTipAdapter;
    private List<HnSkillCommentTipModel.DBean.TitleBean> mTipData = new ArrayList<>();
    private List<String> mSelectTipData = new ArrayList<>();

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (mUnbinder != null) mUnbinder.unbind();
    }

    public static HnSkillOrderCommentDialog newInstance(String orderId, String avatar, String name, String skillName, String skillId, boolean haveComm) {

        Bundle args = new Bundle();
        if (sDialog == null)
            sDialog = new HnSkillOrderCommentDialog();
        args.putString("orderId", orderId);
        args.putString("avatar", avatar);
        args.putString("name", name);
        args.putString("skillName", skillName);
        args.putString("skillId", skillId);
        args.putBoolean("haveComm", haveComm);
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
        mOrderId = getArguments().getString("orderId");
        mSkillId = getArguments().getString("skillId");
        String avatar = getArguments().getString("avatar");
        String name = getArguments().getString("name");
        String skillName = getArguments().getString("skillName");
        mHaveComm = getArguments().getBoolean("haveComm", false);
        View view = View.inflate(mActivity, R.layout.dialog_skill_order_comment, null);
        mUnbinder = ButterKnife.bind(this, view);
        mTvRemarkNum.setText(String.format("0/%1s", mRemarkNum));
        initView();
        FrescoExtKt.setControllerDefUrl(mIvImg, avatar);
        mTvName.setText(name);
        mTvSkillName.setText(skillName);
        if (mHaveComm) {
            mLlSubmit.setVisibility(View.GONE);
            mRg.setEnabled(false);
            mRbBad.setEnabled(false);
            mRbCommon.setEnabled(false);
            mRbGood.setEnabled(false);
            mLlContent.setVisibility(View.GONE);
            mEdReason.setEnabled(false);
            mEdReason.setFocusable(false);
            mEdReason.setFocusableInTouchMode(false);
            getCommentData();
        } else {
            mLlSubmit.setVisibility(View.VISIBLE);
            mRg.setEnabled(true);
            getTipData();
        }

        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(true);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width = (mActivity.getWindowManager().getDefaultDisplay().getWidth());
        alertWindow.setAttributes(params);

        return dialog;
    }

    private void initView() {
        mEdReason.addTextChangedListener(mTextWatcher);

        mRg.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                switch (checkedId) {
                    case R.id.mRbGood:
                        mStartSelectPos = 5;
                        break;
                    case R.id.mRbCommon:
                        mStartSelectPos = 3;
                        break;
                    case R.id.mRbBad:
                        mStartSelectPos = 1;
                        break;
                }
            }
        });
        mCbNoPublic.setOnCheckedChangeListener((buttonView, isChecked) -> mTvSubmit.setText(isChecked?"匿名评价":"实名评价"));
        mTipAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mTipData.size()) return;
                holder.setTextViewText(R.id.mTvTip,mTipData.get(position).getName());
                holder.getView(R.id.mTvTip).setSelected(mTipData.get(position).isCheck());
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_skill_comment_tip;
            }

            @Override
            public int getItemCount() {
                return mTipData.size();
            }
        };

        mRecyclerTip.addItemDecoration(new HnSpacesFlowDecoration(HnDimenUtil.dp2px(getActivity(), 16),
                HnDimenUtil.dp2px(getActivity(), 24)));
        mRecyclerTip.setLayoutManager(new FlowLayoutManager());
        mRecyclerTip.setHasFixedSize(true);
        mRecyclerTip.setAdapter(mTipAdapter);
        mTipAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                if (position >= mTipData.size()||mHaveComm) return;
                if (mTipData.get(position).isCheck()) {
                    mGoodTipNum--;
                    mTipData.get(position).setCheck(false);
                } else {
                    if (mGoodTipNum >= 3) {
                        HnToastUtils.showToastShort("最多只能选三个标签哦~");
                        return;
                    }
                    mGoodTipNum++;
                    mTipData.get(position).setCheck(true);
                }
                mTipAdapter.notifyDataSetChanged();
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
        mEdReason.removeTextChangedListener(mTextWatcher);
        mTextWatcher = null;
    }


    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "orderComment");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }

    @OnClick({R.id.mIvClose, R.id.mTvSubmit})
    public void onViewClicked(View view) {
        HnSystemUtils.hideSoftInput(mEdReason);
        switch (view.getId()) {
            case R.id.mIvClose:
                dialogDismiss();
                break;
            case R.id.mTvSubmit:
                HnHashMap map = new HnHashMap();
                map.put("order_id", mOrderId);
                map.put("star", (mStartSelectPos) + "");
                map.put("public_flg", mCbNoPublic.isChecked() ? "N" : "Y");
                mSelectTipData.clear();
                for (int i = 0; i < mTipData.size(); i++) {
                    if (mTipData.get(i).isCheck())
                        mSelectTipData.add(mTipData.get(i).getName());
                }
                if (mSelectTipData.size() > 0) {
                    map.put("titles", TextUtils.join(",", mSelectTipData));
                }
                if (!TextUtils.isEmpty(mEdReason.getText().toString()) && !TextUtils.isEmpty(mEdReason.getText().toString().trim())) {
                    map.put("content", mEdReason.getText().toString().trim());
                }
                OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_ORDER_ADDCOMMMENT))
                        .params(map)
                        .isMultipart(true)
                        .execute(new JsonCallback<BaseResponseModel>() {
                            @Override
                            public void onRequestSuccess(BaseResponseModel model, String response) {
                                if (getActivity() == null) return;
                                EventBus.getDefault().post(new EventBusBean(0, HnSkillConstans.EventBus_ChatChangeState, mOrderId));
                                HnToastUtils.showCenterToast(R.string.comment_success);
                                if (isDetached()) return;
                                if(listener!=null)listener.submit();
                                dialogDismiss();
                            }

                            @Override
                            public void onRequestFailure(int errCode, String msg) {
                                if (getActivity() == null) return;
                                HnToastUtils.showToastShort(msg);
                            }
                        });
                break;
        }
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
            editStart = mEdReason.getSelectionStart();
            editEnd = mEdReason.getSelectionEnd();
            if (temp.length() <= mRemarkNum)
                mTvRemarkNum.setText(String.format("%1s/%2s", temp.length(), mRemarkNum));
            if (temp.length() > mRemarkNum) {
                try {
                    s.delete(editStart - 1, editEnd);
                    int tempSelection = editStart;
                    mEdReason.setText(s);
                    mEdReason.setSelection(tempSelection);
                } catch (Exception e) {
                }
            }
        }
    };

    private void getTipData() {
        OkGo.<HnSkillCommentTipModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_ORDER_EVALUATETITLE))
                .params("skill_id", mSkillId)
                .isMultipart(true)
                .execute(new JsonCallback<HnSkillCommentTipModel>() {
                    @Override
                    public void onRequestSuccess(HnSkillCommentTipModel model, String response) {
                        if (getActivity() == null) return;
                        if (model.getD() == null || model.getD().getTitle() == null || model.getD().getTitle().size() == 0) {
                            if (mRecyclerTip != null) mRecyclerTip.setVisibility(View.GONE);
                        } else {
                            if (mRecyclerTip != null) mRecyclerTip.setVisibility(View.VISIBLE);
                            mTipData.clear();
                            mTipData.addAll(model.getD().getTitle());
                            mTipData.get(0).setCheck(true);
                            mGoodTipNum = 1;
                            mTipAdapter.notifyDataSetChanged();
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (getActivity() == null) return;
                        HnToastUtils.showToastShort(msg);
                        if (mRecyclerTip != null) mRecyclerTip.setVisibility(View.GONE);
                    }
                });
    }

    private void getCommentData() {
        OkGo.<HnSkillCommentDataModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_ORDER_VIEWORDERCOMMENT))
                .params("order_id", mOrderId)
                .isMultipart(true)
                .execute(new JsonCallback<HnSkillCommentDataModel>() {
                    @Override
                    public void onRequestSuccess(HnSkillCommentDataModel model, String response) {
                        if (getActivity() == null) return;
                        if (model.getD() == null ) {
                            if (mRecyclerTip != null) mRecyclerTip.setVisibility(View.GONE);
                            if (mLlContent != null) mLlContent.setVisibility(View.GONE);
                        } else {
                            if(TextUtils.isEmpty(model.getD().getTechnician_evaluate_content())){
                                if (mLlContent != null) mLlContent.setVisibility(View.GONE);
                            }else {
                                if (mLlContent != null) mLlContent.setVisibility(View.VISIBLE);
                                mEdReason.setText(model.getD().getTechnician_evaluate_content());
                            }
                            switch (model.getD().getTechnician_evaluate_score()){
                                case "1":
                                case "2":
                                    mRbBad.setChecked(true);
                                    break;
                                case "3":
                                    mRbCommon.setChecked(true);
                                    break;
                                case "4":
                                case "5":
                                    mRbGood.setChecked(true);
                                    break;
                            }
                            if(TextUtils.isEmpty(model.getD().getTechnician_evaluate_title())){
                                if (mRecyclerTip != null) mRecyclerTip.setVisibility(View.GONE);
                                return;
                            }
                            String[] split = model.getD().getTechnician_evaluate_title().split(",");
                            if(split.length==0){
                                if (mRecyclerTip != null) mRecyclerTip.setVisibility(View.GONE);
                                return;
                            }
                            if (mRecyclerTip != null) mRecyclerTip.setVisibility(View.VISIBLE);
                            mTipData.clear();
                            for (String item: split) {
                                mTipData.add(new HnSkillCommentTipModel.DBean.TitleBean(item,true));
                            }
                            mGoodTipNum = mTipData.size();
                            mTipAdapter.notifyDataSetChanged();
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (getActivity() == null) return;
                        HnToastUtils.showToastShort(msg);
                        if (mRecyclerTip != null) mRecyclerTip.setVisibility(View.GONE);
                        if (mLlContent != null) mLlContent.setVisibility(View.GONE);
                    }
                });
    }

    public interface OnSubmitClickListener {
        void submit();
    }
    public HnSkillOrderCommentDialog setOnSubmitClickListener(OnSubmitClickListener listener) {
        this.listener = listener;
        return this;
    }

    private OnSubmitClickListener listener;
}
