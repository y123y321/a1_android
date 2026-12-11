package com.yuyin.live.ui.home.adapter

import com.hn.library.utils.HnColorfulNicknameUtil

import android.text.TextUtils
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.config.HnConstants
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.Width_Size_Min
import com.hn.library.fresco.setControllerDefRes
import com.hn.library.fresco.setControllerDefUrl
import com.hn.library.utils.DateUtils
import com.hn.library.utils.HnLogUtils
import com.hn.library.utils.HnPrefUtils
import com.hn.library.utils.HnToastUtils
import com.rance.chatui.util.MediaManager
import com.reslibrarytwo.model.HnNowCallEarUserGetModel
import com.yuyin.live.R
import com.hn.library.ext.getResDrawable
import com.hn.library.ext.onClick

/**
 * @Author: weijun
 * @Date: 2021/6/23 14:37
 * @Description:
 */
class HnHomeNowCallEarUserCardAdapter :
        BaseQuickAdapter<HnNowCallEarUserGetModel, BaseViewHolder>(R.layout.adapter_home_now_call_ear_user_item){

    private var mIvAnimAnim:FrescoImageView ?= null
    private var ivPlay:ImageView ?= null
    private var mPlayVoiceUserId = ""

    init {
        addChildClickViewIds(R.id.tvPick)
    }

    override fun convert(holder: BaseViewHolder, item: HnNowCallEarUserGetModel) {
        holder.apply {
            item.apply {
                getView<FrescoImageView>(R.id.ivHeader).setControllerDefUrl(user_avatar)
                setText(R.id.tvName, HnColorfulNicknameUtil.buildNickname(user_nickname, user_colorful_nickname))
                getView<TextView>(R.id.tvSex).apply {
                    text = "${DateUtils.getAge(user_birth)}"
                    background = if (user_gender == HnConstants.GIRL){
                        setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_gender_white_girl, 0, 0, 0)
                        setText(R.id.tvPick, "选她")
                        context.getResDrawable(R.drawable.shape_bg_sex_girl)
                    }else{
                        setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_gender_white_boy, 0, 0, 0)
                        setText(R.id.tvPick, "选他")
                        context.getResDrawable(R.drawable.shape_bg_sex_boy)
                    }
                }
                setGone(R.id.tvSound, TextUtils.isEmpty(user_constellation))
                setText(R.id.tvSound, user_constellation)
                setText(R.id.mTvLong, technician_voice_duration)

                getView<FrescoImageView>(R.id.mIvAnim).setControllerDefRes(R.drawable.icon_white_wave_gif_big_1)
                getView<LinearLayout>(R.id.rlVoice).onClick {
                    if (HnPrefUtils.getBoolean(HnConstants.Setting.IS_IN_CALL_VOICE, false)) {
                        HnToastUtils.showCenterToast("当前正在通话中，结束通话再来吧")
                        return@onClick
                    }
                    mIvAnimAnim?.setControllerDefRes(R.drawable.icon_white_wave_gif_big_1)
                    ivPlay?.setImageResource(R.drawable.icon_skill_voice_play)
                    mIvAnimAnim = null
                    ivPlay = null
                    MediaManager.pause()
                    HnLogUtils.logMediaPlayRelease(javaClass.simpleName)
                    MediaManager.release()
                    if (!TextUtils.isEmpty(mPlayVoiceUserId) && mPlayVoiceUserId == user_id) {
                        mPlayVoiceUserId = ""
                    } else if (!TextUtils.isEmpty(item.technician_voice_intro) && technician_voice_intro.startsWith("http")) {
                        mPlayVoiceUserId = user_id
                        ivPlay = getView(R.id.ivPlay)
                        ivPlay?.setImageResource(R.drawable.icon_skill_voice_pause)
                        mIvAnimAnim = getView(R.id.mIvAnim)
                        mIvAnimAnim?.let {
                            it.setControllerDefRes(R.drawable.icon_white_wave_gif_big, Width_Size_Min)
                        }
                        MediaManager.playSound(technician_voice_intro){
                            setPlayingStop()
                        }
                    }


                }
            }
        }
    }

    fun setPlayingStop() {
        MediaManager.pause()
        HnLogUtils.logMediaPlayRelease(javaClass.simpleName)
        MediaManager.release()
        mPlayVoiceUserId = ""
        mIvAnimAnim?.setControllerDefRes(R.drawable.icon_white_wave_gif_big_1)
        ivPlay?.setImageResource(R.drawable.icon_skill_voice_play)
        mIvAnimAnim = null
        ivPlay = null
    }
}