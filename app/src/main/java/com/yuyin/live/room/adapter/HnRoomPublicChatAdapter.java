package com.yuyin.live.room.adapter;

import com.hn.library.utils.HnColorfulNicknameUtil;

import com.hn.library.utils.RoomPerformanceTrace;

import static com.hn.library.utils.HnUiUtils.getResources;
import static com.hn.library.utils.HnUtils.getPackageName;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.text.HtmlCompat;
import androidx.recyclerview.widget.RecyclerView;

import android.graphics.NinePatch;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.text.Html;
import android.text.method.LinkMovementMethod;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.transition.Transition;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.coorchice.library.SuperTextView;
import com.hn.library.config.LyRedpacketContents;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUserControl;
import com.hn.library.emoji.HnEmojiUtil;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.fresco.RoomChatAvatarView;
import com.hn.library.glide.GlideUtil;
import com.hn.library.recycler.FlowLayoutManager;
import com.hn.library.recycler.HnSpacesFlowDecoration;
import com.hn.library.utils.HnDateUtils;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.utils.StringDesignUtil;
import com.hn.library.view.edit.HnSkinTextView;
import com.hn.library.utils.HnLevelUtil;
import com.rance.chatui.util.ChatUiUtils;
import com.reslibrarytwo.model.HnRoomMsgModel;
import com.yuyin.live.R;
import com.hn.library.ext.ContextExkKt;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.room.entity.HnIntimacyRelationEnterNotifyEntity;
import com.yuyin.live.room.entity.HnRoomImGiftMsgEntity;
import com.yuyin.live.room.entity.HnRoomPublicChatBean;
import com.yuyin.live.room.view.LotsView;
import com.yuyin.live.manager.HnSuperRichConfig;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;

import java.util.ArrayList;
import java.util.List;

/**
 */

public class HnRoomPublicChatAdapter extends BaseMultiItemQuickAdapter<HnRoomPublicChatBean, BaseViewHolder> {
    /**
     * Same as QuickAdapter#QuickAdapter(Context,int) but with
     * some initialization data.
     *
     * @param data A new list is created out of this one to avoid mutable list
     */
    private String noticeTitle = "官方公告：";
    private String mNowRoomId;

    /** Adapter retained by each blind-box row's nested RecyclerView. */
    private final class TreasureGiftAdapter extends CommRecyclerAdapter {
        private final List<HnRoomImGiftMsgEntity.DataBean.GiftBean> data = new ArrayList<>();

        private void replaceData(List<HnRoomImGiftMsgEntity.DataBean.GiftBean> gifts) {
            data.clear();
            if (gifts != null) {
                data.addAll(gifts);
            }
            notifyDataSetChanged();
        }

        @Override
        protected void onBindView(com.hn.library.base.adapter.BaseViewHolder holder, int position) {
            HnRoomImGiftMsgEntity.DataBean.GiftBean giftBean = data.get(position);
            if ("-1".equals(giftBean.getGift_id())) {
                FrescoImageView giftImage = holder.getView(R.id.mIvGiftItem);
                giftImage.setController(null);
                holder.setGone(R.id.mTvStart, true);
                holder.setGone(R.id.mTvNumItem, false);
                holder.setGone(R.id.mIvGiftItem, false);
                holder.setGone(R.id.iconCombo2, false);
                holder.setGone(R.id.iconCombo, false);
                return;
            }

            holder.setGone(R.id.mTvStart, false);
            holder.setGone(R.id.mTvNumItem, true);
            holder.setGone(R.id.mIvGiftItem, true);
            FrescoImageView giftImage = holder.getView(R.id.mIvGiftItem);
            FrescoExtKt.setControllerRoomGiftMax(giftImage, giftBean.getGift_logo());

            if (data.size() > 2) {
                holder.setTextViewText(R.id.mTvNumItem, "X" + giftBean.getGift_number());
                holder.setGone(R.id.iconCombo, false);
                holder.setGone(R.id.iconCombo2, false);
            } else {
                int giftNumber = TextUtils.isEmpty(giftBean.getGift_number())
                        ? 1 : Integer.valueOf(giftBean.getGift_number());
                holder.setGone(R.id.iconCombo, giftNumber > 1);
                if (giftNumber > 1) {
                    holder.setGone(R.id.iconCombo2, true);
                    holder.setTextViewText(R.id.mTvNumItem, getSpannableString(giftBean.getGift_number()));
                } else {
                    holder.setGone(R.id.iconCombo2, false);
                    holder.setTextViewText(R.id.mTvNumItem, "X" + giftBean.getGift_number());
                }
            }
        }

        @Override
        protected int getLayoutID(int position) {
            return R.layout.adapter_item_room_public_chat_send_treasure_all_item;
        }

        @Override
        public int getItemCount() {
            return data.size();
        }

        @Override
        public void onViewRecycled(@NonNull com.hn.library.base.adapter.BaseViewHolder holder) {
            FrescoImageView giftImage = holder.getView(R.id.mIvGiftItem);
            if (giftImage != null) {
                giftImage.setController(null);
            }
            super.onViewRecycled(holder);
        }

        private void clearImageControllers(RecyclerView recyclerView) {
            for (int i = 0; i < recyclerView.getChildCount(); i++) {
                View child = recyclerView.getChildAt(i);
                FrescoImageView giftImage = child.findViewById(R.id.mIvGiftItem);
                if (giftImage != null) {
                    giftImage.setController(null);
                }
            }
            data.clear();
        }
    }

    @Override
    public int getDefItemCount() {
        return super.getDefItemCount();
    }

    public HnRoomPublicChatAdapter(List<HnRoomPublicChatBean> data) {
        super(data);
        addItemType(HnRoomPublicChatBean.MSG_NOTICE, R.layout.adapter_item_room_public_chat_notice);
        addItemType(HnRoomPublicChatBean.MSG_SYSTEM, R.layout.adapter_item_room_public_chat_system);
        addItemType(HnRoomPublicChatBean.MSG_ENTER_ROOM, R.layout.adapter_item_room_public_chat_enter_room);
        addItemType(HnRoomPublicChatBean.MSG_EXIT_ROOM, R.layout.adapter_item_room_public_chat_enter_room);
        addItemType(HnRoomPublicChatBean.MSG_ENTER_ROOM_TREAD, R.layout.adapter_item_room_public_chat_tread_enter_room);
        addItemType(HnRoomPublicChatBean.MSG_NOMAL_MSG, R.layout.adapter_item_room_public_chat_nomal_msg);
        addItemType(HnRoomPublicChatBean.MSG_AUTO_WELCOME, R.layout.adapter_item_room_public_chat_nomal_msg);//
        addItemType(HnRoomPublicChatBean.MSG_COLLECT_ROOM, R.layout.adapter_item_room_public_chat_collect_room);
        addItemType(HnRoomPublicChatBean.MSG_SEND_GIFT, R.layout.adapter_item_room_public_chat_send_gift);
        addItemType(HnRoomPublicChatBean.MSG_WELCOME_WORD, R.layout.adapter_item_room_public_chat_welcome_word);
        addItemType(HnRoomPublicChatBean.MSG_OVERALL_GIFT, R.layout.adapter_item_room_public_chat_overall_gift);
//        addItemType(HnRoomPublicChatBean.MSG_EGG_HAMMER, R.layout.adapter_item_room_public_chat_egg_hammer);
        addItemType(HnRoomPublicChatBean.MSG_COLLECT_ROOM_HINT, R.layout.adapter_item_room_public_chat_collect_room_hint);
        addItemType(HnRoomPublicChatBean.MSG_RADIO_GUARD, R.layout.adapter_item_room_public_chat_egg_hammer);
        addItemType(HnRoomPublicChatBean.MSG_REDPACKET_OPEN, R.layout.adapter_item_room_public_chat_redpacket_open);//
        addItemType(HnRoomPublicChatBean.MSG_REDPACKET_GET, R.layout.adapter_item_room_public_chat_redpacket_get);
        addItemType(HnRoomPublicChatBean.MSG_REDPACKET_ALL_NOTIFY, R.layout.adapter_item_room_public_chat_redpacket_all_notify);//
        addItemType(HnRoomPublicChatBean.MSG_REDPACKET_ALL_NOTIFY_OTHER_ROOM, R.layout.adapter_item_room_public_chat_redpacket_get);
        addItemType(HnRoomPublicChatBean.MSG_SEND_TREASURE_OPEN, R.layout.adapter_item_room_public_chat_send_treasure);
        addItemType(HnRoomPublicChatBean.MSG_HINT_TO_SEAT, R.layout.adapter_item_room_public_chat_to_seat);
        addItemType(HnRoomPublicChatBean.MSG_FOLLOW_HOST, R.layout.adapter_item_room_public_chat_follow_host);
        addItemType(HnRoomPublicChatBean.MSG_LIVE_ROOM_TOPIC, R.layout.adapter_item_live_room_public_chat_topic);
        addItemType(HnRoomPublicChatBean.MSG_LIVE_ROOM_FOLLOW_HOST, R.layout.adapter_item_room_public_chat_follow_host_hint);
        addItemType(HnRoomPublicChatBean.MSG_NOMAL_EMOTION_MSG, R.layout.adapter_item_room_public_chat_nomal_emotion_msg);
        addItemType(HnRoomPublicChatBean.MSG_ONE_MINUTE_LATER_REMIND, R.layout.adapter_item_room_public_chat_one_minute_remind);
//        addItemType(HnRoomPublicChatBean.MSG_ROOM_TURNTABLE, R.layout.adapter_item_room_public_chat_turntable);
        addItemType(HnRoomPublicChatBean.MSG_ROOM_PK_INVITE, R.layout.adapter_item_room_public_chat_pk_invite);

        addItemType(HnRoomPublicChatBean.MSG_ROOM_PK_RESULT_MSG, R.layout.adapter_item_room_public_chat_system);
        addItemType(HnRoomPublicChatBean.MSG_ROOM_DOWN_OR_UP_SEAT, R.layout.adapter_item_room_public_chat_up_seat);
        addItemType(HnRoomPublicChatBean.MSG_ROOM_JOIN_FANS_GROUP, R.layout.adapter_item_room_public_fans_group_join);
//        addItemType(HnRoomPublicChatBean.MSG_ROOM_NUGGET, R.layout.adapter_item_room_public_chat_nugget);
        addItemType(HnRoomPublicChatBean.MSG_ROOM_SYSTEM_NOTICE, R.layout.adapter_item_room_system_msg);
        addItemType(HnRoomPublicChatBean.MSG_ROOM_RELATION_ENTER_ROOM, R.layout.adapter_item_room_relation_enter_room);
        addItemType(HnRoomPublicChatBean.MSG_ROOM_SEND_TREASURE, R.layout.adapter_item_room_public_chat_send_treasure_all);
//        addItemType(HnRoomPublicChatBean.MSG_ROOM_FOREST_BOSS, R.layout.adapter_item_room_public_chat_notice);
//        addItemType(HnRoomPublicChatBean.MSG_ROOM_FOREST_GIFT, R.layout.adapter_item_room_public_chat_turntable);
//        addItemType(HnRoomPublicChatBean.MSG_ROOM_SPACE_TRAVEL_GIFT, R.layout.adapter_item_room_public_chat_turntable);
        addItemType(HnRoomPublicChatBean.MSG_ROOM_LOTS, R.layout.adapter_item_room_public_chat_nomal_emotion_msg);
//        addItemType(HnRoomPublicChatBean.MSG_ROOM_LASSO_CATTLE, R.layout.adapter_item_room_public_chat_cattle);
//        addItemType(HnRoomPublicChatBean.MSG_ROOM_DRAGON_GIFT, R.layout.adapter_item_room_public_chat_dragon);
//        addItemType(HnRoomPublicChatBean.MSG_ROOM_DRAGONBOUNS_GIFT, R.layout.adapter_item_room_public_chat_dragonbouns);
//        addItemType(HnRoomPublicChatBean.MSG_ROOM_CAPSULE, R.layout.adapter_item_room_public_chat_turntable);

        addItemType(HnRoomPublicChatBean.MSG_ROOM_GAMEREWARD, R.layout.adapter_item_room_public_chat_turntable);
        // Keep the boost announcement visually consistent with official notices,
        // while retaining a dedicated item type for message handling.
        addItemType(HnRoomPublicChatBean.MSG_FRAGMENT_COLLECT_BOOST, R.layout.adapter_item_room_public_chat_notice);

        addChildClickViewIds(R.id.mTvSendName, R.id.mTvIncomeName, R.id.mTvToSeatHint, R.id.mTvCollectRoom, R.id.mTvFollowHost, R.id.llPkInviteRoot);
    }

