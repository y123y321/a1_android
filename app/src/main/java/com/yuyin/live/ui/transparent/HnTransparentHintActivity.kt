package com.yuyin.live.ui.transparent

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.alibaba.android.arouter.launcher.ARouter
import com.aliyun.aliyunface.api.ZIMFacade
import com.aliyun.aliyunface.api.ZIMFacadeBuilder
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.control.HnUserControl
import com.hn.library.ext.onClick
import com.hn.library.ext.putExtras
import com.reslibrarytwo.model.HnAliMetaInfoModel
import com.reslibrarytwo.model.HnAliResultModel
import com.yuyin.live.HnApplication
import com.yuyin.live.R
import com.yuyin.live.biz.HnRealNameBiz
import com.hn.library.ext.toast
import io.reactivex.Observable
import io.reactivex.schedulers.Schedulers

const val PARAM_TRA_CONTENT = "PARAM_TRA_CONTENT"
const val PARAM_TRA_RIGHT_TEXT = "PARAM_TRA_RIGHT_TEXT"
const val PARAM_TRA_CONFIRM_TYPE = "PARAM_TRA_CONFIRM_TYPE" //0:直接消失，1:实名
const val PARAM_TRA_TITLE_SHOW = "PARAM_TRA_TITLE_SHOW"

fun startTransparentActivity(activity: Activity, content: String, rightText: String = "确定", type: Int = 0){
    activity.startActivity(
            Intent(activity, HnTransparentHintActivity::class.java)
                    .putExtras(
                            PARAM_TRA_CONTENT to content,
                            PARAM_TRA_RIGHT_TEXT to rightText,
                            PARAM_TRA_CONFIRM_TYPE to type
                    )
    )
}

class HnTransparentHintActivity : AppCompatActivity() {

    private lateinit var mTvHintContent:TextView
    private lateinit var mTvRight:TextView
    private lateinit var mTvLeft:TextView

    private val mRealNameBiz by lazy(LazyThreadSafetyMode.NONE) { HnRealNameBiz() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_hn_transparent_hint)

        mTvHintContent = findViewById(R.id.mTvHintContent)
        mTvRight = findViewById(R.id.mTvRight)
        mTvLeft = findViewById(R.id.mTvLeft)
        mTvLeft.onClick { killMySelf() }
        intent?.let {
            mTvLeft.text = "稍后再去"
            when(it.getIntExtra(PARAM_TRA_CONFIRM_TYPE, 0)){
                1 -> {
                    mTvHintContent.text =getString(R.string.need_real_name_to_hint) /*"${it.getStringExtra(PARAM_TRA_CONTENT)}"*/
                }
                else ->{
                    mTvHintContent.text =getString(R.string.need_real_name_hint) /*"${it.getStringExtra(PARAM_TRA_CONTENT)}"*/

                }
            }

            mTvRight.text = "${it.getStringExtra(PARAM_TRA_RIGHT_TEXT)}"
            mTvRight.onClick { _ ->
                when(it.getIntExtra(PARAM_TRA_CONFIRM_TYPE, 0)){
                    0 -> killMySelf() //自尽
                    1 -> { //跳转实名认证页面
                        try {
                            if ("R" == HnUserControl.getInstance().userInfo.user_certification_flg || "C" == HnUserControl.getInstance().userInfo.user_certification_flg) {
                                ARouter.getInstance().build("/main/HnRealNameStateActivity", "app").navigation()
                            } else {
                                ARouter.getInstance().build("/main/HnRealNameActivity", "app").navigation()
                            }
                        } catch (e: Exception) {

                        } finally {
                            killMySelf()
                        }
                    }
                    2 -> startRealName() //直接开始人脸识别
                }
            }
        }
    }

    private fun startRealName() {
        if (!HnApplication.aliFaceInitStatus) {
            ZIMFacade.install(this)
            HnApplication.aliFaceInitStatus = true
        }
        val mateInfo = ZIMFacade.getMetaInfos(this)
        mRealNameBiz.realNameInit(object : BaseRequestStateListener {
            override fun requesting() {}
            override fun requestSuccess(type: String?, response: String?, obj: Any?) {
                if (isFinishing || obj == null) {
                    return
                }
                (obj as HnAliMetaInfoModel).d?.apply {
                    Observable.just(this)
                            .subscribeOn(Schedulers.io())
                            .observeOn(Schedulers.io())
                            .subscribe {
                                val zimFacade = ZIMFacadeBuilder.create(this@HnTransparentHintActivity)
                                zimFacade.verify(certify_id, true) { response ->
                                    setAliResultSuccess(certify_id, order_id)
//                                    if (null != response && 1000 == response.code) {
//
//                                    } else {
//                                        HnToastUtils.showCenterToast("快捷认证失败，请使用人工认证")
//                                    }
                                    return@verify true
                                }
                            }
                }
            }

            override fun requestFail(type: String?, code: Int, msg: String?) {
                if (isFinishing) {
                    return
                }
                msg?.toast()
            }
        }, mateInfo)
    }

    private fun setAliResultSuccess(certifyId: String?, orderId: String?) {
        mRealNameBiz.realNameResult(object : BaseRequestStateListener {
            override fun requesting() {}
            override fun requestSuccess(type: String?, response: String?, obj: Any?) {
                if (isFinishing || obj == null) {
                    return
                }
                (obj as HnAliResultModel).apply {
                    val msg = m
                    d?.apply {
                        if ("Y" == check_flg) {
                            msg?.toast()
                            killMySelf()
                        } else {
                            "认证未通过~".toast()
                        }
                    }
                }
            }

            override fun requestFail(type: String?, code: Int, msg: String?) {
                if (isFinishing) {
                    return
                }
                msg?.toast()
            }
        }, certifyId, orderId)
    }

    private fun killMySelf(){
        finish()
    }
}
