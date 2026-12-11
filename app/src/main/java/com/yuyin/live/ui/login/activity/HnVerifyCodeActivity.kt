package com.yuyin.live.ui.login.activity

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.text.TextUtils

import com.hn.library.base.BaseActivity
import com.hn.library.base.BaseActivity.OnTipDismissListener
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.config.HnUrl
import com.hn.library.config.NetConstant
import com.hn.library.control.HnUserControl
import com.hn.library.dialog.CommDialog
import com.hn.library.dialog.HnTipDialog
import com.hn.library.manager.HnAppManager
import com.hn.library.okgocallback.HnHashMap
import com.hn.library.okgocallback.JsonCallback
import com.hn.library.utils.*
import com.hn.library.view.edit.SplitEditText
import com.lzy.okgo.OkGo
import com.reslibrarytwo.model.BaseResponseModel
import com.yuyin.live.HnMainActivity
import com.yuyin.live.R
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneActivity
import com.yuyin.live.biz.HnLoginBiz
import com.hn.library.ext.*
import com.yuyin.live.ui.bindphone.activity.HnHavePhoneActivity
import com.yuyin.live.ui.bindphone.activity.HnVerifyBindPhoneActivity
import io.reactivex.disposables.Disposable
import kotlinx.android.synthetic.main.activity_hn_verify_code.*

/**
 * 输入验证码
 */
class HnVerifyCodeActivity : BaseActivity(), BaseRequestStateListener {


    private val phoneNum by lazy { intent?.getStringExtra(PARAM_PHONE_NUM) ?: let { "" } }
    private val mChangeFlg by lazy { intent?.getStringExtra(PARAM_PHONE_ChangeFlg) ?: let { "" } }

    private val isThirdPartyRegi by lazy {
        intent?.getBooleanExtra("isThirdPartyRegi", false) ?: let { false }
    }
    private val open_id by lazy { intent?.getStringExtra("open_id") ?: let { "" } }

    private val auth_access_token by lazy {
        intent?.getStringExtra("auth_access_token") ?: let { "" }
    }
    private val category by lazy { intent?.getStringExtra("category") ?: let { "" } }

    private var time: Long = 0
    private var disposable: Disposable? = null

    private val mHsLoginBiz by lazy(LazyThreadSafetyMode.NONE) {
        val hsLoginBiz = HnLoginBiz(this)
        hsLoginBiz.setLoginListener(this)
        hsLoginBiz
    }


    private fun initParam() {
        //手机号变更，清空记录，直接发送验证码
//        val save_time = HnPrefUtils.getLong(HnConstants.Setting.TIME_COUNT_STAMP, 0)
//        val now = System.currentTimeMillis() / 1000
//        val diff = 60 - (now - save_time)
//        time = if (diff <= 0) 60 else diff
        time = 60
        countDown()
    }

    private fun initListener() {

        splitEditText?.setOnTextInputListener(object : SplitEditText.OnSimpleTextInputListener() {
            override fun onTextInputCompleted(text: String) {
                showDoing("", null)
                if (isThirdPartyRegi) {
                    mHsLoginBiz.thirdPartyLogin(
                        open_id,
                        auth_access_token,
                        category,
                        phoneNum,
                        text
                    )
                } else {

                    bindPhone(phoneNum, text)
                }
            }
        })
        tvTimeCount?.onClick {
            if (time <= 0) {
                showDoing("", null)
                if (isThirdPartyRegi) {
                    thirdPartyRegisterSendSMS(phoneNum)
                } else {
                    sendSMS(phoneNum)
                }
            }
        }
    }

    private fun thirdPartyRegisterSendSMS(phone: String) {
        val param = HnHashMap()
        param["phone"] = phone
        OkGo.post<BaseResponseModel>(NetConstant.setHttpUrl(HnUrl.THIRD_PARTY_VERIFY_CODE_REGISTER))
            .params(param)
            .isMultipart(true)
            .execute(object : JsonCallback<BaseResponseModel?>() {
                override fun onRequestSuccess(model: BaseResponseModel?, response: String) {
                    if (isFinishing) return
                    done()
                    HnToastUtils.showCenterToast(HnUiUtils.getString(R.string.send_sms_success_notice_receive))
                    initParam()
                }

                override fun onRequestFailure(code: Int, msg: String) {
                    if (isFinishing) return
                    done()
                    HnToastUtils.showCenterToast(msg)
                }
            })
    }


