package com.yuyin.live.live.fragment;

import android.os.Bundle;

import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;

import com.hn.library.control.HnUserControl;
import com.hn.library.recycler.HnGridLayoutManager;
import com.hn.library.utils.HnToastUtils;
import com.hn.library.utils.HnUiUtils;
import com.hn.library.recycler.HnMeaRecyclerView;
import com.hn.library.recycler.HnSpacesGridDecoration;
import com.reslibrarytwo.event.HnRecomRoomViewEvent;
import com.yuyin.live.R;
import com.yuyin.live.live.adapter.LiveRoomMicSeatNormalAdapter;
import com.yuyin.live.live.dialog.HnLiveRoomMicOperateDialog;
import com.yuyin.live.live.dialog.LiveRoomCharmRuleDialog;
import com.yuyin.live.room.TtRoomConstans;
import com.yuyin.live.room.activity.HnRoomOnlineUserActivity;
import com.yuyin.live.room.entity.HnMicSeatLocationEntity;
import com.yuyin.live.room.entity.HnMicSeatVacancy;
import com.yuyin.live.room.entity.HnRoomImGiftMsgEntity;
import com.yuyin.live.room.entity.HnRoomImMsgEntity;
import com.yuyin.live.room.fragment.micseat.HnBaseMicSeatFragment;
import com.yuyin.live.room.model.TtEnterRoomMessageModel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import butterknife.BindView;

/**
 * 正常房间八个麦位
 */
public class LiveNormalMicSeatFragment extends HnBaseMicSeatFragment {
    @BindView(R.id.mRecycler)
    HnMeaRecyclerView mRecyclerMic;
    private List<HnMicSeatVacancy> mMicData = new ArrayList<>();
    private List<HnMicSeatLocationEntity> mMicLocationData = new ArrayList<>();
    private LiveRoomMicSeatNormalAdapter mMicAdapter;
    /**
     * 房间信息
     */
    private TtEnterRoomMessageModel.DBean mRoomBean;
    private boolean isFirstJoin = true;
    private String mRoomId;
    private HnGridLayoutManager mLayoutManager;

    private boolean meIsHost = false;//自己是不是主播

    private int can_use_seat_count  = 0;//可以使用的麦位


    public static LiveNormalMicSeatFragment newInstance(String roomId, TtEnterRoomMessageModel.DBean bean, boolean mIsJoin,boolean meIsHost) {
        Bundle bundle = new Bundle();
        LiveNormalMicSeatFragment fragment = new LiveNormalMicSeatFragment();
        bundle.putString("roomId", roomId);
        bundle.putParcelable("bean", bean);
        bundle.putBoolean("join", mIsJoin);
        bundle.putBoolean("meIsHost", meIsHost);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public int getContentViewId() {
        return R.layout.fragment_live_room_normal_mic_seat;
    }

    @Override
    public void initView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mRoomId = getArguments().getString("roomId");
        mRoomBean =  getArguments().getParcelable("bean");
        isFirstJoin = getArguments().getBoolean("join", mRoomBean.isFirstJoin());
        meIsHost = getArguments().getBoolean("meIsHost");

        mLayoutManager = new HnGridLayoutManager(mActivity, 4);
        mRecyclerMic.setLayoutManager(mLayoutManager);
        mRecyclerMic.addItemDecoration(new HnSpacesGridDecoration(2, false, 4));
        mRecyclerMic.setHasFixedSize(true);
    }

    @Override
    protected void initData() {
        //初始化麦位
        if (mRoomBean != null){
            if (meIsHost){
                hostAddMicData();
            }else {
                userAddMicData();
            }
        }

        for (int i = 0; i < 8; i++) {
            mMicLocationData.add(new HnMicSeatLocationEntity());
        }

        mMicAdapter = new LiveRoomMicSeatNormalAdapter(mMicData, mActivity, mRoomBean.getRoom_category());
        mMicAdapter.setShowHeart(mRoomBean.getRoom_heart_stat_open_flg());
        mRecyclerMic.setAdapter(mMicAdapter);
        mMicAdapter.setOnItemClickListener((position, vacancy) -> {
            if (!showCanClickTouch()) return;
            micAdapterItemClick(vacancy, position);
        });
        mRecyclerMic.postDelayed(() -> {
            if (mActivity == null || mActivity.isFinishing()) return;
            getRecyclerItemLocation();
        }, 1000);
    }

