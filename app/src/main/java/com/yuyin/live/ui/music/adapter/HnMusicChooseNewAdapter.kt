package com.yuyin.live.ui.music.adapter

import android.widget.ImageView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.reslibrarytwo.bean.HnMediaFileInfo
import com.yuyin.live.R

/**
 * @Author: weijun
 * @Date: 2021/11/15 18:22
 * @Description:
 */
class HnMusicChooseNewAdapter : BaseQuickAdapter<HnMediaFileInfo, BaseViewHolder>(R.layout.adapter_music_upload) {

    override fun convert(holder: BaseViewHolder, item: HnMediaFileInfo) {
        holder.apply {
            item.apply md@{
                setText(R.id.tvName, fileName)
                getView<ImageView>(R.id.ivCheck).isSelected = this@md.isSelected
            }
        }
    }
}