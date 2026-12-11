package com.yuyin.live.ui.relationship

import android.os.Bundle
import android.text.TextUtils
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.loadstate.HnLoadingLayout
import com.yuyin.live.R
import com.yuyin.live.ui.web.HnWebActivity
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity
import com.yuyin.live.biz.HnRelationShipBiz
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.hn.library.ext.onClick
import com.hn.library.ext.toast
import com.hn.library.ext.visible
import com.yuyin.live.ui.relationship.adapter.HnRelationShipMyHaveAdapter
import com.yuyin.live.ui.relationship.model.HnRelationShipListModel

/**
 * @Author: weijun
 * @Date: 2021/10/13 16:54
 * @Description:
 */
class HnRelationShipHisDialog : BaseDialogFragment,BaseRequestStateListener {

    constructor()
    constructor(dialogBuilder: DialogBuilder?) : super(dialogBuilder)

    private val mAdapter by lazy(LazyThreadSafetyMode.NONE) {
        HnRelationShipMyHaveAdapter().apply {
            setListener {
                onUserHeaderClickFun { mActivity?.let { act -> HnUserHomeActivity.luncher(act, it) } }
                onItemClickFun { listBean, _ ->
                    if (!TextUtils.isEmpty(space_url)) {
                        HnWebActivity.luncher(mActivity, "", space_url + listBean.user_intimacy_id, HnWebActivity.Banner)
                    }
                }
                onReduceClickFun { _, _ -> }
            }
        }
    }

    private val mBiz by lazy(LazyThreadSafetyMode.NONE) { HnRelationShipBiz().apply { setListener(this@HnRelationShipHisDialog) } }
    private lateinit var loadingLayout:HnLoadingLayout
    private lateinit var tvConfirm:TextView
    private val mUserId by lazy(LazyThreadSafetyMode.NONE) {
        arguments?.getString(PARAM_USER_ID, "") ?: ""
    }
    private val mUserHeader by lazy(LazyThreadSafetyMode.NONE) {
        arguments?.getString(PARAM_USER_HEADER, "") ?: ""
    }
    private val mUserName by lazy(LazyThreadSafetyMode.NONE) {
        arguments?.getString(PARAM_USER_NAME, "") ?: ""
    }
    private val space_url by lazy(LazyThreadSafetyMode.NONE) {
        arguments?.getString(PARAM_SPACE_URL, "") ?: ""
    }
    private var playInstructions = ""

    override fun initView(rootView: View?) {
        mActivity?.let { act ->
            rootView?.apply {
                loadingLayout = findViewById(R.id.loadingLayout)
                loadingLayout.setLoadViewState(HnLoadingLayout.Loading, loadingLayout)
                findViewById<ImageView>(R.id.ivBack)?.onClick { dismissAllowingStateLoss() }
                findViewById<ImageView>(R.id.ivQuestion)?.onClick { if (!TextUtils.isEmpty(playInstructions)) HnWebActivity.luncher(act, "", playInstructions, HnWebActivity.Banner) }
                findViewById<RecyclerView>(R.id.rv)?.apply {
                    layoutManager = GridLayoutManager(act, 3)
                    adapter = mAdapter
                }
                tvConfirm = findViewById(R.id.tvConfirm)
                mBiz.getRelationShipList(mUserId, false)
            }
        }
    }

    companion object{

        private const val PARAM_USER_ID = "PARAM_USER_ID"
        private const val PARAM_USER_HEADER = "PARAM_USER_HEADER"
        private const val PARAM_USER_NAME = "PARAM_USER_NAME"
        private const val PARAM_SPACE_URL = "PARAM_SPACE_URL"

        fun getInstance(mUserId: String?, user_avatar: String, user_nickname: String, space_url: String): HnRelationShipHisDialog =
                HnRelationShipHisDialog(
                        DialogBuilder()
                                .setShowBottomEnable(true)
                                .setHeight(478)
                                .setResId(R.layout.dialog_relationship_his)
                ).apply { arguments = Bundle().apply {
                    putString(PARAM_USER_ID, mUserId)
                    putString(PARAM_USER_HEADER, user_avatar)
                    putString(PARAM_USER_NAME, user_nickname)
                    putString(PARAM_SPACE_URL, space_url)
                } }
    }

    override fun requesting() {}

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (mActivity == null || mActivity.isFinishing) return
        if (mBiz.RelationShipList == type){
            val model = obj as HnRelationShipListModel?
            model?.d?.apply {
                if ("Y" == has_relation || "C" == has_relation){
                    tvConfirm.visible(false)
                }else{
                    tvConfirm.visible(true)
                    tvConfirm.onClick {
//                        HnRelationShipSelectDialog
//                                .getInstance(mUserId, mUserHeader, mUserName, play_instructions)
//                                .show(childFragmentManager)
                    }
                }
                playInstructions = play_instructions
            }
            if (model == null || model.d == null || model.d.list == null || model.d.list.isEmpty()){
                loadingLayout.setLoadViewState(HnLoadingLayout.Empty, loadingLayout)
                return
            }
            loadingLayout.setLoadViewState(HnLoadingLayout.Success, loadingLayout)
            mAdapter.addData(model.d.list)
        }

    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (mActivity == null || mActivity.isFinishing) return
        if (mBiz.RelationShipList == type){
            loadingLayout.setLoadViewState(HnLoadingLayout.Empty, loadingLayout)
        }
        msg?.toast()
    }
}