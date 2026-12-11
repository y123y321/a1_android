package com.yuyin.live.live.adapter;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import com.hn.library.base.HnViewPagerBaseFragment;
import com.reslibrarytwo.bean.HnTabCateBean;

import java.util.List;

/**
 * Copyright (C) 2017,  All rights reserved.
 * 项目名称：优播
 * 类描述：fragment+viewpager  适配器
 * 创建人：Administrator
 * 创建时间：2017/9/11 10:19
 * 修改人：Administrator
 * 修改时间：2017/9/11 10:19
 * 修改备注：
 * Version:  1.0.0
 */
public class HnLiveRoomTabPagerLazyAdapter extends FragmentPagerAdapter {

    private List<HnViewPagerBaseFragment> mFragments;
    private List<HnTabCateBean> mTitles;

    public HnLiveRoomTabPagerLazyAdapter(FragmentManager fm, List<HnViewPagerBaseFragment> mFragments, List<HnTabCateBean> mTitles) {
        super(fm);
        this.mFragments = mFragments;
        this.mTitles = mTitles;
    }

    @Override
    public int getCount() {
        return mFragments.size();
    }

    @Override
    public CharSequence getPageTitle(int position) {
        if (mTitles != null || mTitles.size() > 0)
            return mTitles.get(position).getName();

        return super.getPageTitle(position);
    }

    @Override
    public Fragment getItem(int position) {
        HnViewPagerBaseFragment fragment = mFragments.get(position);
        Bundle bundle = new Bundle();
        bundle.putInt("position", position);
        bundle.putString("roomId", mTitles.get(position).getType());
        bundle.putString("category", mTitles.get(position).getId());
        fragment.setArguments(bundle);
        return fragment;
    }
}

