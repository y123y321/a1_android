package com.yuyin.live.utils;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewTreeObserver;

import com.hn.library.utils.HnToastUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import tech.sud.mgp.SudMGPWrapper.decorator.SudFSMMGCache;
import tech.sud.mgp.SudMGPWrapper.decorator.SudFSMMGDecorator;
import tech.sud.mgp.SudMGPWrapper.decorator.SudFSMMGListener;
import tech.sud.mgp.SudMGPWrapper.decorator.SudFSTAPPDecorator;
import tech.sud.mgp.SudMGPWrapper.model.GameConfigModel;
import tech.sud.mgp.SudMGPWrapper.model.GameViewInfoModel;
import tech.sud.mgp.SudMGPWrapper.state.MGStateResponse;
import tech.sud.mgp.SudMGPWrapper.utils.SudJsonUtils;
import tech.sud.mgp.core.ISudFSMStateHandle;
import tech.sud.mgp.core.ISudFSTAPP;
import tech.sud.mgp.core.ISudListenerInitSDK;
import tech.sud.mgp.core.SudInitSDKParamModel;
import tech.sud.mgp.core.SudLoadMGParamModel;
import tech.sud.mgp.core.SudMGP;

/**
 * 游戏业务逻辑抽象类
 * 1.自定义ViewModel继承此类，实现对应方法。(注意：onAddGameView()与onRemoveGameView()与页面有交互)
 * 2.外部调用switchGame()方法启动游戏
 * 3.页面销毁时调用onDestroy()
 * 4.此类是base类，通常情况下不需要修改此类，有时间的情况下了解清楚此类的实现逻辑即可
 */
public abstract class BaseGameViewModel implements SudFSMMGListener {

    /**
     * 游戏房间id
     */
    private String gameRoomId;

    /**
     * 当前使用的游戏id
     */
    protected long playingGameId;

    /**
     * app调用sdk的封装类
     */
    public final SudFSTAPPDecorator sudFSTAPPDecorator = new SudFSTAPPDecorator();

    /**
     * 用于处理游戏SDK部分回调业务
     */
    private final SudFSMMGDecorator sudFSMMGDecorator = new SudFSMMGDecorator();

    /**
     * 游戏View
     */
    public View gameView;

    /**
     * 游戏配置
     * Game configuration
     */
    public GameConfigModel gameConfigModel = new GameConfigModel();
    protected final Handler handler = new Handler(Looper.getMainLooper());

    private List<Long> pauseAsyncMgIdList;
    private ExecutorService pauseAsyncSingleExecutorService;

    /**
     * 外部调用切换游戏，传不同的gameId即可加载不同的游戏
     * gameId传0 等同于关闭游戏
     *
     * @param activity   游戏所在页面，用作于生命周期判断
     * @param gameRoomId 游戏房间id，房间隔离，同一房间才能一起游戏
     * @param gameId     游戏id，传入不同的游戏id，即可加载不同的游戏，传0等同于关闭游戏
     */
    public void switchGame(Activity activity, String gameRoomId, long gameId, long mgId) {
        if (TextUtils.isEmpty(gameRoomId)) {
            HnToastUtils.showCenterToast("gameRoomId can not be empty");
            return;
        }
//        if (playingGameId == gameId && gameRoomId.equals(this.gameRoomId)) {
//            return;
//        }
        destroyMG();
        this.gameRoomId = gameRoomId;
        playingGameId = mgId;
        login(activity,gameId, mgId);
    }

    /**
     * 第1步，获取短期令牌code，用于换取游戏Server访问APP Server的长期ssToken
     * 接入方客户端 调用 接入方服务端 login 获取 短期令牌code
     *
     * @param activity 游戏所在页面
     * @param gameId   游戏id
     */
    private void login(Activity activity, long gameId, long mgId) {
        if (activity.isDestroyed() || mgId <= 0 || mgId != playingGameId) {
            return;
        }
        // 请求登录code
        getCode(activity, getUserId(), String.valueOf(gameId), new GameGetCodeListener() {
            @Override
            public void onSuccess(String code,long mgId) {
                if (mgId != playingGameId) {
                    return;
                }
                initSdk(activity, mgId, code);
            }

            @Override
            public void onFailed() {
                delayLoadGame(activity,gameId, mgId);
            }
        });
//        initSdk(activity, gameId, "0");
    }

    /**
     * 第2步，初始化SudMGP sdk
     */
    private void initSdk(Activity activity, long gameId, String code) {
        String appId = getAppId();
        String appKey = getAppKey();
        // 初始化sdk
        SudInitSDKParamModel params = new SudInitSDKParamModel();
        params.context = activity;
        params.appId = appId;
        params.appKey = appKey;
        params.isTestEnv = isTestEnv();
        params.userId = getUserId();
        SudMGP.initSDK(params, new ISudListenerInitSDK() {
            @Override
            public void onSuccess() {
                loadGame(activity, code, gameId);
            }

            @Override
            public void onFailure(int errCode, String errMsg) {
                if (isTestEnv()) {
                    HnToastUtils.showCenterToast("initSDK onFailure:" + errMsg + "(" + errCode + ")");
                    Log.e("BaseGameViewModel", "initSDK onFailure:" + errMsg + "(" + errCode + ")");
                }

                delayLoadGame(activity, gameId,0);
            }
        });
    }