    /**
     * @param phone 手机号
     */
    private fun sendSMS(phone: String) {
        val mParam = HnHashMap()
        mParam["phone"] = phone //用户名
        OkGo.post<BaseResponseModel>(NetConstant.setHttpUrl(HnUrl.ACCOUNT_VERIFYCODE_BINDPHONE))
            .params(mParam)
            .isMultipart(true)
            .execute(object : JsonCallback<BaseResponseModel?>() {
                override fun onRequestSuccess(model: BaseResponseModel?, response: String) {
                    if (isFinishing) return
                    done()
                    HnToastUtils.showCenterToast(HnUiUtils.getString(R.string.send_sms_success_notice_receive))
                    initParam()
                }

                override fun onRequestFailure(errCode: Int, msg: String) {
                    if (isFinishing) return
                    done()
                    HnToastUtils.showCenterToast(msg)
                }
            })
    }

    override fun getContentViewId() = R.layout.activity_hn_verify_code

    override fun onCreateNew(savedInstanceState: Bundle?) {
        setShowTitleBar(true)
        setSwipeBackEnable(false)
        setShowBack(true)

        initParam()
        initListener()

        phoneNum.isEmpty().no {
//            tvVerifyHint.text = "短信验证码已发送到 ${phoneNum.let { StringBuilder(it).apply { insert(3, " ").insert(8, " ") } }}"
            tvVerifyHint.text = "短信验证码已发送到 ${strMobileMask(phoneNum)}"
        }

        splitEditText?.let {
            it.requestFocus()
            HnSystemUtils.showKeyBoard(it)
        }
    }

    override fun getInitData() {

    }

    override fun onPause() {
        super.onPause()
        if (isFinishing) {
            disposable?.dispose()
            HnUtils.hideSoftInputFrom(splitEditText, this@HnVerifyCodeActivity)
        }
    }

    private fun startMainActivity() {
        HnAppManager.getInstance().finishActivity(HnLoginActivity::class.java)
        openActivity(HnMainActivity::class.java)
        HnSystemUtils.hideInput(this)
        finish()
    }

    /**
     * 绑定手机号
     */
    private fun bindPhone(phone: String, code: String) {
        if (HnUserControl.getInstance().isHavePhone) {
            changePhone(phone, code)
            return
        }
        val mParam = HnHashMap()
        mParam["phone"] = phone //用户名
        mParam["code"] = code //用户名

        OkGo.post<BaseResponseModel>(NetConstant.setHttpUrl(HnUrl.USER_BIND_PHONE))
            .params(mParam)
            .isMultipart(true)
            .execute(object : JsonCallback<BaseResponseModel?>() {
                override fun onRequestSuccess(model: BaseResponseModel?, response: String?) {
                    if (isFinishing) return
                    done()
                    HnUserControl.getInstance().isTouristUser = false
                    HnUserControl.getInstance().userInfo.user_phone = phone
                    setTipDialog(
                        HnUiUtils.getString(R.string.bind_phone_success),
                        HnTipDialog.Builder.ICON_TYPE_SUCCESS,
                        OnTipDismissListener {
                            if (isFinishing) return@OnTipDismissListener
                            startMainActivity()

//                            HnAppManager.getInstance().finishActivity(HsBindPhoneActivity::class.java)
//                            HsFirstEditMessageActivity.luncher(this@HsVerifyCodeActivity, true)
//                            finish()
                        })
                }

                override fun onRequestFailure(errCode: Int, msg: String?) {
                    if (isFinishing) return
                    done()
                    splitEditText?.setText("")
                    CommDialog
                        .newInstance(this@HnVerifyCodeActivity)
                        .setClickListen { }
                        .setContent(msg)
                        .show()
                }
            })

    }

    private fun countDown() {
        disposable?.dispose()
        disposable = startCountDown(time, {
            HnLogUtils.e("", "startCountDown：$it")
            tvTimeCount.text = "${time - it}s"
        }, {
            HnLogUtils.e("", "startCountDown：finish:$time")
            time = 0
            tvTimeCount.text = "获取验证码"
            disposable?.dispose()
        })
    }

