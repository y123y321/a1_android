package com.yuyin.live.ui.search.adapter;

import com.hn.library.utils.HnColorfulNicknameUtil;

import android.graphics.Color;
import android.graphics.drawable.AnimationDrawable;
import androidx.annotation.Nullable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.widget.ImageView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.utils.HnLogUtils;
import com.rance.chatui.util.MediaManager;
import com.reslibrarytwo.model.HnSkillUserListModel;
import com.yuyin.live.R;

import java.util.List;

public class HnSearchSkillAdapter extends BaseQuickAdapter<HnSkillUserListModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {
    private ImageView mIvVoicePlay,mIvVoiceTint;
    private boolean mVoicePlaying = false;
    private String mPlayVoiceUserId;
    private String keyword = "";
    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }
    public HnSearchSkillAdapter(@Nullable List<HnSkillUserListModel.DBean.ListBean> data) {
        super(R.layout.adapter_search_skill,data);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnSkillUserListModel.DBean.ListBean item) {
        FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvHead),item.getTechnician_cover());
        helper.setText(R.id.mTvName, HnColorfulNicknameUtil.buildNickname(item.getUser_nickname(), item.getUser_colorful_nickname()));

        if (!TextUtils.isEmpty(item.getUser_nickname())) {
            int bstart = item.getUser_nickname().indexOf(keyword);
            int bend = bstart + keyword.length();
            if(bstart>-1&&bend>-1){
                SpannableString spannableString = new SpannableString(item.getUser_nickname());
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF6B64")),bstart, bend, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                helper.setText(R.id.mTvName,spannableString);
            }else {
                helper.setText(R.id.mTvName, HnColorfulNicknameUtil.buildNickname(item.getUser_nickname(), item.getUser_colorful_nickname()));
            }
        }

        helper.setText(R.id.mTvSkillName,item.getSkill_name());
        helper.setText(R.id.mTvPrice, item.getTechnician_coin()+HnAppConfigUtil.getDiamondName() + "起");
        helper.setText(R.id.mTvLong, item.getTechnician_voice_duration() + "''");

        helper.getView(R.id.mRlSkillVoice).setOnClickListener(view -> {
            if (TextUtils.isEmpty(item.getTechnician_voice_intro())) return;
            if (!TextUtils.isEmpty(mPlayVoiceUserId)
                    && mPlayVoiceUserId.equals(item.getUser_id())
                    && mVoicePlaying) {
                mVoicePlaying = !mVoicePlaying;
                MediaManager.pause();
                HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
                MediaManager.release();
                if (mIvVoiceTint != null) {
                    mIvVoiceTint.setImageResource(R.drawable.skill_voice_min_00000);
                    mIvVoiceTint = null;
                }
                if (mIvVoicePlay != null) {
                    mIvVoicePlay.setImageResource(R.drawable.icon_manito_voice_play);
                    mIvVoicePlay = null;
                }
            } else {
                if (TextUtils.isEmpty(item.getTechnician_voice_intro())) return;
                mVoicePlaying = !mVoicePlaying;
                MediaManager.pause();
                HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
                MediaManager.release();
                mPlayVoiceUserId = item.getUser_id();

                if (mIvVoiceTint != null) {
                    mIvVoiceTint.setImageResource(R.drawable.skill_voice_min_00000);
                    mIvVoiceTint = null;
                }
                if (mIvVoicePlay != null) {
                    mIvVoicePlay.setImageResource(R.drawable.icon_manito_voice_play);
                    mIvVoicePlay = null;
                }
                mIvVoicePlay = helper.getView(R.id.mIvVoicePlay);
                mIvVoicePlay.setImageResource(R.drawable.icon_manito_voice_stop);

                mIvVoiceTint = helper.getView(R.id.mIvVoiceAnim);
                mIvVoiceTint.setImageResource(R.drawable.anim_skill_voice_min);
                ((AnimationDrawable) mIvVoiceTint.getDrawable()).start();


                MediaManager.playSound(item.getTechnician_voice_intro(), mp -> {
                    mVoicePlaying = false;
                    if (mIvVoiceTint != null) {
                        mIvVoiceTint.setImageResource(R.drawable.skill_voice_min_00000);
                    }
                    if (mIvVoicePlay != null) {
                        mIvVoicePlay.setImageResource(R.drawable.icon_manito_voice_play);
                    }
                });
            }
        });
    }

    public void setPlayingStop() {
        MediaManager.pause();
        HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
        MediaManager.release();
        mVoicePlaying = false;
        if (mIvVoiceTint != null) {
            mIvVoiceTint.setImageResource(R.drawable.skill_voice_min_00000);
            mIvVoiceTint = null;
        }
        if (mIvVoicePlay != null) {
            mIvVoicePlay.setImageResource(R.drawable.icon_manito_voice_play);
            mIvVoicePlay = null;
        }
    }
}
