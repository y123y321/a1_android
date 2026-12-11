package com.yuyin.live.utils;

import android.Manifest;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.Build;
import android.speech.RecognitionListener;
import android.speech.RecognitionService;
import android.speech.RecognizerIntent;
import android.speech.SpeechRecognizer;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.MutableLiveData;

import com.hn.library.permission.HnCheckPermissionUtil;
import com.hn.library.permission.RuntimeRationale;
import com.google.gson.Gson;
import com.hn.library.control.HnUserControl;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.JsonCallback;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnUiUtils;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.GameDetailResponseModel;
import com.yanzhenjie.permission.Action;
import com.yanzhenjie.permission.AndPermission;
import com.yanzhenjie.permission.runtime.Permission;

import org.json.JSONObject;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import tech.sud.mgp.SudMGPWrapper.model.GameConfigModel;
import tech.sud.mgp.SudMGPWrapper.model.GameViewInfoModel;
import tech.sud.mgp.SudMGPWrapper.state.MGStateResponse;
import tech.sud.mgp.SudMGPWrapper.state.SudMGPAPPState;
import tech.sud.mgp.SudMGPWrapper.state.SudMGPMGState;
import tech.sud.mgp.SudMGPWrapper.utils.ISudFSMStateHandleUtils;
import tech.sud.mgp.core.ISudFSMStateHandle;
import tech.sud.mgp.core.ISudListenerNotifyStateChange;


/**
 * 游戏业务逻辑
 * 1.自定义ViewModel继承此类，实现对应方法。(注意：onAddGameView()与onRemoveGameView()与页面有交互)
 * 2.外部调用switchGame(activity,gameRoomId,gameId)方法启动游戏，参数定义可查看方法注释。
 * 3.页面销毁时调用onDestroy()
 */
public class QuickStartGameViewModel extends BaseGameViewModel {

    private static final String TAG = "QuickStartGame";
    public static String SudMGP_APP_ID = "2069977482050621440";
//    你画我猜 mgId: 1461228410184400899
//    谁是卧底 mgId: 1599672757949743105
//    App Id:  2069977482050621440
//    App Key: vf55nye8zuus8g8xrsmt1hamcwbc34a0
    public static String SudMGP_APP_KEY = "vf55nye8zuus8g8xrsmt1hamcwbc34a0";
    public static final boolean GAME_IS_TEST_ENV = false;
    public static String userId = QuickStartUtils.genUserID();

    public QuickStartGameViewModel() {
        gameConfigModel.autoScale = 1;
        gameConfigModel.ui.game_bg.hide = false;
        gameConfigModel.ui.bullet_screens_btn.hide = false;
        gameConfigModel.ui.game_burst_send_btn.custom = true;
        gameConfigModel.ui.version.hide = true;
        gameConfigModel.ui.ping.hide = true;
    }

    // 游戏自定义安全操作区域
    public GameViewInfoModel.GameViewRectModel gameViewRectModel;
    public String languageCode = "zh-CN";
    private String sudGameKeyword;
    private final ArrayList<String> sudGameKeywords = new ArrayList<>();
    private String sudGameWordType = "text";
    private boolean sudGameKeywordHit;
    private String sudUserId;
    private String prefetchedSudCode;
    private WeakReference<Activity> sudAsrActivityRef;
    private SpeechRecognizer sudSpeechRecognizer;
    private boolean sudAsrEnabled;
    private boolean sudAsrListening;
    private String lastSudAsrText;
    private long lastSudAsrTextTime;
    private static final long SUD_ASR_RESTART_DELAY = 300L;
    private static final long SUD_ASR_ERROR_RESTART_DELAY = 1200L;
    private static final long SUD_ASR_DUPLICATE_INTERVAL = 1200L;
    private OnSudGameCallback onSudGameCallback;
    private final Runnable sudAsrRestartRunnable = new Runnable() {
        @Override
        public void run() {
            startSudAsrListening();
        }
    };
    private final RecognitionListener sudRecognitionListener = new RecognitionListener() {
        @Override
        public void onReadyForSpeech(Bundle params) {
            HnLogUtils.d(TAG, "Sud ASR onReadyForSpeech");
        }

        @Override
        public void onBeginningOfSpeech() {
            HnLogUtils.d(TAG, "Sud ASR onBeginningOfSpeech");
        }

        @Override
        public void onRmsChanged(float rmsdB) {
        }

        @Override
        public void onBufferReceived(byte[] buffer) {
        }

        @Override
        public void onEndOfSpeech() {
            HnLogUtils.d(TAG, "Sud ASR onEndOfSpeech");
        }

        @Override
        public void onError(int error) {
            sudAsrListening = false;
            HnLogUtils.e(TAG, "Sud ASR onError ==>> " + error);
            if (!sudAsrEnabled) {
                return;
            }
            if (error == SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS) {
                stopSudAsr();
                return;
            }
            if (error == SpeechRecognizer.ERROR_CLIENT || error == SpeechRecognizer.ERROR_RECOGNIZER_BUSY) {
                resetSudSpeechRecognizer();
            }
            scheduleSudAsrRestart(error == SpeechRecognizer.ERROR_NO_MATCH
                    || error == SpeechRecognizer.ERROR_SPEECH_TIMEOUT ? SUD_ASR_RESTART_DELAY : SUD_ASR_ERROR_RESTART_DELAY);
        }

        @Override
        public void onResults(Bundle results) {
            sudAsrListening = false;
            String text = pickSudAsrText(results);
            HnLogUtils.d(TAG, "Sud ASR onResults ==>> " + text);
            notifySudAsrText(text);
            scheduleSudAsrRestart(SUD_ASR_RESTART_DELAY);
        }

        @Override
        public void onPartialResults(Bundle partialResults) {
        }

        @Override
        public void onEvent(int eventType, Bundle params) {
        }
    };

