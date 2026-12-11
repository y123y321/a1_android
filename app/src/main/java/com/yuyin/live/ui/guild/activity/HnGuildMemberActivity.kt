package com.yuyin.live.ui.guild.activity

import android.app.Activity
import android.os.Bundle
import android.text.TextUtils
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.base.BaseActivity
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.config.HnConstants
import com.hn.library.control.HnAppConfigUtil
import com.hn.library.control.HnUserControl
import com.hn.library.dialog.CommDialog
import com.hn.library.dialog.HnTipDialog
import com.hn.library.ext.*
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerDefUrl
import com.hn.library.utils.HnColorfulNicknameUtil
import com.hn.library.livedatabus.BusConstant
import com.hn.library.livedatabus.LiveDataBus
import com.hn.library.loadstate.HnLoadingLayout
import com.hn.library.pop.SmartPopupWindow
import com.hn.library.recycler.HnLinearLayoutManager
import com.hn.library.view.edit.HnEditText
import com.hn.library.writelog.HnWriteLogSDCard
import com.jakewharton.rxbinding2.widget.RxTextView
import com.reslibrarytwo.model.HnGuildDetailModel
import com.yuyin.live.R
import com.yuyin.live.biz.HnGuildBiz
import com.yuyin.live.ui.guild.dialog.HnGuildMemberManageDialog
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity
import io.reactivex.android.schedulers.AndroidSchedulers
import java.util.concurrent.TimeUnit

/**
 * @Author: weijun
 * @Date: 2022/1/12 14:58
 * @Description:
 */
class HnGuildMemberActivity : BaseActivity(), BaseRequestStateListener {
    //退出工会是否需要支付钻石
    private var mAllData: ArrayList<HnGuildDetailModel.DBean.OrganizationUserListBean> =
        arrayListOf();
    private var mSearchData: ArrayList<HnGuildDetailModel.DBean.OrganizationUserListBean> =
        arrayListOf();
    private var exitNeedPay = 0
    private var exitDayDesc = ""
    private var exitNeedExplain = ""
    private var mOrganizationId = ""
    private val mEtSearch: HnEditText by viewId(this, R.id.mEtSearch)
    private val mRlSearch: RelativeLayout by viewId(this, R.id.mRlSearch)
    private val loadingLayout: HnLoadingLayout by viewId(this, R.id.loadingLayout)
    private val mTvCancel: TextView by viewId(this, R.id.mTvCancel)
    private val rvMember: RecyclerView by viewId(this, R.id.rvMember)
    private lateinit var manageDialog:HnGuildMemberManageDialog
    private var isShowAdminRole = ""
    private val mAdapter by lazy(LazyThreadSafetyMode.NONE) {
        HnGuildMemberAdapter().apply {
            setOnItemChildClickListener { adapter, view, position ->
                takeIf { position < 0 || position >= getDefItemCount() }?.run { return@setOnItemChildClickListener }
                when (view.id) {
//                    R.id.mTvSetAdmin -> {
//                        CommDialog.newInstance(this@HnGuildMemberActivity)
//                            .setContent(if (getItem(position).isAdmin) "是否取消该成员管理员？" else "是否设置该成员为管理员？")
//                            .setClickTwoListener(object : CommDialog.TwoSelDialog {
//                                override fun leftClick() {}
//                                override fun rightClick() {
//                                    showDoing("", null)
//                                    mBiz.setAndCancelAdmin(
//                                        mOrganizationId,
//                                        getItem(position).user_id,
//                                        position,
//                                        getItem(position).isAdmin
//                                    )
//                                }
//                            })
//                            .showDialog()
//
//                    }
//                    R.id.tvRemove -> {
//                        CommDialog.newInstance(this@HnGuildMemberActivity)
//                            .setContent("是否将该成员移出公会？")
//                            .setClickTwoListener(object : CommDialog.TwoSelDialog {
//                                override fun leftClick() {}
//                                override fun rightClick() {
//                                    showDoing("", null)
//                                    mBiz.remove(getItem(position).user_id, position)
//                                }
//                            })
//                            .showDialog()
//                    }
                    R.id.mIvHead -> HnUserHomeActivity.luncher(
                        this@HnGuildMemberActivity,
                        getItem(position).user_id
                    )
                    R.id.mTvAdminNew ->{
                        manageDialog = HnGuildMemberManageDialog.newInstance(
                            getItem(position).isAdmin,
                            getItem(position).user_nickname,
                            getItem(position).user_colorful_nickname,
                            getItem(position).isRedEnvelopeRight,
                            isShowAdminRole,
                            getItem(position).is_show_red_envelope_role
                        )
                        if(manageDialog != null){
                            manageDialog.setOnClickListener(object: HnGuildMemberManageDialog.OnClickListener {
                                override fun setAdminOrCancel() {
                                    popMemberAdminDialog(getItem(position).isAdmin,  getItem(position).user_id,position)
                                }

                                override fun setRedEnvelopeOrCancel() {
                                    setGuildMemberRedRights(mOrganizationId,getItem(position).user_id,getItem(position).isRedEnvelopeRight,position)
                                }

                                override fun removeClick() {
                                    popRemoveMemberDialog(getItem(position).user_id,position)
                                }
                            })
                            manageDialog.show(supportFragmentManager,"")
                        }
                    }
                }
            }
        }
    }
    private val tvExitGuild by viewId<TextView>(this, R.id.tvExitGuild)
    private val mBiz by lazy(LazyThreadSafetyMode.NONE) { HnGuildBiz().apply { setListener(this@HnGuildMemberActivity) } }

