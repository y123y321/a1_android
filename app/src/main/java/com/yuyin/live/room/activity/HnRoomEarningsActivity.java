package com.yuyin.live.room.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.config.HnConstants;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.picker.date_picker.HnDateHourPickerDialog;
import com.hn.library.picker.date_picker.HnDatePickerDialog;
import com.hn.library.utils.HnDateUtils;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.HnConfigModel;
import com.reslibrarytwo.model.HnRoomEarningsModel;
import com.yuyin.live.R;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.room.model.HnRoomEarningCattleHourModel;
import com.yuyin.live.room.model.HnRoomEarningHourModel;

import butterknife.BindView;
import butterknife.OnClick;

/**
 */

public class HnRoomEarningsActivity extends BaseActivity {

    @BindView(R.id.mTvAllEarning)
    TextView mTvAllEarning;
    @BindView(R.id.mTvToday)
    TextView mTvToday;
    @BindView(R.id.mTvYesToday)
    TextView mTvYesToday;
    @BindView(R.id.mTvLastWeek)
    TextView mTvLastWeek;
    @BindView(R.id.mTvStartTime)
    TextView mTvStartTime;
    @BindView(R.id.mTvEndTime)
    TextView mTvEndTime;
    @BindView(R.id.mLlAllTop)
    LinearLayout mLlAllTop;
    @BindView(R.id.mTvHourEarning)
    TextView mTvHourEarning;
    @BindView(R.id.mTvHourPeople)
    TextView mTvHourPeople;
    @BindView(R.id.mLlHourTop)
    LinearLayout mLlHourTop;
    @BindView(R.id.mLlAllText)
    LinearLayout mLlAllText;
    @BindView(R.id.mLlAllContent)
    LinearLayout mLlAllContent;
    @BindView(R.id.mTvHourPayOld)
    TextView mTvHourPayOld;
    @BindView(R.id.mTvHourPayOldCoin)
    TextView mTvHourPayOldCoin;
    @BindView(R.id.mLlHourContent1)
    LinearLayout mLlHourContent1;
    @BindView(R.id.mTvHourPayNew)
    TextView mTvHourPayNew;
    @BindView(R.id.mTvHourPayNewCoin)
    TextView mTvHourPayNewCoin;
    @BindView(R.id.mLlHourContent2)
    LinearLayout mLlHourContent2;
    @BindView(R.id.mTvCattle)
    TextView mTvCattle;


    @BindView(R.id.mRg)
    RadioGroup mRg;
    @BindView(R.id.mTvSearch)
    TextView mTvSearch;
    @BindView(R.id.mView)
    View mView;



    private HnRoomEarningHourModel.DBean.StatBean mHourBean;
    private HnDatePickerDialog mDateDialog;
    private HnDateHourPickerDialog mDateHourDialog;
    private String mRoomId, mStartTime, mEndTime,userRole;
    private String  mStartHourTime, mEndHourTime;
    private boolean selectStartTime = true;

