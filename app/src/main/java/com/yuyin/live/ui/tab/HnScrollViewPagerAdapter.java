package com.yuyin.live.ui.tab;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import com.reslibrarytwo.bean.HnTabCateBean;
import com.yuyin.live.base.fragment.BaseScollFragment;

import java.util.List;

/**
 * Copyright (C) 2016,  All rights reserved.
 * 类描述：主页面
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnScrollViewPagerAdapter extends FragmentPagerAdapter {

    private List<? extends BaseScollFragment> mFragment;
    private List<HnTabCateBean> mTitle;

    public HnScrollViewPagerAdapter(FragmentManager fm, List<? extends BaseScollFragment> fragments, List<HnTabCateBean> mTitle) {
        super(fm);
        this.mFragment = fragments;
        this.mTitle = mTitle;
    }

    @Override
    public CharSequence getPageTitle(int position) {
        if (mTitle != null || mTitle.size() > 0)
            return mTitle.get(position).getName();

        return super.getPageTitle(position);
    }

    @Override
    public Fragment getItem(int position) {
        BaseScollFragment fragment = mFragment.get(position);
        Bundle bundle = new Bundle();

        bundle.putInt("position", position);
        bundle.putString("id", mTitle.get(position).getId());
        bundle.putString("type", mTitle.get(position).getType());
        bundle.putString("name", mTitle.get(position).getName());
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public int getCount() {
        return mFragment != null ? mFragment.size() : 0;
    }
}
