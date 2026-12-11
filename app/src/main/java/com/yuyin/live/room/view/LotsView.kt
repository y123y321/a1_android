package com.yuyin.live.room.view

import android.content.Context
import android.graphics.drawable.Animatable
import android.util.AttributeSet
import android.widget.ImageView
import android.widget.LinearLayout
import com.facebook.drawee.backends.pipeline.Fresco
import com.facebook.drawee.controller.BaseControllerListener
import com.facebook.fresco.animation.backend.AnimationBackend
import com.facebook.fresco.animation.backend.AnimationBackendDelegate
import com.facebook.fresco.animation.drawable.AnimatedDrawable2
import com.facebook.fresco.animation.drawable.BaseAnimationListener
import com.facebook.imagepipeline.request.ImageRequestBuilder
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setSizedController
import com.hn.library.utils.HnSystemUtils
import com.yuyin.live.R
import com.yuyin.live.room.entity.HnRoomPublicChatBean

class LotsView @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null
) : LinearLayout(context, attrs) {


    init {
        orientation = HORIZONTAL
    }

    fun setData(data: HnRoomPublicChatBean) {
        //setContent(entity.getType() + "#" + entity.getData().getInfo())
        if (data.isLuck) {
            //显示gif，播放一次之后，修改状态
            showGif(data)
        } else {
            //显示相应数量的图片
            showPicture(data)
        }
    }

    private fun showGif(data: HnRoomPublicChatBean) {
        removeAllViews()
        if (data.content.isNullOrEmpty()) return
        val img = findGif(data.content) ?: return
        val gifView = FrescoImageView(context)
        addView(gifView, HnSystemUtils.dip2px(img.width), HnSystemUtils.dip2px(img.height))

        gifView.setSizedController(Fresco.newDraweeControllerBuilder()
            .setImageRequest(
                ImageRequestBuilder.newBuilderWithResourceId(img.res).build()
            )
            .setControllerListener(object : BaseControllerListener<Any>() {
                override fun onFinalImageSet(
                    id: String?,
                    imageInfo: Any?,
                    animatable: Animatable?
                ) {
                    if (animatable is AnimatedDrawable2) {
                        animatable.setAnimationListener(object : BaseAnimationListener() {
                            override fun onAnimationStart(drawable: AnimatedDrawable2?) {
                                data.isLuck = false
                            }

                            override fun onAnimationStop(drawable: AnimatedDrawable2?) {
                                showPicture(data)
                            }
                        })
                        val backend = animatable.animationBackend ?: return
                        animatable.setAnimationBackend(LoopCountModifyingBackend(backend, 1))
                    }
                }
            })
            .setAutoPlayAnimations(true)
            .setOldController(gifView.controller)
        )

    }

    private fun showPicture(data: HnRoomPublicChatBean) {
        removeAllViews()
        if (data.content.isNullOrEmpty()) return
        val arr = data.content.split("#")
        if (arr.size != 2) return
        arr[1].split(",").forEach {
            val img = findPicture(arr[0], it) ?: return
            addView(
                ImageView(context).apply {
                    setImageResource(img.res)
                },
                HnSystemUtils.dip2px(img.width),
                HnSystemUtils.dip2px(img.height)
            )
        }
    }

    private fun findGif(content: String): LotsImageRes? {
        if (content.startsWith("send_room_chat_expression_draw_lots#")) {
            return LotsImageRes(R.drawable.draw_lots, 35, 50)
        }
        return when (content) {
            "room_chat_expression_game_dice#1" -> LotsImageRes(R.drawable.shaizi1, 40, 40)
            "room_chat_expression_game_dice#2" -> LotsImageRes(R.drawable.shaizi2, 40, 40)
            "room_chat_expression_game_dice#3" -> LotsImageRes(R.drawable.shaizi3, 40, 40)
            "room_chat_expression_game_dice#4" -> LotsImageRes(R.drawable.shaizi4, 40, 40)
            "room_chat_expression_game_dice#5" -> LotsImageRes(R.drawable.shaizi5, 40, 40)
            "room_chat_expression_game_dice#6" -> LotsImageRes(R.drawable.shaizi6, 40, 40)
            "room_chat_expression_game_rock_paper_scissors#1" -> {
                LotsImageRes(R.drawable.finger1, 40, 40)
            }

            "room_chat_expression_game_rock_paper_scissors#2" -> {
                LotsImageRes(R.drawable.finger2, 40, 40)
            }

            "room_chat_expression_game_rock_paper_scissors#3" -> {
                LotsImageRes(R.drawable.finger3, 40, 40)
            }

            else -> null
        }
    }

    private fun findPicture(type: String, num: String): LotsImageRes? {
        if (type == "send_room_chat_expression_draw_lots") {
            val res = when (num) {
                "1" -> R.drawable.draw_lots_1
                "2" -> R.drawable.draw_lots_2
                "3" -> R.drawable.draw_lots_3
                "4" -> R.drawable.draw_lots_4
                "5" -> R.drawable.draw_lots_5
                "6" -> R.drawable.draw_lots_6
                "7" -> R.drawable.draw_lots_7
                "8" -> R.drawable.draw_lots_8
                "9" -> R.drawable.draw_lots_9
                "10" -> R.drawable.draw_lots_10
                "11" -> R.drawable.draw_lots_11
                "12" -> R.drawable.draw_lots_12
                "13" -> R.drawable.draw_lots_13
                "14" -> R.drawable.draw_lots_14
                "15" -> R.drawable.draw_lots_15
                "16" -> R.drawable.draw_lots_16
                "17" -> R.drawable.draw_lots_17
                "18" -> R.drawable.draw_lots_18
                "19" -> R.drawable.draw_lots_19
                "20" -> R.drawable.draw_lots_20
                "21" -> R.drawable.draw_lots_21
                "22" -> R.drawable.draw_lots_22
                "23" -> R.drawable.draw_lots_23
                "24" -> R.drawable.draw_lots_24
                "25" -> R.drawable.draw_lots_25
                "26" -> R.drawable.draw_lots_26
                "27" -> R.drawable.draw_lots_27
                "28" -> R.drawable.draw_lots_28
                "29" -> R.drawable.draw_lots_29
                "30" -> R.drawable.draw_lots_30
                "31" -> R.drawable.draw_lots_31
                "32" -> R.drawable.draw_lots_32
                "33" -> R.drawable.draw_lots_33
                "34" -> R.drawable.draw_lots_34
                "35" -> R.drawable.draw_lots_35
                "36" -> R.drawable.draw_lots_36
                "37" -> R.drawable.draw_lots_37
                "38" -> R.drawable.draw_lots_38
                "39" -> R.drawable.draw_lots_39
                "40" -> R.drawable.draw_lots_40
                "41" -> R.drawable.draw_lots_41
                "42" -> R.drawable.draw_lots_42
                "43" -> R.drawable.draw_lots_43
                "44" -> R.drawable.draw_lots_44
                "45" -> R.drawable.draw_lots_45
                "46" -> R.drawable.draw_lots_46
                "47" -> R.drawable.draw_lots_47
                "48" -> R.drawable.draw_lots_48
                "49" -> R.drawable.draw_lots_49
                "50" -> R.drawable.draw_lots_50
                "51" -> R.drawable.draw_lots_51
                "52" -> R.drawable.draw_lots_52
                else -> R.drawable.draw_lots_1
            }
            return LotsImageRes(res, 35, 50)
        }
        if (type == "room_chat_expression_game_dice") {
            val res = when (num) {
                "1" -> R.drawable.shaizi1_static
                "2" -> R.drawable.shaizi2_static
                "3" -> R.drawable.shaizi3_static
                "4" -> R.drawable.shaizi4_static
                "5" -> R.drawable.shaizi5_static
                "6" -> R.drawable.shaizi6_static
                else -> R.drawable.shaizi1_static
            }
            return LotsImageRes(res, 40, 40)
        }
        if (type == "room_chat_expression_game_rock_paper_scissors") {
            val res = when (num) {
                "1" -> R.drawable.finger1_static
                "2" -> R.drawable.finger2_static
                "3" -> R.drawable.finger3_static
                else -> R.drawable.finger1_static
            }
            return LotsImageRes(res, 40, 40)
        }
        return null
    }
}

class LoopCountModifyingBackend(animationBackend: AnimationBackend, private val mLoopCount: Int) :
    AnimationBackendDelegate<AnimationBackend>(animationBackend) {

    override fun getLoopCount(): Int {
        return mLoopCount
    }
}

data class LotsImageRes(
    val res: Int,
    val width: Int,
    val height: Int
)