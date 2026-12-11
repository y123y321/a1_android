package com.yuyin.live.ui.skill.dialog;

import android.app.Dialog;
import android.os.Bundle;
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
import com.yuyin.live.ui.skill.adapter.HnSkillQuestionAdapter;

import java.util.ArrayList;


/**
 * 确认订单弹窗
 */
public class HnSkillQuestionDialog extends AppCompatDialogFragment {

    private static HnSkillQuestionDialog sDialog;
    private BaseActivity mActivity;

    public static HnSkillQuestionDialog newInstance(ArrayList<HnSkillLevelSuperData.DBean.RuleBean> bean) {
        Bundle args = new Bundle();
        if (sDialog == null){
            sDialog = new HnSkillQuestionDialog();
        }
        args.putParcelableArrayList("bean", bean);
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
        View view = View.inflate(mActivity, R.layout.dialog_skill_question, null);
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
        HnSkillQuestionAdapter adapter = new HnSkillQuestionAdapter();
        rvQuestion.setAdapter(adapter);
        ArrayList<HnSkillLevelSuperData.DBean.RuleBean> list = getArguments().getParcelableArrayList("bean");
        if (list == null){
            list = new ArrayList<>();
        }

//        HnSkillLevelSuperData.DBean.RuleBean bean = new HnSkillLevelSuperData.DBean.RuleBean();
//        bean.setText("123");
//        bean.setTitle("456");
//        list.clear();
//        list.add(bean);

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
            super.show(manager, "skillQuestionDialog");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }
}
