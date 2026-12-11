package com.yuyin.live.ui.community.dialog;

import android.content.DialogInterface;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.base.adapter.OnItemClickListener;
import com.hn.library.dialog.BaseFullBottomSheetFragment;
import com.hn.library.dialog.CommDialog;
import com.hn.library.recycler.FlowLayoutManager;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnSystemUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.view.edit.HnEditText;
import com.hn.library.recycler.HnMeaRecyclerView;
import com.hn.library.recycler.HnSpacesFlowDecoration;
import com.jakewharton.rxbinding2.widget.RxTextView;
import com.reslibrarytwo.model.HnCommunityTipModel;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnCommunityBiz;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;

public class HnCommunityTipDialog extends BaseFullBottomSheetFragment implements BaseRequestStateListener {
    private final String TIP_History = "3";
    private final String TIP_Recommed = "0";
    private final String TIP_More = "1";
    private final String TIP_All = "2";

    @BindView(R.id.mEtSearch)
    HnEditText mEtSearch;
    @BindView(R.id.mTvSelectTip)
    TextView mTvSelectTip;
    @BindView(R.id.mRecyclerSelect)
    HnMeaRecyclerView mRecyclerSelect;
    @BindView(R.id.mTvHistoryTip)
    RelativeLayout mTvHistoryTip;
    @BindView(R.id.mRecyclerHistory)
    HnMeaRecyclerView mRecyclerHistory;
    @BindView(R.id.mTvRecommTip)
    TextView mTvRecommTip;
    @BindView(R.id.mRecyclerRecomm)
    HnMeaRecyclerView mRecyclerRecomm;
    @BindView(R.id.mTvMoreTip)
    TextView mTvMoreTip;
    @BindView(R.id.mRecyclerMore)
    HnMeaRecyclerView mRecyclerMore;
    @BindView(R.id.mRecyclerCreate)
    HnMeaRecyclerView mRecyclerCreate;
    @BindView(R.id.mTvCreateTip)
    TextView mTvCreateTip;
    private Unbinder mUnbinder;
    private String mSearchKey;

    private List<String> mSelectData = new ArrayList<>();
    private List<String> mHistoryData = new ArrayList<>();
    private List<String> mRecommData = new ArrayList<>();
    private List<String> mMoreData = new ArrayList<>();
    private List<String> mCreateData = new ArrayList<>();

    private CommRecyclerAdapter mSelectAdapter, mHistoryAdapter, mRecommAdapter, mMoreAdapter, mCreateAdapter;

    private boolean mAddTip=false;
    private HnCommunityBiz mCommunityBiz;

    public static HnCommunityTipDialog getInstance(ArrayList<String> mTipData) {
        HnCommunityTipDialog dialog = new HnCommunityTipDialog();
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("data", mTipData);
        dialog.setArguments(bundle);
        return dialog;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.dialog_community_tip, container, false);
        mUnbinder = ButterKnife.bind(this, view);
        setTopOffset(300);
        mCommunityBiz = new HnCommunityBiz((BaseActivity) getActivity());
        mCommunityBiz.setBaseRequestStateListener(this);
        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        mSelectData.clear();
        if(getArguments().getStringArrayList("data")!=null){
            mSelectData.addAll(getArguments().getStringArrayList("data"));
        }

