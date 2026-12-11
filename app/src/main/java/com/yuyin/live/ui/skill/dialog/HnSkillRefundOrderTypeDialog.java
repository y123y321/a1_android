package com.yuyin.live.ui.skill.dialog;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.view.edit.HnSkinTextView;
import com.yuyin.live.R;


/**
 * 下单选择优惠券
 * Version:  1.0.0
 */

public class HnSkillRefundOrderTypeDialog extends AppCompatDialogFragment {

    private BaseActivity mActivity;
    private static HnSkillRefundOrderTypeDialog dialog;
    private CommRecyclerAdapter mAdapter;


    private boolean isAll = true;

    public static HnSkillRefundOrderTypeDialog newInstance(boolean all) {
        dialog = new HnSkillRefundOrderTypeDialog();
        Bundle bundle = new Bundle();
        bundle.putBoolean("isAll", all);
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
        isAll = getArguments().getBoolean("isAll", true);
        View view = View.inflate(mActivity, R.layout.dialog_skill_select_order_num, null);
        TextView mTvTitle = view.findViewById(R.id.mTvTitle);
        mTvTitle.setText("退款类型");
        RecyclerView mRecycler = view.findViewById(R.id.mRecycler);
        mRecycler.setHasFixedSize(true);
        mRecycler.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false));
        mAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                HnSkinTextView mTvDiscounts = holder.getView(R.id.mTvDiscounts);
                if (position == 0) {
                    mTvDiscounts.setText(R.string.full_refund);
                } else {
                    mTvDiscounts.setText(R.string.rebates);
                }
                if (isAll) {
                    if (position == 0)
                        mTvDiscounts.setRightDrawable(R.drawable.icon_room_tip_nomal_check);
                    else
                        mTvDiscounts.setRightDrawable(0);
                } else {
                    if (position == 0)
                        mTvDiscounts.setRightDrawable(0);
                    else
                        mTvDiscounts.setRightDrawable(R.drawable.icon_room_tip_nomal_check);
                }

            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_skill_order_discounts;
            }

            @Override
            public int getItemCount() {
                return 2;
            }
        };
        mRecycler.setAdapter(mAdapter);
        mAdapter.setOnItemClickListener(new com.hn.library.base.adapter.OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                if (listener != null) {
                    listener.sureClick(position == 0 ? true : false);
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


    public HnSkillRefundOrderTypeDialog setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
        return dialog;
    }

    private OnItemClickListener listener;


    public interface OnItemClickListener {
        void sureClick(boolean all);
    }


    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "refundType");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }


}
