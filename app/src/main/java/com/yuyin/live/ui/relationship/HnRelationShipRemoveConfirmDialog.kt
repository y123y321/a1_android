package com.yuyin.live.ui.relationship

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.View
import android.widget.TextView
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.utils.HnColorfulNicknameUtil
import com.yuyin.live.R
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity
import com.yuyin.live.biz.HnRelationShipBiz
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.hn.library.ext.onClick
import com.hn.library.ext.toast
import com.yuyin.live.ui.relationship.model.HnRelationShipListModel

/**
 * @Author: weijun
 * @Date: 2021/10/15 11:21
 * @Description:
 */
class HnRelationShipRemoveConfirmDialog :
    BaseDialogFragment {

    constructor()
    constructor(dialogBuilder: DialogBuilder?) : super(dialogBuilder)

    private val mBiz by lazy(LazyThreadSafetyMode.NONE) { HnRelationShipBiz() }

    @SuppressLint("SetTextI18n")
    override fun initView(rootView: View?) {
        var model:HnRelationShipListModel.DBean.ListBean? = arguments?.getParcelable(PARAM_MODEL)
        if (model == null){
            dismissAllowingStateLoss()
            return
        }
        rootView?.apply {
            findViewById<TextView>(R.id.tvCancel)?.onClick {
                mBiz.splitRelationShipN(model.user_intimacy_id, object : BaseRequestStateListener {
                    override fun requesting() {}
                    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
                        if (mActivity == null || mActivity.isFinishing) return
                        dismissAllowingStateLoss()
                        listener.success()
                    }

                    override fun requestFail(type: String?, code: Int, msg: String?) {
                        if (mActivity == null || mActivity.isFinishing) return
                        msg?.toast()
                    }
                })
            }
            findViewById<TextView>(R.id.tvConfirm)?.onClick {
                mBiz.splitRelationShip(model.user_intimacy_id, object : BaseRequestStateListener {
                    override fun requesting() {}
                    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
                        if (mActivity == null || mActivity.isFinishing) return
                        dismissAllowingStateLoss()
                        (mActivity as HnUserHomeActivity?)?.updateRelationShipData()
                        listener.success()
                    }

                    override fun requestFail(type: String?, code: Int, msg: String?) {
                        if (mActivity == null || mActivity.isFinishing) return
                        msg?.toast()
                    }
                })
            }

            findViewById<TextView>(R.id.tvRemoveText).text =
                HnColorfulNicknameUtil.buildNicknameInText(
                    "确定和${model.user_nickname}解除${model.intimacy_category_name}关系吗？解除后将保留亲密等级",
                    model.user_nickname,
                    model.user_colorful_nickname
                )
            findViewById<TextView>(R.id.tvDaysHint).text = "你们已经相伴${model.build_duration}天了，真的不在考虑一下吗"
        }
    }

    companion object{

        private const val PARAM_MODEL = "PARAM_MODEL"

        fun getInstance(model: HnRelationShipListModel.DBean.ListBean) : HnRelationShipRemoveConfirmDialog =
                HnRelationShipRemoveConfirmDialog(
                        DialogBuilder()
                                .setHeight(300)
                                .setWidth(295)
                                .setShowBottomEnable(false)
                                .setResId(R.layout.dialog_relationship_remove_confirm)
                ).apply { arguments = Bundle().apply { putParcelable(PARAM_MODEL,model) } }
    }

    interface OnSplitSuccessListener{
        fun success()
    }
    private lateinit var listener:OnSplitSuccessListener
    inner class Builder:OnSplitSuccessListener{
        private lateinit var onSuccessVal: () -> Unit
        fun onSuccessFun(listener: () -> Unit){
            onSuccessVal = listener
        }
        override fun success() {
            onSuccessVal.invoke()
        }
    }
    fun setListener(listener: Builder.() -> Unit):HnRelationShipRemoveConfirmDialog{
        this.listener = Builder().apply { listener() }
        return this
    }
}