    //用户视角麦上有人添加麦位
    private void userAddMicData() {
        if (mRoomBean.getRoom_seat() != null) {
            if (mRoomBean.getRoom_seat().size() <= 0) return;
            mMicData.clear();
            String cpUserId = "";
            if (mRoomBean.getLike_cp() != null && !TextUtils.isEmpty(mRoomBean.getLike_cp().getCp_user_id())){
                cpUserId = mRoomBean.getLike_cp().getCp_user_id();
            }
            for (int i = 0; i < mRoomBean.getRoom_seat().size(); i++) {
                if (!"0".equals(mRoomBean.getRoom_seat().get(i).getRoom_seat_number())) {//不是主持位
                    HnMicSeatVacancy vacancy = new HnMicSeatVacancy(mRoomBean.getRoom_seat().get(i));
                    if (!TextUtils.isEmpty(cpUserId)){
                        if (cpUserId.equals(mRoomBean.getRoom_seat().get(i).getUser_id())){
                            mRoomBean.getRoom_seat().get(i).setCp(true);
                        }
                    }
                    if (mRoomBean.getRoom_seat().get(i).haveUser()){//只添加有人的麦位
                        mMicData.add(vacancy);
                    }
                }
            }
        }
    }
    //pos :0,1,2,3
    //seat:1,2,3,n   原来seatNum=可使用3个 ，mMicData.size() = 4个，入参seatNum = 8，可使用=8个,新增5个麦位
    //房主视角，升级后心跳返回可使用的麦位数
    public void addHostMicData(int seatNum){
        if (seatNum > 0 && seatNum >= mMicData.size()){
            int add_num = seatNum - mMicData.size() + 1;//新增的麦位数
            for (int i = 0;i < add_num;i++){
                if (mMicData.size() <= 7){
                    HnMicSeatVacancy vacancy = new HnMicSeatVacancy();
                    vacancy.getSeat().setUser_id("0");
                    vacancy.getSeat().setRoom_seat_open_flg("Y");
                    mMicData.add(seatNum - add_num,vacancy);
                }else {
                    mMicData.get(mMicData.size()-1).getSeat().setRoom_seat_open_flg("Y");
                }
            }
            if (mMicAdapter != null) {
                mMicAdapter.notifyDataSetChanged();
            }
//            updateSeatData();
        }
    }

    @Override
    public void openHeadSvga(boolean open) {
    }

    //房主添加麦位
    private void hostAddMicData() {
        if (!TextUtils.isEmpty(mRoomBean.getCan_use_seat_count())){
            //当前房间可用麦位
            can_use_seat_count = Integer.parseInt(mRoomBean.getCan_use_seat_count());
//            if (can_use_seat_count <= 7){
//                can_use_seat_count = can_use_seat_count + 1;//+1个锁着的麦位
//            }

            if (mRoomBean.getRoom_seat() != null) {
                mMicData.clear();
                String cpUserId = "";
                if (mRoomBean.getLike_cp() != null && !TextUtils.isEmpty(mRoomBean.getLike_cp().getCp_user_id())){
                    cpUserId = mRoomBean.getLike_cp().getCp_user_id();
                }

                for (int i = 0; i < can_use_seat_count + 1; i++) {// 再+1去掉主持位
                    if (!"0".equals(mRoomBean.getRoom_seat().get(i).getRoom_seat_number())) {
                        if (!mRoomBean.getRoom_seat().get(i).haveUser()){
                            HnMicSeatVacancy vacancy = new HnMicSeatVacancy(mRoomBean.getRoom_seat().get(i));
                            vacancy.setShow(true);
//                            if (can_use_seat_count <= 7 && can_use_seat_count == i){
//                                //麦位小于8且是最后一个麦位，默认锁麦
//                                vacancy.getSeat().setUser_id("0");
//                                vacancy.getSeat().setRoom_seat_open_flg("N");
//                            }
                            mMicData.add(vacancy);
                        }else {
                            //麦上有人
                            HnMicSeatVacancy vacancy = new HnMicSeatVacancy(mRoomBean.getRoom_seat().get(i));
                            if (!TextUtils.isEmpty(cpUserId)){
                                if (cpUserId.equals(mRoomBean.getRoom_seat().get(i).getUser_id())){
                                    mRoomBean.getRoom_seat().get(i).setCp(true);
                                }
                            }
                            mMicData.add(vacancy);
                        }
                    }
                }
            }
        }
    }

