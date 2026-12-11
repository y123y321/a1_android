package com.yuyin.live.room.activity;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.utils.HnToastUtils;
import com.reslibrarytwo.event.HnRoomGameEventBusModel;
import com.yuyin.live.R;
import com.yuyin.live.biz.HnRoomGameBiz;
import com.hn.library.ext.ExtKt;

import org.greenrobot.eventbus.EventBus;

import butterknife.BindView;
import butterknife.OnClick;

public class HnRoomUpdateGameActivity extends BaseActivity {

    private final int MAX_INPUT_SIZE = 150;//最大输入字符

    @BindView(R.id.etGameContent)
    EditText etContent;
    @BindView(R.id.etGameName)
    EditText etGameName;
    @BindView(R.id.tvNum)
    TextView tvNum;

    private HnRoomGameBiz mGameBiz;
    private String mRoomId;
    private String gameName;
    private String gameContent;
    private String gameId;
    private String gameConfigId;

    public static void actionStart(Activity activity,String mRoomId){
        activity.startActivity(
                new Intent(activity,HnRoomUpdateGameActivity.class)
                    .putExtra("mRoomId",mRoomId)
        );
    }

    public static void actionStart(Activity activity,
                                   String mRoomId,String gameId,String gameConfigId,
                                   String gameName,String gameContent){
        activity.startActivity(
                new Intent(activity,HnRoomUpdateGameActivity.class)
                        .putExtra("mRoomId",mRoomId)
                        .putExtra("gameName",gameName)
                        .putExtra("gameContent",gameContent)
                        .putExtra("gameId",gameId)
                        .putExtra("gameConfigId",gameConfigId)
        );
    }

    @Override
    public int getContentViewId() {
        return R.layout.activity_hn_room_update_game;
    }

    @Override
    public void onCreateNew(Bundle savedInstanceState) {
        setShowTitleBar(false);
        setSwipeBackEnable(false);
        mGameBiz = new HnRoomGameBiz();
        mRoomId = getIntent().getStringExtra("mRoomId");
        gameName = getIntent().getStringExtra("gameName");
        gameContent = getIntent().getStringExtra("gameContent");
        gameId = getIntent().getStringExtra("gameId");
        gameConfigId = getIntent().getStringExtra("gameConfigId");

        if (!TextUtils.isEmpty(gameName)){
            etGameName.setText(gameName);
        }
        if (!TextUtils.isEmpty(gameContent)){
            etContent.setText(gameContent);
            tvNum.setText(gameContent.length() + "/" + MAX_INPUT_SIZE);
        }


        initEditTextContent();
    }

    private void initEditTextContent() {
        etContent.addTextChangedListener(new TextWatcher() {
            CharSequence temp = null;
            int editStart = 0;
            int editEnd = 0;

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                temp = s;
            }

            @SuppressLint("SetTextI18n")
            @Override
            public void afterTextChanged(Editable s) {
                editStart = etContent.getSelectionStart();
                editEnd = etContent.getSelectionEnd();
                if (temp != null && temp.length() <= MAX_INPUT_SIZE)
                    tvNum.setText(temp.length() + "/" + MAX_INPUT_SIZE);
                if (temp != null && temp.length() > MAX_INPUT_SIZE) {
                    s.delete(editStart - 1, editEnd);
                    int tempSelection = editStart;
                    etContent.setText(s);
                    etContent.setSelection(tempSelection);
                }
            }
        });
    }

    @Override
    public void getInitData() {

    }

    @OnClick({R.id.ibBack, R.id.tvSave})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case R.id.ibBack:
                finish();
                break;
            case R.id.tvSave:
                if (etGameName.getText().toString().length() < 2){
                    HnToastUtils.showCenterToast("游戏名不能少于2个字");
                    return;
                }
                if (etGameName.getText().toString().length() > 10){
                    HnToastUtils.showCenterToast("游戏名最多10个字");
                    return;
                }
                if (etContent.getText().toString().length() < 10){
                    HnToastUtils.showCenterToast("游戏规则不能少于10个字");
                    return;
                }
                mGameBiz.saveRoomGame(mRoomId, gameId, gameConfigId,
                        etGameName.getText().toString(), etContent.getText().toString(),
                        new BaseRequestStateListener() {
                            @Override
                            public void requesting() { }
                            @Override
                            public void requestSuccess(String type, String response, Object obj) {
                                if (isFinishing()) return;
                                ExtKt.hideKeyboard(HnRoomUpdateGameActivity.this);
                                if (!TextUtils.isEmpty(response)){
                                    HnToastUtils.showCenterToast(response);
                                }
                                EventBus.getDefault().post(new HnRoomGameEventBusModel(HnRoomGameEventBusModel.TYPE_GAME_LIST_REFRESH));
                                finish();
                            }

                            @Override
                            public void requestFail(String type, int code, String msg) {
                                if (isFinishing()) return;
                                ExtKt.hideKeyboard(HnRoomUpdateGameActivity.this);
                                HnToastUtils.showCenterToast(msg);
                                finish();
                            }
                        });
                break;
        }
    }
}
