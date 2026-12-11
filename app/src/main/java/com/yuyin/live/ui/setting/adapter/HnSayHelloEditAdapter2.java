package com.yuyin.live.ui.setting.adapter;

import android.graphics.drawable.AnimationDrawable;
import android.media.MediaPlayer;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.control.HnUserControl;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.utils.HnLogUtils;
import com.rance.chatui.util.MediaManager;
import com.reslibrarytwo.model.HnSkillSayHiModel;
import com.yuyin.live.R;

import org.jetbrains.annotations.NotNull;

public class HnSayHelloEditAdapter2 extends BaseQuickAdapter<HnSkillSayHiModel.DBean.ListBean, BaseViewHolder> {

    public HnSayHelloEditAdapter2() {
        super(R.layout.adapter_setting_edit_say_hello_item);
        addChildClickViewIds(R.id.tvStatus);
    }

    @Override
    protected void convert(@NotNull BaseViewHolder holder, HnSkillSayHiModel.DBean.ListBean item) {
        FrescoExtKt.setControllerDefUrlNoPlace(holder.getView(R.id.ivHeader), HnUserControl.getInstance().getUserAvatar());
        if ("1".equals(item.getCategory())){
            //语音
            holder.setGone(R.id.tvContent,true);
            holder.setGone(R.id.rlVoice,false);
            holder.setText(R.id.tvVoice,item.getVoice_duration() + "”");
        }else {
            //文字
            holder.setGone(R.id.tvContent,false);
            holder.setGone(R.id.rlVoice,true);
            holder.setText(R.id.tvVoice,"");
        }

        ((TextView)holder.getView(R.id.tvContent)).setText(item.getContent());
        ((TextView)holder.getView(R.id.tvContent)).setBackground(ContextCompat.getDrawable(getContext(),0 == item.getId() ? R.drawable.shape_chat_right_bg : R.drawable.shape_chat_right_bg_gray));
        ((TextView)holder.getView(R.id.tvContent)).setTextColor(ContextCompat.getColor(getContext(),0 == item.getId() ? R.color.comm_text_color_white : R.color.comm_text_color_black));

        holder.setGone(R.id.tvStatus,0 == item.getId());
        if ("0".equals(item.getStatus())){
            holder.setText(R.id.tvStatus,"审核中");
        }else if ("1".equals(item.getStatus())){
            holder.setText(R.id.tvStatus,"删除");
        }else {
            holder.setText(R.id.tvStatus,"");
        }



        if (item.isPlaying()){
            ((ImageView)holder.getView(R.id.iv_voice_tint)).setImageResource(R.drawable.voice_edit_say_hi);
            ((AnimationDrawable)((ImageView)holder.getView(R.id.iv_voice_tint)).getDrawable()).start();
            MediaManager.pause();
            HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
            MediaManager.release();
            MediaManager.playSound(item.getContent(), mp -> {
                HnLogUtils.e("","播放完成");
                ((ImageView) holder.getView(R.id.iv_voice_tint)).setImageResource(R.drawable.chat_yy3_black);
                MediaManager.pause();
                HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
                MediaManager.release();
            });
        }else {
            ((ImageView)holder.getView(R.id.iv_voice_tint)).setImageResource(R.drawable.chat_yy3_black);
            MediaManager.pause();
            HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
            MediaManager.release();
        }
    }

    public void stopVoicePlay(){
        MediaManager.pause();
        HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
        MediaManager.release();
        for (HnSkillSayHiModel.DBean.ListBean bean : getData()){
            bean.setPlaying(false);
        }
        notifyDataSetChanged();
    }
}
