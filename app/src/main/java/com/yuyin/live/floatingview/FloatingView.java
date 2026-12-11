package com.yuyin.live.floatingview;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;

import androidx.core.view.ViewCompat;

import android.text.TextUtils;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;

import com.google.gson.Gson;
import com.hn.library.config.HnConstants;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnUserControl;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnServiceErrorUtil;
import com.hn.library.websocket.WebSocketCodeAndType;
import com.hn.library.websocket.WebSocketHandler;
import com.hn.library.websocket.model.WebSocketSendModel;
import com.hn.library.writelog.HnWriteLogSDCard;
import com.lzy.okgo.OkGo;
import com.orhanobut.hawk.Hawk;
import com.reslibrarytwo.bean.HnCallVoiceBean;
import com.reslibrarytwo.bean.HnRoomFloatBean;
import com.reslibrarytwo.model.BaseResponseModel;
import com.yuyin.live.floatingview.utils.EnContext;
import com.yuyin.live.room.utils.TtRoomJoinGroupUtil;

import java.util.concurrent.TimeUnit;

import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;


/**
 * @ClassName FloatingView
 * @Description 悬浮窗管理器
 * @Author Yunpeng Li
 * @Creation 2018/3/15 下午5:05
 * @Mender Yunpeng Li
 * @Modification 2018/3/15 下午5:05
 */
public class FloatingView implements IFloatingView, OnFloatClickListener {

    private EnFloatingView mEnFloatingView;
    private static volatile FloatingView mInstance;
    private FrameLayout mContainer;
    private MagnetViewListener mMagnetViewListener;

    private FloatingView() {
    }

    public static FloatingView get() {
        if (mInstance == null) {
            synchronized (FloatingView.class) {
                if (mInstance == null) {
                    mInstance = new FloatingView();
                }
            }
        }
        return mInstance;
    }

    @Override
    public synchronized FloatingView remove() {
        if (mMagnetViewListener != null) mMagnetViewListener.onRemove();
        new Handler(Looper.getMainLooper()).post(new Runnable() {
            @Override
            public void run() {
                if (mEnFloatingView == null) {
                    return;
                }
                mEnFloatingView.removeOnFloatClickListener();
                if (ViewCompat.isAttachedToWindow(mEnFloatingView) && mContainer != null) {
                    mContainer.removeView(mEnFloatingView);
                }
                mEnFloatingView = null;
            }
        });
        return this;
    }

    private void ensureMiniPlayer(Context context) {
        synchronized (this) {
            if (mEnFloatingView != null) {
                return;
            }

            mEnFloatingView = new EnFloatingView(context.getApplicationContext());

            mEnFloatingView.setOnFloatClickListener(this);
            mEnFloatingView.setLayoutParams(getParams());


            addViewToWindow(mEnFloatingView);


        }
    }

    private void ensureMiniPlayer(Context context, int layoutId, OnFloatingViewCallback onFloatingViewCallback) {
        synchronized (this) {
            if (mEnFloatingView != null) {
                return;
            }

            mEnFloatingView = new EnFloatingView(context.getApplicationContext(), layoutId, onFloatingViewCallback);
            mEnFloatingView.setOnFloatCallClickListener(new OnFloatCallClickListener() {
                @Override
                public void onCallClick() {
                    if (onFloatingViewCallback != null) {
                        onFloatingViewCallback.onViewClick();
                    }
                }
            });
            mEnFloatingView.setLayoutParams(getEndParams());
            addViewToWindow(mEnFloatingView);


        }
    }


    @Override
    public FloatingView add(String roomId) {
        ensureMiniPlayer(EnContext.get());
        if (mMagnetViewListener != null) mMagnetViewListener.onAdd(roomId);
        return this;
    }

    public FloatingView add(int layoutId, OnFloatingViewCallback onFloatingViewCallback) {
        ensureMiniPlayer(EnContext.get(), layoutId, onFloatingViewCallback);

        return this;
    }

    @Override
    public FloatingView attach(Activity activity) {
        attach(getActivityRoot(activity));
        return this;
    }

