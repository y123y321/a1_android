package com.yuyin.live.room;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;

import com.coorchice.library.SuperTextView;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.HnHeadWearContainerView;
import com.hn.library.writelog.HnWriteLogSDCard;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.SVGAVideoEntity;
import com.yuyin.live.R;
import com.hn.library.ext.SVGALoadUtilKt;
import com.yuyin.live.ui.gift.biganim.TxGiftSVGACacheControl;
import com.yuyin.live.live.biz.HnLiveBiz;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/**
 */

public class TtRoomConstans {
    /**
     * 房间列表
     */
    public final static String ROOM_LIST_TYPE_RECOMMEND = "recommend";//推荐
    public final static String ROOM_LIST_TYPE_HOT = "hot";//热门
    public final static String ROOM_LIST_TYPE_CATEGORY = "category";//分类
    public final static String ROOM_LIST_TYPE_PART_CATEGORY = "party_category";//分类
    public final static String ROOM_LIST_TYPE_COLLECT = "collect";//收藏
    public final static String ROOM_LIST_TYPE_SEARCH = "search";//搜索
    public final static String ROOM_LIST_TYPE_USER = "user";//用户的房间
    public final static String ROOM_LIST_TYPE_DOUGHNUT_RECOMMEND = "doughnut_index";//甜甜圈首页
    public final static String ROOM_LIST_TYPE_DOUGHNUT = "doughnut";//甜甜圈内页

    /**
     * 房间类型
     */
    public final static String ROOM_CATE_NORMAL = "normal";//交友
    public final static String ROOM_CATE_FRIEND = "friend";//速配
    public final static String ROOM_CATE_RADIO = "radio";//电台
    public final static String ROOM_CATE_MUSIC = "music";//音乐
    public final static String ROOM_CATE_TEAMBATTLES = "team_battles";//团战
    public final static String ROOM_CATE_ORDER = "order";//派单
    public final static String ROOM_SMALL_CIRCLE = "circle";//小圈厅
    public final static String ROOM_CATE_PATTED = "patted";//拍拍厅
    public final static String ROOM_CATE_BIDING = "biding";//拍卖厅
    public final static String ROOM_LIVE = "live";//直播房
    /**
     * 房间模式
     */
    public final static String ROOM_MODEL_FREE = "free";//自由麦
    public final static String ROOM_MODEL_AUTH = "auth";//排麦


    /**
     * 上麦方法
     * 上麦用户被动或主动
     * 允许值: 'passive(被抱上麦)', 'active(自己上麦)'
     */
    public final static String ROOM_TOMIC_PASSIVE = "passive";//被抱上麦
    public final static String ROOM_TOMIC_ACTIVE = "active";//自己上麦

    /**
     * 用户角色
     * 'normal(普通用户)', 'super_admin(超级管理员)', 'owner(房主)', 'admin(管理员)'
     */
    public final static String ROOM_ROLE_SUPERADMIN = "super_admin";//超级管理员
    public final static String ROOM_ROLE_OWNER = "owner";//房主
    public final static String ROOM_ROLE_ADMIN = "admin";//管理员
    public final static String ROOM_ROLE_NORMAL = "normal";//普通用户

    /**
     * 守护类型
     * 允许值: 'gold', 'silver', 'bronze'
     */
    public final static String GUARD_GOLD = "gold";
    public final static String GUARD_SILVER = "silver";
    public final static String GUARD_BRONZE = "bronze";

    /**
     * 等待位类型  boss、ordinary；释义：没有等待、在等待boss位、在等待老板位
     */
    public final static String ROOM_WAIT_BOSS = "boss";
    public final static String ROOM_WAIT_NORMAL = "ordinary";


    /**
     * 派单状态  'underway(进行中)', 'over(结束)', 'cancel(取消)'
     */
    public final static String ORDER_STATE_OVER = "over";
    public final static String ORDER_STATE_CANCEL = "cancel";

