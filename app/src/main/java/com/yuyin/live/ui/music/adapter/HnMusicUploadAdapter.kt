package com.yuyin.live.ui.music.adapter

import android.widget.TextView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.yuyin.live.R
import com.hn.library.ext.getResColor
import com.yuyin.live.ui.music.HnMusicStatus
import com.yuyin.live.ui.music.HnMusicUploadStatus

/**
 * @Author: weijun
 * @Date: 2021/11/16 14:20
 * @Description:
 */
class HnMusicUploadAdapter : BaseQuickAdapter<HnMusicUploadStatus, BaseViewHolder>(R.layout.adapter_music_upload_process) {

    override fun convert(holder: BaseViewHolder, item: HnMusicUploadStatus) {
        holder.apply {
            item.apply {
                setText(R.id.tvName, model.fileName)
                getView<TextView>(R.id.tvResult).apply {
                    text = when (item.uploadStatus) {
                        HnMusicStatus.NORMAL -> {
                            setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0)
                            ""
                        }
                        HnMusicStatus.UPLOADING -> {
                            setTextColor(context.getResColor(R.color.comm_text_color_black_s))
                            setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_music_upload_result_processing, 0, 0, 0)
                            "上传中：$uploadProcess%"
                        }
                        HnMusicStatus.SUCCESS -> {
                            setTextColor(context.getResColor(R.color.comm_text_color_black_s))
                            setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_music_upload_result_success, 0, 0, 0)
                            "上传成功"
                        }
                        HnMusicStatus.ERROR -> {
                            setTextColor(context.getResColor(R.color.home_party_pk_week_2))
                            setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_music_upload_result_error, 0, 0, 0)
                            "上传失败"
                        }
                    }
                }

            }
        }
    }
}