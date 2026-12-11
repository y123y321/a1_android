package com.hn.library.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.chad.library.adapter.base.loadmore.BaseLoadMoreView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.R;

import org.jetbrains.annotations.NotNull;

public class CustomLoadMoreNoView extends BaseLoadMoreView {

    @NotNull
    @Override
    public View getRootView(@NotNull ViewGroup parent) {
        return LayoutInflater.from(parent.getContext()).inflate(R.layout.view_no_load_more, parent, false);
    }

    @NotNull
    @Override
    public View getLoadingView(@NotNull BaseViewHolder holder) {
        View view = holder.findView(R.id.load_more_loading_view);
        return view;
    }

    @NotNull
    @Override
    public View getLoadComplete(@NotNull BaseViewHolder holder) {
        View view = holder.findView(R.id.load_more_load_complete_view);
        return view;
    }

    @NotNull
    @Override
    public View getLoadEndView(@NotNull BaseViewHolder holder) {
        View view = holder.findView(R.id.load_more_load_end_view);
        return view;
    }

    @NotNull
    @Override
    public View getLoadFailView(@NotNull BaseViewHolder holder) {
        View view = holder.findView(R.id.load_more_load_fail_view);
        return view;
    }
}
