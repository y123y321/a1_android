package com.hn.library.alerter;

import android.app.Activity;
import android.graphics.Typeface;
import android.net.Uri;
import android.view.Gravity;
import android.view.View;
import android.widget.Toast;

import com.hn.library.R;
import com.tapadoo.alerter.Alerter;

/**
 */

public class HnAlerterUtils {
    public static void showAlertDefault(Activity activity, String title, String content) {
        Alerter.create(activity)
                .setDuration(3000)
                .setTitle(title)
                .setText(content)
                .show();
    }

    public static void showAlertColoured(Activity activity, String title, String content, int color) {
        Alerter.create(activity)
                .setDuration(1000)
                .setTitle(title)
                .setText(content)
                .setBackgroundColorRes(color)
                .show();
    }

    public static void showAlertWithIcon(Activity activity, String title, int icon) {
        Alerter.create(activity)
                .setDuration(1000)
                .setText(title)
                .setIcon(icon)
                .setIconColorFilter(0) // Optional - Removes white tint
                .show();
    }

    public static void showAlertTextOnly(Activity activity, String content) {
        try {
            if (activity == null || "-1".equals(content)) return;
            Alerter.create(activity)
                    .setDuration(1000)
                    .setText(content)
                    .disableOutsideTouch()
                    .show();
        } catch (Exception e) {
        }
    }

    public static void showAlertWithOnClick(Activity activity, String title, String content) {
        Alerter.create(activity)
                .setTitle(title)
                .setText(content)
                .setDuration(1000)
                .setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                    }
                })
                .show();
    }


    public static void showAlertCallbacks(Activity activity, String title, String content) {
        Alerter.create(activity)
                .setTitle(title)
                .setText(content)
                .setDuration(1000)
                .setOnShowListener(new OnShowAlertListener() {
                    @Override
                    public void onShow() {
                    }
                })
                .setOnHideListener(new OnHideAlertListener() {
                    @Override
                    public void onHide() {
                    }
                })
                .show();
    }

    public static void showAlertInfiniteDuration(Activity activity, String title, String content) {
        Alerter.create(activity)
                .setTitle(title)
                .setDuration(1000)
                .setText(content)
                .enableInfiniteDuration(true)
                .show();
    }

    public static void showAlertWithProgress(Activity activity, String title, String content) {
        Alerter.create(activity)
                .setTitle(title)
                .setDuration(1000)
                .setText(content)
                .enableProgress(true)
                .setProgressColorRes(R.color.colorPrimary)
                .show();
    }


    public static void showAlertSwipeToDismissEnabled(Activity activity, String title, String content) {
        Alerter.create(activity)
                .setTitle(title)
                .setText(content)
                .enableSwipeToDismiss()
                .setDuration(1000)
                .show();
    }

    private void showAlertSound(Activity activity) {
        Alerter.create(activity)
                .setTitle("Alert Title")
                .setText("Alert text...")
                .setBackgroundColorRes(R.color.colorAccent)
                .setSound(Uri.parse("android.resource://" + activity.getPackageName() + "/raw/ringtone"))
                .show();
    }

    private void showAlertFromCenter(Activity activity) {
        Alerter.create(activity)
                .setTitle("")
                .setText("Alert text...")
                .setLayoutGravity(Gravity.CENTER)
                .show();
    }

    private void showAlertFromBottom(Activity activity) {
        Alerter.create(activity)
                .setTitle("")
                .setText("Alert text...")
                .setLayoutGravity(Gravity.BOTTOM)
                .show();
    }



}
