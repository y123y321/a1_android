package com.yuyin.live.ui.skill.dialog.nowcall;

import android.app.Dialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.recycler.FlowLayoutManager;
import com.hn.library.utils.HnToastUtils;
import com.reslibrarytwo.model.HnSkillReadyReleaseOrderModel;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnSkillBiz;
import com.hn.library.ext.ExtKt;

import java.util.ArrayList;
import java.util.List;

/**
 * 一键召唤达人更多要求
 */
public class HnSkillNowCallMoreDialog extends AppCompatDialogFragment implements BaseRequestStateListener {

    private BaseActivity mActivity;
    private static HnSkillNowCallMoreDialog dialog;

    private HnSkillReadyReleaseOrderModel.DBean dBean;
    private HnSkillBiz mSkillBiz;

    private String mSelectSkillId = "";

    private TextView tvSexHint;
    private RecyclerView rvSex;
    private ArrayList<String> mSexList = new ArrayList<>();
    private CommRecyclerAdapter sexAdapter;
    private String mSelectSex = "";

    private TextView tvLevelHint;
    private RecyclerView rvLevel;
    private ArrayList<HnSkillReadyReleaseOrderModel.DBean.LevelBean> mLevelList = new ArrayList<>();
    private CommRecyclerAdapter levelAdapter;
    private HnSkillReadyReleaseOrderModel.DBean.LevelBean mSelectLevel;

    private TextView tvTypeHint;
    private RecyclerView rvType;
    private ArrayList<HnSkillReadyReleaseOrderModel.DBean.SkillBean.SkillAccompanyTypeBean> mTypeList = new ArrayList<>();
    private CommRecyclerAdapter typeAdapter;
    private HnSkillReadyReleaseOrderModel.DBean.SkillBean.SkillAccompanyTypeBean mSelectType;

    private TextView tvTimeHint;
    private RecyclerView rvTime;
    private ArrayList<HnSkillReadyReleaseOrderModel.DBean.SkillBean.SkillUnitBean> mTimeList = new ArrayList<>();
    private CommRecyclerAdapter timeAdapter;
    private HnSkillReadyReleaseOrderModel.DBean.SkillBean.SkillUnitBean mSelectTime;

    private TextView tvSkillProject;
    //选中的
    private int mSelectSkillPos = 0,mSelectSexPos = 0,mSelectLvPos = 0,mSelectTypePos = 0,mSelectTimePos = 0;
    private String mSelectSkillName = "";

