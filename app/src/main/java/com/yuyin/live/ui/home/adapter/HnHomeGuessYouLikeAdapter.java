package com.yuyin.live.ui.home.adapter;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnUtils;
import com.reslibrarytwo.model.HnHomeFollowModel;
import com.yuyin.live.R;
import com.yuyin.live.room.TtRoomConstans;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 首页
 */
public class HnHomeGuessYouLikeAdapter extends BaseQuickAdapter<HnHomeFollowModel.DBean.GuessYouLikeBean, BaseViewHolder> {

    private static final String ROOM_LIVE = "live";
    private static final String ROOM_PARTY = "party";

    private Map<String,String> mTabBgMap = new HashMap<>();

    public void setmTabBgMap(Map<String, String> mTabBgMap) {
        this.mTabBgMap = mTabBgMap;
    }


    public HnHomeGuessYouLikeAdapter(@Nullable List<HnHomeFollowModel.DBean.GuessYouLikeBean> data) {
        super(R.layout.adapter_home_cate_room, data);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnHomeFollowModel.DBean.GuessYouLikeBean item) {
        FrescoImageView mIvImg = helper.getView(R.id.mIvImg);
        FrescoExtKt.setControllerDefUrl(mIvImg, item.getRoom_cover(),FrescoExtKt.Width_Size_Max);
        switch (item.getRoom_hot_reward_number()) {
            case "1":
                helper.setGone(R.id.ivTopPartyRoom, false);
                helper.setImageResource(R.id.ivTopPartyRoom, R.drawable.icon_party_reward_1);
                break;
            case "2":
                helper.setGone(R.id.ivTopPartyRoom, false);
                helper.setImageResource(R.id.ivTopPartyRoom, R.drawable.icon_party_reward_2);
                break;
            case "3":
                helper.setGone(R.id.ivTopPartyRoom, false);
                helper.setImageResource(R.id.ivTopPartyRoom, R.drawable.icon_party_reward_3);
                break;
            default:
                helper.setGone(R.id.ivTopPartyRoom, true);
                break;
        }

        TextView tvPkWeekRank = helper.getView(R.id.tvPkWeekRank);
        switch (item.getPk_title()){
            case TtRoomConstans.PK_Rank_Week_One:
                helper.setGone(R.id.tvPkWeekRank,true);
                tvPkWeekRank.setText("PK冠军厅");
                tvPkWeekRank.setTextColor(ContextCompat.getColor(getContext(),R.color.comm_text_color_main));
                helper.setBackgroundResource(R.id.tvPkWeekRank,R.drawable.shape_bg_party_pk_week_1);
                break;
            case TtRoomConstans.PK_Rank_Week_Second:
                helper.setGone(R.id.tvPkWeekRank,true);
                tvPkWeekRank.setText("PK亚军厅");
                tvPkWeekRank.setTextColor(ContextCompat.getColor(getContext(),R.color.home_party_pk_week_2));
                helper.setBackgroundResource(R.id.tvPkWeekRank,R.drawable.shape_bg_party_pk_week_2);
                break;
            case TtRoomConstans.PK_Rank_Week_Third:
                helper.setGone(R.id.tvPkWeekRank,true);
                tvPkWeekRank.setText("PK季军厅");
                tvPkWeekRank.setTextColor(ContextCompat.getColor(getContext(),R.color.tab_color_blue));
                helper.setBackgroundResource(R.id.tvPkWeekRank,R.drawable.shape_bg_party_pk_week_3);
                break;
            default:
                tvPkWeekRank.setText("");
                helper.setGone(R.id.tvPkWeekRank,true);
                break;
        }

        helper.setGone(R.id.mRlSuo, !"Y".equals(item.getRoom_auth_flg()));


        TextView mTvName = helper.getView(R.id.mTvName);
        mTvName.setText(item.getRoom_name());

        try {
            helper.setGone(R.id.ivTagType,false);
            if (mTabBgMap.containsKey(item.getRoom_party_category_id())){
                FrescoExtKt.setControllerDefStatic(helper.getView(R.id.ivTagType),mTabBgMap.get(item.getRoom_party_category_id()));
            }else {
                FrescoExtKt.setControllerDefRes(helper.getView(R.id.ivTagType),R.drawable.icon_party_home_tag_friend);
            }
        }catch (Exception e){
            helper.setGone(R.id.ivTagType,true);
        }

        FrescoExtKt.setGlideGif(getContext(),helper.getView(R.id.mIvGIF), R.drawable.icon_gif_host_head);
        helper.setGone(R.id.mIvGIF, !"Y".equals(item.getIn_pk_flg()));

        FrescoExtKt.setGlideGif(getContext(),helper.getView(R.id.ivGif),R.drawable.icon_home_hot_value_gif_red);
        helper.setText(R.id.mTvNum, HnUtils.setTwoPointsParty(item.getRoom_hot_value()));
        RecyclerView rvHead = helper.getView(R.id.rvRoomHead);//头像
        if (item.getRoom_seat_list().size() <= 0){
            rvHead.setVisibility(View.GONE);
        }else {
            rvHead.setVisibility(View.VISIBLE);
            HnHomeLiveRoomHeadAdapter adapter = new HnHomeLiveRoomHeadAdapter(item.getRoom_seat_list());
            HnLinearLayoutManager manager = new HnLinearLayoutManager(getContext());
            manager.setOrientation(RecyclerView.HORIZONTAL);
            rvHead.setLayoutManager(manager);
            if(rvHead.getItemDecorationCount() == 0){
                rvHead.addItemDecoration(new RecyclerView.ItemDecoration() {
                    @Override
                    public void getItemOffsets(@NonNull Rect outRect, @NonNull View view, @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
                        int currentPosition = parent.getChildAdapterPosition(view);
                        if (currentPosition > 0){
                            outRect.left = HnUtils.dip2px(getContext(),-8);
                        }else {
                            outRect.left = 0;
                        }
                    }
                });
            }
            rvHead.setAdapter(adapter);
        }


        if (!TextUtils.isEmpty(item.getRoom_cover_gif()) && item.getRoom_cover_gif().toLowerCase().startsWith("http")) {
           FrescoExtKt.setControllerDefUrl( helper.getView(R.id.mIvImageGif), item.getRoom_cover_gif());
            helper.setGone(R.id.mIvImageGif, false);
        } else {
            helper.setGone(R.id.mIvImageGif, true);
            FrescoExtKt.setControllerNull(helper.getView(R.id.mIvImageGif));
        }


        switch (item.getRoom_show_tag()) {
            case "first_sort":
                helper.setVisible(R.id.ivRankTop, true);
                helper.setImageResource(R.id.ivRankTop, R.drawable.icon_party_home_hot_1);
                break;
            case "second_sort":
                helper.setVisible(R.id.ivRankTop, true);
                helper.setImageResource(R.id.ivRankTop, R.drawable.icon_party_home_hot_2);
                break;
            case "third_sort":
                helper.setVisible(R.id.ivRankTop, true);
                helper.setImageResource(R.id.ivRankTop, R.drawable.icon_party_home_hot_3);
                break;
            case "first_place":
                helper.setVisible(R.id.ivRankTop, true);
                helper.setImageResource(R.id.ivRankTop, R.drawable.icon_party_home_pk_1);
                break;
            case "second_place":
                helper.setVisible(R.id.ivRankTop, true);
                helper.setImageResource(R.id.ivRankTop, R.drawable.icon_party_home_pk_2);
                break;
            case "third_place":
                helper.setVisible(R.id.ivRankTop, true);
                helper.setImageResource(R.id.ivRankTop, R.drawable.icon_party_home_pk_3);
                break;
            case "new_room":
                helper.setVisible(R.id.ivRankTop, true);
                helper.setImageResource(R.id.ivRankTop, R.drawable.icon_party_home_new);
                break;
            default:
                helper.setVisible(R.id.ivRankTop, false);
                break;
        }

    }
}
