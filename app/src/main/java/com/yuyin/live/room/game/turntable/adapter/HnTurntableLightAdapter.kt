package com.yuyin.live.room.game.turntable.adapter

import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.view.View
import android.view.animation.Animation
import android.widget.ImageView
import android.widget.RelativeLayout
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.svga.loadSVGAFromAssets
import com.opensource.svgaplayer.SVGAImageView
import com.opensource.svgaplayer.SVGAParser
import com.opensource.svgaplayer.SVGAVideoEntity
import com.yuyin.live.R
import com.hn.library.ext.onClick
import com.hn.library.ext.visible

/**
 * @Author: weijun
 * @Date: 2021/9/6 16:32
 * @Description:
 */
class HnTurntableLightAdapter:BaseQuickAdapter<Int, BaseViewHolder>(R.layout.adapter_turntable_light) {
    override fun convert(holder: BaseViewHolder, item: Int) {
        holder.apply {
            getView<SVGAImageView>(R.id.svgaImageView).apply {
//                visible(item != 5)
                visible(false)
                if (!isAnimating){
                    loadSVGAFromAssets(this, "game/svga_turntable_star.svga", complete = { videoItem ->
                        setVideoItem(videoItem)
                        stepToFrame(0, true)
                    })
                }
            }
            getView<ImageView>(R.id.ivStar1).apply {
                visible(item != 5)
                startScaleAnim(this)
            }
            getView<ImageView>(R.id.ivStar2).apply {
                visible(item != 5)
                startScaleAnim(this)
            }
            getView<ImageView>(R.id.ivStar3).apply {
                visible(item != 5)
                startScaleAnim(this)
            }

            if (item == 5){
                getView<RelativeLayout>(R.id.rlRoot).onClick { onItemChildClickListener.onGiftLogoClick() }
            }
        }
    }

    private fun startScaleAnim(view: View) {
        AnimatorSet().apply {
            duration = (1000..3000).random().toLong()
            playTogether(
//                    ObjectAnimator.ofFloat(view, "alpha", 1f, 0.3f, 1f).apply {
//                        repeatCount = Animation.INFINITE
//                    },
                    ObjectAnimator.ofFloat(view, "scaleX", 0f, 1f, 0f).apply {
                        repeatCount = Animation.INFINITE
                    },
                    ObjectAnimator.ofFloat(view, "scaleY", 0f, 1f, 0f).apply {
                        repeatCount = Animation.INFINITE
                    },
            )
            start()
        }
    }

    private lateinit var onItemChildClickListener:OnItemChildClickListener

    fun setOnItemChildClickListener(listener: Builder.() -> Unit){
        this.onItemChildClickListener = Builder().apply { listener() }
    }

    interface OnItemChildClickListener{
        fun onGiftLogoClick()
        fun onNormalItemClick()
    }

    inner class Builder:OnItemChildClickListener{
        private lateinit var onGiftLogoClickVal: () -> Unit
        private lateinit var onNormalItemClickVal: () -> Unit
        override fun onGiftLogoClick() {
            onGiftLogoClickVal.invoke()
        }
        override fun onNormalItemClick() {
            onNormalItemClickVal.invoke()
        }
        fun onGiftLogoClickFun(listener: () -> Unit){
            onGiftLogoClickVal = listener
        }
        fun onNormalItemClickFun(listener: () -> Unit){
            onNormalItemClickVal = listener
        }
    }
}