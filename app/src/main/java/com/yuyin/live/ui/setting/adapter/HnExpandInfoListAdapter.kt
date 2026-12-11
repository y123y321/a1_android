package com.yuyin.live.ui.setting.adapter

import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.chad.library.adapter.base.BaseNodeAdapter
import com.chad.library.adapter.base.entity.node.BaseExpandNode
import com.chad.library.adapter.base.entity.node.BaseNode
import com.chad.library.adapter.base.provider.BaseNodeProvider
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.control.HnUserControl
import com.hn.library.recycler.HnLinearLayoutManager
import com.hn.library.utils.HnDimenUtil
import com.hn.library.utils.HnLogUtils
import com.hn.library.utils.HnUiUtils
import com.reslibrarytwo.model.HnCollectInfoListModel
import com.yuyin.live.R
import com.yuyin.live.ui.web.HnWebActivity

/**
 * 创建日期：2022/5/6 7:05 下午
 *
 * @author lixiaodong
 * @version 1.0
 * 类说明：
 *
 *   https://github.com/CymChad/BaseRecyclerViewAdapterHelper/blob/master/readme/6-BaseNodeAdapter.md
 */

class HnExpandInfoListAdapter(contentUrl: String) : BaseNodeAdapter() {

    init {
        addFullSpanNodeProvider(RootNodeProvider())
        addNodeProvider(ChildNoteProvider(contentUrl))
    }

    override fun getItemType(data: List<BaseNode>, position: Int): Int {
        when (data[position]) {
            is RootNode -> {
                return 0
            }
            is ChildNode -> {
                return 1
            }
        }
        return -1
    }
}

class RootNodeProvider : BaseNodeProvider() {
    override val itemViewType: Int
        get() = RootNode.ITEM_TYPE
    override val layoutId: Int
        get() = R.layout.adapter_root_node_list

    override fun convert(helper: BaseViewHolder, item: BaseNode) {
        val data = item as RootNode
        helper.apply {
            val iconId =
                if (item.isExpanded) R.drawable.icon_mine_down else R.drawable.icon_mine_next
            getView<TextView>(R.id.tv_name).setCompoundDrawablesRelativeWithIntrinsicBounds(
                0,
                0,
                iconId,
                0
            )
            setText(R.id.tv_name, data.collectInfo.collect_info_title)
        }
    }

    override fun onClick(helper: BaseViewHolder, view: View, data: BaseNode, position: Int) {
        if (data is RootNode) {
            if (data.isExpanded) {
                getAdapter()?.collapse(position);
            } else {
                getAdapter()?.expandAndCollapseOther(position);
            }
        }
    }
}

class ChildNoteProvider(private val contentUrl: String) : BaseNodeProvider() {
    override val itemViewType: Int
        get() = ChildNode.ITEM_TYPE
    override val layoutId: Int
        get() = R.layout.adapter_normal_node_list

    init {
        addChildClickViewIds(R.id.tv_info_content_title, R.id.tv_info_content)
    }

    override fun convert(helper: BaseViewHolder, item: BaseNode) {
        val data = item as ChildNode
        helper.apply {
            if (data.isLastData) {
                itemView.setPadding(
                    itemView.paddingLeft,
                    itemView.paddingTop,
                    itemView.paddingRight,
                    HnDimenUtil.dp2px(context, 10f)
                )
            } else {
                itemView.setPadding(
                    itemView.paddingLeft,
                    itemView.paddingTop,
                    itemView.paddingRight,
                    0
                )
            }

            setText(R.id.tv_purpose, data.collectInfo.collect_info_purpose)
            val recyclerView = getView<RecyclerView>(R.id.rv_scenes)
            recyclerView.apply {
                setHasFixedSize(true)
                layoutManager =
                    HnLinearLayoutManager(context)
                itemAnimator = null
                isNestedScrollingEnabled = false
                adapter = HnCollectScenesAdapter(data.collectInfo.collect_info_scene)
            }
        }
    }

    override fun onChildClick(helper: BaseViewHolder, view: View, data: BaseNode, position: Int) {
        super.onChildClick(helper, view, data, position)
        val item = data as ChildNode
        val completeContentUrl =
            "${contentUrl}/${HnUserControl.getInstance().userId}/${item.collectInfo.collect_info_id}"
        HnLogUtils.d("completeContentUrl:$completeContentUrl")
        HnWebActivity.luncher(
            context,
            HnUiUtils.getString(R.string.user_info_list_collect),
            completeContentUrl,
            HnWebActivity.Rule
        )
    }
}

class RootNode(
    override val childNode: MutableList<BaseNode>?,
    val collectInfo: HnCollectInfoListModel.CollectInfo,

    ) : BaseExpandNode() {
    companion object {
        //布局类型
        const val ITEM_TYPE = 0
    }
}

class ChildNode(
    val collectInfo: HnCollectInfoListModel.CollectInfo,
    //最后一条数据标识符
    val isLastData: Boolean = false
) :
    BaseExpandNode() {

    companion object {
        //布局类型
        const val ITEM_TYPE = 1
    }

    override val childNode: MutableList<BaseNode>?
        get() = null
}

