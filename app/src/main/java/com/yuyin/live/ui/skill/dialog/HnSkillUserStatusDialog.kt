package com.yuyin.live.ui.skill.dialog

import android.content.DialogInterface
import android.view.View
import android.widget.LinearLayout
import androidx.recyclerview.widget.RecyclerView
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.control.HnUserControl
import com.hn.library.recycler.HnLinearLayoutManager
import com.reslibrarytwo.model.HnOrderStatusModel
import com.yuyin.live.R
import com.yuyin.live.ui.skill.adapter.HnSkillUserStatusAdapter
import com.yuyin.live.biz.HnSkillBiz
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.hn.library.ext.toast

/**
 * @Author: weijun
 * @Date: 2021/8/5 14:50
 * @Description:
 */
class HnSkillUserStatusDialog : BaseDialogFragment, BaseRequestStateListener {

    constructor()
    constructor(dialogBuilder: DialogBuilder) : super(dialogBuilder)

    private val mSkillBiz by lazy { HnSkillBiz(mActivity).apply { setListener(this@HnSkillUserStatusDialog) } }
    private val mAdapter by lazy {
        HnSkillUserStatusAdapter().apply {
            setOnItemClickListener { adapter, view, position ->
                takeIf { position >= 0 && position < adapter.data.size } ?.run {
                    (adapter.data[position] as HnOrderStatusModel?)?.apply {
                        if (status_flg != HnUserControl.getInstance().skillResponseStatus){
                            mSkillBiz.changeFiveResponseStatus(status_flg,position)
                        }
                    }
                }
            }
            HnUserControl.getInstance().skillResponseDesc?.apply {
                takeUnless { isEmpty() } ?.run { addData(this) }
            }
        }
    }
    private var flgUpdate = false

    override fun initView(rootView: View?) {
        flgUpdate = false
        rootView?.apply {
            findViewById<RecyclerView>(R.id.rvSkillStatus).apply {
                layoutManager = HnLinearLayoutManager(
                    context,
                    LinearLayout.VERTICAL,
                    false
                )
                adapter = mAdapter
                takeIf { "R" == HnUserControl.getInstance().skillResponseStatus } ?.run {
                    adapter?.let { smoothScrollToPosition(it.itemCount - 1) }
                }
            }
        }
    }

    companion object{
        fun getInstance(): HnSkillUserStatusDialog =
                HnSkillUserStatusDialog(
                        DialogBuilder()
                                .setHeight(429)
                                .setResId(R.layout.dialog_skill_user_status)
                )
    }

    override fun requesting() {}

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (mActivity == null || mActivity.isFinishing) return
        if (mSkillBiz.OrderFiveResponse == type){
            flgUpdate = true
            "设置成功".toast()
            dismissAllowingStateLoss()
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (mActivity == null || mActivity.isFinishing) return
        msg?.toast()
    }

    override fun onDismiss(dialog: DialogInterface) {
        super.onDismiss(dialog)
        takeIf { flgUpdate } ?.apply { callback?.updateLater() }
    }

    private var callback: OnUpdateCallback?= null

    fun setCallback(callback: OnUpdateCallback) : HnSkillUserStatusDialog {
        this.callback = callback
        return this
    }

    interface OnUpdateCallback{
        fun updateLater()
    }
}