package com.yuyin.live.ui.level.activity;

import android.os.Bundle;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;

import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUserControl;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.utils.HnLevelUtil;
import com.reslibrarytwo.model.HnRichLevelModel;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnLevelBiz;
import com.yuyin.live.ui.level.dialog.HnMyLevelExplanCharmDialog;
import com.hn.library.ext.ExtKt;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/**
 * 魅力等级
 */

public class HnMyCharmActivity extends HnViewPagerBaseFragment implements BaseRequestStateListener {
    @BindView(R.id.mTvName)
    TextView mTvName;
    @BindView(R.id.mIvLvLeft)
    ImageView mIvLvLeft;
    @BindView(R.id.mSeekBar)
    SeekBar mSeekBar;
    @BindView(R.id.mIvLvRight)
    ImageView mIvLvRight;
    @BindView(R.id.mTvNeed)
    TextView mTvNeed;
    @BindView(R.id.mIvImg)
    FrescoImageView mIvImg;
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mLoading)
    HnLoadingLayout mLoading;
    @BindView(R.id.reLevel)
    RelativeLayout reLevel;


    @BindView(R.id.mIvLevel)
    ImageView mIvLevel;


    private HnLevelBiz mLevelBiz;
    private HnRichLevelModel.DBean mBean;
    private CommRecyclerAdapter mAdapter;
    private List<HnRichLevelModel.DBean.IconRuleBean> mData = new ArrayList<>();
    private String mCharmRule = "";

    @Override
    public int getContentViewId() {
        return R.layout.activity_my_charm;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mLevelBiz = new HnLevelBiz(mActivity);
        mLevelBiz.setListener(this);
        mLoading.setEmptyText(HnUiUtils.getString(R.string.now_no_open));
        mLoading.setLoadViewState(HnLoadingLayout.Loading, mLoading);
        mTvName.setText(HnUserControl.getInstance().getUserName());
        FrescoExtKt.setControllerDefUrlNoPlace(mIvImg, HnUserControl.getInstance().getUserAvatar());
        initAdapter();
        mSeekBar.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        });

        getChildFragmentManager()
                .beginTransaction()
                .replace(R.id.frameExplain,HnLevelExplainActivity.luncher(false))
                .commitAllowingStateLoss();

        if (mIvLevel != null){
            ExtKt.onClick(mIvLevel, 1000, new Function1<ImageView, Unit>() {
                @Override
                public Unit invoke(ImageView imageView) {
                    if (!TextUtils.isEmpty(mCharmRule)){
                        HnMyLevelExplanCharmDialog.newInstance(mCharmRule)
                                .show(getChildFragmentManager(),"");
                    }
                    return null;
                }
            });
        }


    }

    @Override
    public void fetchData() {
        mLevelBiz.getCharmLevel();
    }

    private void initAdapter() {
        mAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mData.size()) return;
                TextView mTvAllPrice = holder.getView(R.id.mTvTitle);
                mTvAllPrice.setText(mData.get(position).getTitle());
                if (position == mData.size() - 1){
                    FrescoExtKt.setControllerDefRes( holder.getView(R.id.iv),R.drawable.icon_charm_wait);
                }else {
                    FrescoExtKt.setControllerDefStatic( holder.getView(R.id.iv),mData.get(position).getIcon());
                }

//                if (position == 0) {
//
//                } else {
//                    FrescoConfig.getGlideGifController(mActivity,holder.getView(R.id.iv),R.drawable.icon_charm_wait);
//                }
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_level_power;
            }

            @Override
            public int getItemCount() {
                return mData.size();
            }
        };
        mRecycler.setLayoutManager(new GridLayoutManager(mActivity, 3));
        mRecycler.setHasFixedSize(true);
        mRecycler.setAdapter(mAdapter);
        mRecycler.setNestedScrollingEnabled(false);
    }


    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mLevelBiz == null || mActivity.isFinishing()) return;
        if (mLevelBiz.CharmLevel.equals(type)) {
            HnRichLevelModel model = (HnRichLevelModel) obj;
            mBean = model.getD();
            setMessage();
        }
    }


    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mLevelBiz == null || mActivity.isFinishing()) return;
        if (mLevelBiz.CharmLevel.equals(type)) {
            mLoading.setLoadViewState(HnLoadingLayout.Empty, mLoading);
        }
    }

    private void setMessage() {
        if (mBean == null) {
            mLoading.setLoadViewState(HnLoadingLayout.Empty, mLoading);
            return;
        }
        mLoading.setLoadViewState(HnLoadingLayout.Success, mLoading);
        try {
            HnLevelUtil.setCharmLevel(mIvLvLeft, mBean.getUser_level());
            HnLevelUtil.setCharmLevel(mIvLvRight, Integer.parseInt(mBean.getUser_level()) + 1 + "");
            float percent = (float) mBean.getUser_exp() / (float) mBean.getNext_level_exp();
            if (percent <= 0) {
                mSeekBar.setProgress(0);
            } else if (percent <= 1) {
                mSeekBar.setProgress((int) (percent * 100));
            } else {
                percent = 1;
                mSeekBar.setProgress((int) (percent * 100));
            }

            long needExp = mBean.getNext_level_exp() - mBean.getUser_exp();
            if (needExp >= 0) {
                String needLv = String.valueOf(needExp) + "";
                String lv = "距离升级还需" + needLv;
                //为TextView设置不同的字体大小和颜色
                SpannableString spannableString = new SpannableString(lv);
                spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(mActivity, R.color.comm_text_color_charm)), 6, lv.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                mTvNeed.setText(spannableString);
            } else {
                mTvNeed.setText(R.string.now_hava_max_anchor_level);
            }

        } catch (Exception e) {
        }

        mCharmRule = "1个"+ HnAppConfigUtil.getDotName() +"=100点魅力值" ;
//                "1积分礼物=0点财富值";

        mData.clear();
        if(mBean.getIcon_rule()!=null && mBean.getIcon_rule().size()>0){
            reLevel.setVisibility(View.VISIBLE);
            mData.addAll(mBean.getIcon_rule());
        }else {
            reLevel.setVisibility(View.GONE);
        }
//        mData.add(new HnRichLevelModel.DBean.IconRuleBean("等级标识", ""));
//        mData.add(new HnRichLevelModel.DBean.IconRuleBean("敬请期待", ""));
        if (mAdapter != null) mAdapter.notifyDataSetChanged();
    }
}
