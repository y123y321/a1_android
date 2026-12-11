package com.yuyin.live.ui.user.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.os.Bundle;

import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatDialogFragment;

import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.utils.HnUiUtils;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.BaseResponseModel;
import com.umeng.socialize.ShareAction;
import com.umeng.socialize.UMShareListener;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.media.UMImage;
import com.umeng.socialize.media.UMWeb;
import com.yuyin.live.R;
import com.yuyin.live.ui.invite.activity.HnQCodeActivity;
import com.yuyin.live.utils.HnUserUtil;


/**
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnShareDialog extends AppCompatDialogFragment implements View.OnClickListener {
    public final static String ShareTypeDownload = "download";
    public final static String ShareTypeRoom = "room";
    public final static String ShareTypeProfile = "profile";

    private Activity mActivity;
    private static HnShareDialog dialog;

    private SHARE_MEDIA platform = null;
    private static ShareAction mShareAction;
    private String mContent, mImagUrl, mShareUrl, mTitle;
    private String mUserOrRoomId;
    private String mType = ShareTypeDownload;

    public static HnShareDialog newInstance(ShareAction shareAction, String title, String content,
                                            String imageUrl, String shareUrl, String shareType) {
        return newInstance(shareAction, title, content, imageUrl, shareUrl, shareType, "-1");
    }

    public static HnShareDialog newInstance(ShareAction shareAction, String title, String content,
                                            String imageUrl, String shareUrl, String shareType, String mUserOrRoomId) {
        dialog = new HnShareDialog();
        mShareAction = shareAction;
        Bundle bundle = new Bundle();
        bundle.putString("content", content);
        bundle.putString("imageUrl", imageUrl);
        bundle.putString("shareUrl", shareUrl);
        bundle.putString("title", title);
        bundle.putString("shareType", shareType);
        bundle.putString("mUserOrRoomId", mUserOrRoomId);
        dialog.setArguments(bundle);
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        mContent = getArguments().getString("content");
        mImagUrl = getArguments().getString("imageUrl");
        mShareUrl = getArguments().getString("shareUrl");
        mTitle = getArguments().getString("title");
        mType = getArguments().getString("shareType");
        mUserOrRoomId = getArguments().getString("mUserOrRoomId");


        View view = View.inflate(mActivity, R.layout.dialog_share, null);
        if (!TextUtils.isEmpty(NetConstant.QQ_APPKEY)) {
            view.findViewById(R.id.mTvQQ).setOnClickListener(this);
        }else {
            view.findViewById(R.id.mTvQQ).setVisibility(View.GONE);
        }
        if (!TextUtils.isEmpty(NetConstant.WX_APPKEY)) {
            view.findViewById(R.id.mTvWx).setOnClickListener(this);
            view.findViewById(R.id.mTvWxCri).setOnClickListener(this);
        }else {
            view.findViewById(R.id.mTvWx).setVisibility(View.GONE);
            view.findViewById(R.id.mTvWxCri).setVisibility(View.GONE);
        }
//        view.findViewById(R.id.mTvSina).setOnClickListener(this);
        view.findViewById(R.id.mTvQRCode).setOnClickListener(this);
        view.findViewById(R.id.mTvShareUrl).setOnClickListener(this);
        if (ShareTypeDownload.equals(mType)) {
            view.findViewById(R.id.mTvInviteHint).setVisibility(View.VISIBLE);
        } else {
            view.findViewById(R.id.mTvInviteHint).setVisibility(View.GONE);
        }

        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        dialog.setContentView(view);
        Window window = dialog.getWindow();
        window.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (mActivity.getWindowManager().getDefaultDisplay().getWidth());
//        params.height = (int) (mActivity.getWindowManager().getDefaultDisplay().getWidth() * 0.8);
        window.setAttributes(params);
        return dialog;
    }


    public HnShareDialog setItemShareListener(onShareDialogListener listener) {
        this.listener = listener;
        return dialog;
    }

    private onShareDialogListener listener;

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.mTvQQ:
                platform = SHARE_MEDIA.QQ;
                shareThird();
                break;
//            case R.id.mTvSina:
//                platform = SHARE_MEDIA.SINA;
//                shareThird();
//                break;
            case R.id.mTvWx:
                platform = SHARE_MEDIA.WEIXIN;
                shareThird();
                break;
            case R.id.mTvWxCri:
                platform = SHARE_MEDIA.WEIXIN_CIRCLE;
                shareThird();
                break;
            case R.id.mTvQRCode:
                HnQCodeActivity.luncher(getActivity(), mShareUrl);
                dismissAllowingStateLoss();
                break;
            case R.id.mTvShareUrl:
                HnUserUtil.copy(mShareUrl, getActivity());
                dismissAllowingStateLoss();
                break;
        }

    }

    private boolean isShowing() {
        if (getActivity() == null || isDetached() || getDialog() == null || !getDialog().isShowing())
            return false;
        return true;
    }

    private void shareThird() {
        UMWeb web = new UMWeb(mShareUrl);
        web.setTitle(TextUtils.isEmpty(mTitle) ? HnUiUtils.getString(R.string.app_name) : mTitle);
        web.setDescription(mContent);
        if (TextUtils.isEmpty(mImagUrl) || !mImagUrl.startsWith("http")) {
            web.setThumb(new UMImage(mActivity, R.drawable.logo));
        } else {
            //背景黑底：https://blog.csdn.net/Hard_F/article/details/90713336
            UMImage umImage = new UMImage(mActivity, mImagUrl);
            umImage.compressFormat = Bitmap.CompressFormat.PNG;
            web.setThumb(umImage);
        }
        if (mShareAction != null) {
            mShareAction.withMedia(web)
                    .setPlatform(platform)
                    .setCallback(umShareListener).share();
        }

    }

    public interface onShareDialogListener {
        void sureClick();
    }

    private UMShareListener umShareListener = new UMShareListener() {
        @Override
        public void onStart(SHARE_MEDIA share_media) {

        }

        @Override
        public void onResult(SHARE_MEDIA share_media) {
            try {
                shareSuccess(share_media);
            } catch (Exception e) {

            }
            if (isShowing()) {
                dismissAllowingStateLoss();
            }
        }

        @Override
        public void onError(SHARE_MEDIA share_media, Throwable throwable) {
            if (isShowing()) {
                dismissAllowingStateLoss();
            }
        }

        @Override
        public void onCancel(SHARE_MEDIA share_media) {
            if (isShowing()) {
                dismissAllowingStateLoss();
            }
        }
    };

    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "share");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }


    //'qq', 'wx', 'wx_f', 'wb', 'qzone'
    private void shareSuccess(SHARE_MEDIA shareMedia) {
        HnHashMap map = new HnHashMap();
        map.put("category", mType);
        if (SHARE_MEDIA.QQ == shareMedia) {
            map.put("method", "QQ");
        } else if (SHARE_MEDIA.WEIXIN == shareMedia) {
            map.put("method", "Wechat");
        } else if (SHARE_MEDIA.WEIXIN_CIRCLE == shareMedia) {
            map.put("method", "Wechat_p");
        } else if (SHARE_MEDIA.SINA == shareMedia) {
            map.put("method", "sina");
        }
        if (!TextUtils.isEmpty(mUserOrRoomId) && !"-1".equals(mUserOrRoomId)) {
            map.put("to_user_id", mUserOrRoomId);
        }
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.USER_PROFILE_SHARE_SUCCESS))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {

                    }
                });
    }

    public interface OnDismissListener {
        void onDismiss();
    }

    private OnDismissListener dismissListener;

    public HnShareDialog setDismissListener(OnDismissListener dismissListener) {
        this.dismissListener = dismissListener;
        return this;
    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        super.onDismiss(dialog);
        if (dismissListener != null) {
            dismissListener.onDismiss();
        }
    }
}
