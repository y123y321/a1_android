package com.yuyin.live.ui.home.adapter;

import com.hn.library.utils.HnColorfulNicknameUtil;

import androidx.annotation.Nullable;
import android.text.TextUtils;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.config.HnConstants;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.reslibrarytwo.model.HnHomeFollowModel;
import com.yuyin.live.R;

import java.util.List;

/**
 * 首页关注 --> 直播中
 */
public class HnHomeLivingAdapter extends BaseQuickAdapter<HnHomeFollowModel.DBean.LiveFollowUserRoomBean, BaseViewHolder> {


    public HnHomeLivingAdapter(@Nullable List<HnHomeFollowModel.DBean.LiveFollowUserRoomBean> data) {
        super(R.layout.adapter_home_live_child_item_4, data);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnHomeFollowModel.DBean.LiveFollowUserRoomBean item) {
        FrescoExtKt.setGlideGif(getContext(),helper.getView(R.id.mIvGIF), R.drawable.icon_gif_host_head);
        helper.setGone(R.id.mIvGIF,!"Y".equals(item.getIn_pk_flg()));
        FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvImgLive), item.getRoom_cover(),FrescoExtKt.Width_Size_Max);
        if(!TextUtils.isEmpty(item.getRoom_cover_gif())&&item.getRoom_cover_gif().toLowerCase().startsWith("http")){
            FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvImgGifLive),item.getRoom_cover_gif());
            helper.setGone(R.id.mIvImgGifLive,false);
        }else {
            helper.setGone(R.id.mIvImgGifLive,true);
            FrescoExtKt.setControllerNull(helper.getView(R.id.mIvImgGifLive));
        }

        helper.setText(R.id.mTvNameLive, item.getLive_room_title());
        helper.setText(R.id.mTvUserNameLive, HnColorfulNicknameUtil.buildNickname(item.getUser_nickname(), item.getUser_colorful_nickname()));
        helper.setText(R.id.tvCategory,item.getCategory_name());
        if (HnConstants.BOY.equals(item.getUser_gender())){
            ((TextView) helper.getView(R.id.mTvUserNameLive)).setCompoundDrawablesWithIntrinsicBounds(0,0,R.drawable.icon_boy_single_community,0);
        }else {
            ((TextView) helper.getView(R.id.mTvUserNameLive)).setCompoundDrawablesWithIntrinsicBounds(0,0,R.drawable.icon_gril_single_cummunity,0);
        }
    }
}
