package com.rance.chatui.adapter.holder;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.utils.HnFileUtils;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.utils.DataTimeUtils;
import com.rance.chatui.R;
import com.rance.chatui.enity.IMessage;
import com.rance.chatui.enity.MessageType;

import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.annotations.NonNull;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;

/**
 * Copyright (C) 2018,  All rights reserved.
 * 项目名称：IMLib
 * 类描述：
 * 创建人：kevinxie
 * 创建时间：2018/2/3 9:48
 * 修改人：
 * 修改时间：2018/2/3 9:48
 * 修改备注：
 * Version:  1.0.0
 */

public class ReceiveVideoMsgHolder extends ChatLogBaseHolder {

    private FrescoImageView mIvAvatar,mIvHeadWear;
    private TextView mTvNick;
    private FrescoImageView mIvMsgContent;
    private TextView mTvDate;
    private ImageView mIvVip;

    public static ChatLogBaseHolder createHolder(ViewGroup parent, OnAvatarClickListener onAvatarClickListener, OnMsgClickListener onMsgClickListener, OnMsgLongClickListener onMsgLongClickListener) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_receive_video_msg, parent, false);
        return new ReceiveVideoMsgHolder(itemView, onAvatarClickListener, onMsgClickListener, onMsgLongClickListener);
    }

    private ReceiveVideoMsgHolder(View itemView, OnAvatarClickListener onAvatarClickListener, OnMsgClickListener onMsgClickListener, OnMsgLongClickListener onMsgLongClickListener) {
        super(itemView, onAvatarClickListener, onMsgClickListener, onMsgLongClickListener);
        initView(itemView);
    }

    private void initView(View itemView) {
        mIvAvatar =  itemView.findViewById(R.id.iv_avatar);
        mIvHeadWear =  itemView.findViewById(R.id.mIvHeadWear);
        mTvNick =  itemView.findViewById(R.id.tv_nick);
        mIvMsgContent =  itemView.findViewById(R.id.iv_msg_content);
        mTvDate =  itemView.findViewById(R.id.tv_date);
        mIvVip =  itemView.findViewById(R.id.mIvVip);
        mIvAvatar.setOnClickListener(this);
        mIvMsgContent.setOnClickListener(this);
        mIvMsgContent.setOnLongClickListener(this);
    }

    @Override
    public void setData(final IMessage data, boolean showTime) {
        super.setData(data, showTime);
        if (showTime) {
            mTvDate.setVisibility(View.VISIBLE);
        } else {
            mTvDate.setVisibility(View.GONE);
        }

           FrescoExtKt.setControllerDefUrl(mIvAvatar,data.getHeader());

        if (data.getImMessage().getFromUser() != null && !TextUtils.isEmpty(data.getImMessage().getFromUser().getUser_frame_source())) {
            mIvHeadWear.setVisibility(View.VISIBLE);
            FrescoExtKt.setControllerHeadWear(mIvHeadWear, data.getImMessage().getFromUser().getUser_frame_source());
        } else {
            mIvHeadWear.setVisibility(View.GONE);
        }

        if (MessageType.READ_DESTORY.equals(data.getReadType())) {
            FrescoExtKt.setControllerDefRes(mIvMsgContent,R.drawable.icon_msg_destory);
        } else if (MessageType.READ_ONCE.equals(data.getReadType())) {
            if (TextUtils.isEmpty(data.getImMessage().getFile().getVideoCoverUrl())) {
               FrescoExtKt.setControllerBlurRes(mIvMsgContent,R.drawable.icon_def_place_one,8,100);
            } else {
               FrescoExtKt.setControllerBlur(mIvMsgContent,data.getImMessage().getFile().getVideoCoverUrl(),8,100);
            }
        } else {
            if (TextUtils.isEmpty(data.getImMessage().getFile().getVideoCoverUrl())) {
                if (!TextUtils.isEmpty(data.getFileUrl())) {
                    Observable.just(data.getFileUrl())
                            .map(new Function<String, Object>() {
                                @Override
                                public Object apply(@NonNull String url) throws Exception {
                                    if (HnFileUtils.createVideoThumbnail(url, 80, 80) == null) {
                                        return data.getFileUrl();
                                    }
                                    return HnFileUtils.createVideoThumbnail(url, 80, 80);
                                }
                            })
                            .observeOn(AndroidSchedulers.mainThread())
                            .subscribeOn(Schedulers.io())
                            .subscribe(new Consumer<Object>() {
                                @Override
                                public void accept(Object bitmap) throws Exception {
                                    if (bitmap != null && mIvMsgContent != null)
                                        if (!data.getFileUrl().equals(bitmap))
                                            mIvMsgContent.setImageBitmap((Bitmap) bitmap);
                                }
                            });
                }
            } else {
              FrescoExtKt.setControllerDefUrl(mIvMsgContent,data.getImMessage().getFile().getVideoCoverUrl());
            }
        }

//        mTvDate.setText(DataTimeUtils.getTimestampString(data.getTime()));
        //时间
        if (data.getTime() > 0) {
            mTvDate.setText(DataTimeUtils.timecha(data.getTime() + ""));
        } else {
            mTvDate.setText(DataTimeUtils.timecha(System.currentTimeMillis() / 1000 + ""));
        }
    }


}
