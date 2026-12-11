package com.yuyin.live.ui.chat.fragment;

import android.annotation.SuppressLint;
import android.os.Bundle;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.chad.library.adapter.base.listener.OnLoadMoreListener;
import com.google.gson.Gson;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.config.HnConstants;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.utils.HnColorfulNicknameUtil;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.refresh.PtrClassicFrameLayout;
import com.hn.library.refresh.PtrDefaultHandler;
import com.hn.library.refresh.PtrFrameLayout;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.CustomLoadMoreView;
import com.reslibrarytwo.event.EventBusBean;
import com.yuyin.live.R;
import com.yuyin.live.ui.chat.activity.HnChatPublicAndRichActivity;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.ui.chat.adapter.HnRichNewAdapter;
import com.yuyin.live.biz.HnMostRichBiz;
import com.yuyin.live.ui.chat.dialog.HnMostRichQuestionPop;
import com.yuyin.live.ui.chat.model.HnMostRichModel;
import com.yuyin.live.ui.chat.model.HnTopGiftModel;
import com.yuyin.live.room.activity.HnRoomEnterActivity;
import com.yuyin.live.track.HnTracking;
import com.yuyin.live.track.HnTrackingConstant;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 * 礼物头条
 */
public class HnRichFragment extends HnViewPagerBaseFragment implements BaseRequestStateListener {

    @BindView(R.id.ptr_refresh)
    PtrClassicFrameLayout mRefresh;
    @BindView(R.id.loading)
    HnLoadingLayout mLoadLayout;
    @BindView(R.id.rvNewRank)
    RecyclerView rvNewRank;

    @BindView(R.id.llRichRank)
    RelativeLayout llRichRank;
    @BindView(R.id.tvRichEmpty)
    TextView tvRichEmpty;
    @BindView(R.id.fivUserFrom)
    FrescoImageView fivUserFrom;
    @BindView(R.id.fivUserTo)
    FrescoImageView fivUserTo;
    @BindView(R.id.fivGiftSmall)
    FrescoImageView fivGiftSmall;
    @BindView(R.id.tvReceiveInfo)
    TextView tvReceiveInfo;
    @BindView(R.id.tvEatWatermelon)
    TextView tvEatWatermelon;
    @BindView(R.id.tvQuestion)
    TextView tvQuestion;

    private Gson mGson;

    private List<HnMostRichModel.DBean.ListBean> mList = new ArrayList<>();
    private HnRichNewAdapter mAdapter;

    private int mPage = 1;
    private HnMostRichBiz mBiz;

    private String mTopMsgId;
    private View mEmptyLayout;
    private HnMostRichModel.DBean.ListBean mCurrentModel;

    private HnMostRichQuestionPop mPopWindow;

    @Override
    public int getContentViewId() {
        return R.layout.fragment_rich;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        mBiz = new HnMostRichBiz();
        mBiz.setListener(this);

        if (tvQuestion != null) {
//            ExtKt.onClick(tvQuestion, 1000, textView -> {
//                showQuestionWindow(textView);
//                return null;
//            });
        }

        initEmptyView();
        initRefresh();
        initRv();
    }