    /**
     * 第3步，加载游戏
     * APP和游戏的相互调用
     * ISudFSTAPP：APP调用游戏的接口
     * ISudFSMMG：游戏调APP的响应回调
     */
    private void loadGame(Activity activity, String code, long gameId) {
        if (activity.isDestroyed() || gameId != playingGameId) {
            return;
        }

        // 给装饰类设置回调
        sudFSMMGDecorator.setSudFSMMGListener(this);

        // 调用游戏sdk加载游戏
        SudLoadMGParamModel sudLoadMGParamModel = new SudLoadMGParamModel();
        sudLoadMGParamModel.activity = activity;
        sudLoadMGParamModel.userId = getUserId();
        sudLoadMGParamModel.roomId = gameRoomId;
        sudLoadMGParamModel.code = code;
        sudLoadMGParamModel.mgId = gameId;
        sudLoadMGParamModel.language = getLanguageCode();
        ISudFSTAPP iSudFSTAPP = SudMGP.loadMG(sudLoadMGParamModel, sudFSMMGDecorator);

        // 如果返回空，则代表参数问题或者非主线程
        if (iSudFSTAPP == null) {
            HnToastUtils.showCenterToast("loadMG params error");
            delayLoadGame(activity, gameId,0);
            return;
        }

        // APP调用游戏接口的装饰类设置
        sudFSTAPPDecorator.setISudFSTAPP(iSudFSTAPP);

        // 获取游戏视图，将其抛回Activity进行展示
        // Activity调用：gameContainer.addView(view, FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT);
        gameView = iSudFSTAPP.getGameView();
        onAddGameView(gameView);
    }

    /**
     * 游戏加载失败的时候，延迟一会再重新加载
     */
    private void delayLoadGame(Activity activity, long gameId,long mgID) {
        handler.postDelayed(() -> {
            if (mgID == playingGameId) {
                login(activity, gameId,mgID);
            }
        }, 5000);
    }

    /**
     * 销毁游戏
     * Destroy the game.
     */
    public void destroyMG() {
        if (playingGameId > 0) {
            sudFSTAPPDecorator.destroyMG();
            sudFSMMGDecorator.destroyMG();
            gameRoomId = null;
            playingGameId = 0;
            gameView = null;
            onRemoveGameView();
        }
    }

    /**
     * 获取当前游戏房id
     * Retrieve the current game room ID.
     */
    public String getGameRoomId() {
        return gameRoomId;
    }

    // region 子类需要实现的方法 English:Methods to be implemented by subclasses.

    /**
     * 向接入方服务器获取code
     */
    protected abstract void getCode(Activity activity, String userId, String appId, GameGetCodeListener listener);

    /**
     * 设置当前用户id(接入方定义)
     */
    protected abstract String getUserId();

    /**
     * 设置游戏所用的appId
     */
    protected abstract String getAppId();

    /**
     * 设置游戏所用的appKey
     */
    protected abstract String getAppKey();

    /**
     * 设置游戏的语言代码
     */
    protected abstract String getLanguageCode();

    /**
     * 设置游戏的安全操作区域
     */
    protected abstract void getGameRect(GameViewInfoModel gameViewInfoModel);

    /**
     * true 加载游戏时为测试环境
     * false 加载游戏时为生产环境
     */
    protected abstract boolean isTestEnv();

    /**
     * 将游戏View添加到页面中
     */
    protected abstract void onAddGameView(View gameView);

    /**
     * 将页面中的游戏View移除
     */
    protected abstract void onRemoveGameView();

    // endregion 子类需要实现的方法

    // region 游戏侧回调

    /**
     * 游戏日志
     */
    @Override
    public void onGameLog(String str) {
        SudFSMMGListener.super.onGameLog(str);
    }

    /**
     * 游戏开始
     */
    @Override
    public void onGameStarted() {
    }

    /**
     * 游戏销毁
     */
    @Override
    public void onGameDestroyed() {
    }

    /**
     * Code过期，需要实现
     * APP接入方需要调用handle.success或handle.fail
     */
    @Override
    public void onExpireCode(ISudFSMStateHandle handle, String dataJson) {
        processOnExpireCode(sudFSTAPPDecorator, handle);
    }

    /**
     * 获取游戏View信息，需要实现
     * APP接入方需要调用handle.success或handle.fail
     */
    @Override
    public void onGetGameViewInfo(ISudFSMStateHandle handle, String dataJson) {
        processOnGetGameViewInfo(gameView, handle);
    }

    /**
     * 获取游戏Config，需要实现
     * APP接入方需要调用handle.success或handle.fail
     */
    @Override
    public void onGetGameCfg(ISudFSMStateHandle handle, String dataJson) {
        processOnGetGameCfg(handle, dataJson);
    }
    // endregion 游戏侧回调


