package com.yuyin.live.ui.tab;

import android.os.Bundle;
import android.os.Parcelable;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import com.hn.library.base.BaseFragment;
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
public class HnTabPagerAdapter extends FragmentPagerAdapter {

    private List<BaseFragment> mFragments;
    private List<HnTabCateBean> mTitles;

    public HnTabPagerAdapter(FragmentManager fm, List<BaseFragment> mFragments, List<HnTabCateBean> mTitles) {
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
        BaseFragment fragment = mFragments.get(position);
        Bundle bundle = new Bundle();
        bundle.putInt("position", position);
        bundle.putString("type", mTitles.get(position).getId());
        bundle.putString("name", mTitles.get(position).getName());
        try {
            bundle.putParcelable("obj", (Parcelable) mTitles.get(position).getObj());
        } catch (Exception e) {
            e.printStackTrace();
        }
        fragment.setArguments(bundle);
        return fragment;
    }
}

