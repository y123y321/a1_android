package com.yuyin.live.ui.home.adapter;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.banner.convenientbanner.ConvenientBanner;
import com.hn.library.banner.convenientbanner.holder.CBViewHolderCreator;
import com.hn.library.base.adapter.OnItemClickListener;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnUtils;
import com.reslibrarytwo.model.HnBannerModel;
import com.reslibrarytwo.model.HnHomeCateRoomModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.banner.HnBannerNomalAdapter;
import com.yuyin.live.room.TtRoomConstans;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 首页房间适配器
 */

public class HnHomeCateRoomNewAdapter extends BaseMultiItemQuickAdapter<HnHomeCateRoomModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {

    private Map<String, String> mTabBgMap = new HashMap<>();

    public void setmTabBgMap(Map<String, String> mTabBgMap) {
        this.mTabBgMap = mTabBgMap;
    }

    public HnHomeCateRoomNewAdapter(@Nullable List<HnHomeCateRoomModel.DBean.ListBean> data) {
        super(data);
        addItemType(HnHomeCateRoomModel.ROOM_NORMAL, R.layout.adapter_home_cate_room);
        addItemType(HnHomeCateRoomModel.ROOM_Banner, R.layout.adapter_item_banner);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnHomeCateRoomModel.DBean.ListBean item) {
        switch (helper.getItemViewType()) {
            case HnHomeCateRoomModel.ROOM_NORMAL:
                FrescoImageView mIvImg = helper.getView(R.id.mIvImg);
                FrescoExtKt.setControllerDefStatic(mIvImg, item.getRoom_cover(), FrescoExtKt.Width_Size_Max);
                if (TextUtils.isEmpty(item.getRoom_hot_reward_number())) {
                    helper.setGone(R.id.ivTopPartyRoom, true);
                } else {
                    switch (item.getRoom_hot_reward_number()) {
                        case "1":
                            helper.setGone(R.id.ivTopPartyRoom, true);
                            helper.setImageResource(R.id.ivTopPartyRoom, R.drawable.icon_party_reward_1);
                            break;
                        case "2":
                            helper.setGone(R.id.ivTopPartyRoom, true);
                            helper.setImageResource(R.id.ivTopPartyRoom, R.drawable.icon_party_reward_2);
                            break;
                        case "3":
                            helper.setGone(R.id.ivTopPartyRoom, true);
                            helper.setImageResource(R.id.ivTopPartyRoom, R.drawable.icon_party_reward_3);
                            break;
                        default:
                            helper.setGone(R.id.ivTopPartyRoom, true);
                            break;
                    }
                }

                TextView tvPkWeekRank = helper.getView(R.id.tvPkWeekRank);
                if (TextUtils.isEmpty(item.getPk_title())) {
                    tvPkWeekRank.setText("");
                    helper.setGone(R.id.tvPkWeekRank, true);
                } else {
                    switch (item.getPk_title()) {
                        case TtRoomConstans.PK_Rank_Week_One:
                            helper.setGone(R.id.tvPkWeekRank, true);
                            tvPkWeekRank.setText("PK冠军厅");
                            tvPkWeekRank.setTextColor(ContextCompat.getColor(getContext(), R.color.comm_text_color_main));
                            helper.setBackgroundResource(R.id.tvPkWeekRank, R.drawable.shape_bg_party_pk_week_1);
                            break;
                        case TtRoomConstans.PK_Rank_Week_Second:
                            helper.setGone(R.id.tvPkWeekRank, true);
                            tvPkWeekRank.setText("PK亚军厅");
                            tvPkWeekRank.setTextColor(ContextCompat.getColor(getContext(), R.color.home_party_pk_week_2));
                            helper.setBackgroundResource(R.id.tvPkWeekRank, R.drawable.shape_bg_party_pk_week_2);
                            break;
                        case TtRoomConstans.PK_Rank_Week_Third:
                            helper.setGone(R.id.tvPkWeekRank, true);
                            tvPkWeekRank.setText("PK季军厅");
                            tvPkWeekRank.setTextColor(ContextCompat.getColor(getContext(), R.color.tab_color_blue));
                            helper.setBackgroundResource(R.id.tvPkWeekRank, R.drawable.shape_bg_party_pk_week_3);
                            break;
                        default:
                            tvPkWeekRank.setText("");
                            helper.setGone(R.id.tvPkWeekRank, true);
                            break;
                    }
                }


                helper.setGone(R.id.mRlSuo, !"Y".equals(item.getRoom_auth_flg()));

                FrescoExtKt.setGlideGif(getContext(), helper.getView(R.id.mIvGIF), R.drawable.icon_gif_host_head);
                helper.setGone(R.id.mIvGIF, !"Y".equals(item.getIn_pk_flg()));

                TextView mTvName = helper.getView(R.id.mTvName);
                mTvName.setText(item.getRoom_name());
//        helper.setText(R.id.mTvType,TtRoomConstans.getRoomTipName(item.getRoom_category()));
                try {
                    if (TextUtils.isEmpty(item.getParty_tag_bg())) {
                        helper.setGone(R.id.ivTagType, true);
                    } else {
                        helper.setGone(R.id.ivTagType, false);
                        FrescoExtKt.setControllerDefUrl(helper.getView(R.id.ivTagType), item.getParty_tag_bg(), FrescoExtKt.Width_Size_Min);
                    }
                } catch (Exception e) {
                    helper.setGone(R.id.ivTagType, true);
                }

                TextView mTvNum = helper.getView(R.id.mTvNum);
                mTvNum.setText(HnUtils.setTwoPointsParty(item.getRoom_hot_value()));
                mTvNum.setTypeface(Typeface.createFromAsset(getContext().getAssets(), "fonts/DIN_Alternate_Bold.ttf"));

                FrescoExtKt.setGlideGif(getContext(), helper.getView(R.id.ivGif), R.drawable.icon_home_hot_value_gif_red);
                RecyclerView rvHead = helper.getView(R.id.rvRoomHead);//头像
                if (item.getRoom_seat_list().size() <= 0) {
                    rvHead.setVisibility(View.GONE);
                } else {
                    rvHead.setVisibility(View.VISIBLE);
                    HnHomeLiveRoomHeadAdapter adapter = new HnHomeLiveRoomHeadAdapter(item.getRoom_seat_list());
                    rvHead.setLayoutManager(new HnLinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
                    if (rvHead.getItemDecorationCount() == 0) {
                        rvHead.addItemDecoration(new RecyclerView.ItemDecoration() {
                            @Override
                            public void getItemOffsets(@NonNull Rect outRect, @NonNull View view, @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
                                int currentPosition = parent.getChildAdapterPosition(view);
                                if (currentPosition > 0) {
                                    outRect.left = HnUtils.dip2px(getContext(), -8);
                                } else {
                                    outRect.left = 0;
                                }
                            }
                        });
                    }

                    adapter.setOnItemClickListener(new OnItemClickListener() {
                        @Override
                        public void onItemClick(int position) {
                            if (onRvClickListener != null) {
                                onRvClickListener.onClick(helper.getAdapterPosition());
                            }
                        }
                    });
                    rvHead.setAdapter(adapter);
                }


                if (!TextUtils.isEmpty(item.getRoom_cover_gif()) && item.getRoom_cover_gif().toLowerCase().startsWith("http")) {
                    FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvImageGif), item.getRoom_cover_gif(), FrescoExtKt.Width_Size_Min);
                    helper.setGone(R.id.mIvImageGif, false);
                } else {
                    helper.setGone(R.id.mIvImageGif, true);
                }

                if (TextUtils.isEmpty(item.getRoom_show_tag())) {
                    helper.setVisible(R.id.ivRankTop, false);
                } else {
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

                break;
            case HnHomeCateRoomModel.ROOM_Banner:
                if (!item.getCarousel().isEmpty()) {
                    ConvenientBanner mBanner = helper.getView(R.id.mBanner);
                    mBanner.setVisibility(View.VISIBLE);
                    mBanner.setPages(new CBViewHolderCreator() {
                        @Override
                        public HnBannerNomalAdapter createHolder(View itemView) {
                            return new HnBannerNomalAdapter(itemView);
                        }

                        @Override
                        public int getLayoutId() {
                            return R.layout.layout_banner_server_nomal;
                        }
                    }, item.getCarousel())
                            .setPointViewVisible(false)
                            .setOnItemClickListener(position -> {
                                if (position >= item.getCarousel().size())
                                    return;
                                if (onRvClickListener != null) {
                                    onRvClickListener.onBannerClick(item.getCarousel().get(position));
                                }
                            });
                    if (!mBanner.isTurning()) {
                        if (item.getCarousel().size() > 1) {
                            mBanner.startTurning();
                        } else {
                            mBanner.stopTurning();
                        }
                    }
                } else {
                    helper.setVisible(R.id.mBanner, false);
                }
                break;
        }

    }

    private OnRvClickListener onRvClickListener;

    public void setOnRvClickListener(OnRvClickListener onRvClickListener) {
        this.onRvClickListener = onRvClickListener;
    }

    public interface OnRvClickListener {
        void onClick(int position);
        void onBannerClick(HnBannerModel.DBean.CarouselBean banner);
    }

}
