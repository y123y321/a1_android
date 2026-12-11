package com.yuyin.live.live.dialog;

import android.app.Dialog;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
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
import android.widget.LinearLayout;

import com.hn.library.base.BaseActivity;
import com.hn.library.tab.SegmentTabLayout;
import com.hn.library.tab.listener.OnTabSelectListener;
import com.yuyin.live.R;
import com.yuyin.live.live.fragment.HnLiveRoomRankFragment;

import java.util.ArrayList;

/**
 * 直播房间排行榜
 **/
public class HnLiveRoomRankDialog extends AppCompatDialogFragment {

    private BaseActivity mActivity;
    private static HnLiveRoomRankDialog dialog;
    private String roomId;

    private SegmentTabLayout mSlidTitleTab;
    private ViewPager mViewPager;
    private LinearLayout mLlBg;

    private ArrayList<Fragment> mFragments;

    private boolean isHost;

    private String[] mTitles = {"本场榜","本周榜"};

    public static HnLiveRoomRankDialog newInstance(String roomId,boolean isHost) {
        dialog = new HnLiveRoomRankDialog();
        Bundle bundle = new Bundle();
        bundle.putString("roomId", roomId);
        bundle.putBoolean("isHost",isHost);
        dialog.setArguments(bundle);
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        if (getArguments() != null){
            roomId = getArguments().getString("roomId");
            isHost = getArguments().getBoolean("isHost");
        }
        View view = View.inflate(mActivity, R.layout.dialog_live_room_rank, null);
        mLlBg = view.findViewById(R.id.mLlBg);
        mSlidTitleTab = view.findViewById(R.id.mSlidTitleTab);
        mViewPager = view.findViewById(R.id.mViewPager);
        initViewPager();
        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        if (getDialog() != null){
            if (getDialog().getWindow() != null){
                getDialog().getWindow().setLayout(
                        mActivity.getWindowManager().getDefaultDisplay().getWidth(),
                        (int) (mActivity.getWindowManager().getDefaultDisplay().getHeight() * 0.7)
                );
            }
        }
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        return initDialog();
    }

    private void initViewPager() {
        mFragments = new ArrayList<>();
        mFragments.add(HnLiveRoomRankFragment.newInstance(roomId,"day",isHost));
        mFragments.add(HnLiveRoomRankFragment.newInstance(roomId,"week", isHost));
//        mFragments.add(HnLiveRoomRankFragment.newInstance(roomId,"all", isHost));

        mViewPager.setOffscreenPageLimit(mTitles.length);
        mViewPager.setAdapter(new PagerAdapter(getChildFragmentManager()));
        mSlidTitleTab.setTabData(mTitles, null, null);
        mViewPager.setCurrentItem(0);
        mSlidTitleTab.setCurrentTab(0);
        mSlidTitleTab.setOnTabSelectListener(new OnTabSelectListener() {
            @Override
            public void onTabSelect(int position) {
                mViewPager.setCurrentItem(position);
            }
            @Override
            public void onTabReselect(int position) { }
        });
        mViewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int i, float v, int i1) { }
            @Override
            public void onPageSelected(int position) {
                mSlidTitleTab.setCurrentTab(position);
            }
            @Override
            public void onPageScrollStateChanged(int i) { }
        });

    }

    private Dialog initDialog() {
        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        if (getView() != null){
            dialog.setContentView(getView());
        }
        Window window = dialog.getWindow();
        window.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (mActivity.getWindowManager().getDefaultDisplay().getWidth());
        params.height = (int) ((mActivity.getWindowManager().getDefaultDisplay().getHeight()) * 0.5);
        window.setAttributes(params);
        return dialog;
    }

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, tag);
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }

    class PagerAdapter extends FragmentPagerAdapter {


        public PagerAdapter(FragmentManager fm) {
            super(fm);
        }

        @Override
        public int getCount() {
            return mTitles.length;
        }

        @Override
        public CharSequence getPageTitle(int position) {
            return mTitles[position];
        }

        @Override
        public Fragment getItem(int position) {
            return mFragments.get(position);
        }
    }
}