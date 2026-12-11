package com.yuyin.live.room.game.nugget

import android.content.DialogInterface
import android.graphics.Color
import android.os.Bundle
import android.text.TextUtils
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.viewpager.widget.ViewPager
import com.google.gson.Gson
import com.hn.library.PushBean
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.base.HnViewPagerBaseFragment
import com.hn.library.config.HnConstants
import com.hn.library.config.NetConstant
import com.hn.library.control.HnUserControl
import com.hn.library.svga.loadSVGAFromAssets
import com.hn.library.utils.HnLogUtils
import com.hn.library.writelog.HnWriteLogSDCard
import com.opensource.svgaplayer.SVGACallback
import com.opensource.svgaplayer.SVGAImageView
import com.opensource.svgaplayer.SVGAVideoEntity
import com.reslibrarytwo.bean.HnTabCateBean
import com.hn.library.im.TCChatRoomMgr
import com.yuyin.live.R
import com.yuyin.live.ui.tab.HnTabPagerLazyAdapter
import com.yuyin.live.biz.HnNuggetBiz
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.hn.library.ext.onClick
import com.hn.library.ext.toast
import com.rance.chatui.enity.MessageInfo
import com.rance.chatui.imsdk.ChatSendMessageUtil
import com.tencent.imsdk.v2.V2TIMMessage
import com.yuyin.live.room.game.nugget.fragment.HnRoomNuggetDreamFragment
import com.yuyin.live.room.game.nugget.fragment.HnRoomNuggetLuckFragment
import com.yuyin.live.room.game.nugget.model.HnNuggetBuyModel
import com.yuyin.live.room.game.nugget.model.HnNuggetChangeModel
import com.reslibrarytwo.model.HnNuggetInfoModel
import com.yuyin.live.room.game.nugget.model.HnNuggetRewardLogModel
import com.yuyin.live.widget.NoScrollViewPager
import org.greenrobot.eventbus.EventBus
import org.json.JSONObject

/**
 * @Author: weijun
 * @Date: 2021/8/11 15:22
 * @Description:许愿瓶
 */
class HnNuggetDialog : BaseDialogFragment, BaseRequestStateListener {

    constructor()
    constructor(dialogBuilder: DialogBuilder) : super(dialogBuilder)

    private val mBiz by lazy { HnNuggetBiz().apply { setListener(this@HnNuggetDialog) } }
    private val mFragments by lazy {
        ArrayList<HnViewPagerBaseFragment>().apply {
            add(HnRoomNuggetLuckFragment.getInstance())
            add(HnRoomNuggetDreamFragment.getInstance())
        }
    }
    private val mTitles by lazy {
        ArrayList<HnTabCateBean>().apply {
            add(HnTabCateBean(mRoomId, ""))
            add(HnTabCateBean(mRoomId, ""))
        }
    }
    private val mRoomId by lazy { arguments?.getString(PARAM_ROOM_ID, "") ?: "" }
    var model: HnNuggetInfoModel.DBean ?= null
    var noticeFlg = ""
    var rewardLogList:ArrayList<HnNuggetRewardLogModel.DBean.ListBean> = ArrayList()

    private lateinit var viewPager:NoScrollViewPager
    private lateinit var tvSilverNum:TextView
    private lateinit var ivBuySilver: ImageView
    private lateinit var tvGoldNum:TextView
    private lateinit var ivBuyGold:ImageView
    private lateinit var rlRootView:RelativeLayout

    private val mGson by lazy { Gson() }
    private var groupId = ""
    private var isChangeConfig = false

    private val mTCChatRoomMgr by lazy(LazyThreadSafetyMode.NONE) { TCChatRoomMgr.getInstance() }

    fun showDoingDialog(dismiss:() -> Unit){
        showDoingNugget("") { dismiss() }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        isChangeConfig = false
        model = arguments?.getParcelable(PARAM_MODEL)
        val view = inflater.inflate(R.layout.dialog_nugget_enter, container)
        view?.apply {
            viewPager = findViewById(R.id.viewPager)
            tvSilverNum = findViewById(R.id.tvSilverNum)
            ivBuySilver = findViewById(R.id.ivBuySilver)
            tvGoldNum = findViewById(R.id.tvGoldNum)
            ivBuyGold = findViewById(R.id.ivBuyGold)
            rlRootView = findViewById(R.id.rlRootView)
        }
        initData()
        initListener()
        return view
    }