    public static HnSkillNowCallMoreDialog newInstance(
            HnSkillReadyReleaseOrderModel.DBean dBean,
            int mSelectSkillPos, int mSelectSexPos, int mSelectLvPos,
            int mSelectTypePos, int mSelectTimePos, String skill_name) {
        dialog = new HnSkillNowCallMoreDialog();
        Bundle bundle=new Bundle();
        bundle.putParcelable("dBean",dBean);
        bundle.putInt("mSelectSkillPos",mSelectSkillPos);
        bundle.putInt("mSelectSexPos",mSelectSexPos);
        bundle.putInt("mSelectLvPos",mSelectLvPos);
        bundle.putInt("mSelectTypePos",mSelectTypePos);
        bundle.putInt("mSelectTimePos",mSelectTimePos);
        bundle.putString("skill_name",skill_name);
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
        if (getArguments() != null){
            dBean = getArguments().getParcelable("dBean");
            mSelectSkillPos = getArguments().getInt("mSelectSkillPos",0);
            mSelectSexPos = getArguments().getInt("mSelectSexPos",0);
            mSelectLvPos = getArguments().getInt("mSelectLvPos",0);
            mSelectTypePos = getArguments().getInt("mSelectTypePos",0);
            mSelectTimePos = getArguments().getInt("mSelectTimePos",0);
            mSelectSkillName = getArguments().getString("skill_name","");
        }
        mSkillBiz = new HnSkillBiz(mActivity);
        mSkillBiz.setListener(this);

        View view = View.inflate(mActivity, R.layout.dialog_skill_now_call_more, null);
        tvSexHint = view.findViewById(R.id.tvSexHint);
        tvLevelHint = view.findViewById(R.id.tvLevelHint);
        tvTypeHint = view.findViewById(R.id.tvTypeHint);
        tvTimeHint = view.findViewById(R.id.tvTimeHint);
        tvSkillProject = view.findViewById(R.id.tvSkillProject);
        ImageView ivCancel = view.findViewById(R.id.ivCancel);
        if (ivCancel != null){
            ExtKt.onClick(ivCancel,1000,imageView -> {
                dismissAllowingStateLoss();
                return null;
            });
        }

        rvSex = view.findViewById(R.id.rvSex);
        initRvSex();

        rvLevel = view.findViewById(R.id.rvLevel);
        initRvLevel();

        rvType = view.findViewById(R.id.rvType);
        initRvType();

        rvTime = view.findViewById(R.id.rvTime);
        initRvTime();

        if (dBean == null){
            mSkillBiz.readyReleaseOrder();
        }else {
            updatePageData(dBean);
        }
        RelativeLayout rlSkillPro = view.findViewById(R.id.rlSkillPro);
        if (rlSkillPro != null){
            ExtKt.onClick(rlSkillPro,1000,relativeLayout -> {
                if (dBean != null){
                    HnSkillNowCallChooseSkillDialog.newInstance(dBean.getSkill(),mSelectSkillPos).setOnItemClickListener(new HnSkillNowCallChooseSkillDialog.OnItemClickListener() {
                        @Override
                        public void sureClick(int position) {
                            if (dBean == null || dBean.getSkill() == null || position >= dBean.getSkill().size()) return;
                            mSelectSkillPos = position;
                            updateTypeData(dBean.getSkill().get(position).getSkill_accompany_type(),0);
                            updateTimeData(dBean.getSkill().get(position).getSkill_unit(),0);
                            mSelectSkillId = dBean.getSkill().get(position).getSkill_id();
                            if (tvSkillProject != null){
                                tvSkillProject.setText(dBean.getSkill().get(position).getSkill_name());
                            }
                            mSelectSkillName = dBean.getSkill().get(position).getSkill_name();
                        }
                    }).show(mActivity.getSupportFragmentManager(), "");
                }
                return null;
            });
        }

        TextView tvSure = view.findViewById(R.id.tvSure);
        if (tvSure != null){
            ExtKt.onClick(tvSure,1000,textView -> {
                dismissAllowingStateLoss();
                if (onSelectListener != null){
                    onSelectListener.onSelect(
                            mSelectSkillId,
                            mSelectType.getId(),
                            mSelectTime.getSkill_unit_id(),
                            mSelectLevel.getTechnician_level_level(),mSelectTime.getSkill_unit_name(),mSelectSkillName,
                            mSelectSkillPos,mSelectSexPos,mSelectLvPos,mSelectTypePos,mSelectTimePos
                    );
                }
                return null;
            });
        }

        return initDialog(view);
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

    private void updatePageData(HnSkillReadyReleaseOrderModel.DBean dBean) {
        if (dBean == null) return;
        if (mSexList != null
                && sexAdapter != null
                && dBean.getGender() != null
                && dBean.getGender().size() > 0
                && mSelectSexPos < dBean.getGender().size()){
            mSexList.clear();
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
                && dBean.getLevel().size() > 0
                && mSelectLvPos < dBean.getLevel().size()){
            mLevelList.clear();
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
            updateTypeData(dBean.getSkill().get(mSelectSkillPos).getSkill_accompany_type(),mSelectTypePos);
            updateTimeData(dBean.getSkill().get(mSelectSkillPos).getSkill_unit(),mSelectTimePos);
            if (tvSkillProject != null){
                tvSkillProject.setText(dBean.getSkill().get(mSelectSkillPos).getSkill_name());
            }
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

    private void updateTypeData(List<HnSkillReadyReleaseOrderModel.DBean.SkillBean.SkillAccompanyTypeBean> skill_accompany_type,int pos) {
        if (mTypeList != null
                && typeAdapter != null
                && skill_accompany_type != null
                && skill_accompany_type.size() > 0
                && pos < skill_accompany_type.size()){
            mTypeList.clear();
            mSelectType = skill_accompany_type.get(pos);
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

    private void updateTimeData(List<HnSkillReadyReleaseOrderModel.DBean.SkillBean.SkillUnitBean> skill_unit,int pos){
        if (mTimeList != null
                && timeAdapter != null
                && skill_unit != null
                && skill_unit.size() > 0
                && pos < skill_unit.size()){
            mTimeList.clear();
            mSelectTime = skill_unit.get(pos);
            mTimeList.addAll(skill_unit);
            timeAdapter.notifyDataSetChanged();
            setTimeVisible(true);
        }else {
            setTimeVisible(false);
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
                if (position >= mLevelList.size()) return;
                mSelectLvPos= position;
                mSelectLevel = mLevelList.get(position);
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
                if (position >= mSexList.size()) return;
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


    private Dialog initDialog(View view){
        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        dialog.setContentView(view);
        Window window = dialog.getWindow();
        window.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (mActivity.getWindowManager().getDefaultDisplay().getWidth());
//        params.height = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth() * 0.8);
        window.setAttributes(params);
        return dialog;
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "skillNowCallMoreDialog");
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
      if (mSkillBiz.SkillOrderReleaseReady.equals(type)){
          HnSkillReadyReleaseOrderModel model = (HnSkillReadyReleaseOrderModel) obj;
          if (model == null || model.getD() == null){
              return;
          }
          updatePageData(model.getD());
      }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity==null || mSkillBiz == null) return;
        if (!TextUtils.isEmpty(msg)){
            HnToastUtils.showBottomToast(msg);
        }
    }

    private OnSelectListener onSelectListener;

    public HnSkillNowCallMoreDialog setOnSelectListener(OnSelectListener onSelectListener) {
        this.onSelectListener = onSelectListener;
        return this;
    }

    public interface OnSelectListener{
        void onSelect(
                String skill_id,String accompany_type,String skill_unit_id,
                String level,String skill_unit_name,String skill_name,
                int mSelectSkillPos,int mSelectSexPos,int mSelectLvPos,int mSelectTypePos,int mSelectTimePos);
    }
}
