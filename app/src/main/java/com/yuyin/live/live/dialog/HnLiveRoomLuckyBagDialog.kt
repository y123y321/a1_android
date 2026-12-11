package com.yuyin.live.live.dialog

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.animation.ObjectAnimator
import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.text.Editable
import android.text.SpannableString
import android.text.TextUtils
import android.text.TextWatcher
import android.text.style.ForegroundColorSpan
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.constraintlayout.widget.Group
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.base.adapter.BaseViewHolder
import com.hn.library.base.adapter.CommRecyclerAdapter
import com.hn.library.control.HnAppConfigUtil
import com.hn.library.control.HnUserControl
import com.hn.library.dialog.CommDialog
import com.hn.library.svga.loadSVGAFromAssets
import com.hn.library.utils.HnServiceErrorUtil
import com.hn.library.utils.HnToastUtils
import com.hn.library.utils.HnUiUtils
import com.opensource.svgaplayer.SVGACallback
import com.opensource.svgaplayer.SVGAImageView
import com.opensource.svgaplayer.SVGAVideoEntity
import com.reslibrarytwo.model.HnLiveRoomLuckyBagLogModel
import com.reslibrarytwo.model.HnLuckyBagConfigModel
import com.reslibrarytwo.model.HnLuckyBagOpenModel
import com.yuyin.live.R
import com.yuyin.live.ui.account.activity.HnRechargeCoinActivity
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity
import com.yuyin.live.biz.HnLuckyBagBiz
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.yuyin.live.live.adapter.HnLiveRoomLuckyBagLogAdapter
import java.math.BigDecimal

/**
 * 创建日期：2022/4/19 4:55 下午
 *
 * @author lixiaodong
 * @version 1.0
 * 类说明：丛林之星弹窗
 */
