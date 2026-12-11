package com.yuyin.live.live.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.core.content.ContextCompat;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.base.adapter.OnItemClickListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.glide.GlideCircleTransform;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.permission.HnCheckPermissionUtil;
import com.hn.library.picker.photo_picker.HnPhotoUtils;
import com.hn.library.qrcodecreate.QRCodeUtil;
import com.hn.library.utils.DateUtils;
import com.hn.library.utils.EncryptUtils;
import com.hn.library.utils.HnDateUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.utils.HnUtils;
import com.hn.library.view.edit.HnSkinTextView;
import com.hn.library.view.image.HnImageView;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.bean.HnRoomSetBean;
import com.reslibrarytwo.model.BaseResponseModel;
import com.umeng.socialize.ShareAction;
import com.umeng.socialize.UMShareListener;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.media.UMImage;
import com.yanzhenjie.permission.runtime.Permission;
import com.yuyin.live.R;
import com.yuyin.live.ui.user.dialog.HnShareDialog;
import com.yuyin.live.live.bean.HnLiveRoomEndModel;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;

import java.io.File;
import java.util.ArrayList;
import java.util.List;


/**
 * 结束直播
 */

public class LiveRoomEndLiveDialog extends AppCompatDialogFragment{

    private TextView tvLiveDuration,tvTotalDot,tvEnterNum,tvAddFans,tvHostName,tvShareTo,tvEndLiveTextTitle,tvAddFansGroup;
    private FrescoImageView mIvHeadWear,mIvHead;
    private LinearLayout llQrCode,llRoot,llShareText,llMiddleContent;
    private HnImageView mIvQRCode;
    private ImageView ivCloseDialog;

    private BaseActivity mActivity;
    private static LiveRoomEndLiveDialog dialog;
    private String mType;

    private RecyclerView mRecycler;
    private CommRecyclerAdapter mAdapter;
    private List<HnRoomSetBean> mData = new ArrayList<>();

    private SHARE_MEDIA platform = null;
    private TtEnterRoomMessageModel.DBean.ShareBean mShareBean;
    private static ShareAction mShareAction;

    private String mRoomId;

    private HnLiveRoomEndModel.DBean model;

    private String userAvatar,user_wear,hostName = "";