    // 游戏View回调
    public final MutableLiveData<View> gameViewLiveData = new MutableLiveData<>();

    /**
     * 向接入方服务器获取code
     */
    @Override
    protected void getCode(Activity activity, String userId, String appId, GameGetCodeListener listener) {
        rememberSudAsrActivity(activity);
        if (!TextUtils.isEmpty(prefetchedSudCode)) {
            String code = prefetchedSudCode;
            long mgId = playingGameId;
            prefetchedSudCode = null;
            handler.post(() -> listener.onSuccess(code, mgId));
            return;
        }
        String roomId = getGameRoomId();
        long gameId = playingGameId;
        if (TextUtils.isEmpty(roomId) || gameId <= 0) {
            HnLogUtils.e(TAG, "getGameInfo params invalid roomId ==>> " + roomId + ", gameId ==>> " + gameId);
            handler.post(listener::onFailed);
            return;
        }
        OkGo.<GameDetailResponseModel>post(NetConstant.setHttpUrl(HnUrl.ROOM_GAMES_DETAIL))
                .params("roomId", roomId)
                .params("gameId", String.valueOf(appId))
                .execute(new JsonCallback<GameDetailResponseModel>() {
            @Override
            public void onRequestFailure(int code, String msg) {
                HnLogUtils.e(TAG, "getGameInfo onRequestFailure code ==>> " + code + ", msg ==>> " + msg);
                handler.post(listener::onFailed);
            }

            @Override
            public void onRequestSuccess(GameDetailResponseModel model, String response) {
                GameDetailResponseModel.DBean data = model == null ? null : model.getD();
                String code = data == null ? "" : data.getCode();
                String uid = data == null ? "" : data.getUid();
                long mgId = data == null ? 0 : data.getMgId();
                if (!TextUtils.isEmpty(uid)) {
                    sudUserId = uid;
                }
                String finalCode = code;
                String finalUid = uid;
                handler.post(() -> {
                    if (!TextUtils.isEmpty(finalCode)) {
                        HnLogUtils.d(TAG, "getGameInfo success sudUid ==>> " + finalUid);
                        listener.onSuccess(finalCode,mgId);
                    } else {
                        HnLogUtils.e(TAG, "getGameInfo parse failed code is empty, sudUid ==>> " + finalUid);
                        listener.onFailed();
                    }
                });
            }
        });
    }

    public void setSudLoginInfo(String uid, String code) {
        sudUserId = uid;
        prefetchedSudCode = code;
    }

    private String parseSudCode(SudGetCodeResponse model) {
        if (model == null) {
            return "";
        }
        if (!isApiSuccess(model)) {
            HnLogUtils.e(TAG, "getCode api failed code ==>> " + getApiCode(model)
                    + ", msg ==>> " + firstNotEmpty(model.m, model.msg));
            return "";
        }

        String code = optSudCode(model.data);
        if (TextUtils.isEmpty(code)) {
            code = optSudCode(model.d);
        }
        if (TextUtils.isEmpty(code)) {
            code = optSudCode(model.result);
        }
        if (TextUtils.isEmpty(code) && !hasPayload(model)) {
            code = optRootSudCode(model.code);
        }
        return code;
    }

    private String parseSudCode(String json) {
        if (TextUtils.isEmpty(json)) {
            return "";
        }
        try {
            JSONObject jsonObject = new JSONObject(json);
            if (!isApiSuccess(jsonObject)) {
                HnLogUtils.e(TAG, "getCode api failed code ==>> " + getApiCode(jsonObject)
                        + ", msg ==>> " + jsonObject.optString("m", jsonObject.optString("msg")));
                return "";
            }

            String code = optSudCode(jsonObject.optJSONObject("data"));
            if (TextUtils.isEmpty(code)) {
                code = optSudCode(jsonObject.optJSONObject("d"));
            }
            if (TextUtils.isEmpty(code)) {
                code = optSudCode(jsonObject.optJSONObject("result"));
            }
            if (TextUtils.isEmpty(code)) {
                code = optDataString(jsonObject, "data");
            }
            if (TextUtils.isEmpty(code)) {
                code = optDataString(jsonObject, "d");
            }
            if (TextUtils.isEmpty(code) && !jsonObject.has("c") && !jsonObject.has("data") && !jsonObject.has("d")) {
                code = optRootSudCode(jsonObject.opt("code"));
                if (TextUtils.isEmpty(code)) {
                    code = optNotEmptyString(jsonObject, "sud_code");
                }
                if (TextUtils.isEmpty(code)) {
                    code = optNotEmptyString(jsonObject, "sudCode");
                }
                if (TextUtils.isEmpty(code)) {
                    code = optNotEmptyString(jsonObject, "login_code");
                }
                if (TextUtils.isEmpty(code)) {
                    code = optNotEmptyString(jsonObject, "loginCode");
                }
                if (TextUtils.isEmpty(code)) {
                    code = optNotEmptyString(jsonObject, "token");
                }
            }
            return code;
        } catch (Exception e) {
            HnLogUtils.e(TAG, "getCode parse exception ==>> " + e.getMessage());
            return "";
        }
    }

    private boolean isApiSuccess(JSONObject jsonObject) {
        int apiCode = getApiCode(jsonObject);
        return isSuccessCode(apiCode);
    }

    private boolean isApiSuccess(SudGetCodeResponse model) {
        return isSuccessCode(getApiCode(model));
    }

