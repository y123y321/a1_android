package com.yuyin.live.ui.setting.activity

import android.content.Intent
import android.os.Bundle
import android.text.TextUtils
import android.view.animation.AnimationUtils
import com.hn.library.base.BaseActivity
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.control.HnUserControl
import com.hn.library.utils.HnToastUtils
import com.hn.library.utils.HnUiUtils
import com.yuyin.live.R
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity
import com.yuyin.live.biz.HnUserBiz
import com.hn.library.ext.no
import com.hn.library.ext.onClick
import kotlinx.android.synthetic.main.activity_hn_user_setting_pwd.*
import kotlinx.android.synthetic.main.activity_hn_user_setting_pwd_forget.mBtnSendCode

/**
 * 没有设置密码的来这里设置密码
 */
class HnUserSettingPwdSettingActivity : BaseActivity(),BaseRequestStateListener {

    private val mUserBiz by lazy { HnUserBiz(this).apply { setListener(this@HnUserSettingPwdSettingActivity) } }
    private val shakeAnim by lazy { AnimationUtils.loadAnimation(this, R.anim.common_shake) }

    override fun getContentViewId(): Int = R.layout.activity_hn_user_setting_pwd

    override fun onCreateNew(savedInstanceState: Bundle?) {
//        setMainColorTitleBar()
        setShowBack(true)
        title = "设置账号密码"
//        etPwd1.keyListener = DigitsKeyListener.getInstance(digests)
//        etPwd2.keyListener = DigitsKeyListener.getInstance(digests)
        initEvent()
    }

    private fun initEvent() {
        if (HnUserControl.getInstance().isHavePhone && HnUserControl.getInstance().phone.length > 7) {
            val sb = StringBuilder(HnUserControl.getInstance().phone)
            sb.replace(3, 7, "****")
            mTvPhone.text = "+86 $sb"
        }

//        mBtnSendCode?.onClick {
//            etPwd1?.clearAnimation()
//            etPwd2?.clearAnimation()
//
//            val pwd1 = etPwd1?.text.toString()
//            val pwd2 = etPwd2?.text.toString()
//            if (TextUtils.isEmpty(pwd1)) {
//                HnToastUtils.showBottomToast("请输入密码")
//                etPwd1?.startAnimation(shakeAnim)
//                return@onClick
//            }
//            if (TextUtils.isEmpty(pwd2)) {
//                HnToastUtils.showBottomToast("请再次输入密码")
//                etPwd2?.startAnimation(shakeAnim)
//                return@onClick
//            }
//            if (pwd1.length < 6 || pwd1.length > 20){
//                HnToastUtils.showBottomToast("请输入6-20位数字/英文密码")
//                etPwd1?.startAnimation(shakeAnim)
//                return@onClick
//            }
//            if (pwd2.length < 6 || pwd2.length > 20){
//                HnToastUtils.showBottomToast("请输入6-20位数字/英文密码")
//                etPwd2?.startAnimation(shakeAnim)
//                return@onClick
//            }
//            if (pwd1 != pwd2){
//                HnToastUtils.showBottomToast("密码不一致")
//                etPwd1?.startAnimation(shakeAnim)
//                etPwd2?.startAnimation(shakeAnim)
//                return@onClick
//            }
//            if (mBtnSendCode.isStart){
//                return@onClick
//            }
//            mBtnSendCode.setEnble(false)
//            showDoing("",null)
//            mUserBiz.sendSetPwdVerifyCode()
//        }

        mBtnSendCode?.onClick {
            if (mBtnSendCode.isStart) {
                return@onClick
            }

            mBtnSendCode.setEnble(false)
            mUserBiz.sendSetPwdVerifyCode()
        }

        tvSure?.onClick {
            etPwd1?.clearAnimation()
            etPwd2?.clearAnimation()

            val pwd1 = etPwd1?.text.toString()
            val pwd2 = etPwd2?.text.toString()
            val code = etAuthCode?.text.toString()
            if (TextUtils.isEmpty(code)){
                HnToastUtils.showBottomToast("请输入验证码")
                return@onClick
            }
            if (TextUtils.isEmpty(pwd1)) {
                HnToastUtils.showBottomToast("请输入密码")
                etPwd1?.startAnimation(shakeAnim)
                return@onClick
            }
            if (TextUtils.isEmpty(pwd2)) {
                HnToastUtils.showBottomToast("请再次输入密码")
                etPwd2?.startAnimation(shakeAnim)
                return@onClick
            }
            if (pwd1.length < 6 || pwd2.length < 6) {
                HnToastUtils.showBottomToast("密码最少输入6位")
                return@onClick
            }
            if (pwd1 != pwd2){
                HnToastUtils.showBottomToast("两次新密码不一致")
                return@onClick
            }

            showDoing("",null)
            mUserBiz.setPassword(pwd1,code)
        }
    }

    override fun getInitData() {

    }

    companion object{
        fun actionStart(activity: BaseActivity){
            if (!HnUserControl.getInstance().isHavePhone) {
                HnBindPhoneHintActivity.luncher(activity,"请先绑定手机号")
                return
            }
            activity.startActivity(
                Intent(activity, HnUserSettingPwdSettingActivity::class.java)
            )
        }
    }

    override fun requesting() {}

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (isFinishing) return
        done()
        if (mUserBiz.UserSendPwdCode == type){
            mBtnSendCode?.apply {
                setEnble(true)
                startCountDownTimer()
            }
            HnToastUtils.showToastShort(HnUiUtils.getString(R.string.send_sms_success_notice_receive))
        }else if (mUserBiz.UserSetPwd == type){
            HnUserControl.getInstance().setHavePassword("Y")
            HnToastUtils.showBottomToast("密码设置成功")
            finish()
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (isFinishing) return
        done()
        msg?.let { it.isEmpty().no { HnToastUtils.showBottomToast(it) } }
    }
}
