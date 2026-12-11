package com.yuyin.live.ui.newuser.adapter

import com.hn.library.utils.HnColorfulNicknameUtil

import android.text.TextUtils
import android.widget.ImageView
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.module.LoadMoreModule
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.config.HnConstants
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.Width_Size_Min
import com.hn.library.fresco.setControllerDefRes
import com.hn.library.recycler.HnLinearLayoutManager
import com.hn.library.utils.DateUtils
import com.hn.library.utils.HnLogUtils
import com.hn.library.utils.HnPrefUtils
import com.hn.library.utils.HnToastUtils
import com.rance.chatui.util.MediaManager
import com.reslibrarytwo.model.HnNewMarketUserModel
import com.yuyin.live.R
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity
import com.hn.library.ext.getResDrawable
import com.hn.library.ext.onClick
import com.hn.library.fresco.setControllerDefUrlNoPlace

/**
 * @Author: weijun
 * @Date: 2021/12/10 11:59
 * @Description:
 */
class HnNewUserMarketAdapter : BaseQuickAdapter<HnNewMarketUserModel.DBean.ListBean, BaseViewHolder>(R.layout.adapter_new_user_market_item), LoadMoreModule {

    private var ivPlay: ImageView? = null
    private var mIvAnimAnim: FrescoImageView? = null
    private var mPlayVoiceUserId = ""

//    private val tempUrl = "https://tiantong-1259630769.file.myqcloud.com/voice/2021/05/03/1620021727108.amr"

    lateinit var mSkillOrderClickListener: (userId: String, userName: String, userHead: String,
                                            skillId: String,
                                            skill_icon: String,
                                            skill_name: String,
                                            skill_type: String,
                                            skill_unit: String,
                                            skill_price: String) -> Unit

    override fun convert(holder: BaseViewHolder, item: HnNewMarketUserModel.DBean.ListBean) {
        holder.apply {
            item.apply {
                getView<FrescoImageView>(R.id.mIvHead).setControllerDefUrlNoPlace(user_avatar)
                setText(R.id.tvName, HnColorfulNicknameUtil.buildNickname(user_nickname, user_colorful_nickname))
                getView<TextView>(R.id.mTvSexAndAge).apply {
                    isSelected = HnConstants.BOY != user_gender
                    text = "${DateUtils.getAge(user_birth)}"
                    background = context.getResDrawable(if (HnConstants.BOY == user_gender) R.drawable.shape_sex_boy else R.drawable.shape_sex_gril)
                }
                getView<TextView>(R.id.mTvOnline).apply {
                    isSelected = HnConstants.BOY != user_gender
                    text = user_sound_type
                }
                setGone(R.id.homeLine, user_sound_type.isNullOrEmpty())
                setText(R.id.tvContent, market_user_desc)
                setGone(R.id.rlVoice, market_user_voice_url.isNullOrEmpty())
                getView<FrescoImageView>(R.id.mIvAnim).setControllerDefRes(R.drawable.icon_main_wave_gif_big_1)
                setText(R.id.mTvLong, "$market_user_duration''")

                getView<RecyclerView>(R.id.rvSkill).apply {
                    layoutManager = object : HnLinearLayoutManager(context) {
                        override fun canScrollVertically(): Boolean = false
                    }
                    adapter = HnNewUserMarketChildAdapter().apply ca@{
                        takeIf { skill_list != null && skill_list.isNotEmpty() }?.run { this@ca.setList(skill_list) }
                        mDownOrderListener = { skillId, skillIcon, skillName, skill_market_accompany, skill_market_unit, skill_market_coin ->
                            mSkillOrderClickListener.invoke(user_id, user_nickname, user_avatar, skillId, skillIcon, skillName, skill_market_accompany, skill_market_unit, skill_market_coin)
                        }
                    }
                }

                getView<FrescoImageView>(R.id.mIvHead).onClick { HnUserHomeActivity.luncher(context, user_id) }
                getView<RelativeLayout>(R.id.rlVoice).onClick {
                    if (HnPrefUtils.getBoolean(HnConstants.Setting.IS_IN_CALL_VOICE, false)) {
                        HnToastUtils.showCenterToast("当前正在通话中，结束通话再来吧")
                        return@onClick
                    }
                    mIvAnimAnim?.setControllerDefRes(R.drawable.icon_main_wave_gif_big_1)
                    ivPlay?.setImageResource(R.drawable.icon_new_user_market_voice_play)
                    mIvAnimAnim = null
                    ivPlay = null
                    MediaManager.pause()
                    MediaManager.release()
                    HnLogUtils.logMediaPlayRelease(javaClass.simpleName)

                    if (!TextUtils.isEmpty(mPlayVoiceUserId) && mPlayVoiceUserId == user_id) {
                        mPlayVoiceUserId = ""
                    } else if (!TextUtils.isEmpty(market_user_voice_url) && market_user_voice_url.startsWith("http")) {
                        mPlayVoiceUserId = user_id
                        ivPlay = getView(R.id.ivPlay)
                        ivPlay?.setImageResource(R.drawable.icon_new_user_market_voice_pause)
                        mIvAnimAnim = getView(R.id.mIvAnim)
                        mIvAnimAnim?.setControllerDefRes(R.drawable.icon_main_wave_gif_big, Width_Size_Min)
                        MediaManager.playSound(market_user_voice_url) { setPlayingStop() }
                    }

                }
            }
        }
    }

    fun setPlayingStop() {
        MediaManager.pause()
        MediaManager.release()
        HnLogUtils.logMediaPlayRelease(javaClass.simpleName)
        mPlayVoiceUserId = ""
        mIvAnimAnim?.setControllerDefRes(R.drawable.icon_main_wave_gif_big_1)
        ivPlay?.setImageResource(R.drawable.icon_new_user_market_voice_play)
        mIvAnimAnim = null
        ivPlay = null
    }
}