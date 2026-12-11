package com.yuyin.live.ui.home.adapter

import android.widget.RelativeLayout
import android.widget.TextView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.module.LoadMoreModule
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.Width_Size_Max
import com.hn.library.fresco.setControllerOriginal
import com.reslibrarytwo.model.HnHomeSkillFunModel
import com.yuyin.live.R
import com.hn.library.ext.onClick

/**
 * @Author: weijun
 * @Date: 2021/10/26 10:33
 * @Description:
 */
class HnHomeSkillAdapter(list: ArrayList<HnHomeSkillFunModel.DBean.ListBean>)
    : BaseQuickAdapter<HnHomeSkillFunModel.DBean.ListBean, BaseViewHolder>(R.layout.adapter_home_skill, list), LoadMoreModule {

    override fun convert(holder: BaseViewHolder, item: HnHomeSkillFunModel.DBean.ListBean) {
        holder.apply {
            item.apply {
                getView<FrescoImageView>(R.id.mIvImg).setControllerOriginal(icon_v2, Width_Size_Max)
                getView<RelativeLayout>(R.id.mRLClick).onClick {
                    listener.click(item)
                }
                getView<TextView>(R.id.mTvTitle).apply {
                    text = title_name
                    isSelected = "1" != text_color
                }
                getView<TextView>(R.id.mTvContent).apply {
                    text = slogan
                    isSelected = "1" != text_color
                }
            }
        }
    }

    interface OnSkillItemClickListener {
        fun click(item: HnHomeSkillFunModel.DBean.ListBean)
    }

    private lateinit var listener: OnSkillItemClickListener

    inner class Builder : OnSkillItemClickListener {
        private lateinit var listenerVal: (item: HnHomeSkillFunModel.DBean.ListBean) -> Unit
        override fun click(item: HnHomeSkillFunModel.DBean.ListBean) {
            listenerVal.invoke(item)
        }

        fun clickFun(listener: (item: HnHomeSkillFunModel.DBean.ListBean) -> Unit) {
            listenerVal = listener
        }
    }

    fun setListener(listener: Builder.() -> Unit) {
        this.listener = Builder().apply { listener() }
    }
}