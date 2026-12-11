package com.yuyin.live.room.adapter;

import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.coorchice.library.SuperTextView;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.utils.HnToastUtils;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.event.HnEmojiEvent;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnRoomMicEmjioModel;
import com.yuyin.live.R;

import org.greenrobot.eventbus.EventBus;

import java.util.List;

/**
 */

public class HnMicEmojiAdapter extends BaseQuickAdapter<HnRoomMicEmjioModel.DBean.ListBean, BaseViewHolder> {
    private String mRoomId;

    public HnMicEmojiAdapter(String mRoomId, @Nullable List<HnRoomMicEmjioModel.DBean.ListBean> data) {
        super(R.layout.adapter_mic_emoji, data);
        this.mRoomId = mRoomId;
    }

    @Override
    protected void convert(BaseViewHolder helper, HnRoomMicEmjioModel.DBean.ListBean item) {
        FrescoExtKt.setControllerDefUrlNoPlace(helper.getView(R.id.mIvHead), item.getSeat_emoticon_icon());
        helper.setText(R.id.mTvName, item.getSeat_emoticon_name());

        helper.getView(R.id.mLlClick).setOnClickListener(view -> {
            if ("N".equals(item.getNobility_flg()) ||
                    ("Y".equals(item.getNobility_flg()) && "Y".equals(item.getNobility_show_flg()))) {
                EventBus.getDefault().post(new HnEmojiEvent(item.getSeat_emoticon_id(), item.getSeat_emoticon_gif()));
                sendEmoji(item.getSeat_emoticon_id());
            } else {
                HnToastUtils.showCenterToast("该表情是" + item.getNobility_name() + "专属表情哦");
            }
        });
        if ("Y".equals(item.getNobility_flg())) {
            helper.setGone(R.id.mLabel,false);
            helper.setText(R.id.mLabel,item.getNobility_name());
            if ("Y".equals(item.getNobility_show_flg())) {
                helper.setGone(R.id.mIvSuo,true);
                ((SuperTextView) helper.getView(R.id.mLabel)).setSolid(ContextCompat.getColor(getContext(),R.color.main_color_theme));
                ((SuperTextView) helper.getView(R.id.mLabel)).setTextColor(ContextCompat.getColor(getContext(),R.color.comm_text_color_white));
                helper.getView(R.id.mIvHead).setAlpha(1f);
            } else {
                helper.setGone(R.id.mIvSuo,false);

                ((SuperTextView) helper.getView(R.id.mLabel)).setSolid(ContextCompat.getColor(getContext(),R.color.main_color_theme_tra_50));
                ((SuperTextView) helper.getView(R.id.mLabel)).setTextColor(0x7fffffff);
                helper.getView(R.id.mIvHead).setAlpha(0.5f);
            }
        } else {
            helper.setGone(R.id.mLabel,true);
            helper.setGone(R.id.mIvSuo,true);

            ((SuperTextView) helper.getView(R.id.mLabel)).setSolid(ContextCompat.getColor(getContext(),R.color.main_color_theme));
            ((SuperTextView) helper.getView(R.id.mLabel)).setTextColor(ContextCompat.getColor(getContext(),R.color.comm_text_color_white));
            helper.getView(R.id.mIvHead).setAlpha(1f);
        }
    }

    private void sendEmoji(String emoticon_id) {

        HnHashMap map = new HnHashMap();
        map.put("emoticon_id", emoticon_id);
        map.put("room_id", mRoomId);
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_SENDSEATEMOTICON))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        HnToastUtils.showToastShort(msg);
                    }
                });

    }

}
