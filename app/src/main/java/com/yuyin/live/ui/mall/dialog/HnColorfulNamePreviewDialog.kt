package com.yuyin.live.ui.mall.dialog

import android.os.Bundle
import android.view.View
import android.widget.TextView
import com.google.gson.Gson
import com.hn.library.control.HnUserControl
import com.hn.library.ext.onClick
import com.hn.library.utils.HnColorfulNicknameUtil
import com.yuyin.live.R
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder

class HnColorfulNamePreviewDialog : BaseDialogFragment {

    constructor()
    constructor(dialogBuilder: DialogBuilder) : super(dialogBuilder)

    private val attributes by lazy { arguments?.getString(PARAM_ATTRIBUTES).orEmpty() }

    override fun initView(rootView: View?) {
        rootView ?: return
        rootView.findViewById<View>(R.id.ivClose)?.onClick {
            dismissAllowingStateLoss()
        }

        val nameView = rootView.findViewById<TextView>(R.id.tvPreviewName) ?: return
        val nickname = HnUserControl.getInstance().userName.ifEmpty { "昵称预览" }
        HnColorfulNicknameUtil.setNickname(nameView, nickname, attributes)
    }

    companion object {
        private const val PARAM_ATTRIBUTES = "PARAM_ATTRIBUTES"

        fun getInstance(attributes: Any?): HnColorfulNamePreviewDialog =
            HnColorfulNamePreviewDialog(
                DialogBuilder()
                    .setShowBottomEnable(false)
                    .setWidth(280)
                    .setDimAbout(0.5f)
                    .setResId(R.layout.dialog_colorful_name_preview)
                ).apply {
                arguments = (arguments ?: Bundle()).apply {
                    putString(PARAM_ATTRIBUTES, Gson().toJson(attributes ?: emptyMap<String, Any>()))
                }
            }
    }
}
