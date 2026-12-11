package com.yuyin.live.room.game.turntable

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import com.hn.library.base.BaseRequestStateListener
import com.yuyin.live.R
import com.yuyin.live.biz.HnTurntableBiz
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.hn.library.ext.onClick
import com.hn.library.ext.toast
import com.yuyin.live.room.game.turntable.model.HnTurntableSettingModel

/**
 * @Author: weijun
 * @Date: 2021/9/6 19:41
 * @Description:
 */
class HnTurntableSettingDialog : BaseDialogFragment, BaseRequestStateListener {

    constructor()
    constructor(dialogBuilder: DialogBuilder) : super(dialogBuilder)

    private val flg by lazy { arguments?.getString(PARAM_FLG,"") ?: "" }
    private val mBiz by lazy { HnTurntableBiz().apply { setListener(this@HnTurntableSettingDialog) } }
    private var listener:OnNuggetSettingListener ?= null

    private lateinit var mIvState: ImageView

    override fun initView(rootView: View?) {
        rootView?.apply {
            findViewById<ImageView>(R.id.mIvClose).onClick { dismissAllowingStateLoss() }
            mIvState = findViewById(R.id.mIvState)
            mIvState.isSelected = "Y" == flg
            mIvState.onClick {
                if (mIvState.isSelected){
                    mBiz.turntableNotifySetting("N")
                }else{
                    mBiz.turntableNotifySetting("Y")
                }
            }
        }
    }

    companion object{

        private const val PARAM_FLG = "PARAM_FLG"

        fun getInstance(notice_gift_flg:String):HnTurntableSettingDialog =
                HnTurntableSettingDialog(
                        DialogBuilder()
                                .setHeight(167)
                                .setResId(R.layout.dialog_nugget_setting)
                ).apply {
                    arguments = Bundle().apply { putString(PARAM_FLG,notice_gift_flg) }
                }
    }

    override fun requesting() {

    }

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (mActivity == null || mActivity.isFinishing) return
        if (mBiz.TurntableSetting == type){
            (obj as HnTurntableSettingModel?)?.d?.apply {
                mIvState.isSelected = "Y" == status
                listener?.onDismiss(status)
            }
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (mActivity == null || mActivity.isFinishing) return
        msg?.toast()
    }

    fun setListener(listener:OnNuggetSettingListener): HnTurntableSettingDialog {
        this.listener = listener
        return this
    }
    interface OnNuggetSettingListener{
        fun onDismiss(flg:String)
    }
}