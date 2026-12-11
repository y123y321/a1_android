package com.videolibrary.manager;

import android.os.Environment;
import android.text.TextUtils;

import com.hn.library.control.HnDownloadFileControl;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnUiUtils;
import com.orhanobut.hawk.Hawk;
import com.reslibrarytwo.bean.HnMoodDownBean;
import com.reslibrarytwo.bean.HnMoodDownBean;
import com.reslibrarytwo.event.HnEmojiEvent;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;

/**
 */

public class HnMoodDownManager {

    private String TAG = "HnMoodDownManager";

    private static HnMoodDownManager instance;

    public static String dirPath = HnUiUtils.getContext().getExternalFilesDir(null) + "/micemood/";

    /**
     * 正在下载中的动态表情
     */
    private List<HnMoodDownBean> mDownloadingMoodData = new ArrayList<>();

    /**
     * 下载监听器
     */
    private HnDownloadMoodListener listener;

    public static HnMoodDownManager getInstance() {
        if (instance == null) instance = new HnMoodDownManager();
        return instance;
    }

    /**
     * 检查哪些动态心情需要下载
     */
    public void checkNeedDown(List<HnMoodDownBean> moodListBean) {
        Observable.just(moodListBean)
                .map(data -> getDownloadZipList(data))
                .observeOn(Schedulers.io())
                .subscribeOn(Schedulers.io())
                .subscribe(list -> {
                    if (list != null && list.size() > 0) {
                        downloadMood(list);
                    }

                });
    }

    /**
     * 下载动态心情
     *
     * @param list
     */
    public void downloadMood(List<HnMoodDownBean> list) {
        if (list.size() == 0) {
            return;
        }
        List<HnMoodDownBean> result = addDownloadListData(list);
        if (result != null && result.size() > 0) {
            Observable.fromIterable(result)
                    .subscribeOn(Schedulers.io())
                    .observeOn(Schedulers.io())
                    .map((Function<HnMoodDownBean, Boolean>) data -> downLoadMoodIv(data, false))
                    .subscribe(new Consumer<Boolean>() {
                        @Override
                        public void accept(Boolean aVoid) throws Exception {

                        }
                    });
        }
    }

    /**
     * 返回需要下载的礼物数据
     *
     * @param mBigGiftData
     * @return
     */
    private List<HnMoodDownBean> getDownloadZipList(List<HnMoodDownBean> mBigGiftData) {
        List<HnMoodDownBean> mNeedDownData = new ArrayList<>();

        for (HnMoodDownBean giftBean : mBigGiftData) {
            HnMoodDownBean oldBean = Hawk.get(HnMoodDownBean.MOOD_ID + giftBean.getMoodId());
            if (oldBean == null || TextUtils.isEmpty(oldBean.getMoodId())) {
                mNeedDownData.add(giftBean);
            } else {
                //判断该表情是否在sd卡中存在
                if (Environment.getExternalStorageState().equals(Environment.MEDIA_MOUNTED)) {
                    if (TextUtils.isEmpty(oldBean.getMoodSourcePath())) {
                        mNeedDownData.add(giftBean);
                    } else {
                        File file = new File(oldBean.getMoodSourcePath());
                        if (file == null || !file.exists()) {
                            mNeedDownData.add(giftBean);
                        }
                    }
                }
            }
        }
        return mNeedDownData;
    }


    /**
     * 添加下载列表中的元素
     *
     * @param list
     */
    private List<HnMoodDownBean> addDownloadListData(List<HnMoodDownBean> list) {
        for (int i = 0; i < list.size(); i++) {
            List<String> giftIdList = getGiftIdList();
            if (!giftIdList.contains(list.get(i).getMoodId())) {
                mDownloadingMoodData.add(list.get(i));
            }
        }
        return mDownloadingMoodData;
    }

    /**
     * 获取需要下载的礼物列表id集合
     *
     * @return
     */
    public List<String> getGiftIdList() {
        List<String> ids = new ArrayList<>();
        for (int i = 0; i < mDownloadingMoodData.size(); i++) {
            ids.add(mDownloadingMoodData.get(i).getMoodId());
        }
        return ids;
    }

    /**
     * 下载动态心情
     *
     * @param bean
     * @return
     */
    public boolean downLoadMoodIv(HnMoodDownBean bean, boolean isOnLive) {
        if (bean == null || TextUtils.isEmpty(bean.getMoodSourceUrl())) {
            return false;
        }
        try {
            HnLogUtils.i(TAG, "动态心情文件包下载的地址:" + bean.getMoodSourceUrl());
            int firstIndex = bean.getMoodSourceUrl().lastIndexOf("/");
            String fileName = bean.getMoodSourceUrl().substring(firstIndex + 1);
            String path = dirPath + fileName;
            File downloadFile;
            //主目录
            File mainFile = new File(dirPath);
            if (!mainFile.exists()) {
                mainFile.mkdirs();
            }
            if (mainFile != null && mainFile.exists()) {
                downloadFile = new File(path);
                if (downloadFile.exists()) {
                    downloadFile.delete();
                }
                downloadFile.createNewFile();
                HnLogUtils.i(TAG, "文件是否创建成功：" + downloadFile.exists());

                HnDownloadFileControl.down(bean.getMoodSourceUrl(), path, new HnDownloadFileControl.DownStutaListener() {
                    @Override
                    public void downloadSuccess(String url, final String path) {
                        //更新数据
                        bean.setMoodSourcePath(path);
                        Hawk.put(HnMoodDownBean.MOOD_ID + bean.getMoodId(), bean);
                        HnLogUtils.i(TAG, "动态表情文件下载完成" + path);
                        if (listener != null) {
                            listener.downloadMoodSuccess(false, bean, null);
                        }
                        removeDownloadListData(bean);
                    }

                    @Override
                    public void downloadError(final int code, final String msg) {
                        if (listener != null) {
                            listener.downloadMoodFail(code, msg, bean);
                        }
                        HnLogUtils.i(TAG, "emoji文件下载失败:" + msg);

                    }
                });

            }
        } catch (Exception e) {
            HnLogUtils.i(TAG, "下载出现异常：" + e.getMessage());
        }
        return true;
    }

    public void removeDownloadListData(HnMoodDownBean bean) {
        if (bean != null) {
            HnLogUtils.i(TAG, "移除需要下载元素之前的集合长度：" + mDownloadingMoodData.size());
            for (int i = 0; i < mDownloadingMoodData.size(); i++) {
                if (mDownloadingMoodData.get(i).getMoodId().equals(bean.getMoodId())) {
                    mDownloadingMoodData.remove(bean);
                }
            }
            HnLogUtils.i(TAG, "移除需要下载元素之后的集合长度：" + mDownloadingMoodData.size());
        }
    }


    public interface HnDownloadMoodListener {

        /**
         * 动态表情下载成功
         *
         * @param isShow 动态表情完成后是否显示
         * @param data   动态表情Bean
         * @param obj    数据
         */
        void downloadMoodSuccess(boolean isShow, HnMoodDownBean data, Object obj);

        /**
         * 动态表情下载失败
         *
         * @param code 错误码
         * @param msg  原因
         * @param data 动态表情
         */
        void downloadMoodFail(int code, String msg, HnMoodDownBean data);
    }
}
