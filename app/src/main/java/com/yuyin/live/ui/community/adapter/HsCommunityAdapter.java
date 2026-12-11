package com.yuyin.live.ui.community.adapter;

import com.hn.library.utils.HnColorfulNicknameUtil;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.NinePatch;
import android.graphics.Rect;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.NinePatchDrawable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.transition.Transition;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.config.HnConstants;
import com.hn.library.control.HnUserControl;
import com.hn.library.emoji.HnEmojiUtil;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.glide.GlideUtil;
import com.hn.library.recycler.HnNoTouchMeaRecyclerView;
import com.hn.library.utils.DataTimeUtils;
import com.hn.library.utils.DateUtils;
import com.hn.library.utils.HnLevelUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.view.HnHeadWearContainerView;
import com.hn.library.view.edit.HnSkinTextView;
import com.hn.library.view.spantext.QMUISpanTouchFixTextView;
import com.hn.library.view.spantext.QMUITouchableSpan;
import com.orhanobut.hawk.Hawk;
import com.rance.chatui.util.ChatUiUtils;
import com.rance.chatui.util.MediaManager;
import com.reslibrarytwo.model.HnCommunityListModel;
import com.videolibrary.jzvd.Jzvd;
import com.videolibrary.jzvd.JzvdStd;
import com.yuyin.live.R;
import com.yuyin.live.room.activity.HnRoomEnterActivity;
import com.yuyin.live.ui.community.activity.HnCommunityDetailActivity;
import com.yuyin.live.ui.community.activity.HnCommunityLookMaxImageActivity;
import com.yuyin.live.ui.community.activity.HnCommunityTipActivity;
import com.yuyin.live.ui.community.activity.HnCommunityVoiceTipActivity;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;



/**
 *
 */

public class HsCommunityAdapter extends BaseMultiItemQuickAdapter<HnCommunityListModel.DBean.ItemsBean, BaseViewHolder> implements LoadMoreModule {
    private final int MAX_LINE_COUNT = 4;//最大显示行数
    private final int STATE_UNKNOW = -1;//未知状态
    private final int STATE_NOT_OVERFLOW = 1;//文本行数小于最大可显示行数
    private final int STATE_COLLAPSED = 2;//折叠状态
    private final int STATE_EXPANDED = 3;//展开状态

    private ImageView mIvVoiceTint, mIvVoicePlay;
    private boolean isRecommCommunity = false, mVoicePlaying = false;
    private String mPlayVoiceCommunityId;
    private Pattern mPattern;
    private String regex = "#(\\w+?)#";
//     private   String regex = "#[^#]+?#";

    private boolean isDetail = false;//详情取消背景和边距
    private boolean isDada = false;
    private boolean isUserHomeCommunityStyle = false;


    public HsCommunityAdapter(@Nullable List<HnCommunityListModel.DBean.ItemsBean> data, boolean isDetail, boolean isShowFooter) {
        super(data);
        addItemType(HnCommunityListModel.CommunityWordType, R.layout.bbs_adapter_community_type_word);
        addItemType(HnCommunityListModel.CommunityImageType, R.layout.bbs_adapter_community_type_image);
        addItemType(HnCommunityListModel.CommunityVideoType, R.layout.bbs_adapter_community_type_video);
        addItemType(HnCommunityListModel.CommunityVoiceType, R.layout.bbs_adapter_community_type_voice);
        mPattern = Pattern.compile(regex);
        addChildClickViewIds(R.id.mTvZanNum, R.id.mTvGiftNum, R.id.mTvReport, R.id.mIvImag, R.id.mTvFollow, R.id.chatTv);
        this.isDetail = isDetail;
    }

    public HsCommunityAdapter(@Nullable List<HnCommunityListModel.DBean.ItemsBean> data) {
        super(data);
        isDada = true;
        addItemType(HnCommunityListModel.CommunityWordType, R.layout.bbs_adapter_community_type_word_dada);
        addItemType(HnCommunityListModel.CommunityImageType, R.layout.bbs_adapter_community_type_image_dada);
        addItemType(HnCommunityListModel.CommunityVideoType, R.layout.bbs_adapter_community_type_video_dada);
        addItemType(HnCommunityListModel.CommunityVoiceType, R.layout.bbs_adapter_community_type_voice_dada);
        mPattern = Pattern.compile(regex);
        addChildClickViewIds(R.id.mTvZanNum, R.id.mTvGiftNum, R.id.mTvReport, R.id.mIvImag, R.id.mTvFollow, R.id.chatTv);
    }

