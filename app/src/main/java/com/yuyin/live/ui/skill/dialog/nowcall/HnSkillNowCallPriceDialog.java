package com.yuyin.live.ui.skill.dialog.nowcall;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.base.adapter.OnItemClickListener;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.livedatabus.BusConstant;
import com.hn.library.livedatabus.LiveDataBus;
import com.hn.library.recycler.FlowLayoutManager;
import com.hn.library.recycler.HnMeaRecyclerView;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUtils;
import com.reslibrarytwo.model.HnSkillOrderGetPriceModel;
import com.reslibrarytwo.model.HnSkillOrderPayResultModel;
import com.reslibrarytwo.model.HnSkillReadyReleaseOrderModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.account.activity.HnRechargeDiamondActivity;
import com.yuyin.live.biz.HnSkillBiz;
import com.yuyin.live.ui.skill.dialog.HnSkillSureOrderAgainDialog;
import com.hn.library.ext.ExtKt;

import java.util.ArrayList;
import java.util.List;

/**
 * 一键召唤达人
 */
public class HnSkillNowCallPriceDialog extends AppCompatDialogFragment implements BaseRequestStateListener {

    private static final int MAX_COUNT = 50;
    private static final int MAX_SELECT = 5;//期望他 最多选五个

    private BaseActivity mActivity;
    private static HnSkillNowCallPriceDialog dialog;

    //陪伴项目
    private HnMeaRecyclerView rvSkillProject;
    private CommRecyclerAdapter skillAdapter;
    private ArrayList<HnSkillReadyReleaseOrderModel.DBean.SkillBean> mSkillList = new ArrayList<>();

    //对方的性别
    private TextView tvSexHint;
    private RecyclerView rvSex;
    private ArrayList<String> mSexList = new ArrayList<>();
    private CommRecyclerAdapter sexAdapter;
    private String mSelectSex = "";

    //对方的等级
    private TextView tvLevelHint;
    private RecyclerView rvLevel;
    private ArrayList<HnSkillReadyReleaseOrderModel.DBean.LevelBean> mLevelList = new ArrayList<>();
    private CommRecyclerAdapter levelAdapter;
    private HnSkillReadyReleaseOrderModel.DBean.LevelBean mSelectLevel;

    //陪伴方式
    private TextView tvTypeHint;
    private RecyclerView rvType;
    private ArrayList<HnSkillReadyReleaseOrderModel.DBean.SkillBean.SkillAccompanyTypeBean> mTypeList = new ArrayList<>();
    private CommRecyclerAdapter typeAdapter;
    private HnSkillReadyReleaseOrderModel.DBean.SkillBean.SkillAccompanyTypeBean mSelectType;

    //陪伴时长
    private TextView tvTimeHint;
    private RecyclerView rvTime;
    private ArrayList<HnSkillReadyReleaseOrderModel.DBean.SkillBean.SkillUnitBean> mTimeList = new ArrayList<>();
    private CommRecyclerAdapter timeAdapter;
    private HnSkillReadyReleaseOrderModel.DBean.SkillBean.SkillUnitBean mSelectTime;

    //期望它
    private RecyclerView rvExpectHer;
    private CommRecyclerAdapter mAdapter;
    private List<String> mData = new ArrayList<>();
    private List<String> mSelectData = new ArrayList<>();
    //其它期望和底部
    private EditText mEdSign;
    private TextView mTvNum;
    private TextView tvCoinName;

    private TextView tvCoinNum;
    private TextView tvSure;

    private HnSkillBiz mSkillBiz;

    private HnSkillReadyReleaseOrderModel.DBean dBean;
    private HnSkillOrderGetPriceModel.DBean mPriceModel;

    private boolean isPaySuccess = false;//支付成功不退出activity

    //选中的
    private int mSelectSkillPos = 0,mSelectSexPos = 0,mSelectLvPos = 0,mSelectTypePos = 0,mSelectTimePos = 0;
    private String mSelectSkillId = "";

