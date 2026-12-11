package com.yuyin.live.ui.user.dialog


import android.animation.*
import android.content.DialogInterface
import android.os.Bundle
import android.view.View
import android.view.ViewTreeObserver
import android.view.animation.Animation
import android.view.animation.LinearInterpolator
import android.widget.ImageView
import android.widget.TextView
import com.hn.library.control.HnUserControl
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.Width_Size_Max
import com.hn.library.fresco.setControllerDefStatic
import com.rance.chatui.util.MediaManager

import com.yuyin.live.R
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.hn.library.ext.onClick
import com.hn.library.ext.startCountDown
import com.hn.library.fresco.setControllerDefUrlNoPlace
import com.yuyin.live.widget.HaveAnimationText
import io.reactivex.disposables.Disposable


/**
 * 留声机示例Dialog
 */
class PhonographDialog : BaseDialogFragment {

    constructor()
    constructor(dialogBuilder: DialogBuilder) : super(dialogBuilder)

    private var name: String? = null
    private var id: String? = null
    private var phonographText: String? = null
    private var phonographVoiceUrl: String? = null


    private var noteLeftAnim: AnimatorSet? = null
    private var noteRightAnim: AnimatorSet? = null
    private var hearIconAnim: ObjectAnimator? = null
    private var pointerIvAnim: ObjectAnimator? = null
    private lateinit var yfLeft: ImageView
    private lateinit var yfRight: ImageView
    private lateinit var pointerIv: ImageView
    private lateinit var hearIcon: ImageView
    private lateinit var turntableIv: ImageView
    private lateinit var fadeInTextView: HaveAnimationText

    private var mDispose: Disposable? = null
    private val mDuration by lazy(LazyThreadSafetyMode.NONE) {
        arguments?.getString(ARG_PHONOGRAPH_VOICE_DURATION, "10")?.toLong() ?: 10
    }
    private val mHeaderUrl by lazy(LazyThreadSafetyMode.NONE) {
        arguments?.getString(ARG_PHONOGRAPH_HEADER, "") ?: ""
    }

    private fun setDefAnimSetting(anim: ValueAnimator, time: Long = 1500) = anim.apply {
        duration = time
        repeatCount = Animation.INFINITE
    }

    override fun initView(rootView: View?) {
        var _IsHome = false
        arguments?.let {
            name = it.getString(ARG_NAME)
            id = it.getString(ARG_ID)
            _IsHome = it.getBoolean(ARG_IS_IN_HOME)
            phonographText = it.getString(ARG_PHONOGRAPH_TEXT)
            phonographVoiceUrl = it.getString(ARG_PHONOGRAPH_VOICE_URL)
        }
        rootView?.let {

            it.findViewById<FrescoImageView>(R.id.hearIcon).setControllerDefUrlNoPlace(mHeaderUrl, Width_Size_Max)

            fadeInTextView = it.findViewById(R.id.fadeInTextView)

            it.findViewById<TextView>(R.id.userNameTv).text = name
            it.findViewById<TextView>(R.id.userIdTv).text = "ID:$id"

            if (_IsHome) {
                it.findViewById<TextView>(R.id.startTravelBtn).apply {
                    visibility = View.VISIBLE
                    mDispose = startCountDown(1, mDuration, { time ->
                        text = "开启浪漫之旅（${mDuration - time - 1}s）"
                    }, {
                        mDispose?.dispose()
                        dismissAllowingStateLoss()
                        mEnterRoom.invoke()
                    })
                    onClick {
                        mDispose?.dispose()
                        dismissAllowingStateLoss()
                        mEnterRoom.invoke()
                    }
                }
            } else {
                it.findViewById<TextView>(R.id.startTravelBtn).visibility = View.INVISIBLE
            }
            yfLeft = it.findViewById(R.id.noteLeft)
            yfRight = it.findViewById(R.id.noteRight)
            pointerIv = it.findViewById(R.id.pointer_iv)
            hearIcon = it.findViewById(R.id.hearIcon)
            turntableIv = it.findViewById(R.id.turntableIv)

            if (1 == HnUserControl.getInstance().userSex) { //男
                pointerIv.setImageResource(R.drawable.icon_pointer_boy)
                yfLeft.setImageResource(R.drawable.icon_boy_yf_left)
                yfRight.setImageResource(R.drawable.icon_boy_yf_right)
                turntableIv.setImageResource(R.drawable.icon_lyj_nan)
                it.findViewById<ImageView>(R.id.starsIv).setImageResource(R.drawable.icon_love_boy)
            } else {
                pointerIv.setImageResource(R.drawable.icon_pointer_girl)
                yfLeft.setImageResource(R.drawable.icon_girl_yf_left)
                yfRight.setImageResource(R.drawable.icon_girl_yf_right)
                turntableIv.setImageResource(R.drawable.icon_lyj_nv)
                it.findViewById<ImageView>(R.id.starsIv).setImageResource(R.drawable.icon_love_girl)
            }
        }
        getMaxDistance()
    }

