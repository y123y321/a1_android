package com.yuyin.live.ui.home.dailog

import android.content.DialogInterface
import android.os.Bundle
import android.text.TextUtils
import android.view.View
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerOriginal
import com.reslibrarytwo.model.HnTurnBackModel
import com.yuyin.live.R
import com.yuyin.live.ui.home.adapter.HnTurnBackRewardAdapter
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.hn.library.ext.visible

/**
 * @Author: weijun 回归
 * @Date: 2021/11/15 10:21
 * @Description:
 */
class HnTurnBackRewardDialog : BaseDialogFragment {

    constructor()
    constructor(dialogBuilder: DialogBuilder) : super(dialogBuilder)

    private val mTitle by lazy { arguments?.getString(PARAM_TITLE, "") ?: "" }
    private val mTips by lazy { arguments?.getString(PARAM_TIPS, "") ?: "" }

    override fun initView(rootView: View?) {
        val model = arguments?.getParcelableArrayList<HnTurnBackModel.DataBean.RewardBean>(
            PARAM_MODEL
        )
        if (model == null || mActivity == null) {
            dismissAllowingStateLoss()
            return
        }
        val list = model as ArrayList<HnTurnBackModel.DataBean.RewardBean>
        rootView?.apply {
            if (!TextUtils.isEmpty(mTitle)) {
                findViewById<TextView>(R.id.tvTurnBackHint).text = "$mTitle"
            }
            if (!TextUtils.isEmpty(mTips)) {
                findViewById<TextView>(R.id.tvBottom).text = "$mTips"
            }

            findViewById<RelativeLayout>(R.id.rlRoot).visible(list.size == 1)
            findViewById<RecyclerView>(R.id.rvReward).visible(list.size > 1)

            if (list.size == 1) {
                findViewById<FrescoImageView>(R.id.mIvImage).apply iv@{
                    setControllerOriginal(list[0].icon)
                }
                findViewById<TextView>(R.id.tvDay).text = list[0].effective
            } else {
                findViewById<RecyclerView>(R.id.rvReward).apply {
                    layoutManager = GridLayoutManager(mActivity, 2)
                    adapter = HnTurnBackRewardAdapter().apply {
                        setList(list)
                    }
                }
            }
        }
    }

    override fun onDismiss(dialog: DialogInterface) {
        super.onDismiss(dialog)
        dismiss.invoke()
    }

    lateinit var dismiss: () -> Unit

    companion object {

        private const val PARAM_TITLE = "PARAM_TITLE"
        private const val PARAM_MODEL = "PARAM_MODEL"
        private const val PARAM_TIPS = "PARAM_TIPS"

        fun getInstance(model: ArrayList<HnTurnBackModel.DataBean.RewardBean>, title: String?, tips: String?, listener: () -> Unit): HnTurnBackRewardDialog =
                HnTurnBackRewardDialog(
                        DialogBuilder()
                                .setHeight(344)
                                .setWidth(274)
                                .setShowBottomEnable(false)
                                .setResId(R.layout.dialog_turnback)
                ).apply {
                    arguments = Bundle().apply {
                        putParcelableArrayList(PARAM_MODEL, model)
                        putString(PARAM_TITLE, title)
                        putString(PARAM_TIPS, tips)
                    }
                    dismiss = listener
                }
    }
}