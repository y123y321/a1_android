package com.yuyin.live.ui.mall.dialog

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.view.inputmethod.EditorInfo
import android.widget.EditText
import android.widget.TextView
import com.hn.library.base.BaseActivity
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.ext.onClick
import com.hn.library.ext.toast
import com.reslibrarytwo.model.HnSearchResultRoomModel
import com.reslibrarytwo.model.HnStringModel
import com.yuyin.live.R
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.yuyin.live.biz.HnHomeBiz
import com.yuyin.live.biz.HnMallBiz
import java.math.BigInteger

class HnRoomHotCardUseDialog : BaseDialogFragment, BaseRequestStateListener {

    constructor()
    constructor(dialogBuilder: DialogBuilder) : super(dialogBuilder)

    private val userOrnamentId by lazy { arguments?.getString(PARAM_USER_ORNAMENT_ID).orEmpty() }
    private val homeBiz by lazy {
        HnHomeBiz().apply { setListener(this@HnRoomHotCardUseDialog) }
    }
    private lateinit var mallBiz: HnMallBiz

    private lateinit var roomNumberEdit: EditText
    private lateinit var roomNameView: TextView
    private lateinit var quantityView: EditText
    private lateinit var confirmView: TextView

    private var searchingRoomNumber = ""
    private var resolvedRoomNumber = ""
    private var resolvedRoom: HnSearchResultRoomModel.DBean.ListBean? = null
    private var confirmAfterSearch = false
    private var submitting = false
    private var listener: OnUseSuccessListener? = null
    private val searchRoomRunnable = Runnable {
        if (isAdded && !isDetached) searchRoom(false)
    }

    override fun initView(rootView: View?) {
        rootView ?: return
        val activity = mActivity as? BaseActivity ?: return
        mallBiz = HnMallBiz(activity).apply { setListener(this@HnRoomHotCardUseDialog) }
        roomNumberEdit = rootView.findViewById(R.id.etRoomNumber)
        roomNameView = rootView.findViewById(R.id.tvRoomName)
        quantityView = rootView.findViewById(R.id.tvQuantity)
        confirmView = rootView.findViewById(R.id.tvConfirm)

        setQuantity(BigInteger.ONE)
        rootView.findViewById<View>(R.id.tvMinus).onClick {
            val current = readQuantity() ?: BigInteger.ONE
            setQuantity(if (current > BigInteger.ONE) current.subtract(BigInteger.ONE) else BigInteger.ONE)
        }
        rootView.findViewById<View>(R.id.tvPlus).onClick {
            val current = readQuantity() ?: BigInteger.ZERO
            setQuantity(current.add(BigInteger.ONE).max(BigInteger.ONE))
        }
        confirmView.onClick {
            confirm()
        }

        roomNumberEdit.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                roomNumberEdit.removeCallbacks(searchRoomRunnable)
                resolvedRoom = null
                resolvedRoomNumber = ""
                confirmAfterSearch = false
                roomNameView.text = ""
                if (!s.isNullOrBlank()) {
                    roomNumberEdit.postDelayed(searchRoomRunnable, SEARCH_DELAY_MILLIS)
                }
            }

