package com.yuyin.live.ui.mall.activity;

import android.app.Activity;
import android.os.Bundle;
import androidx.core.content.ContextCompat;
import android.view.View;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.fresco.FrescoImageView;
import com.reslibrarytwo.model.HnMyDressUpModel;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnMallBiz;

import butterknife.BindView;
import butterknife.OnClick;

/**
 */

public class HnMyDressUpActivity extends BaseActivity implements BaseRequestStateListener {

    @BindView(R.id.mIvFrame)
    FrescoImageView mIvFrame;
    @BindView(R.id.mTvFrameName)
    TextView mTvFrameName;
    @BindView(R.id.mTvFrameTime)
    TextView mTvFrameTime;
    @BindView(R.id.mIvMount)
    FrescoImageView mIvMount;
    @BindView(R.id.mTvMountName)
    TextView mTvMountName;
    @BindView(R.id.mTvMountTime)
    TextView mTvMountTime;
    @BindView(R.id.mIvBubble)
    FrescoImageView mIvBubble;
    @BindView(R.id.mTvBubbleName)
    TextView mTvBubbleName;
    @BindView(R.id.mTvBubbleTime)
    TextView mTvBubbleTime;
    @BindView(R.id.mLoadingLayout)
    HnLoadingLayout mLoadingLayout;
    @BindView(R.id.mTvUse1)
    TextView mTvUse1;
    @BindView(R.id.mTvUse2)
    TextView mTvUse2;
    @BindView(R.id.mTvUse6)
    TextView mTvUse6;
    @BindView(R.id.mTvUse7)
    TextView mTvUse7;


    @BindView(R.id.mIvEnter)
    FrescoImageView mIvEnter;
    @BindView(R.id.mTvEnterName)
    TextView mTvEnterName;
    @BindView(R.id.mTvEnterTime)
    TextView mTvEnterTime;

    @BindView(R.id.mIvSpeak)
    FrescoImageView mIvSpeak;
    @BindView(R.id.mTvSpeakName)
    TextView mTvSpeakName;
    @BindView(R.id.mTvSpeakTime)
    TextView mTvSpeakTime;


    @BindView(R.id.mIvHeadTitle)
    FrescoImageView mIvHeadTitle;
    @BindView(R.id.mTvHeadTitleName)
    TextView mTvHeadTitleName;
    @BindView(R.id.mTvHeadTitleTime)
    TextView mTvHeadTitleTime;


    @BindView(R.id.mIvHomeEff)
    FrescoImageView mIvHomeEff;
    @BindView(R.id.mTvHomeEffName)
    TextView mTvHomeEffName;
    @BindView(R.id.mTvHomeEffTime)
    TextView mTvHomeEffTime;


    private HnMallBiz mMallBiz;
    private boolean mInRoom = false;
    private HnMyDressUpModel.DBean mBean;