    /**
     * 处理code过期
     */
    public void processOnExpireCode(SudFSTAPPDecorator sudFSTAPPDecorator, ISudFSMStateHandle handle) {
        // code过期，刷新code
        getCode(null, getUserId(), getAppId(), new GameGetCodeListener() {
            @Override
            public void onSuccess(String code,long mgId) {
                if (playingGameId <= 0) return;
                MGStateResponse mgStateResponse = new MGStateResponse();
                mgStateResponse.ret_code = MGStateResponse.SUCCESS;
                sudFSTAPPDecorator.updateCode(code, null);
                handle.success(SudJsonUtils.toJson(mgStateResponse));
            }

            @Override
            public void onFailed() {
                MGStateResponse mgStateResponse = new MGStateResponse();
                mgStateResponse.ret_code = -1;
                handle.failure(SudJsonUtils.toJson(mgStateResponse));
            }
        });
    }

    /**
     * 处理游戏视图信息(游戏安全区)
     */
    public void processOnGetGameViewInfo(View gameView, ISudFSMStateHandle handle) {
        // 拿到游戏View的宽高
        int gameViewWidth = gameView.getMeasuredWidth();
        int gameViewHeight = gameView.getMeasuredHeight();
        if (gameViewWidth > 0 && gameViewHeight > 0) {
            notifyGameViewInfo(handle, gameViewWidth, gameViewHeight);
            return;
        }

        // 如果游戏View未加载完成，则监听加载完成时回调
        gameView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            @Override
            public void onGlobalLayout() {
                gameView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                int width = gameView.getMeasuredWidth();
                int height = gameView.getMeasuredHeight();
                notifyGameViewInfo(handle, width, height);
            }
        });
    }

    /**
     * 通知游戏，游戏视图信息
     */
    private void notifyGameViewInfo(ISudFSMStateHandle handle, int gameViewWidth, int gameViewHeight) {
        GameViewInfoModel gameViewInfoModel = new GameViewInfoModel();
        gameViewInfoModel.ret_code = 0;
        // 游戏View大小
        gameViewInfoModel.view_size.width = gameViewWidth;
        gameViewInfoModel.view_size.height = gameViewHeight;

        // 游戏安全操作区域
        getGameRect(gameViewInfoModel);

        // 给游戏侧进行返回
        String json = SudJsonUtils.toJson(gameViewInfoModel);
        // 如果设置安全区有疑问，可将下面的日志打印出来，分析json数据
        // 正确的格式为：{"ret_code":0,"view_game_rect":{"bottom":156,"left":0,"right":0,"top":196},"view_size":{"height":1920,"width":1080}}
        // 如果发生debug版本游戏正常，release版本游戏不正常，请检查是否混淆了GameViewInfoModel类，导致json序列化类的成员发生了变化
        // Log.d("SudBaseGameViewModel", "notifyGameViewInfo:" + json);

        handle.success(json);
    }

    public void onPause() {
        // playMG和pauseMG要配对
        // playMG and pauseMG should be paired.
        if (needPauseAsync()) {
            onPauseAsync();
        } else {
            sudFSTAPPDecorator.pauseMG();
        }
    }

    public void onResume() {
        // playMG和pauseMG要配对
        if (needPauseAsync()) {
            onResumeAsync();
        } else {
            sudFSTAPPDecorator.playMG();
        }
    }

    private void onPauseAsync() {
        pauseAsyncSingleExecutorService.execute(sudFSTAPPDecorator::pauseMG);
    }

    private void onResumeAsync() {
        pauseAsyncSingleExecutorService.execute(sudFSTAPPDecorator::playMG);
    }

    private boolean needPauseAsync() {
        if (pauseAsyncMgIdList != null && pauseAsyncMgIdList.contains(playingGameId)) {
            return true;
        }
        return false;
    }

    /**
     * 处理游戏配置
     */
    public void processOnGetGameCfg(ISudFSMStateHandle handle, String dataJson) {
        handle.success(SudJsonUtils.toJson(gameConfigModel));
    }

    /**
     * 游戏login(getCode)监听
     */
    public interface GameGetCodeListener {
        void onSuccess(String code,long mgId);

        void onFailed();
    }

    /**
     * 获取游戏状态缓存
     */
    public SudFSMMGCache getSudFSMMGCache() {
        return sudFSMMGDecorator.getSudFSMMGCache();
    }

    /**
     * 添加需要异步调用onPause和onResume方法的游戏id
     * 是属于对象方法，所以每次创建ViewModel对象时都需要初始化调用一次
     */
    public void addPauseAsyncMgId(long gameId) {
        if (pauseAsyncSingleExecutorService == null) {
            pauseAsyncSingleExecutorService = Executors.newSingleThreadExecutor();
        }
        if (pauseAsyncMgIdList == null) {
            pauseAsyncMgIdList = new ArrayList<>();
        }
        if (!pauseAsyncMgIdList.contains(gameId)) {
            pauseAsyncMgIdList.add(gameId);
        }
    }

}
