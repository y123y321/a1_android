package com.yuyin.live.ui.login.activity;

import android.graphics.Color;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import android.graphics.Typeface;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.config.HnUrl;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnSystemUtils;
import com.hn.library.utils.HnUiUtils;
import com.netease.nis.quicklogin.QuickLogin;
import com.netease.nis.quicklogin.helper.UnifyUiConfig;
import com.reslibrarytwo.event.EventBusBean;
import com.yuyin.live.R;

import org.greenrobot.eventbus.EventBus;


/**
 */
public class QuickLoginUiConfig {


    public static UnifyUiConfig getDialogUiConfig(final AppCompatActivity context, final QuickLogin loginHelper) {

        RelativeLayout otherLoginRel = (RelativeLayout) LayoutInflater.from(context).inflate(R.layout.custom_otherphone_bind, null);
        RelativeLayout.LayoutParams layoutParamsOther = new RelativeLayout.LayoutParams(RelativeLayout.LayoutParams.WRAP_CONTENT, RelativeLayout.LayoutParams.WRAP_CONTENT);
        layoutParamsOther.setMargins(0, HnDimenUtil.dp2px(context, 152), 0, 0);
        layoutParamsOther.addRule(RelativeLayout.CENTER_HORIZONTAL);
        otherLoginRel.setLayoutParams(layoutParamsOther);
        TextView mTvBind = otherLoginRel.findViewById(R.id.mTvBind);
        mTvBind.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loginHelper.quitActivity();
                EventBusBean bean = new EventBusBean(999, "999", null);
                EventBus.getDefault().post(bean);
//                HnAppManager.getInstance().finishActivity(HnBindPhoneHintActivity.class);
//                HnBindPhoneActivity.luncher(context, true, null);
            }
        });
        mTvBind.setVisibility( View.VISIBLE);


        int X_OFFSET = 0;
        DisplayMetrics dm = new DisplayMetrics();
        context.getWindow().getWindowManager().getDefaultDisplay().getMetrics(dm);
        UnifyUiConfig uiConfig = new UnifyUiConfig.Builder()
                .setBackgroundImage("shape_login_one_bg")
                // 设置导航栏
                .setNavigationTitle("一键绑定手机")
                .setBackgroundImage("shape_white_radius_12_top")
                .setNavTitleSize(18)
                .setNavigationTitleColor(ContextCompat.getColor(context, R.color.comm_text_color_black))
//                .setNavigationBackgroundColor(Color.WHITE)
                .setNavigationIcon("ic_login_one_back_black")
                .setHideNavigation(false)
                .setHideLogo(true)
                //手机掩码
                .setMaskNumberColor(ContextCompat.getColor(context, R.color.comm_text_color_black))
                .setMaskNumberSize(22)
                .setMaskNumberTopYOffset(40)
                .setMaskNumberXOffset(X_OFFSET)
                .setMaskNumberTypeface( Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD))
                // 认证品牌
                .setSloganSize(12)
                .setSloganColor(ContextCompat.getColor(context, R.color.comm_text_color_black_s))
                .setSloganTopYOffset(70)
                .setSloganXOffset(X_OFFSET)
                .setSloganBottomYOffset(28)
                // 登录按钮
                .setLoginBtnText("本机号码一键绑定")
                .setLoginBtnTextColor(ContextCompat.getColor(context, R.color.comm_text_color_white))
                .setLoginBtnBackgroundRes("shape_login_onepass")
                .setLoginBtnWidth(240)
                .setLoginBtnHeight(40)
                .setLoginBtnTextSize(14)
                .setLoginBtnXOffset(X_OFFSET)
                .setLoginBtnTopYOffset(86)
                // 隐私栏
                .setPrivacyTextStart("绑定即代表阅读并同意")
                .setProtocolText(HnUiUtils.getString(R.string.log_pro))
                .setProtocolLink(HnUrl.REGISTER_AGREEMENT)
                .setProtocol2Text(HnUiUtils.getString(R.string.private_rule))
                .setProtocol2Link(HnUrl.PRIVACY_AGREEMENT)
                .setPrivacyTextEnd("且授权" + HnAppConfigUtil.getAppName() + "使用本机号码登录及绑定")
                .setPrivacyTextColor(ContextCompat.getColor(context, R.color.comm_text_color_black_hs))
                .setPrivacyProtocolColor(ContextCompat.getColor(context, R.color.main_color_theme))
                .setHidePrivacyCheckBox(true)
                .setPrivacyMarginLeft(20)
                .setPrivacyState(true)
                .setPrivacySize(12)
                .setPrivacyMarginRight(20)
                .setPrivacyBottomYOffset(66)
                .setPrivacyTextGravityCenter(true)
                // 协议详情页导航栏
                .setProtocolPageNavTitle("天翼账号服务协议及隐私政策")
                .setProtocolPageNavColor(Color.WHITE)
                .setProtocolPageNavTitleSize(18)
                .setProtocolPageNavBackIcon("ic_login_one_back_black")
                .setProtocolPageNavHeight(50)
                .addCustomView(otherLoginRel, "relative", UnifyUiConfig.POSITION_IN_BODY, null)

                .setDialogMode(true, HnSystemUtils.getScreenDpWidth(context),460, 0, 0, true)
                .build(context);
        return uiConfig;
    }
}
