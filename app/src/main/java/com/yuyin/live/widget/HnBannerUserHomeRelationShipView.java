package com.yuyin.live.widget;

import com.hn.library.utils.HnColorfulNicknameUtil;

import android.graphics.Typeface;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import com.hn.library.banner.convenientbanner.holder.Holder;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.yuyin.live.R;
import com.hn.library.ext.ExtKt;
import com.hn.library.ext.ViewExtKt;
import com.yuyin.live.ui.relationship.model.HnRelationShipListModel;

/**
 */

public class HnBannerUserHomeRelationShipView extends Holder<HnRelationShipListModel.DBean.ListBean> {
    private LinearLayout llRelationCardRoot;
    private TextView tvRelationName;
    private ImageView ivRelationBorder;
    private FrescoImageView fivRelationHeader;
    private TextView tvRelationDays;
    private TextView tvRelationUserName;
    private TextView tvRelationLv;
    private OnUserHeadClickListener listener;

    public HnBannerUserHomeRelationShipView(View itemView,OnUserHeadClickListener listener) {
        super(itemView);
        this.listener = listener;
    }

    @Override
    protected void initView(View itemView) {
        llRelationCardRoot = itemView.findViewById(R.id.llRelationCardRoot);
        tvRelationName = itemView.findViewById(R.id.tvRelationName);
        ivRelationBorder = itemView.findViewById(R.id.ivRelationBorder);
        fivRelationHeader = itemView.findViewById(R.id.fivRelationHeader);
        tvRelationDays = itemView.findViewById(R.id.tvRelationDays);
        tvRelationUserName = itemView.findViewById(R.id.tvRelationUserName);
        tvRelationLv = itemView.findViewById(R.id.tvRelationLv);
    }

    /**
     *
     *  "5" -> "情侣"
     *  "3" -> "闺蜜"
     *  "2" -> "兄弟"
     *  "1" -> "小跟班"
     *  else -> "挚友"
     */
    @Override
    public void updateUI(HnRelationShipListModel.DBean.ListBean data) {
        try {
            if (llRelationCardRoot != null && ivRelationBorder != null){
                switch (data.getUser_intimacy_category_id()){
                    case "5":
                        ViewExtKt.setBackgroundSample(llRelationCardRoot,R.drawable.icon_userhome_relation_ship_lovers_bg,1);
                        ViewExtKt.setBitmapSample(ivRelationBorder,R.drawable.icon_relation_ship_lovers_wear_big,2);
                        if (tvRelationName != null){
                            tvRelationName.setTextColor(ContextCompat.getColor(tvRelationName.getContext(),R.color.color_relation_ship_lovers_text));
                        }
                        if (tvRelationDays != null){
                            tvRelationDays.setTextColor(ContextCompat.getColor(tvRelationDays.getContext(),R.color.color_relation_ship_lovers_text));
                        }
                        break;
                    case "3":
                        ViewExtKt.setBackgroundSample(llRelationCardRoot,R.drawable.icon_userhome_relation_ship_confidante_bg,1);
                        ViewExtKt.setBitmapSample(ivRelationBorder,R.drawable.icon_relation_ship_confidante_wear_big,2);
                        if (tvRelationName != null){
                            tvRelationName.setTextColor(ContextCompat.getColor(tvRelationName.getContext(),R.color.color_relation_ship_confidante_text));
                        }
                        if (tvRelationDays != null){
                            tvRelationDays.setTextColor(ContextCompat.getColor(tvRelationDays.getContext(),R.color.color_relation_ship_confidante_text));
                        }
                        break;
                    case "2":
                        ViewExtKt.setBackgroundSample(llRelationCardRoot,R.drawable.icon_userhome_relation_ship_brother_bg,1);
                        ViewExtKt.setBitmapSample(ivRelationBorder,R.drawable.icon_relation_ship_brother_wear_big,2);
                        if (tvRelationName != null){
                            tvRelationName.setTextColor(ContextCompat.getColor(tvRelationName.getContext(),R.color.color_relation_ship_brother_text));
                        }
                        if (tvRelationDays != null){
                            tvRelationDays.setTextColor(ContextCompat.getColor(tvRelationDays.getContext(),R.color.color_relation_ship_brother_text));
                        }
                        break;
                    case "1":
                        ViewExtKt.setBackgroundSample(llRelationCardRoot,R.drawable.icon_userhome_relation_ship_attendant_bg,1);
                        ViewExtKt.setBitmapSample(ivRelationBorder,R.drawable.icon_relation_ship_attendant_wear_big,2);
                        if (tvRelationName != null){
                            tvRelationName.setTextColor(ContextCompat.getColor(tvRelationName.getContext(),R.color.color_relation_ship_attendant_text));
                        }
                        if (tvRelationDays != null){
                            tvRelationDays.setTextColor(ContextCompat.getColor(tvRelationDays.getContext(),R.color.color_relation_ship_attendant_text));
                        }
                        break;
                    default:
                        ViewExtKt.setBackgroundSample(llRelationCardRoot,R.drawable.icon_userhome_relation_ship_friend_bg,1);
                        ViewExtKt.setBitmapSample(ivRelationBorder,R.drawable.icon_relation_ship_friend_wear_big,2);
                        if (tvRelationName != null){
                            tvRelationName.setTextColor(ContextCompat.getColor(tvRelationName.getContext(),R.color.color_relation_ship_friend_text));
                        }
                        if (tvRelationDays != null){
                            tvRelationDays.setTextColor(ContextCompat.getColor(tvRelationDays.getContext(),R.color.color_relation_ship_friend_text));
                        }
                        break;
                }
            }
            if (tvRelationName != null){
                tvRelationName.setText(data.getIntimacy_category_name());
            }
            if (fivRelationHeader != null){
                FrescoExtKt.setControllerDefUrlNoPlace(fivRelationHeader, data.getUser_avatar());
                ExtKt.onClick(fivRelationHeader,1000,frescoImageView -> {
                    if (listener != null){
                        listener.onHeadClick(data.getUser_id());
                    }
                    return null;
                });
            }
            if (tvRelationLv != null){
                tvRelationLv.setTypeface(Typeface.createFromAsset(tvRelationLv.getContext().getAssets(), "fonts/DIN_Alternate_Bold.ttf"));
                tvRelationLv.setText("LV" + data.getUser_level());
            }
            if (tvRelationDays != null){
//                tvRelationDays.setText(data.getBuild_duration() + "天");
                tvRelationDays.setText(data.getDayShowText(true));
            }
            if (tvRelationUserName != null){
                tvRelationUserName.setText( HnColorfulNicknameUtil.buildNickname(data.getUser_nickname(), data.getUser_colorful_nickname()));
            }

        } catch (Error | Exception ignored) {

        }
    }

    public interface OnUserHeadClickListener{
        void onHeadClick(String userId);
    }
}