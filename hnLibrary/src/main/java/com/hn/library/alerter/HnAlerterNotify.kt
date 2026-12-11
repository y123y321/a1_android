package com.hn.library.alerter

import android.app.Activity
import android.net.Uri
import com.hn.library.R
import com.hn.library.fresco.FrescoImageView
import com.hn.library.fresco.setControllerDefUrl
import com.tapadoo.alerter.Alerter
import kotlinx.android.synthetic.main.notify_custom_private_chat.view.*

fun showAlertSound(activity: Activity) {
    Alerter.create(activity)
        .setTitle("Alert Title")
        .setText("Alert text...")
        .setBackgroundColorRes(R.color.colorAccent)
        .setSound(Uri.parse("android.resource://${activity.packageName}/raw/ringtone"))
        .show()
}

fun showAlertWithCustomLayout(
    activity: Activity,
    avatar: String,
    name: String,
    userId: String,
    content: String,
    listener: OnHideAlertListener
) {
    Alerter.create(activity, R.layout.notify_custom_private_chat)

        .setBackgroundColorRes(R.color.transparent)
        .also { alerter ->
            alerter.getLayoutContainer()?.findViewById<FrescoImageView>(R.id.mIvImg)
                ?.setControllerDefUrl(avatar)
            alerter.getLayoutContainer()?.mTvName?.text = name
            alerter.getLayoutContainer()?.mTvContent?.text = content
        }.setOnClickListener {
        }
        .setOnShowListener { }
        .setOnHideListener { listener?.onHide() }
        .enableVibration(true)
        .setSound(Uri.parse("android.resource://${activity.packageName}/raw/music_pay_success"))
        .setDuration(1000)
        .show()
}