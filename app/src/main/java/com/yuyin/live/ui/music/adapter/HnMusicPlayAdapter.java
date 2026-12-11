package com.yuyin.live.ui.music.adapter;

import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.fresco.FrescoExtKt;
import com.reslibrarytwo.bean.HnMediaFileInfo;
import com.yuyin.live.R;

import java.util.List;

/**
 * 音乐选择
 */
public class HnMusicPlayAdapter extends BaseQuickAdapter<HnMediaFileInfo, BaseViewHolder> {

    public HnMusicPlayAdapter(@Nullable List<HnMediaFileInfo> data) {
        super(R.layout.adapter_music_play, data);
        addChildClickViewIds(R.id.rlRoot,R.id.mTvDelete);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnMediaFileInfo item) {
        helper.setText(R.id.tvMusicName,item.getFileName());
        if (item.getMusicState() == 2){
            helper.setGone(R.id.mIvGIF,false);
            FrescoExtKt.setControllerDefRes(helper.getView(R.id.mIvGIF),R.drawable.icon_music_pause,FrescoExtKt.Width_Size_Min);
        }else {
            helper.setGone(R.id.mIvGIF,!item.isSelected());
            FrescoExtKt.setControllerDefRes(helper.getView(R.id.mIvGIF),R.drawable.gif_icon_home_user_inroom,FrescoExtKt.Width_Size_Min);
        }
    }
}
