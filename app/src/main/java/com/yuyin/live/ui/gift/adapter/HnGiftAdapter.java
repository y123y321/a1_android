package com.yuyin.live.ui.gift.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.coorchice.library.SuperTextView;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.fresco.FrescoImageView;
import com.reslibrarytwo.event.HnGiftEvent;
import com.reslibrarytwo.model.HnGiftListModel;
import com.reslibrarytwo.model.HnMallListModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.gift.dialog.HnGiftDialog;
import com.yuyin.live.ui.gift.HnGiftWallEvent;

import org.greenrobot.eventbus.EventBus;

import java.util.List;


/**
 *
 */
public class HnGiftAdapter extends RecyclerView.Adapter<HnGiftAdapter.ViewHolder> {

    private List<HnGiftListModel.DBean.GiftBean.ItemsBean> mData;
    private ScaleAnimation animation;
    private Context mContext;
    private long mClickTime=0;
    private boolean fansGroupClickable;
    private String fansLv;

    public void setFansLv(String fansLv){
        this.fansLv = fansLv;
    }

    public HnGiftAdapter(Context context, List<HnGiftListModel.DBean.GiftBean.ItemsBean> data) {
        this.mContext = context;
        this.mData = data;
        initAnimation(context);
    }

    public HnGiftAdapter(Context context, List<HnGiftListModel.DBean.GiftBean.ItemsBean> data,boolean fansGroupClickable,String fansLv) {
        this.mContext = context;
        this.mData = data;
        this.fansGroupClickable = fansGroupClickable;
        this.fansLv = fansLv;
        initAnimation(context);
    }

