package com.yuyin.live.ui.setting.adapter

import android.graphics.drawable.AnimationDrawable
import android.widget.ImageView
import android.widget.TextView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.control.HnUserControl
import com.hn.library.fresco.FrescoImageView
import com.hn.library.utils.HnLogUtils
import com.rance.chatui.util.MediaManager
import com.reslibrarytwo.model.HnSkillSayHiModel
import com.yuyin.live.R
import com.hn.library.ext.getResColor
import com.hn.library.ext.getResDrawable
import com.hn.library.ext.otherwise
import com.hn.library.ext.yes
import com.hn.library.fresco.setControllerDefUrl

/**
 * @Author: weijun
 * @Date: 2021/4/23 15:46
 * @Description:
 */
class HnSayHelloEditAdapter :
        BaseQuickAdapter<HnSkillSayHiModel.DBean.ListBean, BaseViewHolder>(R.layout.adapter_setting_edit_say_hello_item){

    init {
        addChildClickViewIds(R.id.tvStatus)
    }

    override fun convert(holder: BaseViewHolder, item: HnSkillSayHiModel.DBean.ListBean) {
        holder.apply {
            item.apply item@{
                getView<FrescoImageView>(R.id.ivHeader).setControllerDefUrl(HnUserControl.getInstance().userAvatar)

                ("1" == category).yes {
                    //语音
                    setGone(R.id.tvContent, true)
                    setGone(R.id.rlVoice, false)
                    setText(R.id.tvVoice, "$voice_duration”")
                }.otherwise {
                    //文字
                    setGone(R.id.tvContent, false)
                    setGone(R.id.rlVoice, true)
                    setText(R.id.tvVoice, "")
                }

                getView<TextView>(R.id.tvContent).apply {
                    text = content
                    background = context.getResDrawable((0 == this@item.id).yes { R.drawable.shape_chat_right_bg }.otherwise { R.drawable.shape_chat_right_bg_gray })
                    setTextColor(context.getResColor((0 == this@item.id).yes { R.color.comm_text_color_white }.otherwise { R.color.comm_text_color_black }))
                }
                setGone(R.id.tvStatus, 0 == id)
                setText(R.id.tvStatus, when (status) {
                    "0" -> "审核中"
                    "1" -> "删除"
                    else -> ""
                })

                getView<ImageView>(R.id.iv_voice_tint).apply {
                    isPlaying.yes {
                        setImageResource(R.drawable.voice_edit_say_hi)
                        (drawable as AnimationDrawable).start()
                        MediaManager.pause()
                        HnLogUtils.logMediaPlayRelease(javaClass.simpleName)
                        MediaManager.release()
                        MediaManager.playSound(content) {
                            HnLogUtils.e("", "播放完成")
                            setImageResource(R.drawable.chat_yy3_black)
                            MediaManager.pause()
                            HnLogUtils.logMediaPlayRelease(javaClass.simpleName)
                            MediaManager.release()
                        }
                    }.otherwise {
                        setImageResource(R.drawable.chat_yy3_black)
                    }
                }

            }
        }
    }

    fun stopVoicePlay(){
        MediaManager.pause()
        HnLogUtils.logMediaPlayRelease(javaClass.simpleName)
        MediaManager.release()
        data.forEach {
            it.isPlaying = false
        }
        notifyDataSetChanged()
    }
}