    @Override
    protected void convert(BaseViewHolder helper, HnRoomPublicChatBean item) {
        long started = RoomPerformanceTrace.begin("room.public.bind");
        try {
            bindPublicMessage(helper, item);
        } finally {
            RoomPerformanceTrace.end("room.public.bind", started, helper.itemView);
        }
    }

    private void bindPublicMessage(BaseViewHolder helper, HnRoomPublicChatBean item) {
        switch (helper.getItemViewType()) {
            case HnRoomPublicChatBean.MSG_ROOM_RELATION_ENTER_ROOM:
                TextView tvRelation = helper.getView(R.id.mTvSystem);
                try {
                    if (item.getObj() != null && item.getObj() instanceof HnIntimacyRelationEnterNotifyEntity) {
                        HnIntimacyRelationEnterNotifyEntity ne = (HnIntimacyRelationEnterNotifyEntity) item.getObj();
                        if (ne != null && !TextUtils.isEmpty(ne.getNotify())) {

                            if (ne.getColor_text() != null && !ne.getColor_text().isEmpty()) {
                                String[] relation_texts = new String[ne.getColor_text().size()];
                                int[] relation_colors = new int[ne.getColor_text().size()];
                                for (int i = 0; i < ne.getColor_text().size(); i++) {
                                    relation_texts[i] = ne.getColor_text().get(i).getText();
                                    relation_colors[i] = Color.parseColor(ne.getColor_text().get(i).getColor());
                                }
                                tvRelation.setText(
                                        StringDesignUtil.getSpannableStringBuilder(
                                                ne.getNotify(),
                                                relation_texts,
                                                relation_colors
                                        )
                                );

                            } else {
                                tvRelation.setText(ne.getNotify());
                            }

                        }
                    }
                } catch (Exception e) {

                }
                break;
            case HnRoomPublicChatBean.MSG_ROOM_SYSTEM_NOTICE:
                TextView mTvSystem = helper.getView(R.id.mTvSystem);
                try {
                    if (item.getObj() != null) {
                        Object b1 = item.getObj();
                        List<HnRoomMsgModel.DataBean.ContentBean> bean = (List<HnRoomMsgModel.DataBean.ContentBean>) b1;
                        if (bean != null && bean.size() >= 2) {
                            String msg = bean.get(0).getText() + bean.get(1).getText();
                            mTvSystem.setText(
                                    StringDesignUtil.getSpannableStringBuilder(
                                            msg,
                                            new String[]{bean.get(0).getText(), bean.get(1).getText()},
                                            new int[]{Color.parseColor(bean.get(0).getColor()), Color.parseColor(bean.get(1).getColor())}
                                    )
                            );
                        }
                    }
                } catch (Exception e) {
                }
                break;
            case HnRoomPublicChatBean.MSG_HINT_TO_SEAT:
                break;
            case HnRoomPublicChatBean.MSG_NOTICE:
                SpannableString spannableNotice;
                if (!TextUtils.isEmpty(item.getContent()) && item.getContent().startsWith("系统通知：")) {
                    spannableNotice = new SpannableString(item.getContent());
                } else {
                    spannableNotice = new SpannableString(noticeTitle + item.getContent());
                }
                spannableNotice.setSpan(new ForegroundColorSpan(ContextCompat.getColor(getContext(), R.color.comm_text_color_white)), 0, noticeTitle.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                helper.setText(R.id.mTvNotice, spannableNotice);
                break;
            case HnRoomPublicChatBean.MSG_FRAGMENT_COLLECT_BOOST:
                helper.setText(R.id.mTvNotice, item.getContent());
                break;
            case HnRoomPublicChatBean.MSG_SYSTEM:
                helper.setText(R.id.mTvSystem, HnColorfulNicknameUtil.buildNicknameInText(
                        item.getContent(), item.getContentNickname(),
                        item.getContentColorfulNickname()));
                break;
            case HnRoomPublicChatBean.MSG_ENTER_ROOM:
            case HnRoomPublicChatBean.MSG_EXIT_ROOM:
                if (HnRoomPublicChatBean.MSG_ENTER_ROOM == helper.getItemViewType()) {
                    if (1 >= item.getEnter_room_day_number()) {
                        helper.setText(R.id.mTvHint, "进入了房间");
                    } else {
                        helper.setText(R.id.mTvHint, "连续" + (item.getEnter_room_day_number()) + "天来到房间");
                    }
                } else {
                    helper.setText(R.id.mTvHint, "离开了房间");
                }
                helper.setText(R.id.mTvName, HnColorfulNicknameUtil.buildNicknameInText(
                        item.getContent(), item.getContentNickname(),
                        item.getContentColorfulNickname()));
                HnLevelUtil.setUserLevel(helper.getView(R.id.mIvCharmLv), null,
                        helper.getView(R.id.mIvRichLv), item.getUserRichLv(),
                        helper.getView(R.id.mIvMedal), item.getUserNobilitySource());
               /* if (HnConstants.BOY.equals(item.getUserSex())) {
                    helper.setTextColor(R.id.mTvName, ContextCompat.getColor(getContext(), R.color.room_text_color_blues));
                } else {
                    helper.setTextColor(R.id.mTvName, ContextCompat.getColor(getContext(), R.color.room_text_color_reds));
                }*/
                if (item.isUserShowNew()) {
                    HnLevelUtil.setNewUserIcon((HnSkinTextView) helper.getView(R.id.mTvName), item.getUser_agent_category());
                } else {
                    ((HnSkinTextView) helper.getView(R.id.mTvName)).setLeftDrawable(0);
                }
                break;
//            case HnRoomPublicChatBean.MSG_ROOM_DRAGON_GIFT:
//                helper.setText(R.id.mTvName, item.getUserName());
//                StringBuilder stringBuilder1 = new StringBuilder();
////                stringBuilder1.append("[");
//                int size1 = item.getGift_list().size();
//                for (int i = 0; i < size1; i++) {
//                    HnRoomImGiftMsgEntity.DataBean.GiftBean gift = item.getGift_list().get(i);
//                    stringBuilder1.append(gift.getGift_name()).append(" x").append(gift.getGift_number());
//                    if (i != size1 - 1) {
//                        stringBuilder1.append(", ");
//                    }
//                }
////                stringBuilder1.append("]");
//                helper.setText(R.id.mTvNum, stringBuilder1.toString());
////                helper.setText(R.id.mTvNum, "[" + item.getGiftName() + " x" + item.getGiftNumber() + "]");
//                helper.setText(R.id.gameName, "参与" + item.getContent());
//                break;
//            case HnRoomPublicChatBean.MSG_ROOM_DRAGONBOUNS_GIFT:
//                helper.setText(R.id.mTvName, item.getUserName());
//                StringBuilder stringBuilder2 = new StringBuilder();
////                stringBuilder1.append("[");
//                stringBuilder2.append(" x").append(item.getBouns()+ HnAppConfigUtil.getCoinName());
////                stringBuilder1.append("]");
//                helper.setText(R.id.mTvNum, stringBuilder2.toString());
////                helper.setText(R.id.mTvNum, "[" + item.getGiftName() + " x" + item.getGiftNumber() + "]");
//                helper.setText(R.id.gameName, "寻得" + item.getContent());
//                break;
//            case HnRoomPublicChatBean.MSG_ROOM_CAPSULE:
//                helper.setText(R.id.gameName, "在摩天轮");
//                helper.setText(R.id.mTvName, "" + item.getUserName() + " ");
//                helper.setText(R.id.mTvNum, "[" + item.getGiftName() + " x" + item.getGiftNumber() + "]");
//                break;
            case HnRoomPublicChatBean.MSG_ENTER_ROOM_TREAD:
                HnLevelUtil.setRichLevel(helper.getView(R.id.mIvRichLv), item.getUserRichLv());

                if (item.isUserShowNew()) {
                    HnLevelUtil.setNewUserIcon((HnSkinTextView) helper.getView(R.id.mIvNewUser), item.getUser_agent_category());
                    helper.setGone(R.id.mIvNewUser, false);
                } else {
                    helper.setGone(R.id.mIvNewUser, true);
                }
                String c2;
                if (TextUtils.isEmpty(item.getContent())) {
                    c2 = item.getUserName()
                            + item.getHintTrad() + item.getUserMicName()
                            + "  " + HnUiUtils.getString(R.string.enter_room_l);
                } else {
                    c2 = item.getUserName() + "  通过 全服广播  " + HnUiUtils.getString(R.string.enter_room_l);
                }
                SpannableString spannableTread = new SpannableString(c2);
                spannableTread.setSpan(new ForegroundColorSpan(ContextCompat.getColor(getContext(), R.color.comm_room_text_blue)),
                        0, item.getUserName().length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                spannableTread.setSpan(new ForegroundColorSpan(ContextCompat.getColor(getContext(), R.color.comm_room_text_blue)),
                        item.getUserName().length() + item.getHintTrad().length(),
                        item.getUserName().length() + item.getHintTrad().length() + item.getUserMicName().length(),
                        Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                helper.setText(R.id.mTvName, HnColorfulNicknameUtil.applyNickname(
                        spannableTread, 0, item.getUserName().length(),
                        item.getUserColorfulNickname()));
                break;
            case HnRoomPublicChatBean.MSG_AUTO_WELCOME:
                helper.getView(R.id.rlFans).setVisibility(View.GONE);
                HnLevelUtil.setUserLevel(helper.getView(R.id.mIvCharmLv), item.getUserCharmLv(),
                        helper.getView(R.id.mIvRichLv), item.getUserRichLv(),
                        helper.getView(R.id.mIvMedal), item.getUserNobilitySource(),
                        helper.getView(R.id.mIvHeadTitle), item.getUserTitleSource());

                helper.setText(R.id.mTvName, HnColorfulNicknameUtil.buildNickname(item.getUserName(), item.getUserColorfulNickname()));
                if (TtRoomConstans.GUARD_GOLD.equals(item.getGuardType())) {
                    helper.setImageResource(R.id.mIvGuradType, R.drawable.icon_radio_gurad_min_lv_3);
                    helper.setGone(R.id.mIvGuradType, false);
                } else if (TtRoomConstans.GUARD_SILVER.equals(item.getGuardType())) {
                    helper.setImageResource(R.id.mIvGuradType, R.drawable.icon_radio_gurad_min_lv_2);
                    helper.setGone(R.id.mIvGuradType, false);
                } else if (TtRoomConstans.GUARD_BRONZE.equals(item.getGuardType())) {
                    helper.setImageResource(R.id.mIvGuradType, R.drawable.icon_radio_gurad_min_lv_1);
                    helper.setGone(R.id.mIvGuradType, false);
                } else {
                    helper.setGone(R.id.mIvGuradType, true);
                }
                ((RoomChatAvatarView) helper.getView(R.id.mIvUserHead)).bindAvatar(item.getUserAvater());
                if (TtRoomConstans.userIsSuperAdmin(item.getUserType())) {
                    helper.setImageResource(R.id.mIvAdmin, R.drawable.icon_room_service);
                    helper.setGone(R.id.mIvAdmin, false);
                } else if (TtRoomConstans.userIsOwner(item.getUserType())) {
                    helper.setImageResource(R.id.mIvAdmin, R.drawable.icon_room_house);
                    helper.setGone(R.id.mIvAdmin, false);
                } else if (TtRoomConstans.userIsAdmin(item.getUserType())) {
                    helper.setImageResource(R.id.mIvAdmin, R.drawable.icon_room_admin);
                    helper.setGone(R.id.mIvAdmin, false);
                } else {
                    helper.setGone(R.id.mIvAdmin, true);
                }

                helper.setGone(R.id.mIvGoodNumber, !HnUserControl.getInstance().isGoodUserNumber(item.getUserNumber(), ""));
                helper.setGone(R.id.mIvNewUser, !item.isUserShowNew());
                SpannableString autoSp = new SpannableString("欢迎  @" + item.getContent() + "  来到" + (item.isHouse() ? "我的房间" : item.getRoomName()));
                autoSp.setSpan(new ForegroundColorSpan(Color.parseColor("#00FFEB")), 3, 5 + item.getContent().length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                helper.setText(R.id.mTvContent, HnColorfulNicknameUtil.buildNicknameInText(
                        autoSp, item.getContentNickname(), item.getContentColorfulNickname()));

                String bubble33 = item.getUser_bubble_source();
                if (TextUtils.isEmpty(bubble33)){
                    helper.getView(R.id.mTvContent).setBackground(ContextCompat.getDrawable(getContext(), R.drawable.shape_black_t84_6));
                } else {
                    Glide.with(getContext())
                                .asBitmap()
                                .load(bubble33)
                                .apply(new RequestOptions().diskCacheStrategy(DiskCacheStrategy.RESOURCE))
                                .into(new SimpleTarget<Bitmap>() {
                                    @Override
                                    public void onResourceReady(@NonNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
//                                        if (NinePatch.isNinePatchChunk(resource.getNinePatchChunk())) {
//                                            NinePatchDrawable drawable = new NinePatchDrawable(resource, resource.getNinePatchChunk(), new Rect(), null);
//                                            helper.getView(R.id.mTvContent).setBackground(drawable);
//                                        } else {
//                                            NinePatchDrawable drawable = new NinePatchDrawable(resource, GlideUtil.createNinePic(resource.getWidth(), resource.getHeight()), new Rect(), null);
//                                            helper.getView(R.id.mTvContent).setBackground(drawable);
//                                        }
                                        helper.getView(R.id.mTvContent).setBackground(createBubbleDrawable(resource));
                                    }
                                });
                }
                break;

            case HnRoomPublicChatBean.MSG_NOMAL_MSG:
            case HnRoomPublicChatBean.MSG_NOMAL_EMOTION_MSG:
            {
                if (helper.getItemViewType() == HnRoomPublicChatBean.MSG_NOMAL_MSG) {
                    TextView tvForbidden = helper.getView(R.id.tvForbidden);
                    if (item.isForbidden()) {
                        tvForbidden.setVisibility(View.VISIBLE);
                        if (!TextUtils.isEmpty(item.getForbidden_msg())) {
                            tvForbidden.setText(item.getForbidden_msg());
                        } else {
                            tvForbidden.setText("内容违规，发送失败");
                        }
                    } else {
                        tvForbidden.setVisibility(View.GONE);
                    }
                }


                helper.getView(R.id.rlFans).setVisibility(View.GONE);
                if (!TextUtils.isEmpty(item.getFans_group_name())) {
                    HnLevelUtil.setUserLevelWithFansGroup(
                            helper.getView(R.id.mIvCharmLv), item.getUserCharmLv(),
                            helper.getView(R.id.mIvRichLv), item.getUserRichLv(),
                            helper.getView(R.id.mIvMedal), item.getUserNobilitySource(),
                            helper.getView(R.id.mIvHeadTitle), item.getUserTitleSource(),
                            helper.getView(R.id.rlFans), helper.getView(R.id.tvFansName), helper.getView(R.id.tvFansLevel),
                            item.getFans_group_name(), Integer.parseInt(item.getFans_group_user_level()));
                } else {
                    HnLevelUtil.setUserLevel(helper.getView(R.id.mIvCharmLv), item.getUserCharmLv(),
                            helper.getView(R.id.mIvRichLv), item.getUserRichLv(),
                            helper.getView(R.id.mIvMedal), item.getUserNobilitySource(),
                            helper.getView(R.id.mIvHeadTitle), item.getUserTitleSource());
                }

                TextView mTvName = helper.getView(R.id.mTvName);

//                TextView mTvContent = null;
//                FrameLayout.LayoutParams layoutParams;
//
//                RelativeLayout rlMsgContent = null;
//
//                if (helper.getItemViewType() == HnRoomPublicChatBean.MSG_NOMAL_MSG) {
//                    mTvContent = helper.getView(R.id.mTvContent);
//                    layoutParams = (FrameLayout.LayoutParams) mTvContent.getLayoutParams();
//                } else {
//                    rlMsgContent = helper.getView(R.id.rlMsgContent);
//                    layoutParams = (FrameLayout.LayoutParams) rlMsgContent.getLayoutParams();
//                }

                String bubble = item.getUser_bubble_source();
                if (TextUtils.isEmpty(bubble)){
                    if (helper.getItemViewType() == HnRoomPublicChatBean.MSG_NOMAL_MSG) {
                        helper.getView(R.id.mTvContent).setBackground(ContextCompat.getDrawable(getContext(), R.drawable.shape_black_t84_6));
                    } else {
                        helper.getView(R.id.rlMsgContent).setBackground(ContextCompat.getDrawable(getContext(), R.drawable.shape_black_t84_6));
                    }
                } else {
                    Glide.with(getContext())
                            .asBitmap()
                            .load(bubble)
                            .apply(new RequestOptions().diskCacheStrategy(DiskCacheStrategy.RESOURCE))
                            .into(new SimpleTarget<Bitmap>() {
                                @Override
                                public void onResourceReady(@NonNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
//                                    if (NinePatch.isNinePatchChunk(resource.getNinePatchChunk())) {
//                                        NinePatchDrawable drawable = new NinePatchDrawable(resource, resource.getNinePatchChunk(), new Rect(), null);
//                                        if (helper.getItemViewType() == HnRoomPublicChatBean.MSG_NOMAL_MSG) {
//                                            helper.getView(R.id.mTvContent).setBackground(drawable);
//                                        } else {
//                                            helper.getView(R.id.rlMsgContent).setBackground(drawable);
//                                        }
//                                    } else {
//                                        NinePatchDrawable drawable = new NinePatchDrawable(resource, GlideUtil.createNinePic(resource.getWidth(), resource.getHeight()), new Rect(), null);
//                                        if (helper.getItemViewType() == HnRoomPublicChatBean.MSG_NOMAL_MSG) {
//                                            helper.getView(R.id.mTvContent).setBackground(drawable);
//                                        } else {
//                                            helper.getView(R.id.rlMsgContent).setBackground(drawable);
//                                        }
//                                    }
                                    NinePatchDrawable drawable = createBubbleDrawable(resource);
                                    if(helper.getItemViewType() == HnRoomPublicChatBean.MSG_NOMAL_MSG){
                                        helper.getView(R.id.mTvContent).setBackground(drawable);
                                    }else {
                                        helper.getView(R.id.rlMsgContent).setBackground(drawable);
                                    }
                                }
                            });
                }
//                if ("Y".equals(item.getIs_last_month_super_user())) {
//                    if (layoutParams != null) {
//                        layoutParams.setMargins(
//                                (int) HnUtils.dp2px(getContext().getResources(), 8.0f),
//                                (int) HnUtils.dp2px(getContext().getResources(), 8.0f),
//                                (int) HnUtils.dp2px(getContext().getResources(), 8.0f),
//                                (int) HnUtils.dp2px(getContext().getResources(), 4.0f)
//                        );
//                    }
//                    mTvName.setTextColor(ContextCompat.getColor(getContext(), R.color.super_rich_in_room));
//                    ChatUiUtils.setBubbleGif(
//                            HnSuperRichConfig.getInstance().bindBubbleGifData(),
//                            helper.getView(R.id.mIvLeftTop),
//                            helper.getView(R.id.mIvLeftBottom),
//                            helper.getView(R.id.mIvRightTop),
//                            helper.getView(R.id.mIvRightBottom),
//                            helper.getView(R.id.mIvBigLeftBottom),
//                            helper.getView(R.id.mIvBigRightBottom));
//                    if (!TextUtils.isEmpty(HnSuperRichConfig.getInstance().get9patch())) {
//                        Glide.with(getContext())
//                                .asBitmap()
//                                .load(HnSuperRichConfig.getInstance().get9patch())
//                                .apply(new RequestOptions().diskCacheStrategy(DiskCacheStrategy.RESOURCE))
//                                .into(new SimpleTarget<Bitmap>() {
//                                    @Override
//                                    public void onResourceReady(@NonNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
//                                        if (NinePatch.isNinePatchChunk(resource.getNinePatchChunk())) {
//                                            NinePatchDrawable drawable = new NinePatchDrawable(resource, resource.getNinePatchChunk(), new Rect(), null);
//                                            if (helper.getItemViewType() == HnRoomPublicChatBean.MSG_NOMAL_MSG) {
//                                                helper.getView(R.id.mTvContent).setBackground(drawable);
//                                            } else {
//                                                helper.getView(R.id.rlMsgContent).setBackground(drawable);
//                                            }
//                                        } else {
//                                            NinePatchDrawable drawable = new NinePatchDrawable(resource, GlideUtil.createNinePic(resource.getWidth(), resource.getHeight()), new Rect(), null);
//                                            if (helper.getItemViewType() == HnRoomPublicChatBean.MSG_NOMAL_MSG) {
//                                                helper.getView(R.id.mTvContent).setBackground(drawable);
//                                            } else {
//                                                helper.getView(R.id.rlMsgContent).setBackground(drawable);
//                                            }
//                                        }
//                                    }
//                                });
//
//                    } else {
//
//                        if (helper.getItemViewType() == HnRoomPublicChatBean.MSG_NOMAL_MSG) {
//                            helper.getView(R.id.mTvContent).setBackground(ContextCompat.getDrawable(getContext(), R.drawable.shape_black_t84_6));
//                        } else {
//                            helper.getView(R.id.rlMsgContent).setBackground(ContextCompat.getDrawable(getContext(), R.drawable.shape_black_t84_6));
//                        }
//
//                    }
//                } else {
//                    if (layoutParams != null) {
//                        layoutParams.setMargins(0, 0, 0, 0);
//                    }
//                    if (helper.getItemViewType() == HnRoomPublicChatBean.MSG_NOMAL_MSG) {
//                        helper.getView(R.id.mTvContent).setBackground(ContextCompat.getDrawable(getContext(), R.drawable.shape_black_t84_6));
//                    } else {
//                        helper.getView(R.id.rlMsgContent).setBackground(ContextCompat.getDrawable(getContext(), R.drawable.shape_black_t84_6));
//                    }
//
//                    mTvName.setTextColor(ContextCompat.getColor(getContext(), R.color.comm_text_color_white_t20));
//                    ChatUiUtils.setBubbleGif(
//                            null,
//                            helper.getView(R.id.mIvLeftTop),
//                            helper.getView(R.id.mIvLeftBottom),
//                            helper.getView(R.id.mIvRightTop),
//                            helper.getView(R.id.mIvRightBottom),
//                            helper.getView(R.id.mIvBigLeftBottom),
//                            helper.getView(R.id.mIvBigRightBottom));
//                }
//                if (helper.getItemViewType() == HnRoomPublicChatBean.MSG_NOMAL_MSG) {
//                    if (mTvContent != null) {
//                        mTvContent.setLayoutParams(layoutParams);
//                    }
//                } else {
//                    if (rlMsgContent != null) {
//                        rlMsgContent.setLayoutParams(layoutParams);
//                    }
//                }

                mTvName.setText( HnColorfulNicknameUtil.buildNickname(item.getUserName(), item.getUserColorfulNickname()));

                if (TtRoomConstans.GUARD_GOLD.equals(item.getGuardType())) {
                    helper.setImageResource(R.id.mIvGuradType, R.drawable.icon_radio_gurad_min_lv_3);
                    helper.setGone(R.id.mIvGuradType, false);
                } else if (TtRoomConstans.GUARD_SILVER.equals(item.getGuardType())) {
                    helper.setImageResource(R.id.mIvGuradType, R.drawable.icon_radio_gurad_min_lv_2);
                    helper.setGone(R.id.mIvGuradType, false);
                } else if (TtRoomConstans.GUARD_BRONZE.equals(item.getGuardType())) {
                    helper.setImageResource(R.id.mIvGuradType, R.drawable.icon_radio_gurad_min_lv_1);
                    helper.setGone(R.id.mIvGuradType, false);
                } else {
                    helper.setGone(R.id.mIvGuradType, true);
                }
                helper.setGone(R.id.mIvGoodNumber, !HnUserControl.getInstance().isGoodUserNumber(item.getUserNumber(), ""));
              /*  if (HnConstants.BOY.equals(item.getUserSex())) {
                    helper.setTextColor(R.id.mTvName, ContextCompat.getColor(getContext(), R.color.room_text_color_blues));
                } else {
                    helper.setTextColor(R.id.mTvName, ContextCompat.getColor(getContext(), R.color.room_text_color_reds));
                }*/
                HnLevelUtil.setNewUserIcon((HnSkinTextView) helper.getView(R.id.mIvNewUser), item.getUser_agent_category());
                helper.setGone(R.id.mIvNewUser, !item.isUserShowNew());

                if (helper.getItemViewType() == HnRoomPublicChatBean.MSG_NOMAL_MSG) {
                    try {
                        TextView mTvContent2 = helper.getView(R.id.mTvContent);
                        if (!TextUtils.isEmpty(item.getColor_word())
                                && !TextUtils.isEmpty(item.getWord_color())
                                && !TextUtils.isEmpty(item.getContent())) {
                            HnEmojiUtil.handlerEmojiTextWithColor(mTvContent2, item.getContent(), getContext(), item.getColor_word(), item.getWord_color());
                        } else {
                            HnEmojiUtil.handlerEmojiText(mTvContent2, item.getContent(), getContext(), false);
                        }
                    } catch (Exception e) {
                        helper.setText(R.id.mTvContent, item.getContent());
                    }

                    helper.getView(R.id.mTvContent).setOnLongClickListener(new View.OnLongClickListener() {
                        @Override
                        public boolean onLongClick(View view) {
                            try {
                                ClipboardManager clipboard = (ClipboardManager) getContext().getSystemService(Context.CLIPBOARD_SERVICE);
                                clipboard.setPrimaryClip(ClipData.newPlainText("copyText", item.getContent()));
                                HnToastUtils.showToastShort("已复制到剪贴板");
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                            return false;
                        }
                    });
                } else if (helper.getItemViewType() == HnRoomPublicChatBean.MSG_NOMAL_EMOTION_MSG) {
                    FrescoExtKt.setControllerDefUrl(helper.getView(R.id.mIvGiftEmotion), item.getContent(),FrescoExtKt.Width_Size_Min);
                }


                ((RoomChatAvatarView) helper.getView(R.id.mIvUserHead)).bindAvatar(item.getUserAvater());
                if (TtRoomConstans.userIsSuperAdmin(item.getUserType())) {
                    helper.setImageResource(R.id.mIvAdmin, R.drawable.icon_room_service);
                    helper.setGone(R.id.mIvAdmin, false);
                } else if (TtRoomConstans.userIsOwner(item.getUserType())) {
                    helper.setImageResource(R.id.mIvAdmin, R.drawable.icon_room_house);
                    helper.setGone(R.id.mIvAdmin, false);
                } else if (TtRoomConstans.userIsAdmin(item.getUserType())) {
                    helper.setImageResource(R.id.mIvAdmin, R.drawable.icon_room_admin);
                    helper.setGone(R.id.mIvAdmin, false);
                } else {
                    helper.setGone(R.id.mIvAdmin, true);
                }
            }
                break;
            case HnRoomPublicChatBean.MSG_COLLECT_ROOM:
                helper.setText(R.id.mTvName, HnColorfulNicknameUtil.buildNicknameInText(
                        item.getContent(), item.getContentNickname(),
                        item.getContentColorfulNickname()));
                break;
            case HnRoomPublicChatBean.MSG_SEND_GIFT:
                if (!TextUtils.isEmpty(item.getContent())) {
                    if (!TextUtils.isEmpty(item.getUserName()) && item.getUserName().length() > 4) {
                        item.setUserName(item.getUserName().substring(0, 4) + "..");
                    }
                    if (!TextUtils.isEmpty(item.getUserMicName()) && item.getUserMicName().length() > 4) {
                        item.setUserMicName(item.getUserMicName().substring(0, 4) + "..");
                    }
                    helper.setText(R.id.tvSendText, "送给TA");
                    TextView tvGiftName = helper.getView(R.id.mTvName);
                    String ttt = item.getUserMicName() + " 的 " + item.getContent() + item.getUserName();
                    CharSequence giftText = StringDesignUtil.getSpannableStringBuilder(
                                    ttt,
                                    new String[]{" 的 "},
                                    new int[]{ContextCompat.getColor(getContext(), R.color.comm_text_color_white)}
                            );
                    tvGiftName.setText(HnColorfulNicknameUtil.applyNickname(
                            giftText, ttt.length() - item.getUserName().length(), ttt.length(),
                            item.getUserColorfulNickname()));
//                    helper.setText(R.id.mTvNameMic, item.getGiftName());
                    helper.setGone(R.id.mTvNameMic, true);
                } else {
                    helper.setGone(R.id.mTvNameMic, false);
                    if (!TextUtils.isEmpty(item.getUserName()) && item.getUserName().length() > 6) {
                        item.setUserName(item.getUserName().substring(0, 6) + "..");
                    }
                    if (!TextUtils.isEmpty(item.getUserMicName()) && item.getUserMicName().length() > 6) {
                        item.setUserMicName(item.getUserMicName().substring(0, 6) + "..");
                    }
                    helper.setText(R.id.tvSendText, "送给");
                    helper.setText(R.id.mTvName, HnColorfulNicknameUtil.buildNickname(item.getUserName(), item.getUserColorfulNickname()));
                    helper.setText(R.id.mTvNameMic, item.getUserMicName());
                }
                helper.setText(R.id.mTvNum, "X" + item.getGiftNumber());
                FrescoExtKt.setControllerRoomGift(helper.getView(R.id.mIvGift), item.getGiftLogo());

                break;
            case HnRoomPublicChatBean.MSG_WELCOME_WORD:
                helper.setText(R.id.mTvContent, item.getContent());
                break;
            case HnRoomPublicChatBean.MSG_OVERALL_GIFT:
                bindOverallGift(helper, item);
                break;
            case HnRoomPublicChatBean.MSG_COLLECT_ROOM_HINT:
                TextView mTvCollectRoom = helper.getView(R.id.mTvCollectRoom);
                if (item.isCollectFlg()) {
//                    mTvCollectRoom.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.shape_ddd_30));
                    helper.setBackgroundResource(R.id.mTvCollectRoom, R.drawable.btn_icon_collected);
                } else {
                    helper.setBackgroundResource(R.id.mTvCollectRoom, R.drawable.btn_icon_collect);
//                    helper.setText(R.id.mTvCollectRoom, R.string.collect_room);
//                    mTvCollectRoom.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.shape_gradient_collect_max));
                }
                break;
            case HnRoomPublicChatBean.MSG_RADIO_GUARD:
                helper.setTextColor(R.id.mTvContent, ContextCompat.getColor(getContext(), R.color.room_text_color_yellow));
                if (TtRoomConstans.GUARD_GOLD.equals(item.getGuardType())) {
                    ((HnSkinTextView) helper.getView(R.id.mTvContent)).setRightDrawable(R.drawable.icon_radio_gurad_min_lv_3);
                } else if (TtRoomConstans.GUARD_SILVER.equals(item.getGuardType())) {
                    ((HnSkinTextView) helper.getView(R.id.mTvContent)).setRightDrawable(R.drawable.icon_radio_gurad_min_lv_2);
                } else {
                    ((HnSkinTextView) helper.getView(R.id.mTvContent)).setRightDrawable(R.drawable.icon_radio_gurad_min_lv_1);
                }

                SpannableString spannableGuard = new SpannableString(
                        String.format(
                                HnUiUtils.getString(R.string.user_buy_host_guard),
                                item.getUserName(),
                                item.getUserMicName(),
                                "的" + item.getGuardName()));
                spannableGuard.setSpan(new ForegroundColorSpan(ContextCompat.getColor(getContext(), R.color.comm_text_color_white)),
                        0,
                        item.getUserName().length(),
                        Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                spannableGuard.setSpan(new ForegroundColorSpan(ContextCompat.getColor(getContext(), R.color.comm_text_color_white)),
                        item.getUserName().length() + " 成为了 ".length(),
                        item.getUserName().length() + " 成为了 ".length() + item.getUserMicName().length(),
                        Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                helper.setText(R.id.mTvContent, HnColorfulNicknameUtil.applyNickname(
                        spannableGuard, 0, item.getUserName().length(),
                        item.getUserColorfulNickname()));

                break;
            case HnRoomPublicChatBean.MSG_REDPACKET_OPEN:

                HnLevelUtil.setUserLevel(helper.getView(R.id.mIvCharmLv), item.getUserCharmLv(),
                        helper.getView(R.id.mIvRichLv), item.getUserRichLv(),
                        helper.getView(R.id.mIvMedal), item.getUserNobilitySource());

                helper.setText(R.id.mTvName, HnColorfulNicknameUtil.buildNickname(item.getUserName(), item.getUserColorfulNickname()));
                if (TtRoomConstans.GUARD_GOLD.equals(item.getGuardType())) {
                    helper.setImageResource(R.id.mIvGuradType, R.drawable.icon_radio_gurad_min_lv_3);
                    helper.setGone(R.id.mIvGuradType, false);
                } else if (TtRoomConstans.GUARD_SILVER.equals(item.getGuardType())) {
                    helper.setImageResource(R.id.mIvGuradType, R.drawable.icon_radio_gurad_min_lv_2);
                    helper.setGone(R.id.mIvGuradType, false);
                } else if (TtRoomConstans.GUARD_BRONZE.equals(item.getGuardType())) {
                    helper.setImageResource(R.id.mIvGuradType, R.drawable.icon_radio_gurad_min_lv_1);
                    helper.setGone(R.id.mIvGuradType, false);
                } else {
                    helper.setGone(R.id.mIvGuradType, true);
                }

                helper.setGone(R.id.mIvGoodNumber, !HnUserControl.getInstance().isGoodUserNumber(item.getUserNumber(), ""));
                HnLevelUtil.setNewUserIcon((HnSkinTextView) helper.getView(R.id.mIvNewUser), item.getUser_agent_category());
                helper.setGone(R.id.mIvNewUser, !item.isUserShowNew());
                ((RoomChatAvatarView) helper.getView(R.id.mIvUserHead)).bindAvatar(item.getUserAvater());

                if (TtRoomConstans.userIsSuperAdmin(item.getUserType())) {
                    helper.setImageResource(R.id.mIvAdmin, R.drawable.icon_room_service);
                    helper.setGone(R.id.mIvAdmin, false);
                } else if (TtRoomConstans.userIsOwner(item.getUserType())) {
                    helper.setImageResource(R.id.mIvAdmin, R.drawable.icon_room_house);
                    helper.setGone(R.id.mIvAdmin, false);
                } else if (TtRoomConstans.userIsAdmin(item.getUserType())) {
                    helper.setImageResource(R.id.mIvAdmin, R.drawable.icon_room_admin);
                    helper.setGone(R.id.mIvAdmin, false);
                } else {
                    helper.setGone(R.id.mIvAdmin, true);
                }

                helper.setText(R.id.mTvContent, item.getContent());
                if (LyRedpacketContents.Open_Can.equals(item.getRepacketType())) {
                    ((SuperTextView) helper.getView(R.id.mTvBg)).setSolid(ContextCompat.getColor(getContext(), R.color.redpacket_room_no_open_bg));
                } else {
                    ((SuperTextView) helper.getView(R.id.mTvBg)).setSolid(ContextCompat.getColor(getContext(), R.color.redpacket_room_open_bg));
                }
                switch (item.getRepacketType()) {
                    case LyRedpacketContents.Open_Can:
                        helper.setText(R.id.mTvOpenType, "领取红包");
                        break;
                    case LyRedpacketContents.Open_Have:
                    case LyRedpacketContents.Open_RepeatGet:
                        helper.setText(R.id.mTvOpenType, "已领取");
                        break;
                    case LyRedpacketContents.Open_NotCan:
                        helper.setText(R.id.mTvOpenType, "不可领取");
                        break;
                    case LyRedpacketContents.Open_Expires:
                        helper.setText(R.id.mTvOpenType, "已过期");
                        break;
                    case LyRedpacketContents.Open_Sack:
                    default:
                        helper.setText(R.id.mTvOpenType, "已抢光");
                        break;
                }
                break;
            case HnRoomPublicChatBean.MSG_REDPACKET_ALL_NOTIFY:
                HnLevelUtil.setUserLevel(helper.getView(R.id.mIvCharmLv), item.getUserCharmLv(),
                        helper.getView(R.id.mIvRichLv), item.getUserRichLv(),
                        helper.getView(R.id.mIvMedal), item.getUserNobilitySource());

                helper.setText(R.id.mTvName, HnColorfulNicknameUtil.buildNickname(item.getUserName(), item.getUserColorfulNickname()));
                if (TtRoomConstans.GUARD_GOLD.equals(item.getGuardType())) {
                    helper.setImageResource(R.id.mIvGuradType, R.drawable.icon_radio_gurad_min_lv_3);
                    helper.setGone(R.id.mIvGuradType, false);
                } else if (TtRoomConstans.GUARD_SILVER.equals(item.getGuardType())) {
                    helper.setImageResource(R.id.mIvGuradType, R.drawable.icon_radio_gurad_min_lv_2);
                    helper.setGone(R.id.mIvGuradType, false);
                } else if (TtRoomConstans.GUARD_BRONZE.equals(item.getGuardType())) {
                    helper.setImageResource(R.id.mIvGuradType, R.drawable.icon_radio_gurad_min_lv_1);
                    helper.setGone(R.id.mIvGuradType, false);
                } else {
                    helper.setGone(R.id.mIvGuradType, true);
                }

                helper.setGone(R.id.mIvGoodNumber, !HnUserControl.getInstance().isGoodUserNumber(item.getUserNumber(), ""));
                HnLevelUtil.setNewUserIcon((HnSkinTextView) helper.getView(R.id.mIvNewUser), item.getUser_agent_category());
                helper.setGone(R.id.mIvNewUser, !item.isUserShowNew());
                ((RoomChatAvatarView) helper.getView(R.id.mIvUserHead)).bindAvatar(item.getUserAvater());

                if (TtRoomConstans.userIsSuperAdmin(item.getUserType())) {
                    helper.setImageResource(R.id.mIvAdmin, R.drawable.icon_room_service);
                    helper.setGone(R.id.mIvAdmin, false);
                } else if (TtRoomConstans.userIsOwner(item.getUserType())) {
                    helper.setImageResource(R.id.mIvAdmin, R.drawable.icon_room_house);
                    helper.setGone(R.id.mIvAdmin, false);
                } else if (TtRoomConstans.userIsAdmin(item.getUserType())) {
                    helper.setImageResource(R.id.mIvAdmin, R.drawable.icon_room_admin);
                    helper.setGone(R.id.mIvAdmin, false);
                } else {
                    helper.setGone(R.id.mIvAdmin, true);
                }

                ///产品要求做统一不区分是否是在同一个房间。
                String content1;

                if(item.getCount_down_time() == null || item.getCount_down_time().equals("0")){
                    content1 =  item.getUserName() + "  在【" + item.getRoomName() + "】发送了一个  全服红包  已开抢 ";
                }else {
                    content1 =  item.getUserName() + "  在【" + item.getRoomName() + "】发送了一个  全服红包  将在 "+ HnDateUtils.convertSecondsToMinutes(item.getCount_down_time())+"分钟后开抢。";
                }

                SpannableString spannableString1 = new SpannableString(content1);
                ForegroundColorSpan colorSpan1 = new ForegroundColorSpan(Color.YELLOW);
                int startIndex1 = content1.indexOf("全服红包");
                int endIndex1 = startIndex1 + "全服红包".length();
                spannableString1.setSpan(colorSpan1, startIndex1, endIndex1, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);

                helper.setText(R.id.mTvContent, HnColorfulNicknameUtil.applyNickname(
                        spannableString1, 0, item.getUserName().length(),
                        item.getUserColorfulNickname()));
//                helper.setText(R.id.mTvContent, content1);
//                int bstart1 = content1.indexOf("全服红包");
//                if (bstart1 > -1 && (bstart1 + 4) > -1) {
//                    SpannableString spannableString = new SpannableString(content1);
//                    spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FFB440")), bstart1, (bstart1 + 4), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
//                    helper.setText(R.id.mTvContent, spannableString);
//                } else {
//                    helper.setText(R.id.mTvContent, content1);
//                }
                break;

            case HnRoomPublicChatBean.MSG_REDPACKET_ALL_NOTIFY_OTHER_ROOM:

                String content2;

                if(item.getCount_down_time() == null || item.getCount_down_time().equals("0")){
                    content2 =  item.getUserName() + "  在【" + item.getRoomName() + "】发送了一个  全服红包  已开抢 ";

                }else {
                    content2 =  item.getUserName() + "  在【" + item.getRoomName() + "】发送了一个  全服红包  将在 "+ HnDateUtils.convertSecondsToMinutes(item.getCount_down_time())+"分钟后开抢。";

                }

                SpannableString spannableString2 = new SpannableString(content2);
                ForegroundColorSpan colorSpan2 = new ForegroundColorSpan(Color.YELLOW);
                int startIndex2 = content2.indexOf("全服红包");
                int endIndex2 = startIndex2 + "全服红包".length();
                spannableString2.setSpan(colorSpan2, startIndex2, endIndex2, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);

                helper.setText(R.id.mTvConetnt, HnColorfulNicknameUtil.applyNickname(
                        spannableString2, 0, item.getUserName().length(),
                        item.getUserColorfulNickname()));

                break;
            case HnRoomPublicChatBean.MSG_REDPACKET_GET:
                String content = "";
                if (HnUserControl.getInstance().isMe(item.getUserMicId())) {
                    if (HnUserControl.getInstance().isMe(item.getUserId())) {
                        content = "你  领了  自己  的  红包";
                    } else {
                        content = item.getUserName() + "  领了你的  红包";
                    }
                } else {

                    if (item.getUserId().equals(item.getUserMicId())) {
                        content = item.getUserName() + "  领了  自己  的  红包";
                    } else if (HnUserControl.getInstance().isMe(item.getUserId())) {
                        content = "你  领了  " + item.getUserMicName() + "  的  红包";
                    } else {
                        content = item.getUserName() + "  领了  " + item.getUserMicName() + "  的  红包";
                    }
                }
                if (item.getRepacketSack()) {
                    content = content + "  红包已被领完";
                }
                if (!TextUtils.isEmpty(content)) {
                    int bstart = content.indexOf("红包");
                    if (bstart > -1 && (bstart + 2) > -1) {
                        SpannableString spannableString = new SpannableString(content);
                        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FFCE37")), bstart, (bstart + 2), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                        helper.setText(R.id.mTvConetnt, HnColorfulNicknameUtil.buildNicknameInText(
                                spannableString, item.getUserName(), item.getUserColorfulNickname()));
                    } else {
                        helper.setText(R.id.mTvConetnt, HnColorfulNicknameUtil.buildNicknameInText(
                                content, item.getUserName(), item.getUserColorfulNickname()));
                    }
                } else {
                    helper.setText(R.id.mTvConetnt, content);
                }
                break;
            case HnRoomPublicChatBean.MSG_SEND_TREASURE_OPEN:
                boolean systemNotice = false;
                if (!TextUtils.isEmpty(item.getContent())) {
                    systemNotice = true;
                    helper.setGone(R.id.mTvContent, false);
                    helper.setText(R.id.mTvContent, item.getContent());
                } else {
                    helper.setGone(R.id.mTvContent, true);
                }
                helper.setText(R.id.mTvName, HnColorfulNicknameUtil.buildNickname(item.getUserName(), item.getUserColorfulNickname()));
                helper.setText(R.id.mTvNameMic, item.getUserId().equals(item.getUserMicId()) ? "自己" : item.getUserMicName());

//                if(!item.getTreasureNum().isEmpty()){
//                    helper.setGone(R.id.iconCombo, Integer.valueOf(item.getTreasureNum()) <= 1);
//                }

                helper.setText(R.id.mTvGiftNum, "X" + item.getGiftNumber());
                if (systemNotice){
                    helper.setText(R.id.mTvNum, "");
                } else {
                    helper.setText(R.id.mTvNum, item.getTreasureNum().isEmpty() ? "" : "X" + item.getTreasureNum());
                }
                helper.setText(R.id.mTvGiftName, item.getGiftName());
                if(!TextUtils.isEmpty(item.getGiftLogo())){
                    FrescoExtKt.setControllerRoomGiftOriginal(helper.getView(R.id.mIvGiftImage), item.getGiftLogo());
                    helper.setGone(R.id.mTvGiftName, true);
                    helper.setGone(R.id.mIvGiftImage, false);
                }else {
                    helper.setGone(R.id.mTvGiftName, false);
                    helper.setGone(R.id.mIvGiftImage, true);
                }

                FrescoExtKt.setControllerRoomGift(helper.getView(R.id.mIvGift), item.getTreasureIcon());
                break;
            case HnRoomPublicChatBean.MSG_ROOM_SEND_TREASURE:
                helper.setText(R.id.mTvName, HnColorfulNicknameUtil.buildNickname(item.getUserName(), item.getUserColorfulNickname()));
                helper.setText(R.id.mTvNameMic, item.getUserId().equals(item.getUserMicId()) ? "自己" : item.getUserMicName());
//                helper.setText(R.id.mTvNum, " " + item.getTreasureName() + (item.getTreasureNum().isEmpty() ? "" : ("X" + item.getTreasureNum())));
                if(item.getGiftNumber()!=null&&Integer.valueOf(item.getGiftNumber())>1){
                    helper.setText(R.id.mTvNum, " "+ item.getTreasureName() + "X" + item.getGiftNumber());
                }else {
                    helper.setText(R.id.mTvNum, " "+ item.getTreasureName() + (item.getTreasureNum().isEmpty()?"":"X") + item.getTreasureNum());
                }
                FrescoExtKt.setControllerRoomGiftCenterInside(helper.getView(R.id.mIvGift), item.getTreasureIcon());
                RecyclerView mRecycler = helper.getView(R.id.mRecycler);
                TreasureGiftAdapter giftAdapter = null;
                Object recyclerTag = mRecycler.getTag();
                if (recyclerTag instanceof TreasureGiftAdapter) {
                    giftAdapter = (TreasureGiftAdapter) recyclerTag;
                }
                if (giftAdapter == null) {
                    giftAdapter = new TreasureGiftAdapter();
                    mRecycler.setHasFixedSize(true);
                    mRecycler.addItemDecoration(new HnSpacesFlowDecoration(
                            HnDimenUtil.dp2px(getContext(), 2),
                            HnDimenUtil.dp2px(getContext(), 4)));
                    mRecycler.setLayoutManager(new FlowLayoutManager() {
                        @Override
                        public boolean canScrollVertically() {
                            return false;
                        }

                        @Override
                        public boolean canScrollHorizontally() {
                            return false;
                        }
                    });
                    mRecycler.setAdapter(giftAdapter);
                    mRecycler.setTag(giftAdapter);
                }

                List<HnRoomImGiftMsgEntity.DataBean.GiftBean> displayGifts = new ArrayList<>();
                if (item.getGift_list() != null && !item.getGift_list().isEmpty()) {
                    // Keep the protocol list untouched. The leading placeholder is
                    // presentation state owned by the nested adapter.
                    displayGifts.add(new HnRoomImGiftMsgEntity.DataBean.GiftBean("-1"));
                    displayGifts.addAll(item.getGift_list());
                }
                giftAdapter.replaceData(displayGifts);
                break;
            case HnRoomPublicChatBean.MSG_FOLLOW_HOST:
                helper.setText(R.id.mTvHint, "");
                helper.setText(R.id.mTvName, HnColorfulNicknameUtil.buildNicknameInText(
                        item.getContent(), item.getContentNickname(),
                        item.getContentColorfulNickname()));
                HnLevelUtil.setUserLevel(helper.getView(R.id.mIvCharmLv), null,
                        helper.getView(R.id.mIvRichLv), item.getUserRichLv(),
                        helper.getView(R.id.mIvMedal), item.getUserNobilitySource());
                if (item.isUserShowNew()) {
                    HnLevelUtil.setNewUserIcon((HnSkinTextView) helper.getView(R.id.mTvName), item.getUser_agent_category());
                } else {
                    ((HnSkinTextView) helper.getView(R.id.mTvName)).setLeftDrawable(0);
                }
                break;
            case HnRoomPublicChatBean.MSG_LIVE_ROOM_TOPIC:
                SpannableString sbs = new SpannableString("本期话题：" + item.getContent());
                sbs.setSpan(new ForegroundColorSpan(ContextCompat.getColor(getContext(), R.color.comm_text_color_white)), 0, 5, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                helper.setText(R.id.mTvNotice, sbs);
                break;
            case HnRoomPublicChatBean.MSG_LIVE_ROOM_FOLLOW_HOST:
//                TextView mTvFollowHost = helper.getView(R.id.mTvFollowHost);
//                if (item.isFollowFlg()) {
//                    mTvFollowHost.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.shape_ddd_30));
//                    helper.setText(R.id.mTvFollowHost, "已关注");
//                } else {
//                    helper.setText(R.id.mTvFollowHost, "关注主播");
//                    mTvFollowHost.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.shape_gradient_collect_max));
//                }
                if (item.isFollowFlg()) {
//                    mTvCollectRoom.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.shape_ddd_30));
                    helper.setBackgroundResource(R.id.mTvFollowHost, R.drawable.btn_icon_collected);
                } else {
                    helper.setBackgroundResource(R.id.mTvFollowHost, R.drawable.btn_icon_collect);
//                    helper.setText(R.id.mTvCollectRoom, R.string.collect_room);
//                    mTvCollectRoom.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.shape_gradient_collect_max));
                }
                break;
            case HnRoomPublicChatBean.MSG_ONE_MINUTE_LATER_REMIND:
                helper.setText(R.id.tvHint, HnColorfulNicknameUtil.buildNicknameInText(
                        item.getUserName() + " 进房间一分钟啦，", item.getUserName(),
                        item.getUserColorfulNickname()));
                helper.setText(R.id.tvInviteHint, "邀请TA上麦一起玩吧～");
                break;
            case HnRoomPublicChatBean.MSG_ROOM_GAMEREWARD:
                try {
                    if(item.getConversationText()!=null){
                        helper.setText(R.id.mTvName, HtmlCompat.fromHtml(item.getConversationText(), HtmlCompat.FROM_HTML_MODE_LEGACY));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;
            case HnRoomPublicChatBean.MSG_ROOM_PK_INVITE:
                try {
                    if (item.getContent() != null) {
                        if (item.getContent().length() > 10) {
                            helper.setText(R.id.tvInviteInfo, "" + item.getContent().substring(0, 10) + "...发起pk邀请 ");
                        } else {
                            helper.setText(R.id.tvInviteInfo, "" + item.getContent() + "发起pk邀请 ");
                        }
                    }
                } catch (Exception e) {
                    helper.setText(R.id.tvInviteInfo, "" + item.getContent() + "发起pk邀请 ");
                    e.printStackTrace();
                }
                break;
            case HnRoomPublicChatBean.MSG_ROOM_PK_RESULT_MSG:
                if (item.getContent() != null) {
                    helper.setText(R.id.mTvSystem, item.getContent());
                }
                break;
            case HnRoomPublicChatBean.MSG_ROOM_DOWN_OR_UP_SEAT:
                String seatContent = "";
                if ((TtRoomConstans.BOSS_SEAT_NUMBER + "").equals(item.getContent())) {
                    seatContent = item.getUserName() + (item.isUpSeat() ? "上" : "下") + "了老板位";
                } else if ((TtRoomConstans.HOST_SEAT_NUMBER + "").equals(item.getContent())) {
                    seatContent = item.getUserName() + (item.isUpSeat() ? "上" : "下") + "了主持位";
                } else {
                    seatContent = item.getUserName() + (item.isUpSeat() ? "上" : "下") + "了" + item.getContent() + "号麦";
                }
                SpannableString spannableString = new SpannableString(seatContent);
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#00FFEB")), 0, item.getUserName().length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                helper.setText(R.id.mTvSystem, HnColorfulNicknameUtil.applyNickname(
                        spannableString, 0, item.getUserName().length(),
                        item.getUserColorfulNickname()));
                break;
            case HnRoomPublicChatBean.MSG_ROOM_JOIN_FANS_GROUP:
                String join_text = item.getContent() + " 已加入粉丝团";
                SpannableString ss_join = new SpannableString(join_text);
                ss_join.setSpan(new ForegroundColorSpan(Color.parseColor("#00FFEB")), 0, item.getContent().length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                helper.setText(R.id.mTvSystem, HnColorfulNicknameUtil.buildNicknameInText(
                        ss_join, item.getContentNickname(), item.getContentColorfulNickname()));
                break;
//            case HnRoomPublicChatBean.MSG_ROOM_NUGGET:
//                String content_nugget = noticeTitle + item.getUserName() + " " + (item.isLuck() ? "许愿瓶" : "梦幻许愿瓶") +
//                        "获得 " + item.getGiftName() + "x" + item.getGiftNumber() +
//                        " (" + item.getGiftCoin() + HnAppConfigUtil.getCoinName() + ")";
//                SpannableString ss = new SpannableString(content_nugget);
//                ss.setSpan(new ForegroundColorSpan(ContextExkKt.getResColor(getContext(), R.color.comm_text_color_white)), 0, noticeTitle.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
//                helper.setText(R.id.mTvContent, ss);
//                break;
//            case HnRoomPublicChatBean.MSG_ROOM_FOREST_BOSS:
//                helper.setText(R.id.mTvNotice, "系统通知：" + item.getContent());
//                break;
//            case HnRoomPublicChatBean.MSG_ROOM_FOREST_GIFT:
//                helper.setText(R.id.mTvName, "" + item.getUserName() + " ");
//                helper.setText(R.id.mTvNum, "[" + item.getGiftName() + " x" + item.getGiftNumber() + "]");
//                helper.setText(R.id.gameName, "在森林茶会");
//                break;
//            case HnRoomPublicChatBean.MSG_ROOM_SPACE_TRAVEL_GIFT:
//                helper.setText(R.id.mTvName, item.getUserName());
//                StringBuilder stringBuilder = new StringBuilder();
//                stringBuilder.append("[");
//                int size = item.getGift_list().size();
//                for (int i = 0; i < size; i++) {
//                    HnRoomImGiftMsgEntity.DataBean.GiftBean gift = item.getGift_list().get(i);
//                    stringBuilder.append(gift.getGift_name()).append(" x").append(gift.getGift_number());
//                    if (i != size - 1) {
//                        stringBuilder.append(", ");
//                    }
//                }
//                stringBuilder.append("]");
//                helper.setText(R.id.mTvNum, stringBuilder.toString());
////                helper.setText(R.id.mTvNum, "[" + item.getGiftName() + " x" + item.getGiftNumber() + "]");
//                helper.setText(R.id.gameName, "在" + item.getContent());
//                break;
//
//            case HnRoomPublicChatBean.MSG_ROOM_LASSO_CATTLE:
//            {
//                String originalStringCattle = "官方公告：牛气！"+item.getUserName()+"在荒漠捕牛中成功捕获"+item.getCattleName()+"(x" + item.getCattleOdd()+")"+"，获得了"+item.getGiftName()+" x"+item.getGiftNumber();
//                int greenColor1 = Color.parseColor("#29EB80");
//                SpannableString spannableStringCattle = new SpannableString(originalStringCattle);
//
//                int startTitleCattle = originalStringCattle.indexOf("官方公告：");
//                int endTitleCattle = startTitleCattle + "官方公告：".length();
//                spannableStringCattle.setSpan(new ForegroundColorSpan(greenColor1), startTitleCattle, endTitleCattle, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
//
//                int startCattle = originalStringCattle.indexOf(item.getCattleName() + "(x" + item.getCattleOdd()+")");
//                int endCattle = startCattle + (item.getCattleName() + "(x" + item.getCattleOdd()+")").length();
//                spannableStringCattle.setSpan(new ForegroundColorSpan(greenColor1), startCattle, endCattle, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
//
//                int startGift = originalStringCattle.indexOf(item.getGiftName() + " x" + item.getGiftNumber());
//                int endGift = startGift + (item.getGiftName() + " x" + item.getGiftNumber()).length();
//                spannableStringCattle.setSpan(new ForegroundColorSpan(greenColor1), startGift, endGift, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
//
//                TextView textViewCattle = helper.getView(R.id.mTvName);
//                textViewCattle.setText(spannableStringCattle);
////                textViewCattle.setMovementMethod(LinkMovementMethod.getInstance());
//            }
//            break;

            case HnRoomPublicChatBean.MSG_ROOM_LOTS:
            {
                helper.getView(R.id.rlFans).setVisibility(View.GONE);
                if (!TextUtils.isEmpty(item.getFans_group_name())) {
                    HnLevelUtil.setUserLevelWithFansGroup(
                            helper.getView(R.id.mIvCharmLv), item.getUserCharmLv(),
                            helper.getView(R.id.mIvRichLv), item.getUserRichLv(),
                            helper.getView(R.id.mIvMedal), item.getUserNobilitySource(),
                            helper.getView(R.id.mIvHeadTitle), item.getUserTitleSource(),
                            helper.getView(R.id.rlFans), helper.getView(R.id.tvFansName), helper.getView(R.id.tvFansLevel),
                            item.getFans_group_name(), Integer.parseInt(item.getFans_group_user_level()));
                } else {
                    HnLevelUtil.setUserLevel(helper.getView(R.id.mIvCharmLv), item.getUserCharmLv(),
                            helper.getView(R.id.mIvRichLv), item.getUserRichLv(),
                            helper.getView(R.id.mIvMedal), item.getUserNobilitySource(),
                            helper.getView(R.id.mIvHeadTitle), item.getUserTitleSource());
                }

                TextView mTvName = helper.getView(R.id.mTvName);
                RelativeLayout rlMsgContent = rlMsgContent = helper.getView(R.id.rlMsgContent);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams)rlMsgContent.getLayoutParams();


                if ("Y".equals(item.getIs_last_month_super_user())) {
                    if (layoutParams != null) {
                        layoutParams.setMargins(
                                (int) HnUtils.dp2px(getContext().getResources(), 8.0f),
                                (int) HnUtils.dp2px(getContext().getResources(), 8.0f),
                                (int) HnUtils.dp2px(getContext().getResources(), 8.0f),
                                (int) HnUtils.dp2px(getContext().getResources(), 4.0f)
                        );
                    }
                    mTvName.setTextColor(ContextCompat.getColor(getContext(), R.color.super_rich_in_room));
                    ChatUiUtils.setBubbleGif(
                            HnSuperRichConfig.getInstance().bindBubbleGifData(),
                            helper.getView(R.id.mIvLeftTop),
                            helper.getView(R.id.mIvLeftBottom),
                            helper.getView(R.id.mIvRightTop),
                            helper.getView(R.id.mIvRightBottom),
                            helper.getView(R.id.mIvBigLeftBottom),
                            helper.getView(R.id.mIvBigRightBottom));
                    if (!TextUtils.isEmpty(HnSuperRichConfig.getInstance().get9patch())) {
                        Glide.with(getContext())
                                .asBitmap()
                                .load(HnSuperRichConfig.getInstance().get9patch())
                                .apply(new RequestOptions().diskCacheStrategy(DiskCacheStrategy.RESOURCE))
                                .into(new SimpleTarget<Bitmap>() {
                                    @Override
                                    public void onResourceReady(@NonNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
//                                        if (NinePatch.isNinePatchChunk(resource.getNinePatchChunk())) {
//                                            NinePatchDrawable drawable = new NinePatchDrawable(resource, resource.getNinePatchChunk(), new Rect(), null);
//                                            helper.getView(R.id.rlMsgContent).setBackground(drawable);
//                                        } else {
//                                            NinePatchDrawable drawable = new NinePatchDrawable(resource, GlideUtil.createNinePic(resource.getWidth(), resource.getHeight()), new Rect(), null);
//                                            helper.getView(R.id.rlMsgContent).setBackground(drawable);
//                                        }
                                        helper.getView(R.id.rlMsgContent).setBackground(createBubbleDrawable(resource));
                                    }
                                });

                    } else {
                        rlMsgContent.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.shape_black_t84_6));
                    }
                } else {
                    if (layoutParams != null) {
                        layoutParams.setMargins(0, 0, 0, 0);
                    }
                    rlMsgContent.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.shape_black_t84_6));

                    mTvName.setTextColor(ContextCompat.getColor(getContext(), R.color.comm_text_color_white_t20));
                    ChatUiUtils.setBubbleGif(
                            null,
                            helper.getView(R.id.mIvLeftTop),
                            helper.getView(R.id.mIvLeftBottom),
                            helper.getView(R.id.mIvRightTop),
                            helper.getView(R.id.mIvRightBottom),
                            helper.getView(R.id.mIvBigLeftBottom),
                            helper.getView(R.id.mIvBigRightBottom));
                }
                rlMsgContent.setLayoutParams(layoutParams);

                mTvName.setText( HnColorfulNicknameUtil.buildNickname(item.getUserName(), item.getUserColorfulNickname()));

                if (TtRoomConstans.GUARD_GOLD.equals(item.getGuardType())) {
                    helper.setImageResource(R.id.mIvGuradType, R.drawable.icon_radio_gurad_min_lv_3);
                    helper.setGone(R.id.mIvGuradType, false);
                } else if (TtRoomConstans.GUARD_SILVER.equals(item.getGuardType())) {
                    helper.setImageResource(R.id.mIvGuradType, R.drawable.icon_radio_gurad_min_lv_2);
                    helper.setGone(R.id.mIvGuradType, false);
                } else if (TtRoomConstans.GUARD_BRONZE.equals(item.getGuardType())) {
                    helper.setImageResource(R.id.mIvGuradType, R.drawable.icon_radio_gurad_min_lv_1);
                    helper.setGone(R.id.mIvGuradType, false);
                } else {
                    helper.setGone(R.id.mIvGuradType, true);
                }
                helper.setGone(R.id.mIvGoodNumber, !HnUserControl.getInstance().isGoodUserNumber(item.getUserNumber(), ""));
              /*  if (HnConstants.BOY.equals(item.getUserSex())) {
                    helper.setTextColor(R.id.mTvName, ContextCompat.getColor(getContext(), R.color.room_text_color_blues));
                } else {
                    helper.setTextColor(R.id.mTvName, ContextCompat.getColor(getContext(), R.color.room_text_color_reds));
                }*/
                HnLevelUtil.setNewUserIcon((HnSkinTextView) helper.getView(R.id.mIvNewUser), item.getUser_agent_category());
                helper.setGone(R.id.mIvNewUser, !item.isUserShowNew());

                rlMsgContent.removeAllViews();
                LotsView lotsView = new LotsView(getContext());
                lotsView.setData(item);
                rlMsgContent.addView(lotsView, -2, -2);

                ((RoomChatAvatarView) helper.getView(R.id.mIvUserHead)).bindAvatar(item.getUserAvater());
                if (TtRoomConstans.userIsSuperAdmin(item.getUserType())) {
                    helper.setImageResource(R.id.mIvAdmin, R.drawable.icon_room_service);
                    helper.setGone(R.id.mIvAdmin, false);
                } else if (TtRoomConstans.userIsOwner(item.getUserType())) {
                    helper.setImageResource(R.id.mIvAdmin, R.drawable.icon_room_house);
                    helper.setGone(R.id.mIvAdmin, false);
                } else if (TtRoomConstans.userIsAdmin(item.getUserType())) {
                    helper.setImageResource(R.id.mIvAdmin, R.drawable.icon_room_admin);
                    helper.setGone(R.id.mIvAdmin, false);
                } else {
                    helper.setGone(R.id.mIvAdmin, true);
                }
            }
            break;
        }
    }

    @Override
    public void onViewRecycled(@NonNull BaseViewHolder holder) {
        RoomChatAvatarView avatar = holder.itemView.findViewById(R.id.mIvUserHead);
        if (avatar != null) avatar.clearAvatar();
        FrescoImageView gift = holder.itemView.findViewById(R.id.mIvGift);
        if (gift != null) gift.setController(null);
        FrescoImageView openedGift = holder.itemView.findViewById(R.id.mIvGiftImage);
        if (openedGift != null) openedGift.setController(null);
        RecyclerView recyclerView = holder.itemView.findViewById(R.id.mRecycler);
        if (recyclerView != null && recyclerView.getTag() instanceof TreasureGiftAdapter) {
            ((TreasureGiftAdapter) recyclerView.getTag()).clearImageControllers(recyclerView);
        }
        super.onViewRecycled(holder);
    }

    private void bindOverallGift(BaseViewHolder helper, HnRoomPublicChatBean item) {
        TextView contentView = helper.getView(R.id.mTvOverallGift);
        String senderName = limitOverallGiftName(item.getUserName());
        String receiverName = limitOverallGiftName(item.getUserMicName());
        String sendGiftText = TextUtils.isEmpty(item.getSend_gift_text())
                ? "" : item.getSend_gift_text();
        String firstLine = "官方公告：" + senderName + " 对 " + receiverName
                + (TextUtils.isEmpty(sendGiftText) ? "" : sendGiftText + "，");
        String coinName = HnAppConfigUtil.getmConfihBean() == null
                ? "" : HnAppConfigUtil.getmConfihBean().getCoin_name();
        String secondLine = "壕刷 " + safeText(item.getGiftName())
                + "(" + safeText(item.getGiftCoin()) + coinName + ")x"
                + safeText(item.getGiftNumber());

        SpannableStringBuilder content = new SpannableStringBuilder(firstLine)
//                .append('\n')
                .append(secondLine);
        int firstLineEnd = firstLine.length();
        int giftTextStart = firstLineEnd - (TextUtils.isEmpty(sendGiftText) ? 0 : sendGiftText.length() + 1);
        if (giftTextStart < firstLineEnd) {
            content.setSpan(new ForegroundColorSpan(Color.YELLOW), giftTextStart, firstLineEnd,
                    Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        }
        content.setSpan(new ForegroundColorSpan(Color.YELLOW), firstLineEnd, content.length(),
                Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);

        int senderStart = "官方公告：".length();
        int senderEnd = senderStart + senderName.length();
        content = HnColorfulNicknameUtil.applyNickname(content, senderStart, senderEnd,
                item.getUserColorfulNickname());
        setOverallGiftUserLink(content, senderStart, senderEnd, item.getUserId(), contentView.getContext());

        int receiverStart = senderEnd + " 对 ".length();
        int receiverEnd = receiverStart + receiverName.length();
        setOverallGiftUserLink(content, receiverStart, receiverEnd, item.getUserMicId(), contentView.getContext());

        contentView.setHighlightColor(Color.TRANSPARENT);
        contentView.setMovementMethod(LinkMovementMethod.getInstance());
        contentView.setText(content);
    }

    private void setOverallGiftUserLink(SpannableStringBuilder content, int start, int end,
                                        String userId, Context context) {
        if (TextUtils.isEmpty(userId) || start >= end) return;
        content.setSpan(new ClickableSpan() {
            @Override
            public void onClick(@NonNull View widget) {
                HnUserHomeActivity.luncher(context, userId);
            }

            @Override
            public void updateDrawState(@NonNull TextPaint ds) {
                ds.setUnderlineText(false);
            }
        }, start, end, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
    }

    private String limitOverallGiftName(String name) {
        if (TextUtils.isEmpty(name)) return "";
        int codePointCount = name.codePointCount(0, name.length());
        if (codePointCount <= 6) return name;
        return name.substring(0, name.offsetByCodePoints(0, 6));
    }

    private String safeText(String value) {
        return value == null ? "" : value;
    }

    private SpannableString getSpannableString(String number){
        SpannableString spannableString = new SpannableString(number);
        for (int i = 0; i < number.length(); i++) {
            int digit = Character.getNumericValue(number.charAt(i));
            Drawable drawable = ContextCompat.getDrawable(getContext(), getResources().getIdentifier("commbo_" + digit, "drawable", getPackageName()));
            drawable.setBounds(0, 0, 25, 40);
            ImageSpan imageSpan = new ImageSpan(drawable, ImageSpan.ALIGN_BOTTOM);
            spannableString.setSpan(imageSpan, i, i + 1, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        }
        return spannableString;
    }

    /** Creates a stretchable bubble without letting the bitmap's intrinsic size affect layout. */
    private NinePatchDrawable createBubbleDrawable(Bitmap resource) {
        byte[] sourceChunk = resource.getNinePatchChunk();
        byte[] chunk = NinePatch.isNinePatchChunk(sourceChunk)
                ? sourceChunk
                : GlideUtil.createNinePic(resource.getWidth(), resource.getHeight());
        return new NinePatchDrawable(resource, chunk, new Rect(), null) {
            @Override public int getIntrinsicWidth() { return -1; }
            @Override public int getIntrinsicHeight() { return -1; }
            @Override public int getMinimumWidth() { return 0; }
            @Override public int getMinimumHeight() { return 0; }
        };
    }

    public void setNowRoomId(String roomId) {
        this.mNowRoomId = roomId;
    }

}
