package com.yuyin.live.ui.music.adapter

import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.fresco.setGlideGif
import com.reslibrarytwo.model.HnMusicListUserModel
import com.yuyin.live.R

/**
 * @Author: weijun
 * @Date: 2021/11/17 10:06
 * @Description:
 */
class HnMusicSheetMyChooseAdapter
    : BaseQuickAdapter<HnMusicListUserModel.DBean.ListBean, BaseViewHolder>(R.layout.adapter_music_sheet_my_choose)
//        , LoadMoreModule
{

    var currentPlayPos = -2

    val STATUS_DOWNLOADING = "1"
    val STATUS_DOWNLOAD_FINISH = "2"
    val STATUS_PLAYING = "3"
    val STATUS_PAUSE = "4"

    val PLAY_STATUS_PLAYING = 0
    val PLAY_STATUS_PAUSE = 1
    val PLAY_STATUS_STOP = 2

    override fun convert(holder: BaseViewHolder, item: HnMusicListUserModel.DBean.ListBean) {
        holder.apply {
            item.apply {
                setText(R.id.tvName, music_source_title)
                setText(R.id.tvUploadUsername, "上传者：$upload_user_name")
                setText(R.id.tvSIZE, "大小：$music_source_size")

                when (tag) {
                    STATUS_DOWNLOADING -> {
                        setGlideGif(context, getView(R.id.ivDownload), R.drawable.icon_music_sheet_downloading)
                    }
                    STATUS_DOWNLOAD_FINISH -> {
                        setImageResource(R.id.ivDownload, R.drawable.icon_music_new_pause_child)
                    }
                    STATUS_PAUSE -> {
                        setImageResource(R.id.ivDownload, R.drawable.icon_music_new_pause_child)
                    }
                    STATUS_PLAYING -> {
                        setImageResource(R.id.ivDownload, R.drawable.icon_music_new_play_child)
                    }
                    else -> {
                        setImageResource(R.id.ivDownload, R.drawable.icon_music_sheet_download)
                    }
                }

            }
        }
    }
}