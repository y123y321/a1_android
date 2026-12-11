package com.yuyin.live.widget;

import android.app.Activity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.hn.library.banner.convenientbanner.holder.Holder;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.utils.HnUiUtils;
import com.reslibrarytwo.model.HnPartyPkRankRoomModel;
import com.yuyin.live.R;
import com.hn.library.ext.ExtKt;
import com.yuyin.live.room.activity.HnRoomEnterActivity;

/**
 */

public class HnBannerPkingHolderView extends Holder<HnPartyPkRankRoomModel.DBean.ListBean> {

    private TextView mTvRoom;
    private FrescoImageView mIvRoom;
    private TextView mTvAcceptRoom;
    private FrescoImageView mIvAcceptRoom;
    private LinearLayout llRoom;
    private LinearLayout llAcceptRoom;
    private Activity activity;

    public HnBannerPkingHolderView(Activity activity,View itemView) {
        super(itemView);
        this.activity = activity;
    }

    @Override
    protected void initView(View itemView) {
        mTvRoom = itemView.findViewById(R.id.mTvRoom);
        mIvRoom = itemView.findViewById(R.id.mIvRoom);
        mTvAcceptRoom = itemView.findViewById(R.id.mTvAcceptRoom);
        mIvAcceptRoom = itemView.findViewById(R.id.mIvAcceptRoom);
        llRoom = itemView.findViewById(R.id.llRoom);
        llAcceptRoom = itemView.findViewById(R.id.llAcceptRoom);
    }

    @Override
    public void updateUI(HnPartyPkRankRoomModel.DBean.ListBean data) {
        try {
            if (data != null){
                if (mTvRoom != null){
                    mTvRoom.setText(data.getRoom_name());
                }
                if (mTvAcceptRoom != null){
                    mTvAcceptRoom.setText(data.getAccept_room_name());
                }
                if (mIvRoom != null){
                    FrescoExtKt.setControllerDefStatic(mIvRoom,data.getRoom_cover(),FrescoExtKt.Width_Size_Max);
                }
                if (mIvAcceptRoom != null){
                    FrescoExtKt.setControllerDefStatic(mIvAcceptRoom,data.getAccept_room_cover(),FrescoExtKt.Width_Size_Max);
                }
                if (llRoom != null){
                    ExtKt.onClick(llRoom,1000, LinearLayout -> {
                        if (activity != null){
                            HnRoomEnterActivity.luncher(activity,data.getRoom_id(),false,"","");
                        }
                        return null;
                    });
                }
                if (llAcceptRoom != null){
                    ExtKt.onClick(llAcceptRoom,1000, LinearLayout -> {
                        if (activity != null){
                            HnRoomEnterActivity.luncher(activity,data.getAccept_room_id(),false,"","");
                        }
                        return null;
                    });
                }
            }
        } catch (Error | Exception e) {
            e.printStackTrace();
        }
    }
}