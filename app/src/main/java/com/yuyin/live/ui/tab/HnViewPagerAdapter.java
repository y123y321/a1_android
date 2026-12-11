package com.yuyin.live.ui.tab;

import android.os.Bundle;
import android.util.SparseArray;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.fragment.app.FragmentTransaction;

import com.reslibrarytwo.bean.HnTabCateBean;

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

public class HnViewPagerAdapter extends FragmentPagerAdapter {

    private List<Fragment> mFragment;
    private List<HnTabCateBean> mTitle;
    private FragmentManager mFragmentManager;

    //保存Fragment的位置信息，用以判断该位置是否需要更新
//    private SparseArray<String> mFragmentPositionMap;
//    private SparseArray<String> mFragmentPositionMapAfterUpdate;

    public HnViewPagerAdapter(FragmentManager fm, List<Fragment> fragments, List<HnTabCateBean> mTitle) {
        super(fm);
        this.mFragment = fragments;
        this.mTitle = mTitle;
        this.mFragmentManager = fm;
//        mFragmentPositionMap = new SparseArray<>();
//        mFragmentPositionMapAfterUpdate = new SparseArray<>();
//        setFragmentPositionMap();
//        setFragmentPositionMapForUpdate();
    }

    @Override
    public CharSequence getPageTitle(int position) {
        if (mTitle != null || mTitle.size() > 0)
            return mTitle.get(position).getName();

        return super.getPageTitle(position);
    }

    @Override
    public Fragment getItem(int position) {
        Fragment fragment = mFragment.get(position);
        Bundle bundle = new Bundle();
        bundle.putString("id", mTitle.get(position).getId());
        bundle.putString("type", mTitle.get(position).getType());
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public int getCount() {
        return mFragment != null ? mFragment.size() : 0;
    }

//    /**
//     * 不要用position做返回值，不然会造成fragment tag异常的错误
//     */
//    @Override
//    public long getItemId(int position) {
//        if (mFragment == null){
//            return position;
//        }else {
//            // 获取当前数据的hashCode，其实这里不用hashCode用自定义的可以关联当前Item对象的唯一值也可以，只要不是直接返回position
//            return mFragment.get(position).hashCode();
//        }
//    }
//
//    /**
//     * 在此方法中找到需要更新的位置返回POSITION_NONE，否则返回POSITION_UNCHANGED即可
//     */
//    @Override
//    public int getItemPosition(Object object) {
//        if (mFragmentPositionMapAfterUpdate == null
//                || mFragmentPositionMap == null){
//            return POSITION_UNCHANGED;
//        }
//        int hashCode = object.hashCode();
//        //查找object在更新后的列表中的位置
//        String position = mFragmentPositionMapAfterUpdate.get(hashCode);
//        //更新后的列表中不存在该object的位置了
//        if (position == null) {
//            return POSITION_NONE;
//        } else {
//            //如果更新后的列表中存在该object的位置, 查找该object之前的位置并判断位置是否发生了变化
//            int size = mFragmentPositionMap.size();
//            for (int i = 0; i < size ; i++) {
//                int key = mFragmentPositionMap.keyAt(i);
//                if (key == hashCode) {
//                    String index = mFragmentPositionMap.get(key);
//                    if (position.equals(index)) {
//                        //位置没变依然返回POSITION_UNCHANGED
//                        return POSITION_UNCHANGED;
//                    } else {
//                        //位置变了
//                        return POSITION_NONE;
//                    }
//                }
//            }
//        }
//        return POSITION_UNCHANGED;
//    }
//
//    public void replaceFragment(int position, Fragment newFragment) {
//        if (mFragment != null){
//            Fragment oldFragment = mFragment.get(position);
//            removeFragmentInternal(oldFragment);
//            mFragment.set(position, newFragment);
//            notifyItemChanged();
//        }
//    }
//
//    private void removeFragmentInternal(Fragment fragment) {
//        if (mFragmentManager != null){
//            FragmentTransaction transaction = mFragmentManager.beginTransaction();
//            transaction.remove(fragment);
//            transaction.commitNow();
//        }
//    }
//
//    //刷新之前重新收集位置信息
//    private void notifyItemChanged() {
//        setFragmentPositionMapForUpdate();
//        notifyDataSetChanged();
//        setFragmentPositionMap();
//    }
//
//    //保存更新之前的位置信息
//    private void setFragmentPositionMap() {
//        if (mFragment != null && mFragmentPositionMap != null){
//            mFragmentPositionMap.clear();
//            for (int i = 0; i < mFragment.size(); i++) {
//                mFragmentPositionMap.put(Long.valueOf(getItemId(i)).intValue(), String.valueOf(i));
//            }
//        }
//    }
//
//    //保存更新之后的位置信息
//    private void setFragmentPositionMapForUpdate() {
//        if (mFragmentPositionMapAfterUpdate != null && mFragment != null){
//            mFragmentPositionMapAfterUpdate.clear();
//            for (int i = 0; i < mFragment.size(); i++) {
//                mFragmentPositionMapAfterUpdate.put(Long.valueOf(getItemId(i)).intValue(),  String.valueOf(i));
//            }
//        }
//    }
}
