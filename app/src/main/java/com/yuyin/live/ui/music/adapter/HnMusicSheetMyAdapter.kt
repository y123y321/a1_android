package com.yuyin.live.ui.music.adapter

import android.graphics.drawable.AnimationDrawable
import android.view.View
import android.widget.ImageView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.config.NetConstant
import com.hn.library.fresco.setGlideGif
import com.reslibrarytwo.model.HnMusicListUserModel
import com.yuyin.live.R
import com.hn.library.ext.onClick

/**
 * @Author: weijun
 * @Date: 2021/11/17 10:06
 * @Description:
 */
class HnMusicSheetMyAdapter
    : BaseQuickAdapter<HnMusicListUserModel.DBean.ListBean, BaseViewHolder>(R.layout.adapter_music_sheet_my)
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
                val mIvGIF = getView<ImageView>(R.id.mIvGIF)
                if (NetConstant.SERVER_IS_TEST) {
                    setText(R.id.tvName, "$music_source_id:$music_source_title")
                } else {
                    setText(R.id.tvName, music_source_title)
                }
                setText(R.id.tvUploadUsername, "上传者：$upload_user_name")
                setText(R.id.tvSIZE, "大小：$music_source_size")
                getView<ImageView>(R.id.ivDownload).onClick { listener.onDownloadClick(adapterPosition, item) }
                getView<ImageView>(R.id.ivMore).onClick { listener.onMoreClick(it, adapterPosition, item) }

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

                mIvGIF.setImageResource(R.drawable.anim_user_inroom_greens)

                when (playGifStatus) {
                    PLAY_STATUS_PLAYING -> {
                        setVisible(R.id.mIvGIF, true)
                        mIvGIF.drawable?.let { (it as AnimationDrawable?)?.start() }
                    }
                    PLAY_STATUS_PAUSE -> {
                        setVisible(R.id.mIvGIF, true)
                        mIvGIF.drawable?.let { (it as AnimationDrawable?)?.stop() }
                    }
                    else -> {
                        setVisible(R.id.mIvGIF, false)
                        mIvGIF.setImageResource(0)
                    }
                }

            }
        }
    }

    fun playMusicByPosition(newPos: Int) {
        if (data.isNotEmpty()) {
            if (currentPlayPos >= 0 && currentPlayPos < data.size) {
                data[currentPlayPos].tag = STATUS_PAUSE
                data[currentPlayPos].playGifStatus = PLAY_STATUS_STOP
                notifyItemChanged(currentPlayPos)
            }

            if (newPos >= 0 && newPos < data.size) {
                currentPlayPos = newPos
                data[currentPlayPos].tag = STATUS_PLAYING
                data[currentPlayPos].playGifStatus = PLAY_STATUS_PLAYING
                notifyItemChanged(newPos)
            }
        }
    }

    fun musicStop() {
        if (data.isNotEmpty()) {
            if (currentPlayPos >= 0 && currentPlayPos < data.size) {
                val pos = currentPlayPos
                data[pos].tag = STATUS_PAUSE
                currentPlayPos = -2
                data[currentPlayPos].playGifStatus = PLAY_STATUS_STOP
                notifyItemChanged(pos)
            }
        }
    }

    fun musicPause() {
        if (data.isNotEmpty()) {
            if (currentPlayPos >= 0 && currentPlayPos < data.size) {
                val pos = currentPlayPos
                data[pos].tag = STATUS_PAUSE
//                currentPlayPos = -3
                data[pos].playGifStatus = PLAY_STATUS_PAUSE
                notifyItemChanged(pos)
            }
        }
    }

    fun musicPlayFinish() {
        if (data.isNotEmpty()) {
            if (currentPlayPos >= 0 && currentPlayPos < data.size) {
                val pos = currentPlayPos
                data[pos].tag = STATUS_PAUSE
                currentPlayPos = -3
                data[currentPlayPos].playGifStatus = PLAY_STATUS_PAUSE
                notifyItemChanged(pos)
            }
        }
    }

    private lateinit var listener: OnMusicItemClickListener

    fun setOnMusicItemClickListener(listener: Builder.() -> Unit) {
        this.listener = Builder().apply { listener() }
    }

    interface OnMusicItemClickListener {
        fun onDownloadClick(pos: Int, item: HnMusicListUserModel.DBean.ListBean)
        fun onMoreClick(imageView: View, pos: Int, item: HnMusicListUserModel.DBean.ListBean)
    }

    inner class Builder : OnMusicItemClickListener {
        private lateinit var onDownloadClickVal: (pos: Int, item: HnMusicListUserModel.DBean.ListBean) -> Unit
        private lateinit var onMoreClickVal: (view: View, pos: Int, item: HnMusicListUserModel.DBean.ListBean) -> Unit
        override fun onDownloadClick(pos: Int, item: HnMusicListUserModel.DBean.ListBean) {
            onDownloadClickVal.invoke(pos, item)
        }

        override fun onMoreClick(imageView: View, pos: Int, item: HnMusicListUserModel.DBean.ListBean) {
            onMoreClickVal.invoke(imageView, pos, item)
        }

        fun onDownloadClickFun(listener: (pos: Int, item: HnMusicListUserModel.DBean.ListBean) -> Unit) {
            onDownloadClickVal = listener
        }

        fun onMoreClickFun(listener: (view: View, pos: Int, item: HnMusicListUserModel.DBean.ListBean) -> Unit) {
            onMoreClickVal = listener
        }
    }
}