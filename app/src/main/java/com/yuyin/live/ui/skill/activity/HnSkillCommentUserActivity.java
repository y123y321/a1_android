package com.yuyin.live.ui.skill.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.adapter.BaseViewHolder;
import com.hn.library.base.adapter.CommRecyclerAdapter;
import com.hn.library.base.adapter.OnItemClickListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.dialog.HnTipDialog;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.recycler.HnLinearLayoutManager;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.recycler.HnMeaRecyclerView;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.event.EventBusBean;
import com.reslibrarytwo.model.BaseResponseModel;
import com.reslibrarytwo.model.HnSkillCommentTipModel;
import com.yuyin.live.R;
import com.hn.library.config.HnSkillConstans;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;

public class HnSkillCommentUserActivity extends BaseActivity {
    @BindView(R.id.mRecyclerStart)
    RecyclerView mRecyclerStart;
    @BindView(R.id.mIvHead)
    FrescoImageView mIvHead;
    @BindView(R.id.mRecyclerTip)
    HnMeaRecyclerView mRecyclerTip;
    @BindView(R.id.mEdReason)
    EditText mEdReason;
    @BindView(R.id.mCbPublic)
    CheckBox mCbPublic;

    private CommRecyclerAdapter mStartAdapter, mTipAdapter;
    private List<HnSkillCommentTipModel.DBean.TitleBean> mTipData = new ArrayList<>();
    private List<String> mSelectTipData = new ArrayList<>();
    private int mStartSelectPos = 4;
    private String mOrderId,mSkillId;
    private int mGoodTipNum = 0;

