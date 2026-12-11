package com.yuyin.live.ui.search.activity;

import android.app.Activity;
import android.os.Bundle;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.base.BaseActivity;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.base.adapter.OnItemClickListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.recycler.FlowLayoutManager;
import com.hn.library.utils.HnSystemUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.edit.HnEditText;
import com.hn.library.view.edit.HnSkinTextView;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.HnMusicRecommendModel;
import com.reslibrarytwo.model.HnSearchModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.web.HnWebActivity;
import com.yuyin.live.ui.community.activity.HnCommunityTipActivity;
import com.yuyin.live.ui.skill.activity.HnSkillUserFilterActivity;
import com.yuyin.live.ui.userhome.activity.HnUserHomeActivity;
import com.yuyin.live.biz.HnMusicBiz;
import com.yuyin.live.utils.HnHawkUtil;
import com.yuyin.live.room.activity.HnRoomEnterActivity;
import com.yuyin.live.track.HnTracking;
import com.yuyin.live.track.HnTrackingConstant;


import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;

public class HnSearchActivity extends BaseActivity {
    @BindView(R.id.mEtSearch)
    HnEditText mEtSearch;
    @BindView(R.id.mFlowTag)
    RecyclerView mFlowTag;
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mTvFind)
    TextView mTvFind;
    @BindView(R.id.mRlHistory)
    RelativeLayout mRlHistory;
    private List<String> mHistoryData = new ArrayList<>();
    private List<HnSearchModel.DBean.TagBean> mHotData = new ArrayList<>();
    private List<HnMusicRecommendModel.DBean.ListBean> mHotMusicData = new ArrayList<>();

    private String mSearchKey;
    private CommRecyclerAdapter mHotAdapter, mHistoryAdapter;
    private boolean mIsSong = false;



    public static void actionStart(Activity activity) {
        HnSearchResultActivity.luncher(activity, "");
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_search;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setShowTitleBar(false);
        setToolLineVisibility(false);
        mIsSong = getIntent().getBooleanExtra("isSong", false);
        initAdapter();
        mEtSearch.setHint(HnUiUtils.getString(mIsSong ? R.string.search_song_hint
                :R.string.search_hint));
        mEtSearch.setOnEditorActionListener((v, actionId, event) -> {
                    if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                        HnSystemUtils.hideSoftInput(mEtSearch);
                        mSearchKey = mEtSearch.getText().toString().trim();
                        if (TextUtils.isEmpty(mSearchKey)) {
                            HnToastUtils.showToastShort(HnUiUtils.getString(mIsSong ? R.string.search_song_hint : R.string.search_hint));
                        } else {
                            toSearch(mSearchKey);
                        }
                        return true;
                    }
                    return false;
                }

        );
    }

    private void initAdapter() {
        mHistoryAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mHistoryData.size()) return;
                holder.setTextViewText(R.id.mTvHistory, mHistoryData.get(position));
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_search_history;
            }

            @Override
            public int getItemCount() {
                return mHistoryData.size();
            }
        };
        mFlowTag.setAdapter(mHistoryAdapter);
        mFlowTag.setLayoutManager(new FlowLayoutManager());
        mHistoryAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                if (position >= mHistoryData.size()) return;
                toSearch(mHistoryData.get(position));
            }
        });

        mHotAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (mIsSong) {
                    if (position >= mHotMusicData.size()) return;
                    holder.setTextViewText(R.id.mTvHot, HnMusicBiz.TYPE_Music.equals(mHotMusicData.get(position).getMusic_recommend_category())?
                            mHotMusicData.get(position).getMusic_name(): mHotMusicData.get(position).getMusic_original_singer());
                    if (position < 2) {
                        ((HnSkinTextView) holder.getView(R.id.mTvHot)).setRightDrawable(R.drawable.icon_search_hot);
                    } else {
                        ((HnSkinTextView) holder.getView(R.id.mTvHot)).setRightDrawable(0);
                    }
                } else {
                    if (position >= mHotData.size()) return;
                    holder.setTextViewText(R.id.mTvHot, mHotData.get(position).getHot_recommend_content());
                    if (position < 2) {
                        ((HnSkinTextView) holder.getView(R.id.mTvHot)).setRightDrawable(R.drawable.icon_search_hot);
                    } else {
                        ((HnSkinTextView) holder.getView(R.id.mTvHot)).setRightDrawable(0);
                    }
                }
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_search_hot;
            }

            @Override
            public int getItemCount() {
                if (mIsSong) return mHotMusicData.size();
                return mHotData.size();
            }
        };
        mRecycler.setLayoutManager(new GridLayoutManager(this, 2));
        mRecycler.setHasFixedSize(true);
        mRecycler.setAdapter(mHotAdapter);
        mHotAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                if(mIsSong){
                    if (position >= mHotMusicData.size()) return;

                }else {
                    if (position >= mHotData.size()) return;
                    //user：用户，technician：陪玩，room：房间，tag：标签，h5：活动
                    if (TextUtils.isEmpty(mHotData.get(position).getHot_recommend_info())) {
                        toSearch(mHotData.get(position).getHot_recommend_content());
                        return;
                    }
                    switch (mHotData.get(position).getHot_recommend_type()) {
                        case "user":
                            HnUserHomeActivity.luncher(HnSearchActivity.this, mHotData.get(position).getHot_recommend_info());
                            break;
                        case "technician":
                            HnSkillUserFilterActivity.luncher(HnSearchActivity.this,
                                    mHotData.get(position).getHot_recommend_info(), mHotData.get(position).getHot_recommend_content());
                            break;
                        case "room":
                            HnRoomEnterActivity.luncher(HnSearchActivity.this, mHotData.get(position).getHot_recommend_info(),
                                    false, "0", null);
                            break;
                        case "tag":
                            HnCommunityTipActivity.luncher(HnSearchActivity.this, mHotData.get(position).getHot_recommend_info(), mHotData.get(position).getHot_recommend_content());
                            break;
                        case "h5":
                            HnWebActivity.luncher(HnSearchActivity.this,
                                    HnAppConfigUtil.getAppName(), mHotData.get(position).getHot_recommend_info(), HnWebActivity.Other);
                            break;
                        default:
                            toSearch(mHotData.get(position).getHot_recommend_content());
                            break;
                    }
                }

            }
        });
    }

    private void toSearch(String key) {
        mSearchKey = key;
        HnHawkUtil.insertStrList(mIsSong ? HnHawkUtil.SearchSongHistory : HnHawkUtil.SearchHistory, mSearchKey);
        if (mIsSong) {

        } else {
            HnSearchResultActivity.luncher(this, mSearchKey);
        }
    }

    @Override
    public void getInitData() {
        if(mIsSong){
            getSearchMusic();
        }else {
            getSearch();
        }
    }

    private void getHistoryData() {
        mHistoryData.clear();
        if (HnHawkUtil.get(mIsSong ? HnHawkUtil.SearchSongHistory : HnHawkUtil.SearchHistory) != null) {
            mHistoryData.addAll(HnHawkUtil.get(mIsSong ? HnHawkUtil.SearchSongHistory : HnHawkUtil.SearchHistory));
        }
        mHistoryAdapter.notifyDataSetChanged();
        mRlHistory.setVisibility(mHistoryData.size() == 0 ? View.GONE : View.VISIBLE);
    }

    @Override
    protected void onResume() {
        super.onResume();
        getHistoryData();
        random = HnTracking.INSTANCE.getRandomStr();
        HnTracking.INSTANCE.onPageStart(HnTrackingConstant.Companion.getHOME_SEARCH(),random);
    }

    @Override
    protected void onPause() {
        super.onPause();
        HnTracking.INSTANCE.onPageEnd(HnTrackingConstant.Companion.getHOME_SEARCH(),random);
    }

    @OnClick({R.id.mTvCancel, R.id.mIvDelete})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mIvDelete:
                HnHawkUtil.remove(mIsSong ? HnHawkUtil.SearchSongHistory : HnHawkUtil.SearchHistory);
                mHistoryData.clear();
                mHistoryAdapter.notifyDataSetChanged();
                mRlHistory.setVisibility(View.GONE);
                break;
            case R.id.mTvCancel:
                finish();
                break;
        }

    }

    private void getSearch() {
        OkGo.<HnSearchModel>post(NetConstant.setHttpUrl(HnUrl.APP_BASIC_SEARCH))
                .params("type", "5")
                .isMultipart(true)
                .execute(new JsonCallback<HnSearchModel>() {
                    @Override
                    public void onRequestSuccess(HnSearchModel model, String response) {
                        if (isFinishing()) return;
                        if (model.getD() != null && model.getD().getTag() != null) {
                            mHotData.clear();
                            mHotData.addAll(model.getD().getTag());
                        }
                        if (mHotAdapter != null) {
                            mHotAdapter.notifyDataSetChanged();
                        }
                        if (mHotData.size() == 0) {
                            mTvFind.setVisibility(View.GONE);
                        } else {
                            mTvFind.setVisibility(View.VISIBLE);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (isFinishing()) return;
                        HnToastUtils.showCenterToast(msg);
                        if (mHotData.size() == 0) {
                            mTvFind.setVisibility(View.GONE);
                        } else {
                            mTvFind.setVisibility(View.VISIBLE);
                        }
                    }
                });
    }

    private void getSearchMusic() {
        OkGo.<HnMusicRecommendModel>post(NetConstant.setHttpUrl(HnUrl.USER_MUSIC_RECOMMEND))
                .params("type", "5")
                .isMultipart(true)
                .execute(new JsonCallback<HnMusicRecommendModel>() {
                    @Override
                    public void onRequestSuccess(HnMusicRecommendModel model, String response) {
                        if (isFinishing()) return;
                        if (model.getD() != null && model.getD().getList() != null) {
                            mHotMusicData.clear();
                            mHotMusicData.addAll(model.getD().getList());
                        }
                        if (mHotAdapter != null) {
                            mHotAdapter.notifyDataSetChanged();
                        }
                        if (mHotMusicData.size() == 0) {
                            mTvFind.setVisibility(View.GONE);
                        } else {
                            mTvFind.setVisibility(View.VISIBLE);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (isFinishing()) return;
                        HnToastUtils.showCenterToast(msg);
                        if (mHotMusicData.size() == 0) {
                            mTvFind.setVisibility(View.GONE);
                        } else {
                            mTvFind.setVisibility(View.VISIBLE);
                        }
                    }
                });
    }

}
