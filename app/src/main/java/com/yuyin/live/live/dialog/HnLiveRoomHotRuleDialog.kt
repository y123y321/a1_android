package com.yuyin.live.live.dialog

import android.app.Activity
import android.app.Dialog
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.ImageView
import androidx.appcompat.app.AppCompatDialogFragment
import androidx.fragment.app.FragmentManager
import androidx.recyclerview.widget.RecyclerView
import com.hn.library.recycler.HnLinearLayoutManager
import com.hn.library.utils.HnUtils
import com.reslibrarytwo.model.HnLiveRoomHotRankModel
import com.yuyin.live.R
import com.yuyin.live.live.adapter.HnLiveRoomHotRuleAdapter
import com.hn.library.ext.onClick

/**
 * @Author: weijun
 * @Date: 2021/6/29 12:18
 * @Description:
 */
class HnLiveRoomHotRuleDialog : AppCompatDialogFragment(){

    private var mActivity:Activity ?= null
    private val mAdapter by lazy { HnLiveRoomHotRuleAdapter().apply { arguments?.let { setNewInstance(it.getParcelableArrayList(PARAM)) } } }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        activity?.let { mActivity = it }
    }

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        return initDialog(View.inflate(mActivity, R.layout.dialog_live_room_hot_rule, null).apply {
            findViewById<ImageView>(R.id.ivCancel).onClick { dismissAllowingStateLoss() }
            findViewById<RecyclerView>(R.id.rv).apply {
                layoutManager =
                    HnLinearLayoutManager(mActivity)
                setHasFixedSize(true)
                adapter = mAdapter
            }
        })
    }

    private fun initDialog(view : View) : Dialog{
        val dialog = mActivity?.let { Dialog(it, R.style.PXCenterDialog) }
        dialog!!.setContentView(view)
        val window = dialog.window
        window!!.setGravity(Gravity.CENTER)
        val params = window.attributes
        params.width = mActivity!!.windowManager.defaultDisplay.width - HnUtils.dip2px(mActivity,80.0f)
        window.attributes = params
        return dialog
    }

    override fun show(manager: FragmentManager, tag: String?) {
        try {
            manager.beginTransaction().remove(this).commitAllowingStateLoss()
            super.show(manager, "hoTrOMMdIALOG")
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    companion object{

        const val PARAM = "PARAM"

        fun getInstance(list : ArrayList<HnLiveRoomHotRankModel.DBean.RuleBean>) : HnLiveRoomHotRuleDialog =
                HnLiveRoomHotRuleDialog().apply { arguments = Bundle().apply { putParcelableArrayList(PARAM, list) } }
    }
}