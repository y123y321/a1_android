package com.yuyin.live.live.dialog;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.base.adapter.OnItemClickListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.edit.HnSkinTextView;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.bean.HnRoomSetBean;
import com.reslibrarytwo.model.BaseResponseModel;
import com.umeng.socialize.ShareAction;
import com.umeng.socialize.UMShareListener;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.media.UMImage;
import com.umeng.socialize.media.UMWeb;
import com.yuyin.live.R;
import com.yuyin.live.ui.user.dialog.HnShareDialog;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.room.activity.HnRoomFriendActivity;
import com.yuyin.live.room.activity.HnRoomReportActivity;
import com.yuyin.live.room.activity.HnRoomSetMessageActivity;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;

import java.util.ArrayList;
import java.util.List;


/**
 * 类描述：房间分享及其他
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnLiveRoomShareAndOtherDialog extends AppCompatDialogFragment {

    RecyclerView mRecycler;
    private BaseActivity mActivity;
    private static HnLiveRoomShareAndOtherDialog dialog;
    private List<HnRoomSetBean> mData = new ArrayList<>();
    private CommRecyclerAdapter mAdapter;
    private String mRoomId, mUserRole;
    private TtEnterRoomMessageModel.DBean.ShareBean mShareBean;

    private SHARE_MEDIA platform = null;
    private static ShareAction mShareAction;

    private boolean meIsHost,isOnLive;

    public static HnLiveRoomShareAndOtherDialog newInstance(ShareAction shareAction, String roomId, String roomHostName, String userRole, TtEnterRoomMessageModel.DBean.ShareBean shareBean, boolean meIsHost, boolean isOnLive) {
        dialog = new HnLiveRoomShareAndOtherDialog();
        mShareAction = shareAction;
        Bundle bundle = new Bundle();
        bundle.putString("roomId", roomId);
        bundle.putString("userRole", userRole);
        bundle.putString("roomHostName", roomHostName);
        bundle.putParcelable("shareBean", shareBean);
        bundle.putBoolean("meIsHost", meIsHost);
        bundle.putBoolean("isOnLive", isOnLive);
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
        mUserRole = getArguments().getString("userRole");
        mShareBean =getArguments().getParcelable("shareBean");
        meIsHost = getArguments().getBoolean("meIsHost");
        isOnLive = getArguments().getBoolean("isOnLive");

        View view = View.inflate(mActivity, R.layout.dialog_room_share_and_other, null);
        mRecycler = view.findViewById(R.id.mRecycler);
        mRecycler.setLayoutManager(new GridLayoutManager(mActivity, 4));
        mRecycler.setHasFixedSize(true);

        initAdapter();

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

    private void initAdapter() {
        mData.clear();

//        mData.add(new HnRoomSetBean(R.drawable.icon_share_app_friend, HnUiUtils.getString(R.string.app_friend), "appFriend"));
//        mData.add(new HnRoomSetBean(R.drawable.icon_room_sharewx, HnUiUtils.getString(R.string.weixin_friend), "wx"));
//        mData.add(new HnRoomSetBean(R.drawable.icon_room_sharepyq, HnUiUtils.getString(R.string.weixin_pyq), "pyq"));
//        mData.add(new HnRoomSetBean(R.drawable.icon_room_share_qq, HnUiUtils.getString(R.string.qq_friend), "qq"));
        if (meIsHost && isOnLive){
            mData.add(new HnRoomSetBean(R.drawable.icon_room_exit_end, "结束直播", "exit"));
        }
        if (!meIsHost){
            mData.add(new HnRoomSetBean(R.drawable.icon_room_report, "举报直播间", "report"));
            mData.add(new HnRoomSetBean(R.drawable.icon_room_exit_end, "退出直播间", "exitRoom"));
        }else {
            if (!isOnLive){
                mData.add(new HnRoomSetBean(R.drawable.icon_room_exit_end, "退出直播间", "exitRoom"));
            }
        }
        if (TtRoomConstans.userIsSuperAdmin(mUserRole)) {
            mData.add(new HnRoomSetBean(R.drawable.icon_room_setting, HnUiUtils.getString(R.string.seal_room), "sealRoom"));
            mData.add(new HnRoomSetBean(R.drawable.icon_room_suspend_hint, "挂播提示", "suspendHint"));
            mData.add(new HnRoomSetBean(R.drawable.icon_room_suspend_live_wg, "违规提示", "violationPrompt"));
        }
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
                if ("appFriend".equals(mData.get(position).getType())) {
                    HnRoomFriendActivity.luncher(mActivity, mRoomId);
                    dismissAllowingStateLoss();
                } else if ("wx".equals(mData.get(position).getType())) {
                    platform = SHARE_MEDIA.WEIXIN;
                    share();
                } else if ("qq".equals(mData.get(position).getType())) {
                    platform = SHARE_MEDIA.QQ;
                    share();
                } else if ("pyq".equals(mData.get(position).getType())) {
                    platform = SHARE_MEDIA.WEIXIN_CIRCLE;
                    share();
                } else if ("sina".equals(mData.get(position).getType())) {
                    platform = SHARE_MEDIA.SINA;
                    share();
                } else if ("report".equals(mData.get(position).getType())) {
                    HnRoomReportActivity.luncher(mActivity, mRoomId, getArguments().getString("roomHostName"), true);
                    dismissAllowingStateLoss();
                } else if ("setting".equals(mData.get(position).getType())) {
                    HnRoomSetMessageActivity.luncher(mActivity, mRoomId, true);
                    dismissAllowingStateLoss();
                } else if ("sealRoom".equals(mData.get(position).getType())) {
                    if (leaveRoomListener != null) leaveRoomListener.sealRoom();
                    dismissAllowingStateLoss();
                } else if ("exit".equals(mData.get(position).getType())) {
                    if (leaveRoomListener != null) leaveRoomListener.endLive();
                    dismissAllowingStateLoss();
                }else if ("exitRoom".equals(mData.get(position).getType())){
                    dismissAllowingStateLoss();
                    if (leaveRoomListener != null) leaveRoomListener.exitRoom();
                }else if ("suspendHint".equals(mData.get(position).getType())){
                    dismissAllowingStateLoss();
                    if (leaveRoomListener != null) leaveRoomListener.suspendHint();

                }else if ("violationPrompt".equals(mData.get(position).getType())){
                    dismissAllowingStateLoss();
                    if (leaveRoomListener != null) leaveRoomListener.violationPrompt();
                }
            }
        });
        mRecycler.setAdapter(mAdapter);
    }

    private void share() {
        if (mShareBean == null || TextUtils.isEmpty(mShareBean.getUrl())) return;
        UMWeb web = new UMWeb(mShareBean.getUrl());
        web.setTitle(TextUtils.isEmpty(mShareBean.getTitle()) ? HnAppConfigUtil.getAppName() : mShareBean.getTitle());
        web.setDescription(mShareBean.getContent());
        if (TextUtils.isEmpty(mShareBean.getImage())) {
            web.setThumb(new UMImage(mActivity, R.drawable.logo));
        } else {
            web.setThumb(new UMImage(mActivity, mShareBean.getImage()));
        }
        mShareAction.withMedia(web)
                .setPlatform(platform)
                .setCallback(umShareListener).share();
        dismissAllowingStateLoss();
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
        }
    };

    @Override
    public void show(FragmentManager manager, String aa) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "shareAndOther");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }

    public interface OnLeaveRoomListener {
        void sealRoom();
        void endLive();

        void exitRoom();
        void suspendHint();
        void violationPrompt();
    }

    private OnLeaveRoomListener leaveRoomListener;

    public HnLiveRoomShareAndOtherDialog setOnLeaveRoomListener(OnLeaveRoomListener listener) {
        this.leaveRoomListener = listener;
        return dialog;
    }


    //'qq', 'wx', 'wx_f', 'wb', 'qzone'
    private void shareSuccess(SHARE_MEDIA shareMedia) {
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
}

