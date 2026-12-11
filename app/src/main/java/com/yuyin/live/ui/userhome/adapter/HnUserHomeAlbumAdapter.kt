package com.yuyin.live.ui.userhome.adapter

import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.hn.library.fresco.*
import com.yuyin.live.R

/**
 * @Author: weijun
 * @Date: 2021/4/1 15:26
 * @Description:
 */
class HnUserHomeAlbumAdapter
    : BaseQuickAdapter<String, BaseViewHolder>(R.layout.adapter_user_home_album_item) {

    override fun convert(holder: BaseViewHolder, item: String) {
        holder.apply {
            item.let {
                if ("-1" == it){
                    getView<FrescoImageView>(R.id.mIvAlbum).setControllerDefRes( R.drawable.icon_user_home_album_add)
                }else{
                    getView<FrescoImageView>(R.id.mIvAlbum).setControllerDefUrl(it)
                }
            }
        }
    }

}