    private fun initData() {
        model?.apply {
            initViewPager(MINING_LUCKY == current_mining)
            mining_dream?.apply {
                goldNum = shovel_num
                updateToolsNum()
            }
            mining_lucky?.apply {
                silverNum = shovel_num
                updateToolsNum()
            }
            HnUserControl.getInstance().userCoin = "$user_coin"
            noticeFlg = notice_gift_flg
            //加群
            if (!TextUtils.isEmpty(notify_group_id)){
                groupId = notify_group_id
                joinGroup()
            }
            //平台中奖记录，只获取一次
            mBiz.getNuggetRewardLog()
        } ?: run {  }
    }

    fun performBuyClick(isLuck: Boolean){
        if (isLuck){
            model?.let m@{
                if (it.mining_lucky == null) return@m
                HnNuggetBuyToolDialog.getInstance(viewPager.currentItem == 0, isGold = false, mRoomId, it.mining_lucky.shovel_unit_price)
                        .setOnBuySuccessListener(object : HnNuggetBuyToolDialog.OnBuySuccessListener {
                            override fun afterBuy(dBean: HnNuggetBuyModel.DBean) {
                                dBean.apply {
                                    silverNum = shovel_number
                                    updateToolsNum()
                                    HnUserControl.getInstance().userCoin = "$user_coin"
                                }

                            }
                        })
                        .show(childFragmentManager)
            }
        }else{
            model?.let m@{
                if (it.mining_dream == null) return@m
                HnNuggetBuyToolDialog.getInstance(viewPager.currentItem == 0, isGold = true, mRoomId, it.mining_dream.shovel_unit_price)
                        .setOnBuySuccessListener(object : HnNuggetBuyToolDialog.OnBuySuccessListener {
                            override fun afterBuy(dBean: HnNuggetBuyModel.DBean) {
                                dBean.apply {
                                    goldNum = shovel_number
                                    updateToolsNum()
                                    HnUserControl.getInstance().userCoin = "$user_coin"
                                }
                            }
                        })
                        .show(childFragmentManager)
            }
        }
    }

    private fun initListener() {
        ivBuySilver.onClick {
            model?.let m@{
                if (it.mining_lucky == null) return@m
                HnNuggetBuyToolDialog.getInstance(it.current_mining == MINING_LUCKY, isGold = false, mRoomId, it.mining_lucky.shovel_unit_price)
                        .setOnBuySuccessListener(object : HnNuggetBuyToolDialog.OnBuySuccessListener {
                            override fun afterBuy(dBean: HnNuggetBuyModel.DBean) {
                                dBean.apply {
                                    silverNum = shovel_number
                                    updateToolsNum()
                                    HnUserControl.getInstance().userCoin = "$user_coin"
                                }

                            }
                        })
                        .show(childFragmentManager)
            }

        }
        ivBuyGold.onClick {
            model?.let m@{
                if (it.mining_dream == null) return@m
                HnNuggetBuyToolDialog.getInstance(it.current_mining == MINING_LUCKY, isGold = true, mRoomId, it.mining_dream.shovel_unit_price)
                        .setOnBuySuccessListener(object : HnNuggetBuyToolDialog.OnBuySuccessListener {
                            override fun afterBuy(dBean: HnNuggetBuyModel.DBean) {
                                dBean.apply {
                                    goldNum = shovel_number
                                    updateToolsNum()
                                    HnUserControl.getInstance().userCoin = "$user_coin"
                                }
                            }
                        })
                        .show(childFragmentManager)
            }
        }
    }

    var silverNum = 0
    var goldNum = 0

    fun updateToolsNum(){
        tvSilverNum.text = "许愿星：$silverNum"
        tvGoldNum.text = "梦幻星：$goldNum"
    }

    fun updateData(){
        if (!TextUtils.isEmpty(mRoomId)){
            showDoingDialog {  }
            mBiz.getNuggetInfo(mRoomId)
        }
    }

    private fun initViewPager(isLuck:Boolean) {
        viewPager.apply {
            setNoScroll(true)
            offscreenPageLimit = mFragments.size
            adapter = HnTabPagerLazyAdapter(
                childFragmentManager,
                mFragments,
                mTitles
            )
            currentItem = if (isLuck) 0 else 1
            addOnPageChangeListener(object : ViewPager.OnPageChangeListener {
                override fun onPageScrolled(position: Int, positionOffset: Float, positionOffsetPixels: Int) {}
                override fun onPageSelected(position: Int) {
                    if (position == 0) {
                        ivBuySilver.setImageResource(R.drawable.icon_nugget_luck_add_silver)
                        ivBuyGold.setImageResource(R.drawable.icon_nugget_luck_add_gold)
                    } else {
                        ivBuySilver.setImageResource(R.drawable.icon_nugget_dream_add_silver)
                        ivBuyGold.setImageResource(R.drawable.icon_nugget_dream_add_gold)
                    }
                }

                override fun onPageScrollStateChanged(state: Int) {}
            })
        }
    }

