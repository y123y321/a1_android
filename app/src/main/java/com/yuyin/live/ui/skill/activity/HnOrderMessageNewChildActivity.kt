package com.yuyin.live.ui.skill.activity

import com.hn.library.utils.HnColorfulNicknameUtil

import android.content.Intent
import android.os.Bundle
import com.hn.library.base.BaseActivity
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.fresco.setControllerDefUrl
import com.hn.library.utils.DateUtils
import com.yuyin.live.R
import com.yuyin.live.biz.HnSkillBiz
import com.hn.library.ext.*
import com.reslibrarytwo.model.HnSkillOrderCenterModel
import io.reactivex.Observable
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.disposables.Disposable
import kotlinx.android.synthetic.main.adapter_order_message_new.*
import java.util.concurrent.TimeUnit

/**
 * 新版派单中心 child
 */
class HnOrderMessageNewChildActivity : BaseActivity(),BaseRequestStateListener {

    private var bean: HnSkillOrderCenterModel.DBean.ListBean ?= null
    private var disposable: Disposable?= null
    private val mSkillBiz by lazy { HnSkillBiz(this).apply { setListener(this@HnOrderMessageNewChildActivity) } }

    override fun getContentViewId(): Int = R.layout.adapter_order_message_new

    override fun onCreateNew(savedInstanceState: Bundle?) {
        setMainColorTitleBar()
        title = "派单中心"
        bean = intent.getParcelableExtra(PARAM_BEAN)

        bindViewData()
        tvGetOrder?.onClick {
            showDoing("",null)
//            mSkillBiz.acceptReleaseOrder()
        }
    }

    private fun bindViewData() {
        bean?.apply {
            tvCountDown.apply {
                val diffTime = countdown - (System.currentTimeMillis() / 1000)
                text = if (diffTime <= 0){
                    setTextColor(getResColor(R.color.comm_text_color_black_s))
                    status
                }else{
                    setTextColor(getResColor(R.color.comm_text_color_black))
                    "用户确认中 ${DateUtils.secondToTime(diffTime)}"
                }
            }
            ivHeader.setControllerDefUrl(user_avatar)
            tvName.text = HnColorfulNicknameUtil.buildNickname(user_nickname, user_colorful_nickname)
            tvSkillProject.text = skill_name
            tvSkillType.text = accompany_type
            tvSkillTime.text = skill_unit
            tvSkillPrice.text = order_coin
            tvSkillExpect.text = wish_desc
            tvGetOrder.apply {
                visible(countdown > 0)
                when (accept_status){
                    "acceptable" -> {
                        text = "抢单"
                        isSelected = true
                    }
                    "accepted" -> {
                        text = "已抢单"
                        isSelected = false
                    }
                    else ->{
                        text = ""
                        isSelected = false
                    }
                }
            }
        }

        startTimeCount()
    }

    private fun startTimeCount(){
        disposable?.dispose()
        disposable = Observable.interval(0, 1, TimeUnit.SECONDS)
                .observeOn(AndroidSchedulers.mainThread())
                .doOnNext {
                    isFinishing.yes { return@doOnNext }
                    bean?.apply {
                        tvCountDown.apply {
                            val diffTime = countdown - (System.currentTimeMillis() / 1000)
                            text = if (diffTime <= 0){
                                disposable?.dispose()
                                setTextColor(getResColor(R.color.comm_text_color_black_s))
                                status
                            }else {
                                setTextColor(getResColor(R.color.comm_text_color_black))
                                "用户确认中 ${DateUtils.secondToTime(diffTime)}"
                            }
                        }
                        tvGetOrder.visible(countdown > 0)
                    }
                }
                .subscribe()
    }

    override fun onDestroy() {
        super.onDestroy()
        disposable?.dispose()
    }

    override fun getInitData() {

    }

    override fun requesting() {}

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (isFinishing) return
        done()
        if (mSkillBiz.SkillAcceptOrder == type){

        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (isFinishing) return
        done()
        msg?.toast()
    }

    companion object{
        const val PARAM_BEAN = "PARAM_BEAN"
        fun actionStart(activity: BaseActivity, param: HnSkillOrderCenterModel.DBean.ListBean){
            activity.startActivity(
                    Intent(activity, HnOrderMessageNewChildActivity::class.java)
                            .putExtras(PARAM_BEAN to param)
            )
        }
    }
}