        mEtSearch.setOnEditorActionListener((v, actionId, event) -> {
                    if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                        HnSystemUtils.hideSoftInput(mEtSearch);
                        mSearchKey = mEtSearch.getText().toString().trim();
                        if (TextUtils.isEmpty(mSearchKey)) {
                            HnToastUtils.showToastShort(HnUiUtils.getString(R.string.search_tip_hint));
                        } else {
                            mCommunityBiz.getCommunityTip(TIP_All, mSearchKey);
                        }
                        return true;
                    }
                    return false;
                }

        );
        RxTextView.textChanges(mEtSearch)
                .debounce(300, TimeUnit.MILLISECONDS)
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(new Consumer<CharSequence>() {
                    @Override
                    public void accept(CharSequence charSequence) throws Exception {
                        if (TextUtils.isEmpty(charSequence)) {
                            setHistoryVisibility(true);
                            setRecommVisibility(true);
                            setMoreVisibility(false);
                            mCreateData.clear();
                            mCreateAdapter.notifyDataSetChanged();
                            setCreateVisibility();
                        }else {
                            mSearchKey = charSequence.toString().trim();
                            mCommunityBiz.getCommunityTip(TIP_All, mSearchKey);
                        }
                    }
                });


        mEtSearch.setFilters(new InputFilter[]{new InputFilter() {
            @Override
            public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {
                for (int i = start; i < end; i++) {
                    if (!Character.isLetterOrDigit(source.charAt(i))
                                  /*  && !Character.toString(source.charAt(i)) .equals("_")
                                    && !Character.toString(source.charAt(i)) .equals("-")*/) {
                        return "";
                    }
                }
                return null;
            }
        }
        });
        initAdapter();
        initListener();

        setSelectVisibility();
        mCommunityBiz.getCommunityTip(TIP_History, null);
        mCommunityBiz.getCommunityTip(TIP_Recommed, null);
    }

    private void initListener() {
        mHistoryAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                if (position >= mHistoryData.size() || position < 0) return;
                if (mSelectData.size() >= 3) {
                    HnToastUtils.showCenterToast(HnUiUtils.getString(R.string.max_select_three_tip));
                    return;
                }
                if (mSelectData.contains(mHistoryData.get(position))) {
                    return;
                } else {
                    mSelectData.add(mHistoryData.get(position));
                    mSelectAdapter.notifyDataSetChanged();
                    mHistoryAdapter.notifyDataSetChanged();
                    mRecommAdapter.notifyDataSetChanged();
                }
                setSelectVisibility();
            }
        });
        mRecommAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                if (position >= mRecommData.size() || position < 0) return;
                if (mSelectData.size() >= 3) {
                    HnToastUtils.showCenterToast(HnUiUtils.getString(R.string.max_select_three_tip));
                    return;
                }
                if (mSelectData.contains(mRecommData.get(position))) {
                    return;
                } else {
                    mSelectData.add(mRecommData.get(position));
                    mSelectAdapter.notifyDataSetChanged();
                    mHistoryAdapter.notifyDataSetChanged();
                    mRecommAdapter.notifyDataSetChanged();
                }
                setSelectVisibility();
            }
        });
        mMoreAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                if (position >= mMoreData.size() || position < 0) return;
                if (mSelectData.size() >= 3) {
                    HnToastUtils.showCenterToast(HnUiUtils.getString(R.string.max_select_three_tip));
                    return;
                }
                if (mSelectData.contains(mMoreData.get(position))) {
                    return;
                } else {
                    mSelectData.add(mMoreData.get(position));
                    mSelectAdapter.notifyDataSetChanged();
                    mHistoryAdapter.notifyDataSetChanged();
                    mRecommAdapter.notifyDataSetChanged();
                }
                setSelectVisibility();
            }
        });
        mCreateAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                if (position >= mCreateData.size() || position < 0) return;
                mCommunityBiz.addCommunityTip(mCreateData.get(position));
            }
        });
    }

    private void initAdapter() {
        mSelectAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mSelectData.size()) return;
                holder.setTextViewText(R.id.mTvSelectTip, "#" + mSelectData.get(position));
                holder.getView(R.id.mIvSelectTipClose).setVisibility(View.VISIBLE);
                holder.getView(R.id.mTvSelectTip).setSelected(true);
                holder.getView(R.id.mIvSelectTipClose).setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        mSelectData.remove(position);
                        mSelectAdapter.notifyDataSetChanged();
                        mHistoryAdapter.notifyDataSetChanged();
                        mMoreAdapter.notifyDataSetChanged();
                        mRecommAdapter.notifyDataSetChanged();

                        if (mSelectData.size() == 0) {
                            mTvSelectTip.setVisibility(View.GONE);
                            mRecyclerSelect.setVisibility(View.GONE);
                        }
                    }
                });
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_community_publish_tip;
            }

            @Override
            public int getItemCount() {
                return mSelectData.size();
            }
        };
        mRecyclerSelect.addItemDecoration(new HnSpacesFlowDecoration(HnDimenUtil.dp2px(getActivity(), 12), HnDimenUtil.dp2px(getActivity(), 16)));
        mRecyclerSelect.setLayoutManager(new FlowLayoutManager());
        mRecyclerSelect.setAdapter(mSelectAdapter);
        mRecyclerSelect.setHasFixedSize(true);

        mHistoryAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mHistoryData.size()) return;
                holder.setTextViewText(R.id.mTvSelectTip, "#" + mHistoryData.get(position));
                if (mSelectData.contains(mHistoryData.get(position))) {
                    holder.getView(R.id.mTvSelectTip).setSelected(true);
                } else {
                    holder.getView(R.id.mTvSelectTip).setSelected(false);
                }
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_community_publish_tip;
            }

            @Override
            public int getItemCount() {
                return mHistoryData.size();
            }
        };
        mRecyclerHistory.addItemDecoration(new HnSpacesFlowDecoration(HnDimenUtil.dp2px(getActivity(), 12), HnDimenUtil.dp2px(getActivity(), 16)));
        mRecyclerHistory.setLayoutManager(new FlowLayoutManager());
        mRecyclerHistory.setAdapter(mHistoryAdapter);
        mRecyclerHistory.setHasFixedSize(true);

        mRecommAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mRecommData.size()) return;
                holder.setTextViewText(R.id.mTvSelectTip, "#" + mRecommData.get(position));
                if (mSelectData.contains(mRecommData.get(position))) {
                    holder.getView(R.id.mTvSelectTip).setSelected(true);
                } else {
                    holder.getView(R.id.mTvSelectTip).setSelected(false);
                }
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_community_publish_tip;
            }

            @Override
            public int getItemCount() {
                return mRecommData.size();
            }
        };
        mRecyclerRecomm.addItemDecoration(new HnSpacesFlowDecoration(HnDimenUtil.dp2px(getActivity(), 12), HnDimenUtil.dp2px(getActivity(), 16)));
        mRecyclerRecomm.setLayoutManager(new FlowLayoutManager());
        mRecyclerRecomm.setAdapter(mRecommAdapter);
        mRecyclerRecomm.setHasFixedSize(true);

        mMoreAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mMoreData.size()) return;
                holder.setTextViewText(R.id.mTvSelectTip, "#" + mMoreData.get(position));
                if (mSelectData.contains(mMoreData.get(position))) {
                    holder.getView(R.id.mTvSelectTip).setSelected(true);
                } else {
                    holder.getView(R.id.mTvSelectTip).setSelected(false);
                }
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_community_publish_tip;
            }

            @Override
            public int getItemCount() {
                return mMoreData.size();
            }
        };
        mRecyclerMore.addItemDecoration(new HnSpacesFlowDecoration(HnDimenUtil.dp2px(getActivity(), 12), HnDimenUtil.dp2px(getActivity(), 16)));
        mRecyclerMore.setLayoutManager(new FlowLayoutManager());
        mRecyclerMore.setAdapter(mMoreAdapter);
        mRecyclerMore.setHasFixedSize(true);


        mCreateAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mCreateData.size()) return;
                holder.setTextViewText(R.id.mTvSelectTip, "#" + mCreateData.get(position));
                holder.getView(R.id.mTvSelectTip).setSelected(true);

            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_community_publish_tip;
            }

            @Override
            public int getItemCount() {
                return mCreateData.size();
            }
        };
        mRecyclerCreate.addItemDecoration(new HnSpacesFlowDecoration(HnDimenUtil.dp2px(getActivity(), 12), HnDimenUtil.dp2px(getActivity(), 16)));
        mRecyclerCreate.setLayoutManager(new FlowLayoutManager());
        mRecyclerCreate.setAdapter(mCreateAdapter);
        mRecyclerCreate.setHasFixedSize(true);

    }


    private OnSuccessClickListener mListener;

    public HnCommunityTipDialog setOnSuccessClickListener(OnSuccessClickListener listener) {
        this.mListener = listener;
        return this;
    }

    @OnClick({R.id.mIvClose, R.id.mTvAdd,R.id.mIvDeleteHistory})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mIvDeleteHistory:
                CommDialog.newInstance(getActivity()).setClickListen(new CommDialog.TwoSelDialog() {
                    @Override
                    public void leftClick() {

                    }

                    @Override
                    public void rightClick() {
                        mCommunityBiz.deleteCommunityTip();
                    }
                }).setContent("是否删除历史标签").showDialog();

                break;
            case R.id.mIvClose:
                dismissAllowingStateLoss();
                break;
            case R.id.mTvAdd:
                mAddTip=true;
                dismissAllowingStateLoss();
                break;
        }

    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        super.onDismiss(dialog);
        if (mListener != null) mListener.sureClick(mAddTip?mSelectData:null);
    }

    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (getActivity() == null || mCommunityBiz == null) return;
        if (mCommunityBiz.Commnunity_Tip.equals(type)) {
            HnCommunityTipModel model = (HnCommunityTipModel) obj;
            switch (response) {
                case TIP_History:
                    if (model.getD().getList() == null || model.getD().getList().size() == 0) {
                        setHistoryVisibility(false);
                    } else {
                        mHistoryData.clear();
                        mHistoryData.addAll(model.getD().getList());
                        mHistoryAdapter.notifyDataSetChanged();
                        setHistoryVisibility(true);
                    }
                    break;
                case TIP_Recommed:
                    if (model.getD().getList() == null || model.getD().getList().size() == 0) {
                        setRecommVisibility(false);
                    } else {
                        mRecommData.clear();
                        mRecommData.addAll(model.getD().getList());
                        mRecommAdapter.notifyDataSetChanged();
                        setRecommVisibility(true);
                    }
                    break;
                case TIP_All:
                    setRecommVisibility(false);
                    setHistoryVisibility(false);
                    mMoreData.clear();
                    if (model.getD().getList() == null || model.getD().getList().size() == 0) {
                        setMoreVisibility(false);
                    } else {
                        mMoreData.addAll(model.getD().getList());
                        setMoreVisibility(true);
                    }
                    mMoreAdapter.notifyDataSetChanged();
                    mCreateData.clear();
                    if (!mMoreData.contains(mSearchKey)) {
                        mCreateData.add(mSearchKey);
                        mCreateAdapter.notifyDataSetChanged();
                    }
                    setCreateVisibility();
                    break;
            }
        } else if (mCommunityBiz.Commnunity_Add_Tip.equals(type)) {
            mCreateData.remove(response);
            mCreateAdapter.notifyDataSetChanged();
            setCreateVisibility();

            if (mSelectData.size() < 3) {
                mSelectData.add(response);
                mSelectAdapter.notifyDataSetChanged();
                setSelectVisibility();
                mHistoryAdapter.notifyDataSetChanged();
                mRecommAdapter.notifyDataSetChanged();
                mMoreAdapter.notifyDataSetChanged();
            }
            HnToastUtils.showCenterToast("创建成功");
        }else if(mCommunityBiz.Commnunity_Delete_Tip.equals(type)){
            mHistoryData.clear();
            mHistoryAdapter.notifyDataSetChanged();
            setHistoryVisibility(false);
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (getActivity() == null || mCommunityBiz == null) return;
        if (mCommunityBiz.Commnunity_Tip.equals(type)) {
            switch (type) {
                case TIP_History:
                    setHistoryVisibility(false);
                    break;
                case TIP_Recommed:
                    setRecommVisibility(false);
                    break;
                case TIP_All:
                    setMoreVisibility(false);
                    break;
            }
            HnToastUtils.showCenterToast(msg);
        } else if (mCommunityBiz.Commnunity_Add_Tip.equals(type)) {
            HnToastUtils.showCenterToast(msg);
        }else {
            HnToastUtils.showCenterToast(msg);
        }
    }

    private void setHistoryVisibility(boolean visibility) {
        if(mTvHistoryTip==null)return;
        if (visibility && mHistoryData.size() == 0) {
            visibility = false;
        }
        mTvHistoryTip.setVisibility(visibility ? View.VISIBLE : View.GONE);
        mRecyclerHistory.setVisibility(visibility ? View.VISIBLE : View.GONE);
    }

    private void setRecommVisibility(boolean visibility) {
        if(mTvRecommTip==null)return;
        if (visibility && mRecommData.size() == 0) {
            visibility = false;
        }
        mTvRecommTip.setVisibility(visibility ? View.VISIBLE : View.GONE);
        mRecyclerRecomm.setVisibility(visibility ? View.VISIBLE : View.GONE);
    }

    private void setSelectVisibility() {
        if(mTvSelectTip==null)return;
        mTvSelectTip.setVisibility(mSelectData.size() > 0 ? View.VISIBLE : View.GONE);
        mRecyclerSelect.setVisibility(mSelectData.size() > 0 ? View.VISIBLE : View.GONE);
    }

    private void setMoreVisibility(boolean visibility) {
        if(mTvMoreTip==null)return;
        mTvMoreTip.setVisibility(visibility ? View.VISIBLE : View.GONE);
        mRecyclerMore.setVisibility(visibility ? View.VISIBLE : View.GONE);
    }

    private void setCreateVisibility() {
        if(mTvCreateTip==null)return;
        mTvCreateTip.setVisibility(mCreateData.size() > 0 ? View.VISIBLE : View.GONE);
        mRecyclerCreate.setVisibility(mCreateData.size() > 0 ? View.VISIBLE : View.GONE);
    }

    public interface OnSuccessClickListener {
        void sureClick(List<String> data);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (mUnbinder != null) mUnbinder.unbind();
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



}