    public static void luncher(Activity activity, String orderId, String head, String userId,String skillId) {
        activity.startActivity(new Intent(activity, HnSkillCommentUserActivity.class)
                .putExtra("orderId", orderId)
                .putExtra("head", head)
                .putExtra("skillId", skillId)
                .putExtra("userId", userId));
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_skill_comment_user;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setShowBack(true);
        setTitle(R.string.skill_publish_comment);
        mOrderId = getIntent().getStringExtra("orderId");
        mSkillId = getIntent().getStringExtra("skillId");
        FrescoExtKt.setControllerDefUrl(mIvHead, getIntent().getStringExtra("head"));
        initAdapter();
        mEdReason.addTextChangedListener(mTextWatcher);
    }
    TextWatcher mTextWatcher = new TextWatcher() {
        private CharSequence temp;
        private int editStart;
        private int editEnd;

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            temp = s;
        }

        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            //TextView.setText(s);//将输入的内容实时显示
        }

        @Override
        public void afterTextChanged(Editable s) {
            editStart = mEdReason.getSelectionStart();
            editEnd = mEdReason.getSelectionEnd();
            if (temp.length() > 100) {
                try {
                    s.delete(editStart - 1, editEnd);
                    mEdReason.setText(s);
                    mEdReason.setSelection(editStart);
                } catch (Exception e) {
                }
            }
        }
    };
    private void initAdapter() {
        mStartAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                holder.getView(R.id.mIvStart).setSelected(mStartSelectPos >= position ? true : false);
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_skill_comment_start;
            }

            @Override
            public int getItemCount() {
                return 5;
            }
        };
        mRecyclerStart.setLayoutManager(new HnLinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        mRecyclerStart.setHasFixedSize(true);
        mRecyclerStart.setAdapter(mStartAdapter);
        mStartAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                mStartSelectPos = position;
                mStartAdapter.notifyDataSetChanged();
            }
        });

        mTipAdapter = new CommRecyclerAdapter() {
            @Override
            protected void onBindView(BaseViewHolder holder, int position) {
                if (position >= mTipData.size()) return;
               /* SuperTextView mTvTip = holder.getView(R.id.mTvTip);
                mTvTip.setText(mTipData.get(position).getName());
                if (mTipData.get(position).isCheck()) {
                    mTvTip.setSolid(ContextCompat.getColor(HnSkillCommentUserActivity.this, R.color.main_color_theme));
                    mTvTip.setTextColor(ContextCompat.getColor(HnSkillCommentUserActivity.this, R.color.comm_text_color_white));
                } else {
                    mTvTip.setSolid(0xfff1f1f1);
                    mTvTip.setTextColor(ContextCompat.getColor(HnSkillCommentUserActivity.this, R.color.comm_text_color_black_s));
                }*/
            }

            @Override
            protected int getLayoutID(int position) {
                return R.layout.adapter_skill_comment_tip;
            }

            @Override
            public int getItemCount() {
                return mTipData.size();
            }
        };
        mRecyclerTip.setLayoutManager(new GridLayoutManager(this, 3));
        mRecyclerTip.setHasFixedSize(true);
        mRecyclerTip.setAdapter(mTipAdapter);
        mTipAdapter.setOnItemClickListener(new OnItemClickListener() {
            @Override
            public void onItemClick(int position) {
                if (position >= mTipData.size()) return;

                if (mTipData.get(position).isCheck()) {
                    mGoodTipNum--;
                    mTipData.get(position).setCheck(false);
                } else {
                    if (mGoodTipNum >= 3) {
                        HnToastUtils.showToastShort("最多只能选三个标签哦~");
                        return;
                    }
                    mGoodTipNum++;
                    mTipData.get(position).setCheck(true);
                }
                mTipAdapter.notifyItemChanged(position);
            }
        });
    }

    @Override
    public void getInitData() {
        getTipData();
    }


    @OnClick(R.id.mTvSubmit)
    public void onViewClicked() {
        HnHashMap map = new HnHashMap();
        map.put("order_id", mOrderId);
        map.put("star", (mStartSelectPos + 1) + "");
        map.put("public_flg",mCbPublic.isChecked()?"Y":"N");
        mSelectTipData.clear();
        for (int i = 0; i < mTipData.size(); i++) {
            if (mTipData.get(i).isCheck())
                mSelectTipData.add(mTipData.get(i).getName());
        }
        if (mSelectTipData.size() > 0) {
            map.put("titles", TextUtils.join(",", mSelectTipData));
        }
        if (!TextUtils.isEmpty(mEdReason.getText().toString()) && !TextUtils.isEmpty(mEdReason.getText().toString().trim())) {
            map.put("content", mEdReason.getText().toString().trim());
        }
        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_ORDER_ADDCOMMMENT))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        if (isFinishing()) return;
                        EventBus.getDefault().post(new EventBusBean(0, HnSkillConstans.EventBus_ChatChangeState,mOrderId));
                       setTipDialog("评价成功", HnTipDialog.Builder.ICON_TYPE_SUCCESS, new OnTipDismissListener() {
                           @Override
                           public void onTipDisMiss() {
                               if(isFinishing())return;
                               finish();
                           }
                       });
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (isFinishing()) return;
                        HnToastUtils.showToastShort(msg);
                    }
                });
    }

    private void getTipData() {
        OkGo.<HnSkillCommentTipModel>post(NetConstant.setHttpUrl(HnUrl.TECHNICIAN_ORDER_EVALUATETITLE))
                .params("skill_id",mSkillId)
                .isMultipart(true)
                .execute(new JsonCallback<HnSkillCommentTipModel>() {
                    @Override
                    public void onRequestSuccess(HnSkillCommentTipModel model, String response) {
                        if (isFinishing()) return;
                        if (model.getD() == null || model.getD().getTitle() == null || model.getD().getTitle().size() == 0) {
                            if (mRecyclerTip != null) mRecyclerTip.setVisibility(View.GONE);
                        } else {
                            if (mRecyclerTip != null) mRecyclerTip.setVisibility(View.VISIBLE);
                            mTipData.clear();
                            mTipData.addAll(model.getD().getTitle());
                            mTipData.get(0).setCheck(true);
                            mGoodTipNum = 1;
                            mTipAdapter.notifyDataSetChanged();
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (isFinishing()) return;
                        HnToastUtils.showToastShort(msg);
                        if (mRecyclerTip != null) mRecyclerTip.setVisibility(View.GONE);
                    }
                });
    }
}
