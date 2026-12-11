package com.hn.library.base.adapter; /**
 * created by jiang, 12/3/15
 * Copyright (c) 2015, jyuesong@gmail.com All Rights Reserved.
 * *                #                                                   #
 * #                       _oo0oo_                     #
 * #                      o8888888o                    #
 * #                      88" . "88                    #
 * #                      (| -_- |)                    #
 * #                      0\  =  /0                    #
 * #                    ___/`---'\___                  #
 * #                  .' \\|     |# '.                 #
 * #                 / \\|||  :  |||# \                #
 * #                / _||||| -:- |||||- \              #
 * #               |   | \\\  -  #/ |   |              #
 * #               | \_|  ''\---/''  |_/ |             #
 * #               \  .-\__  '-'  ___/-. /             #
 * #             ___'. .'  /--.--\  `. .'___           #
 * #          ."" '<  `.___\_<|>_/___.' >' "".         #
 * #         | | :  `- \`.;`\ _ /`;.`/ - ` : | |       #
 * #         \  \ `_.   \_ __\ /__ _/   .-` /  /       #
 * #     =====`-.____`.___ \_____/___.-`___.-'=====    #
 * #                       `=---='                     #
 * #     ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~   #
 * #                                                   #
 * #               佛祖保佑         永无BUG              #
 * #                                                   #
 */


import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.StringRes;
import androidx.recyclerview.widget.RecyclerView;
import android.util.SparseArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.hn.library.view.edit.HnSkinTextView;

/**
 */
public class BaseViewHolder extends RecyclerView.ViewHolder {

    protected final SparseArray<View> mViews;
    protected View mConvertView;


    public BaseViewHolder(View itemView) {
        super(itemView);
        mViews = new SparseArray<>();
        mConvertView = itemView;
    }


    /**
     * 通过控件的Id获取对应的控件，如果没有则加入mViews，则从item根控件中查找并保存到mViews中
     *
     * @param viewId
     * @return
     */
    public <T extends View> T getView(@IdRes int viewId) {
        View view = mViews.get(viewId);
        if (view == null) {
            view = mConvertView.findViewById(viewId);
            mViews.put(viewId, view);
        }
        return (T) view;
    }


    /**
     * 给对应的item中的TextView设置值
     *
     * @param resId View的id
     * @param text  对应的值
     */
    public void setTextViewText(@IdRes int resId, CharSequence text) {
        TextView view = getView(resId);
        if (view instanceof TextView) {
            view.setText(text);
        }

    }

    public void setTextViewText(@IdRes int resId, @StringRes int strId) {
        TextView view = getView(resId);
        if (view instanceof TextView) {
            view.setText(strId);
        }
    }
    public void setSkinTextViewLeftDrawable(@IdRes int resId, @DrawableRes int res) {
        HnSkinTextView view = getView(resId);
        if (view instanceof HnSkinTextView) {
            view.setLeftDrawable(res);
        }
    }

    public void setImageResource(@IdRes int resId, @DrawableRes int strId) {
        ImageView view = getView(resId);
        if (view instanceof ImageView) {
            view.setImageResource(strId);
        }
    }

    public void setGone(@IdRes int viewId, boolean visible) {
       getView(viewId).setVisibility(visible ? View.VISIBLE : View.GONE);
    }
    public View getmConvertView() {
        return mConvertView;
    }


}
