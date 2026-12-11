package com.yuyin.live.ui.skill.adapter

import com.hn.library.utils.HnColorfulNicknameUtil

import android.text.TextUtils
import android.widget.TextView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.module.LoadMoreModule
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerDefUrl
import com.hn.library.utils.DateUtils
import com.yuyin.live.R
import com.hn.library.ext.getResColor
import com.hn.library.ext.visible
import com.reslibrarytwo.model.HnSkillOrderCenterModel

/**
 * @Author: weijun
 * @Date: 2021/6/17 12:07
 * @Description:
 */
class HnOrderMessageNewAdapter :
        BaseQuickAdapter<HnSkillOrderCenterModel.DBean.ListBean, BaseViewHolder>(R.layout.adapter_order_message_new), LoadMoreModule{

    init {
        addChildClickViewIds(R.id.tvGetOrder)
    }

    override fun convert(holder: BaseViewHolder, item: HnSkillOrderCenterModel.DBean.ListBean) {
        holder.apply {
            item.apply {
                getView<FrescoImageView>(R.id.ivHeader).setControllerDefUrl(user_avatar)
                setText(R.id.tvName, HnColorfulNicknameUtil.buildNickname(user_nickname, user_colorful_nickname))
                setText(R.id.tvSkillProject, skill_name)
//                setText(R.id.tvSkillType, accompany_type)
//                setText(R.id.tvSkillTime, skill_unit)
                setText(R.id.tvSkillPrice, order_coin)

                //用户派单
                if (TextUtils.isEmpty(room_id) || "0" == room_id) {
                    //心动信号没有 期望描述、倒计时
                    if (order_category == "heartbeat_order") {
                        setGone(R.id.tvSkillExpectHint, true)
                        setGone(R.id.tvSkillExpect, true)
                        setGone(R.id.tvCountDown, accept_status != "unacceptable")
                        setText(R.id.tvCountDown, "已过期")
                    } else {
                        setGone(R.id.tvSkillExpectHint, false)
                        setGone(R.id.tvSkillExpect, false)
                        setGone(R.id.tvCountDown, false)

                        setText(R.id.tvSkillExpect, if (TextUtils.isEmpty(wish_desc)) "无" else wish_desc)

                        getView<TextView>(R.id.tvCountDown).apply {
                            val diffTime = countdown - (System.currentTimeMillis() / 1000)
                            text = if (diffTime <= 0) {
                                setTextColor(context.getResColor(R.color.comm_text_color_black_s))
                                status
                            } else {
                                setTextColor(context.getResColor(R.color.comm_text_color_black))
                                status + DateUtils.secondToTime(diffTime)
                            }
                        }
                    }

                    getView<TextView>(R.id.tvGetOrder).apply {
                        if (order_category != "heartbeat_order"){
                            visible(countdown > 0)
                        }else{
                            visible(true)
                        }
                        when (accept_status) {
                            "acceptable" -> {
                                text = "抢单"
                                isSelected = true
                                visible(true)
                            }
                            "accepted" -> {
                                text = "已抢单"
                                isSelected = false
                                visible(true)
                            }
                            else -> {
                                visible(false)
                            }
                        }
                    }

                } else {
                    //派单厅来的
                    if (TextUtils.isEmpty(wish_desc)) {
                        setGone(R.id.tvSkillExpectHint, true)
                        setGone(R.id.tvSkillExpect, true)
                    } else {
                        setGone(R.id.tvSkillExpectHint, false)
                        setGone(R.id.tvSkillExpect, false)
                        setText(R.id.tvSkillExpect, "$wish_desc")
                    }
                    if (order_category == "heartbeat_order") {
                        setGone(R.id.tvCountDown, accept_status != "unacceptable")
                        setText(R.id.tvCountDown, "已过期")
                    } else {
                        setGone(R.id.tvCountDown, false)
                        getView<TextView>(R.id.tvCountDown).setTextColor(context.getResColor(R.color.comm_text_color_black_s))
                        getView<TextView>(R.id.tvCountDown).text = status
                    }
                    getView<TextView>(R.id.tvGetOrder).visible(false)
                }

            }
        }
    }
}