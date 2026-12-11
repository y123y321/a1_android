package com.yuyin.live.ui.login.activity

import android.app.Activity
import android.content.DialogInterface
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

import com.hn.library.base.BaseActivity
import com.hn.library.config.HnUrl
import com.hn.library.config.NetConstant
import com.hn.library.control.HnUserControl
import com.hn.library.dialog.CommDialog

import com.hn.library.dialog.HnLoadingDialog
import com.hn.library.dialog.HnTipDialog
import com.hn.library.loadstate.HnLoadingLayout
import com.hn.library.manager.HnAppManager
import com.hn.library.okgocallback.HnHashMap
import com.hn.library.okgocallback.JsonCallback
import com.hn.library.view.edit.SplitEditText
import com.lzy.okgo.OkGo
import com.reslibrarytwo.model.BaseResponseModel
import com.yuyin.live.HnMainActivity
import com.yuyin.live.R
import com.yuyin.live.ui.bindphone.activity.HnHavePhoneActivity
import com.yuyin.live.ui.bindphone.activity.HnVerifyBindPhoneActivity
import com.hn.library.ext.no
import com.hn.library.ext.onClick
import com.hn.library.ext.putExtras
import com.hn.library.ext.startCountDown
import com.hn.library.utils.*
import io.reactivex.disposables.Disposable
import kotlinx.android.synthetic.main.activity_dia_hs_verify_code.*


/**
 * 输入验证码
 */
class HnVerifyCodeDiaActivity : AppCompatActivity() {

    private val phoneNum by lazy { intent?.getStringExtra(PARAM_PHONE_NUM) ?: let { "" } }
    private val mIsFirst by lazy { intent.getBooleanExtra("isFirst", true) }
    private val changeFlg by lazy { intent?.getStringExtra("changeFlg") }
    private val isLogin by lazy { intent.getBooleanExtra("isLogin", false) }
    private val isFromMainAct by lazy { intent.getBooleanExtra("isFromMainAct", false) }
    protected lateinit var mLoadingDialog: HnLoadingDialog

    private var time: Long = 0
    private var disposable: Disposable? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dia_hs_verify_code)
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
        ivBack?.onClick {
            finish()
        }

        splitEditText?.setOnTextInputListener(object : SplitEditText.OnSimpleTextInputListener() {
            override fun onTextInputCompleted(text: String) {
                mLoading.setLoadViewState(HnLoadingLayout.Loading, mLoading)
                if (mIsFirst) {
                    bindPhone(phoneNum, text)
                } else {
                    changePhone(phoneNum, text)
                }
            }
        })
        tvTimeCount?.onClick {
            if (time <= 0) {
                //showDoing(HnUiUtils.getString(R.string.loading), null)
                sendSMS(phoneNum)
            }
        }
    }

    /**
     * 显示执行进度状态
     */
    fun showDoing(TAG: String, listener: DialogInterface.OnCancelListener?) {
        if (isFinishing) {
            return
        }
        if (!::mLoadingDialog.isInitialized) {
            mLoadingDialog = HnUtils.progressLoading(this, TAG, listener)
        } else {
            if (mLoadingDialog.isShowing) {
                mLoadingDialog.cancel()
            }
            mLoadingDialog.setTag(TAG)
            mLoadingDialog.setOnCancelListener(listener)
        }
        mLoadingDialog.setCancelable(true)
        mLoadingDialog.show()
    }


    /**
     * @param phone 手机号
     */
    private fun sendSMS(phone: String) {
        mLoading.status = HnLoadingLayout.Loading
        val mParam = HnHashMap()
        mParam["phone"] = phone //用户名
        OkGo.post<BaseResponseModel>(NetConstant.setHttpUrl(HnUrl.ACCOUNT_VERIFYCODE_BINDPHONE))
            .params(mParam)
            .isMultipart(true)
            .execute(object : JsonCallback<BaseResponseModel?>() {
                override fun onRequestSuccess(model: BaseResponseModel?, response: String) {
                    if (isFinishing) return
                    mLoading.status = HnLoadingLayout.Success
                    HnToastUtils.showCenterToast(HnUiUtils.getString(R.string.send_sms_success_notice_receive))
                    initParam()
                }

                override fun onRequestFailure(errCode: Int, msg: String) {
                    if (isFinishing) return
                    mLoading.status = HnLoadingLayout.Success
                    HnToastUtils.showCenterToast(msg)
                }
            })
    }

    /**
     * 更换手机号
     */
    private fun changePhone(phone: String, code: String) {
        val mParam = HnHashMap()
        mParam["phone"] = phone //用户名
        mParam["code"] = code //用户名
        mParam["check_flg"] = changeFlg //用户名
        OkGo.post<BaseResponseModel>(NetConstant.setHttpUrl(HnUrl.USER_BIND_CHANGEPHONE))
            .params(mParam)
            .isMultipart(true)
            .execute(object : JsonCallback<BaseResponseModel?>() {
                override fun onRequestSuccess(model: BaseResponseModel?, response: String?) {
                    if (isFinishing) return
                    mLoading.setLoadViewState(HnLoadingLayout.Success, mLoading)
                    HnUserControl.getInstance().isTouristUser = false
                    HnUserControl.getInstance().userInfo.user_phone = phone
                    val mTipDialog = HnTipDialog.Builder(this@HnVerifyCodeDiaActivity)
                        .setIconType(HnTipDialog.Builder.ICON_TYPE_SUCCESS)
                        .setTipWord(HnUiUtils.getString(R.string.bind_phone_success))
                        .create()
                    showAndDismissTipDialog(mTipDialog, BaseActivity.OnTipDismissListener {
                        if (isFinishing) return@OnTipDismissListener
                        HnAppManager.getInstance()
                            .finishActivity(HnVerifyBindPhoneActivity::class.java)
                        openActivity(HnHavePhoneActivity::class.java)

                        HnAppManager.getInstance().finishActivity()
                    })
                }

                override fun onRequestFailure(errCode: Int, msg: String?) {
                    if (isFinishing) return
                    mLoading.setLoadViewState(HnLoadingLayout.Success, mLoading)
                    splitEditText?.setText("")
                    CommDialog
                        .newInstance(this@HnVerifyCodeDiaActivity)
                        .setClickListen { }
                        .setContent(msg)
                        .show()
                }
            })
    }

    //    fun openActivity(pClass: Class<*>?) {