    private boolean isSuccessCode(int apiCode) {
        return apiCode == 0 || apiCode == 200 || apiCode == MGStateResponse.SUCCESS || apiCode == -1;
    }

    private int getApiCode(SudGetCodeResponse model) {
        if (model.c != null) {
            return model.c;
        }
        if (model.ret_code != null) {
            return model.ret_code;
        }
        if (model.retCode != null) {
            return model.retCode;
        }
        return parseApiCode(model.code, hasPayload(model) || !TextUtils.isEmpty(firstNotEmpty(model.m, model.msg)));
    }

    private int getApiCode(JSONObject jsonObject) {
        if (jsonObject.has("c")) {
            return jsonObject.optInt("c", -1);
        }
        if (jsonObject.has("ret_code")) {
            return jsonObject.optInt("ret_code", -1);
        }
        if (jsonObject.has("retCode")) {
            return jsonObject.optInt("retCode", -1);
        }
        return parseApiCode(jsonObject.opt("code"),
                jsonObject.has("data") || jsonObject.has("d")
                        || !TextUtils.isEmpty(jsonObject.optString("m", jsonObject.optString("msg"))));
    }

    private String optSudCode(JSONObject jsonObject) {
        if (jsonObject == null) {
            return "";
        }
        String code = optNotEmptyString(jsonObject, "code");
        if (TextUtils.isEmpty(code)) {
            code = optNotEmptyString(jsonObject, "sud_code");
        }
        if (TextUtils.isEmpty(code)) {
            code = optNotEmptyString(jsonObject, "sudCode");
        }
        if (TextUtils.isEmpty(code)) {
            code = optNotEmptyString(jsonObject, "login_code");
        }
        if (TextUtils.isEmpty(code)) {
            code = optNotEmptyString(jsonObject, "loginCode");
        }
        if (TextUtils.isEmpty(code)) {
            code = optNotEmptyString(jsonObject, "token");
        }
        return code;
    }

    private String optSudCode(Object value) {
        if (value == null) {
            return "";
        }
        if (value instanceof String) {
            String stringValue = optNotEmptyString((String) value);
            if (stringValue.startsWith("{")) {
                return parseSudCode(stringValue);
            }
            return stringValue;
        }
        if (value instanceof Map) {
            Map<?, ?> map = (Map<?, ?>) value;
            String code = optMapString(map, "code");
            if (TextUtils.isEmpty(code)) {
                code = optMapString(map, "sud_code");
            }
            if (TextUtils.isEmpty(code)) {
                code = optMapString(map, "sudCode");
            }
            if (TextUtils.isEmpty(code)) {
                code = optMapString(map, "login_code");
            }
            if (TextUtils.isEmpty(code)) {
                code = optMapString(map, "loginCode");
            }
            if (TextUtils.isEmpty(code)) {
                code = optMapString(map, "token");
            }
            return code;
        }
        return optNotEmptyString(value);
    }

    private String optRootSudCode(Object value) {
        String code = optNotEmptyString(value);
        if (TextUtils.isEmpty(code) || isShortNumber(code)) {
            return "";
        }
        return code.startsWith("{") ? parseSudCode(code) : code;
    }

    private String optDataString(JSONObject jsonObject, String key) {
        String value = optNotEmptyString(jsonObject, key);
        if (value.startsWith("{")) {
            return parseSudCode(value);
        }
        return value;
    }

    private String optNotEmptyString(JSONObject jsonObject, String key) {
        return optNotEmptyString(jsonObject.optString(key));
    }

    private String optMapString(Map<?, ?> map, String key) {
        return optNotEmptyString(map.get(key));
    }

    private String optNotEmptyString(Object value) {
        if (value == null) {
            return "";
        }
        String stringValue;
        if (value instanceof Number) {
            double doubleValue = ((Number) value).doubleValue();
            long longValue = ((Number) value).longValue();
            stringValue = doubleValue == longValue ? String.valueOf(longValue) : String.valueOf(doubleValue);
        } else {
            stringValue = String.valueOf(value);
        }
        return optNotEmptyString(stringValue);
    }

    private String optNotEmptyString(String value) {
        if (TextUtils.isEmpty(value) || "null".equalsIgnoreCase(value)) {
            return "";
        }
        return value;
    }

    private int parseApiCode(Object value, boolean hasStatusContext) {
        if (!hasStatusContext || value == null) {
            return -1;
        }
        if (value instanceof Number) {
            return ((Number) value).intValue();
        }
        String code = optNotEmptyString(value);
        return isShortNumber(code) ? Integer.parseInt(code) : -1;
    }

    private boolean isShortNumber(String value) {
        return TextUtils.isDigitsOnly(value) && value.length() <= 6;
    }

    private boolean hasPayload(SudGetCodeResponse model) {
        return model.data != null || model.d != null || model.result != null;
    }

    private String firstNotEmpty(String first, String second) {
        return TextUtils.isEmpty(first) ? second : first;
    }

    private static class SudGetCodeResponse {
        private Integer c;
        private Integer ret_code;
        private Integer retCode;
        private Object code;
        private Object data;
        private Object d;
        private Object result;
        private String m;
        private String msg;

        private String toLogString() {
            return "c=" + c
                    + ", ret_code=" + ret_code
                    + ", retCode=" + retCode
                    + ", code=" + code
                    + ", data=" + data
                    + ", d=" + d
                    + ", result=" + result
                    + ", m=" + m
                    + ", msg=" + msg;
        }
    }