    public static LiveRoomEndLiveDialog newInstance(ShareAction shareAction, String roomId, TtEnterRoomMessageModel.DBean.ShareBean shareBean, HnLiveRoomEndModel.DBean model, String userAvatar, String user_wear,String hostName) {
        dialog = new LiveRoomEndLiveDialog();
        mShareAction = shareAction;
        Bundle bundle = new Bundle();
        bundle.putParcelable("shareBean", shareBean);
        bundle.putParcelable("model", model);
        bundle.putString("roomId", roomId);
        bundle.putString("userAvatar", userAvatar);
        bundle.putString("user_wear", user_wear);
        bundle.putString("hostName", hostName);
        dialog.setArguments(bundle);
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        mRoomId = getArguments().getString("roomId");
        userAvatar = getArguments().getString("userAvatar");
        user_wear = getArguments().getString("user_wear");
        hostName = getArguments().getString("hostName");
        mShareBean =getArguments().getParcelable("shareBean");
        model =getArguments().getParcelable("model");

        View view = View.inflate(mActivity, R.layout.dialog_live_room_end_live, null);
        mRecycler = view.findViewById(R.id.mRecycler);
        tvLiveDuration = view.findViewById(R.id.tvLiveDuration);
        tvTotalDot = view.findViewById(R.id.tvTotalDot);
        tvEnterNum = view.findViewById(R.id.tvEnterNum);
        tvAddFans = view.findViewById(R.id.tvAddFans);
        tvAddFansGroup = view.findViewById(R.id.tvAddFansGroup);
        mIvHead = view.findViewById(R.id.mIvHead);
        mIvHeadWear = view.findViewById(R.id.mIvHeadWear);
        tvHostName = view.findViewById(R.id.tvHostName);
        llQrCode = view.findViewById(R.id.llQrCode);
        tvShareTo = view.findViewById(R.id.tvShareTo);
        tvShareTo.setText(getString(R.string.app_download_qr_caption, HnAppConfigUtil.getAppName()));
        mIvQRCode = view.findViewById(R.id.mIvQRCode);
        llRoot = view.findViewById(R.id.llRoot);
        llShareText = view.findViewById(R.id.llShareText);
        tvEndLiveTextTitle = view.findViewById(R.id.tvEndLiveTextTitle);
        ivCloseDialog = view.findViewById(R.id.ivCloseDialog);
        llMiddleContent = view.findViewById(R.id.llMiddleContent);

        ivCloseDialog.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismissAllowingStateLoss();
                if (onCloseListener != null){
                    onCloseListener.close();
                }
            }
        });

        initData();
        initRv();
        initView();
        setOriginalView();
        mType = getArguments().getString("type");
        return initDialog(view);
    }

    private void initView() {
        if (model == null) {
            return;
        }
        tvLiveDuration.setText(DateUtils.secondToTime(model.getLive_duration()) + "");
        tvTotalDot.setText(model.getLive_room_total_coin() + "");
        tvEnterNum.setText(model.getLive_room_total_enter_user_number() + "");
        if (TextUtils.isEmpty(model.getLive_room_new_fans_number()) || "0".equals(model.getLive_room_new_fans_number())){
            tvAddFans.setVisibility(View.INVISIBLE);
        }else {
            tvAddFans.setVisibility(View.VISIBLE);
            tvAddFans.setText("粉丝+" + model.getLive_room_new_fans_number());
        }
        tvAddFansGroup.setText(model.getLive_room_new_fans_number() + "");

        tvHostName.setText(hostName);

        Glide.with(this)
                .load(NetConstant.setImageUriMid(userAvatar))
                .placeholder(R.drawable.icon_room_mic_anchor)
                .error(R.drawable.icon_room_mic_anchor)
                .centerCrop()
                .transform(new GlideCircleTransform(getContext()))
                .into(mIvHead);
        if (!TextUtils.isEmpty(user_wear)){
            FrescoExtKt.setControllerHeadWear(mIvHeadWear, user_wear);
        }
    }

    private void initData() {
        mData.clear();
        if (!TextUtils.isEmpty(NetConstant.WX_APPKEY)) {
            mData.add(new HnRoomSetBean(R.drawable.icon_room_sharewx, HnUiUtils.getString(R.string.weixin_friend), "wx"));
            mData.add(new HnRoomSetBean(R.drawable.icon_room_sharepyq, HnUiUtils.getString(R.string.weixin_pyq), "pyq"));
        }
        if (!TextUtils.isEmpty(NetConstant.QQ_APPKEY)) {
            mData.add(new HnRoomSetBean(R.drawable.icon_room_share_qq, HnUiUtils.getString(R.string.qq_friend), "qq"));
        }
//        mData.add(new HnRoomSetBean(R.drawable.icon_room_sharesina, HnUiUtils.getString(R.string.sina), "sina"));
    }

    private void initRv() {
        mRecycler.setLayoutManager(new GridLayoutManager(mActivity, 3));
        mRecycler.setHasFixedSize(true);

        mAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if ((position >= mData.size())) return;
                HnSkinTextView mTvName = holder.getView(R.id.mTvName);
                mTvName.setTopDrawable(mData.get(position).getImageBg());
                mTvName.setText(mData.get(position).getName());
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_room_share_and_other;
            }

            @Override
            public int getItemCount() {
                return mData.size();
            }
        };
        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                if ((position >= mData.size())) return;
                setShareDialog();
                mIvQRCode.setImageBitmap(QRCodeUtil.createQRCodeBitmap(mShareBean.getUrl(), 400));

                 if ("wx".equals(mData.get(position).getType())) {
                    platform = SHARE_MEDIA.WEIXIN;
                    checkPermission(true);
                } else if ("qq".equals(mData.get(position).getType())) {
                    platform = SHARE_MEDIA.QQ;
                     checkPermission(true);
                } else if ("pyq".equals(mData.get(position).getType())) {
                    platform = SHARE_MEDIA.WEIXIN_CIRCLE;
                     checkPermission(true);
                } else if ("sina".equals(mData.get(position).getType())) {
                    platform = SHARE_MEDIA.SINA;
                     checkPermission(true);
                }
            }
        });
        mRecycler.setAdapter(mAdapter);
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
        }

        @Override
        public void onError(SHARE_MEDIA share_media, Throwable throwable) {
        }

        @Override
        public void onCancel(SHARE_MEDIA share_media) {
            setOriginalView();
        }
    };

    private Dialog initDialog(View view){
        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        dialog.setContentView(view);
        Window window = dialog.getWindow();
        window.setGravity(Gravity.CENTER);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (int) ((mActivity.getWindowManager().getDefaultDisplay().getWidth()) - HnUtils.dp2px(mActivity.getResources(),50));
        window.setAttributes(params);
        return dialog;
    }


    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, tag);
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        super.onDismiss(dialog);
        if (onCloseListener != null){
            onCloseListener.dismiss();
        }
    }

    private void shareSuccess(SHARE_MEDIA shareMedia) {
        setOriginalView();

        HnHashMap map = new HnHashMap();
        map.put("category", HnShareDialog.ShareTypeRoom);
        if (SHARE_MEDIA.QQ == shareMedia) {
            map.put("method", "QQ");
        } else if (SHARE_MEDIA.WEIXIN == shareMedia) {
            map.put("method", "Wechat");
        } else if (SHARE_MEDIA.WEIXIN_CIRCLE == shareMedia) {
            map.put("method", "Wechat_p");
        } else if (SHARE_MEDIA.SINA == shareMedia) {
            map.put("method", "sina");
        }
        map.put("room_id", mRoomId);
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


    private void checkPermission(boolean share){
        HnCheckPermissionUtil.getInstance().setOnCheckPermissionListener(new HnCheckPermissionUtil.OnCheckPermissionListener() {
            @Override
            public void onGranted() {
                saveQRCode(share);
            }

            @Override
            public void onDenied(String message) {
                HnCheckPermissionUtil.getInstance().showToSettingDialog(getActivity(),message);
            }

            @Override
            public void rationale(boolean goPeimission) {

            }
        }).checkPermission(getActivity(), Permission.Group.STORAGE);
    }

    private void saveQRCode(boolean share) {
        try {
            Bitmap screenshot = Bitmap.createBitmap(llRoot.getWidth(), llRoot.getHeight(), Bitmap.Config.ARGB_4444);
            Canvas canvas = new Canvas(screenshot);
            canvas.translate(-llRoot.getScrollX(), -llRoot.getScrollY());//我们在用滑动View获得它的Bitmap时候，获得的是整个View的区域（包括隐藏的），如果想得到当前区域，需要重新定位到当前可显示的区域
            llRoot.draw(canvas);// 将 view 画到画布上
            String fileName = HnDateUtils.getCurrentDate("yyyyMMdd").toUpperCase() + EncryptUtils.encryptMD5ToString(HnUtils.createRandom(false, 5)) + ".png";
            File picFile = HnPhotoUtils.bitmapToFile(screenshot, fileName);
            if (picFile.exists()) {
                if(share){
                    shareThird(picFile);
                }else {
                    Intent scanIntent = new Intent(Intent.ACTION_MEDIA_SCANNER_SCAN_FILE);
                    scanIntent.setData(Uri.fromFile(picFile));
                    getActivity().sendBroadcast(scanIntent);
                    HnToastUtils.showCenterToast("保存成功");
                }
            }
        } catch (Exception e) {
            HnToastUtils.showCenterToast(share?"分享失败，请重试":"保存失败，请重试");
        } finally {
            if (llRoot != null) llRoot.setVisibility(View.VISIBLE);
        }
    }

    private void shareThird(File file) {
        UMImage imagelocal = new UMImage(mActivity, file);
        mShareAction.withMedia(imagelocal )
                .setPlatform(platform)
                .setCallback(umShareListener).share();
    }

    //结束直播弹窗
    private void setOriginalView(){
        llRoot.setBackground(ContextCompat.getDrawable(mActivity,R.drawable.bg_dialog_live_room_rule));
        FrameLayout.LayoutParams layoutRootParams = new FrameLayout.LayoutParams(FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.WRAP_CONTENT);
        layoutRootParams.setLayoutDirection(LinearLayout.VERTICAL);
        layoutRootParams.gravity = Gravity.CENTER_HORIZONTAL;
        layoutRootParams.leftMargin = (int) HnUtils.dp2px(getResources(),1f);
        layoutRootParams.rightMargin = (int) HnUtils.dp2px(getResources(),1f);
        llRoot.setLayoutParams(layoutRootParams);
        llRoot.setPadding(0,0,0,0);

        tvEndLiveTextTitle.setVisibility(View.VISIBLE);
        ivCloseDialog.setVisibility(View.VISIBLE);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) tvLiveDuration.getLayoutParams();
        layoutParams.topMargin = (int) HnUtils.dp2px(getResources(),4f);
        tvLiveDuration.setLayoutParams(layoutParams);
        tvLiveDuration.setTextColor(ContextCompat.getColor(mActivity,R.color.comm_text_color_black_s));

        LinearLayout.LayoutParams l2 = (LinearLayout.LayoutParams) tvHostName.getLayoutParams();
        if (TextUtils.isEmpty(user_wear)){
            l2.topMargin = (int) HnUtils.dp2px(getResources(),2f);
        }else {
            l2.topMargin = (int) HnUtils.dp2px(getResources(),6f);
        }
        tvHostName.setLayoutParams(l2);

        LinearLayout.LayoutParams lp2 = (LinearLayout.LayoutParams) llMiddleContent.getLayoutParams();
        lp2.setLayoutDirection(LinearLayout.HORIZONTAL);
        lp2.topMargin = (int) HnUtils.dp2px(getResources(),8f);
        lp2.leftMargin = (int) HnUtils.dp2px(getResources(),16f);
        lp2.rightMargin = (int) HnUtils.dp2px(getResources(),16f);


        llShareText.setVisibility(View.GONE);
        mRecycler.setVisibility(View.GONE);

        llQrCode.setVisibility(View.GONE);
        tvShareTo.setVisibility(View.GONE);
    }

    //分享出去时的弹窗
    private void setShareDialog(){
//        llRoot.setBackground(ContextCompat.getDrawable(mActivity,R.drawable.icon_live_end_share_bg));
        FrameLayout.LayoutParams layoutRootParams = new FrameLayout.LayoutParams(FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.WRAP_CONTENT);
        layoutRootParams.setLayoutDirection(LinearLayout.VERTICAL);
        layoutRootParams.gravity = Gravity.CENTER_HORIZONTAL;
        layoutRootParams.leftMargin = (int) HnUtils.dp2px(getResources(),1f);
        layoutRootParams.rightMargin = (int) HnUtils.dp2px(getResources(),1f);
        llRoot.setLayoutParams(layoutRootParams);
//        llRoot.setPadding((int)HnUtils.dp2px(getResources(),25f),0,(int)HnUtils.dp2px(getResources(),25f),0);
        llRoot.setPadding(0,0,0,0);


        tvEndLiveTextTitle.setVisibility(View.GONE);
        ivCloseDialog.setVisibility(View.GONE);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) tvLiveDuration.getLayoutParams();
        layoutParams.topMargin = (int) HnUtils.dp2px(getResources(),62f);
        tvLiveDuration.setLayoutParams(layoutParams);
        tvLiveDuration.setTextColor(ContextCompat.getColor(mActivity,R.color.main_color_theme));

        LinearLayout.LayoutParams l2 = (LinearLayout.LayoutParams) tvHostName.getLayoutParams();
        if (TextUtils.isEmpty(user_wear)){
            l2.topMargin = (int) HnUtils.dp2px(getResources(),2f);
        }else {
            l2.topMargin = (int) HnUtils.dp2px(getResources(),6f);
        }
        tvHostName.setLayoutParams(l2);

        LinearLayout.LayoutParams lp2 = (LinearLayout.LayoutParams) llMiddleContent.getLayoutParams();
        lp2.setLayoutDirection(LinearLayout.HORIZONTAL);
        lp2.topMargin = (int) HnUtils.dp2px(getResources(),8f);
        lp2.leftMargin = (int) HnUtils.dp2px(getResources(),32f);
        lp2.rightMargin = (int) HnUtils.dp2px(getResources(),32f);

        llShareText.setVisibility(View.GONE);
        mRecycler.setVisibility(View.GONE);

        llQrCode.setVisibility(View.VISIBLE);
        tvShareTo.setVisibility(View.VISIBLE);
    }

    public LiveRoomEndLiveDialog setOnCloseListener(OnCloseListener onCloseListener) {
        this.onCloseListener = onCloseListener;
        return this;
    }

    private OnCloseListener onCloseListener;
    public interface OnCloseListener{
        void close();
        void dismiss();
    }
}