    @Override
    public int getDefItemCount() {
        return super.getDefItemCount();
    }

    public void setRecommCommunity(boolean isRecommCommunity) {
        this.isRecommCommunity = isRecommCommunity;
    }

    public void setUserHomeCommunityStyle(boolean userHomeCommunityStyle) {
        isUserHomeCommunityStyle = userHomeCommunityStyle;
    }

    @Override
    protected void convert(final BaseViewHolder helper, final HnCommunityListModel.DBean.ItemsBean item) {
        if (isDada){
            View headerRoot = helper.getView(R.id.headerRoot);
            ViewGroup.MarginLayoutParams layoutParams = (ViewGroup.MarginLayoutParams) headerRoot.getLayoutParams();
            int dp4 = HnUtils.dip2px(getContext(), 4);
            layoutParams.leftMargin = dp4;
            layoutParams.rightMargin = dp4;
            headerRoot.setLayoutParams(layoutParams);

            View footerRoot = helper.getView(R.id.footerRoot);
            layoutParams = (ViewGroup.MarginLayoutParams) footerRoot.getLayoutParams();
            int dp12 = HnUtils.dip2px(getContext(), 12);
            layoutParams.leftMargin = dp12;
            layoutParams.rightMargin = dp12;
            footerRoot.setLayoutParams(layoutParams);

            View imageContent = helper.getViewOrNull(R.id.imageContent);
            if (imageContent != null) {
                layoutParams = (ViewGroup.MarginLayoutParams) imageContent.getLayoutParams();
                layoutParams.leftMargin = dp12;
                layoutParams.rightMargin = dp12;
                imageContent.setLayoutParams(layoutParams);
            }

            View mRlVideo = helper.getViewOrNull(R.id.mRlVideo);
            if (mRlVideo != null) {
                layoutParams = (ViewGroup.MarginLayoutParams) mRlVideo.getLayoutParams();
                layoutParams.leftMargin = dp12;
                layoutParams.rightMargin = dp12;
                mRlVideo.setLayoutParams(layoutParams);
            }

            View voiceContent = helper.getViewOrNull(R.id.voiceContent);
            if (voiceContent != null) {
                layoutParams = (ViewGroup.MarginLayoutParams) voiceContent.getLayoutParams();
                int dp2 = HnUtils.dip2px(getContext(), 2);
                layoutParams.leftMargin = dp2;
                layoutParams.rightMargin = dp2;
                voiceContent.setLayoutParams(layoutParams);
            }
        }

        if (isDetail) {
            helper.getView(R.id.mSpTvTag).setVisibility(View.GONE);
        } else {
            if (item.getTag() == null || item.getTag().size() == 0) {
                helper.getView(R.id.mSpTvTag).setVisibility(View.GONE);
            } else {
                helper.getView(R.id.mSpTvTag).setVisibility(View.VISIBLE);
                helper.setText(R.id.mSpTvTag, item.getTag().get(0).getShort_posts_tag_text());
                helper.getView(R.id.mSpTvTag).setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        HnCommunityTipActivity.luncher((BaseActivity) getContext(),
                                item.getTag().get(0).getShort_posts_tag_id(),
                                item.getTag().get(0).getShort_posts_tag_text());
                    }
                });
            }
        }

        FrescoExtKt.setControllerDefUrl( helper.getView(R.id.mIvImag), item.getUser_avatar());

       HnHeadWearContainerView mIvHeadWear= helper.getView(R.id.mIvHeadWear);
        mIvHeadWear.loadUrl(item.getUser_frame_source(),item.getUser_avatar_frame_svga());

        if (isDetail) {
            helper.setGone(R.id.mTvReport, true);
            if (HnUserControl.getInstance().isMe(item.getUser_id())) {
                helper.setGone(R.id.mTvFollow, true);
                helper.setGone(R.id.chatTv, true);
            } else if ("Y".equals(item.getIs_like_user())) {
                TextView mTvFollow = helper.getView(R.id.mTvFollow);
                mTvFollow.setText("已关注");
                mTvFollow.setTextColor(Color.parseColor("#FFFFFF"));
//                helper.setGone(R.id.mTvFollow, true);
//                helper.setGone(R.id.chatTv, false);
            } else {
                TextView mTvFollow = helper.getView(R.id.mTvFollow);
                mTvFollow.setText("关注");
                mTvFollow.setTextColor(Color.parseColor("#FFFFFF"));
//                helper.setGone(R.id.mTvFollow, false);
//                helper.setGone(R.id.chatTv, true);
            }
        } else {
            helper.setGone(R.id.mTvReport, false);
            helper.setGone(R.id.mTvFollow, true);
            helper.setGone(R.id.chatTv, true);
        }

        HnLevelUtil.setUserLevel(helper.getView(R.id.mIvCharmLv), item.getUser_charm_level(),
                helper.getView(R.id.mIvRichLv), item.getUser_rich_level(),
                helper.getView(R.id.mIvMedal), item.getUser_nobility_source());

        helper.setText(R.id.mTvCommentNum, item.getShort_posts_comment_num() == 0 ? "评论" : HnUtils.setNoPoint(item.getShort_posts_comment_num() + ""));
        helper.setText(R.id.mTvGiftNum, item.getShort_posts_gift_num() == 0 ? "送礼" : HnUtils.setNoPoint(item.getShort_posts_gift_num() + ""));
        helper.setText(R.id.mTvZanNum, HnUtils.setNoPoint(item.getShort_posts_like_num() + ""));
        if (TextUtils.isEmpty(item.getPosts_like_id()) || "0".equals(item.getPosts_like_id())) {
            helper.getView(R.id.mTvZanNum).setSelected(false);
//            helper.setTextColor(R.id.mTvZanNum, ContextCompat.getColor(getContext(), R.color.tab_color_unselect));
        } else {
            helper.getView(R.id.mTvZanNum).setSelected(true);
//            helper.setTextColor(R.id.mTvZanNum, ContextCompat.getColor(getContext(), R.color.tab_color_unselect));
        }
        HnSkinTextView mTvName = helper.getView(R.id.mTvName);
        mTvName.setText( HnColorfulNicknameUtil.buildNickname(item.getUser_nickname(), item.getUser_colorful_nickname()));