    /**
     * 设置当前用户id(接入方定义)
     * Set the current user ID (defined by the partner).
     */
    @Override
    protected String getUserId() {
        return TextUtils.isEmpty(sudUserId) ? QuickStartUtils.genUserID() : sudUserId;
    }

    @Override
    public void destroyMG() {
        stopSudAsr();
        super.destroyMG();
        sudUserId = null;
        prefetchedSudCode = null;
        sudGameKeyword = null;
        sudGameKeywords.clear();
        sudGameKeywordHit = false;
        sudAsrActivityRef = null;
    }

    /**
     * 设置Sud平台申请的appId
     * Set the appId obtained from the Sud platform.
     */
    @Override
    protected String getAppId() {
        return SudMGP_APP_ID;
    }

    /**
     * 设置Sud平台申请的appKey
     */
    @Override
    protected String getAppKey() {
        return SudMGP_APP_KEY;
    }

    /**
     * 设置游戏的语言代码
     * Set the language code for the game.
     */
    @Override
    protected String getLanguageCode() {
        return languageCode;
    }

    /**
     * 设置游戏的安全操作区域，{@link ISudFSMMG}.onGetGameViewInfo()的实现。
     */
    @Override
    protected void getGameRect(GameViewInfoModel gameViewInfoModel) {
        // 相对于view_size（左、上、右、下）边框偏移（单位像素）
        // 开发者可自定义gameViewRectModel来控制安全区域
        if (gameViewRectModel != null) {
            gameViewInfoModel.view_game_rect = gameViewRectModel;
        }
    }

    /**
     * 获取游戏配置对象，{@link ISudFSMMG}.onGetGameCfg()的实现。
     */
    public GameConfigModel getGameConfigModel() {
        return gameConfigModel;
    }

    /**
     * true 加载游戏时为测试环境
     * false 加载游戏时为生产环境
     */
    @Override
    protected boolean isTestEnv() {
        return GAME_IS_TEST_ENV;
    }

    /**
     * 将游戏View添加到页面中
     */
    @Override
    protected void onAddGameView(View gameView) {
        gameViewLiveData.setValue(gameView);
        notifyCurrentSudUserInfoDelay(300);
        notifyCurrentSudUserInfoDelay(1000);
    }

    /**
     * 将页面中的游戏View移除
     */
    @Override
    protected void onRemoveGameView() {
        gameViewLiveData.setValue(null);
    }

    @Override
    public void onGameStarted() {
        super.onGameStarted();
        notifyCurrentSudUserInfo(getUserId());
        notifyCurrentSudUserInfoDelay(500);
        notifyCurrentSudUserInfoDelay(1500);
    }

    @Override
    public void onGameMGCommonSelfClickJoinBtn(ISudFSMStateHandle handle, SudMGPMGState.MGCommonSelfClickJoinBtn model) {
        if (null != onSudGameCallback) {
            onSudGameCallback.onGameMGCommonSelfClickJoinBtn(handle, model);
        } else {
            super.onGameMGCommonSelfClickJoinBtn(handle, model);
        }
    }

    @Override
    public void onGameMGCommonSelfClickCancelJoinBtn(ISudFSMStateHandle handle, SudMGPMGState.MGCommonSelfClickCancelJoinBtn model) {
        if (handle != null) {
            ISudFSMStateHandleUtils.handleSuccess(handle);
        }
        if (onSudGameCallback != null) {
            onSudGameCallback.onGameMGCommonSelfClickCancelJoinBtn();
        }
    }

    // ************ 上面是基础能力以及必要配置，下面讲解状态交互
    // ************ 主要有：1.App向游戏发送状态；2.游戏向App回调状态

    /**
     * 1.App向游戏发送状态
     * 这里演示的是发送：1. 加入状态；
     * 开发者可自由定义方法，能发送的状态都封装在{@link SudFSTAPPDecorator}
     * 参考文档：https://docs.sud.tech/zh-CN/app/Client/APPFST/
     * 注意：
     * 1，App向游戏发送状态，因为需要走网络，所以向游戏发送状态之后，不能马上销毁游戏或者finish Activity，否则状态无法发送成功。
     * 2，要保证状态能到达，可以发送之后，delay 500ms再销毁游戏或者finish Activity。
     */
    public void notifyAPPCommonSelfInV2(boolean isIn, int seatIndex, boolean isSeatRandom, int teamId) {
        notifyCurrentSudUserInfo(getUserId());
        sudFSTAPPDecorator.notifyAPPCommonSelfInV2(isIn, seatIndex, isSeatRandom, teamId);
        handler.postDelayed(() -> notifyCurrentSudUserInfo(getUserId()), 500);
    }

    public void notifyAPPCommonSelfMicrophone(boolean isOn, boolean isDisabled) {
        sudFSTAPPDecorator.notifyAPPCommonSelfMicrophone(isOn, isDisabled);
    }

    public void notifyAPPCommonGameSendBurstWord(String text) {
        if (TextUtils.isEmpty(text)) {
            return;
        }
        SudMGPAPPState.APPCommonGameSendBurstWord state = new SudMGPAPPState.APPCommonGameSendBurstWord();
        state.text = text;
        sudFSTAPPDecorator.notifyStateChange(SudMGPAPPState.APP_COMMON_GAME_SEND_BURST_WORD, state);
    }

