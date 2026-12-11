package com.yuyin.live.ui.home.activity

import android.content.Intent
import android.os.Bundle
import android.text.TextUtils
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.google.gson.Gson
import com.hn.library.base.BaseActivity
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.config.HnConstants
import com.hn.library.dialog.CommDialog
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerDefRes
import com.hn.library.livedatabus.BusConstant
import com.hn.library.livedatabus.LiveDataBus
import com.hn.library.manager.HnAppManager
import com.hn.library.utils.HnLogUtils
import com.reslibrarytwo.event.EventBusBean
import com.reslibrarytwo.model.HnNowCallEarUserGetModel
import com.reslibrarytwo.model.HnSkillOrderPayResultModel
import com.reslibrarytwo.model.HnSkillReadyReleaseOrderModel
import com.yuyin.live.HnMainActivity
import com.yuyin.live.R
import com.yuyin.live.ui.skill.activity.SkillCateAllAndListActivity
import com.yuyin.live.biz.HnSkillBiz
import com.yuyin.live.ui.skill.dialog.nowcall.HnSkillNowCallPriceDialog
import com.hn.library.ext.*
import com.yuyin.live.ui.home.fragment.HnHomeCalledEarFragment
import com.yuyin.live.ui.home.fragment.HnHomeCallingEarFragment
import com.yuyin.live.ui.home.EarCallUtil
import kotlinx.android.synthetic.main.activity_hn_home_now_call_ear.*
import org.greenrobot.eventbus.EventBus
import org.greenrobot.eventbus.Subscribe
import org.greenrobot.eventbus.ThreadMode
import org.json.JSONObject


/**
 * 一键召唤达人
 */
class HnHomeNowCallEarActivity : BaseActivity(),BaseRequestStateListener {

    private val mCallingFragment by lazy { HnHomeCallingEarFragment() }
    private val mCalledFragment by lazy { HnHomeCalledEarFragment() }
    private val mGson by lazy { Gson() }

    var releaseOrderId = ""
    private var waitConfirmDuration = 0L

    private val mSkillBiz by lazy { HnSkillBiz(this).apply { setListener(this@HnHomeNowCallEarActivity) } }

    var isFront = false //activity是否当前显示

    override fun getContentViewId(): Int = R.layout.activity_hn_home_now_call_ear

