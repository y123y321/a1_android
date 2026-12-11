package com.yuyin.live.ui.heartbeat.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;

import com.hn.library.config.HnConstants;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnToastUtils;
import com.rance.chatui.util.MediaManager;
import com.reslibrarytwo.model.HnHeartbeatCardModel;
import com.yuyin.live.R;
import com.yuyin.live.activity.heartbeat.CustomMZBannerView;

import java.util.ArrayList;
import java.util.List;

/**
 * 创建日期：2022/3/25 3:43 下午
 *
 * @author lixiaodong
 * @version 1.0
 * 类说明：
 */
public class HnHeartbeatHomeAdapter extends PagerAdapter {

    private List<HnHeartbeatCardModel.Card> mDatas;
    private ViewPager mViewPager;
    private boolean canLoop;
    private CustomMZBannerView.BannerPageClickListener mPageClickListener;
    private final int mLooperCountFactor = 500;

    //true 挚爱连麦， false心动连麦
    private boolean isSuper;

    private FrescoImageView mPlayingVoiceWave;
    private ImageView mPlayingVoicePlay;
    private int mPlayingIndex = -1;

    public HnHeartbeatHomeAdapter(List<HnHeartbeatCardModel.Card> datas, boolean canLoop, boolean isSuper) {
        if (mDatas == null) {
            mDatas = new ArrayList<>();
        }
        //mDatas.add(datas.get(datas.size()-1));// 加入最后一个
        for (HnHeartbeatCardModel.Card t : datas) {
            mDatas.add(t);
        }
        // mDatas.add(datas.get(0));//在最后加入最前面一个
        this.canLoop = canLoop;
        this.isSuper = isSuper;
    }

    public void setPageClickListener(CustomMZBannerView.BannerPageClickListener pageClickListener) {
        mPageClickListener = pageClickListener;
    }

