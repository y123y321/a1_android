package com.yuyin.live.ui.bindphone.activity

import android.text.TextUtils
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.utils.HnRegexUtils
import com.hn.library.utils.HnToastUtils
import com.hn.library.utils.HnUiUtils
import com.hn.library.view.edit.HnEditText
import com.reslibrarytwo.event.EventBusBean
import com.yuyin.live.R
import com.yuyin.live.biz.HnLoginBiz
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.hn.library.ext.onClick
import com.hn.library.ext.toast
import org.greenrobot.eventbus.Subscribe
import org.greenrobot.eventbus.ThreadMode

/**
 * @Author: weijun
 * @Date: 2022/1/18 18:10
 * @Description:
 */
class HnBindPhoneDialog : BaseDialogFragment, BaseRequestStateListener {

    constructor()
    constructor(dialogBuilder: DialogBuilder) : super(dialogBuilder)

    private lateinit var mEtPhone: HnEditText
    private lateinit var mTvLogin: TextView

    override fun initView(rootView: View?) {
        rootView?.apply {
            findViewById<ImageView>(R.id.ivBack)?.onClick {
                dismissAllowingStateLoss()
            }

            mEtPhone = findViewById(R.id.et_phone)
            mTvLogin = findViewById(R.id.tv_login)

            mTvLogin.onClick {
                if (TextUtils.isEmpty(mEtPhone.text.toString().trim { it <= ' ' })) {
                    HnToastUtils.showToastShort(HnUiUtils.getString(R.string.phone_account))
                    return@onClick
                }
                if (!HnRegexUtils.isMobileExact(mEtPhone.text.toString().trim { it <= ' ' })) {
                    HnToastUtils.showToastShort(HnUiUtils.getString(R.string.phone_account_true))
                    return@onClick
                }
                if (!HnUiUtils.isSurePhoneLogin(mEtPhone.text.toString().trim { it <= ' ' })) {
                    HnToastUtils.showToastShort(HnUiUtils.getString(R.string.phone_account_true))
                    return@onClick
                }
                mTvLogin.isClickable = false
                showDoing("", null)
                mHnLoginBiz.sendSMS(mEtPhone.text.toString())
            }
        }
    }

    private val mHnLoginBiz by lazy { HnLoginBiz().apply { setLoginListener(this@HnBindPhoneDialog) } }

    companion object {
        fun getInstance(): HnBindPhoneDialog =
                HnBindPhoneDialog(
                        DialogBuilder()
                                .setHeight(268)
                                .setShowBottomEnable(true)
                                .setResId(R.layout.activitu_bind_phone)
                )
    }

    override fun requesting() {

    }

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (mActivity == null || mActivity.isFinishing) {
            return
        }
        done()
        if (mHnLoginBiz.LoginSendSms == type) {
            if (!TextUtils.isEmpty(mEtPhone.text.toString())) {
                HnBindPhoneCodeDialog.getinstance(response).show(childFragmentManager)
                HnToastUtils.showToastShort(HnUiUtils.getString(R.string.send_sms_success_notice_receive))
                mEtPhone.isEnabled = true
            }
            mTvLogin.isClickable = true
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (mActivity == null || mActivity.isFinishing) {
            return
        }
        done()
        mTvLogin.isClickable = true
        msg?.toast()
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    @Synchronized
    fun onEventBusCallBack(event: EventBusBean?) {
        if (event == null) {
            return
        }
        if (998 == event.pos && "998" == event.type && event.obj == null) {
            dismissAllowingStateLoss()
        }
    }
}