    private boolean mIsAll=true;
    private boolean mIsCattle=false;
    public static void luncher(Activity activity, String roomId,String userRole) {
        activity.startActivity(new Intent(activity, HnRoomEarningsActivity.class)
                .putExtra("roomId", roomId)
//                .putExtra("organization_flg",organization_flg)
                .putExtra("userRole",userRole));
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_room_earnings;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setTitle(R.string.room_earnings);
        setShowBack(true);

//        organization_flg = getIntent().getStringExtra("organization_flg");
        userRole = getIntent().getStringExtra("userRole");
        mRoomId = getIntent().getStringExtra("roomId");
        mEndTime = mStartTime = HnDateUtils.dateFormat(System.currentTimeMillis() / 1000 + "", "yyyy-MM-dd");
        mTvStartTime.setText(mStartTime);
        mTvEndTime.setText(mEndTime);

        mTvCattle.setVisibility(View.GONE);
        mEndHourTime = HnDateUtils.dateFormat(System.currentTimeMillis() / 1000 + "", "yyyy-MM-dd HH:00:00");
        mStartHourTime=HnDateUtils.getDateByAddHour(mEndHourTime,-60);

//        findViewById(R.id.mRbCattle).setVisibility("Y".equals(organization_flg)?View.VISIBLE:View.GONE);
//        if("Y".equals(organization_flg) || TtRoomConstans.userIsOwner(userRole)){
//            findViewById(R.id.mRbCattle).setVisibility(View.GONE);
//        }else {
//            findViewById(R.id.mRbCattle).setVisibility(View.GONE);
//        }
        mRg.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                switch (checkedId){
                    case R.id.mRbHour:
                        mIsCattle = false;
                        setTabState(false);
                        mTvCattle.setVisibility(View.INVISIBLE);
                        break;
                    case  R.id.mRbCattle:
                        mIsCattle = true;
                        setTabState(true);
                        mTvCattle.setVisibility(View.VISIBLE);
                        break;
                    case  R.id.mRbAll:
                    default:
                        mIsCattle = false;
                        mTvCattle.setVisibility(View.INVISIBLE);
                        setTabState(true);
                        break;
                }
            }
        });
        setTabState(true);
    }
    private void setTabState(boolean all){
        mIsAll =all;
        mLlAllTop.setVisibility(all?View.VISIBLE:View.GONE);
        mView.setVisibility(all?View.VISIBLE:View.GONE);

        mLlHourTop.setVisibility(all?View.GONE:View.VISIBLE);
        mLlHourContent1.setVisibility(all?View.GONE:View.GONE);
        mLlHourContent2.setVisibility(all?View.GONE:View.GONE);

        if(all){
           if(mIsCattle){
               mLlAllText.setVisibility(View.GONE);
               mLlAllContent.setVisibility(View.GONE);
               mLlAllTop.setVisibility(View.GONE);
               mTvStartTime.setText(mStartHourTime);
               mTvEndTime.setText(mEndHourTime);
               setHourMsg();
           }else {
               mLlAllText.setVisibility(View.VISIBLE);
               mLlAllContent.setVisibility(View.VISIBLE);
               mLlAllTop.setVisibility(View.VISIBLE);
               mTvStartTime.setText(mStartTime);
               mTvEndTime.setText(mEndTime);
           }
        }else {
            mLlAllContent.setVisibility(View.GONE);
            mLlAllText.setVisibility(View.GONE);
            mTvStartTime.setText(mStartHourTime);
            mTvEndTime.setText(mEndHourTime);
            setHourMsg();
        }
    }
    @Override
    public void getInitData() {
        OkGo.<HnRoomEarningsModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_WATERINFO))
                .params("room_id", mRoomId)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomEarningsModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomEarningsModel model, String response) {
                        if (isFinishing()) return;
                        mTvAllEarning.setText(model.getD().getTotal_coin() + "");
                        mTvToday.setText(model.getD().getToday_coin() + "");
                        mTvYesToday.setText(model.getD().getYesterday_coin() + "");
                        mTvLastWeek.setText(model.getD().getLast_week_coin() + "");

                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (isFinishing()) return;
                        HnToastUtils.showCenterToast(msg);
                    }
                });
    }


    @OnClick({R.id.mTvStartTime, R.id.mTvEndTime, R.id.mTvSearch})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.mTvStartTime:
                if(mIsAll){
                    if(mIsCattle){
                        showDateHourDialog(true);
                    }else {
                        showDateDialog(true);
                    }
                }else {
                    showDateHourDialog(true);
                }

                break;
            case R.id.mTvEndTime:
                if(mIsAll){
                    if(mIsCattle){
                        showDateHourDialog(false);
                    }else {
                        showDateDialog(false);
                    }
                }else {
                    showDateHourDialog(false);
                }
                break;
            case R.id.mTvSearch:
                if(mIsAll) {
                    if(mIsCattle){
                        //捕牛的下单
                        int diffHour = HnDateUtils.getDiffHour(mEndHourTime, mStartHourTime);
                        if (diffHour <= 0) {
                            HnToastUtils.showToastShort("结束时间不能小于开始时间");
                            return;
                        }
                        if (diffHour > 24) {
                            HnToastUtils.showToastShort("查询间隔不能超过24小时");
                            return;
                        }
                        int diffDay2 = HnDateUtils.getDiffDay(HnDateUtils.dateFormat(System.currentTimeMillis() / 1000 + "", "yyyy-MM-dd"), mStartTime);
                        if (diffDay2 > 30) {
                            HnToastUtils.showToastShort("只能查询近30天记录");
                            return;
                        }

                        //调用捕牛下单的接口
                        getCattleWater();
                    }else {
                        int diffDay = HnDateUtils.getDiffDay(mEndTime, mStartTime);
                        if (diffDay < 0) {
                            HnToastUtils.showToastShort("结束时间不能小于开始时间");
                            return;
                        }
                        if (diffDay > 7) {
                            HnToastUtils.showToastShort("查询间隔不能超过七天");
                            return;
                        }
                        int diffDay2 = HnDateUtils.getDiffDay(HnDateUtils.dateFormat(System.currentTimeMillis() / 1000 + "", "yyyy-MM-dd"), mStartTime);
                        if (diffDay2 > 90) {
                            HnToastUtils.showToastShort("只能查询近90天记录");
                            return;
                        }

                        HnRoomEarningsDayActivity.luncher(this, mRoomId, mStartTime, mEndTime);
                    }
                }else {
                    int diffHour = HnDateUtils.getDiffHour(mEndHourTime, mStartHourTime);
                    if (diffHour <= 0) {
                        HnToastUtils.showToastShort("结束时间不能小于开始时间");
                        return;
                    }
                    if (diffHour > 24) {
                        HnToastUtils.showToastShort("查询间隔不能超过24小时");
                        return;
                    }
                    int diffDay2 = HnDateUtils.getDiffDay(HnDateUtils.dateFormat(System.currentTimeMillis() / 1000 + "", "yyyy-MM-dd"), mStartTime);
                    if (diffDay2 > 30) {
                        HnToastUtils.showToastShort("只能查询近30天记录");
                        return;
                    }

                    HnRoomEarningsHourActivity.luncher(this, mRoomId, mStartHourTime, mEndHourTime);

                }
                break;
        }
    }

    private void getCattleWater(){
        showDoing("",null);
        OkGo.<HnRoomEarningCattleHourModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_CATTLE_WATERHOUR))
                .params("room_id", mRoomId)
                .params("start_date", mStartHourTime)
                .params("end_date", mEndHourTime)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomEarningCattleHourModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomEarningCattleHourModel model, String response) {
                        if (isFinishing()) return;
                        done();
                        if(model==null||model.getD()==null||model.getD().getSum_cattle_coin().isEmpty()){
                            mTvCattle.setVisibility(View.INVISIBLE);
                            return;
                        }

                        mTvCattle.setVisibility(View.VISIBLE);
                        mTvCattle.setText("套索下单："+model.getD().getSum_cattle_coin()+ HnAppConfigUtil.getmConfihBean().getCoin_name());
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (isFinishing()) return;
                        done();
                        mTvCattle.setVisibility(View.INVISIBLE);
                        HnToastUtils.showCenterToast(msg);
                    }
                });
    }

    private void showDateDialog(boolean isStart) {
        selectStartTime = isStart;
        if (mDateDialog == null) {
            mDateDialog = new HnDatePickerDialog(this,true);
            mDateDialog.setBirthdayListener((year, months, day) -> {
                if (TextUtils.isEmpty(year) || TextUtils.isEmpty(months) || TextUtils.isEmpty(day))
                    return;
                int daynum = Integer.parseInt(day);
                String mDay = "01";
                if (daynum < 10) mDay = "0" + daynum;
                else mDay = daynum + "";


                int month = Integer.parseInt(months);
                String mMonth = "01";
                if (month < 10) mMonth = "0" + month;
                else mMonth = month + "";

                if (selectStartTime) {
                    mStartTime = year + "-" + mMonth + "-" + mDay;
                    mTvStartTime.setText(mStartTime);
                } else {
                    mEndTime = year + "-" + mMonth + "-" + mDay;
                    mTvEndTime.setText(mEndTime);
                }
            });
        }
        mDateDialog.show();

    }
    private void showDateHourDialog(boolean isStart) {
        selectStartTime = isStart;
        if (mDateHourDialog == null) {
            mDateHourDialog = new HnDateHourPickerDialog(this,true);
            mDateHourDialog.setBirthdayListener((year, months, day,hour) -> {
                if (TextUtils.isEmpty(year) || TextUtils.isEmpty(months) || TextUtils.isEmpty(day))
                    return;
                int daynum = Integer.parseInt(day);
                String mDay = "01";
                if (daynum < 10) mDay = "0" + daynum;
                else mDay = daynum + "";


                int month = Integer.parseInt(months);
                String mMonth = "01";
                if (month < 10) mMonth = "0" + month;
                else mMonth = month + "";

                if (selectStartTime) {
                    mStartHourTime = year + "-" + mMonth + "-" + mDay+" "+hour+":00:00";
                    mTvStartTime.setText(mStartHourTime);
                } else {
                    mEndHourTime = year + "-" + mMonth + "-" + mDay+" "+hour+":00:00";
                    mTvEndTime.setText(mEndHourTime);
                }
            });
        }
        mDateHourDialog.show();

    }


    public void getHourData() {
        showDoing("",null);
        OkGo.<HnRoomEarningHourModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_WATERHOUR))
                .params("room_id", mRoomId)
                .params("start_date", mStartHourTime)
                .params("end_date", mEndHourTime)
                .params("hour", 1)
                .isMultipart(true)
                .execute(new JsonCallback<HnRoomEarningHourModel>() {
                    @Override
                    public void onRequestSuccess(HnRoomEarningHourModel model, String response) {
                        if (isFinishing()) return;
                        done();
                      if(model==null||model.getD()==null||model.getD().getStat()==null){
                          return;
                      }
                        mHourBean=model.getD().getHour();
                      setHourMsg();
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        if (isFinishing()) return;
                        done();
                        HnToastUtils.showCenterToast(msg);
                    }
                });
    }
    private void setHourMsg(){
        if(mHourBean==null){
            getHourData();
            return;
        }
        mTvHourEarning.setText(mHourBean.getRoom_stat_consume_coin());
        mTvHourPeople.setText(mHourBean.getRoom_stat_enter_user_count());

//        mTvHourPayNew.setText(String.format("付费新用户：%1s",mHourBean.getRoom_stat_new_user_count()));
//        mTvHourPayNewCoin.setText(String.format("新用户消费：%1s",mHourBean.getRoom_stat_new_consume_coin()));
//        mTvHourPayOld.setText(String.format("付费老用户：%1s",mHourBean.getRoom_stat_old_user_count()));
//        mTvHourPayOldCoin.setText(String.format("老用户消费：%1s",mHourBean.getRoom_stat_old_consume_coin()));
    }
}
