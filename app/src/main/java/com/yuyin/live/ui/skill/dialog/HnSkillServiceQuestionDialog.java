package com.yuyin.live.ui.skill.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;

import com.hn.library.base.BaseActivity;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.reslibrarytwo.model.HnSkillLevelSuperData;
import com.yuyin.live.R;
import com.yuyin.live.ui.skill.adapter.HnSkillLevelQuestionAdapter;

import java.util.ArrayList;
import java.util.List;


/**
 * 确认订单弹窗
 */
public class HnSkillServiceQuestionDialog extends AppCompatDialogFragment {

    private static HnSkillServiceQuestionDialog sDialog;
    private BaseActivity mActivity;

    public static HnSkillServiceQuestionDialog newInstance(List<HnSkillLevelSuperData.DBean.UpgradeTaskListBean> bean) {
        Bundle args = new Bundle();
        if (sDialog == null){
            sDialog = new HnSkillServiceQuestionDialog();
        }
        args.putParcelableArrayList("bean", (ArrayList<? extends Parcelable>) bean);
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
        View view = View.inflate(mActivity, R.layout.dialog_skill_service_question, null);
        view.findViewById(R.id.ivClose).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismissAllowingStateLoss();
            }
        });
        view.findViewById(R.id.v1).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismissAllowingStateLoss();
            }
        });
        view.findViewById(R.id.v2).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismissAllowingStateLoss();
            }
        });
        RecyclerView rvQuestion = view.findViewById(R.id.rvQuestion);
        rvQuestion.setHasFixedSize(true);
        rvQuestion.setLayoutManager(new HnLinearLayoutManager(mActivity, HnLinearLayoutManager.VERTICAL,false));
        HnSkillLevelQuestionAdapter adapter = new HnSkillLevelQuestionAdapter();
        rvQuestion.setAdapter(adapter);
        ArrayList<HnSkillLevelSuperData.DBean.UpgradeTaskListBean> list = getArguments().getParcelableArrayList("bean");
        if (list == null){
            list = new ArrayList<>();
        }
        adapter.setNewInstance(list);
        return initDialog(view);
    }

    private Dialog initDialog(View view){
        Dialog dialog = new Dialog(mActivity, R.style.PXCenterDialog);
        dialog.setContentView(view);
        Window alertWindow = dialog.getWindow();
        alertWindow.setGravity(Gravity.CENTER);
        WindowManager.LayoutParams params = alertWindow.getAttributes();
        params.width = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth() * 0.8);
//        params.height = (int) (mActivity.getWindowManager().getDefaultDisplay().getHeight() * 0.8);
        alertWindow.setAttributes(params);
        return dialog;
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "skillLevelQuestionDialog");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }
}