    /**
     * 2.游戏向App回调状态
     * 这里演示的是接收游戏回调状态：10. 游戏状态 mg_common_game_state
     * 游戏回调的每个状态都对应着一个方法，方法定义在：{@link SudFSMMGListener}
     * 在文档(https://docs.sud.tech/zh-CN/app/Client/MGFSM/)里面定义的都是游戏向APP回调状态的定义
     * 其中又细分为通过两个不同接口进行回调，分别是：onGameStateChange和onPlayerStateChange，但是都已封装好，只需关心SudFSMMGListener对应回调即可
     */
    @Override
    public void onGameMGCommonGameState(ISudFSMStateHandle handle, SudMGPMGState.MGCommonGameState model) {
        super.onGameMGCommonGameState(handle, model);
    }

    @Override
    public void onGameMGCommonKeyWordToHit(ISudFSMStateHandle handle, SudMGPMGState.MGCommonKeyWordToHit model) {
        super.onGameMGCommonKeyWordToHit(handle, model);
        HnLogUtils.d(TAG, "wordType ==>> " + (model == null ? "" : model.wordType)
                + ", word ==>> " + (model == null ? "" : model.word)
                + ", realWord ==>> " + (model == null ? "" : model.realWord));
        updateSudGameKeyword(model);
    }

    @Override
    public void onGameMGCommonGameASR(ISudFSMStateHandle handle, SudMGPMGState.MGCommonGameASR model) {
        if (handle != null) {
            ISudFSMStateHandleUtils.handleSuccess(handle);
        }
//        boolean isOpen = model != null && model.isOpen;
        boolean isOpen = false;
        HnLogUtils.d(TAG, "onGameMGCommonGameASR isOpen ==>> " + isOpen);
        if (isOpen) {
            handler.post(this::openSudAsr);
        } else {
            handler.post(this::stopSudAsr);
        }
    }

    @Override
    public void onGameMGCommonSelfMicrophone(ISudFSMStateHandle handle, SudMGPMGState.MGCommonSelfMicrophone model) {
        if (handle != null) {
            ISudFSMStateHandleUtils.handleSuccess(handle);
        }
        boolean isOn = model != null && model.isOn;
        int state = model == null ? 0 : model.state;
        HnLogUtils.d(TAG, "onGameMGCommonSelfMicrophone isOn ==>> " + isOn + ", state ==>> " + state);
        if (onSudGameCallback != null) {
            onSudGameCallback.onGameMGCommonSelfMicrophone(isOn, state);
        }
    }

    @Override
    public void onGameMGCommonGameSendBurstWord(ISudFSMStateHandle handle, SudMGPMGState.MGCommonGameSendBurstWord model) {
        if (handle != null) {
            ISudFSMStateHandleUtils.handleSuccess(handle);
        }
        String text = model == null ? "" : model.text;
        HnLogUtils.d(TAG, "onGameMGCommonGameSendBurstWord text ==>> " + text);
        if (onSudGameCallback != null) {
            onSudGameCallback.onGameMGCommonGameSendBurstWord(text);
        }
    }

    @Override
    public void onPlayerMGCommonPlayerIn(ISudFSMStateHandle handle, String userId, SudMGPMGState.MGCommonPlayerIn model) {
        if (handle != null) {
            ISudFSMStateHandleUtils.handleSuccess(handle);
        }
        boolean isIn = model != null && model.isIn;
        HnLogUtils.d(TAG, "onPlayerMGCommonPlayerIn userId ==>> " + userId + ", isIn ==>> " + isIn);
        if (onSudGameCallback != null) {
            onSudGameCallback.onPlayerMGCommonPlayerIn(userId, isIn);
        }
    }

    @Override
    public void onPlayerMGCommonPlayerPlaying(ISudFSMStateHandle handle, String userId, SudMGPMGState.MGCommonPlayerPlaying model) {
        if (handle != null) {
            ISudFSMStateHandleUtils.handleSuccess(handle);
        }
        boolean isPlaying = model != null && model.isPlaying;
        String gameRoundId = model == null ? "" : model.gameRoundId;
        HnLogUtils.d(TAG, "onPlayerMGCommonPlayerPlaying userId ==>> " + userId
                + ", isPlaying ==>> " + isPlaying + ", gameRoundId ==>> " + gameRoundId);
        if (onSudGameCallback != null) {
            onSudGameCallback.onPlayerMGCommonPlayerPlaying(userId, isPlaying, gameRoundId);
        }
    }

    @Override
    public void onGameMGCommonUsersInfo(ISudFSMStateHandle handle, SudMGPMGState.MGCommonUsersInfo model) {
        SudMGPAPPState.APPCommonUsersInfo usersInfo = new SudMGPAPPState.APPCommonUsersInfo();
        usersInfo.infos = new ArrayList<>();

        String currentSudUserId = getUserId();
        String appUserId = HnUserControl.getInstance().getUserId();
        if (model != null && model.uids != null && !model.uids.isEmpty()) {
            HnLogUtils.d(TAG, "onGameMGCommonUsersInfo request uids ==>> " + model.uids
                    + ", sudUid ==>> " + currentSudUserId
                    + ", appUid ==>> " + appUserId);
            for (String uid : model.uids) {
                if (isCurrentUserId(uid, currentSudUserId, appUserId)) {
                    addCurrentSudUserInfo(usersInfo, uid);
                }
            }
            if (usersInfo.infos.isEmpty() && model.uids.size() == 1) {
                addCurrentSudUserInfo(usersInfo, model.uids.get(0));
            }
        }
        if (usersInfo.infos.isEmpty()) {
            addCurrentSudUserInfo(usersInfo, currentSudUserId);
            addCurrentSudUserInfo(usersInfo, appUserId);
        }

        notifySudUsersInfo(usersInfo);
        handleUsersInfoSuccess(handle, usersInfo);
    }

