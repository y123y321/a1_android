package com.yuyin.live.ui.skill.adapter.nowcall

import android.widget.TextView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.reslibrarytwo.model.HnSkillReadyReleaseOrderModel
import com.yuyin.live.R

/**
 * @Author: weijun
 * @Date: 2021/6/18 12:08
 * @Description:
 */
class HnSkillNowCallMoreAdapter<T> : BaseQuickAdapter<T,BaseViewHolder>(R.layout.adapter_skill_now_call_more_item) {

    override fun convert(holder: BaseViewHolder, item: T) {
        holder.apply {
            item.apply {
                when (this){
                    is HnSkillReadyReleaseOrderModel.DBean.LevelBean -> {
                        getView<TextView>(R.id.mTvContent).apply {
                            text = technician_level_name
                            isSelected = !isCheck
                        }
                    }
                }

            }
        }
    }
}