    /**
     * 判断是否老板等待位
     *
     * @param type
     * @return
     */
    public static boolean isRoomWaitBoss(String type) {
        if (!TextUtils.isEmpty(type) && ROOM_WAIT_BOSS.equals(type)) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * 是否在正常位
     *
     * @param type
     * @return
     */
    public static boolean isRoomWaitNormal(String type) {
        if (!TextUtils.isEmpty(type) && ROOM_WAIT_NORMAL.equals(type)) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * 是否在等待位
     *
     * @param type
     * @return
     */
    public static boolean isRoomWait(String type) {
        if (TextUtils.isEmpty(type)) {
            return false;
        } else {
            return true;
        }
    }

    /**
     * 老板位z座位号
     */
    public static final int BOSS_SEAT_NUMBER = 9;
    /**
     * 主持位座位号
     */
    public static final int HOST_SEAT_NUMBER = 0;

    /**
     * 用户是否管理员
     *
     * @param role
     * @return
     */
    public static boolean userIsAdmin(String role) {
        if (ROOM_ROLE_ADMIN.equals(role)) {
            return true;
        }
        return false;
    }

    /**
     * 用户是否房主
     *
     * @param role
     * @return
     */
    public static boolean userIsOwner(String role) {
        if (ROOM_ROLE_OWNER.equals(role)) {
            return true;
        }
        return false;
    }

    /**
     * 用户是房主或者管理员
     *
     * @param role
     * @return
     */
    public static boolean userIsOwnerOrAdmin(String role) {
        if (ROOM_ROLE_OWNER.equals(role) || ROOM_ROLE_ADMIN.equals(role)) {
            return true;
        }
        return false;
    }

    public static boolean userIsSuperOrOwner(String role) {
        if (ROOM_ROLE_SUPERADMIN.equals(role) || ROOM_ROLE_OWNER.equals(role)) {
            return true;
        }
        return false;
    }

    /**
     * 用户是否超级管理员
     *
     * @param role
     * @return
     */
    public static boolean userIsSuperAdmin(String role) {
        if (ROOM_ROLE_SUPERADMIN.equals(role)) {
            return true;
        }
        return false;
    }

    /**
     * 用户是否管理级人员
     *
     * @param role
     * @return
     */
    public static boolean userIsManage(String role) {
        if (ROOM_ROLE_SUPERADMIN.equals(role) || ROOM_ROLE_OWNER.equals(role) || ROOM_ROLE_ADMIN.equals(role)) {
            return true;
        }
        return false;
    }


    /**
     * 是否是新增的类型
     *
     * @param tip
     * @return
     */
    public static boolean isNewRoomTip(String tip) {
        if (TextUtils.isEmpty(tip)) {
            return true;
        } else if (ROOM_CATE_NORMAL.equals(tip) || ROOM_CATE_MUSIC.equals(tip)
                || ROOM_CATE_RADIO.equals(tip) || ROOM_CATE_FRIEND.equals(tip)
                || ROOM_CATE_TEAMBATTLES.equals(tip) || ROOM_CATE_ORDER.equals(tip)
                || ROOM_CATE_PATTED.equals(tip) || ROOM_CATE_BIDING.equals(tip)
                || HnLiveBiz.LIVE_ROOM_SET_LIVE.equals(tip) || ROOM_SMALL_CIRCLE.equals(tip)) {
            return false;
        }
        return true;
    }

    public static void setRoomBg(ImageView iv,
                                 SVGAImageView svgaImageView, String url, String svgaUrl) {
        if (iv == null || svgaImageView == null ) return;
        iv.setVisibility(View.VISIBLE);
        if(TextUtils.isEmpty(url)&&TextUtils.isEmpty(svgaUrl)){
            FrescoExtKt.setGlideUrlSelf(iv,R.drawable.icon_room_bg_nomal_1);
            return;
        }
        String needDownloadBigGift = TxGiftSVGACacheControl.getInstance().isNeedDownloadBigGift(url, url);
        if (!TextUtils.isEmpty(needDownloadBigGift)){
            HnWriteLogSDCard.writeLog("缓存","svga文件本地：房间内大背景：" + url);
            FrescoExtKt.setGlideFileSelf(iv,needDownloadBigGift);
        }else {
            HnWriteLogSDCard.writeLog("缓存","svga文件网络：房间内大背景：" + url);
            FrescoExtKt.setGlideUrlSelf(iv,url);
        }

//        svgaImageView.stopAnimation(true);
//        svgaImageView.clearAnimation();
//        if (TextUtils.isEmpty(svgaUrl)) return;
//        SVGALoadUtilKt.loadSVGAWithCache(svgaUrl, new Function1<SVGAVideoEntity, Unit>() {
//            @Override
//            public Unit invoke(SVGAVideoEntity videoItem) {
//                if (svgaImageView != null) {
//                    svgaImageView.setVisibility(View.VISIBLE);
//                    svgaImageView.setVideoItem(videoItem);
//                    svgaImageView.startAnimation();
//                }
//                return null;
//            }
//        }, () -> {
//            if (svgaImageView != null) {
//                svgaImageView.setVisibility(View.GONE);
//                if (svgaImageView.isAnimating()) {
//                    svgaImageView.stopAnimation();
//                    svgaImageView.clearAnimation();
//                    svgaImageView.clear();
//                }
//            }
//            return null;
//        });
    }
    /**
     * 设置相亲帽子
     */

    /**
     * 设置相亲帽子
     */
    public static void setHeadHat(HnHeadWearContainerView mIvHeadWear, String wear, boolean isLeft) {
        int pos = 0;
        try {
            pos = Integer.parseInt(wear);
        } catch (Exception e) {
        } finally {
            switch (pos) {
                case 1:
                    mIvHeadWear.setVisibility(View.VISIBLE);
                    mIvHeadWear.loadFrescoRes(isLeft ? R.drawable.icon_hat_gril_1 : R.drawable.icon_hat_boy_1);
                    break;
                case 2:
                    mIvHeadWear.setVisibility(View.VISIBLE);
                    mIvHeadWear.loadFrescoRes(isLeft ? R.drawable.icon_hat_gril_2 : R.drawable.icon_hat_boy_2);
                    break;
                case 3:
                    mIvHeadWear.setVisibility(View.VISIBLE);
                    mIvHeadWear.loadFrescoRes(isLeft ? R.drawable.icon_hat_gril_3 : R.drawable.icon_hat_boy_3);
                    break;
                case 0:
                default:
                    mIvHeadWear.setVisibility(View.GONE);
                    mIvHeadWear.loadFrescoRes(0);
                    break;
            }
        }
    }


    //################################# 房间音乐 ####################################################
    public static final String MUSIC_DATA = "music_data";
    public static final String MUSIC_NEW_DATA = "music_data_new";

    /**
     * 播放模式
     */
    public static final String MUSIC_PLAY_MODEL = "music_play_model";
    public static final String MUSIC_PLAY_MODEL_ONE = "music_play_model_one";
    public static final String MUSIC_PLAY_MODEL_RANDOM = "music_play_model_random";
    public static final String MUSIC_PLAY_MODEL_LIST = "music_play_model_list";

    /**
     * 声音大小 和是否静音
     */
    public static final String MUSIC_SOUND_INDEX = "music_sound_index";
    public static final String MUSIC_SOUND_OPEN = "music_sound_open";

    public static final String MUSIC_SOUND = "music_sound";//人声音


    /**
     * 是否房间靓号
     *
     * @param roomID
     * @return
     * room_number_pretty_flg == "Y"  显示靓号图标
     * room_number_pretty_flg == "N"  不显示靓号图标
     */
    public static boolean isGoodRoomNumber(String room_number_pretty_flg , String type) {
        if (room_number_pretty_flg==null || TextUtils.isEmpty(room_number_pretty_flg) || room_number_pretty_flg.equals("N")) return false;
        else return true;
    }


    public static void setRoomTipNameAndBg(SuperTextView mTvType, String tip) {
        if (TtRoomConstans.ROOM_CATE_TEAMBATTLES.equals(tip)) {
            mTvType.setText(R.string.team_battles);
            mTvType.setShaderStartColor(0xff8B7FFF);
            mTvType.setShaderEndColor(0xff493EFF);
        } else if (TtRoomConstans.ROOM_CATE_MUSIC.equals(tip)) {
            mTvType.setText(R.string.music);
            mTvType.setShaderStartColor(0xffFF7FC1);
            mTvType.setShaderEndColor(0xffF43EFF);
        } else if (TtRoomConstans.ROOM_CATE_FRIEND.equals(tip)) {
            mTvType.setText(R.string.making_friends);
            mTvType.setShaderStartColor(0xffFF6E77);
            mTvType.setShaderEndColor(0xffFF4D63);
        } else if (TtRoomConstans.ROOM_CATE_RADIO.equals(tip)) {
            mTvType.setText(R.string.radio);
            mTvType.setShaderStartColor(0xff80D9FF);
            mTvType.setShaderEndColor(0xff3EC6FF);
        } else if (ROOM_CATE_ORDER.equals(tip)) {
            mTvType.setText(R.string.room_order);
            mTvType.setShaderStartColor(0xffFF996E);
            mTvType.setShaderEndColor(0xffFF693F);
        } else {
            mTvType.setText(R.string.normal_chat);
            mTvType.setShaderStartColor(0xff9F7FFF);
            mTvType.setShaderEndColor(0xffB53EFF);
        }
    }

    public static String getRoomTipName(String tip) {
        if (TtRoomConstans.ROOM_CATE_TEAMBATTLES.equals(tip)) {
            return HnUiUtils.getString(R.string.team_battles);
        } else if (TtRoomConstans.ROOM_CATE_MUSIC.equals(tip)) {
            return HnUiUtils.getString(R.string.music);
        } else if (TtRoomConstans.ROOM_CATE_FRIEND.equals(tip)) {
            return HnUiUtils.getString(R.string.making_friends);
        } else if (TtRoomConstans.ROOM_CATE_RADIO.equals(tip)) {
            return HnUiUtils.getString(R.string.radio);
        } else if (ROOM_CATE_ORDER.equals(tip)) {
            return HnUiUtils.getString(R.string.room_order);
        } else {
            return HnUiUtils.getString(R.string.normal_chat);
        }
    }


    /**
     * 游戏状态
     * normal 正常, out 出局, offline 离线
     */
    public static final String MUSIC_UserState_Exit="exit"; //退出



    /**
     * PK排行
     * first_place=冠军 second_place=亚军 third_place=季军 ""=没有头衔
     */
    public static final String PK_Rank_Week_One="first_place";
    public static final String PK_Rank_Week_Second="second_place";
    public static final String PK_Rank_Week_Third="third_place";
}
