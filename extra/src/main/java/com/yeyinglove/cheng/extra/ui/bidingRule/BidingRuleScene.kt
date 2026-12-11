package com.yeyinglove.cheng.extra.ui.bidingRule

import android.graphics.drawable.Animatable
import android.os.Bundle
import android.view.View
import androidx.recyclerview.widget.GridLayoutManager
import com.alibaba.android.arouter.facade.annotation.Route
import com.facebook.drawee.backends.pipeline.Fresco
import com.facebook.drawee.controller.BaseControllerListener
import com.facebook.imagepipeline.image.ImageInfo
import com.facebook.imagepipeline.request.ImageRequest
import com.hn.library.RoutePath
import com.hn.library.base.adapter.BaseViewHolder
import com.hn.library.base.adapter.CommRecyclerAdapter
import com.hn.library.config.NetConstant
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerDefUrlNoPlace
import com.hn.library.okgocallback.JsonCallback
import com.hn.library.userguide.newbieguide.util.ScreenUtils
import com.hn.library.utils.HnToastUtils
import com.lzy.okgo.OkGo
import com.reslibrarytwo.model.BidingRuleModel
import com.yeyinglove.cheng.extra.R
import com.yeyinglove.cheng.extra.base.ViewBindingScene
import com.yeyinglove.cheng.extra.base.setupTitle
import com.yeyinglove.cheng.extra.databinding.SceneBidingRuleBinding

@Route(path = RoutePath.bidingRule)
class BidingRuleScene : ViewBindingScene<SceneBidingRuleBinding>() {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupTitle(binding.toolbar, "拍拍关系")
        OkGo.post<BidingRuleModel>(NetConstant.setHttpUrl("/live/biding_room/getBidingCaption"))
            .tag("BidingRuleScene")
            .execute(object : JsonCallback<BidingRuleModel>() {
                override fun onRequestSuccess(model: BidingRuleModel?, response: String?) {
                    val d = model?.d
                    if (d != null) {
                        bindData(d)
                    } else {
                        HnToastUtils.showToastShort(model?.m ?: "加载失败")
                    }
                }

                override fun onRequestFailure(code: Int, msg: String?) {
                    HnToastUtils.showToastShort(msg ?: "加载失败")
                }
            })
    }

    private fun bindData(data: BidingRuleModel.DBean) {
        binding.ruleImage.controller = Fresco.newDraweeControllerBuilder()
            .setImageRequest(ImageRequest.fromUri(NetConstant.setImageUrl(data.caption)))
            .setControllerListener(object : BaseControllerListener<ImageInfo>() {
                override fun onFinalImageSet(
                    id: String?,
                    imageInfo: ImageInfo?,
                    animatable: Animatable?
                ) {
                    imageInfo?.let {
                        val screenWidth = ScreenUtils.getScreenWidth(sceneContext)
                        val imageWidth = screenWidth - ScreenUtils.dp2px(sceneContext, 32)
                        val imageHeight = it.height * 1f / it.width * imageWidth
                        val lp = binding.ruleImage.layoutParams
                        lp.height = imageHeight.toInt()
                        binding.ruleImage.layoutParams = lp
                    }
                }
            })
            .setOldController(binding.ruleImage.controller)
            .build()


        binding.recyclerView.layoutManager = GridLayoutManager(sceneContext, 4)
        binding.recyclerView.adapter = object : CommRecyclerAdapter() {
            override fun getItemCount(): Int {
                return data.intimacy_categorys?.size ?: 0
            }

            override fun onBindView(holder: BaseViewHolder, position: Int) {
                val item = data.intimacy_categorys[position]
                holder.getView<FrescoImageView>(R.id.relationLogo)
                    .setControllerDefUrlNoPlace(item.intimacy_category_icon_1)
            }

            override fun getLayoutID(position: Int): Int {
                return R.layout.item_biding_rule
            }
        }
    }

    override fun onDestroyView() {
        OkGo.getInstance().cancelTag("BidingRuleScene")
        super.onDestroyView()
    }
}