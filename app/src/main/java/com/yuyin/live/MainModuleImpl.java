package com.yuyin.live;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.hn.library.MainModule;
import com.hn.library.RoutePath;
import com.hn.library.Router;
import com.hn.library.config.NetConstant;
import com.hn.library.control.HnAppConfigUtil;
import com.hn.library.manager.HnAppManager;
import com.hn.library.utils.HnDimenUtil;
import com.hn.library.utils.HnSystemUtils;
import com.hn.library.utils.HnToastUtils;
import com.reslibrarytwo.model.GameDetailResponseModel;
import com.reslibrarytwo.model.HnNuggetInfoModel;
import com.yeyinglove.cheng.extra.SceneDelegateWrapper;
import com.yuyin.live.room.activity.HnRoomActivity;
import com.yuyin.live.room.game.nugget.HnNuggetDialog;
import com.yuyin.live.room.game.turntable.HnTurntableDialog;
import com.yuyin.live.room.model.HnRoomSudGameEvent;
import com.yuyin.live.ui.eggfrenzy.dialog.HnEggFrenzyDialog;
import com.yuyin.live.ui.web.HnWebDialog;

import org.greenrobot.eventbus.EventBus;

@Route(path = RoutePath.mainModule)
public class MainModuleImpl implements MainModule {

    @Override
    public void init(Context context) {
    }

    @Override
    public void openGamePage(String roomId,String gameName, String gameId, String code,String showRate, Object data) {
        AppCompatActivity activity = HnAppManager.getInstance().currentActivity();
        if (activity == null) return;
        if (openSudGame(roomId, gameName, gameId, code, data)) {
            return;
        }
        switch (code) {
            case "egg":
                HnEggFrenzyDialog.newInstance(roomId).show(activity.getSupportFragmentManager(), "eggFrenzy");
                break;
            case "nugget":
                HnNuggetDialog.Companion.getInstance(roomId, HnDimenUtil.px2dip(activity, HnSystemUtils.getScreenW(activity) * 1.34f), (HnNuggetInfoModel.DBean) data)
                        .show(activity.getSupportFragmentManager());
                break;
            case "turnable":
                HnTurntableDialog.Companion.getInstance(roomId).show(activity.getSupportFragmentManager());
                break;
            case "capsule_toys":
                Bundle bundle1 = new Bundle();
                bundle1.putString("roomId", roomId);
                Router.Companion.openDialogScene(activity, RoutePath.capsuleToys, bundle1);
                break;
            default: {
                Bundle bundle = new Bundle();
                bundle.putString("url", data.toString());
                bundle.putString("roomId", roomId);
                bundle.putString("gameId", gameId);
                bundle.putString("name", gameName);
                if(!showRate.isEmpty()){
                    bundle.putFloat("heightRatio", Float.parseFloat(showRate));
                }
                Router.Companion.openDialogScene(activity, RoutePath.h5Game, bundle);
            }
        }
    }

    private boolean openSudGame(String roomId, String gameName, String gameId, String gameCode, Object data) {
        if (!(data instanceof GameDetailResponseModel.DBean)) {
            return false;
        }
        GameDetailResponseModel.DBean detail = (GameDetailResponseModel.DBean) data;
        String sudCode = detail.getCode();
        String sudUid = detail.getUid();
        long mgId = detail.getMgId();
        if (TextUtils.isEmpty(sudCode) || TextUtils.isEmpty(sudUid)) {
            HnToastUtils.showToastShort("游戏登录信息为空");
            return true;
        }
//        long mgId = parseGameId(mgId);
        if (mgId <= 0) {
            HnToastUtils.showToastShort("游戏ID无效");
            return true;
        }
        EventBus.getDefault().post(new HnRoomSudGameEvent(roomId, gameId, gameCode, gameName, sudUid, sudCode,mgId));
        return true;
    }

    private long parseGameId(String gameId) {
        if (TextUtils.isEmpty(gameId)) {
            return 0L;
        }
        try {
            return Long.parseLong(gameId);
        } catch (Exception e) {
            return 0L;
        }
    }
}