    private fun updateVpData(){
        model?.apply {
            viewPager.apply {
                currentItem = if (current_mining == MINING_LUCKY) 0 else 1
            }
        }
        //平台中奖记录，只获取一次
        mBiz.getNuggetRewardLog()
    }

    fun changeTab() {
        takeIf { mFragments.isNotEmpty() && viewPager.currentItem < mFragments.size && viewPager.currentItem >= 0 }?.run {
            showExchangeAnim {
                viewPager.apply {
                    currentItem = if (currentItem == 0) 1 else 0
                    //更新配置信息
//                    isChangeConfig = true
//                    updateData()
                }
            }
        }
    }

    fun changeTabAndUpdateProgress(progress:Int,mining_value_config:Int) {
        takeIf { mFragments.isNotEmpty() && viewPager.currentItem < mFragments.size && viewPager.currentItem >= 0 }?.run {
            showExchangeAnim {
                viewPager.apply {
                    currentItem = if (currentItem == 0) {
                        if (mFragments.size > 1) (mFragments[1] as HnRoomNuggetDreamFragment?)?.setProgress(progress, mining_value_config)
                        1
                    } else {
                        if (mFragments.size > 1) (mFragments[0] as HnRoomNuggetLuckFragment?)?.setProgress(progress, mining_value_config)
                        0
                    }
                }
            }
        }
    }

    private fun showExchangeAnim(onEnd: () -> Unit){
        mActivity?.let {
            val shadowView = View(it).run {
                layoutParams = RelativeLayout.LayoutParams(RelativeLayout.LayoutParams.MATCH_PARENT, RelativeLayout.LayoutParams.MATCH_PARENT)
                setBackgroundColor(Color.parseColor("#7F000000"))
                onClick {  }
                this
            }

            val svgaImageView = SVGAImageView(it).run {
                layoutParams = RelativeLayout.LayoutParams(RelativeLayout.LayoutParams.MATCH_PARENT, RelativeLayout.LayoutParams.MATCH_PARENT)
                loops = 1
                this
            }
            svgaImageView.callback = object : SVGACallback {
                override fun onFinished() {
                    try {
                        if (mActivity != null && !mActivity.isFinishing){
                            rlRootView.removeView(shadowView)
                            rlRootView.removeView(svgaImageView)
                        }
                    }catch (e: Exception){ }
                    onEnd()
                }
                override fun onPause() {}
                override fun onRepeat() {}
                override fun onStep(frame: Int, percentage: Double) {}
            }

            loadSVGAFromAssets(svgaImageView, "game/${if (viewPager.currentItem == 0) "svga_nugget_dream_open" else "svga_nugget_dream_close"}.svga", complete = { videoItem: SVGAVideoEntity ->
                svgaImageView.setVideoItem(videoItem)
                svgaImageView.stepToFrame(0, true)
            })

            rlRootView.addView(shadowView)
            rlRootView.addView(svgaImageView)
        }
    }

    companion object{

        //当前奖池
        const val MINING_LUCKY = "mining_lucky"
        const val MINING_DREAM = "mining_dream"

        private const val PARAM_ROOM_ID = "PARAM_ROOM_ID"
        private const val PARAM_MODEL = "PARAM_MODEL"

        fun getInstance(roomId: String?, dialogHeight: Int, d: HnNuggetInfoModel.DBean):HnNuggetDialog =
                HnNuggetDialog(
                        DialogBuilder()
                                .setHeight(dialogHeight)
                                .setShowBottomEnable(true)
                                .setResId(R.layout.dialog_nugget_enter)
                ).apply {
                    arguments = Bundle().apply {
                        putString(PARAM_ROOM_ID, roomId)
                        putParcelable(PARAM_MODEL,d)
                    }
                }
    }

