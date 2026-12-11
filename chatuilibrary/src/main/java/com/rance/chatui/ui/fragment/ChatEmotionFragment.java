package com.rance.chatui.ui.fragment;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.hn.library.base.BaseFragment;
import com.hn.library.base.HnViewPagerBaseFragment;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.base.adapter.OnItemClickListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.lzy.okgo.OkGo;
import com.orhanobut.hawk.Hawk;
import com.rance.chatui.R;
import com.rance.chatui.enity.EmojiCateEnity;
import com.reslibrarytwo.bean.HnTabCateBean;

import java.util.ArrayList;
import java.util.List;

/**
 * 作者：Rance on 2016/12/13 16:01
 * 邮箱：rance935@163.com
 */
public class ChatEmotionFragment extends BaseFragment {
    private ViewPager mViewPager;
    private RecyclerView mRecyclerTab;
    private HnLoadingLayout mLoadingLayout;

    public static final String Emotion_Cache_Data = "Emotion_Cache_Data";
    public static final String Emotion_Cache_Data_Item = "Emotion_Cache_Data_Item_";
    public static final String Emotion_Cache_Data_Time = "Emotion_Cache_Data_Time_";
    public static final String Emotion_Cache_Data_Item_Time = "Emotion_Cache_Data_Item_Time_";
    private boolean mGetServerData = false;
    private List<HnTabCateBean> mTabData = new ArrayList<>();
    private List<HnViewPagerBaseFragment> mFragments = new ArrayList<>();
    private CommRecyclerAdapter mAdapter;

    private int mCurrentPos = 0;
    private OnSendEmotionListener mOnSendEmotionListener;

    public static ChatEmotionFragment newInstance(boolean showLots) {
        ChatEmotionFragment fragment = new ChatEmotionFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean("showLots", showLots);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_chat_emotion_all;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mViewPager = mRootView.findViewById(R.id.mViewPager);
        mRecyclerTab = mRootView.findViewById(R.id.mRecyclerTab);
        mLoadingLayout = mRootView.findViewById(R.id.mLoadingLayout);
        mLoadingLayout.setLoadViewState(HnLoadingLayout.Loading, mLoadingLayout);
        initAdapter();
    }

    private void initAdapter() {
        mAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mTabData.size()) return;
                if (mTabData.get(position).getPos() != -1) {
                    FrescoExtKt.setControllerDefRes((FrescoImageView) holder.getView(R.id.mIvTab), mTabData.get(position).getPos());
                } else {
                    FrescoExtKt.setControllerDefUrl((FrescoImageView) holder.getView(R.id.mIvTab), mTabData.get(position).getName());
                }
                holder.getView(R.id.mViewBg).setSelected(mCurrentPos == position);
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_chat_emotion_tab;
            }

            @Override
            public int getItemCount() {
                return mTabData.size();
            }
        };
        mRecyclerTab.setLayoutManager(new HnLinearLayoutManager(getActivity(), LinearLayoutManager.HORIZONTAL, false));
        mRecyclerTab.setHasFixedSize(true);
        mRecyclerTab.setAdapter(mAdapter);
        mAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                if (position >= mTabData.size()) return;
                mCurrentPos = position;
                mViewPager.setCurrentItem(position);
            }
        });

        mViewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int i, float v, int i1) {

            }

            @Override
            public void onPageSelected(int i) {
                mCurrentPos = i;
                mAdapter.notifyDataSetChanged();
            }

            @Override
            public void onPageScrollStateChanged(int i) {

            }
        });
    }

    @Override
    protected void initData() {
        EmojiCateEnity.DBean bean = Hawk.get(Emotion_Cache_Data);
        long last_request_time = Hawk.get(Emotion_Cache_Data_Time,0L);
        if (bean == null || bean.getList() == null || bean.getList().size() < 1) {
            mGetServerData = true;
            getEmotionData();
        } else {
            mGetServerData = false;
            initTab(bean.getList());
            if (System.currentTimeMillis() - last_request_time > 60 * 60 * 1000){
                getEmotionData();
            }
        }

    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);


    }

    public void getEmotionData() {
        OkGo.<EmojiCateEnity>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_GETEXPRESSIONCATEGORY))
                .execute(new JsonCallback<EmojiCateEnity>() {
                    @Override
                    public void onRequestSuccess(EmojiCateEnity model, String response) {
                        if (model.getD().getList() != null) {
                            Hawk.put(Emotion_Cache_Data, model.getD());
                            Hawk.put(Emotion_Cache_Data_Time, System.currentTimeMillis());
                        }
                        if (mGetServerData){
                            initTab(model.getD().getList());
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (mGetServerData){
                            initTab(null);
                        }
                    }
                });
    }

    private void initTab(List<EmojiCateEnity.DBean.ListBean> bean) {
        if (getActivity() == null) return;
        if (mLoadingLayout != null)
            mLoadingLayout.setLoadViewState(HnLoadingLayout.Success, mLoadingLayout);
        if (mViewPager.getAdapter() != null) return;
        mTabData.clear();
        mFragments.clear();
        mTabData.add(new HnTabCateBean(R.drawable.emotion_weixiao, ""));
        mFragments.add(new ChatEmotionDefFragment());
        Bundle arguments = getArguments();
        if (arguments != null && arguments.getBoolean("showLots")) {
            mTabData.add(new HnTabCateBean(R.drawable.icon_emotion_lots, ""));
            mFragments.add(ChatEmotionDefFragment.newInstance(true));
        }

        if (bean != null && bean.size() > 0) {
            for (int i = 0; i < bean.size(); i++) {
                mTabData.add(new HnTabCateBean(-1, bean.get(i).getExpression_category_image()));
                mFragments.add(ChatEmotionItemFragment.newInstance(bean.get(i).getExpression_category_id()));
            }
        }
        mViewPager.setOffscreenPageLimit(mFragments.size());
        mViewPager.setAdapter(new FragmentPagerAdapter(getChildFragmentManager()) {
            @Override
            public Fragment getItem(int i) {
                return mFragments.get(i);
            }

            @Override
            public int getCount() {
                return mFragments.size();
            }
        });
        mViewPager.setCurrentItem(mCurrentPos);
    }

    public void setOnSendEmotionListener(OnSendEmotionListener onSendEmotionListener) {
        mOnSendEmotionListener = onSendEmotionListener;
    }

    public interface OnSendEmotionListener {
        void onSendEmotionMsg(String emotionUrl, String emotionId);
    }

    public void sendEmotion(String url, String id) {
        if (mOnSendEmotionListener != null) mOnSendEmotionListener.onSendEmotionMsg(url, id);
    }
}
