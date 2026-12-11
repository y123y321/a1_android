package com.yuyin.live.ui.skill.dialog;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatDialogFragment;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

import com.hn.library.base.BaseActivity;
import com.hn.library.view.wheel.WheelPickView;
import com.hn.library.view.wheel.listener.OnItemSelectedListener;
import com.yuyin.live.R;
import com.yuyin.live.ui.skill.adapter.ArrayWheelAdapter;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;


/**
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnSkillOrderEditTimeDialog extends AppCompatDialogFragment {

    @BindView(R.id.mWheelStartTime)
    WheelPickView mWheelStartTime;
    @BindView(R.id.mWheelEndTime)
    WheelPickView mWheelEndTime;
    private BaseActivity mActivity;
    private static HnSkillOrderEditTimeDialog dialog;
    private List<String> mStartData = new ArrayList<>();
    private List<String> mEndData = new ArrayList<>();

    public static HnSkillOrderEditTimeDialog newInstance() {
        dialog = new HnSkillOrderEditTimeDialog();
        Bundle bundle = new Bundle();
        dialog.setArguments(bundle);
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }
    private Unbinder mUnbinder;
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if(mUnbinder!=null)mUnbinder.unbind();
    }
    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {


        View view = View.inflate(mActivity, R.layout.dialog_skill_order_edit_time, null);
        mUnbinder=  ButterKnife.bind(this, view);

        mWheelStartTime.setCyclic(false);
        mWheelStartTime.setItemsVisibleCount(3);

        mWheelEndTime.setCyclic(false);
        mWheelEndTime.setItemsVisibleCount(3);
        initStartData();
        changeEndData(0);

        mWheelStartTime.setAdapter(new ArrayWheelAdapter(mStartData));
        mWheelEndTime.setAdapter(new ArrayWheelAdapter(mEndData));

        mWheelStartTime.setOnItemSelectedListener(new OnItemSelectedListener() {
            @Override
            public void onItemSelected(int index) {
                changeEndData(index );
                mWheelEndTime.setAdapter(new ArrayWheelAdapter(mEndData));
            }
        });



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

    private void initStartData() {
        mStartData.clear();
        for (int i = 0; i < 24; i++) {
            if (i < 10) {
                mStartData.add("0" + i + ":00");
            } else {
                mStartData.add(i + ":00");
            }
        }
    }

    private void changeEndData(int startPos) {
        mEndData.clear();
        for (int i = startPos + 1; i < 24; i++) {
            if (i < 10) {
                mEndData.add("0" + i + ":00");
            } else {
                mEndData.add(i + ":00");
            }
        }
    }


    public HnSkillOrderEditTimeDialog setOnEditTimeItemClickListener(OnEditTimeItemClickListener listener) {
        this.listener = listener;
        return dialog;
    }

    private OnEditTimeItemClickListener listener;

    public interface OnEditTimeItemClickListener {
        void sureClick(String time);
    }

    @OnClick({R.id.mTvCancel, R.id.mTvSure})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvCancel:
                break;
            case R.id.mTvSure:
                if (listener != null)
                    listener.sureClick(mStartData.get(mWheelStartTime.getCurrentItem()) + "---" + mEndData.get(mWheelEndTime.getCurrentItem()));
                break;
        }
        dismissAllowingStateLoss();
    }


    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "orderTime");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }


}