    @Override
    public FloatingView attach(FrameLayout container) {
        mHeartIsSmooth = true;
        if (container == null || mEnFloatingView == null) {
            mContainer = container;
            return this;
        }
        if (mEnFloatingView.getParent() == container) {
            return this;
        }
        if (mContainer != null && mEnFloatingView.getParent() == mContainer) {
            mContainer.removeView(mEnFloatingView);
        }
        try {
            if (mEnFloatingView.getParent() != null) {
                ((ViewGroup) mEnFloatingView.getParent()).removeView(mEnFloatingView);
            }
        } catch (Exception | Error e) {
            e.printStackTrace();
        }
        mContainer = container;
        container.addView(mEnFloatingView);
        return this;
    }

    @Override
    public FloatingView detach(Activity activity) {
        detach(getActivityRoot(activity));
        return this;
    }

    @Override
    public FloatingView detach(FrameLayout container) {
        if (mEnFloatingView != null && container != null && ViewCompat.isAttachedToWindow(mEnFloatingView)) {
            container.removeView(mEnFloatingView);
        }
        if (mContainer == container) {
            mContainer = null;
        }
        return this;
    }

    @Override
    public EnFloatingView getView() {
        return mEnFloatingView;
    }

    @Override
    public FloatingView setData(HnRoomFloatBean mBean) {
        if (mEnFloatingView != null) {
            mEnFloatingView.setRoomBean(mBean);
        }
        mHeartIsSmooth = true;
        return this;
    }

    @Override
    public FloatingView layoutParams(ViewGroup.LayoutParams params) {
        if (mEnFloatingView != null) {
            mEnFloatingView.setLayoutParams(params);
        }
        return this;
    }

    @Override
    public FloatingView listener(MagnetViewListener magnetViewListener) {
        this.mMagnetViewListener = magnetViewListener;
        return this;
    }

    public void removeListener(MagnetViewListener magnetViewListener) {

    }

    private void addViewToWindow(final EnFloatingView view) {
        if (mContainer == null) {
            return;
        }
        mContainer.addView(view);
    }

    private FrameLayout.LayoutParams getParams() {
        FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(
                RelativeLayout.LayoutParams.WRAP_CONTENT,
                RelativeLayout.LayoutParams.WRAP_CONTENT);
        params.gravity = Gravity.CENTER | Gravity.START;

        params.setMargins(16, params.topMargin, 16, params.bottomMargin);
        return params;
    }

    private FrameLayout.LayoutParams getEndParams() {
        FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(
                RelativeLayout.LayoutParams.WRAP_CONTENT,
                RelativeLayout.LayoutParams.WRAP_CONTENT);
        params.gravity = Gravity.CENTER | Gravity.END;
        return params;
    }

    private FrameLayout getActivityRoot(Activity activity) {
        if (activity == null) {
            return null;
        }
        try {
            return (FrameLayout) activity.getWindow().getDecorView().findViewById(android.R.id.content);
        } catch (Exception e) {
        }
        return null;
    }

    public static void setFloatData(HnRoomFloatBean mRoomBean) {
        Hawk.put(HnConstants.Setting.ROOM_FLOAT_SERVICE_BEAN, mRoomBean);
        Hawk.put(HnConstants.Setting.ROOM_NOW_BEAN, mRoomBean);
    }

    public static void clearFloatData() {
        Hawk.delete(HnConstants.Setting.ROOM_FLOAT_SERVICE_BEAN);
        Hawk.delete(HnConstants.Setting.ROOM_NOW_BEAN);
        Hawk.delete(HnConstants.Setting.CALL_FLOAT_SERVICE_BEAN);
    }

    private Disposable mChatObservable;

