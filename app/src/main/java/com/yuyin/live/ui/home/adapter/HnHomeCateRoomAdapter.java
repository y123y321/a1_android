package com.yuyin.live.ui.home.adapter;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.base.adapter.OnItemClickListener;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnUtils;
import com.hn.library.view.edit.HnSkinTextView;
import com.reslibrarytwo.model.HnHomeCateRoomModel;
import com.yuyin.live.R;
import com.yuyin.live.room.TtRoomConstans;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 首页房间适配器
 */

public class HnHomeCateRoomAdapter extends BaseQuickAdapter<HnHomeCateRoomModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {

    private Map<String, String> mTabBgMap = new HashMap<>();

    private Map<String, String> mTabNameMap = new HashMap<>();

    public void setTabBgMap(Map<String, String> mTabBgMap) {
        this.mTabBgMap = mTabBgMap;
    }

    public void setTabNameMap(Map<String, String> mTabNameMap) {
        this.mTabNameMap = mTabNameMap;
    }

    @Override
    public int getDefItemCount() {
        return super.getDefItemCount();
    }

    public HnHomeCateRoomAdapter(@Nullable List<HnHomeCateRoomModel.DBean.ListBean> data) {
        super(R.layout.adapter_home_party_item, data);
    }

    public static String defaultTagUrl = "";

    @Override
    protected void convert(BaseViewHolder helper, HnHomeCateRoomModel.DBean.ListBean item) {
        FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvImg), item.getRoom_cover(), 80);
