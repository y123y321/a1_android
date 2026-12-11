package com.yuyin.live.ui.gift.adapter

import com.hn.library.utils.HnColorfulNicknameUtil

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.control.HnUserControl
import com.hn.library.fresco.FrescoImageView
import com.hn.library.loadstate.HnLoadingLayout
import com.hn.library.recycler.HnLinearLayoutManager
import com.yuyin.live.R
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.hn.library.ext.onClick
import com.hn.library.fresco.setControllerDefUrlNoPlace
import com.yuyin.live.ui.relationship.HnRelationShipSelectDialog
import com.yuyin.live.room.model.TtEnterRoomMessageModel
import java.util.ArrayList

/**
 * @Author: weijun
 * @Date: 2022/1/18 14:39
 * @Description:
 */
class HnMicPersonAdapter : BaseDialogFragment {

    constructor() : super()
    constructor(dialogBuilder: DialogBuilder) : super(dialogBuilder)

    private val lists: ArrayList<TtEnterRoomMessageModel.DBean.RoomSeatBean>? by lazy(LazyThreadSafetyMode.NONE) { arguments?.getParcelableArrayList(
        DATA
    ) }

    override fun initView(rootView: View?) {
        rootView?.apply {
            val loadingLayout = findViewById<HnLoadingLayout>(R.id.loadingLayout)
            loadingLayout.setEmptyText("麦上没有人哦~")
            if (lists == null || lists!!.isEmpty()) {
                loadingLayout.status = HnLoadingLayout.Empty
            } else {
                loadingLayout.status = HnLoadingLayout.Success
            }
            findViewById<ImageView>(R.id.ivBack)?.onClick { dismissAllowingStateLoss() }
            with(findViewById<RecyclerView>(R.id.rv)) {
                layoutManager =
                    HnLinearLayoutManager(context)
                adapter = with(HnMicPersonDialog()) {
                    lists?.forEach {
                        if (!HnUserControl.getInstance().isMe(it.user_id)) {
                            addData(it)
                        }
                    }
                    setOnItemChildClickListener { adapter, view, position ->
                        takeIf { position < 0 || position >= data.size }?.run { return@setOnItemChildClickListener }
//                        HnRelationShipSelectDialog.getInstance(data[position].user_id, data[position].user_avatar, data[position].user_nickname, "").show(childFragmentManager)
                    }
                    this
                }
            }
        }
    }

    companion object {
        private const val DATA = "dada"
        fun start(mMicData: ArrayList<TtEnterRoomMessageModel.DBean.RoomSeatBean>): HnMicPersonAdapter = HnMicPersonAdapter(
                DialogBuilder()
                        .setHeight(341)
                        .setShowBottomEnable(true)
                        .setResId(R.layout.dialog_mic_person)
        ).apply { arguments = Bundle().apply { putParcelableArrayList(DATA, mMicData) } }
    }

    private inner class HnMicPersonDialog : BaseQuickAdapter<TtEnterRoomMessageModel.DBean.RoomSeatBean, BaseViewHolder>(R.layout.item_mic_person) {
        override fun convert(holder: BaseViewHolder, item: TtEnterRoomMessageModel.DBean.RoomSeatBean) {
            holder.apply {
                item.apply {
                    getView<FrescoImageView>(R.id.mIvHead).setControllerDefUrlNoPlace(user_avatar)
                    setText(R.id.tvname, HnColorfulNicknameUtil.buildNickname(user_nickname, user_colorful_nickname))
                }
            }
        }

        init {
            addChildClickViewIds(R.id.tvBuild)
        }
    }
}

