package com.yuyin.live.room.dialog.radio;

import com.hn.library.utils.HnColorfulNicknameUtil;

import android.app.Dialog;
import android.graphics.Typeface;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.appcompat.app.AppCompatDialogFragment;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.control.HnUserControl;
import com.hn.library.fresco.FrescoExtKt;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.tab.CommonTabLayout;
import com.hn.library.tab.entity.TabEntity;
import com.hn.library.tab.listener.CustomTabEntity;
import com.hn.library.tab.listener.OnTabSelectListener;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.fresco.FrescoImageView;
import com.hn.library.view.edit.HnSkinCenterTextView;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.HnRadioGuradPirceModel;
import com.reslibrarytwo.model.HnRoomRadioGuradMessageModel;
import com.yuyin.live.R;
import com.yuyin.live.ui.account.activity.HnRechargeCoinActivity;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;

import java.util.ArrayList;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;


/**
 * 类描述：电台守护上位选择
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnRoomRadioGuardBuyDialog extends AppCompatDialogFragment {


    @BindView(R.id.mIvImg)
    FrescoImageView mIvImg;
    @BindView(R.id.mSlidTab)
    CommonTabLayout mSlidTab;
    @BindView(R.id.mRlTop)
    RelativeLayout mRlTop;
    @BindView(R.id.mTvRoomName)
    TextView mTvRoomName;
    @BindView(R.id.mViewLineLeft)
    View mViewLineLeft;
    @BindView(R.id.mTvGuradName)
    TextView mTvGuradName;
    @BindView(R.id.mViewLineRight)
    View mViewLineRight;
    @BindView(R.id.mIv1)
    ImageView mIv1;
    @BindView(R.id.mIv2)
    ImageView mIv2;
    @BindView(R.id.mIv3)
    ImageView mIv3;
    @BindView(R.id.mTvOpen)
    HnSkinCenterTextView mTvOpen;
    private BaseActivity mActivity;
    private static HnRoomRadioGuardBuyDialog dialog;
    private ArrayList<CustomTabEntity> mTabEntities = new ArrayList<>();

    private HnRadioGuradPirceModel.DBean mBean;
    private int mSelectItem = 0;
    private String mRoomId, mHostUserId;
    private TtEnterRoomMessageModel.DBean.RoomSeatBean mHostMessage;
    private Unbinder mUnbinder;
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if(mUnbinder!=null)mUnbinder.unbind();
    }
    public static HnRoomRadioGuardBuyDialog newInstance(String roomId,  int guardLv, TtEnterRoomMessageModel.DBean.RoomSeatBean hostMessage) {
        dialog = new HnRoomRadioGuardBuyDialog();


        Bundle bundle = new Bundle();
        bundle.putString("roomId", roomId);
        bundle.putInt("guardLv", guardLv);
        bundle.putParcelable("hostMessage", hostMessage);
        dialog.setArguments(bundle);
        return dialog;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mActivity = (BaseActivity) getActivity();
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        mRoomId = getArguments().getString("roomId");
        mHostMessage =  getArguments().getParcelable("hostMessage");
        mHostUserId = mHostMessage.getUser_id();
        View view = View.inflate(mActivity, R.layout.dialog_room_radio_guard_buy, null);
        mUnbinder=ButterKnife.bind(this, view);
        mTabEntities.add(new TabEntity("黄金守护"));
        mTabEntities.add(new TabEntity("白银守护"));
        mTabEntities.add(new TabEntity("青铜守护"));
        mSlidTab.setTabData(mTabEntities);

        mSlidTab.setOnTabSelectListener(new OnTabSelectListener() {
            @Override
            public void onTabSelect(int position) {
                changeTabMessage(position);
                setCheckTitle(position);
            }

            @Override
            public void onTabReselect(int position) {
                changeTabMessage(position);
            }
        });

        int guardLv = getArguments().getInt("guardLv", -1);
        switch (guardLv) {
            case 1:
                mSelectItem = 2;
                mSlidTab.setCurrentTab(2);
                break;
            case 2:
                mSelectItem = 1;
                mSlidTab.setCurrentTab(1);
                break;
            case -1:
            case 3:
            default:
                mSelectItem = 0;
                mSlidTab.setCurrentTab(0);
                break;
        }

        setCheckTitle(mSelectItem);
        changeTabMessage(mSelectItem);

        FrescoExtKt.setControllerDefUrlNoPlace(mIvImg, mHostMessage.getUser_avatar());
        mTvRoomName.setText( HnColorfulNicknameUtil.buildNickname(mHostMessage.getUser_nickname(), mHostMessage.getUser_colorful_nickname()));


        getGuradMessage(true);
        Dialog dialog = new Dialog(mActivity, R.style.PXBottomDialog);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(true);
        Window window = dialog.getWindow();

        window.setGravity(Gravity.BOTTOM);
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (mActivity.getWindowManager().getDefaultDisplay().getWidth());
        window.setAttributes(params);
        return dialog;
    }


    @OnClick({R.id.mIvImg, R.id.mTvOpen})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mIvImg:
                break;
            case R.id.mTvOpen:
                buyGurad();
                break;
        }
    }

    private void setCheckTitle(int position) {
        for (int i = 0; i < mTabEntities.size(); i++) {
            if (i == position) {
                setTabTextStateTitle(position, true, mSlidTab);
            } else {
                setTabTextStateTitle(i, false, mSlidTab);
            }
        }
    }

    protected void setTabTextStateTitle(int position, boolean isCheck, CommonTabLayout mSlidTab) {
        if (mSlidTab == null) return;
        TextView titleView = mSlidTab.getTitleView(position);
        titleView.setTextSize(isCheck ? 16 : 12);
        titleView.setTypeface(isCheck ? Typeface.defaultFromStyle(Typeface.BOLD) : Typeface.defaultFromStyle(Typeface.NORMAL));
    }

    private void changeTabMessage(int tab) {
        mSelectItem = tab;
        if (0 == tab) {
            mRlTop.setBackgroundResource(R.drawable.icon_radio_gurad_buy_top_lv3);
            mViewLineLeft.setBackgroundColor(0xfff8c743);
            mViewLineRight.setBackgroundColor(0xfff8c743);
            mTvGuradName.setText("黄金守护专属特权");
            mIv1.setImageResource(R.drawable.icon_radio_guard_detail_3_1);
            mIv2.setImageResource(R.drawable.icon_radio_guard_detail_3_2);
            mIv3.setImageResource(R.drawable.icon_radio_guard_detail_3_3);
            setGuradPirce(mSelectItem);
        } else if (1 == tab) {
            mRlTop.setBackgroundResource(R.drawable.icon_radio_gurad_buy_top_lv2);
            mViewLineLeft.setBackgroundColor(0xFFAFE1FF);
            mViewLineRight.setBackgroundColor(0xFFAFE1FF);
            mTvGuradName.setText("白银守护专属特权");
            mIv1.setImageResource(R.drawable.icon_radio_guard_detail_2_1);
            mIv2.setImageResource(R.drawable.icon_radio_guard_detail_2_2);
            mIv3.setImageResource(R.drawable.icon_radio_guard_detail_2_3);
            setGuradPirce(mSelectItem);
        } else if (2 == tab) {
            mRlTop.setBackgroundResource(R.drawable.icon_radio_gurad_buy_top_lv1);
            mViewLineLeft.setBackgroundColor(0xFFDCC0B0);
            mViewLineRight.setBackgroundColor(0xFFDCC0B0);
            mTvGuradName.setText("青铜守护专属特权");
            mIv1.setImageResource(R.drawable.icon_radio_guard_detail_1_1);
            mIv2.setImageResource(R.drawable.icon_radio_guard_detail_1_2);
            mIv3.setImageResource(R.drawable.icon_radio_guard_detail_1_3);
            setGuradPirce(mSelectItem);
        }
    }

    private void setGuradPirce(int tab) {
        if (mTvOpen == null) return;
        if (mBean == null) return;
        mSelectItem = tab;
        if (0 == tab) {
            mTvOpen.setText(mBean.getRadio_room_guard_gold_price() + "（" + mBean.getRadio_room_guard_gold_single_day() + "天）立即开通");
        } else if (1 == tab) {
            mTvOpen.setText(mBean.getRadio_room_guard_silver_price() + "（" + mBean.getRadio_room_guard_silver_single_day() + "天）立即开通");
        } else if (2 == tab) {
            mTvOpen.setText(mBean.getRadio_room_guard_bronze_price() + "（" + mBean.getRadio_room_guard_bronze_single_day() + "天）立即开通");
        }
    }

    public interface OnRadioGuardBuyClickListener {
        void onClick(int lv, String name);
    }

    private OnRadioGuardBuyClickListener mListener;

    public HnRoomRadioGuardBuyDialog setOnRadioGuardBuyClickListener(OnRadioGuardBuyClickListener listener) {
        this.mListener = listener;
        return dialog;
    }


    @Override
    public void show(FragmentManager manager, String tag) {
        try {
            //在每个add事务前增加一个remove事务，防止连续的add
            manager.beginTransaction().remove(this).commitAllowingStateLoss();
            super.show(manager, "roomRadioGuradBuy");
        } catch (Exception e) {
            //同一实例使用不同的tag会异常,这里捕获一下
            e.printStackTrace();
        }

    }


    private void getGuradMessage(boolean isFirst) {
        OkGo.<HnRadioGuradPirceModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_RADIO_GUARDCONFIG))
                .execute(new JsonCallback<HnRadioGuradPirceModel>() {
                    @Override
                    public void onRequestSuccess(HnRadioGuradPirceModel model, String response) {
                        if (getActivity() == null || model.getD() == null) return;
                        mBean = model.getD();
                        changeTabMessage(mSelectItem);

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (getActivity() == null) return;
                        HnToastUtils.showToastShort(msg);
                    }
                });
    }

    /**
     * 'gold(黄金)', 'silver(白银)', 'bronze(青铜)'
     */
    private void buyGurad() {
        HnHashMap map = new HnHashMap();
        map.put("room_id", mRoomId);
        map.put("guard_user_id", mHostUserId);
        if (0 == mSelectItem) {
            map.put("guard_category", "gold");
        } else if (1 == mSelectItem) {
            map.put("guard_category", "silver");
        } else {
            map.put("guard_category", "bronze");
        }

        OkGo.<HnRoomRadioGuradMessageModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_RADIO_BUYRADIOGUARD))
                .params(map)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomRadioGuradMessageModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomRadioGuradMessageModel model, String response) {
                        if (getActivity() == null || model.getD() == null) return;
                        if (TextUtils.isEmpty(model.getD().getUser_coin())) {
                            HnUserControl.getInstance().setUserCoin(model.getD().getUser_coin());
                        }
                        if (0 == mSelectItem) {
                            if (mListener != null) mListener.onClick(3, "黄金");
                        } else if (1 == mSelectItem) {
                            if (mListener != null) mListener.onClick(2, "白银");
                        } else if ("Y".equals(model.getD().getBronze_flg())) {
                            if (mListener != null) mListener.onClick(1, "青铜");
                        }

                        dismissAllowingStateLoss();
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (getActivity() == null) return;
                        if (HnServiceErrorUtil.USER_COIN_NOT_ENOUGH == errCode) {
                            HnToastUtils.showToastShort("您的" + HnAppConfigUtil.getCoinName() + "不足，请充值");
                            HnRechargeCoinActivity.luncher(getActivity());
                        } else {
                            HnToastUtils.showToastShort(msg);
                        }
                    }
                });
    }
}