    public static HnSkillNowCallPriceDialog newInstance(HnSkillReadyReleaseOrderModel.DBean dBean) {
        dialog = new HnSkillNowCallPriceDialog();
        Bundle bundle=new Bundle();
        bundle.putParcelable("bean",dBean);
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
        if (getArguments() == null){
            dismissAllowingStateLoss();
        }
        HnSkillReadyReleaseOrderModel.DBean model = getArguments().getParcelable("bean");
        if (model == null){
            dismissAllowingStateLoss();
        }
        dBean = model;

        mSkillBiz = new HnSkillBiz(mActivity);
        mSkillBiz.setListener(this);
        isPaySuccess = false;
        View view = View.inflate(mActivity, R.layout.dialog_skill_now_call_price, null);
        initViewId(view);
        //陪伴项目
        initRvSkill();
        //对方的性别
        initRvSex();
        //对方的等级
        initRvLevel();
        //陪伴方式
        initRvType();
        //陪伴时长
        initRvTime();
        //希望它
        initExpectRv();

        mTvNum.setText(mEdSign.getText().toString().length() + "/" + MAX_COUNT);
        initEditListener(mTvNum);
        tvCoinName.setText(HnAppConfigUtil.getDiamondName());
        initEvent();
        initData();
        return initDialog(view);
    }

