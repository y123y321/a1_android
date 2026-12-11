package com.hn.library.view

import android.content.Context
import android.util.AttributeSet
import android.view.View
import android.view.animation.Animation
import android.view.animation.AnimationUtils
import android.widget.FrameLayout
import com.hn.library.R

/**
 * @Author: weijun
 * @Date: 2021/4/25 9:44
 * @Description:
 */
class ExpandView @JvmOverloads constructor(
        context: Context,
        attrs: AttributeSet? = null,
        defStyle: Int = 0
) : FrameLayout(context, attrs, defStyle) {

    var isExpand = false
    private val mExpandAnimation by lazy {
        AnimationUtils.loadAnimation(context, R.anim.anim_expand).apply {
            setAnimationListener(object : Animation.AnimationListener {
                override fun onAnimationStart(animation: Animation) {}
                override fun onAnimationRepeat(animation: Animation) {}
                override fun onAnimationEnd(animation: Animation) {
                    visibility = View.VISIBLE
                }
            })
        }
    }
    private val mCollapseAnimation by lazy {
        AnimationUtils.loadAnimation(context, R.anim.anim_collapse).apply {
            setAnimationListener(object : Animation.AnimationListener {
                override fun onAnimationStart(animation: Animation) {}
                override fun onAnimationRepeat(animation: Animation) {}
                override fun onAnimationEnd(animation: Animation) {
                    visibility = View.GONE
                }
            })
        }
    }

    fun collapse() {
        if (isExpand) {
            isExpand = false
            clearAnimation()
            startAnimation(mCollapseAnimation)
        }
    }

    fun expand() {
        if (!isExpand) {
            isExpand = true
            clearAnimation()
            startAnimation(mExpandAnimation)
        }
    }

    //背景不一样，跟随背景
    fun expandWithBg(){
        if (!isExpand) {
            isExpand = true
            clearAnimation()
            visibility = View.INVISIBLE
            startAnimation(mExpandAnimation)
        }
    }

    fun setContentView(view : View){
        removeAllViews()
        addView(view)
    }
}