    /**
     * 定时器：用于计算直播间的时间
     */
    public void startHeartBeat() {
        mHeartIsSmooth = true;
        if (mChatObservable != null) mChatObservable.dispose();
        mChatObservable = Observable.interval(0, 10 * 1000, TimeUnit.MILLISECONDS)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(new Consumer<Long>() {
                    @Override
                    public void accept(Long aLong) throws Exception {
                        HnWriteLogSDCard.writeLog(FloatingView.class.getSimpleName(), "小窗心跳：" + aLong, null);


                        if (Hawk.contains(HnConstants.Setting.ROOM_FLOAT_SERVICE_BEAN)) {
                            HnRoomFloatBean bean = Hawk.get(HnConstants.Setting.ROOM_FLOAT_SERVICE_BEAN);
                            heartBeat(bean.getRoomId(), bean.getRoomType(), aLong);
                        } else {
                            HnWriteLogSDCard.writeLog(FloatingView.class.getSimpleName(), "小窗心跳：没有小窗", null);
                        }

                    }
                });

    }

    /**
     * 关闭定时器
     */
    public void closeHeartBeatObservable() {
        HnWriteLogSDCard.writeLog(FloatingView.class.getSimpleName(), "小窗心跳：关闭", null);
        if (mChatObservable != null) {
            mChatObservable.dispose();
            mChatObservable = null;
        }

    }

    private boolean mHeartIsSmooth = true;//心跳是否顺畅
    private Gson mGson;

    private void heartBeat(String mRoomId, String roomType, Long aLong) {
        HnWriteLogSDCard.writeLog(FloatingView.class.getSimpleName(), "小窗心跳：mHeartIsSmooth :" + mHeartIsSmooth, null);

        if (WebSocketHandler.getInstance().haveWebSocket()) {
            if (mGson == null) {
                mGson = new Gson();
            }
            WebSocketHandler.getInstance().sendRoomHeart("直播房心跳", mGson.toJson(new WebSocketSendModel(WebSocketCodeAndType.getInstance().TYPE_Room_Heart, new WebSocketSendModel.PBean(mRoomId))), aLong < 3);
            return;
        }

        if (!mHeartIsSmooth) return;
        mHeartIsSmooth = false;
        OkGo.getInstance().cancelTag(FloatingView.class.getSimpleName());
        if (TextUtils.isEmpty(mRoomId)) {
            if (mMagnetViewListener != null)
                mMagnetViewListener.onLeavelRoomChanle(mRoomId);
            mHeartIsSmooth = true;
            HnWriteLogSDCard.writeLog(FloatingView.class.getSimpleName(), "小窗心跳：onLeavelRoomChanle", null);
            return;
        }
        HnHashMap map = new HnHashMap();
        map.put("room_id", mRoomId);


        OkGo.<BaseResponseModel>post(NetConstant.setHttpUrl(HnUrl.LIVE_ROOM_HEARTBEAT))
                .params(map)
                .isMultipart(true)
                .tag(FloatingView.class.getSimpleName())
                .execute(new JsonCallback<BaseResponseModel>() {
                    @Override
                    public void onRequestSuccess(BaseResponseModel model, String response) {
                        mHeartIsSmooth = true;
                        HnLogUtils.e("heartBeat", "小窗success");
                        if (HnUserControl.getInstance().isImNotLogin()) {
                            TtRoomJoinGroupUtil.getInstence().loginAndJoinRoom(mRoomId, true, null);
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {
                        mHeartIsSmooth = true;
                        HnLogUtils.e("heartBeat", "小窗fail");
                        if (HnServiceErrorUtil.USER_NOT_IN_THIS_ROOM == errCode) {
                            if (mMagnetViewListener != null)
                                mMagnetViewListener.onLeavelRoomChanle(mRoomId);
                        }
                    }
                });
    }

    @Override
    public void onClickCloseFloat(String roomId) {
        if (mMagnetViewListener != null)
            mMagnetViewListener.onClickCloseFloat(roomId);
    }

    @Override
    public void onClickFloat(String roomId) {
        if (mMagnetViewListener != null)
            mMagnetViewListener.onClickFloat(roomId);
    }

    @Override
    public void onClickOpenMute(boolean open) {
        if (mMagnetViewListener != null)
            mMagnetViewListener.onClickOpenMute(open);
    }

    public void setCallData(HnCallVoiceBean mRoomBean) {
        Hawk.put(HnConstants.Setting.CALL_FLOAT_SERVICE_BEAN, mRoomBean);
    }

}