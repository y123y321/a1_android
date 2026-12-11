package com.yuyin.live.ui.skill.adapter

import com.hn.library.utils.HnColorfulNicknameUtil

import android.text.TextUtils
import android.view.View
import android.view.animation.AlphaAnimation
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.module.LoadMoreModule
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.google.gson.Gson
import com.hn.library.config.HnConstants
import com.hn.library.control.HnUserControl
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerDefUrl
import com.hn.library.utils.DateUtils
import com.hn.library.utils.HnToastUtils
import com.rance.chatui.enity.IMMessageImpl
import com.rance.chatui.enity.MessageBuilder
import com.rance.chatui.enity.MessageInfo
import com.rance.chatui.enity.MessageType
import com.reslibrarytwo.model.HnSkillGoldModel
import com.reslibrarytwo.model.HnSkillSayHiToGoldModel
import com.tencent.imsdk.*
import com.yuyin.live.R
import com.hn.library.ext.*
import com.rance.chatui.imsdk.ChatSendMessageUtil
import com.tencent.imsdk.v2.V2TIMMessage

/**
 * @Author: weijun
 * @Date: 2021/4/22 9:50
 * @Description:
 */
class HnSkillGoldChildAdapter(val fragmentPos: Int) :
    BaseQuickAdapter<HnSkillGoldModel.DBean.ListBean, BaseViewHolder>(R.layout.adapter_skill_gold_child_item),
    LoadMoreModule {

    init {
        addChildClickViewIds(R.id.tvSayHello)
    }

    private var alphaAnim: AlphaAnimation? = null
    private val isHome = fragmentPos != 0 && fragmentPos != 1 && fragmentPos != 2

    override fun convert(holder: BaseViewHolder, item: HnSkillGoldModel.DBean.ListBean) {
        holder.apply {
            item.apply {
                getView<FrescoImageView>(R.id.mIvHead).setControllerDefUrl(user_avatar)
                setText(R.id.tvName, HnColorfulNicknameUtil.buildNickname(user_nickname, user_colorful_nickname))


//                setVisible(R.id.mSpTvOnline, "Y" == user_online_flg)
                if ("Y" == user_online_flg) {
                    setVisible(R.id.tvOnline, true)
                    setVisible(R.id.tvOffline, false)
                }else {
                    setVisible(R.id.tvOnline, false)
                    setVisible(R.id.tvOffline, true)
                }
//                setText(R.id.mTvSexAndAge, DateUtils.getAge(item.user_birth).toString())
                getView<View>(R.id.mTvSexAndAge).isSelected = HnConstants.GIRL == item.user_gender
                setText(R.id.tvPro, DateUtils.getUserStar(user_birth))
//                when (fragmentPos){//0:我的金主  1:活跃金主  2:新客  3:首页
//                    0 -> {
//                        setGone(R.id.tvSign, true)
//                        setGone(R.id.tvTag1, false)
//                        setGone(R.id.tvTag2, false)
//                        setText(R.id.tvTag1, "下单${total_order_times}次")
//                        setText(R.id.tvTag2, "${total_technician_coin}${HnAppConfigUtil.getDiamondName()}")
//                    }
//                    1 -> {
//                        setGone(R.id.tvSign, true)
//                        setGone(R.id.tvTag1, false)
//                        setGone(R.id.tvTag2, true)
//                        setText(R.id.tvTag1, "${DateUtils.getStandardDate(user_logout_time.toLong())}活跃")
//                    }
//                    2 -> {
//                        setGone(R.id.tvSign, true)
//                        setGone(R.id.tvTag1, false)
//                        setGone(R.id.tvTag2, false)
//                        setText(R.id.tvTag1, "新客")
//                        ("N" != user_online_flg).yes {
//                            setText(R.id.tvTag2, "在线")
//                        }.otherwise {
//                            setText(R.id.tvTag2, DateUtils.getStandardDate(user_logout_time.toLong()))
//                        }
//                    }
//                    3 -> {
//                setGone(R.id.tvSign, false)
//                setGone(R.id.tvTag1, true)
//                setGone(R.id.tvTag2, true)
                setText(
                    R.id.tvSign,
                    TextUtils.isEmpty(user_intro).yes { "这个人很懒，没有签名哦～" }.otherwise { user_intro })
//                    }
//                }
                setGone(R.id.tvSayHello, "N" == say_hi_can_flg)
//                isShowAnim.yes {
//                    (alphaAnim == null).yes {
//                        alphaAnim = AlphaAnimation(1.0f, 0.0f).apply {
//                            duration = 300
//                            fillAfter = true
//                            setAnimationListener(object : Animation.AnimationListener {
//                                override fun onAnimationStart(animation: Animation?) {}
//                                override fun onAnimationEnd(animation: Animation?) {
////                                    setGone(R.id.tvSayHello, true)
//                                    getView<TextView>(R.id.tvSayHello).clearAnimation()
//                                }
//
//                                override fun onAnimationRepeat(animation: Animation?) {}
//                            })
//                        }
//                    }
//                    startHideAnim(getView<TextView>(R.id.tvSayHello))
//                }
            }
        }
    }

    private fun startHideAnim(view: View) {
        view.apply {
            clearAnimation()
            visible(false)
            alphaAnim?.let { startAnimation(it) }
        }
    }

    fun sendSayHiMessage(d: HnSkillSayHiToGoldModel.DBean) {
        d.apply d@{
            ("1" == category).yes {//语音
                bindMsgData(
                    MessageInfo(
                        MessageBuilder.createAudioMessage(
                            toUserId,
                            MessageType.P2P,
                            this@d.content,
                            duration.toLong()
                        ).run audioMsg@{
                            readType = MessageType.READ_NORAML
                            file.fileUrl = this@d.content
                            toUser = IMMessageImpl.UserBean(userAvatar, toUserId, userNickName)
                            fromUser = IMMessageImpl.UserBean(
                                HnUserControl.getInstance().userAvatar,
                                HnUserControl.getInstance().userId,
                                HnUserControl.getInstance().userName
                            )
                            extra_type = "technician_say_hi"
                            this
                        }),
                    toUserId, pos
                )
            }.otherwise {//文字
                bindMsgData(
                    MessageInfo(
                        MessageBuilder.createTextMessage(toUserId, MessageType.P2P, content)
                            .run textMsg@{
                                readType = MessageType.READ_NORAML
                                toUser = IMMessageImpl.UserBean(userAvatar, toUserId, userNickName)
                                fromUser = IMMessageImpl.UserBean(
                                    HnUserControl.getInstance().userAvatar,
                                    HnUserControl.getInstance().userId,
                                    HnUserControl.getInstance().userName
                                )
                                this
                            }),
                    toUserId, pos
                )
            }
        }
    }


    private fun bindMsgData(messageInfo: MessageInfo, toUserId: String, pos: Int) {
        ChatSendMessageUtil.getInstence().sendP2PMessage(toUserId,messageInfo,true,object  :ChatSendMessageUtil.OnMessageSendListener{
            override fun onSuccess(
                messageInfo: MessageInfo?,
                msg: V2TIMMessage?,
                isStranger: String?
            ) {
                if (pos < 0 || pos >= data.size) return
                data[pos].say_hi_can_flg = "N"
                data[pos].isShowAnim = true
                val adapterPosition = pos + headerLayoutCount
                getViewByPosition(adapterPosition, R.id.tvSayHello)?.visible(false)
                notifyItemChanged(adapterPosition)
                HnToastUtils.showBottomToast("打招呼成功")
            }

            override fun onFailure(
                code: Int,
                desc: String?,
                msg: V2TIMMessage?,
                messageInfo: MessageInfo?,
                forbid: Boolean
            ) {
                desc?.let {
                    (TextUtils.isEmpty(it)).no {
                        HnToastUtils.showCenterToast(it)
                    }
                }
            }
        })
    }



}