//        if (HnConstants.BOY.equals(item.getUser_gender())) {
//            mTvName.setRightDrawable(R.drawable.icon_boy_single_community);
//        } else {
//            mTvName.setRightDrawable(R.drawable.icon_gril_single_cummunity);
//        }
//        helper.setText(R.id.mTvSexAndAge, String.valueOf(DateUtils.getAge(item.getUser_birth())));
        helper.getView(R.id.mTvSexAndAge).setSelected(HnConstants.GIRL.equals(item.getUser_gender()));

        if (TextUtils.isEmpty(item.getUser_enter_room_id()) || "0".equals(item.getUser_enter_room_id())) {
            helper.setGone(R.id.mIvInRoom, true);
            helper.setGone(R.id.mIvInRoomBg, true);
        } else {
            helper.setGone(R.id.mIvInRoom, false);
            helper.setGone(R.id.mIvInRoomBg, false);
        }

        if ("Y".equals(item.getUser_is_superadmin())) {
            helper.setGone(R.id.mTvAdmin, false);
        } else {
            helper.setGone(R.id.mTvAdmin, true);
        }
        //时间
        if (isDetail) {
            helper.setText(R.id.mTvTime, DataTimeUtils.timecha(item.getCreate_time()));
        } else if (isRecommCommunity) {
            helper.setText(R.id.mTvTime, DataTimeUtils.timecha(item.getShort_posts_selection_time()) );
        } else {
            helper.setText(R.id.mTvTime, DataTimeUtils.timecha(item.getShort_posts_update_time()) );
        }
        if ("Y".equals(item.getShort_posts_is_top())) {
            helper.setGone(R.id.mIvTopType, false);
        } else {
            helper.setGone(R.id.mIvTopType, true);
        }

        //第一次初始化，未知状态
        final QMUISpanTouchFixTextView mTvContent = helper.getView(R.id.mTvContent);
        final TextView mTvContentMore = helper.getView(R.id.mTvContentMore);
        if (isDetail) {

            mTvContentMore.setVisibility(View.GONE);
            item.setContent_state(STATE_NOT_OVERFLOW);
        } else if (item.getContent_state() == STATE_UNKNOW) {
            mTvContent.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() {
                @Override
                public boolean onPreDraw() {
                    //这个回掉会调用多次，获取完行数后记得注销监听
                    mTvContent.getViewTreeObserver().removeOnPreDrawListener(this);
                    //holder.content.getViewTreeObserver().addOnPreDrawListener(null);
                    //如果内容显示的行数大于最大显示行数
                    if (mTvContent.getLineCount() > MAX_LINE_COUNT) {
                        mTvContent.setMaxLines(MAX_LINE_COUNT);//设置最大显示行数
                        mTvContentMore.setVisibility(View.VISIBLE);//显示“全文”
                        item.setContent_state(STATE_COLLAPSED);//保存状态
                    } else {
                        mTvContentMore.setVisibility(View.GONE);
                        item.setContent_state(STATE_NOT_OVERFLOW);
                    }
                    return true;
                }
            });
            mTvContent.setMaxLines(Integer.MAX_VALUE);//设置文本的最大行数，为整数的最大数值
        } else {
            //如果之前已经初始化过了，则使用保存的状态。
            switch (item.getContent_state()) {
                case STATE_NOT_OVERFLOW:
                    mTvContentMore.setVisibility(View.GONE);
                    break;
                case STATE_COLLAPSED:
                    mTvContent.setMaxLines(MAX_LINE_COUNT);
                    mTvContentMore.setVisibility(View.VISIBLE);
                    break;
                case STATE_EXPANDED:
                    mTvContent.setMaxLines(Integer.MAX_VALUE);
                    mTvContentMore.setVisibility(View.VISIBLE);
                    break;
            }
        }
        final FrescoImageView mIvMood = helper.getView(R.id.mIvMood);

        if (helper.getItemViewType() == HnCommunityListModel.CommunityVoiceType) {
            mTvContent.setMovementMethodDefault();
            mTvContent.setNeedForceEventToParent(true);
            mTvContent.setText(generateSp(item.getShort_posts_word()));
        } else {
            String short_posts_word = item.getShort_posts_word();
            String[] split = short_posts_word.split(" ",2);
            if(split.length>=2){
                short_posts_word = split[1];
            }
            try {
                if (!TextUtils.isEmpty(item.getShort_posts_mood_icon())) {
                    mIvMood.setVisibility(View.VISIBLE);
                    FrescoExtKt.setControllerDefUrl(mIvMood, item.getShort_posts_mood_icon(),FrescoExtKt.Width_Size_Max);
                }else {
                    mIvMood.setVisibility(View.GONE);
                }
                HnEmojiUtil.handlerEmojiText(mTvContent, short_posts_word, getContext(), false);
            } catch (Exception e) {
                mTvContent.setText(item.getShort_posts_word());
            }
        }


        //全文和收起的点击事件
        mTvContentMore.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isDetail) return;
                HnCommunityDetailActivity.luncher((Activity) getContext(), item, item.getShort_posts_id(), true);
                item.setShort_posts_watch_num(item.getShort_posts_watch_num() + 1);
                notifyItemChanged(getData().indexOf(item));
            }
        });

        switch (helper.getItemViewType()) {
            case HnCommunityListModel.CommunityImageType:
                HnNoTouchMeaRecyclerView mRecyclerItem = helper.getView(R.id.mRecyclerItem);
                if (TextUtils.isEmpty(item.getShort_posts_images())) {
                    mRecyclerItem.setVisibility(View.GONE);
                    helper.setGone(R.id.mIvImageOne, true);
                } else {
                    final List<String> mImageData = item.getShort_posts_images_list_show();
                    if (mImageData == null || mImageData.size() < 1) {
                        mRecyclerItem.setVisibility(View.GONE);
                        helper.setGone(R.id.mIvImageOne, true);
                    } else if (mImageData.size() == 1) {
                        mRecyclerItem.setVisibility(View.GONE);
                        helper.setGone(R.id.mIvImageOne, false);
                        FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvImageOne), mImageData.get(0),FrescoExtKt.Width_Size_Max);
                        helper.getView(R.id.mIvImageOne).setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                setOnItemImageClick(item.getShort_posts_images_list(), 0);
                            }
                        });
                    } else {
                        mRecyclerItem.setVisibility(View.VISIBLE);
                        helper.setGone(R.id.mIvImageOne, true);
                        mRecyclerItem.setHasFixedSize(true);
                        mRecyclerItem.setLayoutManager(new GridLayoutManager(getContext(), 3) {
                            @Override
                            public boolean canScrollVertically() {
                                return false;
                            }
                        });
                        mRecyclerItem.setAdapter(new CommRecyclerAdapter() {

                            @Override
                            protected void onBindView(com.hn.library.base.adapter.BaseViewHolder holder, int position) {
                                if (position >= mImageData.size() || "empty".equals(mImageData.get(position))) {
                                    holder.getView(R.id.mIvImageItem).setVisibility(View.INVISIBLE);
                                } else {
                                    holder.getView(R.id.mIvImageItem).setVisibility(View.VISIBLE);
                                    FrescoExtKt.setControllerDefUrl(holder.getView(R.id.mIvImageItem), mImageData.get(position));
                                }

                                holder.getView(R.id.mRlChild).setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public void onClick(View v) {


                                        if (position >= mImageData.size() || "empty".equals(mImageData.get(position))) {
                                            if (isDetail) return;
                                            HnCommunityDetailActivity.luncher((Activity) getContext(), item, item.getShort_posts_id(), true);

                                            item.setShort_posts_watch_num(item.getShort_posts_watch_num() + 1);
                                            notifyItemChanged(getData().indexOf(item));
                                        } else {
                                            if (item.getShort_posts_images_list().size() == 4) {
                                                int clickPosition = position;
                                                if (position == 3) clickPosition = 2;
                                                if (position == 4) clickPosition = 3;
                                                setOnItemImageClick(item.getShort_posts_images_list(), clickPosition);
                                            } else {
                                                setOnItemImageClick(item.getShort_posts_images_list(), position);
                                            }

                                        }
                                    }
                                });
                            }

                            @Override
                            protected int getLayoutID(int position) {
                                return R.layout.bbs_adapter_community_item_image;
                            }

                            @Override
                            public int getItemCount() {
                                if (mImageData.size() == 1 || mImageData.size() == 2) return 3;
                                else if (mImageData.size() == 4 || mImageData.size() == 5)
                                    return 6;
                                else if (mImageData.size() == 7 || mImageData.size() == 8)
                                    return 9;
                                else return mImageData.size();
                            }
                        });
                    }
                }
                break;
            case HnCommunityListModel.CommunityVideoType:
                JzvdStd mVideoplayer = helper.getView(R.id.mVideoplayer);
                mVideoplayer.setUp(item.getShort_posts_video(), item.getUser_nickname(), Jzvd.SCREEN_WINDOW_LIST);
                FrescoExtKt.setControllerDefUrl(mVideoplayer.thumbImageView, item.getShort_posts_images(),FrescoExtKt.Width_Size_Max);
                break;
            case HnCommunityListModel.CommunityVoiceType:
                helper.setText(R.id.mTvVoiceLong, item.getShort_posts_media_duration() + "″");


                if (item.getUser_bubble_info() != null) {
                    if (!TextUtils.isEmpty(item.getUser_bubble_info().getUser_bubble_9patch())) {
                        Glide.with(getContext())
                                .asBitmap()
                                .load(item.getUser_bubble_info().getUser_bubble_9patch())//签到整体 背景
                                .apply(new RequestOptions().diskCacheStrategy(DiskCacheStrategy.RESOURCE))
                                .into(new SimpleTarget<Bitmap>() {
                                    @Override
                                    public void onResourceReady(@NonNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
                                        if (NinePatch.isNinePatchChunk(resource.getNinePatchChunk())) {
                                            NinePatchDrawable drawable = new NinePatchDrawable(resource, resource.getNinePatchChunk(), new Rect(), null);
                                            helper.getView(R.id.mRlVoiceClick).setBackground(drawable);    //设置背景
                                        } else {
                                            NinePatchDrawable drawable = new NinePatchDrawable(resource, GlideUtil.createNinePic(resource.getWidth(), resource.getHeight()), new Rect(), null);
                                            helper.getView(R.id.mRlVoiceClick).setBackground(drawable);    //设置背景
                                        }
                                    }        //设置宽高
                                });
                    } else {
                        helper.getView(R.id.mRlVoiceClick).setBackgroundResource(R.drawable.bbs_shape_voice_bg);
                    }
                    ChatUiUtils.setBubbleGif(item.getUser_bubble_info().getUser_bubble_gif_list(),
                            helper.getView(R.id.mIvLeftTop),
                            helper.getView(R.id.mIvLeftBottom),
                            helper.getView(R.id.mIvRightTop),
                            helper.getView(R.id.mIvRightBottom),
                            helper.getView(R.id.mIvBigLeftBottom),
                            helper.getView(R.id.mIvBigRightBottom));
                } else {
                    helper.getView(R.id.mRlVoiceClick).setBackgroundResource(R.drawable.bbs_shape_voice_bg);
                    ChatUiUtils.setBubbleGif(null,
                            helper.getView(R.id.mIvLeftTop),
                            helper.getView(R.id.mIvLeftBottom),
                            helper.getView(R.id.mIvRightTop),
                            helper.getView(R.id.mIvRightBottom),
                            helper.getView(R.id.mIvBigLeftBottom),
                            helper.getView(R.id.mIvBigRightBottom));
                }


                if (!TextUtils.isEmpty(mPlayVoiceCommunityId)
                        && mPlayVoiceCommunityId.equals(item.getShort_posts_id())
                        && mVoicePlaying) {
                    if (mIvVoiceTint != null) {
                        mIvVoiceTint.setImageResource(R.drawable.pinkbf_00000);
                        mIvVoiceTint = null;
                    }
                    if (mIvVoicePlay != null) {
                        mIvVoicePlay.setImageResource(R.drawable.icon_user_home_voice_play);
                        mIvVoicePlay = null;
                    }
                    mIvVoicePlay = helper.getView(R.id.mIvVoicePlay);
                    mIvVoicePlay.setImageResource(R.drawable.icon_user_home_voice_stop);

                    mIvVoiceTint = helper.getView(R.id.mIvVoiceAnim);
                    mIvVoiceTint.setImageResource(R.drawable.anim_voice_sound_red);
                    ((AnimationDrawable) mIvVoiceTint.getDrawable()).start();
                }

                helper.getView(R.id.mIvVoicePlay).setOnClickListener(view -> {
                    if (Hawk.contains(HnConstants.Setting.IS_IN_CALL_VOICE)) {
                        if (Hawk.get(HnConstants.Setting.IS_IN_CALL_VOICE)) {
                            HnToastUtils.showCenterToast("当前正在通话中，结束通话再来吧");
                            return;
                        }
                    }
                    Jzvd.releaseAllVideos();
                    if (!TextUtils.isEmpty(mPlayVoiceCommunityId)
                            && mPlayVoiceCommunityId.equals(item.getShort_posts_id())
                            && mVoicePlaying) {
                        mVoicePlaying = !mVoicePlaying;
                        MediaManager.pause();
                        MediaManager.release();
                        if (mIvVoiceTint != null) {
                            mIvVoiceTint.setImageResource(R.drawable.pinkbf_00000);
                            mIvVoiceTint = null;
                        }
                        if (mIvVoicePlay != null) {
                            mIvVoicePlay.setImageResource(R.drawable.icon_user_home_voice_play);
                            mIvVoicePlay = null;
                        }
                    } else {
                        if (TextUtils.isEmpty(item.getShort_posts_voice_url())) return;
                        mVoicePlaying = !mVoicePlaying;
                        MediaManager.pause();
                        MediaManager.release();
                        mPlayVoiceCommunityId = item.getShort_posts_id();

                        if (mIvVoiceTint != null) {
                            mIvVoiceTint.setImageResource(R.drawable.pinkbf_00000);
                            mIvVoiceTint = null;
                        }
                        if (mIvVoicePlay != null) {
                            mIvVoicePlay.setImageResource(R.drawable.icon_user_home_voice_play);
                            mIvVoicePlay = null;
                        }
                        mIvVoicePlay = helper.getView(R.id.mIvVoicePlay);
                        mIvVoicePlay.setImageResource(R.drawable.icon_user_home_voice_stop);

                        mIvVoiceTint = helper.getView(R.id.mIvVoiceAnim);
                        mIvVoiceTint.setImageResource(R.drawable.anim_voice_sound_red);
                        ((AnimationDrawable) mIvVoiceTint.getDrawable()).start();


                        MediaManager.playSound(item.getShort_posts_voice_url(), mp -> {
                            if (mIvVoiceTint != null) {
                                mIvVoiceTint.setImageResource(R.drawable.pinkbf_00000);
                            }
                            if (mIvVoicePlay != null) {
                                mIvVoicePlay.setImageResource(R.drawable.icon_user_home_voice_play);
                            }
                        });
                    }

                });

                break;
            case HnCommunityListModel.CommunityWordType:

            default:
                break;

        }

        applyUserHomeCommunityStyle(helper);

