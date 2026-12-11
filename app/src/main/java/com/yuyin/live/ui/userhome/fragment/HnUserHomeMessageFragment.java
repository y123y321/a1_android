package com.yuyin.live.ui.userhome.fragment;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.DateUtils;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.roundbutton.RoundButton;
import com.lzy.okgo.OkGo;
import com.rance.chatui.util.MediaManager;
import com.reslibrarytwo.bean.HnGiftSendSucceccBean;
import com.reslibrarytwo.event.HnGiftEvent;
import com.reslibrarytwo.model.HnCommunityListModel;
import com.reslibrarytwo.model.HnCommunityPopModel;
import com.reslibrarytwo.model.HnUserMessageDetailModel;
import com.videolibrary.jzvd.Jzvd;
import com.yuyin.live.R;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.userhome.activity.HnUserHomeCommunityActivity;
import com.yuyin.live.ui.userhome.activity.HnUserHomeVoiceActivity;
import com.yuyin.live.ui.community.adapter.HnCommunityUserHomeAdapter;
import com.yuyin.live.ui.community.adapter.HnCommunityUserHomeVoiceAdapter;
import com.yuyin.live.base.fragment.BaseScollFragment;
import com.yuyin.live.biz.HnCommunityBiz;
import com.yuyin.live.ui.community.dialog.HnCommunityFunDialog;
import com.yuyin.live.ui.gift.dialog.HnGiftDialog;
import com.yuyin.live.ui.gift.HnOnSendGiftListener;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;


/**
 * 个人首页资料
 */
public class HnUserHomeMessageFragment extends BaseScollFragment implements BaseRequestStateListener {



    @BindView(R.id.mRecyclerVoice)
    RecyclerView mRecyclerVoice;
    @BindView(R.id.mRecyclerImage)
    RecyclerView mRecyclerImage;


    @BindView(R.id.mScrollView)
    ScrollView mScrollView;


    @BindView(R.id.mTvUserAge)
    RoundButton mTvUserAge;
    @BindView(R.id.mTvUserStar)
    RoundButton mTvUserStar;
    @BindView(R.id.mTvUserJob)
    RoundButton mTvUserJob;
    @BindView(R.id.mTvUserLove)
    RoundButton mTvUserLove;
    @BindView(R.id.mTvImage)
    TextView mTvImage;
    @BindView(R.id.mTvVoice)
    TextView mTvVoice;

    @BindView(R.id.empty_img)
    FrescoImageView empty_img;
    @BindView(R.id.mTvEmpty)
    LinearLayout mTvEmpty;


    private String mUserUid;
    private List<HnCommunityListModel.DBean.ItemsBean> mVoiceData = new ArrayList<>();
    private List<HnCommunityListModel.DBean.ItemsBean> mImageData = new ArrayList<>();
    private HnCommunityUserHomeVoiceAdapter mVoiceAdapter;
    private HnCommunityUserHomeAdapter mImageAdapter;
    private View mEmptyLayout;

    private HnCommunityBiz mCommunityBiz;
    private String mImageNum="0",mVoiceNum="0";

    private HnUserMessageDetailModel.DBean mUserInfo;


    public static HnUserHomeMessageFragment newInstance(String uid) {
        HnUserHomeMessageFragment fragment = new HnUserHomeMessageFragment();
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_userhome_message;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if(!EventBus.getDefault().isRegistered(this)){
            EventBus.getDefault().register(this);
        }
        mUserUid = getArguments().getString("id");
        mCommunityBiz = new HnCommunityBiz(mActivity);
        mCommunityBiz.setBaseRequestStateListener(this);

        initGiftAdapter();
    }

