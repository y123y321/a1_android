package com.yuyin.live.ui.login.activity

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.text.TextUtils
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.view.View
import android.widget.CheckBox
import com.hn.library.base.BaseActivity
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.config.HnConstants
import com.hn.library.config.HnUrl
import com.hn.library.config.NetConstant
import com.hn.library.control.HnUserControl
import com.hn.library.dialog.CommDialog
import com.hn.library.ext.onClick
import com.hn.library.ext.onClicks
import com.hn.library.ext.otherwise
import com.hn.library.ext.toast
import com.hn.library.ext.yes
import com.hn.library.statusbar.HnStatusBarCompat
import com.hn.library.utils.HnPrefUtils
import com.hn.library.utils.HnRegexUtils
import com.hn.library.utils.HnToastUtils
import com.hn.library.utils.HnUiUtils
import com.reslibrarytwo.model.HnLoginModel
import com.yuyin.live.HnMainActivity
import com.yuyin.live.R
import com.yuyin.live.biz.HnLoginBiz
import com.yuyin.live.ui.web.HnWebActivity
import com.yuyin.live.ui.web.HnWebFirstActivity
import kotlinx.android.synthetic.main.activity_hn_login_by_pwd.etAccount
import kotlinx.android.synthetic.main.activity_hn_login_by_pwd.etPwd
import kotlinx.android.synthetic.main.activity_hn_login_by_pwd.et_code
import kotlinx.android.synthetic.main.activity_hn_login_by_pwd.ivEyes
import kotlinx.android.synthetic.main.activity_hn_login_by_pwd.mBtnSendCode
import kotlinx.android.synthetic.main.activity_hn_login_by_pwd.toptitle
import kotlinx.android.synthetic.main.activity_hn_login_by_pwd.tvLogin
import kotlinx.android.synthetic.main.activity_hn_login_by_pwd.tvLoginByVerify
import kotlinx.android.synthetic.main.activity_hn_login_by_pwd.validCodeLayout

/**
 * 账号密码登录
 */
class HnLoginByPwdActivity : BaseActivity(), BaseRequestStateListener {

    private val mLoginBiz by lazy { HnLoginBiz(this).apply { setLoginListener(this@HnLoginByPwdActivity) } }

    override fun getContentViewId(): Int = R.layout.activity_hn_login_by_pwd

    override fun onCreateNew(savedInstanceState: Bundle?) {
        setShowTitleBar(false)
        setSwipeBackEnable(false)
        setImmersionStatue()
//        HnStatusBarCompat.changeToLightStatusBar(this)
        setShowBack(true)
        etPwd?.apply {
//            keyListener = DigitsKeyListener.getInstance(digests)
            transformationMethod = PasswordTransformationMethod.getInstance()
        }
        ivEyes?.isSelected = false
        initListener()

        findViewById<View>(R.id.backIv).setOnClickListener { onBackPressed() }
        findViewById<View>(R.id.titleRightTv).setOnClickListener { updateUI(true) }

        mBtnSendCode.setOnClickListener {
            doSendCode()
        }
        setupCheckBox()
    }
    private fun doSendCode() {
        if (TextUtils.isEmpty(etAccount.getText().toString().trim { it <= ' ' })) {
            HnToastUtils.showCenterToast(HnUiUtils.getString(R.string.log_input_phone))
            return
        }
        if (!HnRegexUtils.isMobileExact(etAccount.getText().toString().trim { it <= ' ' })) {
            HnToastUtils.showCenterToast(HnUiUtils.getString(R.string.log_input_okphone))
            return
        }
        if (!HnUiUtils.isSurePhoneLogin(etAccount.getText().toString().trim { it <= ' ' })) {
            HnToastUtils.showToastShort(HnUiUtils.getString(R.string.phone_account_true))
            return
        }
        if (mBtnSendCode.getIsStart()) return
        mBtnSendCode.setEnble(false)
        mLoginBiz.sendSMS(etAccount.getText().toString().trim { it <= ' ' })
    }

    private var cbLoginAgree: CheckBox? = null
    private fun setupCheckBox(){
        val cbLoginAgree = findViewById<CheckBox>(R.id.cbLoginAgree)
        cbLoginAgree.isChecked = false
        this.cbLoginAgree = cbLoginAgree

        findViewById<View>(R.id.mTvLoginRule).setOnClickListener {
            HnWebFirstActivity.luncher(
                this,
                HnUiUtils.getString(R.string.user_register_rule),
                HnUrl.REGISTER_AGREEMENT,
                HnWebActivity.Rule
            )
        }
        findViewById<View>(R.id.mTvPrivateRule).setOnClickListener {
            HnWebFirstActivity.luncher(
                this,
                HnUiUtils.getString(R.string.private_rule_title),
                HnUrl.PRIVACY_AGREEMENT,
                HnWebActivity.Rule
            )
        }
    }

    private var resetPasswordMode: Boolean = false
    override fun onBackPressed() {
        if (!resetPasswordMode) {
            super.onBackPressed()
        } else {
            updateUI(false)
        }
    }

