package com.yuyin.live.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.Log;

import androidx.annotation.Nullable;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.Transition;
import com.hn.library.config.NetConstant;
import com.hn.library.utils.HnPrefUtils;
import com.luck.picture.lib.utils.BitmapUtils;
import com.yuyin.live.manager.HnSuperRichConfig;

/**
 * 创建日期：2022/3/22 5:37 下午
 *
 * @author lixiaodong
 * @version 1.0
 * 类说明：
 */
public class CommonUtil {

    /**
     * 手机号码加密
     * 12345678901-> 123****8901
     * 11-4 =7
     * @param phone 手机号码
     */
    public static String phoneEncrypt(String phone) {
        if (phone != null && phone.length() >= 11) {
            String sub = phone.substring(3, 7);
            return phone.replace(sub, "****");
        }
        return phone;
    }
    public static boolean isMp4Url(String url) {
        if (!TextUtils.isEmpty(url) && (url.endsWith(".mp4") || url.endsWith(".MP4"))) {
            return true;
        }
        return false;
    }
    public static String getCompleteUserAvatarFrameSvga(String user_avatar_frame_svga) {
        if (TextUtils.isEmpty(user_avatar_frame_svga)) {
            return "";
        }
        if(user_avatar_frame_svga.toLowerCase().startsWith("http")){
            return user_avatar_frame_svga;
        }
        if(TextUtils.isEmpty(HnSuperRichConfig.getInstance().getOrnamentSourcePrefix())){
            HnSuperRichConfig.getInstance().getSuperRichConfig();
            return "";
        }
        return HnSuperRichConfig.getInstance().getOrnamentSourcePrefix() + user_avatar_frame_svga;
    }


    public static boolean toGetImageInfo(String resourcet) {
        try {
            String base64 = resourcet.replace("+", "").replace("/", "").replace("=", "");
            String name = BitmapUtils.getFirst16Chars(base64);
            int key1 = Integer.parseInt(name.substring(0,2));
            int key2 = Integer.parseInt(name.substring(2,4));
            int key3 = Integer.parseInt(name.substring(4,7));
            int key4 = Integer.parseInt(name.substring(7,10));
            int key5 = Integer.parseInt(name.substring(10,13));
            int key6 = Integer.parseInt(name.substring(13,16));
            String key = base64.substring(key1,key1+2)
                    +base64.substring(key2,key2+2)
                    +base64.substring(key3,key3+3)
                    +base64.substring(key4,key4+3)
                    +base64.substring(key5,key5+3)
                    +base64.substring(key6,key6+3);
            HnPrefUtils.setString(NetConstant.AES_KEY_API, key);
            return true;
        }catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }
}
