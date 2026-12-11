package com.yuyin.live.room.dialog

import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import com.hn.library.dialog.TxBaseDialogBuilder
import com.hn.library.dialog.TxBaseDialogFragment
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerDefUrl
import com.yuyin.live.R
import com.yuyin.live.room.entity.BidingMsgBean

class BidingRoomResultDialog : TxBaseDialogFragment() {
    override fun getContentView() = R.layout.dialog_biding_room_result

    override fun getDialogBuilder(): TxBaseDialogBuilder {
        return TxBaseDialogBuilder()
            .setStyleId(R.style.PXTransDialog)
            .setGravity(Gravity.CENTER)
            .setHeight(PARAMS_WrapContent)
            .setWidth(80)
    }

    companion object {
        fun getInstance(data: BidingMsgBean.BindInfo): BidingRoomResultDialog {
            val args = Bundle().apply {
                putParcelable("data", data)
            }
            return BidingRoomResultDialog().apply {
                arguments = args
            }
        }
    }

    override fun initView(view: View) {
        val data = arguments?.getParcelable<BidingMsgBean.BindInfo>("data") ?: return
        val bgIv = view.findViewById<ImageView>(R.id.bgIv)

        //如果bind_info.users.size==2表示成功结成关系
        val users = data.users
        if (users != null && users.size >= 2) {
            bgIv.setBackgroundResource(R.drawable.room_biding_result_bg2)
            view.findViewById<View>(R.id.bgIv2).visibility = View.VISIBLE
            view.findViewById<TextView>(R.id.relationNameTv).text =
                "${data.relationship_info?.relation_name}关系${data.relationship_info.add_days}天"

            view.findViewById<FrescoImageView>(R.id.userIcon1).setControllerDefUrl(users[0].avatar)
            view.findViewById<TextView>(R.id.userName1).text = users[0].nickname
            view.findViewById<View>(R.id.userLayout2).visibility = View.VISIBLE
            view.findViewById<FrescoImageView>(R.id.userIcon2).setControllerDefUrl(users[1].avatar)
            view.findViewById<TextView>(R.id.userName2).text = users[1].nickname
        } else {
            bgIv.setBackgroundResource(R.drawable.room_biding_result_bg1)
            val user = users?.firstOrNull() ?: return
            view.findViewById<FrescoImageView>(R.id.userIcon1).setControllerDefUrl(user.avatar)
            view.findViewById<TextView>(R.id.userName1).text = user.nickname
        }
    }

    override fun initData() {

    }
}