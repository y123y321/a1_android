package com.yeyinglove.cheng.extra.dialog

import android.os.Bundle
import android.view.View
import com.hn.library.config.NetConstant
import com.hn.library.okgocallback.JsonCallback
import com.hn.library.utils.HnToastUtils
import com.hn.library.utils.HnColorfulNicknameUtil
import com.lzy.okgo.OkGo
import com.reslibrarytwo.model.BidingUnbindModel
import com.reslibrarytwo.model.MyRelationModel
import com.yeyinglove.cheng.extra.base.ViewBindingAlertDialog
import com.yeyinglove.cheng.extra.base.finish
import com.yeyinglove.cheng.extra.databinding.SceneDeleteRelationBinding

class DeleteRelationDialog(
    private val data: MyRelationModel.ListBean,
    private val onConfirm: () -> Unit
) : ViewBindingAlertDialog<SceneDeleteRelationBinding>() {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        canceledOnTouchOutside = true

        binding.tvCancel.setOnClickListener { finish() }
        binding.tvSure.setOnClickListener {
            finish()
            onConfirm()
        }

        OkGo.post<BidingUnbindModel>(NetConstant.setHttpUrl("/user/user/coinToUnbindRelation"))
            .params("user_intimacy_id", data.user_intimacy_id)
            .tag("DeleteRelationDialog")
            .execute(object : JsonCallback<BidingUnbindModel>() {
                override fun onRequestSuccess(model: BidingUnbindModel?, response: String?) {
                    binding.mZLoadingView.visibility = View.GONE
                    binding.contentLayout.visibility = View.VISIBLE

                    val text =
                        "是否确定花费${model?.d}钻石与${data.user_nickname}解除${data.intimacy_category_name}Lv.${data.user_level}关系，关系解除后，亲密值将立即清零！"
                    binding.descTv.text = HnColorfulNicknameUtil.buildNicknameInText(
                        text, data.user_nickname, data.user_colorful_nickname
                    )
                }

                override fun onRequestFailure(code: Int, msg: String?) {
                    HnToastUtils.showToastShort(msg ?: "请稍后再试")
                    finish()
                }
            })
    }

    override fun onDestroyView() {
        OkGo.getInstance().cancelTag("DeleteRelationDialog")
        super.onDestroyView()
    }
}
