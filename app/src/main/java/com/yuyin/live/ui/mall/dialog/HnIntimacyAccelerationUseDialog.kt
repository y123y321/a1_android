package com.yuyin.live.ui.mall.dialog

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.hn.library.base.BaseActivity
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.ext.onClick
import com.hn.library.ext.toast
import com.reslibrarytwo.model.HnIntimacyAccelerationModel
import com.reslibrarytwo.model.HnStringModel
import com.yuyin.live.R
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.yuyin.live.biz.HnMallBiz
import com.yuyin.live.ui.mall.adapter.HnIntimacyAccelerationAdapter
import java.math.BigInteger

class HnIntimacyAccelerationUseDialog : BaseDialogFragment, BaseRequestStateListener {

    constructor()
    constructor(dialogBuilder: DialogBuilder) : super(dialogBuilder)

    private val userOrnamentId by lazy { arguments?.getString(PARAM_USER_ORNAMENT_ID).orEmpty() }
    private val relationAdapter = HnIntimacyAccelerationAdapter()
    private lateinit var mallBiz: HnMallBiz
    private lateinit var relationListLayout: View
    private lateinit var relationRecyclerView: RecyclerView
    private lateinit var progressView: ProgressBar
    private lateinit var emptyLayout: View
    private lateinit var emptyView: TextView
    private lateinit var quantityLayout: View
    private lateinit var quantityView: EditText
    private lateinit var confirmView: TextView
    private var submitting = false
    private var listener: OnUseSuccessListener? = null

    override fun initView(rootView: View?) {
        rootView ?: return
        val activity = mActivity as? BaseActivity ?: return
        mallBiz = HnMallBiz(activity).apply {
            setListener(this@HnIntimacyAccelerationUseDialog)
        }
        relationListLayout = rootView.findViewById(R.id.layoutRelationList)
        progressView = rootView.findViewById(R.id.progressRelations)
        emptyLayout = rootView.findViewById(R.id.layoutRelationEmpty)
        emptyView = rootView.findViewById(R.id.tvRelationEmpty)
        quantityLayout = rootView.findViewById(R.id.layoutQuantity)
        quantityView = rootView.findViewById(R.id.tvQuantity)
        confirmView = rootView.findViewById(R.id.tvConfirm)
        relationRecyclerView = rootView.findViewById<RecyclerView>(R.id.rvRelations).apply {
            layoutManager = LinearLayoutManager(context)
            adapter = relationAdapter
        }
        quantityLayout.visibility = View.GONE
        confirmView.visibility = View.GONE

        setQuantity(BigInteger.ONE)
        rootView.findViewById<View>(R.id.ivMinus).onClick {
            val current = readQuantity() ?: BigInteger.ONE
            setQuantity(if (current > BigInteger.ONE) current.subtract(BigInteger.ONE) else BigInteger.ONE)
        }
        rootView.findViewById<View>(R.id.ivPlus).onClick {
            val current = readQuantity() ?: BigInteger.ZERO
            setQuantity(current.add(BigInteger.ONE).max(BigInteger.ONE))
        }
        confirmView.onClick { confirmUse() }

        mallBiz.getIntimacyAccelerationList()
    }

    private fun confirmUse() {
        if (submitting) return
        val relation = relationAdapter.getSelectedItem()
        if (relation == null || relation.intimacyId.isNullOrBlank()) {
            "请选择要加速的关系".toast()
            return
        }
        if (userOrnamentId.isBlank()) {
            "装扮信息无效，请刷新后重试".toast()
            return
        }
        val number = readQuantity()
        if (number == null) {
            "请输入正确的使用数量".toast()
            return
        }
        submitting = true
        confirmView.isEnabled = false
        confirmView.alpha = 0.6f
        showDoing("", null)
        mallBiz.useIntimacyAcceleration(
            userOrnamentId,
            relation.intimacyId,
            number.toString()
        )
    }

    private fun readQuantity(): BigInteger? =
        quantityView.text?.toString()?.trim()?.toBigIntegerOrNull()?.takeIf { it >= BigInteger.ONE }

    private fun setQuantity(value: BigInteger) {
        val text = value.toString()
        quantityView.setText(text)
        quantityView.setSelection(text.length)
    }

    override fun requesting() = Unit

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (!isAdded || isDetached) return
        when (type) {
            mallBiz.MallIntimacyAccelerationList -> {
                progressView.visibility = View.GONE
                val list = (obj as? HnIntimacyAccelerationModel)?.d?.list.orEmpty()
                relationAdapter.submitList(list)
                updateRelationListHeight(list.size)
                showRelationContent(list.isNotEmpty())
            }
            mallBiz.MallUseIntimacyAcceleration -> {
                done()
                val message = (obj as? HnStringModel)?.m
//                (message?.takeIf { it.isNotBlank() } ?: "使用成功").toast()
                ("使用成功").toast()
                listener?.onUseSuccess()
                dismissAllowingStateLoss()
            }
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (!isAdded || isDetached) return
        when (type) {
            mallBiz.MallIntimacyAccelerationList -> {
                progressView.visibility = View.GONE
                updateRelationListHeight(0)
                emptyView.text = "关系列表加载失败"
                showRelationContent(false)
            }
            mallBiz.MallUseIntimacyAcceleration -> {
                done()
                submitting = false
                confirmView.isEnabled = true
                confirmView.alpha = 1f
            }
        }
        (msg?.takeIf { it.isNotBlank() } ?: "请求失败，请稍后重试").toast()
    }

    private fun updateRelationListHeight(itemCount: Int) {
        val heightDp = when {
            itemCount <= 0 -> EMPTY_STATE_HEIGHT_DP
            itemCount <= MAX_FULLY_VISIBLE_ITEMS -> RELATION_ITEM_HEIGHT_DP * itemCount
            else -> RELATION_ITEM_HEIGHT_DP * MAX_VISIBLE_ITEMS
        }
        relationListLayout.layoutParams = relationListLayout.layoutParams.apply {
            height = (heightDp * resources.displayMetrics.density).toInt()
        }
    }

    private fun showRelationContent(hasData: Boolean) {
        relationRecyclerView.visibility = if (hasData) View.VISIBLE else View.GONE
        emptyLayout.visibility = if (hasData) View.GONE else View.VISIBLE
        quantityLayout.visibility = if (hasData) View.VISIBLE else View.GONE
        confirmView.visibility = if (hasData) View.VISIBLE else View.GONE
    }

    fun setOnUseSuccessListener(listener: OnUseSuccessListener): HnIntimacyAccelerationUseDialog {
        this.listener = listener
        return this
    }

    fun interface OnUseSuccessListener {
        fun onUseSuccess()
    }

    companion object {
        private const val PARAM_USER_ORNAMENT_ID = "PARAM_USER_ORNAMENT_ID"
        private const val RELATION_ITEM_HEIGHT_DP = 88f
        private const val EMPTY_STATE_HEIGHT_DP = 116f
        private const val MAX_FULLY_VISIBLE_ITEMS = 2
        private const val MAX_VISIBLE_ITEMS = 2.5f

        fun getInstance(userOrnamentId: String): HnIntimacyAccelerationUseDialog =
            HnIntimacyAccelerationUseDialog(
                DialogBuilder()
                    .setShowBottomEnable(true)
                    .setDimAbout(0.45f)
                    .setOutCancel(true)
                    .setResId(R.layout.dialog_intimacy_acceleration_use)
            ).apply {
                arguments = (arguments ?: Bundle()).apply {
                    putString(PARAM_USER_ORNAMENT_ID, userOrnamentId)
                }
            }
    }
}
