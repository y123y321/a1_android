package com.yuyin.live.room.game.alchemical

import android.os.Bundle
import android.text.TextUtils
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import com.hn.library.base.BaseRequestStateListener
import com.yuyin.live.R
import com.yuyin.live.biz.HnAlchemicalBiz
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.hn.library.ext.onClick
import com.hn.library.ext.toast

/**
 * @Author: weijun
 * @Date: 2021/8/10 14:39
 * @Description:
 */
class HnRoomAlchemicalConfirmDialog : BaseDialogFragment, BaseRequestStateListener {

    constructor()
    constructor(dialogBuilder: DialogBuilder) : super(dialogBuilder)

    private val mRoomId by lazy { arguments?.getString(PARAM_ROOM_ID) ?: "" }
    private val alchemyGiftSettingId by lazy { arguments?.getString(PARAM_GIFT_SETTING_ID) ?: "" }
    private val mHintText by lazy { arguments?.getString(PARAM_HINT_TEXT) ?: "" }
    private val mBiz by lazy { HnAlchemicalBiz().apply { setListener(this@HnRoomAlchemicalConfirmDialog) } }

    override fun initView(rootView: View?) {
        rootView?.apply {
            findViewById<ImageView>(R.id.ivCancel).onClick { dismissAllowingStateLoss() }
            findViewById<ImageView>(R.id.ivSure).onClick {
                mActivity?.let {
                    dismissAllowingStateLoss()
                    listener?.onSureClick()
                }
            }
            findViewById<TextView>(R.id.tvContent).apply {
                text = if (TextUtils.isEmpty(mHintText)) "确定执行此操作？" else mHintText
            }

        }
    }

    companion object{

        const val PARAM_ROOM_ID = "PARAM_ROOM_ID"
        const val PARAM_GIFT_SETTING_ID = "PARAM_GIFT_SETTING_ID"
        const val PARAM_HINT_TEXT = "PARAM_HINT_TEXT"

        fun getInstance(mRoomId: String, alchemyGiftSettingId: String,hintText:String = ""): HnRoomAlchemicalConfirmDialog =
            HnRoomAlchemicalConfirmDialog(
                    DialogBuilder()
                            .setHeight(186)
                            .setWidth(295)
                            .setShowBottomEnable(false)
                            .setResId(R.layout.dialog_alchemical_comfirm)
            ).apply {
                arguments = Bundle().apply {
                    putString(PARAM_ROOM_ID,mRoomId)
                    putString(PARAM_GIFT_SETTING_ID,alchemyGiftSettingId)
                    putString(PARAM_HINT_TEXT,hintText)
                }
            }
    }

    private var listener:OnSureClickListener ?= null

    fun setListener(listener:OnSureClickListener): HnRoomAlchemicalConfirmDialog{
        this.listener = listener
        return this
    }
    interface OnSureClickListener{
        fun onSureClick()
    }

    override fun requesting() {}

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (mActivity == null || mActivity.isFinishing) return
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (mActivity == null || mActivity.isFinishing) return
        msg?.toast()
    }
}