    private var mIdentityManager = false

    override fun getContentViewId(): Int = R.layout.activity_guild_member

    private val mPopForceQuitGuild by lazy {
        SmartPopupWindow.Builder
            .build(this, View.inflate(this, R.layout.pop_force_quit_the_guild, null)?.apply {
                initView(
                    findViewById<TextView>(R.id.mTvExitDesc),
                    findViewById<TextView>(R.id.mTvExitCoin),
                    findViewById<TextView>(R.id.mTvUserCoin)
                )
                onViewClickEvent(
                    findViewById<TextView>(R.id.mTvDetermine),
                    findViewById<TextView>(R.id.mIvCancel)
                )
            })
            .setAlpha(0.5f)
            .setSize(windowManager.defaultDisplay.width, ViewGroup.LayoutParams.WRAP_CONTENT)
            .setOutsideTouchDismiss(true)
            .setAnimationStyle(R.style.AnimBottom)
            .createPopupWindow()
    }

    private fun initView(vararg viewIds: TextView) {
        viewIds.forEach {
            if (R.id.mTvExitDesc == it.id) {
                it.text = exitNeedExplain
            } else if (R.id.mTvUserCoin == it.id) {
                it.text = String.format(
                    getString(R.string.this_now_coin_num),
                    HnUserControl.getInstance().userCoin,
                    HnAppConfigUtil.getCoinName()
                )
            } else if (R.id.mTvExitCoin == it.id) {
                it.text = exitNeedPay.toString()
            }
        }
    }

    private fun onViewClickEvent(vararg viewIds: View) {
        viewIds.forEach { view ->
            view.onClick {
                mPopForceQuitGuild.dismiss()
                when (view.id) {
                    R.id.mTvDetermine -> {
                        CommDialog.newInstance(this)
                            .setClickTwoListener(object : CommDialog.TwoSelDialog {
                                override fun leftClick() {
                                }

                                override fun rightClick() {
                                    mBiz.exit()
                                }
                            }).setContent("是否确定退出该公会").showDialog()
                    }
                    R.id.mIvCancel -> {
                    }
                }
            }
        }
    }


    override fun onCreateNew(savedInstanceState: Bundle?) {
        setMainColorTitleBar()
        setShowBack(true)
        setShowSubTitle(mIdentityManager)
        loadingLayout.setLoadViewState(HnLoadingLayout.Loading, loadingLayout)
        title = "公会成员"
        tvExitGuild.onClick {
            if (!TextUtils.isEmpty(exitDayDesc)) {
                CommDialog.newInstance(this)
                    .setContent(exitDayDesc)
                    .setClickOneListener { }
                    .showDialog()
            } else if (exitNeedPay > 0) {

                mPopForceQuitGuild.showAtLocation(tvExitGuild, Gravity.BOTTOM, 0, 0)
            } else {
                CommDialog.newInstance(this)
                    .setContent("是否确认退出公会？")
                    .setClickTwoListener(object : CommDialog.TwoSelDialog {
                        override fun leftClick() {}
                        override fun rightClick() {
                            mBiz.exit()
                        }
                    })
                    .showDialog()
            }
        }
        mTvCancel.onClick {
            mEtSearch.setText("")
        }
        initRv()

        RxTextView.textChanges(mEtSearch)
            .debounce(300, TimeUnit.MILLISECONDS)
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe { charSequence ->
                if (mAllData.isEmpty()) return@subscribe
                if (TextUtils.isEmpty(charSequence) || TextUtils.isEmpty(charSequence.trim())) {
                    mAdapter.setList(mAllData)
                } else {
                    mSearchData.clear()
                    for (c in mAllData) {
                        if (c.user_nickname.contains(charSequence) || c.user_number.equals(
                                charSequence.trim().toString()
                            )
                        ) {
                            mSearchData.add(c)
                        }
                    }
                    mAdapter.setList(mSearchData)
                }


            }

    }