    @Override
    public int getItemCount() {
        return mData.size();
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View view = LayoutInflater.from(mContext).inflate(R.layout.adapter_item_gift, viewGroup, false);
        ViewHolder viewHolder = new ViewHolder(view);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, @SuppressLint("RecyclerView") int position) {
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if ("-965".equals(mData.get(position).getGift_id())) {
                    HnGiftWallEvent event = new HnGiftWallEvent();
                    event.setType("relation");
                    EventBus.getDefault().post(event);
                    return;
                }
                if(System.currentTimeMillis()-mClickTime<300){
                    return;
                }
                mClickTime=System.currentTimeMillis();

                if (!fansGroupClickable){
                    if (!TextUtils.isEmpty(mData.get(position).getGift_fans_group_level())
                            && !"0".equals(mData.get(position).getGift_fans_group_level())){
                        HnToastUtils.showCenterToast("粉丝团礼物只能赠送单人");
                        return;
                    }
                }

                if (!TextUtils.isEmpty(mData.get(position).getGift_fans_group_level())
                        && !TextUtils.isEmpty(fansLv)){
                    try {
                        //点击的是粉团礼物
                        int gift_level = Integer.parseInt(mData.get(position).getGift_fans_group_level());
                        if (gift_level > 0){
                            int my_level = Integer.parseInt(fansLv);
                            if (my_level < gift_level){
                                HnToastUtils.showCenterToast("该礼物需要该粉丝团牌子" + gift_level + "级以上才能赠送");
                                return;
                            }
                        }
                    }catch (Exception e){}
                }

                if ("N".equals(mData.get(position).getNobility_flg()) ||
                        ("Y".equals(mData.get(position).getNobility_flg()) && "Y".equals(mData.get(position).getNobility_show_flg()))) {
                    HnGiftListModel.DBean.GiftBean.ItemsBean item = mData.get(position);
                    HnGiftEvent giftEvent = new HnGiftEvent(
                            item.getGift_id(),
                            item.getGift_name(),
                            item.getGift_coin(),
                            item.getGift_logo(),
                            item.getGift_source(),
                            item.getGift_score(),
                            !HnMallListModel.BuyTypeCoin.equals(item.getGift_buy_category()),
                            "Y".equals(item.getGift_draw_flg()),
                            "Y".equals(item.getGift_love_wall_flg()),
                            item.getLove_wall_show_time(),
                            item.getGoods_category(),
                            "Y".equals(item.getGift_continuous_flg()),
                            item.getGift_fans_group_level()
                    );
                    boolean blindBoxV2 = HnGiftDialog.GIFT_BlindBoxV2.equals(item.getGoods_category())
                            || "Y".equals(item.getBlind_box_v2_flg());
                    if (blindBoxV2) {
                        giftEvent.setGiftType(HnGiftDialog.GIFT_BlindBoxV2);
                        giftEvent.setCanDouble(false);
                        giftEvent.setBlindBoxV2ConfigId(item.getBlind_box_v2_config_id());
                        giftEvent.setBlindBoxV2Name(item.getBlind_box_v2_name());
                        giftEvent.setBlindBoxV2Logo(item.getBlind_box_v2_logo());
                        giftEvent.setBlindBoxV2OpenUrl(item.getBlind_box_v2_open_url());
                        giftEvent.setBlindBoxV2RuleUrl(item.getBlind_box_v2_rule_url());
                        giftEvent.setBlindBoxV2RuleImageUrl(item.getBlind_box_v2_rule_image_url());
                        giftEvent.setBlindBoxV2DrawCost(item.getBlind_box_v2_draw_cost());
                    }
                    EventBus.getDefault().post(giftEvent);

                    if (blindBoxV2) {
                        // 盲盒使用独立信息条，不能进入普通礼物规则提示。
                    } else if ("Y".equals(mData.get(position).getGift_love_wall_flg())) {
                        EventBus.getDefault().post(new HnGiftWallEvent( HnGiftDialog.GIFT_Wall, mData.get(position).getLove_wall_show_time(),
                                true, mData.get(position).getTitle_rule_url(),mData.get(position).getTitle_gift_logo()));
                    } else if (HnGiftDialog.GIFT_Treasure.equals(mData.get(position).getGoods_category())) {
                        EventBus.getDefault().post(new HnGiftWallEvent( HnGiftDialog.GIFT_Treasure, mData.get(position).getTitle_show(),
                                true, mData.get(position).getTitle_rule_url(),mData.get(position).getTitle_gift_logo()));
                    }else if(!TextUtils.isEmpty(mData.get(position).getTitle_show())){
                        EventBus.getDefault().post(new HnGiftWallEvent( HnGiftDialog.GIFT_Title, mData.get(position).getTitle_show(),
                                true, mData.get(position).getTitle_rule_url(),mData.get(position).getTitle_gift_logo()));
                    }else {
                        EventBus.getDefault().post(new HnGiftWallEvent(null, "0", false, null,null));
                    }
                } else {
                    HnToastUtils.showCenterToast("该礼物是" + mData.get(position).getNobility_name() + "专属礼物哦");
                }
            }
        });
        holder.mTvActivity.setVisibility("Y".equals(mData.get(position).getGift_activity_flg()) ? View.VISIBLE : View.GONE);
        holder.mTvWeekStar.setVisibility("Y".equals(mData.get(position).getWeek_gift_flg()) ? View.VISIBLE : View.GONE);
        holder.mTvCanScrawl.setVisibility("Y".equals(mData.get(position).getGift_draw_flg()) ? View.VISIBLE : View.GONE);
        holder.mTvWall.setVisibility("Y".equals(mData.get(position).getGift_love_wall_flg()) ? View.VISIBLE : View.GONE);
        holder.mLabelView.setVisibility("Y".equals(mData.get(position).getNobility_flg()) ? View.VISIBLE : View.GONE);
        holder.mTvAllRoom.setVisibility("Y".equals(mData.get(position).getGift_all_room_scroll_flg()) ? View.VISIBLE : View.GONE);
        holder.mTvHeadTitle.setVisibility("Y".equals(mData.get(position).getUser_title_flg()) ? View.VISIBLE : View.GONE);
        holder.mTvReturn.setVisibility("Y".equals(mData.get(position).getGift_return_site_flg()) ? View.VISIBLE : View.GONE);

        if(TextUtils.isEmpty(mData.get(position).getGift_magical_source())){
            holder.mTvMagical.setVisibility(View.GONE);
        }else {
            holder.mTvMagical.setVisibility(View.VISIBLE);
            holder.mTvMagical.setBackgroundResource("Y".equals(mData.get(position).getGift_magical_decr_heart_value_flg())?
                    R.drawable.shape_gift_magical_2:R.drawable.shape_gift_magical_1);
        }

        if (HnGiftDialog.RedpacketId.equals(mData.get(position).getGift_id())) {
            FrescoExtKt.setControllerDefRes(holder.mIvGift, R.drawable.icon_gift_redpacket);
            holder.mTvGiftName.setText("发红包");
        } else {
            if ("-965".equals(mData.get(position).getGift_logo())) {
                FrescoExtKt.setControllerDefRes(holder.mIvGift, R.drawable.icon_qm);
            } else {
                FrescoExtKt.setControllerOriginal(holder.mIvGift, mData.get(position).getGift_logo());
            }
            holder.mTvGiftName.setText(mData.get(position).getGift_name());
        }

        if (TextUtils.isEmpty(mData.get(position).getGift_buy_category())) {
            holder.mTvGiftCoin.setVisibility(View.INVISIBLE);
        } else {
            holder.mTvGiftCoin.setVisibility(View.VISIBLE);
            if (!HnMallListModel.BuyTypeCoin.equals(mData.get(position).getGift_buy_category())) {
//            holder.mTvGiftCoin.setText(mData.get(position).getGift_score() + HnUiUtils.getString(R.string.integral));
                holder.mTvGiftCoin.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_tt_integral_gray, 0, 0, 0);
                holder.mTvGiftCoin.setText(mData.get(position).getGift_score());
            } else {
                holder.mTvGiftCoin.setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_coin_36, 0, 0, 0);
                holder.mTvGiftCoin.setText(mData.get(position).getGift_coin());
