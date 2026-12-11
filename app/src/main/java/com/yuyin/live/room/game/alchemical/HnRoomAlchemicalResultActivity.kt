package com.yuyin.live.room.game.alchemical

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.animation.Animation
import android.view.animation.AnimationUtils
import android.widget.ImageView
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerOriginal
import com.hn.library.svga.loadSVGAFromAssets
import com.opensource.svgaplayer.*
import com.yuyin.live.R
import com.hn.library.ext.onClick
import com.hn.library.ext.putExtras
import com.hn.library.ext.visible
import com.yuyin.live.room.game.alchemical.model.HnRoomAlchemicalModel
import com.yuyin.live.room.game.alchemical.model.HnRoomAlchemicalResultModel
import com.yuyin.live.widget.explosion.ExplosionField
import com.yuyin.live.widget.explosion.factory.ExplodeParticleFactory

class HnRoomAlchemicalResultActivity : AppCompatActivity() {

    private lateinit var rlRootView:RelativeLayout

    private val isCompose by lazy { intent?.getBooleanExtra(PARAM_IS_COMPOSE, false) ?: false }
    private var model: HnRoomAlchemicalResultModel.DBean ?= null
    private var lists: ArrayList<HnRoomAlchemicalModel.DBean.AlchemyItemsBean.AlchemyGiftSettingContentBean> = ArrayList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_hn_room_alchemical_result)
        rlRootView = findViewById(R.id.rlRootView)
        model = intent?.getParcelableExtra(PARAM_RESULT_MODEL)

        var list = intent?.getParcelableArrayListExtra<HnRoomAlchemicalModel.DBean.AlchemyItemsBean.AlchemyGiftSettingContentBean>(PARAM_RESULT_LIST)
        if (model == null || list == null || list.isEmpty()){
            killMySelf()
            return
        }
        lists.clear()
        lists.addAll(list)
        playSvgaAnim()
    }

    private fun playSvgaAnim() {
        rlRootView.removeAllViews()
        val svgaImageView = SVGAImageView(this).run {
            layoutParams = RelativeLayout.LayoutParams(RelativeLayout.LayoutParams.MATCH_PARENT, RelativeLayout.LayoutParams.MATCH_PARENT)
            loops = 1
            this
        }
        svgaImageView.callback = object : SVGACallback {
            override fun onFinished() {
                model?.apply {
                    when (resultX){
                        "get" -> resultSuccess() //成功
                        else -> resultFail() //失败
                    }
                }
            }
            override fun onPause() {}
            override fun onRepeat() {}
            override fun onStep(frame: Int, percentage: Double) {}
        }
        rlRootView.addView(svgaImageView)

        var svgaPath = ""

        if (lists.isNotEmpty()){
            var count = 0
            lists.forEachIndexed { index, bean ->
                if ("-11" != bean.gift_id){ count++ }
            }
            svgaPath = when (count){
                3 -> if (isCompose) "svga_alchemical_compose_success_3" else "svga_alchemical_upgrade_success_3"
                4 -> if (isCompose) "svga_alchemical_compose_success_4" else "svga_alchemical_upgrade_success_4"
                else -> if (isCompose) "svga_alchemical_compose_success_2" else "svga_alchemical_upgrade_success_2"
            }

            loadSVGAFromAssets(svgaImageView, "game/$svgaPath.svga", complete = { videoItem: SVGAVideoEntity ->
                svgaImageView.apply {
                    setImageDrawable(SVGADrawable(videoItem, SVGADynamicEntity().run {
                        if (lists.isNotEmpty()) {
                            lists.forEachIndexed { index, bean ->
                                if ("-11" != bean.gift_id) {
                                    setDynamicImage(bean.gift_logo, if (isCompose) "img_0${index + 1}" else "img${index + 1}")
                                }
                            }
                        }
                        if (isCompose) {
                            model?.giftInfo?.let {
                                setDynamicImage(it.gift_logo, "img_29")
                            }
                        }
                        this
                    }))
                    stepToFrame(0, true)
                }
            })
        }
    }

    private fun getExplosionAnim():ExplosionField = ExplosionField(this@HnRoomAlchemicalResultActivity, ExplodeParticleFactory())
    private fun getScaleAnim(): Animation = AnimationUtils.loadAnimation(this, R.anim.scale_to_visible)

    private fun resultFail() {
        rlRootView.removeAllViews()
        model?.giftInfo?.let {
            val view:View = layoutInflater.inflate(R.layout.layout_compose_fail, null)
            val fivGift = view.findViewById<FrescoImageView>(R.id.fivGift)
            fivGift.setControllerOriginal(it.gift_logo)

            view.layoutParams = RelativeLayout.LayoutParams(RelativeLayout.LayoutParams.MATCH_PARENT, RelativeLayout.LayoutParams.WRAP_CONTENT).apply { addRule(RelativeLayout.CENTER_IN_PARENT) }
            val ivGiftBg = view.findViewById<ImageView>(R.id.ivGiftBg)
            val rlFailRootView = view.findViewById<RelativeLayout>(R.id.rlFailRootView)
            val rlFailCenter = view.findViewById<RelativeLayout>(R.id.rlFailCenter)
            val ivFailFire1 = view.findViewById<ImageView>(R.id.ivFailFire1)
            val ivFailFire2 = view.findViewById<ImageView>(R.id.ivFailFire2)
            val tvGiftText = view.findViewById<TextView>(R.id.tvGiftText)
            tvGiftText.text = "${it.gift_name} x${it.gift_count}"

            view.findViewById<View>(R.id.vvv).onClick {  }

            getExplosionAnim().apply {
                setOnExplosionListener {
//                    "${if (isCompose) "合成" else "升级"}失败".toast()
                    killMySelf()
                }
                addListener(fivGift)
            }
            getExplosionAnim().addListener(ivGiftBg)

            rlRootView.addView(view)

            view.clearAnimation()
            getScaleAnim().apply {
                setAnimationListener(object : Animation.AnimationListener{
                    override fun onAnimationStart(animation: Animation?) {
                        rlFailRootView.visible(true)
                    }
                    override fun onAnimationEnd(animation: Animation?) {
                        rlFailRootView.onClick { killMySelf() }
                        fivGift.performClick()
                        ivGiftBg.performClick()
                    }
                    override fun onAnimationRepeat(animation: Animation?) {}
                })
                rlFailCenter.startAnimation(this)
            }

        } ?: killMySelf()
    }

    private fun resultSuccess() {
        model?.giftInfo?.let {
            HnAlchemicalResultSuccessDialog.getInstance(it.gift_logo,it.gift_name,it.gift_coin, isCompose) { killMySelf() }.show(supportFragmentManager)
        } ?: killMySelf()
    }

    private fun killMySelf(){
        finish()
    }

    companion object{

        const val PARAM_IS_COMPOSE = "PARAM_IS_COMPOSE"
        const val PARAM_RESULT_MODEL = "PARAM_RESULT_MODEL"
        const val PARAM_RESULT_LIST = "PARAM_RESULT_LIST"

        fun actionStart(activity: Activity, isCompose: Boolean, result: HnRoomAlchemicalResultModel.DBean, lists: ArrayList<HnRoomAlchemicalModel.DBean.AlchemyItemsBean.AlchemyGiftSettingContentBean>){
            activity.startActivity(
                    Intent(activity, HnRoomAlchemicalResultActivity::class.java)
                            .putExtras(
                                    PARAM_IS_COMPOSE to isCompose,
                                    PARAM_RESULT_MODEL to result,
                                    PARAM_RESULT_LIST to lists
                            )
            )
        }

        fun actionStart(activity: Activity, isCompose: Boolean){
            activity.startActivity(
                    Intent(activity, HnRoomAlchemicalResultActivity::class.java)
                            .putExtras(
                                    PARAM_IS_COMPOSE to isCompose
                            )
            )
        }
    }

    override fun onBackPressed() {

    }
}
