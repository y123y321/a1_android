package com.yuyin.live.ui.skill.adapter;

import com.hn.library.utils.HnColorfulNicknameUtil;


import android.text.TextUtils;
import android.widget.ImageView;

import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.config.HnConstants;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.utils.DateUtils;
import com.hn.library.utils.HnToastUtils;
import com.orhanobut.hawk.Hawk;
import com.rance.chatui.util.MediaManager;
import com.reslibrarytwo.model.HnSkillUserListModel;
import com.yuyin.live.R;

import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 */
public class HnSkillUserChildAdapter extends BaseQuickAdapter<HnSkillUserListModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {

    private String mPlayVoiceUserId;
    private ImageView mIvAnimAnim;


    public HnSkillUserChildAdapter(@Nullable List<HnSkillUserListModel.DBean.ListBean> data) {
        super(R.layout.adpater_skill_user_child, data);
    }

    @Override
    protected void convert(@NotNull BaseViewHolder helper, HnSkillUserListModel.DBean.ListBean item) {
        FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvHead), item.getUser_avatar());
        FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvSkillIcon), item.getSkill_icon());
//        helper.setVisible(R.id.mSpTvOnline, "Y".equals(item.getUser_online_flg()));
        if ("Y".equals(item.getUser_online_flg())){
            helper.setVisible(R.id.tvOnline, true);
            helper.setVisible(R.id.tvOffline, false);
        }else {
            helper.setVisible(R.id.tvOnline, false);
            helper.setVisible(R.id.tvOffline, true);
        }

//        helper.setText(R.id.mTvSexAndAge, String.valueOf(DateUtils.getAge(item.getUser_birth())));
        helper.getView(R.id.mTvSexAndAge).setSelected(HnConstants.GIRL.equals(item.getUser_gender()));
        helper.setText(R.id.tvSkillName, item.getSkill_name());
        helper.setText(R.id.mTvName, HnColorfulNicknameUtil.buildNickname(item.getUser_nickname(), item.getUser_colorful_nickname()));
        helper.setText(R.id.tvSkillYS,item.getUser_sound_type());
        helper.setText(R.id.mTvTechIntro, item.getUser_intro());


/*
        if (!TextUtils.isEmpty(item.getTechnician_voice_intro()) && item.getTechnician_voice_intro().startsWith("http")) {
            helper.setGone(R.id.rlVoice, true);
            helper.setText(R.id.mTvLong, item.getTechnician_voice_duration() + "''");
        } else {
            helper.setGone(R.id.rlVoice, true);
        }


        helper.getView(R.id.rlVoice).setOnClickListener(view -> {
            if (Hawk.contains(HnConstants.Setting.IS_IN_CALL_VOICE)) {
                if (Hawk.get(HnConstants.Setting.IS_IN_CALL_VOICE)) {
                    HnToastUtils.showCenterToast("当前正在通话中，结束通话再来吧");
                    return;
                }
            }
            if (mIvAnimAnim != null) {
                mIvAnimAnim.setImageResource(R.drawable.icon_skill_voice_play_new);
            }

            mIvAnimAnim = null;

            MediaManager.pause();
            MediaManager.release();
            if (!TextUtils.isEmpty(mPlayVoiceUserId) && mPlayVoiceUserId.equals(item.getUser_id())) {
                mPlayVoiceUserId = null;
            } else if (!TextUtils.isEmpty(item.getTechnician_voice_intro()) && item.getTechnician_voice_intro().startsWith("http")) {
                mPlayVoiceUserId = item.getUser_id();

                mIvAnimAnim = helper.getView(R.id.mIvAnim);
                FrescoConfig.getGlideGif(getContext(), mIvAnimAnim, R.drawable.icon_white_wave_gif_big_new);
//                mIvAnimAnim.setImageResource(R.drawable.icon_white_wave_gif_big);
//                ((AnimationDrawable) mIvAnimAnim.getDrawable()).start();
                MediaManager.playSound(item.getTechnician_voice_intro(), mp -> {
                    setPlayingStop();
                });
            }
        });
*/


    }

    public void setPlayingStop() {
        MediaManager.pause();
        MediaManager.release();
        mPlayVoiceUserId = null;
        if (mIvAnimAnim != null) {
            mIvAnimAnim.setImageResource(R.drawable.icon_skill_voice_play_new);
        }
        mIvAnimAnim = null;

    }



    @Override
    public int getDefItemCount() {
        return super.getDefItemCount();
    }
}
