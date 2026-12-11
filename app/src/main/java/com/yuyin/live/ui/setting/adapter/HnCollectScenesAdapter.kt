package com.yuyin.live.ui.setting.adapter

import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.reslibrarytwo.model.HnCollectInfoListModel
import com.yuyin.live.R

/**
 * 创建日期：2022/5/9 2:08 下午
 * @author lixiaodong
 * @version 1.0
 * 类说明：
 */
class HnCollectScenesAdapter(data: MutableList<HnCollectInfoListModel.CollectInfoScene>) :
    BaseQuickAdapter<HnCollectInfoListModel.CollectInfoScene, BaseViewHolder>(
        R.layout.adapter_collect_scenes_list,
        data
    ) {
    override fun convert(holder: BaseViewHolder, item: HnCollectInfoListModel.CollectInfoScene) {
        holder.apply {
            setText(R.id.tv_scenes, item.collect_info_scene_remark)
            setText(R.id.tv_collect_count, "${item.collect_info_times}次")
        }
    }
}