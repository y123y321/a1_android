package com.yuyin.live.live.adapter

import com.hn.library.utils.HnColorfulNicknameUtil

import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.Width_Size_Max
import com.hn.library.fresco.setControllerDefUrlNoPlace
import com.hn.library.utils.HnDateUtils
import com.hn.library.utils.HnDimenUtil
import com.reslibrarytwo.model.HnLiveRoomLuckyBagLogModel
import com.yuyin.live.R

/**
 * 创建日期：2022/4/19 7:38 下午
 *
 * @author lixiaodong
 * @version 1.0
 * 类说明 ：丛林寻宝记录
 */
class HnLiveRoomLuckyBagLogAdapter(val isHost:Boolean) :
    BaseQuickAdapter<HnLiveRoomLuckyBagLogModel.ListDTO, BaseViewHolder>(R.layout.adapter_live_room_lucky_bag_log) {

    init {
        addChildClickViewIds(R.id.fiv_user_head)
    }

    override fun convert(holder: BaseViewHolder, item: HnLiveRoomLuckyBagLogModel.ListDTO) {
        val layoutParams = holder.itemView.layoutParams as RecyclerView.LayoutParams
        if (holder.adapterPosition == 0) {
            layoutParams.topMargin = HnDimenUtil.dp2px(context, 10f)
        } else {
            layoutParams.topMargin = HnDimenUtil.dp2px(context, 0f)
        }

        val date = HnDateUtils.dateFormat(item.user_jungle_star_log_create_time, "yyyy-MM-dd HH:mm")
        holder.setText(R.id.tv_date, date)
        holder.setText(R.id.tv_user_name, HnColorfulNicknameUtil.buildNickname(item.user_nickname, item.user_colorful_nickname))
        if(isHost){
            //主播视角
            holder.setText(R.id.tv_wei, "来自")
            holder.setText(R.id.tv_open_count, "赠送丛林福袋*${item.user_jungle_star_log_times}")
        }else{
            //用户视角
            holder.setText(R.id.tv_wei, "为")
            holder.setText(R.id.tv_open_count, "开启丛林福袋*${item.user_jungle_star_log_times}")
        }
        var fivUserHead = holder.getView<FrescoImageView>(R.id.fiv_user_head);
        fivUserHead.setControllerDefUrlNoPlace(item.user_avatar, Width_Size_Max)

        var rvGift = holder.getView<RecyclerView>(R.id.rv_gift)
        val giftAdapter = HnLiveRoomLuckyBagLogGiftAdapter()
        rvGift.adapter = giftAdapter
        val gridLayoutManager = GridLayoutManager(context, 4)
        gridLayoutManager.spanSizeLookup = object : GridLayoutManager.SpanSizeLookup() {
            override fun getSpanSize(position: Int): Int {
                if (giftAdapter.getItemViewType(position) == HnLiveRoomLuckyBagLogGiftAdapter.ITEM_DIVIDER) {
                    return 4
                }
                return 1
            }
        }
        rvGift.layoutManager = gridLayoutManager
        giftAdapter.setList(item.user_jungle_star_log_detail)
    }
}