    private void initEmptyView() {
        mEmptyLayout = LayoutInflater.from(mActivity).inflate(R.layout.empty_data_layout, (ViewGroup) rvNewRank.getParent(), false);
        HnLoadingLayout mLoadLayout = mEmptyLayout.findViewById(R.id.mLoading);
        mLoadLayout.setEmptyText("这片荒土什么也没有~");
        mLoadLayout.setStatus(HnLoadingLayout.Empty);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    private void initRefresh() {
        mRefresh.setMode(PtrFrameLayout.Mode.REFRESH);
        mRefresh.setPtrHandler(new PtrDefaultHandler() {
            @Override
            public void onRefreshBegin(PtrFrameLayout frame) {
                mPage = 1;
                getData();
            }
        });
        mLoadLayout.setOnReloadListener(v -> {
            mPage = 1;
            getData();
        });
        mLoadLayout.setStatus(HnLoadingLayout.Loading);
    }

    private void initRv() {
        rvNewRank.setHasFixedSize(true);
        rvNewRank.setLayoutManager(new HnLinearLayoutManager(mActivity, LinearLayoutManager.VERTICAL, false));

        mAdapter = new HnRichNewAdapter(mList);
        mAdapter.getLoadMoreModule().setLoadMoreView(new CustomLoadMoreView());
        mAdapter.getLoadMoreModule().setPreLoadNumber(6);
        mAdapter.getLoadMoreModule().setOnLoadMoreListener(new OnLoadMoreListener() {
            @Override
            public void onLoadMore() {
                mPage += 1;
                getData();
            }
        });
        mAdapter.setEmptyView(mEmptyLayout);
        rvNewRank.setAdapter(mAdapter);
    }

    private void getData(){
        mBiz.getLastRich(new BaseRequestStateListener() {
            @Override
            public void requesting() { }
            @Override
            public void requestSuccess(String type, String response, Object obj) {
                if (mActivity == null || mActivity.isFinishing() || !isAdded()) return;
                HnMostRichModel model = (HnMostRichModel) obj;
                updateMostRichRank(model);
                if (mActivity instanceof HnChatPublicAndRichActivity){

                }
                mBiz.getMostRichList(mPage,HnMostRichBiz.Constant_Most_Rich);
            }
            @Override
            public void requestFail(String type, int code, String msg) {
                if (mActivity == null || mActivity.isFinishing() || !isAdded()) return;
                mBiz.getMostRichList(mPage,HnMostRichBiz.Constant_Most_Rich);
                if (mActivity instanceof HnChatPublicAndRichActivity){
                    updateMostRichRank(null);
                }
            }
        });
    }

    @Override
    public void fetchData() {
        getData();
    }

    protected void refreshFinish() {
        if (mRefresh != null) {
            mRefresh.refreshComplete();
        }
    }

    private void loadMoreFinish(){
        if (mAdapter != null){
            mAdapter.getLoadMoreModule().loadMoreComplete();
        }
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (mBiz == null || getActivity() == null ) return;
        if (mBiz.Most_Rich_List.equals(type)){
            refreshFinish();
            loadMoreFinish();
            HnMostRichModel model = (HnMostRichModel) obj;

            if (model != null && model.getD() != null) {
                setMostRichRule(model.getD().getRule());
            }

            if (model == null || model.getD() == null || model.getD().getList() == null) return;
            if (mPage == 1){
                mList.clear();
            }
            //先去重
            int remove_time = 0;
            if (!TextUtils.isEmpty(mTopMsgId)){
                for (int i = model.getD().getList().size() - 1;i >= 0;i--){
                    HnMostRichModel.DBean.ListBean bean = model.getD().getList().get(i);
                    if (bean != null){
                        if (mTopMsgId.equals(bean.getGift_top_msg_id())){
                            model.getD().getList().remove(i);
                            remove_time++;
                            break;
                        }
                    }
                }
            }
            mList.addAll(model.getD().getList());
            if (mAdapter != null){
                mAdapter.notifyDataSetChanged();
            }
            HnUiUtils.setRefreshMode(mAdapter, mPage, 20 - remove_time, mList.size());
            if (mEmptyLayout != null && mLoadLayout != null){
                HnUiUtils.showEmptyView(mLoadLayout,mAdapter.getData().size(),mAdapter,mEmptyLayout);
            }
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (mBiz == null || getActivity() == null ) return;
        if (mBiz.Most_Rich_List.equals(type)){
            refreshFinish();
            loadMoreFinish();
            HnToastUtils.showCenterToast(msg);
            if (mEmptyLayout != null && mLoadLayout != null){
                HnUiUtils.showEmptyView(mLoadLayout,mAdapter.getData().size(),mAdapter,mEmptyLayout);
            }
        }
    }

    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (isVisibleToUser){
            pageResume();
        }else {
            pagePause();
        }
    }

    public void pageResume(){
        random = HnTracking.INSTANCE.getRandomStr();
        HnTracking.INSTANCE.onPageStart(HnTrackingConstant.Companion.getMESSAGE_MOST_RICH(),random);
    }

    public void pagePause(){
        HnTracking.INSTANCE.onPageEnd(HnTrackingConstant.Companion.getMESSAGE_MOST_RICH(),random);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void topGiftUpdate(EventBusBean event) {
        if (event == null) return;
        if (event.getObj() == null) return;
        if (HnConstants.GiftImMsg.GIFT_TOP_MSG_CHANGE.equals(event.getType())){
            if (mGson == null){
                mGson = new Gson();
            }
            HnTopGiftModel model = mGson.fromJson(event.getObj().toString(),HnTopGiftModel.class);
            if (model == null || model.getData() == null
                    || model.getData().getGet_user() == null
                    || model.getData().getSend_user() == null
                    || model.getData().getGift() == null){
                updateMostRichRank(null);
            }else {
                HnTopGiftModel.DataBean data = model.getData();
                HnMostRichModel.DBean.ListBean listBean = new HnMostRichModel.DBean.ListBean();
                listBean.setSend_user_avatar(data.getSend_user().getUser_avatar());
                listBean.setGet_user_avatar(data.getGet_user().getUser_avatar());
                listBean.setSend_user_nickname(data.getSend_user().getUser_nickname());
                listBean.setGet_user_nickname(data.getGet_user().getUser_nickname());
                listBean.setGift_name(data.getGift().getGift_name());
                listBean.setGift_logo(data.getGift().getGift_logo());
                listBean.setGift_number(data.getGift().getGift_number());
                listBean.setSend_user_id(data.getSend_user().getUser_id());
                listBean.setGet_user_id(data.getGet_user().getUser_id());
                listBean.setRoom_id(data.getRoom_id());
                listBean.setSend_gift_text(data.getSend_gift_text());

                List<HnMostRichModel.DBean.ListBean> list = new ArrayList<>();
                list.add(listBean);
                HnMostRichModel.DBean d = new HnMostRichModel.DBean();
                d.setList(list);
                HnMostRichModel res = new HnMostRichModel();
                res.setD(d);
                updateMostRichRank(res);
            }
        }
    }

    @SuppressLint("SetTextI18n")
    public void updateMostRichRank(HnMostRichModel model){
        if (mActivity== null || tvRichEmpty == null || llRichRank == null) return;
        if (model == null || model.getD() == null || model.getD().getList() == null || model.getD().getList().size() <= 0){
            tvRichEmpty.setVisibility(View.VISIBLE);
            tvEatWatermelon.setVisibility(View.GONE);
            llRichRank.setVisibility(View.GONE);
            tvEatWatermelon.setOnClickListener(null);
            fivUserFrom.setOnClickListener(null);
            fivUserTo.setOnClickListener(null);
            tvReceiveInfo.setText("");
            mCurrentModel = null;
        }else {
            HnMostRichModel.DBean.ListBean listBean = model.getD().getList().get(0);
            if (mCurrentModel == null){
                updateTopData(listBean);
            }else {
                if (!TextUtils.isEmpty(mCurrentModel.getGift_total_coin()) && !TextUtils.isEmpty(listBean.getGift_total_coin())){
                    int current_coin = Integer.parseInt(mCurrentModel.getGift_total_coin());
                    int now_coin = Integer.parseInt(listBean.getGift_total_coin());
                    if (now_coin > current_coin){
                        //顶掉
                        updateTopData(listBean);
                    }
                }
            }

        }
    }

    private void updateTopData(HnMostRichModel.DBean.ListBean bean){
        if (bean == null || mActivity == null || tvRichEmpty == null) return;
        tvRichEmpty.setVisibility(View.GONE);
        llRichRank.setVisibility(View.VISIBLE);
        tvEatWatermelon.setVisibility(View.VISIBLE);
        mTopMsgId = bean.getGift_top_msg_id();
        FrescoExtKt.setControllerDefUrlNoPlace(fivUserFrom,bean.getSend_user_avatar());
        FrescoExtKt.setControllerDefUrlNoPlace(fivUserTo,bean.getGet_user_avatar());
        CharSequence richText = bean.getSend_user_nickname() + "对" + bean.getGet_user_nickname() + bean.getSend_gift_text() + "，壕刷" + bean.getGift_name() + "x" + bean.getGift_number();
        richText = HnColorfulNicknameUtil.buildNicknameInText(richText, bean.getSend_user_nickname(), null);
        richText = HnColorfulNicknameUtil.buildNicknameInText(richText, bean.getGet_user_nickname(), null);
        tvReceiveInfo.setText(richText);
        FrescoExtKt.setControllerOriginal(fivGiftSmall,bean.getGift_logo());
        tvEatWatermelon.setOnClickListener(v -> {
            if (TextUtils.isEmpty(bean.getRoom_id())) {
                HnUserHomeActivity.luncher(getContext(), bean.getSend_user_id());
            } else {
                HnRoomEnterActivity.luncher(getContext(), bean.getRoom_id(), false, "", "");
            }
        });
        fivUserFrom.setOnClickListener(v -> HnUserHomeActivity.luncher(mActivity,bean.getSend_user_id()));
        fivUserTo.setOnClickListener(v -> HnUserHomeActivity.luncher(mActivity,bean.getGet_user_id()));
        mCurrentModel = bean;
    }

    private void showQuestionWindow(View view) {
        if (mActivity == null || mActivity.isFinishing()) {
            return;
        }
        if (mPopWindow == null) {
            mPopWindow = new HnMostRichQuestionPop(mActivity);
        }
        mPopWindow.showUp(view);
    }

    private void setMostRichRule(List<HnMostRichModel.DBean.RuleBean> list) {
        if (mActivity == null || mActivity.isFinishing()) {
            return;
        }
        if (list == null) return;
        if (mPopWindow == null) {
            mPopWindow = new HnMostRichQuestionPop(mActivity);
        }
        mPopWindow.setText(list);
    }
}
