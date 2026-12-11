package com.yuyin.live.ui.account.fragment

import android.os.Bundle
import android.text.TextUtils
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.base.HnViewPagerBaseFragment
import com.hn.library.control.HnUserControl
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
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity

class WithDrawAlipayFragment : HnViewPagerBaseFragment(), BaseRequestStateListener {
    lateinit var mEtZFBAccont: HnEditText
    lateinit var mEtZFBName: HnEditText
    lateinit var mEtZFBYzbm: HnEditText
    lateinit var mLlYzm: LinearLayout
    lateinit var mBtnSendCode: HnSendVerifyCodeButton
    private var mAccountBiz: HnAccountBiz? = null

    override fun getContentViewId(): Int {
        return R.layout.fragment_withdraw_alipay
    }

    override fun initView(
        inflater: LayoutInflater?,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ) {}

    override fun onDestroyView() {
        mAccountBiz?.setListener(null)
        mAccountBiz = null
        super.onDestroyView()
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        mEtZFBAccont = view.findViewById(R.id.mEtZFBAccont)
        mEtZFBName = view.findViewById(R.id.mEtZFBName)
        mEtZFBYzbm = view.findViewById(R.id.mEtZFBYzbm)
        mLlYzm = view.findViewById(R.id.mLlYzm)
        mBtnSendCode = view.findViewById(R.id.mBtnSendCode)

        mAccountBiz = HnAccountBiz(mActivity).also { it.setListener(this) }
        mBtnSendCode.setOnClickListener {
            if (HnUserControl.getInstance().isHavePhone) {
                val account = mEtZFBAccont.text.toString().trim()
                if (TextUtils.isEmpty(account)) {
                    HnToastUtils.showToastShort(HnUiUtils.getString(R.string.please_true_zfb_id))
                    return@setOnClickListener
                }
                if (!HnRegexUtils.isMobileExact(account) && !HnRegexUtils.isEmail(account)) {
                    HnToastUtils.showToastShort(HnUiUtils.getString(R.string.please_input_your_zfb_accont))
                    return@setOnClickListener
                }
                val name = mEtZFBName.text.toString().trim()
                if (TextUtils.isEmpty(name)) {
                    HnToastUtils.showToastShort(HnUiUtils.getString(R.string.please_input_your_zfb_name))
                    return@setOnClickListener
                }
                if (mBtnSendCode.isStart) return@setOnClickListener
                mAccountBiz?.getWithDrawYzm(null)
            } else {
                HnBindPhoneHintActivity.luncher(mActivity)
            }
        }
    }

    private var _prefill: WithdrawAccountModel.DBean? = null
    fun setEditMode(b: Boolean) {
        if (b) {
            if (mLlYzm.visibility == View.VISIBLE) return
            mEtZFBName.let {
                it.isEnabled = true
                it.isFocusableInTouchMode = true
                it.isFocusable = true
                it.setText("")
            }
            mEtZFBAccont.let {
                it.isEnabled = true
                it.isFocusableInTouchMode = true
                it.isFocusable = true
                it.setText("")
                if (isVisibleToUser) it.requestFocus()
            }

            mLlYzm.visibility = View.VISIBLE
        } else {
            mEtZFBName.let {
                it.setText(_prefill?.real_name ?: "")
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
            mLlYzm.visibility = View.GONE
        }

        val act = mActivity ?: return
        if (act is HnWithDrawActivity) {
            act.updateViewPagerHeight(calculateHeight())
        }
    }

    fun calculateHeight(): Int {
        if (mLlYzm != null && mLlYzm.visibility == View.VISIBLE) {
            return HnSystemUtils.dip2px(164)
        }
        return HnSystemUtils.dip2px(106)
    }

    fun collectData(): HnHashMap? {
        val account = mEtZFBAccont.text.toString().trim()
        if (TextUtils.isEmpty(account)) {
            HnToastUtils.showToastShort(HnUiUtils.getString(R.string.please_true_zfb_id))
            return null
        }
        if (!HnRegexUtils.isMobileExact(account) && !HnRegexUtils.isEmail(account)) {
            HnToastUtils.showToastShort(HnUiUtils.getString(R.string.please_input_your_zfb_accont))
            return null
        }
        val name = mEtZFBName.text.toString().trim()
        if (TextUtils.isEmpty(name)) {
            HnToastUtils.showToastShort(HnUiUtils.getString(R.string.please_input_your_zfb_name))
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
        map["account_category"] = "zfb"
        map["account"] = account
        map["name"] = name
        if (code != null) map["code"] = code
        return map
    }

    override fun fetchData() {
        mAccountBiz?.getWithDrawAccount("zfb")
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
            if (!TextUtils.isEmpty(model.d.account) && !TextUtils.isEmpty(model.d.real_name)) {
                _prefill = model.d
                setEditMode(false)
            }
            val withdrawTypes = model.d.withdrawTypes
            if (withdrawTypes != null && act is HnWithDrawActivity) {
                act.setChannelData("zfb", withdrawTypes)
            }
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
    }
}