    private fun updateUI(resetPassword: Boolean) {
        resetPasswordMode = resetPassword
        if (resetPassword) {
            mSubtitle.visibility = View.GONE
            tvLoginByVerify.visibility = View.GONE
            validCodeLayout.visibility = View.VISIBLE
            findViewById<View>(R.id.titleRightTv).visibility = View.GONE
            toptitle.text = "重置密码"

//            pwdHint.text = "新密码"
            tvLogin.text = "确定修改并登录"
        } else {
            mSubtitle.visibility = View.VISIBLE
            tvLoginByVerify.visibility = View.VISIBLE
            validCodeLayout.visibility = View.GONE
            findViewById<View>(R.id.titleRightTv).visibility = View.VISIBLE
//            pwdHint.text = "密码"
            toptitle.text = "密码登录"
            tvLogin.text = "登录"
        }
    }

    private fun initListener() {
        ivEyes?.onClick(200) {
            etPwd?.apply {
                transformationMethod =
                    it.isSelected.yes { PasswordTransformationMethod.getInstance() }
                        .otherwise { HideReturnsTransformationMethod.getInstance() }
                it.isSelected = !it.isSelected
                setSelection(text.toString().length)
            }
        }
        onClicks(1000, { finish() }, tvLoginByVerify)
        tvLogin?.onClick {
            if (cbLoginAgree?.isChecked == false) {
                HnToastUtils.showToastShort(HnUiUtils.getString(R.string.log_input_cb))
                return@onClick
            }
            val account = etAccount.text.toString()
            val pwd = etPwd.text.toString()
            if (TextUtils.isEmpty(account)) {
                HnToastUtils.showBottomToast("请输入账号")
                return@onClick
            }
            if (TextUtils.isEmpty(pwd)) {
                HnToastUtils.showBottomToast("请输入密码")
                return@onClick
            }
            etAccount?.isEnabled = false
            etPwd?.isEnabled = false
            if (resetPasswordMode){
                val code = et_code.text.toString()
                if (TextUtils.isEmpty(code)) {
                    HnToastUtils.showBottomToast("请输入验证码")
                    return@onClick
                }
                et_code.setText("")
                showDoing("", null)
                mLoginBiz.loginResetPwd(account, pwd, code)
            }else {
                showDoing("", null)
                mLoginBiz.loginByAccountNew(account, pwd)
            }
        }
    }

    override fun getInitData() {

    }

    override fun requesting() {

    }

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (isFinishing) return
        done()
        if (mLoginBiz.LoginByAccount == type) {
            etAccount?.isEnabled = true
            etPwd?.isEnabled = true
            (obj as HnLoginModel?)?.d?.apply {
                if (account_list == null || account_list.isEmpty()) {
                    if (error_code == "10082") {//更换设备验证
                        if (TextUtils.isEmpty(user_phone)) {
                            "手机号不能为空".toast()
                        } else {
                            HnChangeDeviceVerifyActivity.actionStart(
                                this@HnLoginByPwdActivity,
                                etAccount.text.toString(),
                                etPwd.text.toString(),
                                user_phone
                            )
                        }
                    } else {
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
                                .newInstance(this@HnLoginByPwdActivity)
                                .setClickListen { }
                                .setContent(HnUiUtils.getString(R.string.im_login_error_again))
                                .show()
                        }
                    }
                } else {
                    HnMultiAccountActivity.start(
                        this@HnLoginByPwdActivity,
                        account_list,
                        user_account,
                        user_pwd,
                        "by_pwd"
                    )
                }
            }
        } else if (mLoginBiz.LoginSendSms == type){
            if (mBtnSendCode != null) {
                mBtnSendCode.setEnble(true)
                mBtnSendCode.startCountDownTimer()
            }
            HnToastUtils.showToastShort(HnUiUtils.getString(R.string.send_sms_success_notice_receive))
        }
    }

    private fun loginTcIm() {
        if (isFinishing) return
        HnPrefUtils.setString(
            NetConstant.User.USER_IMSIG,
            HnUserControl.getInstance().userInfo.tim.sign
        )
        etAccount?.setText("")
        etPwd?.setText("")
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
        if (mLoginBiz.LoginByAccount == type) {
            etAccount?.isEnabled = true
            etPwd?.isEnabled = true
            when (code) {
                10080 -> {//账号不存在
                    CommDialog
                        .newInstance(this)
                        .setClickTwoListener(object : CommDialog.TwoSelDialog {
                            override fun leftClick() {}
                            override fun rightClick() {
                                finish()
                            }
                        })
                        .setContent("该账号未注册，是否先注册")
                        .setRightText("去注册")
                        .show()
                }

                10081 -> {//账号密码错误
                    msg?.toast()
                }
//                10082 -> {//更换设备验证
//                    HnChangeDeviceVerifyActivity.actionStart(this,etAccount.text.toString(),etPwd.text.toString())
//                }
                else -> msg?.toast()
            }
        } else if (mLoginBiz.LoginSendSms.equals(type)){
            if (mBtnSendCode != null) {
                mBtnSendCode.setEnble(true)
            }
        } else {
            msg?.toast()
        }
    }

    companion object {
        fun actionStart(activity: Activity) {
            activity.startActivity(Intent(activity, HnLoginByPwdActivity::class.java))
        }
    }
}
