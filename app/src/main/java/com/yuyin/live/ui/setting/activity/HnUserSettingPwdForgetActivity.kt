package com.yuyin.live.ui.setting.activity

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.text.TextUtils
import com.hn.library.base.BaseActivity
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.control.HnUserControl
import com.hn.library.ext.no
import com.hn.library.ext.onClick
import com.hn.library.manager.HnAppManager
import com.hn.library.utils.HnToastUtils
import com.hn.library.utils.HnUiUtils
import com.yuyin.live.R
import com.yuyin.live.biz.HnUserBiz
import kotlinx.android.synthetic.main.activity_hn_user_setting_pwd_forget.etAuthCode
import kotlinx.android.synthetic.main.activity_hn_user_setting_pwd_forget.etPwd2
import kotlinx.android.synthetic.main.activity_hn_user_setting_pwd_forget.mBtnSendCode
import kotlinx.android.synthetic.main.activity_hn_user_setting_pwd_forget.mTvPhone
import kotlinx.android.synthetic.main.activity_hn_user_setting_pwd_forget.tvSure

/**
 * 找回忘记密码
 */
class HnUserSettingPwdForgetActivity : BaseActivity(), BaseRequestStateListener {

    private val mUserBiz by lazy { HnUserBiz(this).apply { setListener(this@HnUserSettingPwdForgetActivity) } }

    override fun getContentViewId(): Int = R.layout.activity_hn_user_setting_pwd_forget

    override fun onCreateNew(savedInstanceState: Bundle?) {
//        setMainColorTitleBar()
        setShowBack(true)
        title = "找回密码"
//        etNewPwd1?.keyListener = DigitsKeyListener.getInstance(digests)
//        etNewPwd2?.keyListener = DigitsKeyListener.getInstance(digests)


        initEvent()
    }

    private fun initEvent() {
        if (HnUserControl.getInstance().isHavePhone && HnUserControl.getInstance().phone.length > 7) {
            val sb = StringBuilder(HnUserControl.getInstance().phone)
            sb.replace(3, 7, "****")
            mTvPhone.text = "+86 $sb"
        }

        tvSure?.onClick {
            val code = etAuthCode.text.toString()
//            val pwd1 = etNewPwd1.text.toString()
            val pwd2 = etPwd2.text.toString()
            if (TextUtils.isEmpty(code)) {
                HnToastUtils.showBottomToast("请输入验证码")
                return@onClick
            }
//            if (TextUtils.isEmpty(pwd1)) {
//                HnToastUtils.showBottomToast("请输入新密码")
//                return@onClick
//            }
            if (TextUtils.isEmpty(pwd2)) {
//                HnToastUtils.showBottomToast("请再次输入新密码")
                HnToastUtils.showBottomToast("请输入新密码")
                return@onClick
            }
//            if (pwd1.length < 6 || pwd2.length < 6) {
            if (pwd2.length < 6) {
                HnToastUtils.showBottomToast("密码最少输入6位")
                return@onClick
            }
//            if (pwd1 != pwd2){
//                HnToastUtils.showBottomToast("两次新密码不一致")
//                return@onClick
//            }
            showDoing("", null)
            mUserBiz.resetPassword(code, pwd2)
        }
        mBtnSendCode?.onClick {
            if (mBtnSendCode.isStart) {
                return@onClick
            }

            mBtnSendCode.setEnble(false)
            mUserBiz.sendSetPwdVerifyCode()
        }
    }

    override fun getInitData() {

    }

    companion object {
        fun actionStart(activity: Activity) {
            activity.startActivity(
                Intent(activity, HnUserSettingPwdForgetActivity::class.java)
            )
        }
    }

    override fun requesting() {

    }

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (isFinishing) return
        done()
        if (mUserBiz.UserSendPwdCode == type) {
            mBtnSendCode?.apply {
                setEnble(true)
                startCountDownTimer()
            }
            HnToastUtils.showToastShort(HnUiUtils.getString(R.string.send_sms_success_notice_receive))
        } else if (mUserBiz.UserResetPwd == type) {
            HnToastUtils.showBottomToast("密码重置成功")
            HnAppManager.getInstance().finishActivity(HnUserSettingPwdUpdateActivity::class.java)
            finish()
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (isFinishing) return
        done()
        msg?.let { it.isEmpty().no { HnToastUtils.showBottomToast(it) } }
    }
}
