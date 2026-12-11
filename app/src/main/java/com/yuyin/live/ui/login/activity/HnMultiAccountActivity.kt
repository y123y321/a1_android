package com.yuyin.live.ui.login.activity

import android.app.Activity
import android.os.Bundle
import android.text.TextUtils
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.hn.library.base.BaseActivity
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.config.HnConstants
import com.hn.library.config.NetConstant
import com.hn.library.control.HnAppConfigUtil
import com.hn.library.control.HnUserControl
import com.hn.library.dialog.CommDialog
import com.hn.library.dialog.CommDialog.OneSelDialog
import com.hn.library.recycler.HnLinearLayoutManager
import com.hn.library.utils.HnPrefUtils
import com.hn.library.utils.HnUiUtils
import com.reslibrarytwo.model.HnLoginModel
import com.yuyin.live.HnMainActivity
import com.yuyin.live.R
import com.yuyin.live.ui.account.adapter.HnMultiAccountAdapter
import com.yuyin.live.biz.HnLoginBiz
import com.hn.library.ext.*
import com.hn.library.utils.HnServiceErrorUtil
import com.yuyin.live.ui.web.HnWebActivity
import com.yuyin.live.ui.web.HnWebServiceActivity

/**
 * @Author: weijun
 * @Date: 2022/1/10 17:27
 * @Description:
 */
class HnMultiAccountActivity : BaseActivity(), BaseRequestStateListener {

    private val ivBack: ImageView? by viewId<ImageView>(this, R.id.ivBack)
    private val tvLogin: TextView? by viewId<TextView>(this, R.id.tvLogin)
    private val rvAccountList: RecyclerView? by viewId<RecyclerView>(this, R.id.rvAccountList)

    private val mAccountList by intent(PARAM_ACCOUNT_LIST) { arrayListOf<HnLoginModel.DBean.AccountListBean>() }
    private val mUserAccount by intent(PARAM_USER_ACCOUNT) { "" }
    private val mUserPwd by intent(PARAM_USER_PWD) { "" }
    private val mLoginType by intent(PARAM_TYPE) { "" }

    private val mBiz by lazy(LazyThreadSafetyMode.NONE) {
        HnLoginBiz(this).apply {
            setLoginListener(
                this@HnMultiAccountActivity
            )
        }
    }

    private val mAdapter by lazy(LazyThreadSafetyMode.NONE) {
        HnMultiAccountAdapter().apply {
            setOnItemClickListener { adapter, view, position ->
                takeIf { position < 0 || position >= data.size }?.run { return@setOnItemClickListener }
                selectPos = position
                notifyDataSetChanged()
            }
        }
    }

    override fun getContentViewId(): Int = R.layout.activity_multi_account

    override fun onCreateNew(savedInstanceState: Bundle?) {
        setShowTitleBar(true)
        setSwipeBackEnable(false)
        setShowBack(true)

        initRv()
        tvLogin?.onClick {
            with(mAdapter) {
                if (selectPos >= 0 && selectPos < data.size) {
                    showDoing("", null)
                    when (mLoginType) {
                        "by_pwd" -> mBiz.selectPasswordAccount(
                            data[selectPos],
                            mUserAccount,
                            mUserPwd
                        )
                        else -> mBiz.executeLogin(
                            mUserAccount,
                            mUserPwd,
                            mLoginType,
                            data[selectPos].token
                        )
                    }
                }
            }
        }
    }

    private fun initRv() {
        rvAccountList?.apply {
            layoutManager =
                HnLinearLayoutManager(this@HnMultiAccountActivity)
            adapter = mAdapter.run {
                addData(mAccountList)
                this
            }
        }
    }

    override fun getInitData() {}
    override fun requesting() {}

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        takeIf { isFinishing }?.run { return@requestSuccess }
        done()
        when (type) {
            mBiz.LoginByAccount -> {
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
                                .newInstance(this@HnMultiAccountActivity)
                                .setClickListen { }
                                .setContent(HnUiUtils.getString(R.string.im_login_error_again))
                                .show()
                        }
                    }
                }
            }
            mBiz.LoginApp -> {
                val model = obj as HnLoginModel?
                if (model != null && model.d != null) {
                    if (model.d.account_list == null || model.d.account_list.isEmpty()) {
                        if (HnUserControl.getInstance().userInfo != null && HnUserControl.getInstance().userInfo.tim != null && !TextUtils.isEmpty(
                                HnUserControl.getInstance().userInfo.tim.sign
                            )
                        ) {
                            if (HnLoginBiz.PhoneId == response) {
                                HnUserControl.getInstance().isTouristUser = true
                            }
                            loginTcIm()
                        } else {
                            CommDialog.newInstance(this).setClickListen { }
                                .setContent(HnUiUtils.getString(R.string.im_login_error_again))
                                .show()
                        }
                    }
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
        takeIf { isFinishing }?.run { return@requestFail }
        done()
        if (HnServiceErrorUtil.USER_FORBID == code) {
            CommDialog.newInstance(this).setClickTwoListener(object : CommDialog.TwoSelDialog {
                override fun leftClick() {
                    HnWebServiceActivity.luncher(
                        this@HnMultiAccountActivity,
                        "在线客服",
                        HnAppConfigUtil.getCustomerServiceUrl(),
                        HnWebActivity.Help
                    )
                }

                override fun rightClick() {}
            }).setContent(msg).setLeftText(R.string.link_service).setRightText(R.string.i_know)
                .show()
        } else {
            CommDialog.newInstance(this).setClickListen(object  :OneSelDialog{
                override fun sureClick() {
                }
            }).setContent(msg).show()
        }
    }

    companion object {

        private const val PARAM_ACCOUNT_LIST = "PARAM_ACCOUNT_LIST"
        private const val PARAM_USER_ACCOUNT = "PARAM_USER_ACCOUNT"
        private const val PARAM_USER_PWD = "PARAM_USER_PWD"
        private const val PARAM_TYPE = "PARAM_TYPE"

        fun start(
            context: Activity,
            account_list: ArrayList<HnLoginModel.DBean.AccountListBean>,
            accoynt: String,
            pwd: String,
            type: String
        ) {
            context.startActivity<HnMultiAccountActivity>(
                PARAM_ACCOUNT_LIST to account_list,
                PARAM_USER_ACCOUNT to accoynt,
                PARAM_USER_PWD to pwd,
                PARAM_TYPE to type
            )
        }
    }
}