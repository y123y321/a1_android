package com.rance.chatui.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import com.hn.library.base.BaseActivity;
import com.rance.chatui.R;

import java.util.ArrayList;

public class HnCouponDetailActivity extends BaseActivity {

    private static final String EXTRA_HEADLINE = "extra_headline";
    private static final String EXTRA_NAMES = "extra_names";
    private static final String EXTRA_QUANTITIES = "extra_quantities";
    private static final String EXTRA_EXPIRES = "extra_expires";

    public static void launch(Context context, boolean headline,
                              ArrayList<String> names,
                              ArrayList<String> quantities,
                              ArrayList<String> expires) {
        Intent intent = new Intent(context, HnCouponDetailActivity.class);
        intent.putExtra(EXTRA_HEADLINE, headline);
        intent.putStringArrayListExtra(EXTRA_NAMES, names);
        intent.putStringArrayListExtra(EXTRA_QUANTITIES, quantities);
        intent.putStringArrayListExtra(EXTRA_EXPIRES, expires);
        if (!(context instanceof Activity)) {
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        }
        context.startActivity(intent);
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_coupon_detail;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        boolean headline = getIntent().getBooleanExtra(EXTRA_HEADLINE, false);
        setShowBack();
        setToolLineVisibility(false);
        setTitle(headline
                ? R.string.coupon_headline_detail_title
                : R.string.coupon_broadcast_detail_title);
        setTitleSize(16f);
        setTitleStyle(true);
        applyTheme(headline);
        bindContent(headline);
    }

    private void applyTheme(boolean headline) {
        int backgroundColor = headline
                ? R.color.coupon_detail_dark_background
                : R.color.coupon_detail_light_background;
        int toolbarColor = headline
                ? R.color.coupon_detail_dark_toolbar
                : R.color.coupon_detail_light_background;
        int titleColor = headline
                ? R.color.coupon_detail_dark_primary
                : R.color.coupon_detail_light_primary;
        int bannerColor = headline
                ? R.color.coupon_detail_dark_banner
                : R.color.coupon_detail_light_banner;

        setColorStatue(toolbarColor, !headline);
        setToolbarColor(toolbarColor);
        setContentLayoutColor(backgroundColor);
        mTitle.setTextColor(ContextCompat.getColor(this, titleColor));
        mBack.setImageResource(headline
                ? R.drawable.icon_white_back
                : R.drawable.icon_black_back);
        findViewById(R.id.layoutCouponDetailPage).setBackgroundColor(
                ContextCompat.getColor(this, backgroundColor));
        findViewById(R.id.tvCouponDetailPriority).setBackgroundColor(
                ContextCompat.getColor(this, bannerColor));
        getWindow().setNavigationBarColor(ContextCompat.getColor(this, backgroundColor));
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            View decorView = getWindow().getDecorView();
            int visibility = decorView.getSystemUiVisibility();
            if (headline) {
                visibility &= ~View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR;
            } else {
                visibility |= View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR;
            }
            decorView.setSystemUiVisibility(visibility);
        }
    }

    private void bindContent(boolean headline) {
        TextView priority = findViewById(R.id.tvCouponDetailPriority);
        TextView rule = findViewById(R.id.tvCouponDetailRule);
        LinearLayout itemContainer = findViewById(R.id.layoutCouponDetailItems);
        priority.setTextColor(ContextCompat.getColor(this, headline
                ? R.color.coupon_detail_rule
                : R.color.coupon_detail_priority));
        rule.setText(headline
                ? R.string.coupon_headline_detail_rule
                : R.string.coupon_broadcast_detail_rule);

        ArrayList<String> names = getIntent().getStringArrayListExtra(EXTRA_NAMES);
        ArrayList<String> quantities = getIntent().getStringArrayListExtra(EXTRA_QUANTITIES);
        ArrayList<String> expires = getIntent().getStringArrayListExtra(EXTRA_EXPIRES);
        if (names == null || quantities == null || expires == null) {
            return;
        }

        int itemCount = Math.min(names.size(), Math.min(quantities.size(), expires.size()));
        LayoutInflater inflater = LayoutInflater.from(this);
        for (int index = 0; index < itemCount; index++) {
            View itemView = inflater.inflate(
                    R.layout.item_coupon_detail_page, itemContainer, false);
            TextView name = itemView.findViewById(R.id.tvCouponDetailName);
            TextView expire = itemView.findViewById(R.id.tvCouponDetailExpire);
            name.setText(names.get(index) + " x " + quantities.get(index));
            expire.setText(expires.get(index));
            itemView.setBackgroundResource(headline
                    ? R.drawable.shape_coupon_detail_item_dark
                    : R.drawable.shape_coupon_detail_item_light);
            name.setTextColor(ContextCompat.getColor(this, headline
                    ? R.color.coupon_detail_dark_primary
                    : R.color.coupon_detail_light_primary));
            expire.setTextColor(ContextCompat.getColor(this, headline
                    ? R.color.coupon_detail_dark_secondary
                    : R.color.coupon_detail_light_secondary));
            itemContainer.addView(itemView);
        }
    }

    @Override
    public void getInitData() {
    }
}
