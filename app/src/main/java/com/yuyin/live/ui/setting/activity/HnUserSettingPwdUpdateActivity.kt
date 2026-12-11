package com.yuyin.live.ui.setting.activity

import android.content.Intent
import android.os.Bundle
import android.text.TextUtils
import android.view.View
import com.hn.library.base.BaseActivity
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.control.HnUserControl
import com.hn.library.ext.no
import com.hn.library.ext.onClick
import com.hn.library.utils.HnToastUtils
import com.yuyin.live.R
import com.yuyin.live.biz.HnUserBiz
import kotlinx.android.synthetic.main.activity_hn_user_setting_pwd_update.etPwd1
import kotlinx.android.synthetic.main.activity_hn_user_setting_pwd_update.etPwd2
import kotlinx.android.synthetic.main.activity_hn_user_setting_pwd_update.etPwd3
import kotlinx.android.synthetic.main.activity_hn_user_setting_pwd_update.mTvPhone
import kotlinx.android.synthetic.main.activity_hn_user_setting_pwd_update.tvSure

/**
 * 修改密码
 */
class HnUserSettingPwdUpdateActivity : BaseActivity(), BaseRequestStateListener {

    private val mUserBiz by lazy { HnUserBiz(this).apply { setListener(this@HnUserSettingPwdUpdateActivity) } }

    override fun getContentViewId(): Int = R.layout.activity_hn_user_setting_pwd_update

    override fun onCreateNew(savedInstanceState: Bundle?) {
//        setMainColorTitleBar()
        setShowBack(true)
        title = "设置账号密码"
        mSubtitle.visibility = View.VISIBLE
        mSubtitle.text = "忘记密码?"
        mSubtitle.setOnClickListener {
            HnUserSettingPwdForgetActivity.actionStart(this)
        }
//        etPwd1.keyListener = DigitsKeyListener.getInstance(digests)
//        etPwd2.keyListener = DigitsKeyListener.getInstance(digests)
//        etPwd3.keyListener = DigitsKeyListener.getInstance(digests)

        initEvent()
    }

    private fun initEvent() {
        if (HnUserControl.getInstance().isHavePhone && HnUserControl.getInstance().phone.length > 7) {
            val sb = StringBuilder(HnUserControl.getInstance().phone)
            sb.replace(3, 7, "****")
            mTvPhone.text = "+86 $sb"
        }

        tvSure?.onClick {
            val pwd1 = etPwd1?.text.toString()
            val pwd2 = etPwd2?.text.toString()
            val pwd3 = etPwd3?.text.toString()
            if (TextUtils.isEmpty(pwd1)) {
                HnToastUtils.showBottomToast("请输入原密码")
                return@onClick
            }
            if (pwd1.length < 6 || pwd2.length < 6 || pwd3.length < 6) {
                HnToastUtils.showBottomToast("密码最少输入6位")
                return@onClick
            }
            if (TextUtils.isEmpty(pwd2)) {
                HnToastUtils.showBottomToast("请输入新密码")
                return@onClick
            }
            if (TextUtils.isEmpty(pwd3)) {
                HnToastUtils.showBottomToast("请再次输入新密码")
                return@onClick
            }
            if (pwd2 != pwd3) {
                HnToastUtils.showBottomToast("两次新密码不一致")
                return@onClick
            }
            showDoing("", null)
            mUserBiz.updatePassword(pwd1, pwd2)
        }
    }

    override fun getInitData() {

    }

    companion object {
        fun actionStart(activity: BaseActivity) {
            activity.startActivity(
                Intent(activity, HnUserSettingPwdUpdateActivity::class.java)
            )
        }
    }

    override fun requesting() {}

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (isFinishing) return
        done()
        if (mUserBiz.UserUpdatePwd == type) {
            HnToastUtils.showBottomToast("密码修改成功")
            finish()
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (isFinishing) return
        done()
        msg?.let { it.isEmpty().no { HnToastUtils.showBottomToast(it) } }
    }
}
