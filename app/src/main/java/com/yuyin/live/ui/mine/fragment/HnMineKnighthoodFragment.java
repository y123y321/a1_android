package com.yuyin.live.ui.mine.fragment;

import com.hn.library.utils.HnColorfulNicknameUtil;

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
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;

import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.fresco.FrescoImageView;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAVideoEntity;
import com.reslibrarytwo.model.HnMyKnighthoodModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.user.adapter.HnKnighthoodAdapter;
import com.hn.library.ext.SVGALoadUtilKt;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

public class HnMineKnighthoodFragment extends HnViewPagerBaseFragment {
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.loading)
    HnLoadingLayout mLoading;

        @BindView(R.id.mIvLv)
    FrescoImageView mIvLv;
    @BindView(R.id.mSVGANobility)
    SVGAImageView mSVGANobility;
    @BindView(R.id.mIvImg)
    FrescoImageView mIvImg;
    @BindView(R.id.mTvName)
    TextView mTvName;
    @BindView(R.id.mTvRichNum)
    TextView mTvRichNum;
    @BindView(R.id.mTvLeftLv)
    ImageView mTvLeftLv;
    @BindView(R.id.mSeekBar)
    SeekBar mSeekBar;
    @BindView(R.id.mTvRightLv)
    ImageView mTvRightLv;
    @BindView(R.id.mTvNeedRichNum)
    TextView mTvNeedRichNum;
    @BindView(R.id.mTvPrivilegeNum)
    TextView mTvPrivilegeNum;
    @BindView(R.id.mTvNeedRichHint)
    TextView mTvNeedRichHint;
    @BindView(R.id.mIvAnim)
    ImageView mIvAnim;
    
    private int mPos = 0;
    private HnMyKnighthoodModel.DBean mBean;

    private List<HnMyKnighthoodModel.DBean.ListBean.RuleBean> mData = new ArrayList<>();
    private HnKnighthoodAdapter mAdapter;

    public static HnMineKnighthoodFragment getInstance() {
        HnMineKnighthoodFragment fragment = new HnMineKnighthoodFragment();
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_mine_knighthood;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mPos = getArguments().getInt("position", 0);
        mBean = getArguments().getParcelable("bean");
        mLoading.setEmptyText(HnUiUtils.getString(R.string.now_no_data));
        mLoading.setOnReloadListener(new HnLoadingLayout.OnReloadListener() {
            @Override
            public void onReload(View v) {
                fetchData();
            }
        });
        initAdapter();
        if (mBean == null) {
            setLoadViewState(HnLoadingLayout.Error, mLoading);
        }


    }

    private void initAdapter() {
        if (mActivity == null) return;


        mRecycler.setLayoutManager(new GridLayoutManager(mActivity, 3){
            @Override
            public boolean canScrollVertically() {
                return false;
            }
        });
        mAdapter = new HnKnighthoodAdapter(mData);
        mRecycler.setHasFixedSize(true);
        mRecycler.setAdapter(mAdapter);


        mSeekBar.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        });
        View footer = LayoutInflater.from(mActivity).inflate(R.layout.footer_empty_30, null);
        mAdapter.addFooterView(footer);
        
        RotateAnimation anim = new RotateAnimation(0f, 360f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.5f);
        anim.setFillAfter(true); // 设置保持动画最后的状态
        anim.setDuration(3000); // 设置动画时间
        anim.setRepeatCount(-1);
        anim.setInterpolator(new LinearInterpolator()); // 设置插入器
        mIvAnim.startAnimation(anim);
    }

    @Override
    public void fetchData() {
//        loadSvgaNobility();
        FrescoExtKt.setControllerOriginal( mIvLv, mBean.getList().get(mPos).getNobility_show_img(),FrescoExtKt.Width_Size_Max);
        FrescoExtKt.setControllerDefUrl( mIvImg, mBean.getUser_avatar());
        mTvName.setText( HnColorfulNicknameUtil.buildNickname(mBean.getUser_nickname(), mBean.getUser_colorful_nickname()));

        String myRich = "我的财富值:  " + mBean.getUser_rich_exp();
        if (!TextUtils.isEmpty(myRich)) {
            int bstart = myRich.indexOf(mBean.getUser_rich_exp());
            if (bstart > -1) {
                SpannableString spannableString = new SpannableString(myRich);
                spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(mActivity, R.color.knighthood_color)), bstart, myRich.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                mTvRichNum.setText(spannableString);
            } else {
                mTvRichNum.setText(myRich);
            }
        }


        mTvPrivilegeNum.setText("等级特权 " + mBean.getList().get(mPos).getActivity_rule_number() + "/" + mBean.getList().get(mPos).getAll_rule_number());
        if ("normal".equals(mBean.getList().get(mPos).getTitle_show_status())) {
            String needRich = mBean.getList().get(mPos).getTitle_prefix() + mBean.getList().get(mPos).getTitle_rich_exp();
            if (!TextUtils.isEmpty(needRich)) {
                int bstart = needRich.indexOf(mBean.getList().get(mPos).getTitle_rich_exp());
                if (bstart > -1) {
                    SpannableString spannableString = new SpannableString(needRich);
                    spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(mActivity, R.color.knighthood_color)), bstart, needRich.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                    mTvNeedRichNum.setText(spannableString);
                } else {
                    mTvNeedRichNum.setText(needRich);
                }
            }
        } else if ("top".equals(mBean.getList().get(mPos).getTitle_show_status())) {
            mTvNeedRichHint.setVisibility(View.VISIBLE);
            mTvNeedRichHint.setText(mBean.getList().get(mPos).getTop_subtitle());
            mTvNeedRichNum.setText(mBean.getList().get(mPos).getTop_word());
        } else if ("invalid".equals(mBean.getList().get(mPos).getTitle_show_status())) {
            mTvNeedRichNum.setText(mBean.getList().get(mPos).getInvalid_word());
            mTvNeedRichNum.setTextColor(ContextCompat.getColor(mActivity, R.color.knighthood_color));
        }


        // 根据贵族名称加载对应的图标
        mTvRightLv.setImageResource(getKnighthoodIcon(mBean.getList().get(mPos).getProgress_right_nobility_name()));
        mTvLeftLv.setImageResource(getKnighthoodIcon(mBean.getList().get(mPos).getProgress_left_nobility_name()));

        long nowRich = Long.parseLong(mBean.getUser_rich_exp()) - Long.parseLong(mBean.getCurrent_level_exp());
        long maxRich = Long.parseLong(mBean.getList().get(mPos).getProgress_right_level_exp()) - Long.parseLong(mBean.getCurrent_level_exp());
        float percent = (float) nowRich / (float) maxRich;
        if (percent <= 0) {
            mSeekBar.setProgress(0);
        } else if (percent <= 1) {
            mSeekBar.setProgress((int) (percent * 100));
        } else {
            percent = 1;
            mSeekBar.setProgress((int) (percent * 100));
        }
        mData.clear();
        mData.addAll(mBean.getList().get(mPos).getRule());
        mAdapter.notifyDataSetChanged();
    }

    private String mDecrypt;

    private void loadSvgaNobility() {
        if (mSVGANobility == null) {
            return;
        }
        if (mBean == null || mBean.getList() == null
                || mBean.getList().isEmpty() || mPos >= mBean.getList().size() || mPos < 0) {
            mSVGANobility.setVisibility(View.GONE);
            return;
        }
        String url = mBean.getList().get(mPos).getNobility_svga();
        if (TextUtils.isEmpty(url)) {
            mSVGANobility.setVisibility(View.GONE);
            return;
        }
        if (mSVGANobility.getVisibility() != View.VISIBLE) {
            mSVGANobility.setVisibility(View.VISIBLE);
        }
        mSVGANobility.stopAnimation(true);
        mSVGANobility.clearAnimation();
        mDecrypt = SVGALoadUtilKt.loadSVGAWithSecret(mSVGANobility, url, new Function1<SVGAVideoEntity, Unit>() {
            @Override
            public Unit invoke(SVGAVideoEntity videoItem) {
                if (mSVGANobility != null) {
                    mSVGANobility.setVideoItem(videoItem);
                    mSVGANobility.stepToFrame(0, true);
                }
                return null;
            }
        }, () -> null);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        try {
            if (!TextUtils.isEmpty(mDecrypt)) {
                File file = new File(mDecrypt);
                if (file.exists()) {
                    file.delete();
                    HnLogUtils.e("svga文件删除");
                }
            }
        } catch (Exception e) {

        }
    }

    /**
     * 根据贵族名称获取对应的图标资源ID
     * @param nobilityName 贵族名称
     * @return 图标资源ID
     */
    private int getKnighthoodIcon(String nobilityName) {
        if (TextUtils.isEmpty(nobilityName)) {
            return R.drawable.icon_knighthood0;
        }
        
        // 根据贵族名称返回对应的图标
        // 这里需要根据实际的贵族名称和图标资源进行匹配
        switch (nobilityName) {
            case "韶华一笑间":
                return R.drawable.icon_knighthood1;
            case "独赏二月雪":
                return R.drawable.icon_knighthood2;
            case "畅意三江水":
                return R.drawable.icon_knighthood3;
            case "莫问四书意":
                return R.drawable.icon_knighthood4;
            case "甘守五朝臣":
                return R.drawable.icon_knighthood5;
            case "胸怀六国志":
                return R.drawable.icon_knighthood6;
            case "可吟七步诗":
                return R.drawable.icon_knighthood7;
            default:
                return R.drawable.icon_knighthood0;
        }
    }
}
