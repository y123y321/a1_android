package com.yuyin.live.ui.eggfrenzy.dialog;

import android.content.DialogInterface;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;
import androidx.appcompat.app.AppCompatDialogFragment;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;

import android.view.View;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.utils.HnUiUtils;
import com.reslibrarytwo.model.HnEggRankNotifyModel;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnEggBiz;
import com.yuyin.live.ui.eggfrenzy.fragment.HnEggRankFragment;
import com.yuyin.live.widget.marqueetext.HnMarqueeBean;
import com.yuyin.live.widget.marqueetext.HnMarqueeView;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;


/**
 * 类描述：金蛋排行
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnEggRankDialog extends AppCompatDialogFragment implements BaseRequestStateListener {


    @BindView(R.id.mTvDayRank)
    TextView mTvDayRank;
    @BindView(R.id.mTvWeekRank)
    TextView mTvWeekRank;
    @BindView(R.id.mViewPager)
    ViewPager mViewPager;
    @BindView(R.id.mMarqueeView)
    HnMarqueeView mMarqueeView;


    private BaseActivity mActivity;
    private static HnEggRankDialog dialog;

    private List<HnEggRankFragment> mFragments = new ArrayList<>();
    private List<HnMarqueeBean> mData = new ArrayList<>();
    private HnEggBiz mEggBiz;

    private Unbinder mUnbinder;
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if(mUnbinder!=null)mUnbinder.unbind();
    }
    public static HnEggRankDialog newInstance() {
        if (dialog == null)
            dialog = new HnEggRankDialog();
        return dialog;
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setStyle(DialogFragment.STYLE_NO_TITLE, R.style.BottomDialogTranslucent);
        mActivity = (BaseActivity) getActivity();
    }

    @Override
    public void onDestroy() {
        super.onDestroy();

    }


    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        getDialog().setCanceledOnTouchOutside(true);
        mEggBiz = new HnEggBiz(mActivity);
        mEggBiz.setListener(this);

        View view = inflater.inflate(R.layout.dialog_egg_rank, container);
        mUnbinder= ButterKnife.bind(this, view);

        initTab();
        mEggBiz.getEggsRankNotify();
        return view;
    }

    @Override
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

    }

    @Override
    public void onStart() {
        super.onStart();
        Window window = getDialog().getWindow();
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = WindowManager.LayoutParams.MATCH_PARENT;
        params.height = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth() * 1.2);
        params.gravity = Gravity.BOTTOM;

        window.setAttributes(params);
    }


    private void initTab() {
        mFragments.clear();
        mFragments.add(HnEggRankFragment.newInstance(true));
        mFragments.add(HnEggRankFragment.newInstance(false));

        mViewPager.setOffscreenPageLimit(mFragments.size());
        mViewPager.setAdapter(new FragmentPagerListAdapter(getChildFragmentManager()));

        // 默认选中日榜
        mTvDayRank.setSelected(true);
        mTvWeekRank.setSelected(false);
        mViewPager.setCurrentItem(0);
    }

    @OnClick({R.id.mIvClose, R.id.mTvDayRank, R.id.mTvWeekRank})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mIvClose:
                dialogDismiss();
                break;
            case R.id.mTvDayRank:
                if (!mTvDayRank.isSelected()) {
                    mTvDayRank.setSelected(true);
                    mTvWeekRank.setSelected(false);
                    mViewPager.setCurrentItem(0);
                }
                break;
            case R.id.mTvWeekRank:
                if (!mTvWeekRank.isSelected()) {
                    mTvDayRank.setSelected(false);
                    mTvWeekRank.setSelected(true);
                    mViewPager.setCurrentItem(1);
                }
                break;
        }
    }


    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (getActivity() == null || mEggBiz == null) return;
        if (mEggBiz.UserEggRankNotify.equals(type)) {
            synchronized (this) {
                HnEggRankNotifyModel model = (HnEggRankNotifyModel) obj;
                if (model.getD() != null
                        && model.getD().getEgg_gift_log() != null
                        && model.getD().getEgg_gift_log().size() > 0) {

                    mData.clear();
                    for (HnEggRankNotifyModel.DBean.EggGiftLogBean bean : model.getD().getEgg_gift_log()) {
                        mData.add(new HnMarqueeBean(
                                bean.getUser_nickname() + "获得" + bean.getGift_name() + bean.getGift_number() + "个",
                                bean.getUser_nickname(), bean.getUser_colorful_nickname()));
                    }
                    if (mMarqueeView != null) mMarqueeView.setVisibility(View.VISIBLE);
                    mMarqueeView.startWithList(mData);

                } else {
                    if (mMarqueeView != null) mMarqueeView.setVisibility(View.GONE);
                }
            }
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (getActivity() == null || mEggBiz == null) return;
        if (mMarqueeView != null) mMarqueeView.setVisibility(View.GONE);
    }
//##########################################################################################


    class FragmentPagerListAdapter extends FragmentPagerAdapter {


        public FragmentPagerListAdapter(FragmentManager fm) {
            super(fm);
        }

        @Override
        public Fragment getItem(int position) {
            return mFragments.get(position);
        }

        @Override
        public int getCount() {
            return mFragments.size();
        }

    }


    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "gift");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }
    }


    @Override
    public void onDismiss(DialogInterface dialog) {
        super.onDismiss(dialog);
        dialog = null;
    }

    /**
     * dialog消失
     */
    private void dialogDismiss() {
        if (dialog != null) {
            dialog.dismissAllowingStateLoss();
            dialog = null;
        }
    }
}
