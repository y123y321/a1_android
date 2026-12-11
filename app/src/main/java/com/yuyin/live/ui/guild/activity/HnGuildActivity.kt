package com.yuyin.live.ui.guild.activity

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.text.method.ScrollingMovementMethod
import android.widget.ImageView
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.FragmentPagerAdapter
import com.hn.library.base.BaseActivity
import com.hn.library.base.BaseFragment
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.config.HnUrl
import com.hn.library.control.HnUserControl
import com.hn.library.dialog.CommDialog
import com.hn.library.dialog.HnTipDialog
import com.hn.library.dialog.TxBaseDialogCallBack
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.Width_Size_Max
import com.hn.library.fresco.setControllerDefUrl
import com.hn.library.livedatabus.BusConstant
import com.hn.library.livedatabus.LiveDataBus
import com.hn.library.utils.HnDateUtils
import com.reslibrarytwo.bean.HnTabCateBean
import com.reslibrarytwo.model.HnGuildDetailModel
import com.yuyin.live.R
import com.yuyin.live.ui.bindphone.activity.HnBindPhoneHintActivity
import com.yuyin.live.ui.setting.activity.HnRealNameActivity
import com.yuyin.live.ui.setting.activity.HnRealNameStateActivity
import com.yuyin.live.biz.HnGuildBiz
import com.hn.library.ext.*
import com.yuyin.live.ui.account.dailog.HnWithdrawErrorDialog
import com.yuyin.live.ui.guild.dialog.HnGuildJoinRuleDialog
import com.yuyin.live.ui.guild.fragment.HnGuildChildFragment
import com.yuyin.live.widget.HnCollapsingToolbarLayout
import com.yuyin.live.widget.NestedViewPager

/**
 * @Author: weijun
 * @Date: 2022/1/12 10:52
 * @Description:
 *
 * 我的公会
 */
class HnGuildActivity : BaseActivity() {

    private val mIvHead by viewId<FrescoImageView>(this, R.id.mIvHead)
    private val ctlRoot by viewId<HnCollapsingToolbarLayout>(this, R.id.ctlRoot)
    private val nsvBottom by viewId<NestedViewPager>(this, R.id.nvp)
    private val tvApplyGone by viewId<TextView>(this, R.id.tvApplyGone)
    private val mIvRank by viewId<FrescoImageView>(this, R.id.mIvRank)
    private val tvNmae by viewId<TextView>(this, R.id.tvNmae)
    private val tvCreateTime by viewId<TextView>(this, R.id.tvCreateTime)
    private val tvGuildSays by viewId<TextView>(this, R.id.tvGuildSays)
    private val mBiz by lazy(LazyThreadSafetyMode.NONE) { HnGuildBiz() }
    override fun getContentViewId(): Int = R.layout.activity_guild

    override fun onCreateNew(savedInstanceState: Bundle?) {
        LiveDataBus.with<String>(BusConstant.Setting.GUILD_EXIT).postStickData("-9999")
        LiveDataBus.with<String>(BusConstant.Setting.GUILD_REFRESH).postStickData("-9999")
        setShowTitleBar(true)
        setShowBack(true)
        setTitle((R.string.guild_detail))
        setSubLeftDrawable(R.drawable.icon_guild_home_join_white)


        initVp()
        initListener()
    }

    private fun initVp() {
        nsvBottom.adapter = PagerAdapter(
            supportFragmentManager,
            arrayListOf(HnGuildChildFragment()),
            arrayListOf(HnTabCateBean(mId, ""))
        )
    }

    private fun initListener() {
        mSubtitle.onClick { HnGuildMessageActivity.start(this) }
        mIvRank.onClick { HnGuildRankActivity.start(this); }
        tvGuildSays.movementMethod = ScrollingMovementMethod.getInstance()
        ctlRoot.setOnScrimsListener(object : HnCollapsingToolbarLayout.OnScrimsListener {
            override fun onScrimsStateChange(layout: HnCollapsingToolbarLayout?, shown: Boolean) {
            }
        })
    }

