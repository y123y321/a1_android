package com.yuyin.live.ui.account.fragment

import android.os.Bundle
import android.text.TextUtils
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.base.HnViewPagerBaseFragment
import com.hn.library.okgocallback.Convert
import com.hn.library.okgocallback.HnHashMap
import com.hn.library.utils.HnRegexUtils
import com.hn.library.utils.HnSystemUtils
import com.hn.library.utils.HnToastUtils
import com.hn.library.utils.HnUiUtils
import com.hn.library.view.HnSendVerifyCodeButton
import com.hn.library.view.edit.HnEditText
import com.reslibrarytwo.model.WithdrawAccountModel
import com.yuyin.live.R
import com.yuyin.live.biz.HnAccountBiz
import com.yuyin.live.ui.account.activity.HnWithDrawActivity

class WithDrawBankFragment : HnViewPagerBaseFragment(), BaseRequestStateListener {
    lateinit var mEtZFBAccont: HnEditText
    lateinit var mEtZFBName: HnEditText
    lateinit var mEtPhone: HnEditText
    lateinit var mEtZFBYzbm: HnEditText
    lateinit var mLlYzm: LinearLayout
    lateinit var mBtnSendCode: HnSendVerifyCodeButton
    private var mAccountBiz: HnAccountBiz? = null

    override fun getContentViewId(): Int {
        return R.layout.fragment_withdraw_bank
    }

    override fun onDestroyView() {
        mAccountBiz?.setListener(null)
        mAccountBiz = null
        super.onDestroyView()
    }

    override fun initView(
        inflater: LayoutInflater?,
        container: ViewGroup,
        savedInstanceState: Bundle?
    ) {
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        mEtZFBAccont = view.findViewById(R.id.mEtZFBAccont)
        mEtZFBName = view.findViewById(R.id.mEtZFBName)
        mEtPhone = view.findViewById(R.id.mEtPhone)
        mEtZFBYzbm = view.findViewById(R.id.mEtZFBYzbm)
        mLlYzm = view.findViewById(R.id.mLlYzm)
        mBtnSendCode = view.findViewById(R.id.mBtnSendCode)

        if (_prefill != null && !TextUtils.isEmpty(_prefill?.account_phone)) {
            mLlYzm.visibility = View.VISIBLE
        } else {
            mLlYzm.visibility = View.GONE
        }

        mAccountBiz = HnAccountBiz(mActivity).also { it.setListener(this) }
        mBtnSendCode.setOnClickListener {
            val account = mEtZFBAccont.text.toString().trim()
            if (TextUtils.isEmpty(account)) {
                HnToastUtils.showToastShort("请填写本人的银行卡卡号")
                return@setOnClickListener
            }
            val name = mEtZFBName.text.toString().trim()
            if (TextUtils.isEmpty(name)) {
                HnToastUtils.showToastShort("请填写本人的银行卡真实姓名")
                return@setOnClickListener
            }
            val phone = mEtPhone.text.toString().trim()
            if (TextUtils.isEmpty(phone) || !HnRegexUtils.isMobileExact(phone)) {
                HnToastUtils.showToastShort("请填写银行卡绑定手机号码")
                return@setOnClickListener
            }
            if (mBtnSendCode.isStart) return@setOnClickListener
            mAccountBiz?.getWithDrawYzm(phone)
        }
    }

