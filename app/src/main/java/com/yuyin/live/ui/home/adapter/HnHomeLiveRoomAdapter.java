package com.yuyin.live.ui.home.adapter;

import com.hn.library.utils.HnColorfulNicknameUtil;

import android.graphics.Typeface;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

import com.bumptech.glide.Glide;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.config.HnConstants;
import com.hn.library.control.HnUserControl;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.utils.HnUtils;
import com.hn.library.view.group.HnSquareLayout;
import com.reslibrarytwo.model.HnLiveRoomModel;
import com.yuyin.live.R;

import java.util.List;

/**
 * 首页房间适配器
 */

public class HnHomeLiveRoomAdapter extends BaseQuickAdapter<HnLiveRoomModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {


    public HnHomeLiveRoomAdapter(@Nullable List<HnLiveRoomModel.DBean.ListBean> data) {
        super(R.layout.adapter_home_live_child_item, data);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnLiveRoomModel.DBean.ListBean item) {
        FrescoExtKt.setControllerDefStatic(helper.getView(R.id.mIvImgLive), item.getRoom_cover());
        if (!TextUtils.isEmpty(item.getRoom_organization_cove())) {
            helper.setGone(R.id.tvCategory, true);
            helper.setGone(R.id.ivOrganizationCove, false);
            FrescoExtKt.setControllerMax(helper.getView(R.id.ivOrganizationCove), item.getRoom_organization_cove());
//            Glide.with(getContext()).load(item.getRoom_organization_cove()).into(R.id.ivOrganizationCove )
        } else {
            helper.setGone(R.id.tvCategory, false);
            helper.setGone(R.id.ivOrganizationCove, true);
            FrescoExtKt.setControllerNull(helper.getView(R.id.ivOrganizationCove));
            helper.setText(R.id.tvCategory, item.getLive_room_category_name());

            if(item.getLive_room_category_name()==null)
                return;
            switch (item.getLive_room_category_name()) {
                case "游戏陪玩":
                    helper.setBackgroundResource(R.id.tvCategory, R.drawable.bg_tag_live2);
                    break;
                case "故事电台":
                    helper.setBackgroundResource(R.id.tvCategory, R.drawable.bg_tag_live3);
                    break;
                case "音乐电台":
                    helper.setBackgroundResource(R.id.tvCategory, R.drawable.bg_tag_live4);
                    break;
                case "点唱主播":
                    helper.setBackgroundResource(R.id.tvCategory, R.drawable.bg_tag_live5);
                    break;
                default:
                    helper.setBackgroundResource(R.id.tvCategory, R.drawable.bg_tag_live1);
                    break;
            }
        }
        helper.setVisible(R.id.mIvPk, "Y".equals(item.getIn_pk_flg()));
//        helper.setVisible(R.id.mTvAnchor, "Y".equals(item.getAuthenticate_user()));



        helper.setText(R.id.mTvNameLive, item.getLive_room_title());
        helper.setText(R.id.mTvUserNameLive, HnColorfulNicknameUtil.buildNickname(item.getUser_nickname(), item.getUser_colorful_nickname()));
//        helper.getView(R.id.mTvUserNameLive).setSelected(HnConstants.BOY.equals(item.getUser_gender()));

        TextView mTvNum = helper.getView(R.id.mTvNum);
        mTvNum.setText(HnUtils.setTwoPointsParty(item.getRoom_hot_value()));
        mTvNum.setTypeface(Typeface.createFromAsset(getContext().getAssets(), "fonts/DIN_Alternate_Bold.ttf"));


    }
}
