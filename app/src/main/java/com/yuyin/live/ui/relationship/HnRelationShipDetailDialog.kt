package com.yuyin.live.ui.relationship

import com.hn.library.utils.HnColorfulNicknameUtil

import android.annotation.SuppressLint
import android.content.DialogInterface
import android.graphics.drawable.Drawable
import android.os.Build
import android.os.Bundle
import android.text.TextUtils
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView
import androidx.annotation.DrawableRes
import androidx.annotation.NonNull
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerDefUrl
import com.yuyin.live.R
import com.yuyin.live.ui.web.HnWebActivity
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.hn.library.ext.getResColor
import com.hn.library.ext.getResDrawable
import com.hn.library.ext.onClick
import com.hn.library.ext.setBitmapSample
import com.yuyin.live.ui.relationship.model.HnRelationShipListModel
import java.lang.reflect.Method


/**
 * @Author: weijun
 * @Date: 2021/10/15 11:41
 * @Description:
 */
class HnRelationShipDetailDialog :
    BaseDialogFragment {

    constructor()
    constructor(dialogBuilder: DialogBuilder?) : super(dialogBuilder)

    private val mPos by lazy { arguments?.getInt(PARAM_POS, -1) ?: -1 }
    private val space_url by lazy { arguments?.getString(PARAM_space_url, "") ?: "" }
    private var mChangeText = ""

    override fun initView(rootView: View?) {
        mChangeText = ""
        var model: HnRelationShipListModel.DBean.ListBean? = arguments?.getParcelable(PARAM_MODEL)
        if (model == null){
            dismissAllowingStateLoss()
            return
        }
        rootView?.apply {
            /**
             * return when (relationId) {
            "5" -> "情侣 .lovers"
            "3" -> "闺蜜 .confidante"
            "2" -> "兄弟 .brother"
            "1" -> "小跟班 .attendant"
            else -> "挚友 .friend"
            }
             */

            val tvRelationText = findViewById<TextView>(R.id.tvRelationText)
            val tvDays = findViewById<TextView>(R.id.tvDays)
            setTextColor(
                    model.user_intimacy_category_id,
                    findViewById(R.id.tvRelationName),
                    findViewById(R.id.tvLvHint),
                    findViewById(R.id.tvLvHintLv),
                    findViewById(R.id.tvHo),
                    tvRelationText,
                    findViewById(R.id.tv1),
                    findViewById(R.id.tvDays),
                    findViewById(R.id.tvSky),
            )
            setProgressColorAndProgress(
                    findViewById(R.id.mProgressRb),
                    model.user_intimacy_category_id,
                    model.upgrade_progress
            )
            when(model.user_intimacy_category_id){
                "5" -> {
                    findViewById<ImageView>(R.id.ivTopBg).setImageResource(R.drawable.bg_relation_ship_detail_header_lovers)
                    findViewById<ImageView>(R.id.ivRemove).setBitmapSample(R.drawable.icon_relation_ship_remove_lovers, 1)
                    findViewById<LinearLayout>(R.id.llBg).background = mActivity.getResDrawable(R.drawable.bg_relation_ship_detail_body_lovers)
                    tvRelationText.background = mActivity.getResDrawable(R.drawable.bg_relation_ship_lovers_text)
                    tvDays.background = mActivity.getResDrawable(R.drawable.bg_relation_ship_lovers_text)
                    findViewById<TextView>(R.id.tvSpace).background = mActivity.getResDrawable(R.drawable.bg_relation_ship_lovers_btn)
                }
                "3" -> {
                    findViewById<ImageView>(R.id.ivTopBg).setImageResource(R.drawable.bg_relation_ship_detail_header_confidante)
                    findViewById<ImageView>(R.id.ivRemove).setBitmapSample(R.drawable.icon_relation_ship_remove_confidante, 1)
                    findViewById<LinearLayout>(R.id.llBg).background = mActivity.getResDrawable(R.drawable.bg_relation_ship_detail_body_confidante)
                    tvRelationText.background = mActivity.getResDrawable(R.drawable.bg_relation_ship_confidante_text)
                    tvDays.background = mActivity.getResDrawable(R.drawable.bg_relation_ship_confidante_text)
                    findViewById<TextView>(R.id.tvSpace).background = mActivity.getResDrawable(R.drawable.bg_relation_ship_confidante_btn)
                }
                "2" -> {
                    findViewById<ImageView>(R.id.ivTopBg).setImageResource(R.drawable.bg_relation_ship_detail_header_brother)
                    findViewById<ImageView>(R.id.ivRemove).setBitmapSample(R.drawable.icon_relation_ship_remove_brother, 1)
                    findViewById<LinearLayout>(R.id.llBg).background = mActivity.getResDrawable(R.drawable.bg_relation_ship_detail_body_brother)
                    tvRelationText.background = mActivity.getResDrawable(R.drawable.bg_relation_ship_brother_text)
                    tvDays.background = mActivity.getResDrawable(R.drawable.bg_relation_ship_brother_text)
                    findViewById<TextView>(R.id.tvSpace).background = mActivity.getResDrawable(R.drawable.bg_relation_ship_brother_btn)
                }
                "1" -> {
                    findViewById<ImageView>(R.id.ivTopBg).setImageResource(R.drawable.bg_relation_ship_detail_header_attendant)
                    findViewById<ImageView>(R.id.ivRemove).setBitmapSample(R.drawable.icon_relation_ship_remove_attendant, 1)
                    findViewById<LinearLayout>(R.id.llBg).background = mActivity.getResDrawable(R.drawable.bg_relation_ship_detail_body_attendant)
                    tvRelationText.background = mActivity.getResDrawable(R.drawable.bg_relation_ship_attendant_text)
                    tvDays.background = mActivity.getResDrawable(R.drawable.bg_relation_ship_attendant_text)
                    findViewById<TextView>(R.id.tvSpace).background = mActivity.getResDrawable(R.drawable.bg_relation_ship_attendant_btn)
                }
                else -> {
                    findViewById<ImageView>(R.id.ivTopBg).setImageResource(R.drawable.bg_relation_ship_detail_header_friend)
                    findViewById<ImageView>(R.id.ivRemove).setBitmapSample(R.drawable.icon_relation_ship_remove_friend, 1)
                    findViewById<LinearLayout>(R.id.llBg).background = mActivity.getResDrawable(R.drawable.bg_relation_ship_detail_body_friend)
                    tvRelationText.background = mActivity.getResDrawable(R.drawable.bg_relation_ship_friend_text)
                    tvDays.background = mActivity.getResDrawable(R.drawable.bg_relation_ship_friend_text)
                    findViewById<TextView>(R.id.tvSpace).background = mActivity.getResDrawable(R.drawable.bg_relation_ship_friend_btn)
                }
            }
            findViewById<TextView>(R.id.tvProgress).text = "${model.user_exp}/${model.level_exp_end}"
            findViewById<TextView>(R.id.tvLvHintLv).text = "LV${model.user_level}"
            tvRelationText?.apply {
                text = model.user_intimacy_declaration
                onClick {
                    HnRelationShipUpdateTextDialog
                            .getInstance(
                                    model.user_intimacy_id,
                                    model.user_avatar,
                                    model.user_nickname,
                                    model.user_intimacy_declaration
                            )
                            .setListener {
                                successFun {
                                    model.user_intimacy_declaration = it
                                    text = it
                                    mChangeText = it
                                }
                            }
                            .show(childFragmentManager)
                }
            }
//            tvDays.text = model.build_duration
            tvDays.text = model.getDayShowText(true)


            //顶部
            findViewById<FrescoImageView>(R.id.fivRelationHeader).setControllerDefUrl(model.user_avatar)
            findViewById<TextView>(R.id.tvName).text = HnColorfulNicknameUtil.buildNickname(model.user_nickname, model.user_colorful_nickname)
            findViewById<ImageView>(R.id.ivRemove)?.onClick {
                HnRelationShipRemoveConfirmDialog
                        .getInstance(model)
                        .setListener {
                            onSuccessFun {
                                this@HnRelationShipDetailDialog.dismissAllowingStateLoss()
                                listener.success(mPos)
                            }
                        }
                        .show(childFragmentManager)
            }
            findViewById<TextView>(R.id.tvRelationName)?.text = model.intimacy_category_name
            findViewById<ImageView>(R.id.ivEdit)?.onClick {

            }
            findViewById<TextView>(R.id.tvSpace)?.onClick {
                mActivity?.let { act ->
                    if (!TextUtils.isEmpty(space_url)) {
                        HnWebActivity.luncher(act, "", "${space_url}${model.user_intimacy_id}", HnWebActivity.Banner)
                    }
                }
            }
        }
    }

    private fun setTextColor(relationId: String, vararg params: TextView){
        params.forEach { tv ->
            tv.setTextColor(
                    mActivity.getResColor(
                            when (relationId) {
                                "5" -> R.color.color_relation_ship_lovers_text
                                "3" -> R.color.color_relation_ship_confidante_text
                                "2" -> R.color.color_relation_ship_brother_text
                                "1" -> R.color.color_relation_ship_attendant_text
                                else -> R.color.color_relation_ship_friend_text
                            }
                    )
            )
        }
    }

    private fun setProgressColorAndProgress(pb: ProgressBar, relationId: String, param_percent: String){
        pb.apply {
            setProgressDrawable(this,when(relationId){
                "5" -> R.drawable.progress_relation_lovers
                "3" -> R.drawable.progress_relation_confidante
                "2" -> R.drawable.progress_relation_brother
                "1" -> R.drawable.progress_relation_attendant
                else -> R.drawable.progress_relation_friend
            })
            max = 100
//            progress = "25.3".toFloat().toInt()
            progress = if (param_percent.isEmpty() || param_percent.toFloat() < 5) {
                5
            } else {
                param_percent.toFloat().toInt()
            }
        }
    }

    //解决 progressDrawable = mActivity.getResDrawable(R.drawable.progress_relation_lovers) 无效
    @SuppressLint("NewApi")
    private fun setProgressDrawable(@NonNull bar: ProgressBar, @DrawableRes resId: Int) {
        bar.resources.getDrawable(resId,null)?.apply {
            if (Build.VERSION.SDK_INT < Build.VERSION_CODES.LOLLIPOP) {
                val d: Drawable? = getMethod("tileify", bar, arrayOf(this, false))
                bar.progressDrawable = d
            } else {
                bar.setProgressDrawableTiled(this)
            }
        }
    }

    private fun getMethod(methodName: String, o: Any, paras: Array<Any>): Drawable? {
        var newDrawable: Drawable? = null
        try {
            val c = arrayOfNulls<Class<*>?>(2)
            c[0] = Drawable::class.java
            c[1] = Boolean::class.javaPrimitiveType
            val method: Method = ProgressBar::class.java.getDeclaredMethod(methodName, *c)
            method.isAccessible = true
            newDrawable = method.invoke(o, paras) as Drawable
        } catch (ex: Exception) {
            ex.printStackTrace()
        }
        return newDrawable
    }

    override fun onDismiss(dialog: DialogInterface) {
        super.onDismiss(dialog)
        if (mChangeText.isNotEmpty()) {
            listener.dismiss(mPos, mChangeText)
        }
    }

    companion object{

        private const val PARAM_MODEL = "PARAM_MODEL"
        private const val PARAM_POS = "PARAM_POS"
        private const val PARAM_space_url = "PARAM_space_url"

        fun getInstance(model: HnRelationShipListModel.DBean.ListBean?, pos: Int, space_url: String?): HnRelationShipDetailDialog =
                HnRelationShipDetailDialog(
                        DialogBuilder()
                                .setWidth(316)
                                .setHeight(200)
                                .setShowBottomEnable(false)
                                .setResId(R.layout.dialog_relationship_detail)
                ).apply { arguments = Bundle().apply {
                    putParcelable(PARAM_MODEL, model)
                    putInt(PARAM_POS, pos)
                    putString(PARAM_space_url, space_url)
                } }
    }

    //解除回调
    interface OnSplitSuccessListener{
        fun success(pos: Int)
        fun dismiss(pos: Int, text: String)
    }
    private lateinit var listener:OnSplitSuccessListener
    inner class Builder:OnSplitSuccessListener{
        private lateinit var onSuccessVal: (pos: Int) -> Unit
        private lateinit var onDismissVal: (pos: Int, text: String) -> Unit
        fun onSuccessFun(listener: (pos: Int) -> Unit){
            onSuccessVal = listener
        }
        override fun success(pos: Int) {
            onSuccessVal.invoke(pos)
        }

        fun onDismissFun(listener: (pos: Int, text: String) -> Unit) {
            onDismissVal = listener
        }

        override fun dismiss(pos: Int, text: String) {
            onDismissVal.invoke(pos, text)
        }
    }
    fun setListener(listener: Builder.() -> Unit):HnRelationShipDetailDialog{
        this.listener = Builder().apply { listener() }
        return this
    }
}