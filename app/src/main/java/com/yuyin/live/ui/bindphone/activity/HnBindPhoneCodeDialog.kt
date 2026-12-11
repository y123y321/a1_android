package com.yuyin.live.ui.bindphone.activity

import android.os.Bundle
import android.view.View
import android.widget.TextView
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.config.HnUrl
import com.hn.library.config.NetConstant
import com.hn.library.control.HnUserControl
import com.hn.library.okgocallback.HnHashMap
import com.hn.library.okgocallback.JsonCallback
import com.hn.library.utils.HnSystemUtils
import com.hn.library.utils.HnToastUtils
import com.hn.library.utils.HnUiUtils
import com.hn.library.view.edit.SplitEditText
import com.lzy.okgo.OkGo
import com.reslibrarytwo.event.EventBusBean
import com.reslibrarytwo.model.BaseResponseModel
import com.yuyin.live.R
import com.yuyin.live.biz.HnLoginBiz
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.hn.library.ext.onClick
import com.hn.library.ext.startCountDown
import com.hn.library.ext.toast
import io.reactivex.disposables.Disposable
import org.greenrobot.eventbus.EventBus

/**
 * @Author: weijun
 * @Date: 2022/1/18 18:31
 * @Description:
 */
class HnBindPhoneCodeDialog : BaseDialogFragment, BaseRequestStateListener {

    constructor()
    constructor(dialogBuilder: DialogBuilder) : super(dialogBuilder)

    private val phone by lazy(LazyThreadSafetyMode.NONE) {
        arguments?.getString(PHOE) ?: "***********"
    }

    private lateinit var splitEditText: SplitEditText
    private lateinit var tvTimeCount: TextView

    private var time = 60
    override fun initView(rootView: View?) {
        rootView?.apply {
            if (phone.isEmpty() || phone.length < 11) {
                findViewById<TextView>(R.id.tvVerifyHint).text = "短信已发送到 $phone"
            } else {
                findViewById<TextView>(R.id.tvVerifyHint).text = "短信已发送到 ${phone.let { StringBuilder(it).apply { insert(3, " ").insert(8, " ") } }}"
            }
            splitEditText = findViewById(R.id.splitEditText)
            splitEditText.setOnTextInputListener(object : SplitEditText.OnSimpleTextInputListener() {
                override fun onTextInputCompleted(text: String) {
                    doLogin(text)
                }
            })
            tvTimeCount = findViewById(R.id.tvTimeCount)
            tvTimeCount.onClick {
                if (time <= 0) {
                    if (!HnUiUtils.isSurePhoneLogin(
                            phone.trim { it <= ' ' })
                    ) {
                        HnToastUtils.showToastShort(HnUiUtils.getString(R.string.phone_account_true))
                        return@onClick
                    }
                    showDoing(HnUiUtils.getString(R.string.loading), null)

                    mHnLoginBiz.sendSMS(phone)
                }
            }
            countDown()
        }
    }

    private fun doLogin(text: String) {
        if (phone.isEmpty()) {
            HnToastUtils.showCenterToast("手机号异常")
            return
        }
        if (text.isEmpty()) {
            HnToastUtils.showCenterToast("验证码异常")
            return
        }
        if (!HnUiUtils.isSurePhoneLogin(phone.trim { it <= ' ' })) {
            HnToastUtils.showToastShort(HnUiUtils.getString(R.string.phone_account_true))
            return
        }
        if (mActivity == null || mActivity.isFinishing) return
        showDoing("", null)
        bindPhone(phone, text)
    }

    private val mHnLoginBiz by lazy { HnLoginBiz().apply { setLoginListener(this@HnBindPhoneCodeDialog) } }

    companion object {
        private const val PHOE = "PHOE"
        fun getinstance(phone: String?): HnBindPhoneCodeDialog = HnBindPhoneCodeDialog(
                DialogBuilder()
                        .setHeight(268)
                        .setShowBottomEnable(true)
                        .setResId(R.layout.activitu_bind_phone_code)
        ).apply { arguments = Bundle().apply { putString(PHOE, phone) } }
    }

    override fun requesting() {}

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (mActivity == null || mActivity.isFinishing) {
            return
        }
        done()
        if (mHnLoginBiz.LoginSendSms == type) {
            HnToastUtils.showToastShort(HnUiUtils.getString(R.string.send_sms_success_notice_receive))
            countDown()
            splitEditText.let {
                it.requestFocus()
                HnSystemUtils.showKeyBoard(it)
            }
        }

    }

    private var disposable: Disposable? = null
    override fun onDestroy() {
        super.onDestroy()
        disposable?.dispose()
    }

    private fun countDown() {
        time = 60
        disposable?.dispose()
        disposable = startCountDown(1, time.toLong(), {
            tvTimeCount.text = "${time - it}s"
        }, {
            time = 0
            tvTimeCount.text = "重新获取"
            disposable?.dispose()
        })
    }

    private fun bindPhone(phone: String, code: String) {
        val mParam = HnHashMap()
        mParam["phone"] = phone //用户名
        mParam["code"] = code //用户名
        OkGo.post<BaseResponseModel>(NetConstant.setHttpUrl(HnUrl.USER_BIND_PHONE))
                .params(mParam)
                .isMultipart(true)
                .execute(object : JsonCallback<BaseResponseModel?>() {
                    override fun onRequestSuccess(model: BaseResponseModel?, response: String?) {
                        if (mActivity.isFinishing) return
                        HnUserControl.getInstance().isTouristUser = false
                        HnUserControl.getInstance().userInfo.user_phone = phone
                        HnUiUtils.getString(R.string.bind_phone_success).toast()
                        EventBus.getDefault().post(EventBusBean(998, "998", null))
                        dismissAllowingStateLoss()
                    }

                    override fun onRequestFailure(errCode: Int, msg: String?) {
                        if (mActivity.isFinishing) return
                        dismissAllowingStateLoss()
                        msg?.toast()
                    }
                })
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (mActivity == null || mActivity.isFinishing) {
            return
        }
        done()
        msg?.toast()
    }
}