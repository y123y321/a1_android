package com.yuyin.live.room.dialog;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.HorizontalScrollView;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.utils.HnToastUtils;
import com.lzy.okgo.OkGo;
import com.yuyin.live.R;
import com.yuyin.live.room.model.HnFragmentCollectDropMessage;
import com.yuyin.live.room.model.HnFragmentCollectExchangeModel;
import com.yuyin.live.room.view.MoonDialogLayout;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/** Displays the fragment drop and the exchange pools from the IM payload. */
public class MoonDropDialog extends Dialog {
    private static final int MAX_COMPOSE_QUANTITY = 100;
    private final View dropPage;
    private final View composePage;
    private final List<HnFragmentCollectDropMessage.DropBean> dropItems = new ArrayList<>();
    private final List<View> composeBoxes = new ArrayList<>();
    private MoonDialogLayout dialogLayout;
    private LinearLayout mooncakeGrid;
    private LinearLayout boxContainer;
    private HorizontalScrollView rewardScroll;
    private LinearLayout rewardContainer;
//    private ImageView continueButton;
    private HnFragmentCollectDropMessage.DataBean data;
    private boolean refreshing;
    private ViewTreeObserver.OnGlobalLayoutListener keyboardLayoutListener;

    public MoonDropDialog(Context context) {
        this(context, null);
    }

    public MoonDropDialog(Context context, HnFragmentCollectDropMessage.DataBean data) {
        super(context);
        setContentView(R.layout.dialog_moon_drop);
        setCanceledOnTouchOutside(false);
        dropPage = findViewById(R.id.moon_drop_page);
        composePage = findViewById(R.id.moon_compose_page);
        dialogLayout = findViewById(R.id.moon_dialog_root);
        mooncakeGrid = findViewById(R.id.moon_mooncake_grid);
        boxContainer = findViewById(R.id.moon_box_container);
        rewardScroll = findViewById(R.id.moon_reward_scroll);
        rewardContainer = findViewById(R.id.moon_reward_container);
//        continueButton = findViewById(R.id.moon_continue);

        View close = findViewById(R.id.moon_close);
        if (close != null) close.setOnClickListener(v -> dismiss());
//        if (continueButton != null) continueButton.setOnClickListener(v -> showDropPage());

        bindData(data);
    }

    /** Rebinds the dialog when a newer drop payload is received. */
    public void bindData(HnFragmentCollectDropMessage.DataBean data) {
        this.data = data;
        dropItems.clear();
        if (data != null && data.getDrops() != null) dropItems.addAll(data.getDrops());
        if (mooncakeGrid != null) {
            mooncakeGrid.setVisibility(dropItems.isEmpty() ? View.GONE : View.VISIBLE);
            bindMooncakeGrid();
        }
        bindPools(data == null ? null : data.getPools());
    }

