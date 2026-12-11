package com.yuyin.live.ui.community.adapter;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.NinePatch;
import android.graphics.Rect;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.NinePatchDrawable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;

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
import com.hn.library.emoji.HnEmojiUtil;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.glide.GlideUtil;
import com.hn.library.recycler.FlowLayoutManager;
import com.hn.library.recycler.HnMeaRecyclerView;
import com.hn.library.recycler.HnNoTouchMeaRecyclerView;
import com.hn.library.recycler.HnSpacesFlowDecoration;
import com.hn.library.utils.HnDateUtils;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.view.spantext.QMUISpanTouchFixTextView;
import com.hn.library.view.spantext.QMUITouchableSpan;
import com.rance.chatui.util.ChatUiUtils;
import com.rance.chatui.util.MediaManager;
import com.reslibrarytwo.model.HnCommunityListModel;
import com.videolibrary.jzvd.Jzvd;
import com.videolibrary.jzvd.JzvdStd;
import com.yuyin.live.R;
import com.yuyin.live.ui.community.activity.HnCommunityDetailActivity;
import com.yuyin.live.ui.community.activity.HnCommunityLookMaxImageActivity;
import com.yuyin.live.ui.community.activity.HnCommunityTipActivity;
import com.yuyin.live.ui.community.activity.HnCommunityVoiceTipActivity;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;


/**
 *
 */

public class HnCommunityUserHomeAdapter extends BaseMultiItemQuickAdapter<HnCommunityListModel.DBean.ItemsBean, BaseViewHolder> implements LoadMoreModule {
    private final int MAX_LINE_COUNT = 4;//最大显示行数
    private final int STATE_UNKNOW = -1;//未知状态
    private final int STATE_NOT_OVERFLOW = 1;//文本行数小于最大可显示行数
    private final int STATE_COLLAPSED = 2;//折叠状态
    private final int STATE_EXPANDED = 3;//展开状态
    private String mLastTime = "";
    private ImageView mIvVoiceTint, mIvVoicePlay;
    private boolean  mVoicePlaying = false;
    private String mPlayVoiceCommunityId;
    private Pattern mPattern;
    private String regex = "#(\\w+?)#";
//     private   String regex = "#[^#]+?#";

    public HnCommunityUserHomeAdapter(@Nullable List<HnCommunityListModel.DBean.ItemsBean> data) {
        super(data);
        addItemType(HnCommunityListModel.CommunityWordType, R.layout.bbs_adapter_community_type_userhome_word);
        addItemType(HnCommunityListModel.CommunityImageType, R.layout.bbs_adapter_community_type_userhome_image);
        addItemType(HnCommunityListModel.CommunityVideoType, R.layout.bbs_adapter_community_type_userhome_video);
        addItemType(HnCommunityListModel.CommunityVoiceType, R.layout.bbs_adapter_community_type_userhome_voice);
        mPattern = Pattern.compile(regex);
        addChildClickViewIds(R.id.mTvZanNum, R.id.mTvGiftNum, R.id.mTvReport);
    }



    @Override
    protected void convert(final BaseViewHolder helper, final HnCommunityListModel.DBean.ItemsBean item) {
        if ("2021".equals( HnDateUtils.dateFormat(item.getCreate_time(),"yyyy"))) {
            helper.setGone(R.id.mTvYear, true);
        } else if (mLastTime.equals( HnDateUtils.dateFormat(item.getCreate_time(),"yyyy"))) {
            if(getData().indexOf(item)==0){
                helper.setGone(R.id.mTvYear, false);
            }else {
                helper.setGone(R.id.mTvYear, true);
            }
        } else {
            helper.setGone(R.id.mTvYear, false);
        }
        mLastTime =  HnDateUtils.dateFormat(item.getCreate_time(),"yyyy");
        helper.setText(R.id.mTvYear,mLastTime+ HnUiUtils.getString(R.string.date_picker_year));
        helper.setText(R.id.mTvMouth,HnDateUtils.dateFormat(item.getCreate_time(),"MM")+ HnUiUtils.getString(R.string.date_picker_month));
        helper.setText(R.id.mTvDay,HnDateUtils.dateFormat(item.getCreate_time(),"dd"));
        helper.setText(R.id.mTvTime,HnDateUtils.dateFormat(item.getCreate_time(),"HH:mm"));


        helper.setText(R.id.mTvCommentNum, item.getShort_posts_comment_num() == 0 ? "评论" : HnUtils.setNoPoint(item.getShort_posts_comment_num() + ""));
        helper.setText(R.id.mTvGiftNum, item.getShort_posts_gift_num() == 0 ? "送礼" : HnUtils.setNoPoint(item.getShort_posts_gift_num() + ""));
        helper.setText(R.id.mTvZanNum, HnUtils.setNoPoint(item.getShort_posts_like_num() + ""));
        if (TextUtils.isEmpty(item.getPosts_like_id()) || "0".equals(item.getPosts_like_id())) {
            helper.getView(R.id.mTvZanNum).setSelected(false);
            helper.setTextColor(R.id.mTvZanNum, ContextCompat.getColor(getContext(), R.color.comm_text_color_black_s));
        } else {
            helper.getView(R.id.mTvZanNum).setSelected(true);
            helper.setTextColor(R.id.mTvZanNum, ContextCompat.getColor(getContext(), R.color.community_zan_select_color));
        }


        //第一次初始化，未知状态
        final QMUISpanTouchFixTextView mTvContent = helper.getView(R.id.mTvContent);
//        final TextView mTvContentMore = helper.getView(R.id.mTvContentMore);
        if (helper.getItemViewType() == HnCommunityListModel.CommunityVoiceType) {
            mTvContent.setMovementMethodDefault();
            mTvContent.setNeedForceEventToParent(true);
            mTvContent.setText(generateSp(item.getShort_posts_word()));
        } else {
            try {
                HnEmojiUtil.handlerEmojiText(mTvContent, item.getShort_posts_word(), getContext(), false);
            } catch (Exception e) {
                mTvContent.setText(item.getShort_posts_word());
            }
        }
        helper.setGone(R.id.mTvContentMore,true);
        item.setContent_state(STATE_NOT_OVERFLOW);
       if (item.getContent_state() == STATE_UNKNOW) {
           mTvContent.setMaxLines(Integer.MAX_VALUE);//设置文本的最大行数，为整数的最大数值
            mTvContent.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() {
                @Override
                public boolean onPreDraw() {
                    //这个回掉会调用多次，获取完行数后记得注销监听
                    mTvContent.getViewTreeObserver().removeOnPreDrawListener(this);
                    //holder.content.getViewTreeObserver().addOnPreDrawListener(null);
                    //如果内容显示的行数大于最大显示行数
                    if (mTvContent.getLineCount() > MAX_LINE_COUNT) {
                        mTvContent.setMaxLines(MAX_LINE_COUNT);//设置最大显示行数
                        helper.setGone(R.id.mTvContentMore,false);
                        item.setContent_state(STATE_COLLAPSED);//保存状态
                    } else {
                        helper.setGone(R.id.mTvContentMore,true);
                        item.setContent_state(STATE_NOT_OVERFLOW);
                    }
                    return true;
                }
            });
        } else {
            //如果之前已经初始化过了，则使用保存的状态。
            switch (item.getContent_state()) {
                case STATE_NOT_OVERFLOW:
                    helper.setGone(R.id.mTvContentMore,true);
                    break;
                case STATE_COLLAPSED:
                    mTvContent.setMaxLines(MAX_LINE_COUNT);
                    helper.setGone(R.id.mTvContentMore,false);
                    break;
                case STATE_EXPANDED:
                    mTvContent.setMaxLines(Integer.MAX_VALUE);
                    helper.setGone(R.id.mTvContentMore,false);
                    break;
            }
        }



