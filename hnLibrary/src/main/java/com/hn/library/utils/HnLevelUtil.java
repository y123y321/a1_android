package com.hn.library.utils;

import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import com.hn.library.config.HnConstants;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUserControl;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.view.edit.HnSkinTextView;
import com.reslibrarytwo.R;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 */

public class HnLevelUtil {

    public static List<Integer> LEVELRICHDATA;
    public static List<Integer> LEVELCHARMDATA;
    public static List<Integer> LEVELSKILLDATA;
    public static List<Integer> LEVEL_FANS_GROUP;
    public static List<Integer> LEVEL_FANS_GROUP_CONFIG;

    static {
        LEVELRICHDATA = new ArrayList<>();
        LEVELCHARMDATA = new ArrayList<>();
        LEVELSKILLDATA = new ArrayList<>();
        LEVEL_FANS_GROUP = new ArrayList<>();

        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_1);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_2);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_3);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_4);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_5);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_6);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_7);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_8);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_9);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_10);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_11);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_12);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_13);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_14);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_15);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_16);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_17);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_18);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_19);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_20);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_21);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_22);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_23);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_24);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_25);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_26);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_27);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_28);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_29);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_30);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_31);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_32);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_33);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_34);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_35);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_36);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_37);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_38);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_39);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_40);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_41);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_42);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_43);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_44);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_45);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_46);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_47);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_48);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_49);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_50);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_51);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_52);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_53);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_54);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_55);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_56);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_57);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_58);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_59);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_60);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_61);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_62);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_63);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_64);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_65);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_66);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_67);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_68);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_69);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_70);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_71);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_72);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_73);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_74);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_75);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_76);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_77);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_78);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_79);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_80);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_81);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_82);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_83);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_84);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_85);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_86);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_87);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_88);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_89);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_90);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_91);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_92);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_93);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_94);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_95);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_96);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_97);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_98);
        LEVELCHARMDATA.add(R.drawable.molive_icon_charm_lv_99);


        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_1);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_2);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_3);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_4);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_5);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_6);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_7);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_8);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_9);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_10);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_11);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_12);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_13);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_14);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_15);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_16);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_17);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_18);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_19);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_20);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_21);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_22);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_23);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_24);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_25);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_26);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_27);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_28);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_29);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_30);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_31);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_32);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_33);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_34);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_35);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_36);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_37);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_38);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_39);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_40);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_41);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_42);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_43);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_44);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_45);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_46);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_47);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_48);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_49);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_50);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_51);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_52);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_53);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_54);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_55);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_56);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_57);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_58);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_59);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_60);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_61);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_62);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_63);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_64);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_65);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_66);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_67);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_68);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_69);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_70);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_71);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_72);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_73);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_74);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_75);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_76);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_77);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_78);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_79);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_80);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_81);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_82);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_83);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_84);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_85);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_86);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_87);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_88);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_89);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_90);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_91);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_92);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_93);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_94);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_95);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_95);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_96);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_97);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_98);
        LEVELRICHDATA.add(R.drawable.molive_icon_wealth_lv_99);


        LEVELSKILLDATA.add(R.drawable.icon_skill_lv_1);
        LEVELSKILLDATA.add(R.drawable.icon_skill_lv_2);
        LEVELSKILLDATA.add(R.drawable.icon_skill_lv_3);
        LEVELSKILLDATA.add(R.drawable.icon_skill_lv_4);
        LEVELSKILLDATA.add(R.drawable.icon_skill_lv_5);

        LEVEL_FANS_GROUP.add(R.drawable.icon_fans_level_bg_1);
        LEVEL_FANS_GROUP.add(R.drawable.icon_fans_level_bg_2);
        LEVEL_FANS_GROUP.add(R.drawable.icon_fans_level_bg_3);
        LEVEL_FANS_GROUP.add(R.drawable.icon_fans_level_bg_4);
        LEVEL_FANS_GROUP.add(R.drawable.icon_fans_level_bg_5);
        LEVEL_FANS_GROUP.add(R.drawable.icon_fans_level_bg_6);


    }



    public static int getSkillLevelIcon(String gender,String lv){
        if (TextUtils.isEmpty(lv) || "null".equals(lv)) {
            lv = "1";
        }
        int level = 1;
        try {
            level = Integer.parseInt(lv);
        } catch (Exception e) {
            level = 1;
        }
        if (level <= LEVELSKILLDATA.size()) {
            if (level == LEVELSKILLDATA.size()){
                if (HnConstants.BOY.equals(gender)){
                    return R.drawable.icon_skill_lv_5_man;
                }else {
                    return R.drawable.icon_skill_lv_5_woman;
                }
            }else {
                return LEVELSKILLDATA.get(level - 1);
            }
        } else {
            return R.drawable.icon_skill_lv_1;
        }
    }

    public static void setSkillLevel(ImageView mIvLv,String gender, String lv) {
        if (mIvLv == null) return;
        if (TextUtils.isEmpty(lv) || "null".equals(lv)) {
            lv = "1";
        }
        int level = 1;
        try {
            level = Integer.parseInt(lv);
        } catch (Exception e) {
            level = 1;
        }
        if (level <= LEVELSKILLDATA.size()) {
            if (level == LEVELSKILLDATA.size()){
                if (HnConstants.BOY.equals(gender)){
                    mIvLv.setImageResource(R.drawable.icon_skill_lv_5_man);
                }else {
                    mIvLv.setImageResource(R.drawable.icon_skill_lv_5_woman);
                }
            }else {
                mIvLv.setImageResource(LEVELSKILLDATA.get(level - 1));
            }
        } else {
            mIvLv.setImageResource(R.drawable.icon_skill_lv_1);
        }
    }

    /**
     * 财富等级
     *
     * @param mIvLv
     * @param lv
     */
    public static void setRichLevel(ImageView mIvLv, String lv) {
        if (mIvLv == null) return;
        if (TextUtils.isEmpty(lv) || "null".equals(lv)) {
            lv = "1";
        }
        int level = 1;
        try {
            level = Integer.parseInt(lv);
            if(level==0)level=1;
        } catch (Exception e) {
            level = 1;
        }
        if (level < LEVELRICHDATA.size()) {
            mIvLv.setImageResource(LEVELRICHDATA.get(level - 1));
        } else {
            mIvLv.setImageResource(R.drawable.molive_icon_charm_lv_1);
        }
    }

    public static int setRichLevel(String lv) {
        if (TextUtils.isEmpty(lv) || "null".equals(lv)) {
            lv = "1";
        }
        int level = 1;
        try {
            level = Integer.parseInt(lv);
            if(level==0)level=1;
        } catch (Exception e) {
            level = 1;
        }
        if (level < LEVELRICHDATA.size()) {
            return LEVELRICHDATA.get(level - 1);
        } else {
            return R.drawable.molive_icon_charm_lv_1;
        }
    }

    /**
     * 魅力等级
     *
     * @param mIvLv
     * @param lv
     */
    public static void setCharmLevel(ImageView mIvLv, String lv) {
        if (mIvLv == null) return;
        if (TextUtils.isEmpty(lv) || "null".equals(lv)) {
            lv = "1";
        }
        int level = 1;
        try {
            level = Integer.parseInt(lv);
        } catch (Exception e) {
            level = 1;
        }
        if (level < LEVELCHARMDATA.size()) {
            mIvLv.setImageResource(LEVELCHARMDATA.get(level - 1));
        } else {
            mIvLv.setImageResource(R.drawable.molive_icon_wealth_lv_1);
        }
    }

    public static void setUserLevel(ImageView mIvCharmLv, String mCharmLv,
                                    ImageView mIvRichLv, String mRichLv) {
        setUserLevel(mIvCharmLv, mCharmLv, mIvRichLv, mRichLv, null, "-1");
    }

    public static void setUserLevel(ImageView mIvCharmLv, String mCharmLv,
                                    ImageView mIvRichLv, String mRichLv,
                                    FrescoImageView mIvMedalLv, String mMedalLv) {
        if (TextUtils.isEmpty(mCharmLv)) {
            mIvCharmLv.setVisibility(View.GONE);
        } else {
            mIvCharmLv.setVisibility(View.VISIBLE);
            setCharmLevel(mIvCharmLv, mCharmLv);
        }
        if (TextUtils.isEmpty(mRichLv)) {
            mIvRichLv.setVisibility(View.GONE);
        } else {
            mIvRichLv.setVisibility(View.VISIBLE);
            setRichLevel(mIvRichLv, mRichLv);
        }

        if (mIvMedalLv != null) {
            if (!TextUtils.isEmpty(mMedalLv)) {
                mIvMedalLv.setVisibility(View.VISIBLE);
                FrescoExtKt.setControllerOriginal(mIvMedalLv, mMedalLv);
            } else if (mIvMedalLv != null) {
                mIvMedalLv.setVisibility(View.GONE);
            }
        }
    }

    public static void setUserLevelWithFansGroup(ImageView mIvCharmLv, String mCharmLv,
                                    ImageView mIvRichLv, String mRichLv,
                                    FrescoImageView mIvMedalLv, String mMedalLv,
                                    FrescoImageView mIvHeadTitle, String mHeadTitleLv,
                                    RelativeLayout rlFans, TextView tvFansName,TextView tvFansLevel,
                                    String fansName,int level) {
        if (TextUtils.isEmpty(mCharmLv)) {
            mIvCharmLv.setVisibility(View.GONE);
        } else {
            mIvCharmLv.setVisibility(View.VISIBLE);
            setCharmLevel(mIvCharmLv, mCharmLv);
        }
        if (TextUtils.isEmpty(mRichLv)) {
            mIvRichLv.setVisibility(View.GONE);
        } else {
            mIvRichLv.setVisibility(View.VISIBLE);
            setRichLevel(mIvRichLv, mRichLv);
        }

        if (mIvMedalLv != null && rlFans != null && tvFansName != null && tvFansLevel != null) {
            if (!TextUtils.isEmpty(fansName)){
                //有粉丝牌子
                rlFans.setVisibility(View.VISIBLE);
                setFansGroupBg(rlFans,tvFansLevel,level);
                tvFansName.setText(fansName);
                tvFansLevel.setText("" + level);
                mIvMedalLv.setVisibility(View.GONE);
            }else if (!TextUtils.isEmpty(mMedalLv)) {
                mIvMedalLv.setVisibility(View.VISIBLE);
                rlFans.setVisibility(View.GONE);
                FrescoExtKt.setControllerOriginal(mIvMedalLv, mMedalLv);
            } else if (mIvMedalLv != null) {
                mIvMedalLv.setVisibility(View.GONE);
                rlFans.setVisibility(View.GONE);
            }
        }

//        if (mIvMedalLv != null) {
//            if (!TextUtils.isEmpty(mMedalLv)) {
//                mIvMedalLv.setVisibility(View.VISIBLE);
//                FrescoExtKt.setControllerDefUrlNoPlace(mIvMedalLv, mMedalLv);
//            } else if (mIvMedalLv != null) {
//                mIvMedalLv.setVisibility(View.GONE);
//            }
//        }

        if (mIvHeadTitle != null) {
            if (!TextUtils.isEmpty(mHeadTitleLv)) {
                mIvHeadTitle.setVisibility(View.VISIBLE);
                FrescoExtKt.setControllerHeadWear(mIvHeadTitle, mHeadTitleLv);
            } else if (mIvHeadTitle != null) {
                mIvHeadTitle.setVisibility(View.GONE);
            }
        }
    }


    public static void setUserLevel(ImageView mIvCharmLv, String mCharmLv,
                                    ImageView mIvRichLv, String mRichLv,
                                    FrescoImageView mIvMedalLv, String mMedalLv,
                                    FrescoImageView mIvHeadTitle, String mHeadTitleLv) {
        if (TextUtils.isEmpty(mCharmLv)) {
            mIvCharmLv.setVisibility(View.GONE);
        } else {
            mIvCharmLv.setVisibility(View.VISIBLE);
            setCharmLevel(mIvCharmLv, mCharmLv);
        }
        if (TextUtils.isEmpty(mRichLv)) {
            mIvRichLv.setVisibility(View.GONE);
        } else {
            mIvRichLv.setVisibility(View.VISIBLE);
            setRichLevel(mIvRichLv, mRichLv);
        }

        if (mIvMedalLv != null) {
            if (!TextUtils.isEmpty(mMedalLv)) {
                mIvMedalLv.setVisibility(View.VISIBLE);
                FrescoExtKt.setControllerOriginal(mIvMedalLv, mMedalLv);
            } else if (mIvMedalLv != null) {
                mIvMedalLv.setVisibility(View.GONE);
            }
        }

        if (mIvHeadTitle != null) {
            if (!TextUtils.isEmpty(mHeadTitleLv)) {
                mIvHeadTitle.setVisibility(View.VISIBLE);
                FrescoExtKt.setControllerOriginal(mIvHeadTitle, mHeadTitleLv);
            } else if (mIvHeadTitle != null) {
                mIvHeadTitle.setVisibility(View.GONE);
            }
        }
    }
    public static void setUserLevelAndNumber(ImageView mIvCharmLv, String mCharmLv,
                                    ImageView mIvRichLv, String mRichLv,
                                    FrescoImageView mIvMedalLv, String mMedalLv,
                                    ImageView mIvGoodNumber,String number) {
        if (TextUtils.isEmpty(mCharmLv)) {
            mIvCharmLv.setVisibility(View.GONE);
        } else {
            mIvCharmLv.setVisibility(View.VISIBLE);
            setCharmLevel(mIvCharmLv, mCharmLv);
        }
        if (TextUtils.isEmpty(mRichLv)) {
            mIvRichLv.setVisibility(View.GONE);
        } else {
            mIvRichLv.setVisibility(View.VISIBLE);
            setRichLevel(mIvRichLv, mRichLv);
        }

        if (mIvMedalLv != null) {
            if (!TextUtils.isEmpty(mMedalLv)) {
                mIvMedalLv.setVisibility(View.VISIBLE);
                FrescoExtKt.setControllerOriginal(mIvMedalLv, mMedalLv);
            } else if (mIvMedalLv != null) {
                mIvMedalLv.setVisibility(View.GONE);
            }
        }
        if(mIvGoodNumber!=null){
            if(HnUserControl.getInstance().isGoodUserNumber(number,"")){
                mIvGoodNumber.setVisibility(View.VISIBLE);
            }else {
                mIvGoodNumber.setVisibility(View.GONE);
            }
        }
    }

    private static void addFansGroupLevelConfig(){
        if (LEVEL_FANS_GROUP_CONFIG == null){
            LEVEL_FANS_GROUP_CONFIG = new ArrayList<>();
        }
        try {
            if (!TextUtils.isEmpty(HnAppConfigUtil.getFansGroupLevelConfig())){
                List<String> list = Arrays.asList(HnAppConfigUtil.getFansGroupLevelConfig().split(","));
                for (int i = 0;i < list.size();i++){
                    LEVEL_FANS_GROUP_CONFIG.add(Integer.parseInt(list.get(i)));
                }
            }
        }catch (Exception e){

        }
    }

    public static void setFansGroupBg(RelativeLayout relativeLayout,TextView tvFansLevel,int level){
        if (tvFansLevel == null) return;
        try {
            if (LEVEL_FANS_GROUP == null || LEVEL_FANS_GROUP.size() == 0){
                relativeLayout.setBackgroundResource(R.drawable.icon_fans_level_bg_1);
                return;
            }
            if (LEVEL_FANS_GROUP_CONFIG == null || LEVEL_FANS_GROUP_CONFIG.size() <= 0){
                addFansGroupLevelConfig();
            }
            if (tvFansLevel.getLayoutParams() != null){
                if (tvFansLevel.getLayoutParams() instanceof RelativeLayout.LayoutParams){
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) tvFansLevel.getLayoutParams();
                    if (level >= 10){
                        layoutParams.rightMargin = HnUtils.dip2px(HnUiUtils.getContext(),4.0f);
                    }else {
                        layoutParams.rightMargin = HnUtils.dip2px(HnUiUtils.getContext(),8.0f);
                    }
                    tvFansLevel.setLayoutParams(layoutParams);
                }
            }
            tvFansLevel.setText(level + "");
            tvFansLevel.setTypeface(Typeface.createFromAsset(HnUiUtils.getContext().getAssets(), "fonts/DIN_Alternate_Bold.ttf"));
            if (level < LEVEL_FANS_GROUP_CONFIG.get(0)){
                relativeLayout.setBackgroundResource(LEVEL_FANS_GROUP.get(0));
                tvFansLevel.setTextColor(ContextCompat.getColor(HnUiUtils.getContext(),R.color.color_fans_group_brand_text_1));
            }else if (level < LEVEL_FANS_GROUP_CONFIG.get(1)){
                relativeLayout.setBackgroundResource(LEVEL_FANS_GROUP.get(1));
                tvFansLevel.setTextColor(ContextCompat.getColor(HnUiUtils.getContext(),R.color.color_fans_group_brand_text_2));
            }else if (level < LEVEL_FANS_GROUP_CONFIG.get(2)){
                relativeLayout.setBackgroundResource(LEVEL_FANS_GROUP.get(2));
                tvFansLevel.setTextColor(ContextCompat.getColor(HnUiUtils.getContext(),R.color.color_fans_group_brand_text_3));
            }else if (level < LEVEL_FANS_GROUP_CONFIG.get(3)){
                relativeLayout.setBackgroundResource(LEVEL_FANS_GROUP.get(3));
                tvFansLevel.setTextColor(ContextCompat.getColor(HnUiUtils.getContext(),R.color.color_fans_group_brand_text_4));
            }else if (level < LEVEL_FANS_GROUP_CONFIG.get(4)){
                relativeLayout.setBackgroundResource(LEVEL_FANS_GROUP.get(4));
                tvFansLevel.setTextColor(ContextCompat.getColor(HnUiUtils.getContext(),R.color.color_fans_group_brand_text_5));
            }else {
                relativeLayout.setBackgroundResource(LEVEL_FANS_GROUP.get(5));
                tvFansLevel.setTextColor(ContextCompat.getColor(HnUiUtils.getContext(),R.color.color_fans_group_brand_text_6));
            }
        }catch (Exception e){
            relativeLayout.setBackgroundResource(LEVEL_FANS_GROUP.get(0));
            tvFansLevel.setTextColor(ContextCompat.getColor(HnUiUtils.getContext(),R.color.color_fans_group_brand_text_1));
        }
    }

    public static void setNewUserIcon(ImageView imageView,String user_agent_category){
        if (imageView == null) return;
        if (!HnUserControl.getInstance().isUserHaveOrganization()){//不是工会
            imageView.setImageResource(R.drawable.icon_new_user_type);
            return;
        }
        if (TextUtils.isEmpty(user_agent_category)) {
            imageView.setImageDrawable(null);
            return;
        }
        try {
            if ("1".equals(user_agent_category)){
                imageView.setImageResource(R.drawable.icon_new_user_pink);
            }else if ("2".equals(user_agent_category)){
                imageView.setImageResource(R.drawable.icon_new_user_blue);
            }else if ("3".equals(user_agent_category)){
                imageView.setImageResource(R.drawable.icon_new_user_violet);
            }else {
                imageView.setImageDrawable(null);
            }
        }catch (Exception e){
            imageView.setImageDrawable(null);
        }
    }

    public static void setRightNewUserIcon(HnSkinTextView textView, String user_agent_category){
        if (textView == null) return;
        if (!HnUserControl.getInstance().isUserHaveOrganization()){//不是工会
            textView.setRightDrawable(R.drawable.icon_new_user_type);
            return;
        }
        if (TextUtils.isEmpty(user_agent_category)) {
            textView.setRightDrawable(0);
            return;
        }
        try {
            if ("1".equals(user_agent_category)){
                textView.setRightDrawable(R.drawable.icon_new_user_pink);
            }else if ("2".equals(user_agent_category)){
                textView.setRightDrawable(R.drawable.icon_new_user_blue);
            }else if ("3".equals(user_agent_category)){
                textView.setRightDrawable(R.drawable.icon_new_user_violet);
            }else {
                textView.setRightDrawable(0);
            }
        }catch (Exception e){
            textView.setRightDrawable(0);
        }
    }



    public static void setNewUserIcon(HnSkinTextView textView, String user_agent_category){
        if (textView == null) return;
        if (!HnUserControl.getInstance().isUserHaveOrganization()){//不是工会
            textView.setLeftDrawable(R.drawable.icon_new_user_type);
            return;
        }
        if (TextUtils.isEmpty(user_agent_category)) {
            textView.setLeftDrawable(0);
            return;
        }
        try {
            if ("1".equals(user_agent_category)){
                textView.setLeftDrawable(R.drawable.icon_new_user_pink);
            }else if ("2".equals(user_agent_category)){
                textView.setLeftDrawable(R.drawable.icon_new_user_blue);
            }else if ("3".equals(user_agent_category)){
                textView.setLeftDrawable(R.drawable.icon_new_user_violet);
            }else {
                textView.setLeftDrawable(0);
            }
        }catch (Exception e){
            textView.setLeftDrawable(0);
        }
    }

    public static void setNewUserIcon(HnSkinTextView textView, String user_agent_category,String gender){
        if (textView == null) return;
        if (TextUtils.isEmpty(user_agent_category)) {
            if (HnConstants.BOY.equals(gender)) {//男
                textView.setLeftAndRightDrawable(0,R.drawable.icon_boy_single);
            } else {
                textView.setLeftAndRightDrawable(0,R.drawable.icon_gril_single);
            }
            return;
        }
        if (!HnUserControl.getInstance().isUserHaveOrganization()){//不是工会
            if (HnConstants.BOY.equals(gender)) {//男
                textView.setLeftAndRightDrawable(R.drawable.icon_new_user_type,R.drawable.icon_boy_single);
            } else {
                textView.setLeftAndRightDrawable(R.drawable.icon_new_user_type,R.drawable.icon_gril_single);
            }
            return;
        }
        try {
            if ("1".equals(user_agent_category)){
                if (HnConstants.BOY.equals(gender)) {//男
                    textView.setLeftAndRightDrawable(R.drawable.icon_new_user_pink,R.drawable.icon_boy_single);
                } else {
                    textView.setLeftAndRightDrawable(R.drawable.icon_new_user_pink,R.drawable.icon_gril_single);
                }
            }else if ("2".equals(user_agent_category)){
                if (HnConstants.BOY.equals(gender)) {//男
                    textView.setLeftAndRightDrawable(R.drawable.icon_new_user_blue,R.drawable.icon_boy_single);
                } else {
                    textView.setLeftAndRightDrawable(R.drawable.icon_new_user_blue,R.drawable.icon_gril_single);
                }
            }else if ("3".equals(user_agent_category)){
                if (HnConstants.BOY.equals(gender)) {//男
                    textView.setLeftAndRightDrawable(R.drawable.icon_new_user_violet,R.drawable.icon_boy_single);
                } else {
                    textView.setLeftAndRightDrawable(R.drawable.icon_new_user_violet,R.drawable.icon_gril_single);
                }
            }else {
                if (HnConstants.BOY.equals(gender)) {//男
                    textView.setLeftAndRightDrawable(0,R.drawable.icon_boy_single);
                } else {
                    textView.setLeftAndRightDrawable(0,R.drawable.icon_gril_single);
                }
            }
        }catch (Exception e){
            if (HnConstants.BOY.equals(gender)) {//男
                textView.setLeftAndRightDrawable(0,R.drawable.icon_boy_single);
            } else {
                textView.setLeftAndRightDrawable(0,R.drawable.icon_gril_single);
            }
        }
    }
}