    private void notifyCurrentSudUserInfo(String uid) {
        SudMGPAPPState.APPCommonUsersInfo usersInfo = new SudMGPAPPState.APPCommonUsersInfo();
        usersInfo.infos = new ArrayList<>();
        addCurrentSudUserInfo(usersInfo, uid);
        addCurrentSudUserInfo(usersInfo, HnUserControl.getInstance().getUserId());
        notifySudUsersInfo(usersInfo);
    }

    private void notifyCurrentSudUserInfoDelay(long delayMillis) {
        handler.postDelayed(() -> notifyCurrentSudUserInfo(getUserId()), delayMillis);
    }

    private void notifySudUsersInfo(SudMGPAPPState.APPCommonUsersInfo usersInfo) {
        if (usersInfo == null || usersInfo.infos == null || usersInfo.infos.isEmpty()) {
            return;
        }
        SudMGPAPPState.APPCommonUsersInfo.UserInfoModel firstUserInfo = usersInfo.infos.get(0);
        HnLogUtils.d(TAG, "notifySudUsersInfo count ==>> " + usersInfo.infos.size()
                + ", firstUid ==>> " + (firstUserInfo == null ? "" : firstUserInfo.uid)
                + ", avatarEmpty ==>> " + (firstUserInfo == null || TextUtils.isEmpty(firstUserInfo.avatar)));

        Log.e(TAG, "notifySudUsersInfo count ==>> " + new Gson().toJson(firstUserInfo));
        String userInfoJson = new Gson().toJson(usersInfo);
        sudFSTAPPDecorator.notifyStateChange(SudMGPAPPState.APP_COMMON_USERS_INFO, userInfoJson, new ISudListenerNotifyStateChange() {
            @Override
            public void onSuccess(String dataJson) {
                HnLogUtils.d(TAG, "notifySudUsersInfo onSuccess ==>> " + dataJson);
            }

            @Override
            public void onFailure(int errCode, String errMsg) {
                HnLogUtils.e(TAG, "notifySudUsersInfo onFailure code ==>> " + errCode + ", msg ==>> " + errMsg);
            }
        });
    }

    private void handleUsersInfoSuccess(ISudFSMStateHandle handle, SudMGPAPPState.APPCommonUsersInfo usersInfo) {
        if (handle == null) {
            return;
        }
        UsersInfoResponse response = new UsersInfoResponse();
        response.ret_code = MGStateResponse.SUCCESS;
        response.ret_msg = "success";
        response.infos = usersInfo == null ? null : usersInfo.infos;
        String responseJson = new Gson().toJson(response);
        HnLogUtils.d(TAG, "handleUsersInfoSuccess ==>> " + responseJson);
        handle.success(responseJson);
    }

    private void addCurrentSudUserInfo(SudMGPAPPState.APPCommonUsersInfo usersInfo, String uid) {
        if (usersInfo == null || TextUtils.isEmpty(uid)) {
            return;
        }
        if (usersInfo.infos == null) {
            usersInfo.infos = new ArrayList<>();
        }
        for (SudMGPAPPState.APPCommonUsersInfo.UserInfoModel userInfo : usersInfo.infos) {
            if (userInfo != null && TextUtils.equals(userInfo.uid, uid)) {
                return;
            }
        }
        usersInfo.infos.add(createCurrentSudUserInfo(uid));
    }

    private boolean isCurrentUserId(String uid, String currentSudUserId, String appUserId) {
        return !TextUtils.isEmpty(uid)
                && (TextUtils.equals(uid, currentSudUserId) || TextUtils.equals(uid, appUserId));
    }

    private SudMGPAPPState.APPCommonUsersInfo.UserInfoModel createCurrentSudUserInfo(String uid) {
        SudMGPAPPState.APPCommonUsersInfo.UserInfoModel userInfo = new SudMGPAPPState.APPCommonUsersInfo.UserInfoModel();
        userInfo.uid = uid;
        userInfo.avatar = getCurrentSudAvatar();
        userInfo.name = HnUserControl.getInstance().getUserName();
        return userInfo;
    }

    private String getCurrentSudAvatar() {
        String avatar = HnUserControl.getInstance().getUserAvatar();
        if (TextUtils.isEmpty(avatar)) {
            return "";
        }
        return NetConstant.setImageUrl(avatar);
    }

    private static class UsersInfoResponse extends MGStateResponse {
        public java.util.List<SudMGPAPPState.APPCommonUsersInfo.UserInfoModel> infos;
    }

    private void rememberSudAsrActivity(Activity activity) {
        if (activity != null) {
            sudAsrActivityRef = new WeakReference<>(activity);
        }
    }

    private Activity getSudAsrActivity() {
        return sudAsrActivityRef == null ? null : sudAsrActivityRef.get();
    }

    private boolean isSudAsrActivityAlive(Activity activity) {
        return activity != null && !activity.isFinishing() && !activity.isDestroyed();
    }

