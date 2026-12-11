package com.yuyin.live.room.dialog

import android.view.Gravity
import android.view.View
import com.hn.library.dialog.TxBaseDialogBuilder
import com.hn.library.dialog.TxBaseDialogFragment
import com.yuyin.live.R

class BidingRoomApplyDialog : TxBaseDialogFragment() {
    override fun getContentView() = R.layout.dialog_biding_room_apply

    override fun getDialogBuilder(): TxBaseDialogBuilder {
        return TxBaseDialogBuilder()
            .setStyleId(R.style.PXTransDialog)
            .setGravity(Gravity.CENTER)
            .setHeight(PARAMS_WrapContent)
            .setWidth(70)
    }

    companion object {
        fun getInstance(): BidingRoomApplyDialog {
            return BidingRoomApplyDialog()
        }
    }

    override fun initView(view: View) {
        isCancelable = false
        view.findViewById<View>(R.id.tvCancel).setOnClickListener {
            mCallBack?.callBack("-1", "", "")
            dismissAllowingStateLoss()
        }
        view.findViewById<View>(R.id.tvSure).setOnClickListener {
            mCallBack?.callBack("0", "", "")
            dismissAllowingStateLoss()
        }
    }

    override fun initData() {
    }
}