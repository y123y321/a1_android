package com.yuyin.live.ui.skill.dialog;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.base.adapter.OnItemClickListener;
import com.yuyin.live.R;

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

public class HnSkillOrderEditWeekDialog extends AppCompatDialogFragment {

    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mTvHint)
    TextView mTvHint;
    @BindView(R.id.mTvTitle)
    TextView mTvTitle;
    private BaseActivity mActivity;
    private static HnSkillOrderEditWeekDialog dialog;
    private CommRecyclerAdapter mAdapter;
    private List<String> mData = new ArrayList<>();

    public static HnSkillOrderEditWeekDialog newInstance() {
        dialog = new HnSkillOrderEditWeekDialog();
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


        View view = View.inflate(mActivity, R.layout.dialog_skill_edit_price, null);
        mUnbinder= ButterKnife.bind(this, view);
        mTvHint.setText(R.string.please_select_one);
        mTvTitle.setText(R.string.set_order_receiving_week);
        mRecycler.setHasFixedSize(true);
        mRecycler.setLayoutManager(new GridLayoutManager(mActivity, 3));
        initAdapter();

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

    private void initAdapter() {
        mData.add("周一");
        mData.add("周二");
        mData.add("周三");
        mData.add("周四");
        mData.add("周五");
        mData.add("周六");
        mData.add("周日");
        mAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                TextView mTvWeek = holder.getView(R.id.mTvWeek);
                /*if (mSelectItem == position) {
                    mTvWeek.setBackgroundResource(R.drawable.shape_main_max);
                    mTvWeek.setTextColor(ContextCompat.getColor(mActivity,R.color.comm_text_color_white));
                } else {
                    mTvWeek.setBackgroundResource(R.drawable.shape_white_stork_ccc_max);
                    mTvWeek.setTextColor(ContextCompat.getColor(mActivity,R.color.comm_text_color_black_hs));
                }*/
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_select_skill_order_week;
            }

            @Override
            public int getItemCount() {
                return mData.size();
            }
        };
        mRecycler.setAdapter(mAdapter);
        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(int position) {

            }
        });
    }


    public HnSkillOrderEditWeekDialog setOnEditWeekItemClickListener(OnEditWeekItemClickListener listener) {
        this.listener = listener;
        return dialog;
    }

    private OnEditWeekItemClickListener listener;

    public interface OnEditWeekItemClickListener {
        void sureClick(String week);
    }

    @OnClick({R.id.mTvCancel, R.id.mTvSure})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvCancel:
                break;
            case R.id.mTvSure:
                if (listener != null)
                    listener.sureClick("25");
                break;
        }
        dismissAllowingStateLoss();
    }


    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "orderWeek");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }


}