            override fun afterTextChanged(s: Editable?) = Unit
        })
        roomNumberEdit.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_DONE || actionId == EditorInfo.IME_ACTION_SEARCH) {
                searchRoom(false)
                true
            } else {
                false
            }
        }
        roomNumberEdit.onFocusChangeListener = View.OnFocusChangeListener { _, hasFocus ->
            if (!hasFocus && resolvedRoom == null) {
                searchRoom(false)
            }
        }
    }

    private fun confirm() {
        if (submitting) return
        val roomNumber = roomNumberEdit.text?.toString()?.trim().orEmpty()
        if (roomNumber.isEmpty()) {
            "请输入房间ID".toast()
            return
        }
        val number = readQuantity()
        if (number == null) {
            "请输入正确的使用数量".toast()
            return
        }
        if (userOrnamentId.isBlank()) {
            "装扮信息无效，请刷新后重试".toast()
            return
        }
        if (resolvedRoom == null || resolvedRoomNumber != roomNumber) {
            confirmAfterSearch = true
            searchRoom(true)
            return
        }
        submitting = true
        confirmView.isEnabled = false
        confirmView.alpha = 0.6f
        showDoing("", null)
        mallBiz.useRoomHotBoost(userOrnamentId, roomNumber, number.toString())
    }

    private fun readQuantity(): BigInteger? =
        quantityView.text?.toString()?.trim()?.toBigIntegerOrNull()?.takeIf { it >= BigInteger.ONE }

    private fun setQuantity(value: BigInteger) {
        val text = value.toString()
        quantityView.setText(text)
        quantityView.setSelection(text.length)
    }

    private fun searchRoom(showLoading: Boolean) {
        roomNumberEdit.removeCallbacks(searchRoomRunnable)
        val roomNumber = roomNumberEdit.text?.toString()?.trim().orEmpty()
        if (roomNumber.isEmpty() || roomNumber == searchingRoomNumber) return
        searchingRoomNumber = roomNumber
        if (showLoading) showDoing("", null)
        homeBiz.searchRoomData(roomNumber, 1)
    }

    override fun requesting() = Unit

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (!isAdded || isDetached) return
        if (type == mallBiz.MallUseRoomHotBoost) {
            done()
            val message = (obj as? HnStringModel)?.m
            ("使用成功").toast()
            listener?.onUseSuccess()
            dismissAllowingStateLoss()
            return
        }
        if (type != homeBiz.HomeRoomList) return
        done()
        val currentNumber = roomNumberEdit.text?.toString()?.trim().orEmpty()
        val requestedNumber = response.orEmpty()
        if (searchingRoomNumber == requestedNumber) searchingRoomNumber = ""
        if (currentNumber != requestedNumber) return

        val model = obj as? HnSearchResultRoomModel
        resolvedRoom = model?.d?.list?.firstOrNull()
        resolvedRoomNumber = if (resolvedRoom == null) "" else requestedNumber
        roomNameView.text = resolvedRoom?.room_name.orEmpty()

        if (resolvedRoom == null) {
            confirmAfterSearch = false
            "未找到该房间".toast()
            return
        }
        if (confirmAfterSearch) {
            confirmAfterSearch = false
            confirm()
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (!isAdded || isDetached) return
        if (type == mallBiz.MallUseRoomHotBoost) {
            done()
            submitting = false
            confirmView.isEnabled = true
            confirmView.alpha = 1f
            (msg?.takeIf { it.isNotBlank() } ?: "使用失败，请稍后重试").toast()
            return
        }
        if (type != homeBiz.HomeRoomList) return
        done()
        searchingRoomNumber = ""
        confirmAfterSearch = false
        (msg?.takeIf { it.isNotBlank() } ?: "房间查询失败，请稍后重试").toast()
    }

    override fun onDestroyView() {
        if (::roomNumberEdit.isInitialized) {
            roomNumberEdit.removeCallbacks(searchRoomRunnable)
        }
        super.onDestroyView()
    }

    fun setOnUseSuccessListener(listener: OnUseSuccessListener): HnRoomHotCardUseDialog {
        this.listener = listener
        return this
    }

    fun interface OnUseSuccessListener {
        fun onUseSuccess()
    }

    companion object {
        private const val PARAM_USER_ORNAMENT_ID = "PARAM_USER_ORNAMENT_ID"
        private const val SEARCH_DELAY_MILLIS = 500L

        fun getInstance(userOrnamentId: String): HnRoomHotCardUseDialog =
            HnRoomHotCardUseDialog(
                DialogBuilder()
                    .setShowBottomEnable(true)
                    .setDimAbout(0.45f)
                    .setOutCancel(true)
                    .setResId(R.layout.dialog_room_hot_card_use)
            ).apply {
                arguments = (arguments ?: Bundle()).apply {
                    putString(PARAM_USER_ORNAMENT_ID, userOrnamentId)
                }
            }
    }
}
