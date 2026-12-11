package com.yuyin.live.ui.skill.dialog;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.core.content.ContextCompat;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

import com.coorchice.library.SuperTextView;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.yuyin.live.R;


/**
 * 下单选择优惠券
 * Version:  1.0.0
 */

public class HnSkillSelectOrderNumDialog extends AppCompatDialogFragment {

    private BaseActivity mActivity;
    private static HnSkillSelectOrderNumDialog dialog;
    private CommRecyclerAdapter mAdapter;


    private int mAllNum, mFinishNum;

    public static HnSkillSelectOrderNumDialog newInstance(int allNum, int finishNum) {
        dialog = new HnSkillSelectOrderNumDialog();
        Bundle bundle = new Bundle();
        bundle.putInt("allNum", allNum);
        bundle.putInt("finishNum", finishNum);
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
        mAllNum = getArguments().getInt("allNum", 0);
        mFinishNum = getArguments().getInt("finishNum", 0);
        View view = View.inflate(mActivity, R.layout.dialog_skill_select_order_num, null);
        RecyclerView mRecycler = view.findViewById(R.id.mRecycler);
        mRecycler.setHasFixedSize(true);
        mRecycler.setLayoutManager(new GridLayoutManager(mActivity, 5));
        mAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                SuperTextView mTvNum=holder.getView(R.id.mTvNum);
                mTvNum.setText(position+"");
                if(mFinishNum==position){
                    mTvNum.setSolid(ContextCompat.getColor(mActivity,R.color.main_color_theme));
                    mTvNum.setStrokeColor(ContextCompat.getColor(mActivity,R.color.main_color_theme));
                    mTvNum.setTextColor(ContextCompat.getColor(mActivity,R.color.comm_text_color_white));
                }else {
                    mTvNum.setSolid(ContextCompat.getColor(mActivity,R.color.main_item_bg));
                    mTvNum.setStrokeColor(ContextCompat.getColor(mActivity,R.color.comm_text_color_black_ss));
                    mTvNum.setTextColor(ContextCompat.getColor(mActivity,R.color.comm_text_color_black_hs));
                }

            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_skill_select_order_num;
            }

            @Override
            public int getItemCount() {
                return mAllNum+1;
            }
        };
        mRecycler.setAdapter(mAdapter);
        mAdapter.setOnItemClickListener(new com.hn.library.base.adapter.OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                if (listener != null) {
                    listener.sureClick(position);
                }
                dismiss();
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


    public HnSkillSelectOrderNumDialog setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
        return dialog;
    }

    private OnItemClickListener listener;


    public interface OnItemClickListener {
        void sureClick(int num);
    }


    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "orderSelectNum");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }


}