    private void initRvSkill() {
        if (mActivity != null && rvSkillProject != null){
            skillAdapter = new CommRecyclerAdapter(){
                @Override
                public int getItemCount() {
                    return mSkillList.size();
                }
                @Override
                protected void onBindView(BaseViewHolder holder, int position) {
                    if (position >= mSkillList.size()) return;
                    HnSkillReadyReleaseOrderModel.DBean.SkillBean item = mSkillList.get(position);
                    if (TextUtils.isEmpty(item.getSkill_id())) {
                        FrescoExtKt.setControllerDefRes(holder.getView(R.id.mIvImg),R.drawable.icon_def_place_one);
                        return;
                    }
                    FrescoExtKt.setControllerOriginal(holder.getView(R.id.mIvImg),item.getSkill_icon_v3(),FrescoExtKt.Width_Size_Max);
                    holder.setTextViewText(R.id.mTvTitle, item.getSkill_name());
                    holder.getView(R.id.mTvTitle).setSelected(!"1".equals(item.getSkill_detail_bg_color()));
                    holder.setTextViewText(R.id.mTvContent, item.getSkill_slogan());
                    holder.getView(R.id.mTvContent).setSelected(!"1".equals(item.getSkill_detail_bg_color()));
                    if (mSelectSkillPos == position){
                        holder.getView(R.id.rlSkillSelect).setVisibility(View.VISIBLE);
                    }else {
                        holder.getView(R.id.rlSkillSelect).setVisibility(View.INVISIBLE);
                    }
                }
                @Override
                protected int getLayoutID(int position) {
                    return R.layout.adapter_skill_now_call_skill;
                }
            };
            skillAdapter.setOnItemClickListener( position -> {
                if (skillAdapter == null || position < 0 || position >= mSkillList.size()) return;
                mSelectSkillPos = position;
                mSelectSexPos = 0;
                mSelectLvPos = 0;
                mSelectTypePos = 0;
                mSelectTimePos = 0;
                updatePageData();
                updateOrderPrice();
                skillAdapter.notifyDataSetChanged();
            });
            rvSkillProject.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayout.HORIZONTAL,false){
                @Override
                public boolean canScrollVertically() { return false; }
            });
            rvSkillProject.setAdapter(skillAdapter);
        }
    }

    private void initRvTime() {
        if (mActivity != null && rvTime != null){
            timeAdapter = new CommRecyclerAdapter(){
                @Override
                public int getItemCount() {
                    return mTimeList.size();
                }
                @Override
                protected void onBindView(BaseViewHolder holder, int position) {
                    if (position >= mTimeList.size()) return;
                    TextView mTvContent = holder.getView(R.id.mTvContent);
                    mTvContent.setText(mTimeList.get(position).getSkill_unit_name());
                    mTvContent.setSelected(mTimeList.get(position).getSkill_unit_id().equals(mSelectTime.getSkill_unit_id()));
                }
                @Override
                protected int getLayoutID(int position) {
                    return R.layout.adapter_skill_now_call_more_item;
                }
            };
            timeAdapter.setOnItemClickListener( position -> {
                if (position >= mTimeList.size()) return;
                mSelectTimePos = position;
                mSelectTime = mTimeList.get(position);
                updateOrderPrice();
                timeAdapter.notifyDataSetChanged();
            });
            rvTime.setLayoutManager(new FlowLayoutManager(){
                @Override
                public boolean canScrollVertically() {
                    return false;
                }

                @Override
                public boolean canScrollHorizontally() {
                    return false;
                }
            });
            rvTime.setHasFixedSize(true);
            rvTime.setAdapter(timeAdapter);
        }
    }

    private void initRvType() {
        if (mActivity != null && rvType != null){
            typeAdapter = new CommRecyclerAdapter() {
                @Override
                protected void onBindView(BaseViewHolder holder, int position) {
                    if (position >= mTypeList.size()) return;
                    TextView mTvContent = holder.getView(R.id.mTvContent);
                    mTvContent.setText(mTypeList.get(position).getName());
                    mTvContent.setSelected(mTypeList.get(position).getId().equals(mSelectType.getId()));
                }

                @Override
                protected int getLayoutID(int position) {
                    return R.layout.adapter_skill_now_call_more_item;
                }

                @Override
                public int getItemCount() {
                    return mTypeList.size();
                }
            };
            typeAdapter.setOnItemClickListener( position -> {
                if (position >= mTypeList.size()) return;
                mSelectTypePos = position;
                mSelectType = mTypeList.get(position);
                updateOrderPrice();
                typeAdapter.notifyDataSetChanged();
            });
            rvType.setLayoutManager(new FlowLayoutManager(){
                @Override
                public boolean canScrollHorizontally() {
                    return false;
                }

                @Override
                public boolean canScrollVertically() {
                    return false;
                }
            });
            rvType.setHasFixedSize(true);
            rvType.setAdapter(typeAdapter);
        }
    }

    private void initRvLevel() {
        if (mActivity != null && rvLevel != null){
            levelAdapter = new CommRecyclerAdapter() {
                @Override
                protected void onBindView(BaseViewHolder holder, int position) {
                    if (position >= mLevelList.size()) return;
                    TextView mTvContent = holder.getView(R.id.mTvContent);
                    mTvContent.setText(mLevelList.get(position).getTechnician_level_name());
                    mTvContent.setSelected(mLevelList.get(position).getTechnician_level_level().equals(mSelectLevel.getTechnician_level_level()));
                }

                @Override
                protected int getLayoutID(int position) {
                    return R.layout.adapter_skill_now_call_more_item;
                }

                @Override
                public int getItemCount() {
                    return mLevelList.size();
                }
            };
            levelAdapter.setOnItemClickListener( position -> {
                if (position < 0 || position >= mLevelList.size()) return;
                mSelectLvPos= position;
                mSelectLevel = mLevelList.get(position);
                updateOrderPrice();
                levelAdapter.notifyDataSetChanged();
            });

            rvLevel.setLayoutManager(new FlowLayoutManager(){
                @Override
                public boolean canScrollVertically() {
                    return false;
                }

                @Override
                public boolean canScrollHorizontally() {
                    return false;
                }
            });
            rvLevel.setHasFixedSize(true);
            rvLevel.setAdapter(levelAdapter);
        }
    }

    private void initRvSex() {
        if (mActivity != null && rvSex != null){
            sexAdapter = new CommRecyclerAdapter() {
                @Override
                protected void onBindView(BaseViewHolder holder, int position) {
                    if (position >= mSexList.size()) return;
                    TextView mTvContent = holder.getView(R.id.mTvContent);
                    mTvContent.setText(mSexList.get(position));
                    mTvContent.setSelected(position == mSexList.indexOf(mSelectSex));
                }

                @Override
                protected int getLayoutID(int position) {
                    return R.layout.adapter_skill_now_call_more_item;
                }

                @Override
                public int getItemCount() {
                    return mSexList.size();
                }
            };
            sexAdapter.setOnItemClickListener( position -> {
                if (position < 0 || position >= mSexList.size()) return;
                mSelectSexPos = position;
                mSelectSex = mSexList.get(position);
                sexAdapter.notifyDataSetChanged();
            });
            rvSex.setLayoutManager(new FlowLayoutManager(){
                @Override
                public boolean canScrollVertically() {
                    return false;
                }

                @Override
                public boolean canScrollHorizontally() {
                    return false;
                }
            });
            rvSex.setHasFixedSize(true);
            rvSex.setAdapter(sexAdapter);
        }
    }

    private void setSexVisible(boolean visible){
        if (tvSexHint != null){
            ExtKt.visible(tvSexHint,visible);
        }
        if (rvSex != null){
            ExtKt.visible(rvSex,visible);
        }
    }

    private void setLevelVisible(boolean visible){
        if (tvLevelHint != null){
            ExtKt.visible(tvLevelHint,visible);
        }
        if (rvLevel != null){
            ExtKt.visible(rvLevel,visible);
        }
    }

    private void setTypeVisible(boolean visible){
        if (tvTypeHint != null){
            ExtKt.visible(tvTypeHint,visible);
        }
        if (rvType != null){
            ExtKt.visible(rvType,visible);
        }
    }

    private void updatePageData() {
        if (dBean == null) return;
        if (mSexList != null
                && sexAdapter != null
                && dBean.getGender() != null
                && dBean.getGender().size() > 0){
            mSexList.clear();
            if (mSelectSexPos >= dBean.getGender().size()){
                mSelectSexPos = 0;
            }
            mSelectSex = dBean.getGender().get(mSelectSexPos);
            mSexList.addAll(dBean.getGender());
            sexAdapter.notifyDataSetChanged();
            setSexVisible(true);
        }else {
            setSexVisible(false);
        }
        if (mLevelList != null
                && levelAdapter != null
                && dBean.getLevel() != null
                && dBean.getLevel().size() > 0){
            mLevelList.clear();
            if (mSelectLvPos >= dBean.getLevel().size()){
                mSelectLvPos = 0;
            }
            mSelectLevel = dBean.getLevel().get(mSelectLvPos);
            mLevelList.addAll(dBean.getLevel());
            levelAdapter.notifyDataSetChanged();
            setLevelVisible(true);
        }else {
            setLevelVisible(false);
        }
        if (dBean.getSkill() != null
                && mSelectSkillPos < dBean.getSkill().size()
                && dBean.getSkill().get(mSelectSkillPos) != null){
            mSelectSkillId = dBean.getSkill().get(mSelectSkillPos).getSkill_id();
            updateTypeData(dBean.getSkill().get(mSelectSkillPos).getSkill_accompany_type());
            updateTimeData(dBean.getSkill().get(mSelectSkillPos).getSkill_unit());
        }
    }

    private void updateTypeData(List<HnSkillReadyReleaseOrderModel.DBean.SkillBean.SkillAccompanyTypeBean> skill_accompany_type) {
        if (mTypeList != null
                && typeAdapter != null
                && skill_accompany_type != null
                && skill_accompany_type.size() > 0){
            mTypeList.clear();
            if (mSelectTypePos >= skill_accompany_type.size()){
                mSelectTypePos = 0;
            }
            mSelectType = skill_accompany_type.get(mSelectTypePos);
            mTypeList.addAll(skill_accompany_type);
            typeAdapter.notifyDataSetChanged();
            setTypeVisible(true);
        }else {
            setTypeVisible(false);
        }
    }

    private void setTimeVisible(boolean visible){
        if (tvTimeHint != null){
            ExtKt.visible(tvTimeHint,visible);
        }
        if (rvTime != null){
            ExtKt.visible(rvTime,visible);
        }
    }

    private void updateTimeData(List<HnSkillReadyReleaseOrderModel.DBean.SkillBean.SkillUnitBean> skill_unit){
        if (mTimeList != null
                && timeAdapter != null
                && skill_unit != null
                && skill_unit.size() > 0){
            mTimeList.clear();
            if (mSelectTimePos >= skill_unit.size()){
                mSelectTimePos = 0;
            }
            mSelectTime = skill_unit.get(mSelectTimePos);
            mTimeList.addAll(skill_unit);
            timeAdapter.notifyDataSetChanged();
            setTimeVisible(true);
        }else {
            setTimeVisible(false);
        }
    }

    private void initViewId(View view) {
        rvExpectHer = view.findViewById(R.id.rvExpectHer);
        mEdSign = view.findViewById(R.id.mEdSign);
        mTvNum = view.findViewById(R.id.mTvNum);
        tvCoinNum = view.findViewById(R.id.tvCoinNum);
        tvCoinName = view.findViewById(R.id.tvCoinName);
        tvSure = view.findViewById(R.id.tvSure);
        tvSexHint = view.findViewById(R.id.tvSexHint);
        rvSex = view.findViewById(R.id.rvSex);
        tvLevelHint = view.findViewById(R.id.tvLevelHint);
        rvLevel = view.findViewById(R.id.rvLevel);
        tvTypeHint = view.findViewById(R.id.tvTypeHint);
        rvType = view.findViewById(R.id.rvType);
        tvTimeHint = view.findViewById(R.id.tvTimeHint);
        rvTime = view.findViewById(R.id.rvTime);
        rvSkillProject = view.findViewById(R.id.rvSkillProject);
        view.findViewById(R.id.ivClose).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismissAllowingStateLoss();
            }
        });
    }

    private void initData() {
        if (dBean == null) return;
        updateSkillData();
        updatePageData();
        updateWishData();
        if (dBean.getSkill() != null
                && dBean.getLevel() != null
                && dBean.getSkill().size() > 0
                && dBean.getLevel().size() > 0
                && dBean.getSkill().get(0).getSkill_accompany_type() != null
                && dBean.getSkill().get(0).getSkill_accompany_type().size() > 0
                && dBean.getSkill().get(0).getSkill_unit() != null
                && dBean.getSkill().get(0).getSkill_unit().size() > 0){
            getOrderPrice(
                    dBean.getSkill().get(0).getSkill_id(),
                    dBean.getSkill().get(0).getSkill_accompany_type().get(0).getId(),
                    dBean.getSkill().get(0).getSkill_unit().get(0).getSkill_unit_id(),
                    dBean.getLevel().get(0).getTechnician_level_level(),
                    dBean.getSkill().get(0).getSkill_unit().get(0).getSkill_unit_name(),
                    dBean.getSkill().get(0).getSkill_name()
            );
        }
    }

    //更新价格
    private void updateOrderPrice(){
        if (dBean != null
                && dBean.getLevel() != null
                && !dBean.getLevel().isEmpty()
                && mSelectLvPos >= 0
                && mSelectLvPos < dBean.getLevel().size()
                && dBean.getSkill() != null
                && !dBean.getSkill().isEmpty()
                && mSelectSkillPos >= 0
                && mSelectSkillPos < dBean.getSkill().size()
                && dBean.getSkill().get(mSelectSkillPos).getSkill_accompany_type() != null
                && !dBean.getSkill().get(mSelectSkillPos).getSkill_accompany_type().isEmpty()
                && mSelectTypePos >= 0
                && mSelectTypePos < dBean.getSkill().get(mSelectSkillPos).getSkill_accompany_type().size()
                && dBean.getSkill().get(mSelectSkillPos).getSkill_unit() != null
                && !dBean.getSkill().get(mSelectSkillPos).getSkill_unit().isEmpty()
                && mSelectTimePos >= 0
                && mSelectTimePos < dBean.getSkill().get(mSelectSkillPos).getSkill_unit().size()
                ){
            getOrderPrice(
                    dBean.getSkill().get(mSelectSkillPos).getSkill_id(),
                    dBean.getSkill().get(mSelectSkillPos).getSkill_accompany_type().get(mSelectTypePos).getId(),
                    dBean.getSkill().get(mSelectSkillPos).getSkill_unit().get(mSelectTimePos).getSkill_unit_id(),
                    dBean.getLevel().get(mSelectLvPos).getTechnician_level_level(),
                    dBean.getSkill().get(mSelectSkillPos).getSkill_unit().get(mSelectTimePos).getSkill_unit_name(),
                    dBean.getSkill().get(mSelectSkillPos).getSkill_name()
            );
        }
    }

    private void updateWishData() {
        if (dBean != null && mData != null && mAdapter != null && dBean.getWish_tag() != null){
            mData.clear();
            mData.addAll(dBean.getWish_tag());
            mAdapter.notifyDataSetChanged();
        }
    }

    private void updateSkillData() {
        if (mSkillList != null && dBean != null && dBean.getSkill() != null && skillAdapter != null){
            mSkillList.clear();
            mSkillList.addAll(dBean.getSkill());
            skillAdapter.notifyDataSetChanged();
        }
    }

    private void initEvent() {
        if (tvSure != null){
            ExtKt.onClick(tvSure,1000,textView -> {
                if (mPriceModel != null){
                    HnSkillSureOrderAgainDialog
                            .newInstance(mPriceModel.getSkill_price())
                            .setOnSureClickListener(new HnSkillSureOrderAgainDialog.OnSureClickListener() {
                                @Override
                                public void sure() {
                                    if (mPriceModel != null
                                            && mSkillBiz != null
                                            && dBean != null
                                            && dBean.getGender() != null
                                            && mSelectSexPos < dBean.getGender().size()){
//                                        mSelectData.stream().map(String::valueOf).collect(Collectors.joining(","))
                                        StringBuilder builder = new StringBuilder();
                                        for (String a : mSelectData){
                                            builder.append(a).append(",");
                                        }
                                        String wish = "";
                                        if (mEdSign != null && mEdSign.getText() != null && !TextUtils.isEmpty(mEdSign.getText().toString())){
                                            wish = builder.append(mEdSign.getText().toString()).toString();
                                        }else {
                                            wish = builder.toString();
                                            if (!TextUtils.isEmpty(wish)){
                                                wish = wish.substring(0,wish.length() - 1);
                                            }
                                        }
                                        mSkillBiz.paySkillOrder(wish,dBean.getGender().get(mSelectSexPos),mPriceModel.getSkill_price_id());
                                    }
                                }
                            })
                            .show(getFragmentManager(),"");
                }
                return null;
            });
        }
    }

    private void getOrderPrice(String skill_id,String accompany_type,String skill_unit_id,String level,String unitName,String skillName){
        if (mActivity != null){
            mActivity.showDoing("",null);
        }
        if (mSkillBiz != null){
            mSkillBiz.getOrderPrice(skill_id, accompany_type, skill_unit_id, level,unitName,skillName);
        }
    }

    private void initEditListener(TextView mTvNum) {
        if (mEdSign == null || mTvNum == null) return;
        mEdSign.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                return (event.getKeyCode() == KeyEvent.KEYCODE_ENTER);
            }
        });
        mEdSign.addTextChangedListener(new TextWatcher() {
            private CharSequence temp;
            private int editStart = 0;
            private int editEnd = 0;
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) { temp = s; }
            @Override
            public void afterTextChanged(Editable s) {
                if (mEdSign == null) {
                    return;
                }
                editStart = mEdSign.getSelectionStart();
                editEnd = mEdSign.getSelectionEnd();
                if (mTvNum != null){
                    if (temp.length() <= MAX_COUNT){
                        mTvNum.setText(temp.length() + "/" + MAX_COUNT);
                    }
                }
                if (temp.length() > MAX_COUNT) {
                    try {
                        s.delete(editStart - 1, editEnd);
                        int tempSelection = editStart;
                        mEdSign.setText(s);
                        mEdSign.setSelection(tempSelection);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        });
    }

    private void initExpectRv() {
        if (mActivity != null && rvExpectHer != null){
            rvExpectHer.setLayoutManager(new FlowLayoutManager());
            rvExpectHer.setHasFixedSize(true);
            rvExpectHer.setLayoutManager(new FlowLayoutManager(){
                @Override
                public boolean canScrollVertically() {
                    return false;
                }

                @Override
                public boolean canScrollHorizontally() {
                    return false;
                }
            });
            mAdapter = new CommRecyclerAdapter() {
                @Override
                protected void onBindView(BaseViewHolder holder, int position) {
                    if (position >= mData.size()) return;
                    TextView mTvContent = holder.getView(R.id.mTvContent);
                    mTvContent.setText(mData.get(position));
                    if (mSelectData != null && mSelectData.size() > 0){
                        mTvContent.setSelected(mSelectData.contains(mData.get(position)));
                    }else {
                        mTvContent.setSelected(false);
                    }
                }

                @Override
                protected int getLayoutID(int position) {
                    return R.layout.adapter_skill_now_call_more_item;
                }

                @Override
                public int getItemCount() {
                    return mData.size();
                }
            };
            mAdapter.setOnItemClickListener(new OnItemClickListener() {
                @Override
                public void onItemClick(int position) {
                    if (position < 0 || position >= mData.size()) return;
                    if (mSelectData.contains(mData.get(position))){
                        mSelectData.remove(mData.get(position));
                        if (mAdapter != null){
                            mAdapter.notifyDataSetChanged();
                        }
                    }else {
                        if (mSelectData.size() >= MAX_SELECT){
                            HnToastUtils.showBottomToast("最多选择五个标签~");
                        }else {
                            mSelectData.add(mData.get(position));
                            if (mAdapter != null){
                                mAdapter.notifyDataSetChanged();
                            }
                        }
                    }
                }
            });
            rvExpectHer.setAdapter(mAdapter);
        }
    }

    private Dialog initDialog(View view){
        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(false);
        Window window = dialog.getWindow();
        window.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (mActivity.getWindowManager().getDefaultDisplay().getWidth());
        params.height = HnUtils.dip2px(mActivity,507.0f);
        window.setAttributes(params);
        return dialog;
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "skillNowCallPriceDialog");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }
    }

    private long mClickTime = 0;

    private boolean showCanClickTouch() {
        if ((System.currentTimeMillis() - mClickTime) < 1000) {
            return false;
        } else {
            mClickTime = System.currentTimeMillis();
            return true;
        }
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity==null || mSkillBiz == null) return;
        mActivity.done();
        if (mSkillBiz.SkillOrderReleaseReady.equals(type)){

        }else if (mSkillBiz.SkillOrderGetPrice.equals(type)){
            HnSkillOrderGetPriceModel model = (HnSkillOrderGetPriceModel) obj;
            if (model == null || model.getD() == null){
                return;
            }
            mPriceModel = model.getD();
            if (tvCoinNum != null){
                tvCoinNum.setText(model.getD().getSkill_price() + "");
            }

        }else if (mSkillBiz.SkillOrderPay.equals(type)){
            HnSkillOrderPayResultModel model = (HnSkillOrderPayResultModel) obj;
            if (model == null || model.getD() == null){
                return;
            }
            isPaySuccess = true;
            dismissAllowingStateLoss();
            if (onSkillDialogDismiss != null){
                onSkillDialogDismiss.paySuccess(model.getD());
            }
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity==null || mSkillBiz == null) return;
        mActivity.done();
        if (mSkillBiz.SkillOrderGetPrice.equals(type)){
            if (10084 == code){
                dismissAllowingStateLoss();
                LiveDataBus.INSTANCE.with(BusConstant.Setting.SKILL_EAR_CONFIG_ERROR_FINISH_PAGE).postStickData("0");
            }
        }else if (mSkillBiz.SkillOrderPay.equals(type)){
            if (HnServiceErrorUtil.USER_COIN_NOT_ENOUGH == code && mActivity != null){
                HnRechargeDiamondActivity.luncher(mActivity);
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
        if (!isPaySuccess){
            if (onSkillDialogDismiss != null){
                onSkillDialogDismiss.dismiss();
            }
        }
    }

    private OnSkillDialogDismiss onSkillDialogDismiss;

    public HnSkillNowCallPriceDialog setOnSkillDialogDismiss(OnSkillDialogDismiss onSkillDialogDismiss) {
        this.onSkillDialogDismiss = onSkillDialogDismiss;
        return this;
    }

    public interface OnSkillDialogDismiss{
        void dismiss();
        void paySuccess(HnSkillOrderPayResultModel.DBean model);
    }
}
