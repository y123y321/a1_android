package com.hn.library.utils;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;

import com.hn.library.HnBaseApplication;
import com.hn.library.R;
import com.hn.library.config.HnConstants;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.JsonCallback;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.event.EventBusBean;

import org.greenrobot.eventbus.EventBus;

/**
 */
public class ClipBoardUtil {

    /**
     * 将文本复制到剪切板
     *
     * @param text    the text
     */
    public static void copyText(Context context, CharSequence text) {
        try {
            ClipboardManager clipboard = (ClipboardManager) context.getSystemService(Context.CLIPBOARD_SERVICE);
            clipboard.setPrimaryClip(ClipData.newPlainText("copyText", text));
            HnToastUtils.showCenterToast("已复制到剪贴板");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void to( CharSequence text) {
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.HONEYCOMB) {
                ClipboardManager clipboard = (ClipboardManager) HnBaseApplication.getContext().getSystemService(Context.CLIPBOARD_SERVICE);
                ClipData clip = ClipData.newPlainText(text, text);
                clipboard.setPrimaryClip(clip);
            } else {
                android.text.ClipboardManager clipboard = (android.text.ClipboardManager) HnBaseApplication.getContext().getSystemService(Context.CLIPBOARD_SERVICE);
                clipboard.setText(text);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    /**
     * 从剪切板获取文本
     *
     * @param context the context
     * @return the char sequence
     */
    public static CharSequence from(Context context) {
        CharSequence clip = "";
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.HONEYCOMB) {
            try {
                ClipboardManager clipboard = (ClipboardManager) context.getSystemService(Context.CLIPBOARD_SERVICE);
                ClipData primaryClip = clipboard.getPrimaryClip();
                if (primaryClip != null && primaryClip.getItemCount() > 0) {
                    clip = primaryClip.getItemAt(0).getText();
                }
            }catch (Exception e){
                e.printStackTrace();
            }
        } else {
            android.text.ClipboardManager clipboard = (android.text.ClipboardManager) context.getSystemService(Context.CLIPBOARD_SERVICE);
            clip = clipboard.getText();
        }
        return clip;
    }

    public static String check(Context context) {

        String result = "";
        try {
            CharSequence from = from(context.getApplicationContext());

            String[] split = from.toString().split("\\#");
            if (split.length > 1 && split[0].contains("【复制此条消息后 打开")) {
                result= Base64.decode(split[1]);  //商品链接
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }
}