//            holder.mTvGiftCoin.setText(mData.get(position).getGift_coin() + HnAppConfigUtil.getmConfihBean().getCoin_name());
            }
        }


        if (mData.get(position).isCheck()) {
            if (animation == null) initAnimation(mContext);
            holder.mIvGift.startAnimation(animation);
            holder.mTvGiftName.setSelected(true);
            holder.mLlClick.setBackgroundResource(R.drawable.shape_bg_gift_select);
            if (HnGiftDialog.RedpacketId.equals(mData.get(position).getGift_id())) {
                holder.mTvGiftCoin.setVisibility(View.INVISIBLE);
                holder.mTvGiftName.setTextColor(ContextCompat.getColor(mContext, R.color.gift_dialog_yellow));
            } else {
                holder.mTvGiftCoin.setVisibility(View.VISIBLE);
                holder.mTvGiftName.setTextColor(ContextCompat.getColor(mContext, R.color.comm_text_color_white));
            }
        } else {
            holder.mIvGift.clearAnimation();
            holder.mTvGiftName.setSelected(false);
            holder.mLlClick.setBackgroundResource(0);
            if (HnGiftDialog.RedpacketId.equals(mData.get(position).getGift_id())) {
                holder.mTvGiftCoin.setVisibility(View.INVISIBLE);
                holder.mTvGiftName.setTextColor(ContextCompat.getColor(mContext, R.color.gift_dialog_yellow));
            } else {
                holder.mTvGiftCoin.setVisibility(View.VISIBLE);
                holder.mTvGiftName.setTextColor(ContextCompat.getColor(mContext, R.color.comm_text_color_black_s));
            }
        }

        if (!fansGroupClickable){
            if (!TextUtils.isEmpty(mData.get(position).getGift_fans_group_level())
                    && !"0".equals(mData.get(position).getGift_fans_group_level())){
                //多人送礼 直接上锁
                holder.mTvGiftName.setCompoundDrawablesWithIntrinsicBounds(0,0,R.drawable.icon_gift_suo_new,0);
                holder.mIvGift.setAlpha(125);
                return;
            }
        }

        if (!TextUtils.isEmpty(mData.get(position).getGift_fans_group_level())
                && !"0".equals(mData.get(position).getGift_fans_group_level())
                && !TextUtils.isEmpty(fansLv)){
            try {
                int gift_level = Integer.parseInt(mData.get(position).getGift_fans_group_level());
                if (gift_level > 0){
                    //如果是粉团礼物，等级不够就上锁
                    holder.mTvFansGroup.setVisibility(View.VISIBLE);
                    if ("0".equals(mData.get(position).getGift_fans_group_level())){
                        //显示加入粉团
                        holder.mTvFansGroup.setText("加入粉团");
                    }else {
                        holder.mTvFansGroup.setText("Lv." + mData.get(position).getGift_fans_group_level());
                    }
                    int my_level = Integer.parseInt(fansLv);

                    if (my_level < gift_level){
                        holder.mTvGiftName.setCompoundDrawablesWithIntrinsicBounds(0,0,R.drawable.icon_gift_suo_new,0);
                        holder.mIvGift.setAlpha(125);
                    }else {
                        holder.mTvGiftName.setCompoundDrawablesWithIntrinsicBounds(0,0,0,0);
                        holder.mIvGift.setAlpha(255);
                    }
                }else {
                    holder.mTvFansGroup.setVisibility(View.GONE);
                    if ("Y".equals(mData.get(position).getNobility_flg())) {
                        holder.mLabelView.setText(mData.get(position).getNobility_name());
                        if ("Y".equals(mData.get(position).getNobility_show_flg())) {
                            holder.mTvGiftName.setCompoundDrawablesWithIntrinsicBounds(0,0,0,0);
//                holder.mIvSuo.setVisibility(View.GONE);
                            holder.mIvGift.setAlpha(255);
                        } else {
                            holder.mTvGiftName.setCompoundDrawablesWithIntrinsicBounds(0,0,R.drawable.icon_gift_suo_new,0);
//                holder.mIvSuo.setVisibility(View.VISIBLE);
                            holder.mIvGift.setAlpha(125);
                        }
                    } else {
//            holder.mIvSuo.setVisibility(View.GONE);
                        holder.mIvGift.setAlpha(255);
                        holder.mTvGiftName.setCompoundDrawablesWithIntrinsicBounds(0,0,0,0);
                    }
                }
            }catch (Exception e){}
        }else {
            holder.mTvFansGroup.setVisibility(View.GONE);
            if ("Y".equals(mData.get(position).getNobility_flg())) {
                holder.mLabelView.setText(mData.get(position).getNobility_name());
                if ("Y".equals(mData.get(position).getNobility_show_flg())) {
                    holder.mTvGiftName.setCompoundDrawablesWithIntrinsicBounds(0,0,0,0);
//                holder.mIvSuo.setVisibility(View.GONE);
                    holder.mIvGift.setAlpha(255);
                } else {
                    holder.mTvGiftName.setCompoundDrawablesWithIntrinsicBounds(0,0,R.drawable.icon_gift_suo_new,0);
//                holder.mIvSuo.setVisibility(View.VISIBLE);
                    holder.mIvGift.setAlpha(125);
                }
            } else {
//            holder.mIvSuo.setVisibility(View.GONE);
                holder.mIvGift.setAlpha(255);
                holder.mTvGiftName.setCompoundDrawablesWithIntrinsicBounds(0,0,0,0);
            }
        }
    }

    private void initAnimation(Context context) {
        animation = (ScaleAnimation) AnimationUtils.loadAnimation(context, R.anim.gift_anim);
    }

    /**
     * 清除列表选择状态
     */
    public void clearSelected(String id) {
        int i = -1;
        for (HnGiftListModel.DBean.GiftBean.ItemsBean bean : mData) {
            if (id.equals(bean.getGift_id())) {
                bean.setCheck(false);
                i = mData.indexOf(bean);
                break;
            }
        }
        //刷新UI
        if (i >= 0 && i < mData.size()) {
            notifyItemChanged(i);
        }
    }

    /**
     * 更新选中
     */
    public void updateSelected(String id) {
        int i = -1;
        for (HnGiftListModel.DBean.GiftBean.ItemsBean bean : mData) {
            if (id.equals(bean.getGift_id())) {
                bean.setCheck(true);
                i = mData.indexOf(bean);
                break;
            }
        }
        //刷新UI
        if (i >= 0 && i < mData.size()) {
            notifyItemChanged(i);
        }
    }


    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView mTvGiftCoin, mTvGiftName,mTvMagical,mTvFansGroup;
        FrescoImageView mIvGift;
        TextView mTvCanScrawl,mTvActivity,mTvWall, mTvWeekStar, mTvHeadTitle;
        ImageView mTvAllRoom;
        SuperTextView mLabelView,mTvReturn;
        ImageView mIvSuo;
        RelativeLayout mLlClick;

        ViewHolder(View view) {
            super(view);
            if (view != null) {
                mLlClick = view.findViewById(R.id.mLlClick);
                mTvGiftCoin = view.findViewById(R.id.mTvGiftCoin);
                mTvGiftName = view.findViewById(R.id.mTvGiftName);
                mIvGift = view.findViewById(R.id.mIvGift);
                mIvSuo = view.findViewById(R.id.mIvSuo);
                mLabelView = view.findViewById(R.id.mLabel);
                mTvCanScrawl = view.findViewById(R.id.mTvCanScrawl);
                mTvActivity = view.findViewById(R.id.mTvActivity);
                mTvWall = view.findViewById(R.id.mTvWall);
                mTvWeekStar = view.findViewById(R.id.mTvWeekStar);
                mTvAllRoom = view.findViewById(R.id.mTvAllRoom);
                mTvHeadTitle = view.findViewById(R.id.mTvHeadTitle);
                mTvMagical = view.findViewById(R.id.mTvMagical);
                mTvReturn = view.findViewById(R.id.mTvReturn);
                mTvFansGroup = view.findViewById(R.id.mTvFansGroup);
            }
        }
    }


}
