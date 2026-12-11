package com.yuyin.live.ui.user.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;


import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.reslibrarytwo.bean.HnUserInfoSelectBean;
import com.reslibrarytwo.model.HnProfileSelectModel;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnEditBiz;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 */

public class HnEditInfoSelectActivity extends BaseActivity implements BaseRequestStateListener {
    public static final int MyJob = 1;//我的职业
    @BindView(R.id.mTvTitle)
    TextView mTvTitle;
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    private List<HnUserInfoSelectBean> mData = new ArrayList<>();
    private List<HnUserInfoSelectBean> mSelectData = new ArrayList<>();
    private List<String> mSelectContent = new ArrayList<>();

    private CommRecyclerAdapter mAdapter;
    private String mHaveContent;
    /**
     * 是否多选
     */
    private boolean isMultiple = false;
    private int mType;
    private String mSelectType;

    private HnEditBiz mEidtBiz;


    public static void luncher(Activity activity, int type, boolean isMultiple, String content) {
        activity.startActivityForResult(new Intent(activity, HnEditInfoSelectActivity.class)
                .putExtra("type", type).putExtra("isMultiple", isMultiple)
                .putExtra("content", content), type);
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_user_info_select;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        mEidtBiz = new HnEditBiz(this);
        mEidtBiz.setListener(this);
        mHaveContent = getIntent().getStringExtra("content");
        mType = getIntent().getIntExtra("type", 1);
        if (MyJob == mType) {
            mSelectType = "user_profession";
            setTitle("我的职业");
            mTvTitle.setText("请选择Ni的职业");
        }

        setShowBack(true);
        mSubtitle.setVisibility(View.VISIBLE);
        mSubtitle.setText(HnUiUtils.getString(R.string.save));
        mSubtitle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (mSelectData.size() < 1) {
                    HnToastUtils.showCenterToast( mTvTitle.getText().toString());
                    return;
                }
                save();
            }
        });
        isMultiple = getIntent().getBooleanExtra("isMultiple", false);


    }

    @Override
    public void getInitData() {
        mRecycler.setLayoutManager(new GridLayoutManager(this, 3));
        mRecycler.setHasFixedSize(true);
        mAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, final int position) {
                TextView mTvContent = holder.getView(R.id.mTvContent);
                mTvContent.setText(mData.get(position).getContent());
                mTvContent.setSelected(mData.get(position).isChoose());
                mTvContent.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        if (mData.get(position).isChoose()) {
                            if (isMultiple) {
                                mSelectData.remove(mData.get(position));
                            } else {
                                mSelectData.clear();
                            }
                            mData.get(position).setChoose(false);
                        } else {
                            if (isMultiple) {
                                if (mSelectData.size() < 3) {
                                    mSelectData.add(mData.get(position));
                                    mData.get(position).setChoose(true);
                                } else {
                                    HnToastUtils.showCenterToast( "最多只能选三个哦~");
                                }
                            } else {
                                for (int i = 0; i < mData.size(); i++) {
                                    mData.get(i).setChoose(false);
                                }
                                mSelectData.clear();
                                mSelectData.add(mData.get(position));
                                mData.get(position).setChoose(true);
                            }
                        }
                        notifyDataSetChanged();
                    }
                });
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_user_info_select;
            }

            @Override
            public int getItemCount() {
                return mData.size();
            }
        };
        mRecycler.setAdapter(mAdapter);

        mEidtBiz.editUserSelectProfile(mSelectType);
    }

    private void save() {
        if (MyJob == mType) {
            mEidtBiz.editUserJob(mSelectData.get(0).getContent());
        }
    }


    @Override
    public void requesting() {

    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (isFinishing()) return;

        if (mEidtBiz.ProfileSelect.equals(type)) {
            HnProfileSelectModel model = (HnProfileSelectModel) obj;
            if (model.getD() != null && !TextUtils.isEmpty(model.getD().getSelect())) {
                String[] split = model.getD().getSelect().split(",");
                mData.clear();
                for (int i = 0; i < split.length; i++) {
                    mData.add(new HnUserInfoSelectBean(split[i], false));
                }
                if (!TextUtils.isEmpty(mHaveContent)) {
                    String[] mHaveContentSplit = mHaveContent.split(",");
                    for (int i = 0; i < mHaveContentSplit.length; i++) {
                        for (int j = 0; j < mData.size(); j++) {
                            if (mHaveContentSplit[i].equals(mData.get(j).getContent())) {
                                mData.get(j).setChoose(true);
                                mSelectData.add(mData.get(j));
                            }
                        }
                    }
                }
                if (mAdapter != null) mAdapter.notifyDataSetChanged();
            }
        } else if (mEidtBiz.EditJob.equals(type)) {
            setTipDialog(HnUiUtils.getString(R.string.save_success), HnTipDialog.Builder.ICON_TYPE_SUCCESS, new OnTipDismissListener() {
                @Override
                public void onTipDisMiss() {
                    setResult(2, new Intent().putExtra("job", response));
                    finish();
                }
            });

        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (isFinishing()) return;
        setTipDialog(msg, HnTipDialog.Builder.ICON_TYPE_FAIL);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        mSelectContent.clear();
        mSelectData.clear();
        mData.clear();
    }
}
