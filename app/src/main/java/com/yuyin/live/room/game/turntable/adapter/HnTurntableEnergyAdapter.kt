package com.yuyin.live.room.game.turntable.adapter

import android.graphics.Matrix
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.RelativeLayout
import androidx.constraintlayout.widget.ConstraintLayout
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerOriginal
import com.hn.library.fresco.setGlideGif
import com.hn.library.utils.HnLogUtils
import com.hn.library.utils.HnUtils
import com.opensource.svgaplayer.SVGAImageView
import com.opensource.svgaplayer.SVGAParser
import com.opensource.svgaplayer.SVGAVideoEntity
import com.yuyin.live.R
import com.hn.library.ext.getResDrawable
import com.hn.library.ext.onClick
import com.hn.library.ext.visible
import com.hn.library.fresco.setControllerDefRes
import com.yuyin.live.room.game.turntable.model.HnTurntableInfoModel

/**
 * @Author: weijun
 * @Date: 2021/8/31 17:29
 * @Description:
 */
class HnTurntableEnergyAdapter(private val isEnergy: Boolean):
        BaseMultiItemQuickAdapter<HnTurntableInfoModel.DBean.RewardListBean, BaseViewHolder>(){


    var mLastPosition = -1

    companion object{
        const val TURNTABLE_NORMAL = 0
        const val TURNTABLE_PROGRESS = 1
    }

    init {
        addItemType(TURNTABLE_NORMAL, R.layout.adapter_turntable_normal)
        addItemType(TURNTABLE_PROGRESS, R.layout.adapter_turntable_progress)
    }

    override fun convert(holder: BaseViewHolder, item: HnTurntableInfoModel.DBean.RewardListBean) {
        holder.apply {
            item.apply {
                if ("-999" == turntable_detail_id){
                    when(itemType){
                        TURNTABLE_NORMAL -> {

                        }
                        TURNTABLE_PROGRESS -> {
                            getView<ImageView>(R.id.ivProgress).apply {
                                setGlideGif(R.drawable.icon_gif_turntable_progress)
                            }
                        }
                    }
                }else{
                    when(itemType){
                        TURNTABLE_NORMAL -> {
                            getView<ConstraintLayout>(R.id.clroot).background = context.getResDrawable(
                                    if (isPress) R.drawable.icon_turntable_normal_bg_select else {
                                        if (isEnergy) R.drawable.icon_turntable_normal_bg else R.drawable.icon_turntable_normal_bg_luxury
                                    }
                            )
                            when(turntable_detail_extra_id){
                                "-1"->{
                                    getView<FrescoImageView>(R.id.fivGift).setControllerDefRes(R.drawable.icon_turntable_fragment_gift)

                                }
                                "-2"->{
                                    getView<FrescoImageView>(R.id.fivGift).setControllerDefRes(R.drawable.icon_turntable_fragment_wear)

                                }
                                else->{
                                    getView<FrescoImageView>(R.id.fivGift).setControllerOriginal(turntable_detail_extra_icon)

                                }
                            }
                            setText(R.id.tvGiftName, "${turntable_detail_extra_name}x$turntable_detail_extra_number")
                        }
                        TURNTABLE_PROGRESS -> {
                            getView<RelativeLayout>(R.id.clroot).background = context.getResDrawable(if (isEnergy) R.drawable.icon_turntable_progress_bg else R.drawable.icon_turntable_progress_bg_luxury)
                            setText(R.id.tvProgress, "${currentProgress}抽/${maxProgress}抽")
                            getView<ImageView>(R.id.ivProgress).apply {
                                setGlideGif(R.drawable.icon_gif_turntable_progress)
                            }
                            getView<ImageView>(R.id.ivRight).apply {
                                layoutParams = (layoutParams as RelativeLayout.LayoutParams).apply rlBg@{
                                    this@rlBg.width = (HnUtils.dp2px(resources, 72.0f) * (1 - currentProgress.toFloat() / maxProgress.toFloat())).toInt()
                                    this@rlBg.addRule(RelativeLayout.CENTER_VERTICAL)
                                    this@rlBg.leftMargin = HnUtils.dp2px(resources, 1.0f).toInt()
                                    this@rlBg.rightMargin = HnUtils.dp2px(resources, 1.0f).toInt()
                                    this@rlBg.topMargin = HnUtils.dp2px(resources, 1.0f).toInt()
                                    this@rlBg.bottomMargin = HnUtils.dp2px(resources, 1.0f).toInt()
                                }
                            }

                        }
                    }
                }
            }
        }
    }

    fun updatePressState(pressed_position: Int){
        takeUnless { pressed_position >= data.size } ?.run {
            data[pressed_position].isPress = true
        }
        notifyItemChanged(pressed_position)
        takeIf { mLastPosition >= 0 && mLastPosition < data.size } ?.run {
            data[mLastPosition].isPress = false
        }
        notifyItemChanged(mLastPosition)
        mLastPosition = pressed_position
    }

    fun updateProgress(newProgress: Int){
        takeIf { data.size > 5 && data[5].itemType == TURNTABLE_PROGRESS } ?.run {
            data[5].apply {
                currentProgress = newProgress
//                (getViewByPosition(5,R.id.tvProgress) as TextView?)?.apply {
//                    text = "${currentProgress}抽/${maxProgress}抽"
//                }
//                (getViewByPosition(5,R.id.progressBar) as ProgressBar?)?.apply {
//                    progress = currentProgress
//                }
            }
            notifyItemChanged(5)
        }
    }

    lateinit var mListener: (String) -> Unit
    fun setListener(listener: (String) -> Unit) {
        this.mListener = listener
    }


}