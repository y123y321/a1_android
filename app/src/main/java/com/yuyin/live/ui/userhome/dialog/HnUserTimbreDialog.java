package com.yuyin.live.ui.userhome.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.control.HnUserControl;
import com.hn.library.recycler.FlowLayoutManager;
import com.hn.library.recycler.HnSpacesFlowDecoration;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnToastUtils;
import com.reslibrarytwo.bean.HnUserInfoSelectBean;
import com.reslibrarytwo.model.HnProfileSelectModel;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnEditBiz;

import java.util.ArrayList;
import java.util.List;

/**
 * 选择音色
 */
public class HnUserTimbreDialog extends DialogFragment implements BaseRequestStateListener {

    private BaseActivity mActivity;
    private HnEditBiz mEditBiz;

    private List<HnUserInfoSelectBean> mData = new ArrayList<>();
    private List<HnUserInfoSelectBean> mSelectData = new ArrayList<>();
    private List<String> mSelectContent = new ArrayList<>();
    private CommRecyclerAdapter mAdapter;

    private String mHaveContent;
    private TextView tvSave;


    public static HnUserTimbreDialog newInstance(String name) {
        HnUserTimbreDialog dialog = new HnUserTimbreDialog();
        Bundle bundle = new Bundle();
        bundle.putString("name",name);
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
        mEditBiz = new HnEditBiz(mActivity);
        mEditBiz.setListener(this);

        View rootView = View.inflate(mActivity, R.layout.dialog_edit_user_timbre, null);
        RecyclerView rvJob = rootView.findViewById(R.id.rvJob);
        if (getArguments() != null){
            mHaveContent = getArguments().getString("name","");
        }
        rootView.findViewById(R.id.ivCancel).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismissAllowingStateLoss();
            }
        });
        tvSave = rootView.findViewById(R.id.tvSave);
        if (!TextUtils.isEmpty(HnUserControl.getInstance().getUserSoundType())){
            tvSave.setBackgroundResource(R.drawable.shape_main_max_radius_20);
        }else {
            tvSave.setBackgroundResource(R.drawable.shape_ac_max_radius_20);
        }
        initRvJob(rvJob);

        return initDialog(rootView);
    }

    private void initRvJob(RecyclerView rvJob) {
        if (rvJob != null && mActivity != null){
            rvJob.addItemDecoration(new HnSpacesFlowDecoration(HnDimenUtil.dp2px(getActivity(), 16),
                    HnDimenUtil.dp2px(getActivity(), 16)));
            rvJob.setLayoutManager(new FlowLayoutManager());
            rvJob.setHasFixedSize(true);
            mAdapter = new CommRecyclerAdapter() {
                @Override
                protected void onBindView(BaseViewHolder holder, final int position) {
                    if (mData == null || position >= mData.size()) return;
                    TextView mTvContent = holder.getView(R.id.mTvContent);
                    mTvContent.setText(mData.get(position).getContent());
                    mTvContent.setSelected(mData.get(position).isChoose());
                    mTvContent.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            if (mData.get(position).isChoose()) {
                                mSelectData.clear();
                                mData.get(position).setChoose(false);
                                if (tvSave != null){
                                    tvSave.setBackgroundResource(R.drawable.shape_ac_max_radius_20);
                                }
                            } else {
                                for (int i = 0; i < mData.size(); i++) {
                                    mData.get(i).setChoose(false);
                                }
                                mSelectData.clear();
                                mSelectData.add(mData.get(position));
                                mData.get(position).setChoose(true);
                                if (tvSave != null){
                                    tvSave.setBackgroundResource(R.drawable.shape_main_max_radius_20);
                                }
                            }
                            notifyDataSetChanged();
                        }
                    });
                }

                @Override
                protected int getLayoutID(int position) {
                    return R.layout.adapter_user_timbre_select;
                }

                @Override
                public int getItemCount() {
                    return mData.size();
                }
            };
            rvJob.setAdapter(mAdapter);
            mEditBiz.editUserSelectProfile("user_sound_type");
        }
    }

    private Dialog initDialog(View view){
        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(true);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width = mActivity.getWindowManager().getDefaultDisplay().getWidth();
//        params.height = HnUtils.dip2px(mActivity,250.0f);
        alertWindow.setAttributes(params);
        return dialog;
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "editJobDialog");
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
        if (mActivity == null || mActivity.isFinishing() || mEditBiz == null) return;
        if (mEditBiz.ProfileSelect.equals(type)) {
            HnProfileSelectModel model = (HnProfileSelectModel) obj;
            if (model.getD() != null && !TextUtils.isEmpty(model.getD().getSelect())) {
                String[] split = model.getD().getSelect().split(",");
                mData.clear();
                for (int i = 0; i < split.length; i++) {
                    if (!TextUtils.isEmpty(HnUserControl.getInstance().getUserSoundType())){
                        if (HnUserControl.getInstance().getUserSoundType().equals(split[i])){
                            mData.add(new HnUserInfoSelectBean(split[i], true));
                        }else {
                            mData.add(new HnUserInfoSelectBean(split[i], false));
                        }
                    }else {
                        mData.add(new HnUserInfoSelectBean(split[i], false));
                    }
                }
                if (!TextUtils.isEmpty(mHaveContent)) {
                    String[] mHaveContentSplit = mHaveContent.split(",");
                    for (int i = 0; i < mHaveContentSplit.length; i++) {
                        for (int j = 0; j < mData.size(); j++) {
                            if (mHaveContentSplit[i].equals(mData.get(j).getContent())) {
                                mData.get(j).setChoose(true);
                                mSelectData.add(mData.get(j));
                            }
                        }
                    }
                }
                if (mAdapter != null) mAdapter.notifyDataSetChanged();
            }
            if (tvSave != null){
                tvSave.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if (mEditBiz != null && mSelectData != null){
                            if (mSelectData.size() > 0){
                                mEditBiz.updateSoundType(mSelectData.get(0).getContent());
                            }else {
                                HnToastUtils.showBottomToast("请选择您的音色~");
                            }
                        }
                    }
                });
            }
        } else if (mEditBiz.EditSoundType.equals(type)) {
            HnToastUtils.showBottomToast("保存成功！");
            HnUserControl.getInstance().setUserSoundType(response);
            if (onSaveNameListener != null){
                onSaveNameListener.onSaveName(response);
            }
            dismissAllowingStateLoss();
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mActivity.isFinishing() || mEditBiz == null) return;
        if (!TextUtils.isEmpty(msg)){
            HnToastUtils.showBottomToast(msg);
        }
    }

    public interface OnSaveNameListener{
        void onSaveName(String name);
    }
    private OnSaveNameListener onSaveNameListener;

    public HnUserTimbreDialog setOnSaveNameListener(OnSaveNameListener onSaveNameListener) {
        this.onSaveNameListener = onSaveNameListener;
        return this;
    }
}