    fun updateGuildInfo(model: HnGuildDetailModel.DBean) {
        model.apply {
            with(tvApplyGone) {
                when (apply_for_status) {
                    "no_join" -> {
                        text = "申请签约"
                        background = getResDrawable(R.drawable.shape_main_max)
                        visible(true)
                        onClick {
                            if (!HnUserControl.getInstance().isHavePhone) {
                                HnBindPhoneHintActivity.luncher(this@HnGuildActivity, "请先绑定手机号")
                                return@onClick
                            }
                            if (HnUserControl.getInstance().isUserHaveOrganization) {
                                "当前已有公会".toast()
                                return@onClick
                            }
                            if (!HnUserControl.getInstance().isCertificationPass) {
                                if ("R" == HnUserControl.getInstance().certificationState ||
                                    "C" == HnUserControl.getInstance().certificationState
                                ) {
                                    HnRealNameStateActivity.luncher(this@HnGuildActivity);
                                } else {
                                    CommDialog.newInstance(this@HnGuildActivity)
                                        .setClickTwoListener(object : CommDialog.TwoSelDialog {
                                            override fun leftClick() {
                                            }

                                            override fun rightClick() {
                                                HnRealNameActivity.luncher(
                                                    this@HnGuildActivity,
                                                    false
                                                );

                                            }
                                        })
                                        .setContent("申请签约公会需通过实名认证")
                                        .setRightText(R.string.to_certification).showDialog()

                                }
                                return@onClick;
                            }

                            HnGuildJoinRuleDialog.newInstance(HnUrl.JOIN_ORG_HINT_URL)
                                .setCallBack { _, _, _ ->
                                    mBiz.applyJoin(
                                        organization_id,
                                        object : BaseRequestStateListener {
                                            override fun requesting() {}
                                            override fun requestSuccess(
                                                type: String?,
                                                response: String?,
                                                obj: Any?
                                            ) {
                                                if (isFinishing) {
                                                    return
                                                }
                                                setTipDialog(
                                                    "申请成功，等待审核",
                                                    HnTipDialog.Builder.ICON_TYPE_SUCCESS
                                                ) {
                                                    if (isFinishing) {
                                                        return@setTipDialog
                                                    }
                                                    finish()
                                                }


                                            }

                                            override fun requestFail(
                                                type: String?,
                                                code: Int,
                                                msg: String?
                                            ) {
                                                if (isFinishing) {
                                                    return
                                                }
                                                msg?.toast()
                                            }
                                        })
                                }.show(supportFragmentManager)

                        }
                    }
                    "joined_other" -> {
                        visible(false)
                    }
                    "joined" -> {
                        visible(false)
                    }
                    "checking" -> {
                        background = getResDrawable(R.drawable.shape_main_max_t50)
                        visible(true)
                        text = "审核中"
                    }
                    else -> {
                        visible(false)
                    }
                }
            }
            mIvHead.setControllerDefUrl(organization_cover, Width_Size_Max)
            tvNmae.text = "$organization_name"
            if (HnUserControl.getInstance().isMe(organization_user_id)) {
                tvNmae.onClick {
                    HnGuildEditActivity.start(
                        this@HnGuildActivity,
                        organization_name,
                        organization_cover,
                        organization_manifesto
                    )
                }
                tvNmae.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.icon_guild_edit, 0)
            } else {
                tvNmae.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0)
            }
            title = "$organization_name"
            if (organization_manifesto.isNullOrEmpty()) {
                tvGuildSays.text = "这里暂时还没有宣言哦～"
            } else {
                tvGuildSays.text = "$organization_manifesto"
            }
            try {
                val time = HnDateUtils.getDateTimeYear(organization_create_time.toLong() * 1000)
                tvCreateTime.text = "$time 创建"
            } catch (e: Exception) {
                e.printStackTrace()
                tvCreateTime.text = ""
            }
            setShowSubTitle(HnUserControl.getInstance().isMe(organization_user_id) || isAdmin)

        }
    }

    override fun getInitData() {}

    private val mId by intent(PARAM_ID) { "" }

    companion object {
        private const val PARAM_ID = "PARAM_ID"
        fun start(context: Activity, organization_id: String) {
            context.startActivity<HnGuildActivity>(PARAM_ID to organization_id)
        }
    }
}

internal class PagerAdapter(
    fm: FragmentManager,
    val mFragments: ArrayList<BaseFragment>,
    val mTitles: ArrayList<HnTabCateBean>
) : FragmentPagerAdapter(fm) {

    override fun getCount(): Int {
        return mTitles.size
    }

    override fun getPageTitle(position: Int): CharSequence? {
        return mTitles[position].name
    }

    override fun getItem(position: Int): Fragment {
        val fragment: Fragment = mFragments[position]
        fragment.arguments = Bundle().apply {
            putString("roomId", mTitles[position].id)
        }
        return fragment
    }
}