    private void initGiftAdapter() {
        mRecyclerVoice.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false){
            @Override
            public boolean canScrollVertically() {
                return false;
            }
        });
        mRecyclerVoice.setHasFixedSize(true);
        mRecyclerVoice.setNestedScrollingEnabled(false);
        mVoiceAdapter = new HnCommunityUserHomeVoiceAdapter(mVoiceData);
        mRecyclerVoice.setAdapter(mVoiceAdapter);


        mImageAdapter = new HnCommunityUserHomeAdapter(mImageData);
        mRecyclerImage.setHasFixedSize(true);
        mRecyclerImage.setNestedScrollingEnabled(false);
        mRecyclerImage.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false){
            @Override
            public boolean canScrollVertically() {
                return false;
            }
        });
        mRecyclerImage.setAdapter(mImageAdapter);

        if(mTvVoice!=null)  mTvVoice.setText("声控 ("+mVoiceNum+")");
        if(mTvImage!=null)  mTvImage.setText("图文动态 ("+mImageNum+")");

        mTvVoice.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                HnUserHomeVoiceActivity.luncher(mActivity,mUserUid,getArguments().getString("type"));
            }
        });
        mTvImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                HnUserHomeCommunityActivity.luncher(mActivity,mUserUid,getArguments().getString("type"));
            }
        });

        /**空数据*/
        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, (ViewGroup) mRecyclerVoice.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText(HnUiUtils.getString(R.string.now_no_data));
        mLoadLayout.setStatus(HnLoadingLayout.Empty);

        mVoiceAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (position >= mVoiceData.size()) return;
                if (view.getId() == R.id.mTvZanNum) {
                    if (TextUtils.isEmpty(mVoiceData.get(position).getPosts_like_id()) || "0".equals(mVoiceData.get(position).getPosts_like_id())) {
                        mCommunityBiz.setCommunityZan(mVoiceData.get(position).getShort_posts_id(), "Y", position);
                    } else {
                        mCommunityBiz.setCommunityZan(mVoiceData.get(position).getShort_posts_id(), "N", position);
                    }
                } else if (view.getId() == R.id.mTvReport) {
                    showPopWindow(mVoiceData.get(position).getShort_posts_id(), position, mVoiceData.get(position).getUser_id(), true);
                }
            }
        });

        mImageAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            @Override
            public void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> adapter, @NonNull View view, int position) {
                if (position >= mImageData.size()) return;
                if (view.getId() == R.id.mTvZanNum) {
                    if (TextUtils.isEmpty(mImageData.get(position).getPosts_like_id()) || "0".equals(mImageData.get(position).getPosts_like_id())) {
                        mCommunityBiz.setCommunityZan(mImageData.get(position).getShort_posts_id(), "Y", position);
                    } else {
                        mCommunityBiz.setCommunityZan(mImageData.get(position).getShort_posts_id(), "N", position);
                    }
                } else if (view.getId() == R.id.mTvReport) {
                    showPopWindow(mImageData.get(position).getShort_posts_id(), position, mImageData.get(position).getUser_id(), false);
                } else if (view.getId() == R.id.mTvGiftNum) {
                    HnGiftDialog.newInstance(mImageData.get(position).getShort_posts_id(), mImageData.get(position).getUser_id(),
                            mImageData.get(position).getUser_nickname(), mImageData.get(position).getUser_avatar(),
                            null, HnGiftDialog.SendUserCommunity, false)
                            .setOnSendGiftListener(new HnOnSendGiftListener() {
                                @Override
                                public void onSuccess(HnGiftSendSucceccBean bean) {
                                    if (getActivity() == null || mActivity == null) return;
                                    HnToastUtils.showCenterToast(HnUiUtils.getString(R.string.send_gift_success));
                                    if (position < mImageData.size()) {
                                        mImageData.get(position).setShort_posts_gift_num(mImageData.get(position).getShort_posts_gift_num() + 1);
                                        if (mImageAdapter != null)
                                            mImageAdapter.notifyItemChanged(position);
                                    }
                                }

                                @Override
                                public void onWall(String mRoomOrPostId, String mUserId, String mUserName, String mUserAvater, ArrayList<TtEnterRoomMessageModel.DBean.RoomSeatBean> mMicData, String mSendType, boolean mPublicChat, boolean mInRoom, HnGiftEvent mSelectGift) {

                                }
                            }).show(mActivity.getSupportFragmentManager(), "gift");
                }
            }
        });
    }



    @Override
    public void fetchData() {
        getCommunityData(1, mUserUid, false);
        try {
            if (getActivity() instanceof HnUserHomeActivity) {
                mUserInfo = ((HnUserHomeActivity) (getActivity())).getUserInfo();
            }

            if (mUserInfo != null && !TextUtils.isEmpty(mUserInfo.getUser_id()) && mUserInfo.getUser_id().equals(mUserUid)) {
                updataMessage();
            }
        } catch (Exception e) {
        }
    }


    @Override
    public void onResume() {
        super.onResume();
    }

    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (!isVisibleToUser) {
            pause();
        }
    }

    private void pause() {
        MediaManager.pause();
        HnLogUtils.logMediaPlayRelease(getClass().getSimpleName());
        MediaManager.release();
        Jzvd.releaseAllVideos();
        if (mVoiceAdapter != null) mVoiceAdapter.setPlayingStop();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void postNum( HnUserMessageDetailModel.DBean mUserBean){
        try{
            mVoiceNum=mUserBean.getUser_posts_voice_total();
            int imageNum=Integer.parseInt(mUserBean.getUser_posts_total())-Integer.parseInt(mUserBean.getUser_posts_voice_total());
            mImageNum=imageNum+"";
            if(mTvVoice!=null)  mTvVoice.setText("声控 ("+mUserBean.getUser_posts_voice_total()+")");
            if(mTvImage!=null)     mTvImage.setText("图文动态 ("+imageNum+")");

        }catch (Exception e){

        }
    }


    public void setUserInfo(HnUserMessageDetailModel.DBean mUserInfo) {
        if (mUserInfo != null) this.mUserInfo = mUserInfo;
        refreshComplete();
        updataMessage();
    }

    /**
     * 更新信息
     */
    private void updataMessage() {

        if (getActivity() == null || mUserInfo == null || getActivity().isDestroyed()) {
            return;
        }

        mTvUserAge.setText("" + DateUtils.getAge(mUserInfo.getUser_birth()) + "岁");
        mTvUserJob.setText((TextUtils.isEmpty(mUserInfo.getUser_profession()) ? "保密" : mUserInfo.getUser_profession()));
        mTvUserStar.setText((TextUtils.isEmpty(mUserInfo.getUser_constellation()) ? "保密" : mUserInfo.getUser_constellation()));
        mTvUserLove.setText((TextUtils.isEmpty(mUserInfo.getUser_city()) ? "保密" : mUserInfo.getUser_city()));
    }


    @Override
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Override
    public void onPause() {
        super.onPause();
        pause();
    }


    @Override
    public void onStop() {
        super.onStop();
        if (mActivity != null) mActivity.done();
    }

    @Override
    public void pullToRefresh() {
        fetchData();
    }

    @Override
    public void refreshComplete() {
        if (mActivity == null) return;
        if (this.getActivity() instanceof HnUserHomeActivity) {
            ((HnUserHomeActivity) (this.getActivity())).refreshComplete();
        }
    }

    @Override
    public void gotoTop() {
        super.gotoTop();
        if (getActivity() == null) return;
    }

    @Override
    public View getScrollableView() {
        return mScrollView;
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mActivity == null || mCommunityBiz == null) return;
        if (mCommunityBiz.Commnunity_Zan.equals(type)) {
            if (TextUtils.isEmpty(response)) return;
            boolean hava = false;
            for (int i = 0; i < mImageData.size(); i++) {
                if (response.equals(mImageData.get(i).getShort_posts_id())) {
                    hava = true;
                    if (TextUtils.isEmpty(mImageData.get(i).getPosts_like_id()) || "0".equals(mImageData.get(i).getPosts_like_id())) {
                        mImageData.get(i).setPosts_like_id(response);
                        mImageData.get(i).setShort_posts_like_num(mImageData.get(i).getShort_posts_like_num() + 1);
                    } else {
                        mImageData.get(i).setPosts_like_id(null);
                        mImageData.get(i).setShort_posts_like_num(mImageData.get(i).getShort_posts_like_num() - 1);
                    }
                    if (mImageAdapter != null) mImageAdapter.notifyItemChanged(i);
                }
            }
            if (!hava)
                for (int i = 0; i < mVoiceData.size(); i++) {
                    if (response.equals(mVoiceData.get(i).getShort_posts_id())) {
                        if (TextUtils.isEmpty(mVoiceData.get(i).getPosts_like_id()) || "0".equals(mVoiceData.get(i).getPosts_like_id())) {
                            mVoiceData.get(i).setPosts_like_id(response);
                            mVoiceData.get(i).setShort_posts_like_num(mVoiceData.get(i).getShort_posts_like_num() + 1);
                        } else {
                            mVoiceData.get(i).setPosts_like_id(null);
                            mVoiceData.get(i).setShort_posts_like_num(mVoiceData.get(i).getShort_posts_like_num() - 1);
                        }
                        if (mVoiceAdapter != null) mVoiceAdapter.notifyDataSetChanged();
                    }
                }

        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mActivity == null || mCommunityBiz == null) return;
        refreshComplete();
        if (mCommunityBiz.Commnunity_Zan.equals(type)) {
            HnToastUtils.showToastShort(msg);
        }
    }

    public void getCommunityData(int page, final String type, boolean voice) {
        HnHashMap param = new HnHashMap();
        param.put("page", page + "");
        param.put("pagesize", "3");
        param.put("position", type);
        param.put("user_voice_flg", voice ? "Y" : "N");
        OkGo.<HnCommunityListModel>post(NetConstant.setHttpUrl(HnUrl.USER_SHORTPOSTS_INDEX))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnCommunityListModel>() {
                    @Override
                    public void onRequestSuccess(HnCommunityListModel model, String response) {
                        if (getActivity() == null||mTvVoice==null) return;
                        if (voice) {
                            mVoiceData.clear();
                            mVoiceData.addAll(model.getD().getItems());

                            if (mVoiceData.size() == 0) {
                                mTvVoice.setVisibility(View.GONE);
                                mRecyclerVoice.setVisibility(View.GONE);
                            } else {
                                mTvVoice.setVisibility(View.VISIBLE);
                                mRecyclerVoice.setVisibility(View.VISIBLE);
                            }
                            mVoiceAdapter.notifyDataSetChanged();
                            setEmpty();
                        } else {
                            mImageData.clear();
                            mImageData.addAll(model.getD().getItems());

                            if (mImageData.size() == 0) {
                                mTvImage.setVisibility(View.GONE);
                                mRecyclerImage.setVisibility(View.GONE);
                            } else {
                                mTvImage.setVisibility(View.VISIBLE);
                                mRecyclerImage.setVisibility(View.VISIBLE);
                                mImageAdapter.notifyDataSetChanged();
                            }
                            getCommunityData(1, mUserUid, true);

                        }

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (getActivity() == null||mTvVoice==null) return;
                        if (voice) {
                            mTvVoice.setVisibility(View.GONE);
                            mRecyclerVoice.setVisibility(View.GONE);
                            setEmpty();
                        } else {
                            mTvImage.setVisibility(View.GONE);
                            mRecyclerImage.setVisibility(View.GONE);
                            getCommunityData(1, mUserUid, true);
                        }

                    }
                });

    }

    private void showPopWindow(String postId, int position, String userId, boolean voice) {


        String popType;
        if (TextUtils.isEmpty(userId) || !userId.equals(HnUserControl.getInstance().getUserInfo().getUser_id())) {
            popType = HnCommunityPopModel.CommunityListAndDetail;
        } else {
            popType = HnCommunityPopModel.CommunityMine;
        }

        HnCommunityFunDialog.newInstance(popType, userId, postId, position, false).setOnItemClickListener(new HnCommunityFunDialog.OnItemClickListener() {
            @Override
            public void itemClick(int type, String postId, int mPostItemPosition) {
                if (mActivity == null) return;
                if (HnCommunityPopModel.DELETE == type) {
                    mActivity.setTipDialog("删除成功", HnTipDialog.Builder.ICON_TYPE_SUCCESS);
                    if (voice) {
                        if (mPostItemPosition >= mVoiceData.size() || mPostItemPosition < 0) return;
                        mVoiceData.remove(mPostItemPosition);
                        if (mVoiceAdapter != null)
                            mVoiceAdapter.notifyItemRemoved(mPostItemPosition);
                        if (mVoiceData.size() == 0) {
                            mTvVoice.setVisibility(View.GONE);
                            mRecyclerVoice.setVisibility(View.GONE);
                        } else {
                            mTvVoice.setVisibility(View.VISIBLE);
                            mRecyclerVoice.setVisibility(View.VISIBLE);
                        }

                    } else {
                        if (mPostItemPosition >= mImageData.size() || mPostItemPosition < 0) return;
                        mImageData.remove(mPostItemPosition);
                        if (mImageAdapter != null)
                            mImageAdapter.notifyItemRemoved(mPostItemPosition);
                        if (mImageData.size() == 0) {
                            mTvImage.setVisibility(View.GONE);
                            mRecyclerImage.setVisibility(View.GONE);
                        } else {
                            mTvImage.setVisibility(View.VISIBLE);
                            mRecyclerImage.setVisibility(View.VISIBLE);
                        }
                    }

                    setEmpty();

                }
            }
        }).show(getChildFragmentManager(), "communityFun");

    }

    private void setEmpty(){
        if(mTvEmpty==null || mActivity == null)return;
        if(mImageData.size()==0&&mVoiceData.size()==0){
            mTvEmpty.setVisibility(View.VISIBLE);
            FrescoExtKt.setControllerDefRes(empty_img,R.drawable.icon_def_empty);
        }else {
            mTvEmpty.setVisibility(View.GONE);
        }
    }


}
