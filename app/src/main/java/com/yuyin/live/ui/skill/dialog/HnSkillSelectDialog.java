package com.yuyin.live.ui.skill.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.base.adapter.OnItemClickListener;
import com.hn.library.config.HnConstants;
import com.hn.library.recycler.HnGridLayoutManager;
import com.reslibrarytwo.model.HnSkillLevelModel;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnSkillBiz;
import com.yuyin.live.ui.skill.model.HnSexFilterModel;

import java.util.ArrayList;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;

public class HnSkillSelectDialog extends AppCompatDialogFragment implements BaseRequestStateListener {


    @BindView(R.id.mRecyclerLv)
    RecyclerView mRecyclerLv;
    @BindView(R.id.mRgGender)
    RadioGroup mRgGender;
    @BindView(R.id.mRgOther)
    RadioGroup mRgOther;
    @BindView(R.id.mTvSkillSelectSure)
    TextView mTvSkillSelectSure;

    private String mSelectLv, mSelectSex, mSelectOther;

    private Unbinder mUnbinder;
    private BaseActivity mActivity;
    private static HnSkillSelectDialog dialog;


    private ArrayList<HnSexFilterModel> mLvData = new ArrayList<>();
    private HnSkillBiz mSkillBiz;


    public static HnSkillSelectDialog newInstance(String mSelectSex, String mSelectLv, String mSelectOther) {
        Bundle args = new Bundle();
        args.putString("mSelectSex", mSelectSex);
        args.putString("mSelectLv", mSelectLv);
        args.putString("mSelectOther", mSelectOther);
        dialog = new HnSkillSelectDialog();
        dialog.setArguments(args);
        return dialog;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
        mSkillBiz = new HnSkillBiz(mActivity);
        mSkillBiz.setListener(this);
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        View view = View.inflate(mActivity, R.layout.dialog_skill_select, null);
        mUnbinder = ButterKnife.bind(this, view);

        mSelectSex = getArguments().getString("mSelectSex");
        mSelectLv = getArguments().getString("mSelectLv");
        mSelectOther = getArguments().getString("mSelectOther");

        setSkillLevelData();
        initAdapter();
        mSkillBiz.getSkillLv(new BaseRequestStateListener() {
            @Override
            public void requesting() {

            }

            @Override
            public void requestSuccess(String type, String response, Object obj) {
                if (mActivity == null) return;
                HnSkillLevelModel model = (HnSkillLevelModel) obj;
                mLvData.clear();
                if (model.getD() != null) {
                    for (HnSkillLevelModel.DBean.ListBean bean : model.getD().getList()) {
                        mLvData.add(new HnSexFilterModel(bean.getTechnician_level_level(), bean.getTechnician_level_name(), false));
                    }
                    mLvData.add(new HnSexFilterModel("0", "不限", false));
                    if (mAdapter != null) {
                        mAdapter.notifyDataSetChanged();
                    } else {
                        initAdapter();
                    }

                }
                // setSkillLevelData();
            }

            @Override
            public void requestFail(String type, int code, String msg) {
                if (mActivity == null) return;
                // setSkillLevelData();
            }
        });


        switch (mSelectSex) {
            case HnConstants.ALLSEX:
                mRgGender.check(R.id.mRaGenderAll);
                break;
            case HnConstants.BOY:
                mRgGender.check(R.id.mRaBoy);
                break;
            case HnConstants.GIRL:
                mRgGender.check(R.id.mRaGirl);
                break;

        }
        mRgGender.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                switch (checkedId) {
                    case R.id.mRaGenderAll:
                        mSelectSex = HnConstants.ALLSEX;
                        break;
                    case R.id.mRaBoy:
                        mSelectSex = HnConstants.BOY;
                        break;
                    case R.id.mRaGirl:
                        mSelectSex = HnConstants.GIRL;
                        break;
                }
            }
        });
        switch (mSelectOther) {
            case HnConstants.ALLSEX:
                mRgOther.check(R.id.mRaSelectAll);
                break;
            case HnConstants.FIVE_RESPONSE:
                mRgOther.check(R.id.mRaFiveMinute);
                break;
            case HnConstants.ONLINE:
                mRgOther.check(R.id.mRaOnline);
                break;
        }
        mRgOther.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                switch (checkedId) {
                    case R.id.mRaSelectAll:
                        mSelectOther = HnConstants.ALLSEX;
                        break;
                    case R.id.mRaFiveMinute:
                        mSelectOther = HnConstants.FIVE_RESPONSE;
                        break;
                    case R.id.mRaOnline:
                        mSelectOther = HnConstants.ONLINE;
                        break;
                }
            }
        });


        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        dialog.setContentView(view);
        dialog.setCancelable(true);
        Window window = dialog.getWindow();
        window.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (mActivity.getWindowManager().getDefaultDisplay().getWidth());
//        params.height = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth() * 0.8);
        window.setAttributes(params);
        return dialog;
    }

    private void setSkillLevelData() {
        if (mLvData.size() <= 0) {
            mLvData.add(new HnSexFilterModel("1", "新人", false));
            mLvData.add(new HnSexFilterModel("2", "优质", false));
            mLvData.add(new HnSexFilterModel("3", "镇店", false));
            mLvData.add(new HnSexFilterModel("4", "金牌", false));
            mLvData.add(new HnSexFilterModel("5", "男神/女神", false));
            mLvData.add(new HnSexFilterModel("0", "不限", false));
        }
    }

    private CommRecyclerAdapter mAdapter;

    private void initAdapter() {
        if (mRecyclerLv == null) return;
        mAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (mLvData.get(position).getId().equals("0")) {
                    holder.setTextViewText(R.id.mTvSelectLv, mLvData.get(position).getText());
                } else {
                    holder.setTextViewText(R.id.mTvSelectLv, String.format("Lv%1s%2s", mLvData.get(position).getId(), mLvData.get(position).getText()));
                }
                holder.getView(R.id.mTvSelectLv).setSelected(mLvData.get(position).getId().equals(mSelectLv));
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_skill_select_age_item;
            }

            @Override
            public int getItemCount() {
                return mLvData.size();
            }
        };
        mRecyclerLv.setHasFixedSize(true);
        mRecyclerLv.setLayoutManager(new HnGridLayoutManager(mActivity, 3));
        mRecyclerLv.setAdapter(mAdapter);
        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                if (position >= mLvData.size()) return;
                mSelectLv = mLvData.get(position).getId();
                mAdapter.notifyDataSetChanged();
            }
        });
    }

    @OnClick({R.id.mTvSkillSelectSure})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvSkillSelectSure:
                listener.sureClick(mSelectSex, mSelectLv, mSelectOther);
                dismissAllowingStateLoss();
                break;
        }
    }

//  默认值  private String mSelectLv = "0", mSelectSex = HnConstants.ALLSEX, mSelectOther = HnConstants.ALLSEX;

    public HnSkillSelectDialog setZySkillSelectListener(ZySkillSelectListener listener) {
        this.listener = listener;
        return dialog;
    }

    private ZySkillSelectListener listener;

    public interface ZySkillSelectListener {
        void sureClick(String gender, String lv, String other);
    }


    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "skillSelect");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (mUnbinder != null) mUnbinder.unbind();
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {

    }

    @Override
    public void requestFail(String type, int code, String msg) {

    }
}
