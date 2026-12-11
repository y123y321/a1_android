package com.yuyin.live.room.adapter;

import com.hn.library.utils.HnColorfulNicknameUtil;

import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.coorchice.library.SuperTextView;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.reslibrarytwo.model.HnRoomCamptionModel;
import com.yuyin.live.R;

import java.util.List;

//房间冠名
public class HnRoomCamptionAdapter extends BaseQuickAdapter<HnRoomCamptionModel.DBean.RowBean, BaseViewHolder> implements LoadMoreModule {

    public HnRoomCamptionAdapter(@Nullable List<HnRoomCamptionModel.DBean.RowBean> data) {
        super(R.layout.adapter_item_room_camption,data);
        addChildClickViewIds(R.id.mIvUserImg,R.id.mTvFun);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnRoomCamptionModel.DBean.RowBean item) {
        FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvUserImg), item.getUser_avatar());
        helper.setText(R.id.mTvName, HnColorfulNicknameUtil.buildNickname(item.getUser_nickname(), item.getUser_colorful_nickname()));

        SuperTextView superTextView = helper.getView(R.id.mTvFun);
        if ("Y".equals(item.getNaming_status())){
            //是冠名
            helper.setText(R.id.mTvType,"当前");
            helper.setGone(R.id.ivCoin,true);
            superTextView.setText("取消冠名");
            superTextView.setTextColor(ContextCompat.getColor(getContext(),R.color.main_color_theme));
//            superTextView.setSolid(ContextCompat.getColor(getContext(),R.color.comm_text_color_white));
            superTextView.setBackground(ContextCompat.getDrawable(getContext(),R.drawable.shape_cancel_camption_bg));

        }else {
            helper.setText(R.id.mTvType,"今天赠 " + item.getRank_score());
            helper.setGone(R.id.ivCoin,false);
            superTextView.setText("设置冠名");
            superTextView.setTextColor(ContextCompat.getColor(getContext(),R.color.comm_text_color_white));
//            superTextView.setSolid(ContextCompat.getColor(getContext(),R.color.main_color_theme));
            superTextView.setBackground(ContextCompat.getDrawable(getContext(),R.drawable.shape_camption_bg));

        }
    }
}