    override fun onCreateNew(savedInstanceState: Bundle?) {
        isFront = true
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this)
        }
        setImmersionStatue()
        setShowTitleBar(false)

        layoutEmpty.visible(false)

        findViewById<FrescoImageView>(R.id.empty_img).setControllerDefRes( R.drawable.icon_def_refresh)
        findViewById<TextView>(R.id.empty_text).text = "Loading..."

        supportFragmentManager
                .beginTransaction()
                .add(R.id.frame, mCalledFragment)
                .commitAllowingStateLoss()

        LiveDataBus.with<String>(BusConstant.Setting.SKILL_EAR_CONFIG_ERROR_FINISH_PAGE).observeStick(this, {
            it?.let { its ->
                if (its == "0") {
                    killMySelf(true)
                }
            }
        })

        getReleaseData()
        showCancelBtn(true)
        ivBack?.onClick { killMySelf() }
        ivClose?.onClick { back() }
    }

    override fun onNewIntent(intent: Intent?) {
        super.onNewIntent(intent)
        when(intent?.getStringExtra("type")){
            "onCalledComplete" -> mCalledFragment.showTimeEndDialog()
            "onCallingEnd" -> onCallingCompleteEvent()
            else -> {}
        }
    }

    fun getReleaseData(){
        mSkillBiz.readyReleaseOrder()
    }

    private fun showPriceDialog(dBean: HnSkillReadyReleaseOrderModel.DBean) {
        replaceFragment(mCallingFragment)
        HnSkillNowCallPriceDialog
                .newInstance(dBean)
                .setOnSkillDialogDismiss(object : HnSkillNowCallPriceDialog.OnSkillDialogDismiss {
                    override fun dismiss() = killMySelf(true)
                    override fun paySuccess(model: HnSkillOrderPayResultModel.DBean?) {
                        HnAppManager.getInstance().finishActivity(SkillCateAllAndListActivity::class.java)
                        model?.let {
                            //此时派单发布成功，修改派单小窗状态
                            EarCallUtil.apply {
                                mCallStatus = true
                                listener?.onCallingHaveOrder(0)
                            }
                            mCallingFragment.showCallingView(it)
                            releaseOrderId = it.user_release_order_id
                            waitConfirmDuration = it.wait_confirm_duration.toLong()
                        }
                    }
                })
                .show(supportFragmentManager, "")
    }

    override fun getInitData() {

    }

    companion object{
        fun actionStart(activity: BaseActivity){
            val activity1 = HnAppManager.getInstance().getActivity<HnMainActivity>(HnMainActivity::class.java)
            activity1?.initEarCallListener()
            activity.startActivity(Intent(activity, HnHomeNowCallEarActivity::class.java))
        }
    }

    private fun replaceFragment(fragment: Fragment){
        clRoot?.background = getResDrawable(if (fragment is HnHomeCalledEarFragment) R.drawable.shape_bg_ear_call else R.drawable.icon_ear_call_bg)
        supportFragmentManager.apply {
            beginTransaction().apply {
                fragments.forEach { fragment -> fragment?.let { hide(it) } }
                fragment.isAdded.no { add(R.id.frame, fragment).commitAllowingStateLoss() }.otherwise { show(fragment).commitAllowingStateLoss() }
            }
        }
    }

    fun setTitleText(str:String){
        tvTitle?.text = str
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    fun eventBusData(event: EventBusBean?) {
        event?.let {
            if (HnConstants.RoomImMsg.User_ACCEPT_Release_Order == it.type){
                mGson.fromJson(
                        JSONObject(it.obj.toString()).getJSONObject("data").toString(),
                        HnNowCallEarUserGetModel::class.java
                )?.apply {
                    if (!mCallingFragment.isHidden){
                        replaceFragment(mCalledFragment)
                    }
                    setTitleText("持续召唤达人~~")
                    mCalledFragment.addRvData(this, !mCallingFragment.isHidden, waitConfirmDuration)
                }
            }
        }
    }

    fun showCancelBtn(visible:Boolean){
        ivClose?.visible(visible)
    }

    fun updateCalledFragmentTimeCount(str:String){
        if (!mCalledFragment.isHidden && !mCalledFragment.isDetached){
            mCalledFragment.updateTimeCountText(str)
        }
    }

    private fun onCallingCompleteEvent(){
        if (mCallingFragment.isAdded && !mCallingFragment.isDetached){
            //倒计时结束无人接单，取消弹窗
            mCallingFragment.updateCallingEnd()
            showCancelBtn(false)
        }
        killMySelf(true)
    }

    //开始选人倒计时
    fun startConfirmStep(){
        //当前activity是否在栈顶
        if (!isFront){
            openActivity(HnHomeNowCallEarActivity::class.java)
        }
        if (!mCalledFragment.isHidden && !mCalledFragment.isDetached){
            mCalledFragment.startUserConfirmTime(waitConfirmDuration)
        }
    }

    fun havePigOrderReceiving() : Boolean{
        if (!mCalledFragment.isHidden && !mCalledFragment.isDetached){
            return mCalledFragment.havePigOrderReceiving()
        }
        return false
    }

    override fun onDestroy() {
        super.onDestroy()
        EventBus.getDefault().unregister(this)
    }

    override fun onBackPressed() {
        killMySelf()
    }

    private fun back(){
        if (!TextUtils.isEmpty(releaseOrderId)){
            CommDialog
                    .newInstance(this)
                    .setTitleHint("提示")
                    .setContent("是否取消派单？")
                    .setRightText("确认")
                    .setClickTwoListener(object : CommDialog.TwoSelDialog {
                        override fun leftClick() {}
                        override fun rightClick() {
                            showDoing("", null)
                            mSkillBiz.cancelReleaseOrder(releaseOrderId, object : BaseRequestStateListener {
                                override fun requesting() {}
                                override fun requestSuccess(type: String?, response: String?, obj: Any?) {
                                    if (isFinishing) return
                                    done()
                                    killMySelf(true)
                                }

                                override fun requestFail(type: String?, code: Int, msg: String?) {
                                    if (isFinishing) return
                                    done()
                                    msg?.toast()
                                }
                            })
                        }
                    })
                    .showDialog()
        }else{
            killMySelf()
        }
    }

    override fun requesting() {}

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (isFinishing) return
        layoutEmpty.visible(false)
        if (mSkillBiz.SkillOrderReleaseReady == type){
            (obj as HnSkillReadyReleaseOrderModel?)?.apply {
                d?.let { showPriceDialog(it) }
            }
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (isFinishing) return
        layoutEmpty.visible(false)
        if (mSkillBiz.SkillOrderReleaseReady == type){
            killMySelf(true)
        }
        msg?.toast()
    }

    fun killMySelf(isDirectKill:Boolean = false /*是否直接杀死*/){
        if (isDirectKill){
            EarCallUtil.apply {
                listener?.onCallFinish()
                releaseEarCall()
            }
            HnLogUtils.e("","一键召唤达人：finish ---> $isDirectKill")
            finish()
            return
        }
        if (EarCallUtil.mCallStatus){
            moveTaskToBack(true)
//            openActivity(HnMainActivity::class.java)
        }else{
            HnLogUtils.e("","一键召唤达人：finish ---> $isDirectKill")
            finish()
        }
    }

    override fun onResume() {
        super.onResume()
        isFront = true
    }

    override fun onPause() {
        super.onPause()
        isFront = false
    }
}
