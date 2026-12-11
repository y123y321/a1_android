package com.yuyin.live.biz;

import android.annotation.SuppressLint;

import androidx.annotation.NonNull;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.JsonCallback;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.HnLiveRoomLuckyBagLogModel;
import com.reslibrarytwo.model.HnLuckyBagConfigModel;
import com.reslibrarytwo.model.HnLuckyBagOpenModel;
import com.yuyin.live.live.adapter.HnLiveRoomLuckyBagLogGiftAdapter;

import java.util.ArrayList;
import java.util.List;

import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;

/**
 * 创建日期：2022/4/19 5:25 下午
 *
 * @author lixiaodong
 * @version 1.0
 * 类说明：丛林之星
 */
public class HnLuckyBagBiz {
    public String OPEN_LUCKY_BAG = "open_lucky_bag"; //开启福袋
    public String OPEN_LUCKY_BAG_LOG = "open_lucky_bag_log"; //福袋日志
    public String OPEN_LUCKY_BAG_CONFIG = "open_lucky_bag_config"; //福袋配置

    private BaseActivity context;
    private BaseRequestStateListener listener;

    public HnLuckyBagBiz(BaseActivity context) {
        this.context = context;
    }

    public HnLuckyBagBiz() {
    }

    public void setBaseRequestStateListener(BaseRequestStateListener listener) {
        this.listener = listener;
    }


    /**
     * 开启福袋
     *
     * @param toUserId 主播ID
     * @param number   开启数量
     */
    public void openLuckyBag(String toUserId, String number) {
        if (listener != null) {
            listener.requesting();
        }
        OkGo.<HnLuckyBagOpenModel>post(NetConstant.setHttpUrl(HnUrl.OPEN_LUCKY_BAG))
                .params("to_user_id", toUserId)
                .params("number", number)
                .isMultipart(true)
                .execute(new JsonCallback<HnLuckyBagOpenModel>() {
                    @Override
                    public void onRequestSuccess(HnLuckyBagOpenModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(OPEN_LUCKY_BAG, "", model);
                        }

                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(OPEN_LUCKY_BAG, code, msg);
                        }
                    }
                });
    }

    /**
     * 福袋记录
     *
     * @param isHost true 主播视角  false用户视角
     */
    public void getLuckyBagLog(boolean isHost) {
        OkGo.<HnLiveRoomLuckyBagLogModel>post(NetConstant.setHttpUrl(HnUrl.OPEN_LUCKY_BAG_LOG))
                //type get=收到福袋，send=送出福袋
                .params("type", isHost ? "get" : "send")
                .isMultipart(true)
                .execute(new JsonCallback<HnLiveRoomLuckyBagLogModel>() {
                    @SuppressLint("CheckResult")
                    @Override
                    public void onRequestSuccess(HnLiveRoomLuckyBagLogModel model, String response) {
                        Observable.just(model)
                                .observeOn(Schedulers.io())
                                .map(new Function<HnLiveRoomLuckyBagLogModel, HnLiveRoomLuckyBagLogModel>() {
                                    @Override
                                    public HnLiveRoomLuckyBagLogModel apply(@NonNull HnLiveRoomLuckyBagLogModel data) throws Exception {
                                        if (data.getD() != null && data.getD().getList() != null) {
                                            for (HnLiveRoomLuckyBagLogModel.ListDTO listDTO : data.getD().getList()) {
                                                List<HnLiveRoomLuckyBagLogModel.UserJungleStarLogDetailDTO> newList = new ArrayList<>();
                                                if (listDTO.getUser_jungle_star_log_detail() != null) {
                                                    //每隔4条数据添加一条分割线
                                                    for (int i = 0; i < listDTO.getUser_jungle_star_log_detail().size(); i++) {
                                                        if (i % 4 == 0 && i != 0) {
                                                            HnLiveRoomLuckyBagLogModel.UserJungleStarLogDetailDTO itemDivider = new HnLiveRoomLuckyBagLogModel.UserJungleStarLogDetailDTO();
                                                            itemDivider.setItemType(HnLiveRoomLuckyBagLogGiftAdapter.ITEM_DIVIDER);
                                                            newList.add(itemDivider);
                                                        }
                                                        newList.add(listDTO.getUser_jungle_star_log_detail().get(i));
                                                    }
                                                }
                                                listDTO.setUser_jungle_star_log_detail(newList);
                                            }
                                        }
                                        return data;
                                    }
                                })
                                .subscribeOn(Schedulers.io())
                                .observeOn(AndroidSchedulers.mainThread())
                                .subscribe(result -> {
                                    if (listener != null) {
                                        listener.requestSuccess(OPEN_LUCKY_BAG_LOG, "", result);
                                    }
                                }, throwable -> {
                                    throwable.printStackTrace();
                                });
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(OPEN_LUCKY_BAG_LOG, code, msg);
                        }
                    }
                });
    }

    /**
     * 福袋配置
     */
    public void getLuckyBagConfig(boolean isGetPool, boolean isShowLoading) {
        if (isShowLoading) {
            if (listener != null) {
                listener.requesting();
            }
        }
        OkGo.<HnLuckyBagConfigModel>post(NetConstant.setHttpUrl(HnUrl.OPEN_LUCKY_BAG_CONFIG))
                //Y=获取奖池配置，N=不获取奖池配置
                .params("get_conf", isGetPool ? "Y" : "N")
                .isMultipart(true)
                .execute(new JsonCallback<HnLuckyBagConfigModel>() {
                    @Override
                    public void onRequestSuccess(HnLuckyBagConfigModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(OPEN_LUCKY_BAG_CONFIG, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(OPEN_LUCKY_BAG_CONFIG, code, msg);
                        }
                    }
                });
    }


}