    private void getRecyclerItemLocation() {
        if (mRecyclerMic != null)
            mRecyclerMic.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                @Override
                public void onGlobalLayout() {
                    if (getActivity() == null) return;
                    if (mRecyclerMic != null && mRecyclerMic.getMeasuredHeight() > 10) {
                        for (int i = 0; i < mMicAdapter.getItemCount(); i++) {
                            RecyclerView.ViewHolder holder = mRecyclerMic.findViewHolderForAdapterPosition(i);
                            if (holder != null && holder instanceof LiveRoomMicSeatNormalAdapter.ViewHolder) {
                                LiveRoomMicSeatNormalAdapter.ViewHolder viewHolder = (LiveRoomMicSeatNormalAdapter.ViewHolder) holder;
                                int[] location = new int[2];
                                viewHolder.mIvHead.getLocationOnScreen(location);
                                mMicLocationData.set(i, new HnMicSeatLocationEntity(location[0], location[1]));
                            }
                        }
                        getActivity().getWindow().getDecorView().getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    }
                }
            });
    }

    /**
     * 更新某个位置的坐标
     */
    public synchronized void updateLocation(int position){
        if (mRecyclerMic != null)
            mRecyclerMic.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                @Override
                public void onGlobalLayout() {
                    if (getActivity() == null) return;
                    if (mRecyclerMic != null && mRecyclerMic.getMeasuredHeight() > 10) {
                        for (int i = 0; i < mMicAdapter.getItemCount(); i++) {
                            RecyclerView.ViewHolder holder = mRecyclerMic.findViewHolderForAdapterPosition(i);
                            if (holder != null && holder instanceof LiveRoomMicSeatNormalAdapter.ViewHolder) {
//                                if (position == i){
                                    LiveRoomMicSeatNormalAdapter.ViewHolder viewHolder = (LiveRoomMicSeatNormalAdapter.ViewHolder) holder;
                                    int[] location = new int[2];
                                    viewHolder.mIvHead.getLocationOnScreen(location);
//                                    mMicLocationData.set(position, new HnMicSeatLocationEntity(location[0], location[1]));
                                    mMicLocationData.set(i, new HnMicSeatLocationEntity(location[0], location[1]));
//                                    break;
//                                }
                            }
                        }
                        getActivity().getWindow().getDecorView().getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    }
                }
            });
    }

    /**
     * 更新麦位上的西皮信息
     */
    public synchronized void updateMicCpInfo(String newCpUserId){
        if (mMicData == null) return;
        if (mMicData.size() <= 0) return;
        for (int i = 0;i < mMicData.size();i++){
            if (mMicData.get(i).getSeat() == null) continue;
            if (TextUtils.isEmpty(mMicData.get(i).getSeat().getUser_id())) continue;
            boolean isCp = mMicData.get(i).getSeat().getUser_id().equals(newCpUserId);
            if (mMicData.get(i).getSeat().isCp() != isCp) {
                mMicData.get(i).getSeat().setCp(isCp);
                if (mMicAdapter != null) mMicAdapter.notifyItemChanged(i);
            }
        }

    }

    /**
     * 麦位点击
     *
     * @param vacancy
     * @param position
     */
    private synchronized void micAdapterItemClick(HnMicSeatVacancy vacancy, int position) {
        if (position >= mMicData.size()) return;
        if (vacancy == null || vacancy.getSeat() == null || "0".equals(vacancy.getSeat().getUser_id())) {
//            if (TtRoomConstans.userIsSuperAdmin(mRoomBean.getUser_role_flg())) {
//                return;
//            }
            /**
             * 该位置无人，房主一定在麦上
             */
            if (-1 == getMineSeatPosition()) {//不在麦上，不是房主
                if (vacancy != null){
                    if (vacancy.getSeat() != null){
                        if (vacancy.getSeat().haveUser()){
                            if (mSeatController != null){
                                mSeatController.onShowUserMessageDialig(mMicData.get(position).getSeat().getUser_id(), false);
                            }
                        }
                    }
                }
            } else if (0 == getMineSeatPosition()) {//我是主持
                //1.麦上无人，抱用户上麦
                //2.锁麦，弹窗
                if (vacancy != null){
                    if (vacancy.getSeat() != null){
                        if (!TextUtils.isEmpty(vacancy.getSeat().getRoom_seat_open_flg())){
                            if ("N".equals(vacancy.getSeat().getRoom_seat_open_flg())){
                                if (mRoomBean != null){
                                    if (mRoomBean.getSeat_config() != null){
                                        LiveRoomCharmRuleDialog.newInstance(mRoomBean.getSeat_config()).show(getChildFragmentManager(),"liveRoomRuleDialog");
                                    }
                                }
                            }else {
                                HnLiveRoomMicOperateDialog
                                        .newInstance(vacancy.getSeat().getRoom_seat_open_flg(),
                                                mRoomBean.getRoom_heart_stat_open_flg(),
                                                vacancy.getSeat().getRoom_seat_count_down_duration())
                                        .setOnItemClickListener(new HnLiveRoomMicOperateDialog.OnItemClickListener() {
                                            @Override
                                            public void onTimer(boolean isStart) { }
                                            @Override
                                            public void onClearHeartbeat() { }
                                            @Override
                                            public void onClick(boolean isLock, boolean lockOpen) {
                                                if (!isLock) {
                                                    //房主点击空位抱用户上麦
                                                    HnRoomOnlineUserActivity.luncher(mActivity, mRoomId, mRoomBean, position + 1,false);
                                                }
                                            }
                                        }).show(mActivity.getSupportFragmentManager(), "micOperate");
                            }
                        }
                    }
                }

            } else {
                /**
                 * 其他麦上的用户
                 * 自由麦可改变位置
                 * 排麦不做操作
                 */
                if (TtRoomConstans.ROOM_MODEL_FREE.equals(mRoomBean.getRoom_live_model())) {
                    if ("N".equals(vacancy.getSeat().getRoom_seat_open_flg())) {
                        HnToastUtils.showToastShort(HnUiUtils.getString(R.string.this_seat_do_not_mic));
                    } else {
                        if (mSeatController != null)
                            mSeatController.onChangeMicSeatNumber(getMineSeatPosition(), position + 1);

                    }
                }
            }
        } else{
            if (mSeatController != null){
                mSeatController.onShowUserMessageDialig(mMicData.get(position).getSeat().getUser_id(), false);
            }
        }
    }

    @Override
    public void seatMicSeatDate(List<HnMicSeatVacancy> micData) {
        if (mMicAdapter != null) {
            mMicAdapter.submitMicData(micData);
        } else {
            mMicData.clear();
            if (micData != null) mMicData.addAll(micData);
        }
    }

    private void updateSeatData(){
        if (mMicAdapter != null) {
            mMicAdapter.notifyDataSetChanged();
//            mMicAdapter.notifyItemRangeChanged(0,mMicAdapter.getItemCount());
        }
    }

    /**
     * 其他数据改变
     *
     * @param micData
     * @param pos
     */
    @Override
    public void notifyChangedMicSeat(List<HnMicSeatVacancy> micData, int pos) {
        if (pos != -1) {
            mMicData.set(pos, micData.get(pos));
            if (mMicAdapter != null) mMicAdapter.notifyItemChanged(pos);
        } else {
            if (mMicAdapter != null) {
                mMicAdapter.submitMicData(micData);
            } else {
                mMicData.clear();
                if (micData != null) mMicData.addAll(micData);
            }
        }
    }

    /**
     * 上下麦
     *
     * @param entity 上麦的用户
     * @param pos seat_number
     * @param upMicSeat true上麦  false下麦
     */
    @Override
    public HnMicSeatVacancy roomMicSeatUpOrDown(HnRoomImMsgEntity entity, int pos, boolean upMicSeat) {
        if (meIsHost){//我是房主
            return meIsHostRoomSeatUp(entity, pos, upMicSeat);
        }else {
            return meIsUserRoomSeatUp(entity, pos, upMicSeat);
        }
    }

    //用户视角上麦方法
    private HnMicSeatVacancy meIsUserRoomSeatUp(HnRoomImMsgEntity entity, int pos, boolean upMicSeat) {
        if (upMicSeat && pos >= 0){
            //上麦
            HnMicSeatVacancy vacancyHaveUser = null;
            if (mMicData.size() > 0){
                if (entity != null) {
                    if (entity.getData() != null) {
                        int currentSeatNum = Integer.parseInt(entity.getData().getSeat_number());//当前上麦的seat_num
                        int insertPosition = 0;//要插入的position
                        //麦上已经有人了
                        for (int i = 0;i < mMicData.size();i++){
                            //找到当前上麦的人在adapter中的位置
                            HnMicSeatVacancy vacancy = mMicData.get(i);
                            insertPosition = i;
                            if (vacancy == null) continue;
                            if (vacancy.getSeat() == null) continue;
                            if (TextUtils.isEmpty(vacancy.getSeat().getRoom_seat_number())) continue;
                            int micSeatNum = Integer.parseInt(vacancy.getSeat().getRoom_seat_number());//麦上的人的seat_number
                            if (currentSeatNum < micSeatNum){
                                /**2,4,7有人
                                 * 房主：
                                 1 2 3 4
                                 5 6 7 8
                                 用户：
                                 2 4 7
                                 用户：
                                 1
                                 */
                                //当前上麦位置在前面，直接上麦
                                vacancyHaveUser = upSeat(entity,insertPosition);
                                break;
                            }else if (currentSeatNum > micSeatNum){
                                //当前上麦的位置还在后面，如果后面还有麦序，就继续循环，否则添加
                                if (i == mMicData.size()-1){
                                    //后面无人了，把当前上麦的添加进去
                                    vacancyHaveUser = upSeat(entity,insertPosition+1);
                                    break;
                                }
                            }
                        }
                    }
                }
            }else {
                //麦上无人，直接添加
                vacancyHaveUser = upSeat(entity,0);
            }
            updateLocation(pos);
            return vacancyHaveUser;
        }else{
            if (pos == -1) {
                //主持下麦
                //主播掉线
//                for (int i = 0; i < mMicData.size(); i++) {
//                    mMicData.get(i).getSeat().setUser_avatar_frame("0");
//                    mMicData.get(i).getSeat().setUser_frame_source(null);
//                    mMicData.get(i).getSeat().setUser_sound_wave_source("");
//                    mMicData.get(i).getSeat().setUser_avatar("");
//                    mMicData.get(i).getSeat().setUser_nickname("");
//                    mMicData.get(i).getSeat().setUser_id("0");
//                    mMicData.get(i).getSeat().setUser_gender("");
//                }
//                updateSeatData();
            } else {
                //用户下麦，移除
                Iterator<HnMicSeatVacancy> iterator = mMicData.iterator();
                while (iterator.hasNext()){
                    HnMicSeatVacancy vacancy = iterator.next();
                    if (vacancy.getSeat() == null) continue;
                    if (TextUtils.isEmpty(vacancy.getSeat().getRoom_seat_number())) continue;
                    if (vacancy.getSeat().getRoom_seat_number().equals(pos+1+"")){
                        mMicData.remove(vacancy);
                        if (vacancy.getAnimator() != null) {
                            vacancy.getAnimator().forceStop();
                        }
                        break;
                    }
                }
                updateSeatData();
            }
            return null;
        }


    }

    //房主视角上麦方法
    private HnMicSeatVacancy meIsHostRoomSeatUp(HnRoomImMsgEntity entity, int pos, boolean upMicSeat){
        if (upMicSeat && pos >= 0) {
            HnMicSeatVacancy vacancy = mMicData.get(Integer.parseInt(entity.getData().getSeat_number()) - 1);
            if (vacancy.getSeat() == null) {
                vacancy.setSeat(new TtEnterRoomMessageModel.DBean.RoomSeatBean());
                vacancy.getSeat().setRoom_seat_voice_flg("Y");
                vacancy.getSeat().setRoom_seat_open_flg("Y");
            }
            vacancy.getSeat().setRoom_seat_voice_flg(entity.getData().getRoom_seat_voice_flg());
            vacancy.getSeat().setRoom_seat_number(entity.getData().getSeat_number());
            vacancy.getSeat().setUser_id(entity.getData().getFuser().getUser_id());
            vacancy.getSeat().setUser_avatar(entity.getData().getFuser().getUser_avatar());
            vacancy.getSeat().setUser_nickname(entity.getData().getFuser().getUser_nickname());
            vacancy.getSeat().setUser_gender(entity.getData().getFuser().getUser_gender());
            vacancy.getSeat().setUser_avatar_frame(entity.getData().getFuser().getUser_avatar_frame());
            vacancy.getSeat().setUser_frame_source(entity.getData().getFuser().getUser_frame_source());
            vacancy.getSeat().setUser_sound_wave_source(entity.getData().getFuser().getUser_sound_wave_source());
            vacancy.getSeat().setCp(entity.getData().getFuser().isCp());
            vacancy.getSeat().setUser_avatar_frame_svga(entity.getData().getFuser().getUser_avatar_frame_svga());

            vacancy.setShow(true);
            if (mMicAdapter != null) mMicAdapter.notifyItemChanged(pos);
            return vacancy;
        } else {
            if (pos == -1) {
                //主持上麦
//                for (int i = 0; i < mMicData.size(); i++) {
//                    mMicData.get(i).getSeat().setUser_avatar_frame("0");
//                    mMicData.get(i).getSeat().setUser_frame_source(null);
//                    mMicData.get(i).getSeat().setUser_sound_wave_source("");
//                    mMicData.get(i).getSeat().setUser_avatar("");
//                    mMicData.get(i).getSeat().setUser_nickname("");
//                    mMicData.get(i).getSeat().setUser_id("0");
//                    mMicData.get(i).getSeat().setUser_gender("");
//                }
//                updateSeatData();
            } else {
                HnMicSeatVacancy vacancy = mMicData.get(pos);
                vacancy.getSeat().setUser_id("0");
                vacancy.getSeat().setUser_avatar("");
                vacancy.getSeat().setUser_nickname("");
                vacancy.getSeat().setUser_avatar_frame("0");
                vacancy.getSeat().setUser_frame_source(null);
                vacancy.getSeat().setUser_avatar_frame_svga(null);
                vacancy.getSeat().setUser_sound_wave_source("");
                vacancy.getSeat().setUser_gender("");
                vacancy.getSeat().setCp(false);
                vacancy.setShow(true);
                if (vacancy.getAnimator() != null) vacancy.getAnimator().forceStop();
                if (mMicAdapter != null) mMicAdapter.notifyItemChanged(pos);
            }


            return null;
        }
    }

    //添加上麦
    private HnMicSeatVacancy upSeat(HnRoomImMsgEntity entity,int position){
        HnMicSeatVacancy vacancy = new HnMicSeatVacancy();
        vacancy.setSeat(new TtEnterRoomMessageModel.DBean.RoomSeatBean());
        vacancy.getSeat().setRoom_seat_voice_flg("Y");
        vacancy.getSeat().setRoom_seat_open_flg("Y");
        vacancy.getSeat().setRoom_seat_voice_flg(entity.getData().getRoom_seat_voice_flg());
        vacancy.getSeat().setUser_avatar_frame_svga(entity.getData().getFuser().getUser_avatar_frame_svga());
        vacancy.getSeat().setRoom_seat_number(entity.getData().getSeat_number());
        vacancy.getSeat().setUser_id(entity.getData().getFuser().getUser_id());
        vacancy.getSeat().setUser_avatar(entity.getData().getFuser().getUser_avatar());
        vacancy.getSeat().setUser_nickname(entity.getData().getFuser().getUser_nickname());
        vacancy.getSeat().setUser_gender(entity.getData().getFuser().getUser_gender());
        vacancy.getSeat().setUser_avatar_frame(entity.getData().getFuser().getUser_avatar_frame());
        vacancy.getSeat().setUser_frame_source(entity.getData().getFuser().getUser_frame_source());
        vacancy.getSeat().setUser_sound_wave_source(entity.getData().getFuser().getUser_sound_wave_source());
        vacancy.getSeat().setCp(entity.getData().getFuser().isCp());
        vacancy.getSeat().setIs_last_month_super_user(entity.getData().getFuser().getIs_last_month_super_user());
        mMicData.add(position,vacancy);
        updateSeatData();
        return vacancy;
    }

    /**
     * 用户自由麦修改座位
     *
     * @param newSeat
     * @param oldSeat
     */
    @Override
    public void userChangeMicSeat(int newSeat, int oldSeat) {

        mMicData.get(newSeat - 1).setSeatIndex(oldSeat + "");
        mMicData.get(oldSeat - 1).setSeatIndex(newSeat + "");


        String room_seat_voice_flg = mMicData.get(newSeat - 1).getSeat().getRoom_seat_voice_flg();
        mMicData.get(newSeat - 1).getSeat().setRoom_seat_voice_flg(mMicData.get(oldSeat - 1).getSeat().getRoom_seat_voice_flg());
        mMicData.get(oldSeat - 1).getSeat().setRoom_seat_voice_flg(room_seat_voice_flg);

        int time = mMicData.get(newSeat - 1).getSeat().getRoom_seat_count_down_duration();
        mMicData.get(newSeat - 1).getSeat().setRoom_seat_count_down_duration(mMicData.get(oldSeat - 1).getSeat().getRoom_seat_count_down_duration());
        mMicData.get(oldSeat - 1).getSeat().setRoom_seat_count_down_duration(time);

        String heartValue = mMicData.get(newSeat - 1).getSeat().getRoom_seat_heart_value();
        mMicData.get(newSeat - 1).getSeat().setRoom_seat_heart_value(mMicData.get(oldSeat - 1).getSeat().getRoom_seat_heart_value());
        mMicData.get(oldSeat - 1).getSeat().setRoom_seat_heart_value(heartValue);


        Collections.swap(mMicData, (oldSeat - 1), (newSeat - 1));

        if (mMicAdapter != null) {
            mMicAdapter.notifyItemChanged(oldSeat - 1);
            mMicAdapter.notifyItemChanged(newSeat - 1);
        }

    }

    @Override
    public synchronized void roomChangeRoomMessage(TtEnterRoomMessageModel.DBean roomChangeBean) {
        if (getActivity() == null) return;

        mRoomBean.setRoom_name(roomChangeBean.getRoom_name());
        mRoomBean.setRoom_category(roomChangeBean.getRoom_category());
        mRoomBean.setRoom_name(roomChangeBean.getRoom_name());
        mRoomBean.setRoom_cover(roomChangeBean.getRoom_cover());
        mRoomBean.setRoom_background(roomChangeBean.getRoom_background());
        mRoomBean.setRoom_live_model(roomChangeBean.getRoom_live_model());
        mRoomBean.setRoom_auth_flg(roomChangeBean.getRoom_auth_flg());
        mRoomBean.setRoom_heart_stat_open_flg(roomChangeBean.getRoom_heart_stat_open_flg());
    }

    @Override
    public void roomMicSeatVoiceChange(int pos, String flg, boolean isClick) {
        if (pos < 0 || pos >= mMicData.size()) return;
        if (isClick) {
            mMicData.get(pos).getSeat().setMine_seat_voice_flg(flg);
        } else {
            mMicData.get(pos).getSeat().setRoom_seat_voice_flg(flg);
        }
        if (mMicAdapter != null)
            mMicAdapter.notifyItemChanged(pos);
    }

    @Override
    public void roomMicSeatUserMessageChange(HnRoomImMsgEntity entity, int pos, String singleFrame, String singleSpeak) {
        if (pos < 0 || pos >= mMicData.size()) return;
        if (!TextUtils.isEmpty(singleFrame)) {
            mMicData.get(pos).getSeat().setUser_avatar_frame(HnUserControl.getInstance().getUserInfo().getUser_avatar_frame());
            mMicData.get(pos).getSeat().setUser_frame_source(HnUserControl.getInstance().getUserInfo().getUser_frame_source());
        } else if (!TextUtils.isEmpty(singleSpeak)) {
            mMicData.get(pos).getSeat().setUser_sound_wave_source(entity.getData().getFuser().getUser_sound_wave_source());
        } else if (mMicData.get(pos).getSeat().getUser_id().equals(entity.getData().getFuser().getUser_id())) {
            mMicData.get(pos).getSeat().setUser_avatar_frame(entity.getData().getFuser().getUser_avatar_frame());
            mMicData.get(pos).getSeat().setUser_avatar_frame_svga(entity.getData().getFuser().getUser_avatar_frame_svga());
            mMicData.get(pos).getSeat().setUser_frame_source(entity.getData().getFuser().getUser_frame_source());
            mMicData.get(pos).getSeat().setUser_sound_wave_source(entity.getData().getFuser().getUser_sound_wave_source());
            mMicData.get(pos).getSeat().setUser_avatar(entity.getData().getFuser().getUser_avatar());
            mMicData.get(pos).getSeat().setUser_nickname(entity.getData().getFuser().getUser_nickname());
        }
        if (mMicAdapter != null) mMicAdapter.notifyItemChanged(pos);
    }

    @Override
    public void roomMicSeatEmoticon(HnRoomImMsgEntity entity, int pos) {
        if (pos < 0 || pos >= mMicData.size()||mMicData.get(pos).getSeat()==null) return;
        mMicData.get(pos).getSeat().getEmojiEmojiIds().add(entity.getData().getEmoticon_id());
        if (mMicAdapter != null) mMicAdapter.notifyItemChanged(pos);
    }

    @Override
    public void roomMicSeatMagical(String url, int pos) {
        if (pos < 0){
            //观众视角
            pos = 0 - pos + 1;//这里是seat_num
            if (mMicData.size() > 0){
                for (int i = 0;i < mMicData.size();i++){
                    HnMicSeatVacancy vacancy = mMicData.get(i);
                    if (vacancy == null) continue;
                    if (vacancy.getSeat() == null) continue;
                    if (TextUtils.isEmpty(vacancy.getSeat().getRoom_seat_number())) continue;
                    if (vacancy.getSeat().getRoom_seat_number().equals(pos+"")){
                        //seat_num一样，这才是真正的pos
                        pos = i;
                        mMicData.get(pos).getSeat().getMagicalUrls().add(url);
                        if (mMicAdapter != null) mMicAdapter.notifyItemChanged(pos);
                        break;
                    }
                }
            }
        }else {
            //房主视角
            if (pos >= mMicData.size()||mMicData.get(pos).getSeat()==null) return;
            mMicData.get(pos).getSeat().getMagicalUrls().add(url);
            if (mMicAdapter != null) mMicAdapter.notifyItemChanged(pos);
        }
    }

    /**
     * 锁麦
     *
     * @param flg
     */
    @Override
    public void roomMicSeatLock(int pos, String flg) {
        if (pos < 0 || pos >= mMicData.size()) return;
        mMicData.get(pos).getSeat().setRoom_seat_open_flg(flg);
        if (mMicAdapter != null){
            mMicAdapter.notifyItemChanged(pos);
        }
    }

    /**
     * 是否显示心动值
     *
     * @param showHeart
     */
    @Override
    public void setShowHeart(String showHeart) {
        if (mMicAdapter != null) {
            mMicAdapter.setShowHeart(showHeart);
            updateSeatData();
        }
    }

    /**
     * 心动值
     *
     * @param pos
     * @param coin
     */
    @Override
    public void roomMicSeatHeartCoin(HnRoomImMsgEntity entity, int pos, String coin) {
        if (pos == -1 && entity != null) {
            for (TtEnterRoomMessageModel.DBean.RoomSeatBean roomSeatBean : entity.getData().getRoom_seat()) {
                int seat = Integer.parseInt(roomSeatBean.getRoom_seat_number());
                if (seat > 0 && (seat - 1) < mMicData.size()) {
                    mMicData.get(seat - 1).getSeat().setRoom_seat_heart_value(roomSeatBean.getRoom_seat_heart_value());
                }
            }
            updateSeatData();
        } else {
            if (pos < 0 || pos >= mMicData.size()) return;
            mMicData.get(pos).getSeat().setRoom_seat_heart_value(coin);
            if (mMicAdapter != null) mMicAdapter.notifyItemChanged(pos);
        }
    }
    @Override
    public void roomMicSeatHeartCoinGift(HnRoomImGiftMsgEntity.DataBean entity, int pos, String coin) {
        if (pos == -1 && entity != null) {
            for (HnRoomImGiftMsgEntity.DataBean.RoomSeatBean roomSeatBean : entity.getRoom_seat()) {
                int seat = Integer.parseInt(roomSeatBean.getRoom_seat_number());
                if (seat > 0 && (seat - 1) < mMicData.size()) {
                    mMicData.get(seat - 1).getSeat().setRoom_seat_heart_value(roomSeatBean.getRoom_seat_heart_value());
                }
            }
            updateSeatData();
        } else {
            if (pos < 0 || pos >= mMicData.size()) return;
            mMicData.get(pos).getSeat().setRoom_seat_heart_value(coin);
            if (mMicAdapter != null) mMicAdapter.notifyItemChanged(pos);
        }
    }


    /**
     * 倒计时
     *
     * @param time
     * @param pos
     */
    @Override
    public void roomMicSearCountDown(int time, int pos) {
        if (pos < 0 || pos >= mMicData.size()) return;
        mMicData.get(pos).getSeat().setRoom_seat_count_down_duration(time);
        if (mMicAdapter != null) mMicAdapter.notifyItemChanged(pos);
    }

    @Override
    public void startAnimations(int pos) {
        if (pos < 0 || pos >= mMicData.size()) return;
        mMicData.get(pos).startAnimation();
    }

    @Override
    public void forceStopAllAnimations() {
        if (mMicAdapter != null) {
            mMicAdapter.forceStopAllAnimations();
        }
    }

    @Override
    public void cancelAllTimers() {
        if (mMicAdapter != null) mMicAdapter.cancelAllTimers();
    }

    private int getMineSeatPosition() {
        return roomGetMineMicPosition();
    }

    @Override
    public int roomGetMineMicPosition() {
        if (mSeatController != null) {
            return mSeatController.getMineMicSeatPosition();
        } else if (getParentFragment() instanceof LiveRoomFragment) {
            return ((LiveRoomFragment) getParentFragment()).getMineSeatPosition();
        }
        return -1;
    }

    @Override
    public List<HnMicSeatVacancy> getMicSeatUserData() {
        return mMicData;
    }

    @Override
    public List<HnMicSeatLocationEntity> getMicSeatUserLocationData() {
        return mMicLocationData;
    }

    @Override
    public void setWaitNumState(String waitCount, int isExit, String waitLocation) {
        if (mRoomBean != null) {
            mRoomBean.getNew_room_seat_wait_count().setOrdinary(Integer.parseInt(waitCount));
            mRoomBean.setNew_wait_location(waitLocation);
            if (0 == isExit) {
                mRoomBean.setWait_flg("Y");
            } else if (1 == isExit) {
                mRoomBean.setWait_flg("N");
            }
        }
    }

    @Override
    public HnRecomRoomViewEvent getRoomUserMicId(String roomAndUserId) {
        if(TextUtils.isEmpty(roomAndUserId))return null;
        View view = null;
        int pos=-1;
        String userId = null;
        for (int i = 0; i < mMicData.size(); i++) {
            if(roomAndUserId.startsWith(mRoomId + "_" + mMicData.get(i).getSeat().getUser_id())
                    || roomAndUserId.equals(mMicData.get(i).getSeat().getUser_id())) {
                if (mRecyclerMic.findViewHolderForAdapterPosition(i) != null){
                    view=  ((LiveRoomMicSeatNormalAdapter.ViewHolder) mRecyclerMic.findViewHolderForAdapterPosition(i)).mRlHead;
                }
                pos=i;
                userId=mMicData.get(i).getSeat().getUser_id();
                break;
            }
        }
        if(view==null||-1==pos||TextUtils.isEmpty(userId)||"0".equals(userId))return null;

        return  new HnRecomRoomViewEvent(view,userId, isLeftMicSeat(pos));
    }

    //隐藏其他麦位
    public synchronized void hideOtherMic(){
        if (mMicData.size() > 0){
            Iterator<HnMicSeatVacancy> iterator = mMicData.iterator();
            while (iterator.hasNext()){
                HnMicSeatVacancy vacancy = iterator.next();
                if (vacancy.getSeat() == null) break;
                if (!vacancy.getSeat().haveUser()){
                    mMicData.remove(vacancy);
                }
            }
            updateSeatData();
        }
    }
}