//        helper.setGone(R.id.mRlSuo, !"Y".equals(item.getRoom_auth_flg()));
        helper.setText(R.id.mTvName, item.getRoom_name());
        helper.setText(R.id.mTvRoomId, "ID " + item.getRoom_number());
        if (TtRoomConstans.isGoodRoomNumber(item.getRoom_number_pretty_flg(), "")) {
            ((HnSkinTextView) helper.getView(R.id.mTvRoomId)).setLeftDrawable(R.drawable.icon_goodnumber_type);
        } else {
            ((HnSkinTextView) helper.getView(R.id.mTvRoomId)).setLeftDrawable(0);
        }
        helper.setVisible(R.id.mIvPk, "Y".equals(item.getIn_pk_flg()));


        String tagUrl = mTabBgMap.get(item.getRoom_party_category_id());
        if (TextUtils.isEmpty(tagUrl)){
            tagUrl = defaultTagUrl;
        }
        if (TextUtils.isEmpty(tagUrl)) {
//            FrescoExtKt.setControllerDefRes(helper.getView(R.id.ivTagType), R.drawable.icon_home_room_type_def);
        } else {
            FrescoExtKt.setControllerDefUrl(helper.getView(R.id.ivTagType), tagUrl);
        }

        //boss位
        if (TextUtils.isEmpty(item.getBoss_avatar())) {
            helper.findView(R.id.layoutHeader).setBackground(null);
            FrescoExtKt.setControllerDefRes(helper.getView(R.id.bossHeader), R.drawable.icon_room_home_item_seat);
//            FrescoExtKt.setControllerDefRes(helper.getView(R.id.ivTagType), R.drawable.icon_home_room_type_def);
        } else {
            helper.findView(R.id.layoutHeader).setBackground(getContext().getDrawable(R.drawable.shape_boss_circle));
            FrescoExtKt.setControllerDefUrl(helper.getView(R.id.bossHeader), item.getBoss_avatar());
        }

        if (TextUtils.isEmpty(item.getRoom_tag_icon())) {
            helper.setGone(R.id.mIvLab,true);
        } else {
            helper.setGone(R.id.mIvLab,false);
            FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvLab),item.getRoom_tag_icon() );
        }

        TextView mTvNum = helper.getView(R.id.mTvNum);
        mTvNum.setText(HnUtils.setTwoPointsParty(item.getRoom_hot_value()));
        mTvNum.setTypeface(Typeface.createFromAsset(getContext().getAssets(), "fonts/DIN_Alternate_Bold.ttf"));


        RecyclerView rvHead = helper.getView(R.id.rvRoomHead);//头像
        HnHomeLiveRoomHeadAdapter adapter = new HnHomeLiveRoomHeadAdapter(item.getRoom_seat_list());
        rvHead.setLayoutManager(new HnLinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false){
            @Override
            public boolean canScrollVertically() {
                return false;
            }

            @Override
            public boolean canScrollHorizontally() {
                return false;
            }
        });
        if (rvHead.getItemDecorationCount() == 0) {
            rvHead.addItemDecoration(new RecyclerView.ItemDecoration() {
                @Override
                public void getItemOffsets(@NonNull Rect outRect, @NonNull View view, @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
                    int currentPosition = parent.getChildAdapterPosition(view);
                    if (currentPosition > 0) {
                        outRect.left = HnUtils.dip2px(getContext(), -4);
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


//        if (!TextUtils.isEmpty(item.getRoom_cover_gif()) && item.getRoom_cover_gif().toLowerCase().startsWith("http")) {
//            FrescoConfig.getGlideGifNoRoundControllerMin(getContext(), helper.getView(R.id.mIvImageGif), item.getRoom_cover_gif());
//            helper.setVisible(R.id.mIvImageGif, true);
//        } else {
//            helper.setVisible(R.id.mIvImageGif, false);
//        }

        if (TextUtils.isEmpty(item.getRoom_show_tag())) {
            helper.setGone(R.id.ivRankTop, true);
            helper.setGone(R.id.ivRankTop2, true);
        } else {
            helper.setGone(R.id.ivRankTop, false);
            helper.setGone(R.id.ivRankTop2, true);
            switch (item.getRoom_show_tag()) {
                case "new_room":
                    helper.setImageResource(R.id.ivRankTop, R.drawable.icon_party_home_new);
                    break;
                case "first_place":
                    helper.setImageResource(R.id.ivRankTop, R.drawable.icon_party_home_pk_1);
                    break;
                case "second_place":
                    helper.setImageResource(R.id.ivRankTop, R.drawable.icon_party_home_pk_2);
                    break;
                case "third_place":
                    helper.setImageResource(R.id.ivRankTop, R.drawable.icon_party_home_pk_3);
                    break;
                case "first_sort":
                    helper.setImageResource(R.id.ivRankTop, R.drawable.icon_party_home_hot_1);
                    break;
                case "second_sort":
                    helper.setImageResource(R.id.ivRankTop, R.drawable.icon_party_home_hot_2);
                    break;
                case "third_sort":
                    helper.setImageResource(R.id.ivRankTop, R.drawable.icon_party_home_hot_3);
                    break;
                case "activity_room_first"://冠军标签
                    helper.setGone(R.id.ivRankTop, true);
                    helper.setGone(R.id.ivRankTop2, false);
                    helper.setImageResource(R.id.ivRankTop2, R.drawable.icon_party_home_activity_1);
                    break;
                case "activity_room_second"://亚军标签
                    helper.setGone(R.id.ivRankTop, true);
                    helper.setGone(R.id.ivRankTop2, false);
                    helper.setImageResource(R.id.ivRankTop2, R.drawable.icon_party_home_activity_2);
                    break;
                case "activity_room_third"://季军标签
                    helper.setGone(R.id.ivRankTop, true);
                    helper.setGone(R.id.ivRankTop2, false);
                    helper.setImageResource(R.id.ivRankTop2, R.drawable.icon_party_home_activity_3);
                    break;
                default:
                    helper.setGone(R.id.ivRankTop, true);
                    break;
            }
        }
    }

    private OnRvClickListener onRvClickListener;

    public void setOnRvClickListener(OnRvClickListener onRvClickListener) {
        this.onRvClickListener = onRvClickListener;
    }

    public interface OnRvClickListener {
        void onClick(int position);
    }


}