    @Override
    public Object instantiateItem(ViewGroup container, final int position) {
        Context context = container.getContext();
        final int realPosition = position % getRealCount();
        com.reslibrarytwo.model.HnHeartbeatCardModel.Card data = mDatas.get(realPosition);
        View view = LayoutInflater.from(context).inflate(R.layout.item_heartbeat_home_list, container, false);

        Group groupSuperContainer = view.findViewById(R.id.group_super_container);
        Group groupNormalContainer = view.findViewById(R.id.group_normal_container);
        FrescoImageView fivSuperBg = view.findViewById(R.id.fiv_super_bg);
        FrescoImageView fivNormalBg = view.findViewById(R.id.fiv_normal_bg);
        //类型
        FrescoImageView fivType = view.findViewById(R.id.fiv_type);
        //简介
        TextView tvIntroduction = view.findViewById(R.id.tv_introduction);
        //语音容器
        ConstraintLayout clVoiceContainer = view.findViewById(R.id.cl_voice_container);
        //语音播放按钮
        ImageView ivVoicePlay = view.findViewById(R.id.iv_voice_play);
        //语音动画
        FrescoImageView fivVoiceWave = view.findViewById(R.id.fiv_voice_wave);
        //语音时长
        TextView tvLong = view.findViewById(R.id.tv_long);

        int width = HnDimenUtil.getScreenWidth(context) - HnDimenUtil.dp2px(context, 80);
        int height = (int) (width * 1.5f);
        String bg = data.getHeartbeat_card_img();
        if (isSuper) {
            groupNormalContainer.setVisibility(View.INVISIBLE);
            groupSuperContainer.setVisibility(View.VISIBLE);

            FrescoExtKt.setControllerDefUrl(fivSuperBg, bg, width, height);
            clVoiceContainer.setBackgroundResource(R.drawable.heartbeat_voice_super_bg);
        } else {
            groupNormalContainer.setVisibility(View.VISIBLE);
            groupSuperContainer.setVisibility(View.INVISIBLE);
            FrescoExtKt.setControllerDefUrl(fivNormalBg, bg, width, height);
            clVoiceContainer.setBackgroundResource(R.drawable.heartbeat_voice_normal_bg);
        }
        tvIntroduction.setText(data.getHeartbeat_card_word());
        FrescoExtKt.setControllerOriginal(fivType, data.getHeartbeat_card_sound_img());
        tvLong.setText(data.getHeartbeat_card_duration() + "”");
        clVoiceContainer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (HnPrefUtils.getBoolean(HnConstants.Setting.IS_IN_CALL_VOICE, false)) {
                    HnToastUtils.showCenterToast("当前正在通话中，结束通话再来吧");
                    return;
                }
                //点击相同的条目，暂停处理
                if (mPlayingIndex == realPosition) {
                    stopPlayingVoice();
                    mPlayingIndex = -1;
                    return;
                }
                //先停止上一次播放的
                stopPlayingVoice();
                FrescoExtKt.setControllerDefRes(fivVoiceWave, R.drawable.icon_white_wave_gif_big);
                ivVoicePlay.setImageResource(R.drawable.icon_skill_voice_pause);
                MediaManager.playSound(data.getHeartbeat_card_audio(), mp -> {
                    stopPlayingVoice(fivVoiceWave, ivVoicePlay);
                });
                mPlayingIndex = realPosition;
                mPlayingVoiceWave = fivVoiceWave;
                mPlayingVoicePlay = ivVoicePlay;
            }
        });
        view.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mPageClickListener != null) {
                    mPageClickListener.onPageClick(v, realPosition);
                }
            }
        });
        container.addView(view);
        return view;
    }

    /**
     * 停止播放语音
     */
    public void stopPlayingVoice() {
        stopPlayingVoice(mPlayingVoiceWave, mPlayingVoicePlay);
    }

    /**
     * 停止播放语音
     */
    private void stopPlayingVoice(FrescoImageView playingVoiceWave, ImageView playingVoicePlay) {
        MediaManager.pause();
        HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
        MediaManager.release();
        if (playingVoiceWave != null) {
            FrescoExtKt.setControllerDefRes(playingVoiceWave, R.drawable.icon_white_wave_gif_big_1);
        }
        if (playingVoicePlay != null) {
            playingVoicePlay.setImageResource(R.drawable.icon_skill_voice_play);
        }
    }

    @Override
    public void destroyItem(ViewGroup container, int position, Object object) {
        container.removeView((View) object);
    }

    @Override
    public void finishUpdate(ViewGroup container) {
        // 轮播模式才执行
        if (canLoop) {
            int position = mViewPager.getCurrentItem();
            if (position == getCount() - 1) {
                position = 0;
                setCurrentItem(position);
            }
        }

    }

    private void setCurrentItem(int position) {
        try {
            mViewPager.setCurrentItem(position, false);
        } catch (IllegalStateException e) {
            e.printStackTrace();
        }
    }

    /**
     * 获取真实的Count
     *
     * @return
     */
    private int getRealCount() {
        return mDatas == null ? 0 : mDatas.size();
    }

    @Override
    public int getCount() {
        // 2017.6.10 bug fix
        // 如果getCount 的返回值为Integer.MAX_VALUE 的话，那么在setCurrentItem的时候会ANR(除了在onCreate 调用之外)
        return canLoop ? getRealCount() * mLooperCountFactor : getRealCount();//ViewPager返回int 最大值
    }

    @Override
    public boolean isViewFromObject(View view, Object object) {
        return view == object;
    }


    /**
     * 初始化Adapter和设置当前选中的Item
     *
     * @param viewPager
     */
    public void setUpViewViewPager(ViewPager viewPager) {
        mViewPager = viewPager;
        mViewPager.setAdapter(this);
        mViewPager.getAdapter().notifyDataSetChanged();
        int currentItem = canLoop ? getStartSelectItem() : 0;
        //设置当前选中的Item
        mViewPager.setCurrentItem(currentItem);
    }

    private int getStartSelectItem() {
        if (getRealCount() == 0) {
            return 0;
        }
        // 我们设置当前选中的位置为Integer.MAX_VALUE / 2,这样开始就能往左滑动
        // 但是要保证这个值与getRealPosition 的 余数为0，因为要从第一页开始显示
        int currentItem = getRealCount() * mLooperCountFactor / 2;
        if (currentItem % getRealCount() == 0) {
            return currentItem;
        }
        // 直到找到从0开始的位置
        while (currentItem % getRealCount() != 0) {
            currentItem++;
        }
        return currentItem;
    }

    public void setDatas(List<HnHeartbeatCardModel.Card> datas) {
        mDatas = datas;
    }
}
