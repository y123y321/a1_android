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
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.base.adapter.OnItemClickListener;
import com.hn.library.control.HnAppConfigUtil;
import com.reslibrarytwo.model.HnMySkillDetailModel;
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

public class HnSkillEditPriceDialog extends AppCompatDialogFragment {

    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    private BaseActivity mActivity;
    private static HnSkillEditPriceDialog dialog;
    private CommRecyclerAdapter mAdapter;
    private List<HnMySkillDetailModel.DBean.SkillPriceListBean> mData = new ArrayList<>();
    private String mSelectPrice = "0", mUnitPrice;

    public static HnSkillEditPriceDialog newInstance(ArrayList<HnMySkillDetailModel.DBean.SkillPriceListBean> prices, String price, String unitPrice) {
        dialog = new HnSkillEditPriceDialog();
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("data", prices);
        bundle.putString("price", price);
        bundle.putString("unitPrice", unitPrice);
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
        mData.clear();
        mData.addAll(getArguments().getParcelableArrayList("data"));
        mSelectPrice = getArguments().getString("price");
        mUnitPrice = getArguments().getString("unitPrice");

        View view = View.inflate(mActivity, R.layout.dialog_skill_edit_price, null);
        mUnbinder= ButterKnife.bind(this, view);
        mRecycler.setHasFixedSize(true);
        mRecycler.setLayoutManager(new GridLayoutManager(mActivity, 2));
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
        mAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mData.size()) return;
                TextView mTvPrice = holder.getView(R.id.mTvPrice);
                mTvPrice.setText(mData.get(position).getSkill_price() + HnAppConfigUtil.getDiamondName() + "/" + mUnitPrice);
                if (mSelectPrice.equals(mData.get(position).getSkill_price())) {
                    mTvPrice.setBackgroundResource(R.drawable.shape_main_max);
                    mTvPrice.setTextColor(ContextCompat.getColor(mActivity, R.color.comm_text_color_white));
                } else {
                    mTvPrice.setBackgroundResource(R.drawable.shape_white_stork_ccc_max);
                    mTvPrice.setTextColor(ContextCompat.getColor(mActivity, R.color.comm_text_color_black_hs));
                }
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_select_skill_price;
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
                if (position >= mData.size()) return;
                mSelectPrice = mData.get(position).getSkill_price();
                mAdapter.notifyDataSetChanged();
            }
        });
    }


    public HnSkillEditPriceDialog setOnEditPriceItemClickListener(OnEditPriceItemClickListener listener) {
        this.listener = listener;
        return dialog;
    }

    private OnEditPriceItemClickListener listener;

    public interface OnEditPriceItemClickListener {
        void sureClick(String price);
    }

    @OnClick({R.id.mTvCancel, R.id.mTvSure})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvCancel:
                break;
            case R.id.mTvSure:
                if (listener != null)
                    listener.sureClick(mSelectPrice);
                break;
        }
        dismissAllowingStateLoss();
    }


    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "editPrice");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }


}