        //全文和收起的点击事件
        helper.getView(R.id.mTvContentMore).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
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
                        FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvImageOne), mImageData.get(0));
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
                        mRecyclerItem.setLayoutManager(new GridLayoutManager(getContext(), 3));
                        mRecyclerItem.setAdapter(new CommRecyclerAdapter() {
                            @Override
                            protected void onBindView(com.hn.library.base.adapter.BaseViewHolder holder, final int position) {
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
                FrescoExtKt.setControllerDefUrl(mVideoplayer.thumbImageView, item.getShort_posts_images());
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
                    if (HnPrefUtils.getBoolean(HnConstants.Setting.IS_IN_CALL_VOICE, false)) {
                        HnToastUtils.showCenterToast("当前正在通话中，结束通话再来吧");
                        return;
                    }
                    Jzvd.releaseAllVideos();
                    if (!TextUtils.isEmpty(mPlayVoiceCommunityId)
                            && mPlayVoiceCommunityId.equals(item.getShort_posts_id())
                            && mVoicePlaying) {
                        mVoicePlaying = !mVoicePlaying;
                        MediaManager.pause();
                        HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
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
                        HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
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


        HnMeaRecyclerView mRecyclerTip = helper.getView(R.id.mRecyclerTip);
        if (item.getTag() == null || item.getTag().size() == 0) {
            mRecyclerTip.setVisibility(View.GONE);
        } else {
            mRecyclerTip.setVisibility(View.VISIBLE);
            if (mRecyclerTip.getItemDecorationCount() > 0) {
                if (mRecyclerTip.getItemDecorationAt(0) == null) {
                    mRecyclerTip.addItemDecoration(new HnSpacesFlowDecoration(HnDimenUtil.dp2px(getContext(), 12), HnDimenUtil.dp2px(getContext(), 16)));
                }
            } else {
                mRecyclerTip.addItemDecoration(new HnSpacesFlowDecoration(HnDimenUtil.dp2px(getContext(), 12), HnDimenUtil.dp2px(getContext(), 16)));
            }

            mRecyclerTip.setLayoutManager(new FlowLayoutManager());
            mRecyclerTip.setHasFixedSize(true);
            mRecyclerTip.setAdapter(new CommRecyclerAdapter() {
                @Override
                protected void onBindView(com.hn.library.base.adapter.BaseViewHolder holder, int position) {
                    if (position >= item.getTag().size()) return;
                    holder.setTextViewText(R.id.mTvSelectTip, "#" + item.getTag().get(position).getShort_posts_tag_text());
                    holder.getView(R.id.mTvSelectTip).setSelected(true);
                    holder.getView(R.id.mTvSelectTip).setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            HnCommunityTipActivity.luncher((BaseActivity) getContext(),
                                    item.getTag().get(position).getShort_posts_tag_id(),
                                    item.getTag().get(position).getShort_posts_tag_text());
                        }
                    });
                }

                @Override
                protected int getLayoutID(int position) {
                    return R.layout.adapter_community_publish_tip;
                }

                @Override
                public int getItemCount() {
                    return item.getTag().size();
                }
            });

        }
        helper.getView(R.id.mLlClick).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                HnCommunityDetailActivity.luncher((Activity) getContext(), item, item.getShort_posts_id(), true);
                item.setShort_posts_watch_num(item.getShort_posts_watch_num() + 1);
                notifyItemChanged(getData().indexOf(item));
            }
        });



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
        HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
        MediaManager.release();
        if (imageData == null || imageData.size() < 1)
            return;
        if (imagePosition >= imageData.size()) imagePosition = 0;
        HnCommunityLookMaxImageActivity.luncher((Activity) getContext(), imageData, imagePosition);
    }

}