    companion object {

        private const val PARAM_PHONE_NUM = "param_phone_num"
        private const val PARAM_PHONE_ChangeFlg = "param_phone_changeFlg"

        fun actionStart(activity: Activity, phone_num: String, changeFlg: String) {
            activity.startActivity(
                Intent(activity, HnVerifyCodeActivity::class.java).putExtras(
                    PARAM_PHONE_NUM to phone_num, PARAM_PHONE_ChangeFlg to changeFlg
                )
            )
        }

        fun actionStart(
            activity: Activity,
            phone_num: String,
            isThirdPartyRegi: Boolean,
            open_id: String,
            auth_access_token: String,
            category: String
        ) {
            activity.startActivity(
                Intent(activity, HnVerifyCodeActivity::class.java)
                    .putExtras(PARAM_PHONE_NUM to phone_num)
                    .putExtras("isThirdPartyRegi" to isThirdPartyRegi)
                    .putExtras("open_id" to open_id)
                    .putExtras("auth_access_token" to auth_access_token)
                    .putExtras("category" to category)
            )
        }


        //手机号码掩码
        fun strMobileMask(mobile: String) = with(StringBuilder()) {
            append(mobile.substring(0, 3)).append("****").append(mobile.substring(7)).toString()
        }
    }

    override fun requesting() {

    }

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (isFinishing) return
        done()
        if (mHsLoginBiz.LoginThirdParty == type) {
            if (HnUserControl.getInstance().userInfo != null && HnUserControl.getInstance().userInfo.tim
                != null && !TextUtils.isEmpty(HnUserControl.getInstance().userInfo.tim.sign)
            ) {
                loginTcIm()
            } else {
                CommDialog.newInstance(this).setClickListen(object : CommDialog.OneSelDialog {
                    override fun sureClick() {}
                }).setContent(HnUiUtils.getString(R.string.im_login_error_again)).show()
            }
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (isFinishing) return
        done()
        if (mHsLoginBiz.LoginThirdParty == type) {
            HnToastUtils.showCenterToast(msg)
        }
    }

    /**
     * 登录腾讯云通信
     */
    private fun loginTcIm() {
        if (isFinishing) return
        HnPrefUtils.setString(
            NetConstant.User.USER_IMSIG,
            HnUserControl.getInstance().userInfo.tim.sign
        )
//        mEtPhone.setText("")
        if (0 == HnUserControl.getInstance().userSex) {
            HnFirstEditMessageActivity.luncher(this, true)
        } else {
            HnLocalPhoneUtil.getInstance().removeLocalPhoneListener()
            openActivity(HnMainActivity::class.java)
            finishLoginActivity()
            HnAppManager.getInstance().finishActivity(HnBindPhoneActivity::class.java)
            finish()
        }
    }

    /**
     * 更换手机号
     */
    private fun changePhone(phone: String, code: String) {
        val mParam = HnHashMap()
        mParam["phone"] = phone //用户名
        mParam["code"] = code //用户名
        mParam["check_flg"] = mChangeFlg //用户名
        OkGo.post<BaseResponseModel>(NetConstant.setHttpUrl(HnUrl.USER_BIND_CHANGEPHONE))
            .params(mParam)
            .isMultipart(true)
            .execute(object : JsonCallback<BaseResponseModel?>() {
                override fun onRequestSuccess(model: BaseResponseModel?, response: String) {
                    if (isFinishing) return
                    HnUserControl.getInstance().isTouristUser = false
                    HnUserControl.getInstance().userInfo.user_phone = phone
                    setTipDialog(HnUiUtils.getString(R.string.bind_phone_success),
                        HnTipDialog.Builder.ICON_TYPE_SUCCESS,
                        OnTipDismissListener {
                            if (isFinishing) return@OnTipDismissListener
                            HnAppManager.getInstance()
                                .finishActivity(HnVerifyBindPhoneActivity::class.java)
                            HnAppManager.getInstance()
                                .finishActivity(HnBindPhoneActivity::class.java)
                            openActivity(HnHavePhoneActivity::class.java)
                           finish()
                        })
                }

                override fun onRequestFailure(errCode: Int, msg: String) {
                    if (isFinishing) return
                    HnToastUtils.showCenterToast(msg)
                }
            })
    }
}
