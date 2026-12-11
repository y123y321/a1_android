package com.yuyin.live.ui.music.adapter

import android.widget.ImageView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.module.LoadMoreModule
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.reslibrarytwo.model.HnMusicListUserModel
import com.yuyin.live.R
import com.hn.library.ext.onClick
import com.hn.library.ext.visible

/**
 * @Author: weijun
 * @Date: 2021/11/17 10:06
 * @Description:
 */
class HnMusicSheetBothAdapter
    : BaseQuickAdapter<HnMusicListUserModel.DBean.ListBean, BaseViewHolder>(R.layout.adapter_music_sheet_both), LoadMoreModule {

    override fun convert(holder: BaseViewHolder, item: HnMusicListUserModel.DBean.ListBean) {
        holder.apply {
            item.apply {
                setText(R.id.tvName, music_source_title)
                setText(R.id.tvUploadUsername, "上传者：$upload_user_name")
                setText(R.id.tvSIZE, "大小：$music_source_size")
                getView<ImageView>(R.id.ivAdd).apply {
                    visible("Y" != added)
                    onClick { onChildClickListener.onAddClick(adapterPosition, item) }
                }
                getView<ImageView>(R.id.ivReport).onClick { onChildClickListener.onReportClick(adapterPosition, item) }
            }
        }
    }

    private lateinit var onChildClickListener: OnChildClickListener

    fun setOnChildClickListener(listener: Builder.() -> Unit) {
        onChildClickListener = Builder().apply { listener() }
    }

    interface OnChildClickListener {
        fun onReportClick(pos: Int, item: HnMusicListUserModel.DBean.ListBean)
        fun onAddClick(pos: Int, item: HnMusicListUserModel.DBean.ListBean)
    }

    inner class Builder : OnChildClickListener {
        private lateinit var onReportClickVal: (pos: Int, item: HnMusicListUserModel.DBean.ListBean) -> Unit
        private lateinit var onAddClickVal: (pos: Int, item: HnMusicListUserModel.DBean.ListBean) -> Unit

        override fun onReportClick(pos: Int, item: HnMusicListUserModel.DBean.ListBean) {
            onReportClickVal.invoke(pos, item)
        }

        override fun onAddClick(pos: Int, item: HnMusicListUserModel.DBean.ListBean) {
            onAddClickVal.invoke(pos, item)
        }

        fun onReportClickFun(listener: (pos: Int, item: HnMusicListUserModel.DBean.ListBean) -> Unit) {
            onReportClickVal = listener
        }

        fun onAddClickFun(listener: (pos: Int, item: HnMusicListUserModel.DBean.ListBean) -> Unit) {
            onAddClickVal = listener
        }
    }
}