    private fun initRv() {
        rvMember.apply {
            layoutManager =
                HnLinearLayoutManager(this@HnGuildMemberActivity)
            adapter = mAdapter
        }
    }

    override fun getInitData() {
        HnUserControl.getInstance().userInfo?.let {
            mBiz.getGuildDetail(it.user_organization_id)
        }
//        mBiz.getGuildDetail(HnUserControl.getInstance().userInfo.user_organization_id)

//        if (HnUserControl.getInstance().isUserHaveOrganization
//                && HnUserControl.getInstance().userInfo != null
//                && !TextUtils.isEmpty(HnUserControl.getInstance().userInfo.user_organization_id)
//                && "0" != HnUserControl.getInstance().userInfo.user_organization_id) {
//
//        } else {
//            finish()
//        }
    }

    override fun requesting() {}

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (isFinishing) {
            return
        }
        done()
        when (type) {
            mBiz.GuildDetail -> {
                (obj as? HnGuildDetailModel)?.d?.apply {
                    mOrganizationId = organization_id ?: ""
                    exitNeedPay = exit_pay_coin
                    isShowAdminRole = is_show_admin_role ?: ""
                    if (!TextUtils.isEmpty(exit_day_desc)) {
                        exitDayDesc = exit_day_desc
                    }
                    if (exit_pay_coin > 0) {
                        exitNeedExplain = exit_desc
                    }
                    mAllData.clear()
                    if (organization_user_list != null && organization_user_list.isNotEmpty()) {
                        mAllData.addAll(organization_user_list)
                        mAdapter.setList(organization_user_list)
                    }
                    if (HnUserControl.getInstance().isMe(organization_user_id)) {
                        mRlSearch.visible(true)
                        tvExitGuild.visible(false)
                        ///新的UI暂时不需要展示subtitle
                        mSubtitle?.apply {
                            visible(false)
                            setTextColor(getResColor(R.color.comm_text_color_main))
                            text = "管理"
                            onClick {
                                mIdentityManager = !mIdentityManager
                                text = if (mIdentityManager) "完成" else "管理"
                                mAdapter.mIdentityManager = mIdentityManager
                                mAdapter.notifyDataSetChanged()
                            }
                        }
                    } else {
                        mRlSearch.visible(false)
                        tvExitGuild.visible(true)

                    }

                }
                if (mAdapter.data.isEmpty()) {
                    loadingLayout.setLoadViewState(HnLoadingLayout.Empty, loadingLayout)
                } else {
                    loadingLayout.setLoadViewState(HnLoadingLayout.Success, loadingLayout)
                }
            }
            mBiz.GuildExit -> {
                try {
                    HnUserControl.getInstance().userInfo.user_organization_id = "0"
                } catch (e: Exception) {

                }
                LiveDataBus.with<String>(BusConstant.Setting.GUILD_EXIT).postStickData("0")
                setTipDialog("支付成功，已退出公会", HnTipDialog.Builder.ICON_TYPE_SUCCESS) {
                    if (isFinishing) return@setTipDialog
                    finish()
                }


            }
            mBiz.GuildRMOVE -> {
                response?.toInt()?.let { pos ->
                    if (pos >= 0 && pos < mAdapter.getDefItemCount()) {
                        for (c in mAllData) {
                            if (c.user_id.equals(mAdapter.getItem(pos).user_id)) {
                                mAllData.remove(c)
                                break
                            }
                        }
                        mAdapter.removeAt(pos)
                    }
                    manageDialog?.dismiss()
                }
            }
            mBiz.GuildSetAdmin -> {
                response?.toInt()?.let { pos ->
                    if (pos >= 0 && pos < mAdapter.getDefItemCount()) {
                        mAdapter.getItem(pos).setAdminState("Y" == obj)
                        for (c in mAllData) {
                            if (c.user_id.equals(mAdapter.getItem(pos).user_id)) {
                                c.setAdminState("Y" == obj)
                                break
                            }
                        }
                        mAdapter.notifyItemChanged(pos)
                        manageDialog?.updateData(mAdapter.getItem(pos))
                        manageDialog?.dismiss()
                    }

                }
            }
            mBiz.GuildRedEnvelope -> {
                response?.toInt()?.let { pos ->
                    if (pos >= 0 && pos < mAdapter.getDefItemCount()) {
                        for (c in mAllData) {
                            if (c.user_id.equals(mAdapter.getItem(pos).user_id)) {
                                c.organization_red_envelope_flag = obj as String
                                break
                            }
                        }
                        mAdapter.notifyItemChanged(pos)
                        manageDialog?.updateData(mAdapter.getItem(pos))
                        manageDialog?.dismiss()
                    }
                }
            }
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (isFinishing) {
            return
        }
        done()
        when (type) {
            mBiz.GuildDetail -> {
                loadingLayout.setLoadViewState(HnLoadingLayout.Empty, loadingLayout)
            }
        }
//        msg?.toast()
        msg?.let {
            if (it == "-1") return@let
            CommDialog.newInstance(this)
                .setContent(msg)
                .setTitleShow(false)
                .setRightText(R.string.i_know)
                .setClickListen {}.showDialog()
        }
    }

