package com.yuyin.live.ui.music.adapter;

import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import android.widget.ImageView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.reslibrarytwo.bean.HnMediaFileInfo;
import com.yuyin.live.R;

import java.util.List;

/**
 * 音乐选择
 */
public class HnMusicChooseAdapter extends BaseQuickAdapter<HnMediaFileInfo, BaseViewHolder> {

    public HnMusicChooseAdapter(@Nullable List<HnMediaFileInfo> data) {
        super(R.layout.adapter_music_choose, data);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnMediaFileInfo item) {
        helper.setText(R.id.tvMusicName,item.getFileName());
        ImageView ivCheck = helper.getView(R.id.ivCheck);
        ivCheck.setImageDrawable(ContextCompat.getDrawable(getContext(),item.isSelected()?R.drawable.icon_checked_grenn:R.drawable.icon_unchecked_grenn));
    }
}