    private fun getMaxDistance() {
        var hearIconWidth = 0
        var maxDistance = 0
        hearIcon.viewTreeObserver.addOnGlobalLayoutListener(object :
                ViewTreeObserver.OnGlobalLayoutListener {
            override fun onGlobalLayout() {
                hearIcon.viewTreeObserver.removeOnGlobalLayoutListener(this)
                hearIconWidth = hearIcon.width
            }
        })

        turntableIv.viewTreeObserver.addOnGlobalLayoutListener(object :
                ViewTreeObserver.OnGlobalLayoutListener {
            override fun onGlobalLayout() {
                turntableIv.viewTreeObserver.removeOnGlobalLayoutListener(this)
                maxDistance = (turntableIv.width - hearIconWidth) / 4 - yfRight.width
                startAnim(maxDistance.toFloat())
            }
        })
    }

    private fun startAnim(maxDistance: Float) {
        val translationX = setDefAnimSetting(ObjectAnimator.ofFloat(yfLeft, "translationX", 0f, -(maxDistance)))
        val translationY = setDefAnimSetting(ObjectAnimator.ofFloat(yfLeft, "translationY", 0f, -((maxDistance))))
        val alpha = setDefAnimSetting(ObjectAnimator.ofFloat(yfLeft, "alpha", 1f, 0f))
        noteLeftAnim = AnimatorSet().apply {
            playTogether(translationX, translationY, alpha)
            interpolator = LinearInterpolator()
            startDelay = 1000
        }

        val translationX2 = setDefAnimSetting(ObjectAnimator.ofFloat(yfRight, "translationX", 0f, (((maxDistance)))))
        translationX2.startDelay = 500
        val translationY2 = setDefAnimSetting(ObjectAnimator.ofFloat(yfRight, "translationY", 0f, -((maxDistance))))
        translationY2.startDelay = 500
        val alpha2 = setDefAnimSetting(ObjectAnimator.ofFloat(yfRight, "alpha", 1f, 0f))
        alpha2.startDelay = 500
        noteRightAnim = AnimatorSet().apply {
            playTogether(translationX2, translationY2, alpha2)
            interpolator = LinearInterpolator()
            startDelay = 1000
        }

        hearIconAnim = ObjectAnimator.ofFloat(hearIcon, "rotation", 0f, 360f).apply {
            duration = 4500
            repeatCount = Animation.INFINITE
            startDelay = 1000
        }

        pointerIv.pivotX = 90f
        pointerIv.pivotY = 90f
        pointerIvAnim = ObjectAnimator.ofFloat(pointerIv, "rotation", 0f, 30f).apply {
            duration = 1000
        }
        pointerIvAnim?.addListener(object : AnimatorListenerAdapter() {
            override fun onAnimationEnd(animation: Animator?) {
                super.onAnimationEnd(animation)

            }
        })


        noteLeftAnim?.start()
        noteRightAnim?.start()
        hearIconAnim?.start()
        pointerIvAnim?.start()

        phonographVoiceUrl?.let {
            MediaManager.playSound(phonographVoiceUrl, true) {
                fadeInTextView.setTextString(phonographText).startFadeInAnimation()
            }
        }
    }

    override fun onDismiss(dialog: DialogInterface) {
        super.onDismiss(dialog)
        mDispose?.dispose()

        noteLeftAnim?.cancel()
        noteRightAnim?.cancel()
        hearIconAnim?.cancel()
        pointerIvAnim?.cancel()

        MediaManager.release()
    }

    lateinit var mEnterRoom: () -> Unit

    companion object {

        private const val ARG_NAME = "ARG_NAME"
        private const val ARG_ID = "ARG_ID"
        private const val ARG_IS_IN_HOME = "ARG_IS_IN_HOME"
        private const val ARG_PHONOGRAPH_TEXT = "ARG_PHONOGRAPH_TEXT"
        private const val ARG_PHONOGRAPH_VOICE_URL = "ARG_PHONOGRAPH_VOICE_URL"
        private const val ARG_PHONOGRAPH_VOICE_DURATION = "ARG_PHONOGRAPH_VOICE_DURATION"
        private const val ARG_PHONOGRAPH_HEADER = "ARG_PHONOGRAPH_HEADER"

        /**
         * @param name 用户名
         * @param id 用户id
         * @param isInHome 是否是在主页展示，主页展示有个按钮显示，其他则隐藏
         * @param phonograph_text 留声机文字标签
         * @param phonograph_voice_url 语音链接
         */
        fun getInstance(name: String?, id: String?, isInHome: Boolean = false,
                        phonograph_text: String?, phonograph_voice_url: String?,
                        phonograph_voice_duration: String?, header_url: String?,
                        enterRoom: () -> Unit = {}) =
                PhonographDialog(
                        DialogBuilder()
                                .setHeight(489)
                                .setShowBottomEnable(false)
                                .setResId(R.layout.dialog_phonograph))
                        .apply {
                            arguments = Bundle().apply {
                                putString(ARG_NAME, name)
                                putString(ARG_ID, id)
                                putBoolean(ARG_IS_IN_HOME, isInHome)
                                putString(ARG_PHONOGRAPH_TEXT, phonograph_text)
                                putString(ARG_PHONOGRAPH_VOICE_URL, phonograph_voice_url)
                                putString(ARG_PHONOGRAPH_VOICE_DURATION, phonograph_voice_duration)
                                putString(ARG_PHONOGRAPH_HEADER, header_url)
                            }
                            mEnterRoom = enterRoom
                        }
    }
}
