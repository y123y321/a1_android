package com.yuyin.live.ui.userhome.adapter;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.text.TextUtils;
import android.view.View;

import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.utils.HnColorfulNicknameUtil;
import com.reslibrarytwo.model.HnUserHomeGiftWallModel;
import com.reslibrarytwo.model.HnUserMessageDetailModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;

import java.util.List;

public class HnUserGiftAdapter extends BaseQuickAdapter<HnUserHomeGiftWallModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {

    public HnUserGiftAdapter(@Nullable List<HnUserHomeGiftWallModel.DBean.ListBean> data) {
        super(R.layout.adapter_user_home_gift,data);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnUserHomeGiftWallModel.DBean.ListBean item) {
        FrescoExtKt.setControllerOriginal(helper.getView(R.id.mIvImage), item.getGift_log_gift_logo());
        helper.setText(R.id.mTvGiftName, item.getGift_log_gift_name());
        if ("0".equals(item.getTotal_number())){
            helper.setText(R.id.mTvGiftNum, "");
        }else {
            helper.setText(R.id.mTvGiftNum, "x" +item.getTotal_number());
        }


        if (!"get".equals(item.getType())){
            ColorMatrix matrix = new ColorMatrix();
            matrix.setSaturation(0);
            ColorMatrixColorFilter filter = new ColorMatrixColorFilter(matrix);
            ((FrescoImageView)helper.getView(R.id.mIvImage)).setColorFilter(filter);
            helper.findView(R.id.lockLayout).setVisibility(View.VISIBLE);
        }else {
            ((FrescoImageView)helper.getView(R.id.mIvImage)).clearColorFilter();
            helper.findView(R.id.lockLayout).setVisibility(View.GONE);
        }

        if(TextUtils.isEmpty(item.getProtector().getUser_nickname())){
            helper.setText(R.id.tvProtect,"暂无守护者");
        }else {
            String nickname = item.getProtector().getUser_nickname();
            String displayNickname = nickname.length() > 5 ? nickname.substring(0, 5) + "..." : nickname;
            helper.setText(R.id.tvProtect, HnColorfulNicknameUtil.buildNickname(
                    displayNickname, item.getProtector().getUser_colorful_nickname()));
        }
        if (item.getProtector().getUser_nickname() != null) {
            helper.setText(R.id.tvProtect, HnColorfulNicknameUtil.buildNickname(
                    item.getProtector().getUser_nickname(),
                    item.getProtector().getUser_colorful_nickname()));
        }
        if(item.getProtector()==null&&item.getProtector().getUser_nickname()==null){
            FrescoExtKt.setControllerDefRes(helper.getView(R.id.ivProtect), R.drawable.icon_def_place_one);
        }else {
            helper.findView(R.id.lvProtect).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    HnUserHomeActivity.luncher(getContext(), item.getProtector().getUser_id());
                }
            });
            FrescoExtKt.setControllerOriginal(helper.getView(R.id.ivProtect), item.getProtector().getUser_avatar());
        }

        //tag:1=全服、2=爵位、3=表白、4=活动、5=稀有、0=空
        if (!TextUtils.isEmpty(item.getTag())){
            switch (item.getTag()){
                case "1":
                    helper.getView(R.id.mTvAllRoom).setVisibility(View.VISIBLE);
                    helper.getView(R.id.mLabel).setVisibility(View.INVISIBLE);
                    helper.getView(R.id.mTvWall).setVisibility(View.INVISIBLE);
                    helper.getView(R.id.mTvActivity).setVisibility(View.INVISIBLE);
                    break;
                case "2":
                    helper.getView(R.id.mTvAllRoom).setVisibility(View.INVISIBLE);
                    helper.getView(R.id.mLabel).setVisibility(View.VISIBLE);
                    helper.getView(R.id.mTvWall).setVisibility(View.INVISIBLE);
                    helper.getView(R.id.mTvActivity).setVisibility(View.INVISIBLE);
                    break;
                case "3":
                    helper.getView(R.id.mTvAllRoom).setVisibility(View.INVISIBLE);
                    helper.getView(R.id.mLabel).setVisibility(View.INVISIBLE);
                    helper.getView(R.id.mTvWall).setVisibility(View.VISIBLE);
                    helper.getView(R.id.mTvActivity).setVisibility(View.INVISIBLE);
                    break;
                case "4":
                    helper.getView(R.id.mTvAllRoom).setVisibility(View.INVISIBLE);
                    helper.getView(R.id.mLabel).setVisibility(View.INVISIBLE);
                    helper.getView(R.id.mTvWall).setVisibility(View.INVISIBLE);
                    helper.getView(R.id.mTvActivity).setVisibility(View.VISIBLE);
                    break;
                default:
                    helper.getView(R.id.mTvAllRoom).setVisibility(View.INVISIBLE);
                    helper.getView(R.id.mLabel).setVisibility(View.INVISIBLE);
                    helper.getView(R.id.mTvWall).setVisibility(View.INVISIBLE);
                    helper.getView(R.id.mTvActivity).setVisibility(View.INVISIBLE);
                    break;
            }
        }else {
            helper.getView(R.id.mTvAllRoom).setVisibility(View.INVISIBLE);
            helper.getView(R.id.mLabel).setVisibility(View.INVISIBLE);
            helper.getView(R.id.mTvWall).setVisibility(View.INVISIBLE);
            helper.getView(R.id.mTvActivity).setVisibility(View.INVISIBLE);
        }
    }

    @Override
    public int getDefItemCount() {
        return super.getDefItemCount();
    }
}