//        HnMeaRecyclerView mRecyclerTip = helper.getView(R.id.mRecyclerTip);
//        if (item.getTag() == null || item.getTag().size() == 0) {
//            mRecyclerTip.setVisibility(View.GONE);
//        } else {
//            mRecyclerTip.setVisibility(View.VISIBLE);
//            if (mRecyclerTip.getItemDecorationCount() > 0) {
//                if (mRecyclerTip.getItemDecorationAt(0) == null) {
//                    mRecyclerTip.addItemDecoration(new HnSpacesFlowDecoration(HnDimenUtil.dp2px(getContext(), 12), HnDimenUtil.dp2px(getContext(), 16)));
//                }
//            } else {
//                mRecyclerTip.addItemDecoration(new HnSpacesFlowDecoration(HnDimenUtil.dp2px(getContext(), 12), HnDimenUtil.dp2px(getContext(), 16)));
//            }
//
//            mRecyclerTip.setLayoutManager(new FlowLayoutManager());
//            mRecyclerTip.setHasFixedSize(true);
//            mRecyclerTip.setAdapter(new CommRecyclerAdapter() {
//                @Override
//                protected void onBindView(cn.hn.library.base.adapter.BaseViewHolder holder, int position) {
//                    if (position >= item.getTag().size()) return;
//                    ((TextView) holder.getView(R.id.mTvSelectTip)).setText(item.getTag().get(position).getShort_posts_tag_text());
//                    ((TextView) holder.getView(R.id.mTvSelectTip)).setCompoundDrawablesWithIntrinsicBounds(R.drawable.icon_cummunity_tag,0,0,0);
//                    holder.getView(R.id.mTvSelectTip).setSelected(true);
//                    holder.getView(R.id.mTvSelectTip).setOnClickListener(new View.OnClickListener() {
//                        @Override
//                        public void onClick(View v) {
//                            HnCommunityTipActivity.luncher((BaseActivity) getContext(),
//                                    item.getTag().get(position).getShort_posts_tag_id(),
//                                    item.getTag().get(position).getShort_posts_tag_text());
//                        }
//                    });
//                }
//
//                @Override
//                protected int getLayoutID(int position) {
//                    return R.layout.adapter_community_publish_tip;
//                }
//
//                @Override
//                public int getItemCount() {
//                    return item.getTag().size();
//                }
//            });
//
//        }


        helper.getView(R.id.mLlClick).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isDetail) return;
                HnCommunityDetailActivity.luncher((Activity) getContext(), item, item.getShort_posts_id(), true);
                item.setShort_posts_watch_num(item.getShort_posts_watch_num() + 1);
                notifyItemChanged(getData().indexOf(item));
            }
        });
        helper.getView(R.id.mIvInRoom).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (TextUtils.isEmpty(item.getUser_enter_room_id()) || "0".equals(item.getUser_enter_room_id()))
                    return;
                HnRoomEnterActivity.luncher(getContext(), item.getUser_enter_room_id(), false, "", item.getUser_id());
            }
        });

    }


    @Override
    protected void convert(@NonNull BaseViewHolder helper, HnCommunityListModel.DBean.ItemsBean item, @NonNull List<?> payloads) {
        if (isDetail){
            if ("Y".equals(item.getIs_like_user())) {
                TextView mTvFollow = helper.getView(R.id.mTvFollow);
                mTvFollow.setText("已关注");
                mTvFollow.setTextColor(Color.parseColor("#80333333"));
            } else {
                TextView mTvFollow = helper.getView(R.id.mTvFollow);
                mTvFollow.setText("关注");
                mTvFollow.setTextColor(Color.parseColor("#333333"));
            }
        }
        helper.setText(R.id.mTvZanNum, HnUtils.setNoPoint(item.getShort_posts_like_num() + ""));
        if (TextUtils.isEmpty(item.getPosts_like_id()) || "0".equals(item.getPosts_like_id())) {
            helper.getView(R.id.mTvZanNum).setSelected(false);
        } else {
            helper.getView(R.id.mTvZanNum).setSelected(true);
        }
        applyUserHomeCommunityStyle(helper);
    }

    private void applyUserHomeCommunityStyle(BaseViewHolder helper) {
        if (!isUserHomeCommunityStyle) {
            return;
        }
        int blackColor = ContextCompat.getColor(getContext(), R.color.comm_text_color_black);
        helper.setTextColor(R.id.mTvName, blackColor);
        helper.setTextColor(R.id.mTvContent, blackColor);
        helper.setTextColor(R.id.mTvZanNum, blackColor);
        helper.setTextColor(R.id.mTvCommentNum, blackColor);

        TextView mTvZanNum = helper.getView(R.id.mTvZanNum);
        mTvZanNum.setCompoundDrawablesWithIntrinsicBounds(
                mTvZanNum.isSelected() ? R.drawable.icon_wall_fabulous_select : R.drawable.icon_wall_fabulous_unchecked_black,
                0,
                0,
                0
        );

        TextView mTvCommentNum = helper.getView(R.id.mTvCommentNum);
        mTvCommentNum.setCompoundDrawablesWithIntrinsicBounds(R.drawable.bbs_icon_comment_num_black, 0, 0, 0);

        ImageView mTvReport = helper.getView(R.id.mTvReport);
        mTvReport.setImageResource(R.drawable.bbs_icon_more_fun_black);
    }

    private SpannableString generateSp(String text) {
        SpannableString sp = new SpannableString(text);
        Matcher m = mPattern.matcher(text);
        while (m.find()) {
            final String tempText = m.group();
            sp.setSpan(new QMUITouchableSpan(ContextCompat.getColor(getContext(), R.color.voice_tip_color),
                    ContextCompat.getColor(getContext(), R.color.voice_tip_color),
                    0x00000000, 0x00000000) {
                @Override
                public void onSpanClick(View widget) {
                    if (getContext() == null) return;
                    HnCommunityVoiceTipActivity.luncher((Activity) getContext(), tempText);
                }
            }, m.start(), m.end(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);

        }
        return sp;
    }


    public void setOnItemImageClick(List<String> imageData, int imagePosition) {
        Jzvd.releaseAllVideos();
        MediaManager.pause();
        MediaManager.release();
        if (imageData == null || imageData.size() < 1)
            return;
        if (imagePosition >= imageData.size()) imagePosition = 0;
        HnCommunityLookMaxImageActivity.luncher((Activity) getContext(), imageData, imagePosition);
    }

    @Override
    public void onViewAttachedToWindow(@NonNull BaseViewHolder holder) {
        super.onViewAttachedToWindow(holder);
        try {
            HnHeadWearContainerView mIvHead = holder.getView(R.id.mIvHeadWear);
            if (mIvHead.getTag() != null && !TextUtils.isEmpty(mIvHead.getTag().toString()))
                mIvHead.loadSVGAUrl(mIvHead.getTag().toString());
        } catch (Exception e) {
        }
    }

    @Override
    public void onViewDetachedFromWindow(@NonNull BaseViewHolder holder) {
        super.onViewDetachedFromWindow(holder);
        try {
            HnHeadWearContainerView mIvHead = holder.getView(R.id.mIvHeadWear);
            if (mIvHead != null) mIvHead.stopAnim();
        } catch (Exception e) {
        }
    }
}
