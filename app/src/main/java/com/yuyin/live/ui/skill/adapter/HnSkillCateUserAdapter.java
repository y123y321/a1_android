package com.yuyin.live.ui.skill.adapter;

import com.hn.library.utils.HnColorfulNicknameUtil;


import androidx.annotation.Nullable;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.base.BaseActivity;
import com.hn.library.config.HnConstants;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.fresco.FrescoConfig;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.utils.DateUtils;
import com.hn.library.utils.HnLevelUtil;
import com.hn.library.utils.HnToastUtils;
import com.lzy.okgo.OkGo;
import com.orhanobut.hawk.Hawk;
import com.rance.chatui.util.MediaManager;
import com.reslibrarytwo.bean.HnChatFriendMsgBean;
import com.reslibrarytwo.model.HnSkillUserListModel;
import com.reslibrarytwo.model.HnUserMessageDetailModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.chat.activity.HnChatActivity;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;

import java.util.List;

import org.jetbrains.annotations.NotNull;

/**
 */
public class HnSkillCateUserAdapter extends BaseQuickAdapter<HnSkillUserListModel.DBean.ListBean, BaseViewHolder> implements LoadMoreModule {

    private String mPlayVoiceUserId;
    private ImageView mIvAnimAnim;


    public HnSkillCateUserAdapter(@Nullable List<HnSkillUserListModel.DBean.ListBean> data, boolean showCoin) {
        super(R.layout.adpater_skill_all_cate_hs2, data);
    }

    @Override
    protected void convert(@NotNull BaseViewHolder helper, HnSkillUserListModel.DBean.ListBean item) {
        helper.setGone(R.id.mSpTvOnline, !"Y".equals(item.getUser_online_flg()));
        helper.setGone(R.id.mTvTime, !"Y".equals(item.getTechnician_five_response()));
        helper.setText(R.id.tvSkillName, item.getTechnician_title());
        helper.setText(R.id.mTvCoinName, String.format("%1s起", HnAppConfigUtil.getDiamondName()));
        helper.setText(R.id.mTvSkillPrice, item.getMin_price());

        helper.setVisible(R.id.mIvHead, true);
        FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvHead), item.getUser_avatar());
        helper.setGone(R.id.mIvImgGifSkill, true);

//        if (!TextUtils.isEmpty(item.getUser_avatar()) && item.getUser_avatar().toLowerCase().startsWith("http")) {
//            FrescoConfig.getGlideGifController(getContext(), helper.getView(R.id.mIvImgGifSkill), item.getUser_avatar());
//            helper.setGone(R.id.mIvImgGifSkill, false);
//            helper.setVisible(R.id.mIvHead, false);
//        } else {
//
//
//        }

        helper.setText(R.id.mTvName, HnColorfulNicknameUtil.buildNickname(item.getUser_nickname(), item.getUser_colorful_nickname()));
        helper.setText(R.id.mTvTechIntro, item.getTechnician_intro());
        helper.setText(R.id.mTvSexAndAge, DateUtils.getAge(item.getUser_birth() + "") + "");


        if (HnConstants.BOY.equals(item.getUser_gender())) {
            helper.getView(R.id.mTvSexAndAge).setSelected(false);
        } else {
            helper.getView(R.id.mTvSexAndAge).setSelected(true);
        }

        HnLevelUtil.setSkillLevel(helper.getView(R.id.mIvLv), item.getUser_gender(), item.getTechnician_level());


        if (!TextUtils.isEmpty(item.getTechnician_voice_intro()) && item.getTechnician_voice_intro().startsWith("http")) {
            helper.setGone(R.id.rlVoice, false);
        } else {
            helper.setGone(R.id.rlVoice, true);
        }
        helper.setText(R.id.mTvLong, item.getTechnician_voice_duration() + "''");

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

        helper.getView(R.id.mRlClick).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                HnUserHomeActivity.luncher(getContext(), item.getUser_id(), item.getTechnician_id());
            }
        });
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


    private void getUserMessageDetail(String userId, String next) {
        HnHashMap map = new HnHashMap();
        map.put("to_user_id", userId);
        OkGo.<HnUserMessageDetailModel>post(NetConstant.setHttpUrl(HnUrl.USER_USER_INDEX))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnUserMessageDetailModel>() {
                    @Override
                    public void onRequestSuccess(HnUserMessageDetailModel obj, String response) {
                        if (obj == null || obj.getD() == null) return;
                        HnUserMessageDetailModel model = (HnUserMessageDetailModel) obj;
                        HnUserMessageDetailModel.DBean mUserBean = model.getD();
                        HnChatActivity.luncher((BaseActivity) getContext(), new HnChatFriendMsgBean(mUserBean.getUser_id(),
                                mUserBean.getUser_avatar(),
                                mUserBean.getUser_nickname(),
                                mUserBean.getUser_frame_source(),
                                mUserBean.getUser_bubble_info()
                        ), false);
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        HnToastUtils.showToastShort("无法打开");
                    }
                });
    }

    @Override
    public int getDefItemCount() {
        return super.getDefItemCount();
    }
}
