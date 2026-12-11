package com.yuyin.live.ui.userhome.adapter

import android.os.Build
import android.widget.LinearLayout
import android.widget.RelativeLayout
import android.widget.Switch
import androidx.annotation.RequiresApi
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.fresco.*
import com.rance.chatui.util.MediaManager
import com.reslibrarytwo.model.HnSkillUserListModel
import com.yuyin.live.R

/**
 * @Author: weijun
 * @Date: 2021/4/2 18:46
 * @Description:
 */
class HnUserHomeSkillNewAdapter(private val isMe: Boolean) : BaseQuickAdapter<HnSkillUserListModel.DBean.ListBean, BaseViewHolder>(R.layout.adapter_userhome_skill_newitem) {
    init {
        addChildClickViewIds(R.id.mRlRoot)
    }

    @RequiresApi(Build.VERSION_CODES.M)
    override fun convert(holder: BaseViewHolder, item: HnSkillUserListModel.DBean.ListBean) {
        holder.apply {
            item.apply {
//                getView<TextView>(R.id.mTvOrders).visible(!isMe)
                getView<FrescoImageView>(R.id.mIvImg).setControllerDefUrl(skill_icon_v3)
//                setText(R.id.mTvSkillName, skill_name)


                if(skill_name == "点唱"){
                    getView<RelativeLayout>(R.id.lvChat).setBackgroundResource(R.drawable.shape_white_radius_12_skill1)
                }else if(skill_name == "语聊"){
                    getView<RelativeLayout>(R.id.lvChat).setBackgroundResource(R.drawable.shape_white_radius_12_skill2)

                }else if(skill_name=="虚拟恋人"){
                    getView<RelativeLayout>(R.id.lvChat).setBackgroundResource(R.drawable.shape_white_radius_12_skill3)

                }else if(skill_name=="游戏"){
                    getView<RelativeLayout>(R.id.lvChat).setBackgroundResource(R.drawable.shape_white_radius_12_skill4)

                }else if(skill_name=="哄睡叫醒"){
                    getView<RelativeLayout>(R.id.lvChat).setBackgroundResource(R.drawable.shape_white_radius_12_skill5)
                }else {
                    getView<RelativeLayout>(R.id.lvChat).setBackgroundResource(R.drawable.shape_white_radius_12_skill)

                }

//
            }
        }
    }

    fun setPlayingStop() {
        MediaManager.pause()
        MediaManager.release()
//        mIvPlay = null
    }
}