package com.yuyin.live.ui.login.activity

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Message
import android.text.TextUtils

import com.hn.library.base.BaseActivity
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.config.HnConstants
import com.hn.library.config.NetConstant
import com.hn.library.control.HnUserControl
import com.hn.library.dialog.CommDialog
import com.hn.library.utils.*
import com.hn.library.view.edit.SplitEditText
import com.reslibrarytwo.model.HnLoginModel
import com.yuyin.live.HnMainActivity
import com.yuyin.live.R
import com.yuyin.live.biz.HnLoginBiz
import com.hn.library.ext.no
import com.hn.library.ext.onClick
import com.hn.library.ext.putExtras
import com.yuyin.live.utils.CommonUtil
import kotlinx.android.synthetic.main.activity_hn_change_device_verify.*
import java.lang.ref.WeakReference

/**
 * 更换设备验证
 */
class HnChangeDeviceVerifyActivity : BaseActivity(), BaseRequestStateListener {

    private val account by lazy { intent?.getStringExtra(PARAM_ACCOUNT) ?: let { "" } }
    private val password by lazy { intent?.getStringExtra(PARAM_PASSWORD) ?: let { "" } }
    private val phone by lazy { intent?.getStringExtra(PARAM_PHONE) ?: let { "" } }
    private val mHnLoginBiz by lazy { HnLoginBiz(this).apply { setLoginListener(this@HnChangeDeviceVerifyActivity) } }
    private val myHandler by lazy { MyHandler(this) }
    private var time: Long = 0

    private var realPhone = ""

    override fun getContentViewId(): Int = R.layout.activity_hn_change_device_verify

    override fun onCreateNew(savedInstanceState: Bundle?) {
        setImmersionStatue()
        setShowTitleBar(false)
        setSwipeBackEnable(false)
        setShowBack(false)
        initParam()
        initListener()
        phone.isEmpty().no {
            realPhone = phone
            tvVerifyHint.text = "短信已发送到 ${phone.let { CommonUtil.phoneEncrypt(phone) }}"
        }
    }

    private fun initListener() {
        ivBack?.onClick { killMySelf() }
        splitEditText?.setOnTextInputListener(object : SplitEditText.OnSimpleTextInputListener() {
            override fun onTextInputCompleted(text: String) {
                doLogin(text)
            }
        })
        tvTimeCount?.onClick {
            if (time <= 0) {
                showDoing(HnUiUtils.getString(R.string.loading), null)
                mHnLoginBiz.sendSMS(phone)
            }
        }
    }

    private fun initParam() {
        val save_time = HnPrefUtils.getLong(HnConstants.Setting.TIME_COUNT_STAMP, 0)
        val now = System.currentTimeMillis() / 1000
        val diff = 60 - (now - save_time)
        if (diff <= 0) {
            showDoing(HnUiUtils.getString(R.string.loading), null)
            mHnLoginBiz.sendSMS(phone)
            time = 60
        } else {
            time = diff
            myHandler.sendEmptyMessage(MESSAGE_TIME_COUNT)
        }
    }

    private fun doLogin(text: String) {
        if (account.isEmpty()) {
            HnToastUtils.showCenterToast("手机号异常")
            return
        }
        if (text.isEmpty()) {
            HnToastUtils.showCenterToast("验证码异常")
            return
        }
        checkPermission(text)
    }

    private fun checkPermission(code: String) {
        if (isFinishing) return
        showLoadDoing()
        mHnLoginBiz.executeLogin(phone, code, HnLoginBiz.PhoneYzm, "")
    }

    @Synchronized
    private fun showLoadDoing() {
        if (isFinishing) return
        showDoing(HnUiUtils.getString(R.string.loading), false, null)
    }

    private fun killMySelf() {
        finish()
    }

    override fun onBackPressed() {
        killMySelf()
    }

