package com.yuyin.live.ui.relationship

import android.content.DialogInterface
import android.os.Bundle
import android.text.TextUtils
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.RecyclerView
import com.google.gson.Gson
import com.hn.library.base.BaseRequestStateListener
import com.hn.library.control.HnUserControl
import com.hn.library.loadstate.HnLoadingLayout
import com.yuyin.live.R
import com.yuyin.live.ui.web.HnWebActivity
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity
import com.yuyin.live.biz.HnRelationShipBiz
import com.yuyin.live.base.dialog.BaseDialogFragment
import com.yuyin.live.base.dialog.DialogBuilder
import com.hn.library.ext.onClick
import com.hn.library.ext.toast
import com.hn.library.ext.vibrate
import com.yuyin.live.ui.relationship.adapter.HnRelationShipMyHaveAdapter
import com.yuyin.live.ui.relationship.listener.OnRecyclerItemClickListener
import com.yuyin.live.ui.relationship.model.HnRelationShipListModel
import java.util.*

/**
 * @Author: weijun
 * @Date: 2021/10/13 16:54
 * @Description:
 */
class HnRelationShipMyHaveDialog : BaseDialogFragment,BaseRequestStateListener {

    constructor()
    constructor(dialogBuilder: DialogBuilder?) : super(dialogBuilder)

    private val mAdapter by lazy(LazyThreadSafetyMode.NONE) {
        HnRelationShipMyHaveAdapter().apply {
            setListener {
                onUserHeaderClickFun {
                    if (!mStatusEdit){
                        mActivity?.let { act -> HnUserHomeActivity.luncher(act,it) }
                    }
                }
                onReduceClickFun { model,pos ->
                    HnRelationShipRemoveConfirmDialog
                            .getInstance(model)
                            .setListener {
                                onSuccessFun {
                                    if (pos >= 0 && pos < data.size){
                                        data.removeAt(pos)
                                        notifyItemRemoved(pos)

                                        if (data.isEmpty()) {
                                            dismissAllowingStateLoss()
                                        }
                                    }
                                }
                            }
                            .show(childFragmentManager)
                }
                onItemClickFun { model,pos ->
                    if (!mStatusEdit){
                        HnRelationShipDetailDialog
                                .getInstance(model, pos, space_url)
                                .setListener {
                                    onSuccessFun {
                                        if (it >= 0 && it < data.size){
                                            data.removeAt(pos)
                                            notifyItemRemoved(pos)
                                        }

                                        if (data.isEmpty()) {
                                            dismissAllowingStateLoss()
                                        }
                                    }
                                    onDismissFun { pos, str ->
                                        takeIf { str.isNotEmpty() }?.run {
                                            if (pos >= 0 && pos < data.size) {
                                                data[pos].user_intimacy_declaration = str
                                                notifyItemChanged(pos)
                                            }
                                        }
                                    }
                                }
                                .show(childFragmentManager)
                    }
                }
            }
        }
    }
    private var playInstructions = ""

    private val mBiz by lazy(LazyThreadSafetyMode.NONE) { HnRelationShipBiz().apply { setListener(this@HnRelationShipMyHaveDialog) } }
    private var mStatusEdit = false
    private var mMoveFlag = false //本次编辑是否移动过
    private lateinit var loadingLayout:HnLoadingLayout
    private val mUserId by lazy(LazyThreadSafetyMode.NONE) { arguments?.getString(PARAM_USER_ID,"") ?: "" }
    private val space_url by lazy(LazyThreadSafetyMode.NONE) {
        arguments?.getString(PARAM_space_url, "") ?: ""
    }

    override fun initView(rootView: View?) {
        mStatusEdit = false
        mMoveFlag = false
        mActivity?.let { act ->
            rootView?.apply {
                loadingLayout = findViewById(R.id.loadingLayout)
                loadingLayout.setLoadViewState(HnLoadingLayout.Loading,loadingLayout)
                findViewById<ImageView>(R.id.ivBack)?.onClick { dismissAllowingStateLoss() }
                findViewById<ImageView>(R.id.ivQuestion)?.onClick { if (!TextUtils.isEmpty(playInstructions)) HnWebActivity.luncher(act,"",playInstructions, HnWebActivity.Banner) }
                findViewById<RecyclerView>(R.id.rv)?.apply {
                    layoutManager = GridLayoutManager(act, 3)
                    adapter = mAdapter
                    addOnItemTouchListener(object : OnRecyclerItemClickListener(this) {
                        override fun onItemClick(vh: RecyclerView.ViewHolder?) {}
                        override fun onItemLongClick(vh: RecyclerView.ViewHolder?) {
                            if (!mStatusEdit) return
                            vh?.apply {
                                mItemTouchHelper.startDrag(this)
                                act.vibrate(70)
                            }
                        }
                    })
                    mItemTouchHelper.attachToRecyclerView(this)
                }
                findViewById<TextView>(R.id.tvConfirm)?.onClick { textView ->
                    if (mStatusEdit){
                        textView.text = "编辑"
                        sortFinish()
                    }else{
                        textView.text = "完成"
                        "长按拖拽可改变关系显示排序".toast()
                    }
                    mAdapter.updateEditStatus(mStatusEdit)
                    mStatusEdit = !mStatusEdit
                }
                mBiz.getRelationShipList(mUserId,false)
            }
        }
    }