    public static void luncher(Activity activity, boolean room) {
        HnMyDressUpNewActivity.Companion.actionStart(activity,room);
//        activity.startActivity(new Intent(activity, HnMyDressUpActivity.class).putExtra("room", room));
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_my_dress_up;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        mInRoom = getIntent().getBooleanExtra("room", false);
        setTitle(R.string.my_dress_up);
        setShowBack(true);
        setShowSubTitle(true);

        mSubtitle.setText(mInRoom ? R.string.personality_mall : R.string.reset_default);
        mSubtitle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (mInRoom) {
                    openActivity(HnPersonalityMallActivity.class);
                } else {
                    mMallBiz.myDressUpClear();
                }

            }
        });
        mMallBiz = new HnMallBiz(this);
        mMallBiz.setListener(this);
        mLoadingLayout.setEmptyText(HnUiUtils.getString(R.string.no_data));
        setLoadViewState(HnLoadingLayout.Loading, mLoadingLayout);
    }

    @Override
    public void getInitData() {

    }

    @Override
    protected void onResume() {
        super.onResume();
        if (mMallBiz != null) mMallBiz.getMyMall();
    }

    @OnClick({R.id.mRlFrame, R.id.mRlMount, R.id.mRlBubble, R.id.mRlEnter, R.id.mRlSpeak,R.id.mRlHomeEff, R.id.mRlHeadTitle})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mRlHomeEff:
                HnEditUserHomeEffActivity.luncher(this);
                break;
            case R.id.mRlHeadTitle:
                HnEditHeadTitleActivity.luncher(this, mInRoom);
                break;
            case R.id.mRlSpeak:
                HnEditSpeakActivity.luncher(this, mInRoom);
                break;
            case R.id.mRlEnter:
                HnEditEnterEffectActivity.luncher(this, mInRoom);
                break;
            case R.id.mRlFrame:
                HnEditHeadAndFrameActivity.luncher(this, mInRoom);
                break;
            case R.id.mRlMount:
                HnEditMountActivity.luncher(this, mInRoom);
                break;
            case R.id.mRlBubble:
                HnEditBubbleActivity.luncher(this, mInRoom);
                break;
        }
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing() || mMallBiz == null) return;
        if (mMallBiz.MallMyDressUp.equals(type)) {
            setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
            HnMyDressUpModel myDressUpModel = (HnMyDressUpModel) obj;
            if (myDressUpModel.getD() == null) {
                setLoadViewState(HnLoadingLayout.Empty, mLoadingLayout);
                return;
            }
            mBean = myDressUpModel.getD();
            setMessage();
        } else if (mMallBiz.MallEditUserClear.equals(type)) {
            if (mBean != null) mBean.getUser_avatar_frame().setOrnament_id("0");
            if (mBean != null) mBean.getUser_bubble().setOrnament_id("0");
            if (mBean != null) mBean.getUser_mount().setOrnament_id("0");
            if (mBean != null) mBean.getUser_entrance_effects().setOrnament_id("0");
            if (mBean != null) mBean.getUser_sound_wave().setOrnament_id("0");
            if (mBean != null) mBean.getUser_title_id().setOrnament_id("0");
            if (mBean != null) mBean.getUser_profile_effects().setOrnament_id("0");
            setMessage();
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing() || mMallBiz == null) return;
        HnToastUtils.showToastShort(msg);

        setLoadViewState(HnLoadingLayout.Empty, mLoadingLayout);
    }

    private void setMessage() {

        if (isFinishing() || mBean == null) {
            FrescoExtKt.setControllerDefRes(mIvFrame, R.drawable.icon_no_set_frame);
            mTvFrameName.setText("无");
            mTvFrameTime.setVisibility(View.INVISIBLE);
            mTvUse1.setVisibility(View.INVISIBLE);

            FrescoExtKt.setControllerDefRes(mIvMount, R.drawable.icon_no_set_frame);
            mTvMountName.setText("无");
            mTvMountTime.setVisibility(View.INVISIBLE);
            mTvUse2.setVisibility(View.INVISIBLE);

            FrescoExtKt.setControllerDefRes(mIvBubble, R.drawable.icon_no_set_bubble);
            mTvBubbleName.setText("无");
            mTvBubbleTime.setVisibility(View.INVISIBLE);

            FrescoExtKt.setControllerDefRes(mIvEnter, R.drawable.icon_no_set_enter);
            mTvEnterName.setText("无");
            mTvEnterTime.setVisibility(View.INVISIBLE);


            FrescoExtKt.setControllerDefRes(mIvSpeak, R.drawable.icon_no_set_speak);
            mTvSpeakName.setText("无");
            mTvSpeakTime.setVisibility(View.INVISIBLE);

            FrescoExtKt.setControllerDefRes(mIvHeadTitle, R.drawable.icon_no_set_frame);
            mTvHeadTitleName.setText("无");
            mTvHeadTitleTime.setVisibility(View.INVISIBLE);


            FrescoExtKt.setControllerDefRes(mIvHomeEff, R.drawable.icon_no_set_frame);
            mTvHomeEffName.setText("无");
            mTvHomeEffTime.setVisibility(View.INVISIBLE);
            return;
        }
        if (mBean.getUser_avatar_frame() == null || "0".equals(mBean.getUser_avatar_frame().getOrnament_id())) {
            FrescoExtKt.setControllerDefRes(mIvFrame, R.drawable.icon_no_set_frame);
            mTvFrameName.setText("无");
            mTvFrameTime.setVisibility(View.INVISIBLE);
            mTvUse1.setVisibility(View.INVISIBLE);
        } else {
            FrescoExtKt.setControllerDefUrl(mIvFrame, mBean.getUser_avatar_frame().getOrnament_static_img());
            mTvFrameName.setText(mBean.getUser_avatar_frame().getOrnament_name());
            mTvFrameTime.setVisibility(View.VISIBLE);
            mTvUse1.setVisibility(View.VISIBLE);

            if ("-1".equals(mBean.getUser_avatar_frame().getOrnament_expire_time())) {
                mTvFrameTime.setText("永久有效");
                mTvFrameTime.setTextColor(ContextCompat.getColor(this, R.color.comm_text_color_black_hs));
            } else {
                mTvFrameTime.setText(mBean.getUser_avatar_frame().getShow_time() + "后到期");
                mTvFrameTime.setTextColor(ContextCompat.getColor(this, R.color.comm_text_color_red_h));
            }

        }


        if (mBean.getUser_mount() == null || "0".equals(mBean.getUser_mount().getOrnament_id())) {
            FrescoExtKt.setControllerDefRes(mIvMount, R.drawable.icon_no_set_frame);
            mTvMountName.setText("无");
            mTvMountTime.setVisibility(View.INVISIBLE);
            mTvUse2.setVisibility(View.INVISIBLE);
        } else {
            FrescoExtKt.setControllerDefUrl(mIvMount, mBean.getUser_mount().getOrnament_static_img());
            mTvMountName.setText(mBean.getUser_mount().getOrnament_name());
            mTvMountTime.setVisibility(View.VISIBLE);
            mTvUse2.setVisibility(View.VISIBLE);

            if ("-1".equals(mBean.getUser_mount().getOrnament_expire_time())) {
                mTvMountTime.setText("永久有效");
                mTvMountTime.setTextColor(ContextCompat.getColor(this, R.color.comm_text_color_black_hs));
            } else {
                mTvMountTime.setText(mBean.getUser_mount().getShow_time() + "后到期");
                mTvMountTime.setTextColor(ContextCompat.getColor(this, R.color.comm_text_color_red_h));
            }

        }

        if (mBean.getUser_bubble() == null || "0".equals(mBean.getUser_bubble().getOrnament_id())) {
            FrescoExtKt.setControllerDefRes(mIvBubble, R.drawable.icon_no_set_bubble);
            mTvBubbleName.setText("默认气泡");
            mTvBubbleTime.setVisibility(View.VISIBLE);
            mTvBubbleTime.setText("永久有效");
            mTvBubbleTime.setTextColor(ContextCompat.getColor(this, R.color.comm_text_color_black_hs));
        } else {
            FrescoExtKt.setControllerDefUrl(mIvBubble, mBean.getUser_bubble().getOrnament_static_img());
            mTvBubbleName.setText(mBean.getUser_bubble().getOrnament_name());
            mTvBubbleTime.setVisibility(View.VISIBLE);

            if ("-1".equals(mBean.getUser_bubble().getOrnament_expire_time())) {
                mTvBubbleTime.setText("永久有效");
                mTvBubbleTime.setTextColor(ContextCompat.getColor(this, R.color.comm_text_color_black_hs));
            } else {
                mTvBubbleTime.setText(mBean.getUser_bubble().getShow_time() + "后到期");
                mTvBubbleTime.setTextColor(ContextCompat.getColor(this, R.color.comm_text_color_red_h));
            }
        }

        if (mBean.getUser_entrance_effects() == null || "0".equals(mBean.getUser_entrance_effects().getOrnament_id())) {
            FrescoExtKt.setControllerDefRes(mIvEnter, R.drawable.icon_no_set_enter);
            mTvEnterName.setText("默认入场特效");
            mTvEnterTime.setVisibility(View.VISIBLE);
            mTvEnterTime.setText("永久有效");
            mTvEnterTime.setTextColor(ContextCompat.getColor(this, R.color.comm_text_color_black_hs));
        } else {
            FrescoExtKt.setControllerDefUrl(mIvEnter, mBean.getUser_entrance_effects().getOrnament_static_img());
            mTvEnterName.setText(mBean.getUser_entrance_effects().getOrnament_name());
            mTvEnterName.setVisibility(View.VISIBLE);
            if ("-1".equals(mBean.getUser_entrance_effects().getOrnament_expire_time())) {
                mTvEnterTime.setText("永久有效");
                mTvEnterTime.setTextColor(ContextCompat.getColor(this, R.color.comm_text_color_black_hs));
            } else {
                mTvEnterTime.setText(mBean.getUser_entrance_effects().getShow_time() + "后到期");
                mTvEnterTime.setTextColor(ContextCompat.getColor(this, R.color.comm_text_color_red_h));
            }
        }

        if (mBean.getUser_sound_wave() == null || "0".equals(mBean.getUser_sound_wave().getOrnament_id())) {
            FrescoExtKt.setControllerDefRes(mIvSpeak, R.drawable.icon_no_set_speak);
            mTvSpeakName.setText("默认光波");
            mTvSpeakTime.setVisibility(View.VISIBLE);
            mTvSpeakTime.setText("永久有效");
            mTvSpeakTime.setTextColor(ContextCompat.getColor(this, R.color.comm_text_color_black_hs));
        } else {
            FrescoExtKt.setControllerDefUrl(mIvSpeak, mBean.getUser_sound_wave().getOrnament_static_img());
            mTvSpeakName.setText(mBean.getUser_sound_wave().getOrnament_name());
            mTvSpeakName.setVisibility(View.VISIBLE);
            if ("-1".equals(mBean.getUser_sound_wave().getOrnament_expire_time())) {
                mTvSpeakTime.setText("永久有效");
                mTvSpeakTime.setTextColor(ContextCompat.getColor(this, R.color.comm_text_color_black_hs));
            } else {
                mTvSpeakTime.setText(mBean.getUser_sound_wave().getShow_time() + "后到期");
                mTvSpeakTime.setTextColor(ContextCompat.getColor(this, R.color.comm_text_color_red_h));
            }
        }


        if (mBean.getUser_title_id() == null || "0".equals(mBean.getUser_title_id().getOrnament_id())) {
            FrescoExtKt.setControllerDefRes(mIvHeadTitle, R.drawable.icon_no_set_frame);
            mTvHeadTitleName.setText("无");
            mTvHeadTitleTime.setVisibility(View.INVISIBLE);
            mTvUse6.setVisibility(View.INVISIBLE);
        } else {
            mTvUse6.setVisibility(View.VISIBLE);
            FrescoExtKt.setControllerDefUrl(mIvHeadTitle, mBean.getUser_title_id().getOrnament_static_img());
            mTvHeadTitleName.setText(mBean.getUser_title_id().getOrnament_name());
            mTvHeadTitleName.setVisibility(View.VISIBLE);
            if ("-1".equals(mBean.getUser_title_id().getOrnament_expire_time())) {
                mTvHeadTitleTime.setText("永久有效");
                mTvHeadTitleTime.setTextColor(ContextCompat.getColor(this, R.color.comm_text_color_black_hs));
            } else {
                mTvHeadTitleTime.setText(mBean.getUser_title_id().getShow_time() + "后到期");
                mTvHeadTitleTime.setTextColor(ContextCompat.getColor(this, R.color.comm_text_color_red_h));
            }
        }

        if (mBean.getUser_profile_effects() == null || "0".equals(mBean.getUser_profile_effects().getOrnament_id())) {
            FrescoExtKt.setControllerDefRes(mIvHomeEff, R.drawable.icon_no_set_frame);
            mTvHomeEffName.setText("无");
            mTvHomeEffTime.setVisibility(View.INVISIBLE);
            mTvUse7.setVisibility(View.INVISIBLE);
        } else {
            mTvUse7.setVisibility(View.VISIBLE);
            FrescoExtKt.setControllerDefUrl(mIvHomeEff, mBean.getUser_profile_effects().getOrnament_static_img());
            mTvHomeEffName.setText(mBean.getUser_profile_effects().getOrnament_name());
            mTvHomeEffName.setVisibility(View.VISIBLE);
            if ("-1".equals(mBean.getUser_profile_effects().getOrnament_expire_time())) {
                mTvHomeEffTime.setText("永久有效");
                mTvHomeEffTime.setTextColor(ContextCompat.getColor(this, R.color.comm_text_color_black_hs));
            } else {
                mTvHomeEffTime.setText(mBean.getUser_profile_effects().getShow_time() + "后到期");
                mTvHomeEffTime.setTextColor(ContextCompat.getColor(this, R.color.comm_text_color_red_h));
            }
        }
    }
}