//        val itent = Intent()
//        itent.setClass(this, pClass)
//        startActivity(itent)
//    }
     fun openActivity(pClass: Class<*>?) {
        val itent = Intent()
        itent.setClass(this, pClass!!)
        startActivity(itent)
    }

    @Synchronized
    protected fun showAndDismissTipDialog(
        mTipDialog: HnTipDialog?,
        tipDismissListener: BaseActivity.OnTipDismissListener?
    ) {
        mTipDialog?.show()
        if (ivBack != null) ivBack.postDelayed(Runnable {
            if (!isFinishing && mTipDialog != null && ivBack != null) {
                mTipDialog.dismiss()
                tipDismissListener?.onTipDisMiss()
            }
        }, 1500)
    }

    override fun onPause() {
        super.onPause()
        if (isFinishing) {
            disposable?.dispose()
            HnUtils.hideSoftInputFrom(splitEditText, this@HnVerifyCodeDiaActivity)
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
        val mParam = HnHashMap()
        mParam["phone"] = phone //用户名
        mParam["code"] = code //用户名

        OkGo.post<BaseResponseModel>(NetConstant.setHttpUrl(HnUrl.USER_BIND_PHONE))
            .params(mParam)
            .isMultipart(true)
            .execute(object : JsonCallback<BaseResponseModel?>() {
                override fun onRequestSuccess(model: BaseResponseModel?, response: String?) {
                    if (isFinishing) return
                    mLoading.setLoadViewState(HnLoadingLayout.Success, mLoading)
                    HnUserControl.getInstance().isTouristUser = false
                    HnUserControl.getInstance().userInfo.user_phone = phone
                    val mTipDialog = HnTipDialog.Builder(this@HnVerifyCodeDiaActivity)
                        .setIconType(HnTipDialog.Builder.ICON_TYPE_SUCCESS)
                        .setTipWord(HnUiUtils.getString(R.string.bind_phone_success))
                        .create()
                    showAndDismissTipDialog(mTipDialog, BaseActivity.OnTipDismissListener {
                        if (isFinishing) return@OnTipDismissListener
                        val intent = intent
                        setResult(RESULT_OK, intent)
                        finish()
                        /*          if (isFromMainAct) {
                                      val intent = intent
                                      setResult(RESULT_OK,intent)
                                      finish()
                                      return@OnTipDismissListener
                                  }
                                  if (isLogin) {
                                      startMainActivity()
                                  } else {
                                      openActivity(HsHavePhoneActivity::class.java)
                                      HnAppManager.getInstance().finishActivity()
                                  }*/
                    })
                }

                override fun onRequestFailure(errCode: Int, msg: String?) {
                    if (isFinishing) return
                    mLoading.setLoadViewState(HnLoadingLayout.Success, mLoading)
                    splitEditText?.setText("")
                    CommDialog
                        .newInstance(this@HnVerifyCodeDiaActivity)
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

        const val REQUEST_CODE_LAST_PHONE = 1000

        const val PARAM_PHONE_NUM = "param_phone_num"

        fun actionStart(
            activity: Activity,
            phone_num: String,
            isFirst: Boolean,
            changeFlg: String?,
            isLogin: Boolean,
            isFromMainAct: Boolean
        ) {

            var str = ""
            if (!changeFlg.isNullOrEmpty()) {
                str = changeFlg
            }

            activity.startActivity(
                Intent(activity, HnVerifyCodeDiaActivity::class.java)
                    .putExtras(
                        PARAM_PHONE_NUM to phone_num,
                        "isFirst" to isFirst,
                        "changeFlg" to str,
                        "isLogin" to isLogin,
                        "isFromMainAct" to isFromMainAct
                    )
            )
        }

        //手机号码做掩码
        fun strMobileMask(mobile: String) = with(StringBuilder()) {
            append(mobile.substring(0, 3)).append("****").append(mobile.substring(7)).toString()
        }
    }
}
