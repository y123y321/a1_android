package com.yuyin.live.downservice;

import android.app.IntentService;
import android.content.Intent;
import android.text.TextUtils;

import com.hn.library.config.HnConstants;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnPrefUtils;
import com.hn.library.utils.HnToastUtils;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.model.Progress;
import com.lzy.okgo.request.GetRequest;
import com.lzy.okserver.OkDownload;
import com.lzy.okserver.download.DownloadListener;

import java.io.File;

/**
 */

public class HnAdverIntentService extends IntentService {


    public HnAdverIntentService() {
        super("HnAdverIntentService");
    }

    @Override
    public void onCreate() {
        super.onCreate();
    }

    @Override
    protected void onHandleIntent(Intent intent) {
        HnLogUtils.e("广告运行中...");
        try {
            String url = intent.getStringExtra("url");
            if (TextUtils.isEmpty(url)) return;
            if (!url.toLowerCase().startsWith("http")){
//                HnToastUtils.showToastShort("非网络视频无法下载");
                return;
            }
            GetRequest<File> request = OkGo.get(url);
            //这里第一个参数是tag，代表下载任务的唯一标识，传任意字符串都行，需要保证唯一,我这里用url作为了tag
            OkDownload.request(intent.getStringExtra("id"), request)//
                    .priority(1)//
                    .save()//
                    .register(new DownloadListener(intent.getStringExtra("id")) {
                        @Override
                        public void onStart(Progress progress) {
                        }

                        @Override
                        public void onProgress(Progress progress) {
                        }

                        @Override
                        public void onError(Progress progress) {
                            HnConstants.clearAdvertisiData();
                        }

                        @Override
                        public void onFinish(File file, Progress progress) {
                            HnLogUtils.e("广告下载完成--" + file.getAbsolutePath());
                            HnPrefUtils.setString(HnConstants.Setting.ADVERTISING_PATH, file.getAbsolutePath());
                        }

                        @Override
                        public void onRemove(Progress progress) {
                        }
                    })
                    .start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @Override
    public void onDestroy() {
        super.onDestroy();
        HnLogUtils.e("广告结束运行...");
    }
}