    private data class SortParam(val relation_id: String, val relation_type: String)

    private fun sortFinish() {
        if (!mMoveFlag) {
            return
        }
        if (mAdapter.data.isNotEmpty()) {
            arrayListOf<SortParam>().apply param@{
                mAdapter.data.forEach {
                    add(SortParam(it.user_intimacy_id, if (it.user_intimacy_user_id == HnUserControl.getInstance().userId) "user" else "to_user"))
                }
                mBiz.updateRelationShipSort(Gson().toJson(this))
            }
        }
    }

    override fun onDismiss(dialog: DialogInterface) {
        super.onDismiss(dialog)
        mStatusEdit = false
        mMoveFlag = false
    }

    private val mItemTouchHelper = ItemTouchHelper(object : ItemTouchHelper.Callback() {

        override fun getMovementFlags(recyclerView: RecyclerView, viewHolder: RecyclerView.ViewHolder): Int =
                makeMovementFlags(ItemTouchHelper.UP or ItemTouchHelper.DOWN or ItemTouchHelper.LEFT or ItemTouchHelper.RIGHT, 0)

        override fun onMove(recyclerView: RecyclerView, viewHolder: RecyclerView.ViewHolder, target: RecyclerView.ViewHolder): Boolean {
            val fromPosition = viewHolder.adapterPosition
            val toPosition = target.adapterPosition
            if (fromPosition < toPosition) {
                for (i in fromPosition until toPosition) {
                    Collections.swap(mAdapter.data, i, i + 1)
                }
            } else {
                for (i in fromPosition downTo toPosition + 1) {
                    Collections.swap(mAdapter.data, i, i - 1)
                }
            }
            mAdapter.notifyItemMoved(fromPosition, toPosition)
            mMoveFlag = true
            return true
        }

        override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {}
        override fun isLongPressDragEnabled(): Boolean = false

        override fun onSelectedChanged(viewHolder: RecyclerView.ViewHolder?, actionState: Int) {
            if (actionState != ItemTouchHelper.ACTION_STATE_IDLE) {
//                viewHolder?.itemView?.apply {
//                    layoutParams = layoutParams.apply param@{
//                        width += 60
//                        height += 60
//                    }
//                }
            }
            super.onSelectedChanged(viewHolder, actionState)
        }

        override fun clearView(recyclerView: RecyclerView, viewHolder: RecyclerView.ViewHolder) {
            super.clearView(recyclerView, viewHolder)
//            viewHolder.itemView.apply {
//                layoutParams = layoutParams.apply param@{
//                    width -= 60
//                    height -= 60
//                }
//            }
        }
    })

    companion object{

        private const val PARAM_USER_ID = "PARAM_USER_ID"
        private const val PARAM_space_url = "PARAM_space_url"

        fun getInstance(mUserId: String?, space_url: String?): HnRelationShipMyHaveDialog =
                HnRelationShipMyHaveDialog(
                        DialogBuilder()
                                .setShowBottomEnable(true)
                                .setHeight(478)
                                .setResId(R.layout.dialog_relationship_my_have)
                ).apply {
                    arguments = Bundle().apply {
                        putString(PARAM_USER_ID, mUserId)
                        putString(PARAM_space_url, space_url)
                    }
                }
    }

    override fun requesting() {}

    override fun requestSuccess(type: String?, response: String?, obj: Any?) {
        if (mActivity == null || mActivity.isFinishing) return
        if (mBiz.RelationShipList == type){
            val model = obj as HnRelationShipListModel?
            model?.d?.apply {
                playInstructions = play_instructions
            }
            if (model == null || model.d == null || model.d.list == null || model.d.list.isEmpty()){
                loadingLayout.setLoadViewState(HnLoadingLayout.Empty,loadingLayout)
                return
            }
            loadingLayout.setLoadViewState(HnLoadingLayout.Success,loadingLayout)
            mAdapter.addData(model.d.list)
        } else if (mBiz.RelationShipSort == type) {
            mMoveFlag = false
            "修改成功".toast()
            (mActivity as HnUserHomeActivity?)?.updateRelationShipData()
        }
    }

    override fun requestFail(type: String?, code: Int, msg: String?) {
        if (mActivity == null || mActivity.isFinishing) return
        if (mBiz.RelationShipList == type){
            loadingLayout.setLoadViewState(HnLoadingLayout.Empty, loadingLayout)
        } else if (mBiz.RelationShipSort == type) {
            mMoveFlag = false
        }
        msg?.toast()
    }
}