    private void openSudAsr() {
        sudAsrEnabled = true;
        Activity activity = getSudAsrActivity();
        if (!isSudAsrActivityAlive(activity)) {
            HnLogUtils.e(TAG, "Sud ASR open failed, activity invalid");
            sudAsrEnabled = false;
            return;
        }
        if (!SpeechRecognizer.isRecognitionAvailable(activity)) {
            HnLogUtils.e(TAG, "Sud ASR open failed, recognition service unavailable, " + getSudAsrDiagnosticInfo(activity));
            sudAsrEnabled = false;
            return;
        }
        if (ContextCompat.checkSelfPermission(activity, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED) {
            startSudAsrListening();
            return;
        }
        AndPermission.with(activity)
                .runtime()
                .permission(Permission.RECORD_AUDIO)
                .rationale(new RuntimeRationale())
                .onGranted(new Action<List<String>>() {
                    @Override
                    public void onAction(List<String> data) {
                        if (!sudAsrEnabled) {
                            return;
                        }
                        startSudAsrListening();
                    }
                })
                .onDenied(new Action<List<String>>() {
                    @Override
                    public void onAction(List<String> permissions) {
                        Activity deniedActivity = getSudAsrActivity();
                        if (isSudAsrActivityAlive(deniedActivity)) {
                            HnCheckPermissionUtil.getInstance().showToSettingDialog(deniedActivity,
                                    "请允许应用开启" + TextUtils.join("\n", Permission.transformText(deniedActivity, permissions)));
                        }
                        stopSudAsr();
                    }
                }).start();
    }

    private void startSudAsrListening() {
        handler.removeCallbacks(sudAsrRestartRunnable);
        if (!sudAsrEnabled || sudAsrListening) {
            return;
        }
        Activity activity = getSudAsrActivity();
        if (!isSudAsrActivityAlive(activity)) {
            HnLogUtils.e(TAG, "Sud ASR start failed, activity invalid");
            stopSudAsr();
            return;
        }
        if (ContextCompat.checkSelfPermission(activity, Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED) {
            openSudAsr();
            return;
        }
        try {
            if (sudSpeechRecognizer == null) {
                sudSpeechRecognizer = SpeechRecognizer.createSpeechRecognizer(activity.getApplicationContext());
                sudSpeechRecognizer.setRecognitionListener(sudRecognitionListener);
            }
            sudAsrListening = true;
            sudSpeechRecognizer.startListening(createSudAsrIntent());
        } catch (Exception e) {
            sudAsrListening = false;
            HnLogUtils.e(TAG, "Sud ASR start exception ==>> " + e.getMessage());
            resetSudSpeechRecognizer();
            scheduleSudAsrRestart(SUD_ASR_ERROR_RESTART_DELAY);
        }
    }

    private Intent createSudAsrIntent() {
        Intent intent = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, TextUtils.isEmpty(languageCode) ? "zh-CN" : languageCode);
        intent.putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 3);
        intent.putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, false);
        intent.putExtra(RecognizerIntent.EXTRA_CALLING_PACKAGE, HnUiUtils.getContext().getPackageName());
        return intent;
    }

    private String getSudAsrDiagnosticInfo(Activity activity) {
        StringBuilder builder = new StringBuilder();
        builder.append("brand=").append(Build.BRAND)
                .append(", manufacturer=").append(Build.MANUFACTURER)
                .append(", model=").append(Build.MODEL)
                .append(", sdk=").append(Build.VERSION.SDK_INT)
                .append(", recognitionServices=");

        List<ResolveInfo> services = activity.getPackageManager()
                .queryIntentServices(new Intent(RecognitionService.SERVICE_INTERFACE), 0);
        if (services == null || services.isEmpty()) {
            builder.append("empty");
        } else {
            for (ResolveInfo info : services) {
                if (info == null || info.serviceInfo == null) {
                    continue;
                }
                builder.append(info.serviceInfo.packageName)
                        .append("/")
                        .append(info.serviceInfo.name)
                        .append(";");
            }
        }

        builder.append(", recognizerActivities=");
        List<ResolveInfo> activities = activity.getPackageManager()
                .queryIntentActivities(new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH), 0);
        if (activities == null || activities.isEmpty()) {
            builder.append("empty");
        } else {
            for (ResolveInfo info : activities) {
                if (info == null || info.activityInfo == null) {
                    continue;
                }
                builder.append(info.activityInfo.packageName)
                        .append("/")
                        .append(info.activityInfo.name)
                        .append(";");
            }
        }
        return builder.toString();
    }

    private void scheduleSudAsrRestart(long delayMillis) {
        if (!sudAsrEnabled) {
            return;
        }
        handler.removeCallbacks(sudAsrRestartRunnable);
        handler.postDelayed(sudAsrRestartRunnable, delayMillis);
    }

    private void stopSudAsr() {
        sudAsrEnabled = false;
        sudAsrListening = false;
        handler.removeCallbacks(sudAsrRestartRunnable);
        resetSudSpeechRecognizer();
        lastSudAsrText = null;
        lastSudAsrTextTime = 0;
    }

    private void resetSudSpeechRecognizer() {
        if (sudSpeechRecognizer == null) {
            return;
        }
        try {
            sudSpeechRecognizer.cancel();
            sudSpeechRecognizer.destroy();
        } catch (Exception e) {
            HnLogUtils.e(TAG, "Sud ASR destroy exception ==>> " + e.getMessage());
        }
        sudSpeechRecognizer = null;
    }

    private String pickSudAsrText(Bundle results) {
        if (results == null) {
            return "";
        }
        ArrayList<String> resultList = results.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION);
        if (resultList == null || resultList.isEmpty()) {
            return "";
        }
        for (String text : resultList) {
            if (!TextUtils.isEmpty(text)) {
                return text;
            }
        }
        return "";
    }

    private void notifySudAsrText(String text) {
        if (TextUtils.isEmpty(text) || isDuplicateSudAsrText(text)) {
            return;
        }
        boolean isHit = isSudTextHit(text);
        String keyWord = getSudPrimaryKeyword();
        HnLogUtils.d(TAG, "Sud ASR notify text ==>> " + text + ", keyWord ==>> " + keyWord + ", isHit ==>> " + isHit);
        if (isHit) {
            sudGameKeywordHit = true;
            sudFSTAPPDecorator.notifyAPPCommonSelfTextHitState(true, keyWord, text);
        } else if (!sudGameKeywordHit) {
            sudFSTAPPDecorator.notifyAPPCommonSelfTextHitState(false, keyWord, text);
        }
    }

    public void notifySudPublicTextHit(String text) {
        if (TextUtils.isEmpty(text) || sudGameKeywords.isEmpty() || sudGameKeywordHit) {
            return;
        }
        boolean isHit = isSudTextHit(text);
        String keyWord = getSudPrimaryKeyword();
        HnLogUtils.d(TAG, "Sud public text hit ==>> " + text + ", keyWord ==>> " + keyWord + ", isHit ==>> " + isHit);
        if (!isHit) {
            return;
        }
        sudGameKeywordHit = true;
        sudFSTAPPDecorator.notifyAPPCommonSelfTextHitState(true, keyWord, text);
    }

    private boolean isDuplicateSudAsrText(String text) {
        long now = System.currentTimeMillis();
        if (TextUtils.equals(text, lastSudAsrText) && now - lastSudAsrTextTime < SUD_ASR_DUPLICATE_INTERVAL) {
            return true;
        }
        lastSudAsrText = text;
        lastSudAsrTextTime = now;
        return false;
    }

    private void updateSudGameKeyword(SudMGPMGState.MGCommonKeyWordToHit model) {
        ArrayList<String> keywords = new ArrayList<>();
        if (model != null) {
            addSudKeyword(keywords, model.word);
            if (model.wordList != null) {
                for (String keyword : model.wordList) {
                    addSudKeyword(keywords, keyword);
                }
            }
        }
        String newWordType = model == null || TextUtils.isEmpty(model.wordType) ? "text" : model.wordType;
        boolean keywordChanged = !isSameSudKeywords(sudGameKeywords, keywords)
                || !TextUtils.equals(sudGameWordType, newWordType);
        sudGameKeywords.clear();
        sudGameKeywords.addAll(keywords);
        sudGameKeyword = getSudPrimaryKeyword();
        sudGameWordType = newWordType;
        if (keywordChanged) {
            sudGameKeywordHit = false;
            if (!sudGameKeywords.isEmpty()) {
                sudFSTAPPDecorator.notifyAPPCommonSelfTextHitState(false, sudGameKeyword, "");
            }
        }
    }

    private void addSudKeyword(ArrayList<String> keywords, String keyword) {
        if (TextUtils.isEmpty(keyword)) {
            return;
        }
        for (String item : keywords) {
            if (TextUtils.equals(item, keyword)) {
                return;
            }
        }
        keywords.add(keyword);
    }

    private boolean isSameSudKeywords(ArrayList<String> oldKeywords, ArrayList<String> newKeywords) {
        if (oldKeywords.size() != newKeywords.size()) {
            return false;
        }
        for (int i = 0; i < oldKeywords.size(); i++) {
            if (!TextUtils.equals(oldKeywords.get(i), newKeywords.get(i))) {
                return false;
            }
        }
        return true;
    }

    private String getSudPrimaryKeyword() {
        return sudGameKeywords.isEmpty() ? "" : sudGameKeywords.get(0);
    }

    private boolean isSudTextHit(String text) {
        if (TextUtils.isEmpty(text) || sudGameKeywords.isEmpty()) {
            return false;
        }
        String normalizedText = normalizeSudAsrText(text);
        for (String keyword : sudGameKeywords) {
            String normalizedKeyword = normalizeSudAsrText(keyword);
            if (TextUtils.isEmpty(normalizedKeyword)) {
                continue;
            }
            if ("number".equals(sudGameWordType)) {
                if (TextUtils.equals(normalizedText, normalizedKeyword)) {
                    return true;
                }
            } else if (normalizedText.contains(normalizedKeyword)) {
                return true;
            }
        }
        return false;
    }

    private String normalizeSudAsrText(String text) {
        if (TextUtils.isEmpty(text)) {
            return "";
        }
        return text.toLowerCase()
                .replaceAll("[\\s\\p{Punct}，。？！、；：“”‘’（）【】《》]+", "");
    }

    @Override
    public void onGameLoadingProgress(int stage, int retCode, int progress) {
        HnLogUtils.d(TAG, "onGameLoadingProgress ==>> stage ==>> " + stage + ", ret_code ==>> " + retCode + ", progress ==>> " + progress);
        if (null != onSudGameCallback) {
            onSudGameCallback.onGameLoadingProgress(stage, retCode, progress);
        }
    }

    public String getSudGameKeyword() {
        return sudGameKeyword;
    }

    public void setSudGameKeyword(String sudGameKeyword) {
        this.sudGameKeyword = sudGameKeyword;
        sudGameKeywords.clear();
        addSudKeyword(sudGameKeywords, sudGameKeyword);
        sudGameKeywordHit = false;
    }

    public void setOnSudGameCallback(OnSudGameCallback onSudGameCallback) {
        this.onSudGameCallback = onSudGameCallback;
    }

    public interface OnSudGameCallback {
        void onGameLoadingProgress(int stage, int retCode, int progress);

        void onGameMGCommonSelfClickJoinBtn(ISudFSMStateHandle handle, SudMGPMGState.MGCommonSelfClickJoinBtn model);

        void onGameMGCommonSelfClickCancelJoinBtn();

        void onGameMGCommonSelfMicrophone(boolean isOn, int state);

        void onGameMGCommonGameSendBurstWord(String text);

        void onPlayerMGCommonPlayerIn(String userId, boolean isIn);

        void onPlayerMGCommonPlayerPlaying(String userId, boolean isPlaying, String gameRoundId);
    }

}