    private var _prefill: WithdrawAccountModel.DBean? = null
    fun setEditMode(b: Boolean) {
        if (b) {
            mEtZFBAccont.isFocusable = true
            mEtZFBAccont.isFocusableInTouchMode = true
            mEtZFBAccont.isEnabled = true
            mEtZFBAccont.setText("")
            
            mEtZFBName.isFocusable = true
            mEtZFBName.isFocusableInTouchMode = true
            mEtZFBName.isEnabled = true
            mEtZFBName.setText("")
            
            mEtPhone.isFocusable = true
            mEtPhone.isFocusableInTouchMode = true
            mEtPhone.isEnabled = true
            mEtPhone.setText("")

            if (mLlYzm != null) {
                mLlYzm.visibility = View.VISIBLE
            }
            
            if (isVisibleToUser) {
                mEtZFBAccont.requestFocus()
            }
        } else {
            mEtZFBName.let {
                it.setText(_prefill?.real_name ?: "")
                it.isEnabled = false
                it.isFocusable = false
                it.isFocusableInTouchMode = false
            }
            mEtPhone.let {
                it.setText(_prefill?.account_phone ?: "")
                it.isEnabled = false
                it.isFocusable = false
                it.isFocusableInTouchMode = false
            }
            mEtZFBAccont.let {
                it.setText(_prefill?.account ?: "")
                it.isEnabled = false
                it.isFocusable = false
                it.isFocusableInTouchMode = false
            }
            if (_prefill != null && !TextUtils.isEmpty(_prefill?.account_phone)) {
                mLlYzm.visibility = View.VISIBLE
            } else {
                mLlYzm.visibility = View.GONE
            }
        }

        val act = mActivity ?: return
        if (act is HnWithDrawActivity) {
            act.updateViewPagerHeight(calculateHeight())
        }
    }

    fun calculateHeight(): Int {
        if (mLlYzm != null && mLlYzm.visibility == View.VISIBLE) {
            return HnSystemUtils.dip2px(222)
        }
        return HnSystemUtils.dip2px(164)
    }

    private fun showVerificationLayout() {
        if (mLlYzm == null) return
        if (mLlYzm.visibility == View.VISIBLE) return
        mLlYzm.visibility = View.VISIBLE
        val act = mActivity ?: return
        if (act is HnWithDrawActivity) {
            act.updateViewPagerHeight(calculateHeight())
        }
    }

    fun collectData(): HnHashMap? {
        val account = mEtZFBAccont.text.toString().trim()
        if (TextUtils.isEmpty(account)) {
            HnToastUtils.showToastShort("请填写本人的银行卡卡号")
            return null
        }
        val name = mEtZFBName.text.toString().trim()
        if (TextUtils.isEmpty(name)) {
            HnToastUtils.showToastShort("请填写本人的银行卡真实姓名")
            return null
        }
        val phone = mEtPhone.text.toString().trim()
        if (TextUtils.isEmpty(phone)) {
            HnToastUtils.showToastShort("请填写银行卡绑定手机号码")
            return null
        }
        var code: String? = null
        if (mLlYzm.visibility == View.VISIBLE) {
            code = mEtZFBYzbm.text.toString().trim()
            if (TextUtils.isEmpty(code)) {
                HnToastUtils.showToastShort(HnUiUtils.getString(R.string.please_input_yzb))
                return null
            }
        }
        val map = HnHashMap()
        map["account_category"] = "bank"
//        map["account"] = account
        map["card_no"] = account
        map["name"] = name
        map["phone"] = phone
        if (code != null) map["code"] = code
        return map
    }

    override fun fetchData() {
        mAccountBiz?.getWithDrawAccount("bank")
    }

    fun forceFetchData() {
        if (_prefill != null) return
        fetchData()
    }

    override fun requesting() {
    }

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        val act = mActivity ?: return
        val accountBiz = mAccountBiz ?: return
        if (accountBiz.WithdrawYzm.equals(type)) {
            mBtnSendCode.startCountDownTimer()
            HnToastUtils.showCenterToast(R.string.send_sms_success_notice_receive)
        } else if (accountBiz.WithdrawAccount == type) {
            val model = obj as WithdrawAccountModel
            if (!TextUtils.isEmpty(model.d.account) && !TextUtils.isEmpty(model.d.real_name) &&
                !TextUtils.isEmpty(model.d.account_phone)
            ) {
                val card = Convert.fromJson(model.d.account, BankCard::class.java)
                model.d.account = card.cardNo
                _prefill = model.d
                setEditMode(false)
            }
            showVerificationLayout()

            val withdrawTypes = model.d.withdrawTypes
            if (withdrawTypes != null && act is HnWithDrawActivity) {
                act.setChannelData("bank", withdrawTypes)
            }
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
    }
}

data class BankCard(
    val cardNo: String,
)