    fun popRemoveMemberDialog(to_user_id:String , pos:Int){
        CommDialog.newInstance(this@HnGuildMemberActivity)
            .setContent("是否将该成员移出公会？")
            .setClickTwoListener(object : CommDialog.TwoSelDialog {
                override fun leftClick() {}
                override fun rightClick() {
                    showDoing("", null)
                    mBiz.remove(to_user_id, pos)
                }
            })
            .showDialog()
    }

    fun popMemberAdminDialog(isAdmin:Boolean,user_id:String,pos:Int){
        CommDialog.newInstance(this@HnGuildMemberActivity)
            .setContent(if (isAdmin) "是否取消该成员管理员？" else "是否设置该成员为管理员？")
            .setClickTwoListener(object : CommDialog.TwoSelDialog {
                override fun leftClick() {}
                override fun rightClick() {
                    showDoing("", null)
                    mBiz.setAndCancelAdmin(
                        mOrganizationId,
                        user_id,
                        pos,
                        isAdmin
                    )
                }
            })
            .showDialog()
    }


    fun setGuildMemberRedRights(mOrganizationId:String,user_id:String, isRedEnvelopeRight:Boolean, pos:Int){
        var redEnvelopeFlag:String =
            if(isRedEnvelopeRight)
                "0"
            else
                "1"
        mBiz.setGuildMemberRedRights(
            mOrganizationId,
            user_id,
            redEnvelopeFlag,
            pos
        )
    }



    companion object {
        fun start(context: Activity) {
            context.startActivity<HnGuildMemberActivity>()
        }
    }

}

class HnGuildMemberAdapter() :
    BaseQuickAdapter<HnGuildDetailModel.DBean.OrganizationUserListBean, BaseViewHolder>(R.layout.adapter_guild_member) {

    init {
        addChildClickViewIds(R.id.mTvAdminNew, R.id.mIvHead)
    }

    var mIdentityManager = false
    public override fun getDefItemCount(): Int {
        return super.getDefItemCount()
    }

    override fun convert(
        holder: BaseViewHolder,
        item: HnGuildDetailModel.DBean.OrganizationUserListBean
    ) {
        holder.apply {
            item.apply {
                ///如果不是公会长就需要展示管理按钮
                if ("Y" != is_leader) {
                    if("Y".equals(enable_admin, ignoreCase = true)){
                        setGone(R.id.mTvAdminNew, false)
                    }else{
                        setGone(R.id.mTvAdminNew, true)
                    }

                } else {
                    ///如果是公会长不需要展示管理按钮
                    setGone(R.id.mTvAdminNew, true)
                }
                if (isAdmin) {
//                    setText(R.id.mTvSetAdmin, R.string.cancel_admin)
                    setGone(R.id.mTvAdmin, false)
                } else {
//                    setText(R.id.mTvSetAdmin, R.string.set_admin)
                    setGone(R.id.mTvAdmin, true)
                }
                if(isRedEnvelopeRight){
                    setGone(R.id.mIvRedRight, false)
                }else{
                    setGone(R.id.mIvRedRight, true)
                }
                getView<FrescoImageView>(R.id.mIvHead).setControllerDefUrl(user_avatar)
//                getView<TextView>(R.id.mTvSetAdmin).isSelected = isAdmin
                with(getView<TextView>(R.id.tvname)) {
                    text = HnColorfulNicknameUtil.buildNickname(user_nickname, user_colorful_nickname)
                    setCompoundDrawablesWithIntrinsicBounds(
                        0,
                        0,
                        if (HnConstants.BOY == user_gender) R.drawable.icon_boy_single_community else R.drawable.icon_gril_single_cummunity,
                        0
                    )
                }
                setGone(R.id.tvGuildLeader, "Y" != is_leader)
                setText(R.id.tvid, "ID:$user_number")
            }
        }
    }


}