    override fun requesting() {

    }

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (mActivity == null || mActivity.isFinishing) return
        done()
        if (mBiz.NuggetInfo == type){
            //两个矿池信息
            (obj as HnNuggetInfoModel?)?.d?.apply {
                mining_dream?.apply {
                    goldNum = shovel_num
                    updateToolsNum()
                }
                mining_lucky?.apply {
                    silverNum = shovel_num
                    updateToolsNum()
                }
                HnUserControl.getInstance().userCoin = "$user_coin"
                noticeFlg = notice_gift_flg
                model = this
                if (mFragments.isNotEmpty()){
                    mining_lucky?.apply {
                        (mFragments[0] as HnRoomNuggetLuckFragment?)?.setProgress(progress, mining_value_config)
                    }
                    mining_dream?.apply {
                        (mFragments[1] as HnRoomNuggetDreamFragment?)?.setProgress(progress, mining_value_config)
                    }
                }

                if (!isChangeConfig){
                    //加群
                    if (!TextUtils.isEmpty(notify_group_id)){
                        groupId = notify_group_id
                        joinGroup()
                    }
                    updateVpData()
                }
            } ?: run {  }
        }else if(mBiz.NuggetRewardLog == type){
            //平台中奖记录
            (obj as HnNuggetRewardLogModel?)?.d?.list?.apply {
                if (isNotEmpty()){
                    rewardLogList.clear()
                    rewardLogList.addAll(this)
                    if (mFragments.isNotEmpty() && mFragments.size > 1){
                        (mFragments[0] as HnRoomNuggetLuckFragment?)?.updateMarqueeTv()
                        (mFragments[1] as HnRoomNuggetDreamFragment?)?.updateMarqueeTv()
                    }
                }
            }
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (mActivity == null || mActivity.isFinishing) return
        done()
        msg?.toast()
    }

    private fun joinGroup() {
        HnWriteLogSDCard.writeLog("挖矿", "加入挖矿群组 groupId=$groupId")
        if (!TextUtils.isEmpty(groupId)){
            mTCChatRoomMgr.joinGroup(groupId)
            mTCChatRoomMgr.removeMsgListener()
            mTCChatRoomMgr.setMessageListener(object : TCChatRoomMgr.TCChatRoomListener {
                override fun onJoinGroupCallback(code: Int, msg: String?) {}
                override fun onReceiveMsg(type: Int, content: String?, timMessage: V2TIMMessage?) {
                    val groupID = timMessage?.groupID
                    if (groupID != null && groupID != groupId) return
                    try {
                        if (TextUtils.isEmpty(content)) return
                        if (HnUserControl.getInstance().isLogDebug || NetConstant.SERVER_IS_TEST) {
                            EventBus.getDefault().post(PushBean(content))
                        }
                        val jsonObject = JSONObject(content)
                        val msgType = jsonObject.getString("type")
                        matchImOrSocketMsg(msgType, content, timMessage)
                    } catch (e: java.lang.Exception) {
                    }
                }

                override fun onGroupDelete(roomId: String?) {}
            })
        }
    }

    private fun matchImOrSocketMsg(type:String,data:String?, timMessage:V2TIMMessage?) {
        HnLogUtils.e("消息分配", "TYPE=$type,data=$data");
        HnWriteLogSDCard.writeLog("消息分配", "TYPE=$type,data=$data", null)
        if (HnConstants.GameInfo.MINING_CHANGE == type) {
            //矿池变更
            var model:HnNuggetChangeModel? = mGson.fromJson(data,HnNuggetChangeModel::class.java)
            model?.data?.apply {
                if (mFragments.isNotEmpty() && mFragments.size > 1){
                    HnLogUtils.e("消息分配", "进度推送：$mining_flg")
                    if (MINING_LUCKY == mining_flg){
                        (mFragments[0] as HnRoomNuggetLuckFragment?)?.setProgress(mining_progress,mining_value_config.toInt())
                    }else{
                        (mFragments[1] as HnRoomNuggetDreamFragment?)?.setProgress(mining_progress,mining_value_config.toInt())
                    }
                    if ("Y" == mining_change){
                        changeTab()
                    }
                }

            }
        }
    }

    fun sendGroupMsg(`object`: Any) {
        //构造一条消息
        //向 TIMMessage 中添加自定义内容
        val json = mGson.toJson(`object`)
        HnWriteLogSDCard.writeLog("迷金之旅推送消息", json)
        ChatSendMessageUtil.getInstence().sendGroupMessage(groupId,json,object :ChatSendMessageUtil.OnMessageSendListener{
            override fun onSuccess(
                messageInfo: MessageInfo?,
                msg: V2TIMMessage?,
                isStranger: String?
            ) {
            }

            override fun onFailure(
                code: Int,
                desc: String?,
                msg: V2TIMMessage?,
                messageInfo: MessageInfo?,
                forbid: Boolean
            ) {
            }

        })

    }

    override fun onDismiss(dialog: DialogInterface) {
        super.onDismiss(dialog)
        mTCChatRoomMgr.removeMsgListener()
        if (!TextUtils.isEmpty(groupId)){
            mTCChatRoomMgr.quitGroup(groupId)
        }
        HnWriteLogSDCard.writeLog("挖矿", "退出挖矿群组 groupId=$groupId")
    }
}