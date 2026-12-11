package com.yuyin.live.ui.user.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.coorchice.library.SuperTextView;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.manager.HnAppManager;
import com.hn.library.statusbar.StatusBarCompat;
import com.hn.library.fresco.FrescoImageView;
import com.reslibrarytwo.bean.HnImKnighthoodUpgradBean;
import com.yuyin.live.R;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;

@Route(path = "/main/HnMineKnighthoodUpgradeActivity", group = "app")
public class HnMineKnighthoodUpgradeActivity extends AppCompatActivity {
    @BindView(R.id.mTvTitle)
    TextView mTvTitle;
    @BindView(R.id.mTvContent)
    TextView mTvContent;
    @BindView(R.id.mRecycler)
    RecyclerView mRecycler;
    @BindView(R.id.mIvLv)
    FrescoImageView mIvLv;
    @BindView(R.id.mTvFailure)
    TextView mTvFailure;
    @BindView(R.id.maxView)
    View maxView;

    private CommRecyclerAdapter mAdapter;
    private List<HnImKnighthoodUpgradBean.DataBean.RuleBean> mData = new ArrayList<>();

    private HnImKnighthoodUpgradBean.DataBean mBean;

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        HnAppManager.getInstance().addActivity(this);
        StatusBarCompat.translucentStatusBar(this, true);
        setContentView(R.layout.dialog_user_knighthood);
        ButterKnife.bind(this);

        mBean = getIntent().getParcelableExtra("msg");
        if (mBean == null) return;
        FrescoExtKt.setControllerDefUrl(mIvLv,mBean.getNobility_show_img());
        if(mBean.isFailure()){
            mTvTitle.setText(mBean.getNobility_name()+"特权已失效");
            mTvContent.setText("以下特权将暂不可使用");
            mTvFailure.setVisibility(View.VISIBLE);
        }else {
            mTvTitle.setText("恭喜你升级为"+mBean.getNobility_name());
            mTvContent.setText("获得以下特权");
            mTvFailure.setVisibility(View.GONE);
        }
        initAdapter();
        mTvTitle.postDelayed(runnable,5000);


    }
    private Runnable  runnable=new Runnable() {
        @Override
        public void run() {
            if (isFinishing()) return;
            finish();
        }
    };
    private void initAdapter() {
        mData.clear();
        if (mBean.getRule() != null) {
            mData.addAll(mBean.getRule());
        }
        maxView.setVisibility(mData.isEmpty() ? View.GONE : View.VISIBLE);
        mAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if(position>=mData.size())return;
                FrescoExtKt.setControllerDefUrl(holder.getView(R.id.mIvImg),mData.get(position).getNobility_rule_show_img());
                holder.setTextViewText(R.id.mTvName,mData.get(position).getNobility_rule_name());
                TextView mTvSubtitle = holder.getView(R.id.mTvSubtitle);
                if (TextUtils.isEmpty(mData.get(position).getNobility_rule_subtitle())) {
                    mTvSubtitle.setVisibility(View.GONE);
                } else {
                    mTvSubtitle.setVisibility(View.GONE);
                    mTvSubtitle.setText(mData.get(position).getNobility_rule_subtitle());
                }
//                SuperTextView mTvBg=holder.getView(R.id.mTvBg);
//                if(mBean.isFailure()){
//                    mTvBg.setStrokeColor(0xff6E6E6E);
//                }else {
//                    mTvBg.setStrokeColor(ContextCompat.getColor(HnMineKnighthoodUpgradeActivity.this,R.color.knighthood_color));
//                }
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_knighthood_upgrade;
            }

            @Override
            public int getItemCount() {
                return mData.size();
            }
        };
        if (mData.size() < 5) {
            mRecycler.setLayoutManager(new GridLayoutManager(this, 2));
        } else {
            mRecycler.setLayoutManager(new GridLayoutManager(this, 3));
        }
        mRecycler.setHasFixedSize(true);
        mRecycler.setAdapter(mAdapter);


    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        HnAppManager.getInstance().finishActivity(this);
    }

    @Override
    protected void onPause() {
        super.onPause();
        if(isFinishing()){
            if(runnable!=null&&mTvTitle!=null){
                mTvTitle.removeCallbacks(runnable);
            }
        }
    }

    @Override
    public void finish() {
        super.finish();
        this.overridePendingTransition(R.anim.fade_out_center, 0);
    }

    @OnClick({R.id.mIvClose, R.id.mLlClick, R.id.mRlClick})
    public void onViewClicked(View v) {
        switch (v.getId()) {
            case R.id.mIvClose:
            case R.id.mLlClick:
                finish();
                break;
            case R.id.mRlClick:
                break;
        }
    }
}
