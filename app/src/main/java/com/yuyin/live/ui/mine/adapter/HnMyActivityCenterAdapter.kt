package com.yuyin.live.ui.mine.adapter

import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.module.LoadMoreModule
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerOriginal
import com.hn.library.utils.HnDateUtils
import com.yuyin.live.R
import com.yuyin.live.ui.web.HnWebActivity
import com.yuyin.live.model.HnMyActivityCenterModel
import com.hn.library.ext.onClick

/**
 * @ClassName: HnMyActivityCenterActivity
 * @Author: TTKJ-A
 * @Date: 2021/1/26 19:01
 * @Description:
 */
class HnMyActivityCenterAdapter :
        BaseQuickAdapter<HnMyActivityCenterModel.DBean.ListBean, BaseViewHolder>(R.layout.adapter_item_my_activity_center),
        LoadMoreModule {

    override fun convert(holder: BaseViewHolder, item: HnMyActivityCenterModel.DBean.ListBean) {
        holder.apply help@{
            item.let {
                holder.getView<FrescoImageView>(R.id.mIvImg).setControllerOriginal(it.activity_in_list_img)
                setText(R.id.mTvTitle, "${HnDateUtils.dateFormat(it.activity_start_time, "MM月dd日")}-${HnDateUtils.dateFormat(it.activity_end_time, "MM月dd日")}")

                setGone(R.id.ivActivityEndCover, "Y" != it.activity_end_flg)
                setGone(R.id.tvActivityEnd, "Y" != it.activity_end_flg)

                itemView.onClick { _ ->
                    HnWebActivity.luncher(context, "", it.activity_target_info, HnWebActivity.Other)
                }

            }

        }
    }

}