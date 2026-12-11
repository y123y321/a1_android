package com.yuyin.live.room.manager

import android.content.Context
import android.graphics.Color
import android.text.TextPaint
import android.text.TextUtils
import android.view.LayoutInflater
import android.view.View
import android.widget.FrameLayout
import com.hn.library.config.HnConstants
import com.hn.library.utils.HnLogUtils
import com.opensource.svgaplayer.*
import com.orhanobut.hawk.Hawk
import com.reslibrarytwo.model.HnRoomIntimacyRelationModel
import com.yuyin.live.R
import com.hn.library.ext.loadSVGAWithSecret
import com.hn.library.ext.visible
import java.io.File
import java.util.*

/**
 * @Author: weijun
 * @Date: 2021/10/26 16:10
 * @Description:上麦特效
 */
class HnRoomRelationManager(private val mContext: Context, private val mFrame: FrameLayout) {

    private var onDestroy = false
    private val mQueueList by lazy { LinkedList<HnRoomIntimacyRelationModel>() }
    private var mDecrypt: String = ""

    private val textPaint by lazy {
        TextPaint().apply {
            color = Color.parseColor("#ffffff")
            textSize = 22f
        }
    }

    init {
        onDestroy = false
    }

    @Synchronized
    fun addAnim(model: HnRoomIntimacyRelationModel) {
        if (Hawk.get(HnConstants.Setting.APP_In_Background, false)) {
            return
        }
        if(model==null||TextUtils.isEmpty(model.seat_source))return
        if (mFrame.visibility != View.VISIBLE) {
            setEnterAnim(model)
        } else {
            mQueueList.add(model)
        }
    }

    @Synchronized
    private fun setEnterAnim(model: HnRoomIntimacyRelationModel) {
        mFrame.apply parent@{
            if (childCount > 0) {
                removeAllViews()
            }
            val view: View = LayoutInflater.from(mContext).inflate(R.layout.layout_room_relation_anim, null)
            addView(view)
            view.findViewById<SVGAImageView>(R.id.mSVGAEnterRoom)?.apply {
                clearsAfterStop = false
                callback = object : SVGACallback {
                    override fun onFinished() {
                        stopAnimation(true)
                        clearAnimation()
                        clear()
                        try {
                            if (!TextUtils.isEmpty(mDecrypt)) {
                                val file = File(mDecrypt)
                                if (file.exists()) {
                                    file.delete()
                                    HnLogUtils.e("svga文件删除")
                                }
                            }
                        } catch (e: Exception) {
                        }
                        nextAnim()
                    }

                    override fun onPause() {}
                    override fun onRepeat() {}
                    override fun onStep(frame: Int, percentage: Double) {}
                }
                this@parent.visible(true)
            }?.let { startAnim(model, it) }
        }

    }

    @Synchronized
    private fun startAnim(model: HnRoomIntimacyRelationModel, svgaImageView: SVGAImageView) {
        try {
            mDecrypt = loadSVGAWithSecret(svgaImageView, model.seat_source, complete = { videoItem ->
                setAnimEntity(model, videoItem, svgaImageView)
            }, error = {
                nextAnim()
            })
        } catch (e: Exception) {
            nextAnim()
        }
    }

    @Synchronized
    private fun nextAnim() {
        if (onDestroy) {
            return
        }
        mFrame.apply {
            clearAnimation()
            visible(false)
            removeAllViews()

            if (visibility == View.INVISIBLE || visibility == View.GONE) {
                if (!mQueueList.isEmpty()) {
                    setEnterAnim(mQueueList.poll())
                }
            }
        }
    }

    @Synchronized
    private fun setAnimEntity(model: HnRoomIntimacyRelationModel, videoItem: SVGAVideoEntity, svgaImageView: SVGAImageView) {
        model.apply {
            SVGADynamicEntity().apply {
                setDynamicImage(user_avatar, "left_img")
                setDynamicImage(to_user_avatar, "right_img")
                setDynamicText("${user_nickname}和", textPaint, "text_01")
                setDynamicText("$to_user_nickname$text", textPaint, "text_02")
                svgaImageView.setImageDrawable(SVGADrawable(videoItem, this))
                svgaImageView.stepToFrame(0, true)
            }
        }
    }

    @Synchronized
    fun clearAllData() {
        onDestroy = true
        mQueueList.clear()
        mFrame.apply {
            removeAllViews()
            visible(false)
        }
    }
}