class HnLiveRoomLuckyBagDialog : BaseDialogFragment, View.OnClickListener,
    BaseRequestStateListener {


    constructor() : super()
    constructor(builder: DialogBuilder?) : super(builder)

    companion object {
        /**
         * @param targetUserId 目标的用户id,这里指的是主播的用户Id，因为是用户给主播送礼物
         * @param isHost 是否是主播，用来区分主播视角，用户视角
         */
        @JvmStatic
        fun newInstance(targetUserId: String, isHost: Boolean): HnLiveRoomLuckyBagDialog {
            val args = Bundle()
            args.putString(TARGET_USER_ID, targetUserId)
            args.putBoolean(IS_HOST, isHost)
            val builder = DialogBuilder().apply {
                resId = R.layout.dialog_live_room_lucky_bag_layout
                mHeight = 500
                mShowBottomEnable = true
                bundle = args
            }
            return HnLiveRoomLuckyBagDialog(builder)
        }

        const val MAX_COUNT = 100
        const val TARGET_USER_ID = "targetUserId"
        const val IS_HOST = "isHost"
    }


    private lateinit var mIvBg: ImageView

    private lateinit var mIvTitle: ImageView
    private lateinit var mTvAwardsTips: TextView
    private lateinit var mTvRule: TextView
    private lateinit var mTvLog: TextView

    private lateinit var mTvRecharge: TextView
    private lateinit var mTvCoin: TextView
    private lateinit var mIvCoin: ImageView

    private lateinit var mIvSend: ImageView

    private lateinit var mTvCurrentCount: TextView
    private lateinit var mTvCurrentCoin: TextView
    private lateinit var mIvArrows: ImageView
    private lateinit var mIvCount: ImageView

    private lateinit var mTvCurrentJungleStarCount: TextView
    private lateinit var mTvTotalJungleStarCount: TextView

    private lateinit var mGroupRecharge: Group
    private lateinit var mGroupSendBtn: Group
    private lateinit var mGroupCurrentCountBtn: Group

    private lateinit var mSVGA_glowworm: SVGAImageView
    private lateinit var mSVGA_bag: SVGAImageView
    private lateinit var mSVGA_OpenBag: SVGAImageView

    private lateinit var mCountSelectorContainer: LinearLayout
    private lateinit var mIvCount99: ImageView
    private lateinit var mIvCount66: ImageView
    private lateinit var mIvCount10: ImageView
    private lateinit var mIvCount1: ImageView
    private lateinit var mEtCustomCount: EditText


    private lateinit var mLogContainer: ConstraintLayout
    private lateinit var mIvCloseLog: ImageView
    private lateinit var mRvLog: RecyclerView
    private lateinit var mTvEmptyLayout: TextView

    private lateinit var mLogAdapter: HnLiveRoomLuckyBagLogAdapter

    private lateinit var mRuleContainer: ConstraintLayout
    private lateinit var mIvCloseRule: ImageView
    private lateinit var mRvGift: RecyclerView
    private lateinit var mRvGiftExchange: RecyclerView

    //当前选中的数量 默认为1
    private var mCurrentSelectedCount = 1

    //数量选择器是否打开的状态
    private var isOpenCountSelector = false

    private var mLuckyBagBiz: HnLuckyBagBiz? = null

    private var mTargetUserId = ""

    //是否是主播
    private var isHost: Boolean = false

    //规则链接
    private var mRuleUrl = ""

    private var mBagPrice: BigDecimal? = null
    private var mTotalPrice: BigDecimal? = null


    private lateinit var mRootView: ConstraintLayout
    override fun initView(rootView: View) {
        isHost = arguments!!.getBoolean(IS_HOST)
        mTargetUserId = arguments!!.getString(TARGET_USER_ID).toString()

        mRootView = rootView.findViewById(R.id.cl_root)
        mIvBg = rootView.findViewById(R.id.iv_bg)

        mIvTitle = rootView.findViewById(R.id.iv_lucky_bag_title)
        mTvAwardsTips = rootView.findViewById(R.id.tv_lucky_bag_awards_tips)
        mTvRule = rootView.findViewById(R.id.tv_lucky_bag_rule)
        mTvLog = rootView.findViewById(R.id.tv_lucky_bag_log)

        mTvCoin = rootView.findViewById(R.id.tv_coin)
        mIvCoin = rootView.findViewById(R.id.iv_coin)
        mTvRecharge = rootView.findViewById(R.id.tv_recharge)

        mIvSend = rootView.findViewById(R.id.iv_lucky_bag_send)

        mTvCurrentCount = rootView.findViewById(R.id.tv_current_count)
        mTvCurrentCoin = rootView.findViewById(R.id.tv_current_coin)
        mIvArrows = rootView.findViewById(R.id.iv_lucky_bag_arrows)
        mIvCount = rootView.findViewById(R.id.iv_lucky_bag_count)

        mCountSelectorContainer = rootView.findViewById(R.id.count_selector_container)
        mIvCount99 = rootView.findViewById(R.id.iv_count_99)
        mIvCount66 = rootView.findViewById(R.id.iv_count_66)
        mIvCount10 = rootView.findViewById(R.id.iv_count_10)
        mIvCount1 = rootView.findViewById(R.id.iv_count_1)
        mEtCustomCount = rootView.findViewById(R.id.et_count)

        mTvCurrentJungleStarCount = rootView.findViewById(R.id.tv_current_jungle_star_count)
        mTvTotalJungleStarCount = rootView.findViewById(R.id.tv_total_jungle_star_count)

        mGroupRecharge = rootView.findViewById(R.id.group_recharge)
        mGroupSendBtn = rootView.findViewById(R.id.group_send)
        mGroupCurrentCountBtn = rootView.findViewById(R.id.group_current_count)

        mSVGA_glowworm = rootView.findViewById(R.id.svga_glowworm)
        mSVGA_bag = rootView.findViewById(R.id.svga_bag)
        mSVGA_OpenBag = rootView.findViewById(R.id.svga_open_bag)

        mLogContainer = rootView.findViewById(R.id.log_container)
        mIvCloseLog = rootView.findViewById(R.id.iv_close_log)
        mRvLog = rootView.findViewById(R.id.rv_log_list)
        mTvEmptyLayout = rootView.findViewById(R.id.tv_empty_layout)
        mLogAdapter = HnLiveRoomLuckyBagLogAdapter(isHost)
        mRvLog.layoutManager = LinearLayoutManager(activity)
        mRvLog.hasFixedSize()
        mRvLog.adapter = mLogAdapter

        mRuleContainer = rootView.findViewById(R.id.rule_container)
        mIvCloseRule = rootView.findViewById(R.id.iv_close_rule)
        mRvGift = rootView.findViewById(R.id.rv_gift)
        mRvGiftExchange = rootView.findViewById(R.id.rv_gift_exchange)
        initRuleContainer()


        rootView.setOnClickListener {
            closeCountSelector()
        }

        initUi()
        initData()
        initListener()
    }

    override fun onStart() {
        super.onStart()
        //Dialog 去掉透明遮罩层「全透明」
//        dialog?.window?.setDimAmount(0f)
    }

    private var mGiftAdapter: CommRecyclerAdapter? = null
    private var mGiftExchangeAdapter: CommRecyclerAdapter? = null
    private var mPoolConfigData: List<HnLuckyBagConfigModel.PoolConfig> = mutableListOf()
    private var mExchangeConfigData: List<HnLuckyBagConfigModel.ExchangeConfig> = mutableListOf()
    private fun initRuleContainer() {
        mRvGift.layoutManager = LinearLayoutManager(context)
        mRvGift.setHasFixedSize(true)
        mGiftAdapter = object : CommRecyclerAdapter() {
            override fun getItemCount(): Int = mPoolConfigData.size

            @SuppressLint("SetTextI18n")
            override fun onBindView(holder: BaseViewHolder?, position: Int) {
                val tvGiftName = holder!!.itemView.findViewById<TextView>(R.id.tv_gift_name)
                val tvGiftCoin = holder!!.itemView.findViewById<TextView>(R.id.tv_gift_coin)
                val tvName = holder!!.itemView.findViewById<TextView>(R.id.tv_name)

                mPoolConfigData[position].apply {
                    tvName.text = "${rate}%"
                    tvGiftName.text = gift_name
                    tvGiftCoin.text = gift_coin
                }
            }

            override fun getLayoutID(position: Int): Int = R.layout.adapter_lucky_bag_gift_list
        }
        mRvGift.adapter = mGiftAdapter

        mRvGiftExchange.layoutManager = LinearLayoutManager(context)
        mRvGiftExchange.setHasFixedSize(true)
        mGiftExchangeAdapter = object : CommRecyclerAdapter() {
            override fun getItemCount(): Int = mExchangeConfigData.size

            @SuppressLint("SetTextI18n")
            override fun onBindView(holder: BaseViewHolder?, position: Int) {
                val tvGiftName = holder!!.itemView.findViewById<TextView>(R.id.tv_gift_name)
                val tvGiftCoin = holder!!.itemView.findViewById<TextView>(R.id.tv_gift_coin)
                val tvName = holder!!.itemView.findViewById<TextView>(R.id.tv_name)

                mExchangeConfigData[position].apply {
                    tvName.text = "${star_num}颗"
                    tvGiftName.text = gift_name
                    tvGiftCoin.text = gift_coin
                }
            }

            override fun getLayoutID(position: Int): Int = R.layout.adapter_lucky_bag_gift_list
        }
        mRvGiftExchange.adapter = mGiftExchangeAdapter
    }


    private fun initData() {
        mLuckyBagBiz = HnLuckyBagBiz()
        mLuckyBagBiz!!.setBaseRequestStateListener(this)
        mLuckyBagBiz!!.getLuckyBagConfig(true, false)
        mLuckyBagBiz!!.getLuckyBagLog(isHost)
    }

    @SuppressLint("SetTextI18n")
    private fun initUi() {
        if (context != null) {
            mTvCurrentCount.typeface =
                Typeface.createFromAsset(context!!.assets, "fonts/DIN_Alternate_Bold.ttf")
            mTvCurrentCoin.typeface =
                Typeface.createFromAsset(context!!.assets, "fonts/DIN_Alternate_Bold.ttf")
        }

        playGlowwormAnimation()
        playDefaultBagAnimation()
        loadOpenBagAnimation()
        if (isHost) {
            //主播视角
            mTvCurrentJungleStarCount.visibility = View.VISIBLE
            mTvTotalJungleStarCount.visibility = View.VISIBLE

            mGroupSendBtn.visibility = View.GONE
            mGroupRecharge.visibility = View.GONE
            mGroupCurrentCountBtn.visibility = View.GONE

            mTvAwardsTips.text = "每达36颗丛林之星自动清零，重新计算"
        } else {
            //用户视角
            mTvCurrentJungleStarCount.visibility = View.GONE
            mTvTotalJungleStarCount.visibility = View.GONE

            mGroupSendBtn.visibility = View.VISIBLE
            mGroupRecharge.visibility = View.VISIBLE
            mGroupCurrentCountBtn.visibility = View.VISIBLE

            mTvAwardsTips.text = "为心爱的主播开启福袋吧！"
        }
    }

    private fun initListener() {
        mTvRule.setOnClickListener(this)
        mTvLog.setOnClickListener(this)
        mIvSend.setOnClickListener(this)
        mTvRecharge.setOnClickListener(this)
        mIvArrows.setOnClickListener(this)
        mIvCount99.setOnClickListener(this)
        mIvCount66.setOnClickListener(this)
        mIvCount10.setOnClickListener(this)
        mIvCount1.setOnClickListener(this)
        mIvCloseLog.setOnClickListener(this)
        mIvCloseRule.setOnClickListener(this)

        mEtCustomCount.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
            }

            override fun afterTextChanged(editable: Editable?) {
                val countStr = editable.toString()
                if (countStr.isNotEmpty()) {
                    //数量限制
                    val count = countStr.toInt()
                    if (count > MAX_COUNT) {
                        HnToastUtils.showCenterToast("一次最多开启${MAX_COUNT}个福袋哦")
                        editable?.replace(0, countStr.length, MAX_COUNT.toString())
                    }
                }
                //实现刷新控件的数量
                val finalCountStr = editable.toString()
                var finalCount = 0
                if (finalCountStr.isNotEmpty()) {
                    finalCount = finalCountStr.toInt()
                }
                mTvCurrentCount.text = editable.toString()
                mCurrentSelectedCount = finalCount
                calculateCoin()
            }
        })

        //日志点击事件
        mLogAdapter.setOnItemChildClickListener { baseQuickAdapter: BaseQuickAdapter<*, *>, view: View, i: Int ->
            val data = mLogAdapter.getItem(i)
            if (view.id == R.id.fiv_user_head) {
                mOnClickUserHeadListener?.invoke(data.user_id)
            }
        }
    }

    /**
     * 播放蝴蝶背景SVGA动画
     */
    private fun playGlowwormAnimation() {
        loadSVGAFromAssets(mSVGA_glowworm, "luckybag/glowworm.svga", { videoItem: SVGAVideoEntity? ->
            mSVGA_glowworm.setVideoItem(videoItem)
            mSVGA_glowworm.startAnimation()
            null
        }) { null }
    }

    /**
     * 播放默认的福袋动画
     */
    private fun playDefaultBagAnimation() {
        val name = if (isHost) "default_star.svga" else "default_bag.svga"
        loadSVGAFromAssets(mSVGA_bag, "luckybag/${name}", { videoItem: SVGAVideoEntity? ->
            mSVGA_bag.setVideoItem(videoItem)
            mSVGA_bag.startAnimation()
            null
        }) { null }
    }

    /**
     * 加载开启福袋动画
     */
    private fun loadOpenBagAnimation() {
        loadSVGAFromAssets(mSVGA_OpenBag, "luckybag/open_bag.svga", { videoItem: SVGAVideoEntity? ->
            mSVGA_OpenBag.setVideoItem(videoItem)
            null
        }) { null }
    }

    /**
     * 播放开启福袋动画
     */
    private fun playOpenBagAnimation() {
        mSVGA_OpenBag.visibility = View.VISIBLE
        hideAllViews(mSVGA_OpenBag.id)
        mSVGA_OpenBag.startAnimation()
        mSVGA_OpenBag.callback = object : SVGACallback {
            override fun onPause() {
            }

            override fun onFinished() {
                dismissAllowingStateLoss()
            }

            override fun onRepeat() {
            }

            override fun onStep(frame: Int, percentage: Double) {
            }
        }
    }


    private fun hideAllViews(skipViewId: Int) {
        val count = mRootView.childCount
        for (index in 0 until count) {
            val view = mRootView.getChildAt(index)
            if (view.id != skipViewId) {
                view.visibility = View.GONE
            }
        }
    }

    override fun onClick(v: View) {
        if (v.id != R.id.iv_lucky_bag_arrows) {
            if (isOpenCountSelector) {
                closeCountSelector()
            }
        }
        when (v.id) {
            //关闭日志
            R.id.iv_close_log -> {
                closeLogLayout(mLogContainer)
            }
            //关闭规则
            R.id.iv_close_rule -> {
                closeLogLayout(mRuleContainer)
            }
            //规则
            R.id.tv_lucky_bag_rule -> {
                showLogLayout(mRuleContainer, R.drawable.icon_lucky_bag_rule_title)
            }
            //记录
            R.id.tv_lucky_bag_log -> {
                mLuckyBagBiz!!.getLuckyBagLog(isHost)
                showLogLayout(mLogContainer, R.drawable.icon_lucky_bag_log_title)
            }
            //发送
            R.id.iv_lucky_bag_send -> {
                closeAllLayout()
                if (HnUserControl.getInstance().isTouristUser) {
                    HnBindPhoneHintActivity.luncher(activity)
                    return
                }
                if (isRecharge()) {
                    toRecharge()
                } else {
                    mLuckyBagBiz!!.openLuckyBag(mTargetUserId, mCurrentSelectedCount.toString())
                }
            }
            //充值
            R.id.tv_recharge -> {
                mActivity.startActivity(Intent(mActivity, HnRechargeCoinActivity::class.java))
            }
            //箭头
            R.id.iv_lucky_bag_arrows -> {
                if (isOpenCountSelector) {
                    closeCountSelector()
                    return
                }
                openCountSelector()
            }
            //数量选择-99
            R.id.iv_count_99 -> {
                selectedCount(99)
            }
            //数量选择-66
            R.id.iv_count_66 -> {
                selectedCount(66)
            }
            //数量选择-10
            R.id.iv_count_10 -> {
                selectedCount(10)
            }
            //数量选择-1
            R.id.iv_count_1 -> {
                selectedCount(1)
            }
        }
    }

    private fun calculateCoin() {
        mTotalPrice = mBagPrice?.multiply(BigDecimal(mCurrentSelectedCount))
        if (mTotalPrice != null) {
            mTvCurrentCoin.text = mTotalPrice!!.toPlainString()
        }
    }

    /**
     * 是否需要充值
     */
    private fun isRecharge(): Boolean {
        if (mTotalPrice != null) {
            val userCoin: BigDecimal = BigDecimal(HnUserControl.getInstance().userCoin)
            return userCoin < mTotalPrice
        }
        return false;
    }

    private fun selectedCount(count: Int) {
        mTvCurrentCount.text = count.toString()
        mCurrentSelectedCount = count
        closeCountSelector()
        calculateCoin()
    }

    private fun openCountSelector() {
        isOpenCountSelector = true
        mCountSelectorContainer.visibility = View.VISIBLE
    }

    private fun closeCountSelector() {
        isOpenCountSelector = false
        mCountSelectorContainer.visibility = View.GONE
        val manager =
            mEtCustomCount.context.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
        manager.hideSoftInputFromWindow(mEtCustomCount.windowToken, 0)
    }

    private var mLogOpenAnimator: ObjectAnimator? = null
    private var mLogCloseAnimator: ObjectAnimator? = null
    private fun showLogLayout(container: View, resId: Int) {
        //防止布局打开，两个按钮事件穿透
        mTvRule.isEnabled = false
        mTvLog.isEnabled = false
        mIvTitle.setImageResource(resId)
        if (!isHost) {
            mGroupRecharge.visibility = View.GONE
        }
        if (mLogOpenAnimator != null) {
            mLogOpenAnimator!!.cancel()
            mLogOpenAnimator = null
        }
        val height = container.height
        val animator = ObjectAnimator.ofFloat(container, "translationY", height.toFloat(), 0f)
//        animator.interpolator = LinearInterpolator()
        animator.addListener(object : AnimatorListenerAdapter() {
            override fun onAnimationStart(animation: Animator?) {
                container.visibility = View.VISIBLE
            }
        })
        animator.start()
        mLogOpenAnimator = animator
    }

    private fun closeAllLayout() {
        closeLogLayout(mLogContainer)
        closeLogLayout(mRuleContainer)
    }

    private fun closeLogLayout(container: View) {
        mTvRule.isEnabled = true
        mTvLog.isEnabled = true
        mIvTitle.setImageResource(R.drawable.icon_lucky_bag_title)
        if (!isHost) {
            mGroupRecharge.visibility = View.VISIBLE
        }
        if (mLogCloseAnimator != null) {
            mLogCloseAnimator!!.cancel()
            mLogCloseAnimator = null
        }
        val height = container.height
        val animator = ObjectAnimator.ofFloat(container, "translationY", 0f, height.toFloat())
//        animator.interpolator = LinearInterpolator()
        animator.addListener(object : AnimatorListenerAdapter() {
            override fun onAnimationEnd(animation: Animator?) {
                container.visibility = View.INVISIBLE
            }
        })
        animator.start()
        mLogCloseAnimator = animator
    }

    override fun onResume() {
        super.onResume()
        mTvCoin.text = HnUserControl.getInstance().userCoin
    }

    override fun requesting() {
        showDoing("", null)
    }

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (mLuckyBagBiz == null) {
            return
        }
        done()
        if (mLuckyBagBiz!!.OPEN_LUCKY_BAG == type) {
            val model = obj as HnLuckyBagOpenModel
            //更新金币
            HnUserControl.getInstance().userCoin = model.d.user_coin
            mTvCoin.text = HnUserControl.getInstance().userCoin
            //开启福袋成功
            playOpenBagAnimation()
        } else if (mLuckyBagBiz!!.OPEN_LUCKY_BAG_LOG == type) {
            //获取日志成功
            val model = obj as HnLiveRoomLuckyBagLogModel
            if (model.d != null && model.d.list != null) {
                mLogAdapter.setList(model.d.list)
//                mRvLog.scrollToPosition(0)
                if (model.d.list.size > 0) {
                    mTvEmptyLayout.visibility = View.GONE
                } else {
                    mTvEmptyLayout.visibility = View.VISIBLE
                }
            } else {
                mTvEmptyLayout.visibility = View.VISIBLE
            }
        } else if (mLuckyBagBiz!!.OPEN_LUCKY_BAG_CONFIG == type) {
            //获取配置成功
            val model = obj as HnLuckyBagConfigModel
            mPoolConfigData = model.d!!.pool_conf
            mExchangeConfigData = model.d!!.exchange_conf
            mGiftAdapter!!.notifyDataSetChanged()
            mGiftExchangeAdapter!!.notifyDataSetChanged()


            mRuleUrl = model.d.rule_url
            if (TextUtils.isEmpty(model.d.bag_price)) {
                model.d.bag_price = "0"
            }
            mBagPrice = BigDecimal(model.d.bag_price)
            mTvCurrentJungleStarCount.text = "当前拥有${model.d.jungle_star_num}颗"
            if (model.d != null) {
                mTvTotalJungleStarCount.text = getTotalJungleStarCountStr(model.d.total_star_num)
            }
            calculateCoin()
        }
    }

    private fun getTotalJungleStarCountStr(starCount: String): SpannableString {
        var count = "0"
        if (!TextUtils.isEmpty(starCount)) {
            count = starCount
        }
        val completeString = "已累计获得${count}颗丛林之星"
        val sp = SpannableString(completeString)
        val startIndex = completeString.indexOf(count)
        val endIndex = startIndex + count.length
        sp.setSpan(
            ForegroundColorSpan(Color.parseColor("#F46F07")),
            startIndex,
            endIndex,
            SpannableString.SPAN_EXCLUSIVE_EXCLUSIVE
        )
        return sp
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (HnServiceErrorUtil.USER_COIN_NOT_ENOUGH == code) {
            toRecharge(msg)
        } else {
            HnToastUtils.showCenterToast(msg)
        }
        done()
    }

    private fun toRecharge(msg: String? = null) {
        CommDialog.newInstance(mActivity)
            .setClickListen(object : CommDialog.TwoSelDialog {
                override fun leftClick() {}
                override fun rightClick() {
                    mActivity.startActivity(
                        Intent(
                            mActivity,
                            HnRechargeCoinActivity::class.java
                        )
                    )
                }
            }).setCanceledOnOutside(false)
            .setContent(
                HnServiceErrorUtil.getUserCoinNotEnoughDialogContent(
                    HnServiceErrorUtil.USER_COIN_NOT_ENOUGH,
                    msg,
                    String.format(
                        HnUiUtils.getString(R.string.user_coin_not_send_gift_to_recharge),
                        HnAppConfigUtil.getmConfihBean().coin_name
                    )
                )
            )
            .setRightText(HnUiUtils.getString(R.string.go_to_recharge)).showDialog()
    }

    private var mOnClickUserHeadListener: ((String) -> Unit)? = null
    fun setOnClickUserHeadListener(listener: (userId: String) -> Unit): HnLiveRoomLuckyBagDialog {
        mOnClickUserHeadListener = listener
        return this
    }

    override fun getBottomDialogTheme(): Int {
        return R.style.LuckyBagBottomDialog
    }

    override fun onDestroyView() {
        super.onDestroyView()
        if (mSVGA_glowworm != null) {
            mSVGA_glowworm.stopAnimation()
            mSVGA_glowworm.clear()
        }

        if (mSVGA_bag != null) {
            mSVGA_bag.stopAnimation()
            mSVGA_bag.clear()
        }

        if (mSVGA_OpenBag != null) {
            mSVGA_OpenBag.stopAnimation()
            mSVGA_OpenBag.clear()
        }
    }
}
