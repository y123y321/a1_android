package com.yuramax.module_debug.adapter;

import androidx.core.content.ContextCompat;
import android.widget.TextView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.yuramax.module_debug.R;
import com.hn.library.PushBean;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class PushAdapter extends BaseQuickAdapter<PushBean, BaseViewHolder> {

    public PushAdapter(@Nullable List<PushBean> data) {
        super(R.layout.logcat_item_push, data);
    }

    @Override
    protected void convert(@NotNull BaseViewHolder helper, PushBean pushBean) {
        TextView view = helper.getView(R.id.tv_log_content);
        switch (helper.getAdapterPosition() % 3){
            case 0:
                view.setTextColor(ContextCompat.getColor(getContext(),R.color.logcat_level_debug_color));
                break;
            case 1:
                view.setTextColor(ContextCompat.getColor(getContext(),R.color.logcat_level_other_color));
                break;
            case 2:
                view.setTextColor(ContextCompat.getColor(getContext(),R.color.logcat_level_warn_color));
                break;
        }
        helper.setText(R.id.tv_log_content,pushBean.getContent());
        helper.setText(R.id.tv_log_index,pushBean.getTime());
    }
}
