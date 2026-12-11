package com.yuyin.live.ui.relationship

import android.graphics.ColorMatrixColorFilter
import android.os.Bundle
import android.text.TextUtils
import android.view.View
import android.widget.ImageView
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.base.adapter.BaseViewHolder
import com.hn.library.base.adapter.CommRecyclerAdapter
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerDefUrl
import com.hn.library.loadstate.HnLoadingLayout
import com.yuyin.live.R
import com.yuyin.live.ui.web.HnWebActivity
import com.yuyin.live.biz.HnRelationShipBiz
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.hn.library.ext.onClick
import com.hn.library.ext.toast
import com.hn.library.ext.visible
import com.hn.library.fresco.Width_Size_Max
import com.yuyin.live.ui.relationship.model.HnRelationShipTypeModel

/**
 * @Author: weijun
 * @Date: 2021/10/15 15:59
 * @Description:
 */
class HnRelationShipSelectDialog : BaseDialogFragment,BaseRequestStateListener {

    constructor()
    constructor(dialogBuilder: DialogBuilder?) : super(dialogBuilder)

    private var mMatrix = floatArrayOf(
            1f, 0f, 0f, 0f, 0f,
            0f, 1f, 0f, 0f, 0f,
            0f, 0f, 1f, 0f, 0f,
            0f, 0f, 0f, 0.5f, 0f
    )
    private lateinit var loadingLayout:HnLoadingLayout
    private val mData = arrayListOf<HnRelationShipTypeModel.DBean.ListBean>()
    private val mAdapter = object :CommRecyclerAdapter(){
        override fun getLayoutID(position: Int): Int = R.layout.adapter_relationship_select
        override fun getItemCount(): Int = mData.size
        override fun onBindView(holder: BaseViewHolder?, position: Int) {
            if (position < 0 || position > mData.size) return
            holder?.apply {
                getView<FrescoImageView>(R.id.fivCover)?.apply {
                    setControllerDefUrl(mData[position].intimacy_category_icon_1, Width_Size_Max)
                    mData[position].apply lb@{
                        if (!TextUtils.isEmpty(error_msg)){
                            colorFilter = ColorMatrixColorFilter(mMatrix)
                            onClick { error_msg?.toast() }
                        }else{
                            clearColorFilter()
                            onClick {
                                HnRelationShipSelectFinishDialog
                                        .getInstance(this@lb, userHeaderUrl, mUserId, username)
                                        .setListener(object : HnRelationShipSelectFinishDialog.OnSuccessListener {
                                            override fun success() {
                                                dismissAllowingStateLoss()
                                            }
                                        })
                                        .show(childFragmentManager)
                            }
                        }
                    }
                }
            }
        }
    }
    private val mBiz by lazy(LazyThreadSafetyMode.NONE) { HnRelationShipBiz().apply { setListener(this@HnRelationShipSelectDialog) } }
    private val mUserId by lazy(LazyThreadSafetyMode.NONE) { arguments?.getString(PARAM_USER_ID) ?: "" }
    private val userHeaderUrl by lazy { arguments?.getString(PARAM_USER_HEADER) ?: "" }
    private val username by lazy(LazyThreadSafetyMode.NONE) {
        arguments?.getString(PARAM_USER_NAME) ?: ""
    }
    private val rule_url by lazy(LazyThreadSafetyMode.NONE) {
        arguments?.getString(PARAM_rule_url) ?: ""
    }

    override fun initView(rootView: View?) {
        rootView?.apply {
            findViewById<ImageView>(R.id.ivBack)?.onClick { dismissAllowingStateLoss() }
            if (TextUtils.isEmpty(rule_url)) {
                findViewById<ImageView>(R.id.ivQuestion)?.visible(false)
            } else {
                findViewById<ImageView>(R.id.ivQuestion)?.visible(false)
                findViewById<ImageView>(R.id.ivQuestion)?.onClick {
                    if (!TextUtils.isEmpty(rule_url)) {
                        mActivity?.let { act -> HnWebActivity.luncher(act, "", rule_url, HnWebActivity.Banner) }
                    }
                }
            }

            loadingLayout = findViewById(R.id.loadingLayout)
            loadingLayout.setLoadViewState(HnLoadingLayout.Loading, loadingLayout)
            findViewById<RecyclerView>(R.id.rvRelationShip)?.apply {
                layoutManager = GridLayoutManager(mActivity, 2)
                adapter = mAdapter
            }
            mBiz.getRelationShipType(mUserId)
        }
    }

    companion object{

        private const val PARAM_USER_ID = "PARAM_USER_ID"
        private const val PARAM_USER_HEADER = "PARAM_USER_HEADER"
        private const val PARAM_USER_NAME = "PARAM_USER_NAME"
        private const val PARAM_rule_url = "PARAM_rule_url"

        fun getInstance(userId: String, userHeaderUrl: String, user_nickname: String?, rule_url: String?): HnRelationShipSelectDialog =
                HnRelationShipSelectDialog(
                        DialogBuilder()
                                .setHeight(430)
                                .setShowBottomEnable(true)
                                .setResId(R.layout.dialog_relation_ship_select)
                ).apply { arguments = Bundle().apply {
                    putString(PARAM_USER_ID, userId)
                    putString(PARAM_USER_HEADER, userHeaderUrl)
                    putString(PARAM_USER_NAME, user_nickname)
                    putString(PARAM_rule_url, rule_url)
                } }
    }

    override fun requesting() {}

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (mActivity == null || mActivity.isFinishing) return
        if (mBiz.RelationShipType == type){
            val model = obj as HnRelationShipTypeModel?
            if (model == null || model.d == null || model.d.list == null){
                loadingLayout.setLoadViewState(HnLoadingLayout.Empty, loadingLayout)
                return
            }
            loadingLayout.setLoadViewState(HnLoadingLayout.Success, loadingLayout)
            mData.clear()
            mData.addAll(model.d.list)
            mAdapter.notifyDataSetChanged()
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (mActivity == null || mActivity.isFinishing) return
        msg?.toast()
        loadingLayout.setLoadViewState(HnLoadingLayout.Empty, loadingLayout)
    }
}