    override fun onDestroy() {
        super.onDestroy()
        HnUtils.hideSoftInputFrom(splitEditText, this@HnChangeDeviceVerifyActivity)
        myHandler.removeCallbacksAndMessages(null)
    }

    override fun getInitData() {

    }

    override fun requesting() {

    }

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (isFinishing) return
        done()
        if (mHnLoginBiz.LoginSendSms == type) {
            HnToastUtils.showToastShort(HnUiUtils.getString(R.string.send_sms_success_notice_receive))
            HnPrefUtils.setLong(
                HnConstants.Setting.TIME_COUNT_STAMP,
                System.currentTimeMillis() / 1000
            )
            myHandler.sendEmptyMessage(MESSAGE_TIME_COUNT)
        } else if (mHnLoginBiz.LoginApp == type) {
            (obj as HnLoginModel?)?.d?.apply {
                if (account_list == null || account_list.isEmpty()) {
                    if (HnUserControl.getInstance().userInfo != null && HnUserControl.getInstance().userInfo.tim != null && !TextUtils.isEmpty(
                            HnUserControl.getInstance().userInfo.tim.sign
                        )
                    ) {
                        if (HnLoginBiz.PhoneId == response) {
                            HnUserControl.getInstance().isTouristUser = true
                        }

                        loginTcIm()
                    } else {
                        CommDialog
                            .newInstance(this@HnChangeDeviceVerifyActivity)
                            .setClickListen { }
                            .setContent(HnUiUtils.getString(R.string.im_login_error_again))
                            .show()
                    }

                } else {
                    HnMultiAccountActivity.start(
                        this@HnChangeDeviceVerifyActivity,
                        account_list,
                        user_account,
                        user_pwd,
                        "by_pwd"
                    )
                }
            }
        }
    }

    private fun loginTcIm() {
        if (isFinishing) return
        HnPrefUtils.setString(
            NetConstant.User.USER_IMSIG,
            HnUserControl.getInstance().userInfo.tim.sign
        )
        splitEditText.setText("")
        if (0 == HnUserControl.getInstance().userSex) {
            HnFirstEditMessageActivity.luncher(this, true)
        } else {
            HnLocalPhoneUtil.getInstance().removeLocalPhoneListener()
            openActivity(HnMainActivity::class.java)
            finishLoginActivity()
            HnPrefUtils.removeValue(HnConstants.Setting.TIME_COUNT_STAMP)
            HnPrefUtils.removeValue(HnConstants.Setting.LOGIN_LAST_PHONE)
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (isFinishing) return
        done()
        if (mHnLoginBiz.LoginApp == type) {
            CommDialog
                .newInstance(this)
                .setClickListen { }
                .setContent(msg)
                .show()
        } else if (mHnLoginBiz.LoginSendSms == type) {
            HnToastUtils.showCenterToast( msg)
        }
    }

    private class MyHandler(activity: Activity) : Handler() {
        val reference: WeakReference<Activity> = WeakReference(activity)
        override fun handleMessage(msg: Message) {
            (reference.get() as HnChangeDeviceVerifyActivity).apply {
                if (time <= 0) {
                    tvTimeCount.text = "重新获取"
                    myHandler.removeCallbacksAndMessages(null)
                } else {
                    time--
                    tvTimeCount.text = "${time}s"
                    myHandler.sendEmptyMessageDelayed(MESSAGE_TIME_COUNT, 1000)
                }
            }
        }
    }

    companion object {
        private const val PARAM_ACCOUNT = "param_account"
        private const val PARAM_PASSWORD = "param_password"
        private const val PARAM_PHONE = "param_phone"
        private const val MESSAGE_TIME_COUNT = 0x2
        fun actionStart(activity: Activity, account: String, password: String, phone: String) {
            activity.startActivity(
                Intent(activity, HnChangeDeviceVerifyActivity::class.java)
                    .putExtras(
                        PARAM_ACCOUNT to account,
                        PARAM_PASSWORD to password,
                        PARAM_PHONE to phone
                    )
            )
        }
    }
}
