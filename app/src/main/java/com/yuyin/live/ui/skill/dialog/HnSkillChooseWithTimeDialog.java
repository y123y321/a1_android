package com.yuyin.live.ui.skill.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnToastUtils;
import com.reslibrarytwo.model.HnSkillTypeConfigModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.skill.adapter.HnSkillChooseTimeAdapter;
import com.yuyin.live.biz.HnSkillBiz;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;


/**
 * 选择可接单时长弹窗
 */
public class HnSkillChooseWithTimeDialog extends AppCompatDialogFragment {


    private BaseActivity mActivity;

    private HnSkillChooseTimeAdapter mAdapter;
    private HnSkillBiz mSkillBiz;

    private String skillId;//技能id
    private String id;//0=文字+语音条，1=连麦
    private List<HnSkillTypeConfigModel.DBean.ListBean.AccompanyDurationBean> beans = new ArrayList<>();

    public static HnSkillChooseWithTimeDialog newInstance(
            ArrayList<HnSkillTypeConfigModel.DBean.ListBean.AccompanyDurationBean> beans,
            String skillId, String id) {
        Bundle args = new Bundle();
        HnSkillChooseWithTimeDialog  sDialog = new HnSkillChooseWithTimeDialog();
        args.putSerializable("bean",  beans);
        args.putString("skillId",skillId);
        args.putString("id",id);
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
        if (getArguments() == null){
            dismissAllowingStateLoss();
        }
        skillId = getArguments().getString("skillId");
        id = getArguments().getString("id");
        beans.clear();
        beans.addAll((Collection<? extends HnSkillTypeConfigModel.DBean.ListBean.AccompanyDurationBean>) getArguments().getSerializable("bean"));
        mSkillBiz = new HnSkillBiz(mActivity);
        View view = View.inflate(mActivity, R.layout.dialog_skill_choose_with_time, null);
        initListener(view);
        RecyclerView rvChooseTime = view.findViewById(R.id.rvChooseTime);
        initRv(rvChooseTime);
        return initDialog(view);
    }

    private void initRv(RecyclerView rvChooseTime) {
        if (rvChooseTime != null && mActivity != null){
            rvChooseTime.setHasFixedSize(true);
            rvChooseTime.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL,false));
            mAdapter = new HnSkillChooseTimeAdapter(beans);
            mAdapter.setOnItemClickListener(new OnItemClickListener() {
                @Override
                public void onItemClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                    if (mAdapter == null || position >= mAdapter.getData().size() || mSkillBiz == null) return;
                    if ("Y".equals(mAdapter.getData().get(position).getSelected())){
                        mAdapter.getData().get(position).setSelected("N");
                    }else {
                        mAdapter.getData().get(position).setSelected("Y");
                    }
                    mAdapter.notifyItemChanged(position);
                }
            });
            rvChooseTime.setAdapter(mAdapter);
        }
    }

    private void initListener(View view) {
        view.findViewById(R.id.ivClose).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismissAllowingStateLoss();
            }
        });
        view.findViewById(R.id.tvSave).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mAdapter == null || skillId == null) return;
                StringBuilder sb = new StringBuilder();
                for (int i = 0;i < mAdapter.getData().size();i++){
                    if ("N".equals(mAdapter.getData().get(i).getSelected())){
                        sb.append(mAdapter.getData().get(i).getSkill_unit_id()).append(",");
                    }
                }
                try {
                    if (!TextUtils.isEmpty(sb.toString())){
                        List<String> list = Arrays.asList(sb.toString().split(","));
                        if (list.size() == mAdapter.getData().size()){
                            HnToastUtils.showBottomToast("至少选择一种陪伴方式！");
                            return;
                        }
                    }
                }catch (Exception e){
                    HnToastUtils.showBottomToast("程序开小差了，请稍后再试~");
                    return;
                }
//                if (TextUtils.isEmpty(sb.toString())){
//                    HnToastUtils.showBottomToast("至少选择一种陪伴方式！");
//                    return;
//                }
                mSkillBiz.changeSkillTypeConfig(
                        skillId,
                        id,
                        TextUtils.isEmpty(sb.toString()) ? "" : sb.toString().substring(0, sb.toString().length() - 1),
                        new BaseRequestStateListener() {
                            @Override
                            public void requesting() { }
                            @Override
                            public void requestSuccess(String type, String response, Object obj) {
                                if (mActivity == null || mActivity.isFinishing()) return;
                                HnToastUtils.showBottomToast("保存成功！");
                                dismissAllowingStateLoss();
                            }

                            @Override
                            public void requestFail(String type, int code, String msg) {
                                if (mActivity == null || mActivity.isFinishing()) return;
                                if (!TextUtils.isEmpty(msg)){
                                    HnToastUtils.showBottomToast(msg);
                                }
                            }
                        }
                );
            }
        });
    }

    private Dialog initDialog(View view){
        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        dialog.setContentView(view);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width = mActivity.getWindowManager().getDefaultDisplay().getWidth();
//        params.height = (int) (mActivity.getWindowManager().getDefaultDisplay().getHeight() * 0.8);
        alertWindow.setAttributes(params);
        return dialog;
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "skillChooseTimeDialog");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }
    }

    @Override
    public void onDismiss(@NonNull DialogInterface dialog) {
        super.onDismiss(dialog);
        if (listener != null){
            listener.dismiss();
        }
    }

    private OnChooseDismissListener listener;
    public HnSkillChooseWithTimeDialog setListener(OnChooseDismissListener listener) {
        this.listener = listener;
        return this;
    }
    public interface OnChooseDismissListener{
        void dismiss();
    }
}
