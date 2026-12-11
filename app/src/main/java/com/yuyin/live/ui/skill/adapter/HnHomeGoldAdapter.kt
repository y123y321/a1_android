package com.yuyin.live.ui.skill.adapter

import com.hn.library.utils.HnColorfulNicknameUtil

import android.text.TextUtils
import android.widget.TextView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.module.LoadMoreModule
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.config.HnConstants
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerDefUrl
import com.hn.library.utils.DateUtils
import com.reslibrarytwo.model.HnSkillGoldModel
import com.yuyin.live.R
import com.hn.library.ext.getResColor
import com.hn.library.ext.otherwise
import com.hn.library.ext.yes

/**
 * @Author: weijun
 * @Date: 2021/4/21 15:53
 * @Description:首页金主列表
 */
class HnHomeGoldAdapter :
        BaseQuickAdapter<HnSkillGoldModel.DBean.ListBean, BaseViewHolder>(R.layout.adapter_home_gold_item),LoadMoreModule {

    init {
        addChildClickViewIds(R.id.tvSayHello)
    }

    override fun convert(holder: BaseViewHolder, item: HnSkillGoldModel.DBean.ListBean) {
        holder.apply {
            item.apply {
                getView<FrescoImageView>(R.id.mIvHead).setControllerDefUrl( user_avatar)
                setText(R.id.tvName, HnColorfulNicknameUtil.buildNickname(user_nickname, user_colorful_nickname))
                getView<TextView>(R.id.tvSex).apply {
                    text = "${DateUtils.getAge(user_birth)}"
                    isSelected = HnConstants.BOY != user_gender
                }
                ("N" != user_online_flg).yes {
                    setText(R.id.tvOnlineFlg, "在线")
                    setTextColor(R.id.tvOnlineFlg,context.getResColor(R.color.room_text_color_green))
                }.otherwise {
                    setText(R.id.tvOnlineFlg, "离线")
                    setTextColor(R.id.tvOnlineFlg,context.getResColor(R.color.comm_color_offline_bg))
                }
                setGone(R.id.tvSayHello,"N" == say_hi_can_flg)
                setText(R.id.tvSign,(TextUtils.isEmpty(user_intro)).yes { "这个人很懒，没有签名哦～" }.otherwise { user_intro })
            }
        }
    }
}