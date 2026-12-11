package com.yeyinglove.cheng.extra.ui.game

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.GridLayoutManager
import com.hn.library.base.adapter.BaseViewHolder
import com.hn.library.base.adapter.CommRecyclerAdapter
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerDefUrlNoPlace
import com.reslibrarytwo.model.CapsuleToysPlayResult
import com.yeyinglove.cheng.extra.R
import com.yeyinglove.cheng.extra.base.ViewBindingAlertDialog
import com.yeyinglove.cheng.extra.base.finish
import com.yeyinglove.cheng.extra.databinding.SceneCapsuleToysResultDialogBinding

class CapsuleToysResultDialog(private val list: List<CapsuleToysPlayResult.RewardBean>) :
    ViewBindingAlertDialog<SceneCapsuleToysResultDialogBinding>() {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        canceledOnTouchOutside = true

        binding.closeIv.setOnClickListener { finish() }

        binding.recyclerView.layoutManager = GridLayoutManager(sceneContext, 3)
        binding.recyclerView.adapter = object : CommRecyclerAdapter() {
            override fun getItemCount(): Int {
                return list.size
            }

            override fun onBindView(holder: BaseViewHolder, position: Int) {
                val item = list[position]
                holder.getView<FrescoImageView>(R.id.giftIcon)
                    .setControllerDefUrlNoPlace(item.user_capsule_toys_extra_icon)
                holder.getView<TextView>(R.id.giftName).text =
                    "${item.user_capsule_toys_extra_name} x${item.user_capsule_toys_extra_number}"
            }

            override fun getLayoutID(position: Int): Int {
                return R.layout.item_capsule_result
            }
        }
    }
}