    private void bindMooncakeGrid() {
        if (mooncakeGrid == null) return;
        mooncakeGrid.removeAllViews();
        final int columnCount = 4;
        final int itemSize = dp(56);
        final int spacing = dp(4);
        LayoutInflater inflater = LayoutInflater.from(getContext());
        for (int rowStart = 0; rowStart < dropItems.size(); rowStart += columnCount) {
            LinearLayout row = new LinearLayout(getContext());
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setGravity(Gravity.CENTER_HORIZONTAL);
            LinearLayout.LayoutParams rowParams = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    itemSize
            );
            if (rowStart > 0) {
                rowParams.topMargin = spacing;
            }

            int rowEnd = Math.min(rowStart + columnCount, dropItems.size());
            for (int position = rowStart; position < rowEnd; position++) {
                View itemView = inflater.inflate(R.layout.item_moon_mooncake, row, false);
                LinearLayout.LayoutParams itemParams = new LinearLayout.LayoutParams(itemSize, itemSize);
                if (position > rowStart) {
                    itemParams.setMarginStart(spacing);
                }
                row.addView(itemView, itemParams);
                bindMooncakeItem(itemView, dropItems.get(position));
            }
            mooncakeGrid.addView(row, rowParams);
        }
    }

    private void bindMooncakeItem(View itemView, HnFragmentCollectDropMessage.DropBean item) {
        ImageView icon = itemView.findViewById(R.id.moon_fragment_icon);
        TextView name = itemView.findViewById(R.id.moon_fragment_name);
        String iconUrl = item.getFragmentIcon();
        if (icon != null) {
            Glide.with(getContext()).load(iconUrl).placeholder(R.drawable.icon_def_place_one).error(R.drawable.icon_def_place_one).into(icon);
        }
        int quantity = Math.max(1, item.getQuantity());
        String label = TextUtils.isEmpty(item.getFragmentName())
                ? item.getFragmentCode() : item.getFragmentName();
        if (TextUtils.isEmpty(label)) label = "碎片";
        if (name != null) name.setText(label + "×" + quantity);
    }

    private void bindPools(List<HnFragmentCollectDropMessage.PoolBean> pools) {
        if (boxContainer == null) return;
        boxContainer.removeAllViews();
        composeBoxes.clear();
        if (pools == null || pools.isEmpty()) {
            boxContainer.setVisibility(View.GONE);
            return;
        }
        boxContainer.setVisibility(View.VISIBLE);
        for (int i = 0; i < pools.size(); i++) {
            HnFragmentCollectDropMessage.PoolBean pool = pools.get(i);
            if (pool == null) continue;
            View box = LayoutInflater.from(getContext()).inflate(R.layout.item_moon_box, boxContainer, false);
            ImageView icon = box.findViewById(R.id.moon_box_icon);
            TextView count = box.findViewById(R.id.moon_box_count);
            ImageButton minus = box.findViewById(R.id.moon_box_minus);
            ImageButton plus = box.findViewById(R.id.moon_box_plus);
            EditText quantity = box.findViewById(R.id.moon_box_quantity);
            ImageView compose = box.findViewById(R.id.moon_box_compose);
            int fallback = i % 3 == 1 ? R.drawable.moon_box_blue
                    : (i % 3 == 2 ? R.drawable.moon_box_red : R.drawable.moon_box_gold);
            if (icon != null) {
                Glide.with(getContext()).load(pool.getPoolIcon()).placeholder(fallback)
                        .error(fallback).into(icon);
                icon.setContentDescription(pool.getPoolName());
            }
            int availableSets = getAvailableSets(pool);
            if (count != null) {
                count.setText(availableSets > 0 ? "可合成" + availableSets + "个" : "材料不足");
            }
            configureQuantityControls(quantity, minus, plus,
                    Math.min(MAX_COMPOSE_QUANTITY, availableSets));
            box.setTag(pool);
            box.setEnabled(availableSets > 0);
            box.setAlpha(availableSets > 0 ? 1f : 0.55f);
            if (compose != null) {
                compose.setEnabled(availableSets > 0);
                compose.setOnClickListener(v -> onComposeBoxClicked(pool, box));
            }
            boxContainer.addView(box);
            composeBoxes.add(box);
        }
    }

    private int getAvailableSets(HnFragmentCollectDropMessage.PoolBean pool) {
        if (pool.getCanExchange() == 0) return 0;
        if (pool.getAvailableExchangeCount() != null) {
            return Math.max(0, pool.getAvailableExchangeCount());
        }
        if (pool.getRequirements() == null || pool.getRequirements().isEmpty()) return 1;
        int sets = Integer.MAX_VALUE;
        for (HnFragmentCollectDropMessage.RequirementBean requirement : pool.getRequirements()) {
            if (requirement == null || requirement.getRequiredNumber() <= 0) continue;
            sets = Math.min(sets, requirement.getQuantity() / requirement.getRequiredNumber());
        }
        return sets == Integer.MAX_VALUE ? 1 : sets;
    }

    private void configureQuantityControls(EditText quantity, ImageButton minus,
                                           ImageButton plus, int maxQuantity) {
        int initialQuantity = maxQuantity > 0 ? 1 : 0;
        if (quantity != null) {
            quantity.setText(String.valueOf(initialQuantity));
            quantity.setEnabled(maxQuantity > 0);
            quantity.setOnFocusChangeListener((view, hasFocus) -> {
                if (!hasFocus) {
                    readQuantity((EditText) view, maxQuantity);
                }
                // Let the IME finish its layout pass before calculating the visible area.
                if (hasFocus && dialogLayout != null) {
                    dialogLayout.postDelayed(this::adjustDialogForKeyboard, 120L);
                }
            });
        }
        if (minus != null) {
            minus.setEnabled(maxQuantity > 0);
            minus.setOnClickListener(v -> changeQuantity(quantity, -1, maxQuantity));
        }
        if (plus != null) {
            plus.setEnabled(maxQuantity > 0);
            plus.setOnClickListener(v -> changeQuantity(quantity, 1, maxQuantity));
        }
    }

    private void changeQuantity(EditText quantity, int delta, int maxQuantity) {
        if (quantity == null || maxQuantity <= 0) return;
        int current = readQuantity(quantity, maxQuantity);
        int next = Math.max(1, Math.min(maxQuantity, current + delta));
        quantity.setText(String.valueOf(next));
        quantity.setSelection(quantity.length());
    }

    private int readQuantity(EditText quantity, int maxQuantity) {
        if (maxQuantity <= 0) {
            if (quantity != null) quantity.setText("0");
            return 0;
        }
        int value = 1;
        if (quantity != null) {
            try {
                value = Integer.parseInt(quantity.getText().toString());
            } catch (Exception ignored) {
                value = 1;
            }
            value = Math.max(1, Math.min(maxQuantity, value));
            String normalized = String.valueOf(value);
            if (!normalized.equals(quantity.getText().toString())) {
                quantity.setText(normalized);
            }
        }
        return value;
    }

    private void onComposeBoxClicked(HnFragmentCollectDropMessage.PoolBean pool, View box) {
        if (refreshing) return;
        if (pool == null || TextUtils.isEmpty(pool.getPoolCode())) {
            HnToastUtils.showCenterToast("合成配置无效");
            return;
        }
        EditText quantity = box == null ? null : box.findViewById(R.id.moon_box_quantity);
        int selectedQuantity = readQuantity(quantity,
                Math.min(MAX_COMPOSE_QUANTITY, getAvailableSets(pool)));
        if (selectedQuantity <= 0) {
            HnToastUtils.showCenterToast("当前材料不足");
            return;
        }
        requestCompose(pool, selectedQuantity);
    }

    private void requestCompose(HnFragmentCollectDropMessage.PoolBean pool, int quantity) {
        refreshing = true;
        setComposeBoxesEnabled(false);
        if (dialogLayout != null) dialogLayout.setRefreshing(true);
        String activityCode = data == null ? null : data.getActivityCode();
        if (TextUtils.isEmpty(activityCode)) activityCode = "mid_autumn";
        OkGo.<HnFragmentCollectExchangeModel>post(
                        NetConstant.setHttpUrl(HnUrl.FRAGMENT_COLLECT_EXCHANGE))
                .params("activity_code", activityCode)
                .params("pool_code", pool.getPoolCode())
                .params("quantity", String.valueOf(quantity))
                .params("request_id", UUID.randomUUID().toString())
                .isMultipart(true)
                .tag(this)
                .execute(new JsonCallback<HnFragmentCollectExchangeModel>() {
                    @Override
                    public void onRequestSuccess(HnFragmentCollectExchangeModel model,
                                                 String response) {
                        if (!isShowing()) return;
                        if (model == null || model.getD() == null) {
                            finishComposeRequest();
                            HnToastUtils.showCenterToast("合成失败，请稍后重试");
                            return;
                        }
                        updatePools(model.getD().getPools());
                        bindComposeResult(pool, model.getD());
                        finishComposeRequest();
                        showComposePage();
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (!isShowing()) return;
                        finishComposeRequest();
                        HnToastUtils.showCenterToast(TextUtils.isEmpty(msg)
                                ? "合成失败，请稍后重试" : msg);
                    }
                });
    }

    private void updatePools(List<HnFragmentCollectExchangeModel.PoolBean> updatedPools) {
        if (data == null || data.getPools() == null || updatedPools == null) return;
        for (HnFragmentCollectExchangeModel.PoolBean updated : updatedPools) {
            if (updated == null || TextUtils.isEmpty(updated.getPoolCode())) continue;
            for (HnFragmentCollectDropMessage.PoolBean pool : data.getPools()) {
                if (pool != null && updated.getPoolCode().equals(pool.getPoolCode())) {
                    pool.setAvailableExchangeCount(updated.getAvailableExchangeCount());
                    pool.setCanExchange(updated.getCanExchange());
                    break;
                }
            }
        }
        bindPools(data.getPools());
    }

    private void bindComposeResult(HnFragmentCollectDropMessage.PoolBean pool,
                                   HnFragmentCollectExchangeModel.DataBean resultData) {
        if (rewardContainer == null) return;
        rewardContainer.removeAllViews();
        List<HnFragmentCollectExchangeModel.ResultBean> results =
                resultData == null ? null : resultData.getResults();
        boolean hasRewards = false;
        if (results != null) {
            for (HnFragmentCollectExchangeModel.ResultBean result : results) {
                if (result == null || result.getReward() == null) continue;
                addComposeReward(pool, result.getReward());
                hasRewards = true;
            }
        }

        if (rewardScroll != null) {
            rewardScroll.setVisibility(hasRewards ? View.VISIBLE : View.GONE);
            if (hasRewards) rewardScroll.post(() -> rewardScroll.scrollTo(0, 0));
        }
//        if (continueButton != null) continueButton.setVisibility(View.VISIBLE);
    }

    private void addComposeReward(HnFragmentCollectDropMessage.PoolBean pool,
                                  HnFragmentCollectExchangeModel.RewardBean reward) {
        View item = LayoutInflater.from(getContext())
                .inflate(R.layout.item_moon_compose_reward, rewardContainer, false);
        ImageView icon = item.findViewById(R.id.moon_compose_reward_icon);
        TextView name = item.findViewById(R.id.moon_compose_reward_name);
        TextView badge = item.findViewById(R.id.moon_compose_reward_badge);
        String iconUrl = TextUtils.isEmpty(reward.getIcon())
                ? findRewardIcon(pool, reward) : reward.getIcon();
        if (icon != null) {
            Glide.with(getContext()).load(iconUrl).placeholder(R.drawable.icon_def_place_one)
                    .error(R.drawable.icon_def_place_one).into(icon);
        }
        String title = reward.getName();
        if (TextUtils.isEmpty(title)) title = "合成奖励";
        if (name != null) name.setText(title);
        if (badge != null) {
            if (reward.getDays() > 0) {
                badge.setText(reward.getDays() + "天");
                badge.setVisibility(View.VISIBLE);
            } else if (reward.getNumber() > 0) {
                badge.setText("×" + reward.getNumber());
                badge.setVisibility(View.VISIBLE);
            }
        }
        rewardContainer.addView(item);
    }

    private String findRewardIcon(HnFragmentCollectDropMessage.PoolBean pool,
                                  HnFragmentCollectExchangeModel.RewardBean resultReward) {
        if (pool == null || resultReward == null || pool.getRewards() == null) return null;
        for (HnFragmentCollectDropMessage.RewardBean reward : pool.getRewards()) {
            if (reward != null && reward.getRewardId() == resultReward.getRewardId()) {
                return reward.getRewardIcon();
            }
        }
        return null;
    }

    private void finishComposeRequest() {
        if (dialogLayout != null) dialogLayout.setRefreshing(false);
        refreshing = false;
        setComposeBoxesEnabled(true);
    }

    private void setComposeBoxesEnabled(boolean enabled) {
        for (View box : composeBoxes) {
            if (box != null) {
                HnFragmentCollectDropMessage.PoolBean pool =
                        (HnFragmentCollectDropMessage.PoolBean) box.getTag();
                boolean available = pool != null && getAvailableSets(pool) > 0;
                box.setEnabled(enabled && available);
                box.setAlpha(enabled && available ? 1f : 0.55f);
                EditText quantity = box.findViewById(R.id.moon_box_quantity);
                ImageButton minus = box.findViewById(R.id.moon_box_minus);
                ImageButton plus = box.findViewById(R.id.moon_box_plus);
                ImageView compose = box.findViewById(R.id.moon_box_compose);
                if (quantity != null) quantity.setEnabled(enabled && available);
                if (minus != null) minus.setEnabled(enabled && available);
                if (plus != null) plus.setEnabled(enabled && available);
                if (compose != null) compose.setEnabled(enabled && available);
            }
        }
    }

    private void showComposePage() {
        if (dropPage != null) dropPage.setVisibility(View.GONE);
        if (composePage != null) composePage.setVisibility(View.VISIBLE);
    }

    private void showDropPage() {
        if (composePage != null) composePage.setVisibility(View.GONE);
        if (dropPage != null) dropPage.setVisibility(View.VISIBLE);
    }

    @Override
    public void show() {
        super.show();
        Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_HIDDEN
                    | WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);
            window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            window.addFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND);
            WindowManager.LayoutParams params = window.getAttributes();
            params.dimAmount = 0.55f;
            window.setAttributes(params);
            installKeyboardLayoutListener(window);
        }
    }

    private void installKeyboardLayoutListener(Window window) {
        final View decorView = window.getDecorView();
        keyboardLayoutListener = () -> adjustDialogForKeyboard();
        decorView.getViewTreeObserver().addOnGlobalLayoutListener(keyboardLayoutListener);
    }

    private void adjustDialogForKeyboard() {
        if (dialogLayout == null || !isShowing()) return;
        View focused = getCurrentFocus();
        Rect visibleFrame = new Rect();
        getWindow().getDecorView().getWindowVisibleDisplayFrame(visibleFrame);
        int rootHeight = getWindow().getDecorView().getRootView().getHeight();
        boolean keyboardVisible = rootHeight - visibleFrame.bottom > rootHeight * 0.15f;
        if (!keyboardVisible || focused == null || !isInsideDialog(focused)) {
            dialogLayout.animate().translationY(0f).setDuration(100L).start();
            return;
        }

        Rect focusedFrame = new Rect();
        focused.getGlobalVisibleRect(focusedFrame);
        int safeTop = visibleFrame.top + dp(12);
        int safeBottom = visibleFrame.bottom - dp(12);
        int shift = 0;
        if (focusedFrame.bottom > safeBottom) {
            shift = safeBottom - focusedFrame.bottom;
        }
        if (focusedFrame.top + shift < safeTop) {
            shift = safeTop - focusedFrame.top;
        }
        dialogLayout.animate().translationY(shift).setDuration(120L).start();
    }

    private boolean isInsideDialog(View view) {
        View current = view;
        while (current != null) {
            if (current == dialogLayout) return true;
            if (!(current.getParent() instanceof View)) break;
            current = (View) current.getParent();
        }
        return false;
    }

    private int dp(int value) {
        return (int) (value * getContext().getResources().getDisplayMetrics().density + 0.5f);
    }

    @Override
    public void dismiss() {
        if (keyboardLayoutListener != null && getWindow() != null) {
            getWindow().getDecorView().getViewTreeObserver()
                    .removeOnGlobalLayoutListener(keyboardLayoutListener);
            keyboardLayoutListener = null;
        }
        View focused = getCurrentFocus();
        if (focused != null) {
            InputMethodManager imm = (InputMethodManager) getContext()
                    .getSystemService(Context.INPUT_METHOD_SERVICE);
            if (imm != null) imm.hideSoftInputFromWindow(focused.getWindowToken(), 0);
        }
        OkGo.getInstance().cancelTag(this);
        refreshing = false;
        if (dialogLayout != null) dialogLayout.setRefreshing(false);
        setComposeBoxesEnabled(true);
        super.dismiss();
    }
}
