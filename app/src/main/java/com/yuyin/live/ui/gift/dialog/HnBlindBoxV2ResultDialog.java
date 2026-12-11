package com.yuyin.live.ui.gift.dialog;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ProgressBar;
import android.widget.LinearLayout;
import android.widget.HorizontalScrollView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatDialogFragment;

import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.control.HnUserControl;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.yuyin.live.R;
import com.yuyin.live.ui.gift.HnBlindBoxV2Biz;
import com.yuyin.live.ui.gift.model.HnBlindBoxV2DetailModel;
import com.yuyin.live.ui.gift.model.HnBlindBoxV2DrawModel;
import com.yuyin.live.ui.gift.model.HnBlindBoxV2Stage;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public class HnBlindBoxV2ResultDialog extends AppCompatDialogFragment implements BaseRequestStateListener {

    private static final String ARG_ROOM_ID = "room_id";
    private static final String ARG_CONFIG_ID = "config_id";
    private static final String ARG_BOX_NAME = "box_name";
    private static final String ARG_DRAW_COUNT = "draw_count";

//    private TextView mTvBoxName;
    private LinearLayout mRewards;
    private HorizontalScrollView mRewardsScroll;
    private LinearLayout mTotalValue;
    private TextView mTvRewardValue;
    private TextView mTvGuarantee;
    private TextView mTvAction;
    private ProgressBar mProgress;

    private HnBlindBoxV2Biz mBiz;
    private String mRoomId;
    private String mConfigId;
    private String mBoxName;
    private String mDrawCost;
    private String mPendingRequestId;
    private int mDrawCount = 1;
    private boolean mDetailLoaded;
    private OnDrawSuccessListener mOnDrawSuccessListener;

    public static HnBlindBoxV2ResultDialog newInstance(String roomId, String configId, String boxName) {
        return newInstance(roomId, configId, boxName, 1);
    }

    public static HnBlindBoxV2ResultDialog newInstance(String roomId, String configId,
                                                       String boxName, int drawCount) {
        HnBlindBoxV2ResultDialog dialog = new HnBlindBoxV2ResultDialog();
        Bundle args = new Bundle();
        args.putString(ARG_ROOM_ID, roomId);
        args.putString(ARG_CONFIG_ID, configId);
        args.putString(ARG_BOX_NAME, boxName);
        args.putInt(ARG_DRAW_COUNT, Math.max(1, drawCount));
        dialog.setArguments(args);
        return dialog;
    }

    public HnBlindBoxV2ResultDialog setOnDrawSuccessListener(OnDrawSuccessListener listener) {
        mOnDrawSuccessListener = listener;
        return this;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(STYLE_NO_TITLE, R.style.PXCenterDialog);
        Bundle args = getArguments();
        if (args != null) {
            mRoomId = args.getString(ARG_ROOM_ID);
            mConfigId = args.getString(ARG_CONFIG_ID);
            mBoxName = args.getString(ARG_BOX_NAME);
            mDrawCount = Math.max(1, args.getInt(ARG_DRAW_COUNT, 1));
        }
        mBiz = new HnBlindBoxV2Biz(this);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.dialog_blind_box_v2_result, container, false);
//        mTvBoxName = view.findViewById(R.id.tvBlindBoxV2BoxName);
        mRewards = view.findViewById(R.id.llBlindBoxV2Rewards);
        mRewardsScroll = view.findViewById(R.id.svBlindBoxV2Rewards);
        mTotalValue = view.findViewById(R.id.llBlindBoxV2TotalValue);
        mTvRewardValue = view.findViewById(R.id.tvBlindBoxV2RewardValue);
        mTvGuarantee = view.findViewById(R.id.tvBlindBoxV2Guarantee);
        mTvAction = view.findViewById(R.id.tvBlindBoxV2Action);
        mProgress = view.findViewById(R.id.progressBlindBoxV2);

//        mTvBoxName.setText(TextUtils.isEmpty(mBoxName) ? "惊喜盲盒" : mBoxName);
        mTotalValue.setVisibility(View.INVISIBLE);
        mTvRewardValue.setText("");
        mTvGuarantee.setText(R.string.blind_box_v2_loading);
        view.findViewById(R.id.tvBlindBoxV2Close).setOnClickListener(v -> dismissAllowingStateLoss());
        view.findViewById(R.id.mIvCancel).setOnClickListener(v -> dismissAllowingStateLoss());
        mTvAction.setOnClickListener(v -> {
            if (mDetailLoaded) {
                draw();
            } else {
                mBiz.getDetail(mConfigId);
            }
        });
        if (getDialog() != null) {
            getDialog().setCanceledOnTouchOutside(true);
        }
        mBiz.getDetail(mConfigId);
        return view;
    }

    @Override
    public void onStart() {
        super.onStart();
        if (getDialog() == null || getDialog().getWindow() == null || getActivity() == null) return;
        Window window = getDialog().getWindow();
        window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        window.addFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = Math.min(HnDimenUtil.dp2px(getActivity(), 300),
                HnDimenUtil.getScreenWidth(getActivity()) - HnDimenUtil.dp2px(getActivity(), 24));
        params.height = WindowManager.LayoutParams.WRAP_CONTENT;
        params.dimAmount = 0.58f;
        window.setAttributes(params);
    }

    private void draw() {
        if (mPendingRequestId == null) {
            mPendingRequestId = UUID.randomUUID().toString();
        }
        mBiz.draw(mPendingRequestId, mConfigId, "mall", "0", null, mDrawCount);
    }

    @Override
    public void requesting() {
        setLoading(true);
    }

    @Override
    public void requestSuccess(String type, String response, Object obj) {
        if (!isAdded()) return;
        if (HnBlindBoxV2Biz.Detail.equals(type)) {
            HnBlindBoxV2DetailModel model = (HnBlindBoxV2DetailModel) obj;
            if (model == null || model.getD() == null) {
                showFailure("盲盒信息加载失败，请重试");
                return;
            }
            mDetailLoaded = true;
            mDrawCost = model.getD().getDraw_cost();
            draw();
            return;
        }
        if (!HnBlindBoxV2Biz.Draw.equals(type)) return;
        HnBlindBoxV2DrawModel model = (HnBlindBoxV2DrawModel) obj;
        if (model == null || model.getD() == null) {
            showFailure("开启失败，请重试");
            return;
        }
        HnBlindBoxV2DrawModel.DBean drawData = model.getD().getLastResult();
        if (drawData == null) {
            showFailure("开启失败，请重试");
            return;
        }
        mPendingRequestId = null;
        showResult(model.getD());
        String userCoin = TextUtils.isEmpty(model.getD().getUser_coin())
                ? drawData.getUser_coin() : model.getD().getUser_coin();
        if (!TextUtils.isEmpty(userCoin)) {
            HnUserControl.getInstance().setUserCoin(userCoin);
        }
        if (mOnDrawSuccessListener != null) {
            mOnDrawSuccessListener.onSuccess(userCoin);
        }
    }

    @Override
    public void requestFail(String type, int code, String msg) {
        if (!isAdded()) return;
        showFailure(TextUtils.isEmpty(msg) ? "开启失败，请重试" : msg);
    }

    private void showResult(HnBlindBoxV2DrawModel.DBean data) {
        setLoading(false);
        List<HnBlindBoxV2DrawModel.DBean> results = data.getResults();
        if (results == null || results.isEmpty()) results = Collections.singletonList(data);
        mRewards.removeAllViews();
        configureRewardsLayout(results.size());
        BigDecimal totalValue = BigDecimal.ZERO;
        for (HnBlindBoxV2DrawModel.DBean reward : results) {
            if (reward == null) continue;
            View item = getLayoutInflater().inflate(R.layout.item_blind_box_v2_result_reward, mRewards, false);
            FrescoExtKt.setControllerOriginal(item.findViewById(R.id.ivBlindBoxV2Reward), reward.getReward_logo());
            String rewardNum = TextUtils.isEmpty(reward.getReward_num()) ? "1" : reward.getReward_num();
            TextView rewardName = item.findViewById(R.id.tvBlindBoxV2RewardName);
            rewardName.setText(TextUtils.isEmpty(reward.getReward_name()) ? "惊喜礼物" : reward.getReward_name());
            ((TextView) item.findViewById(R.id.tvBlindBoxV2RewardNum)).setText("x"+rewardNum);
            String value = calculateTotalValue(reward.getReward_value(), rewardNum);
            ((TextView) item.findViewById(R.id.tvBlindBoxV2RewardValue)).setText(value);
            try {
                totalValue = totalValue.add(new BigDecimal(value));
            } catch (NumberFormatException ignored) {
            }
            if (results.size() > 3) compactRewardItem(item);
            item.setLayoutParams(createRewardLayoutParams(results.size(), mRewards.getChildCount()));
            mRewards.addView(item);
        }
        if (mRewardsScroll != null) {
            mRewardsScroll.post(() -> mRewardsScroll.scrollTo(0, 0));
        }
        mTotalValue.setVisibility(View.VISIBLE);
        mTvRewardValue.setText(data.getTotal_reward_value() + "钻石");
        HnBlindBoxV2DrawModel.DBean last = data.getLastResult();
        HnBlindBoxV2Stage stage = data.getGuarantee() == null ? last.getGuarantee() : data.getGuarantee();
        if (stage != null && !TextUtils.isEmpty(stage.getTrigger_count())) {
            String remaining = stage.getRemaining_count();
            String minValue = stage.getMin_reward_value();
            mTvGuarantee.setText( "再开" + remaining + "次必得" + minValue + "钻石及以上礼物");
        }
        mTvAction.setText(String.format(HnUiUtils.getString(R.string.blind_box_v2_again), mDrawCount));
        mTvAction.setEnabled(true);
    }

    private void configureRewardsLayout(int count) {
        if (mRewards == null) return;
        ViewGroup.LayoutParams params = mRewards.getLayoutParams();
        if (count <= 3) {
            params.width = ViewGroup.LayoutParams.MATCH_PARENT;
            mRewards.setShowDividers(LinearLayout.SHOW_DIVIDER_MIDDLE);
        } else {
            int spacing = 12 * (count - 1);
            params.width = HnDimenUtil.dp2px(requireContext(), 64 * count + spacing);
            mRewards.setShowDividers(LinearLayout.SHOW_DIVIDER_NONE);
        }
        params.height = ViewGroup.LayoutParams.WRAP_CONTENT;
        mRewards.setLayoutParams(params);
    }

    private LinearLayout.LayoutParams createRewardLayoutParams(int count, int position) {
        if (count == 1) {
            return new LinearLayout.LayoutParams(
                    HnDimenUtil.dp2px(requireContext(), 76),
                    ViewGroup.LayoutParams.WRAP_CONTENT);
        }
        if (count <= 3) {
            return new LinearLayout.LayoutParams(
                    0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
        }
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                HnDimenUtil.dp2px(requireContext(), 64),
                ViewGroup.LayoutParams.WRAP_CONTENT);
        if (position < count - 1) {
            params.rightMargin = HnDimenUtil.dp2px(requireContext(), 12);
        }
        return params;
    }

    private void compactRewardItem(View item) {
        int cardSize = HnDimenUtil.dp2px(requireContext(), 64);
        ViewGroup.LayoutParams itemParams = item.getLayoutParams();
        if (itemParams != null) {
            itemParams.width = cardSize;
            item.setLayoutParams(itemParams);
        }
        View frame = item.findViewById(R.id.flBlindBoxV2RewardFrame);
        if (frame != null) {
            ViewGroup.LayoutParams frameParams = frame.getLayoutParams();
            frameParams.width = cardSize;
            frameParams.height = cardSize;
            frame.setLayoutParams(frameParams);
        }
        View rewardImage = item.findViewById(R.id.ivBlindBoxV2Reward);
        if (rewardImage != null) {
            ViewGroup.LayoutParams imageParams = rewardImage.getLayoutParams();
            imageParams.width = HnDimenUtil.dp2px(requireContext(), 48);
            imageParams.height = HnDimenUtil.dp2px(requireContext(), 48);
            rewardImage.setLayoutParams(imageParams);
        }
    }

    private String calculateTotalValue(String rewardValue, String rewardNum) {
        try {
            BigDecimal value = new BigDecimal(TextUtils.isEmpty(rewardValue) ? "0" : rewardValue);
            BigDecimal num = new BigDecimal(TextUtils.isEmpty(rewardNum) ? "1" : rewardNum);
            return value.multiply(num).stripTrailingZeros().toPlainString();
        } catch (Exception ignored) {
            return TextUtils.isEmpty(rewardValue) ? "0" : rewardValue;
        }
    }

    private void showFailure(String msg) {
        setLoading(false);
        mTvGuarantee.setText(msg);
        mTvAction.setText(R.string.blind_box_v2_retry);
        mTvAction.setEnabled(true);
        HnToastUtils.showCenterToast(msg);
    }

    private void setLoading(boolean loading) {
        if (mProgress != null) mProgress.setVisibility(loading ? View.VISIBLE : View.GONE);
        if (mTvAction != null) {
            mTvAction.setEnabled(!loading);
            if (loading) mTvAction.setText("");
        }
    }

    @Override
    public void onDestroy() {
        if (mBiz != null) mBiz.cancel();
        super.onDestroy();
    }

    public interface OnDrawSuccessListener {
        void onSuccess(String userCoin);
    }
}
