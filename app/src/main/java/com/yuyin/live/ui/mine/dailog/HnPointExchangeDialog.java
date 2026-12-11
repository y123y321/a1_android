package com.yuyin.live.ui.mine.dailog;

import android.app.Dialog;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.reslibrarytwo.model.HnTaskDetailModel;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnSignBiz;
import com.yuyin.live.base.dialog.BaseDialogFragment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class HnPointExchangeDialog extends BaseDialogFragment implements View.OnClickListener, BaseRequestStateListener {

    private BaseActivity mActivity;
    private static HnPointExchangeDialog dialog;
    private RecyclerView mRecycler;
    private CommRecyclerAdapter mAdapter;
    private HnSignBiz mSignBiz;
    private List<HnTaskDetailModel.DBean.ExchangeConfig> mData = new ArrayList<>();
    private String mExchangeRule;
    //要扣除的积分数量
    private long deductionNum = 0;

    public static HnPointExchangeDialog newInstance(ArrayList<HnTaskDetailModel.DBean.ExchangeConfig> pointExchangeData, String exchange_rule) {
        dialog = new HnPointExchangeDialog();
        Bundle b = new Bundle();
        b.putParcelableArrayList("data", pointExchangeData);
        b.putString("exchange_rule", exchange_rule);
        dialog.setArguments(b);
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        View view = View.inflate(mActivity, R.layout.popwind_point_exchange, null);
        view.findViewById(R.id.mIvExplain).setOnClickListener(this);

        Bundle data = getArguments();
        if (data != null) {
            mData .addAll( data.getParcelableArrayList("data"));
            mExchangeRule = data.getString("exchange_rule");
        }


        mSignBiz = new HnSignBiz(mActivity);
        mSignBiz.setListener(this);

        mRecycler = view.findViewById(R.id.mRecycler);

        initAdapter();

        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        dialog.setContentView(view);
        Window window = dialog.getWindow();
        window.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (mActivity.getWindowManager().getDefaultDisplay().getWidth());
        window.setAttributes(params);
        return dialog;
    }


    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.mIvExplain:
                if(TextUtils.isEmpty(mExchangeRule))return;
                HnExchangeExplainDialog.newInstance(mExchangeRule).show(getChildFragmentManager(), "exchangeExplain");
                break;
        }
    }

    @Override
    public void requesting() {
        showDoing("", null);
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (getActivity() == null || mSignBiz == null || isHidden()||mActivity==null) return;
        done();
        if (mSignBiz.PointExchange.equals(type)) {
            HnToastUtils.showBottomToast("兑换成功");
            if(mUpdateListener!=null)mUpdateListener.update(deductionNum);


        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (getActivity() == null || mSignBiz == null || isHidden()) return;
        done();
        if (mSignBiz.PointExchange.equals(type)) {
            deductionNum = 0;
            HnToastUtils.showBottomToast(msg);
        }
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "pointExchange");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }
    }

    private void initAdapter() {
        mAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (getActivity() == null || position >= mData.size()) return;
                HnTaskDetailModel.DBean.ExchangeConfig model = mData.get(position);
                ImageView mExchangeIcon = holder.getView(R.id.mExchangeIcon);
                switch (position) {
                    case 1:
                        holder.setTextViewText(R.id.mExchangeTitle, "月亮兑换");
                        mExchangeIcon.setImageResource(R.drawable.icon_moon);
                        break;
                    case 2:

                        holder.setTextViewText(R.id.mExchangeTitle, "太阳兑换");
                        mExchangeIcon.setImageResource(R.drawable.icon_sun);
                        break;
                    case 3:

                        holder.setTextViewText(R.id.mExchangeTitle, "皇冠兑换");
                        mExchangeIcon.setImageResource(R.drawable.icon_crown);
                        break;
                    case 0:
                    default:
                        holder.setTextViewText(R.id.mExchangeTitle, "星星兑换");
                        mExchangeIcon.setImageResource(R.drawable.icon_stars);
                        break;
                }


                TextView mExchangeConsume = holder.getView(R.id.mExchangeConsume);
                mExchangeConsume.setText(String.format(Locale.CHINA, "消耗%d积分", model.getScore()));

                holder.getView(R.id.mTvClick).setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if (getActivity() == null || position >= mData.size() || mSignBiz == null)
                            return;
                        deductionNum = model.getScore();
                        mSignBiz.pointExchange(String.valueOf(model.getStar()));
                    }
                });
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.bbs_adapter_point_exchange_pop;
            }

            @Override
            public int getItemCount() {
                return mData.size();
            }
        };

        mRecycler.setLayoutManager(new HnLinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false));
        mRecycler.setHasFixedSize(true);
        mRecycler.addItemDecoration(new RecyclerView.ItemDecoration() {
            @Override
            public void getItemOffsets(@NonNull Rect outRect, @NonNull View view, @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
                outRect.bottom = HnDimenUtil.dp2px(HnUiUtils.getContext(), 8);
            }
        });
        mRecycler.setAdapter(mAdapter);

    }
    public interface OnUpdateListener {
        void update(long deductionNum);
    }

    private OnUpdateListener mUpdateListener;

    public HnPointExchangeDialog setOnUpdateListener(OnUpdateListener updateListener) {
        this.mUpdateListener = updateListener;
        return this;
    }

}
