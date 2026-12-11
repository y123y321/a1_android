package com.videolibrary.manager;

import android.os.Environment;
import android.text.TextUtils;

import com.hn.library.control.HnDownloadFileControl;
import com.hn.library.utils.HnFileUtils;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnUiUtils;
import com.orhanobut.hawk.Hawk;
import com.reslibrarytwo.bean.HnEmojiDownBean;
import com.reslibrarytwo.bean.HnMoodDownBean;
import com.reslibrarytwo.event.HnEmojiEvent;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;

/**
 */

public class HnEmojiDownManager {
    private String TAG = "HnEmojiDownManager";
    private static HnEmojiDownManager instance;
    /**
     * 正在下载中的礼物
     */
    private List<HnEmojiDownBean> mDownloadingEmojiData = new ArrayList<>();

    /**
     * 下载监听器
     */
    private HnDownloadEmojiListener listener;

    public static HnEmojiDownManager getInstance() {
        if (instance == null) instance = new HnEmojiDownManager();
        return instance;
    }

    /**
     * 检查哪些礼物需要下载
     */
    public void checkNeedDown(List<HnEmojiDownBean> mBigGiftBean) {
        Observable.just(mBigGiftBean)
                .map(data -> getDownloadZipList(data))
//                .observeOn(AndroidSchedulers.mainThread())
                .observeOn(Schedulers.io())
                .subscribeOn(Schedulers.io())
                .subscribe(list -> {
                    if (list != null && list.size() > 0) {
                        downloadGift(list);
                    }

                });
    }

    /**
     * 返回需要下载的礼物数据
     *
     * @param mBigGiftData
     * @return
     */
    private List<HnEmojiDownBean> getDownloadZipList(List<HnEmojiDownBean> mBigGiftData) {
        List<HnEmojiDownBean> mNeedDownData = new ArrayList<>();

        for (HnEmojiDownBean giftBean : mBigGiftData) {
            HnEmojiDownBean oldBean = Hawk.get(HnEmojiDownBean.EMOJI_ID + giftBean.getEmojiId());
            if (oldBean == null || TextUtils.isEmpty(oldBean.getEmojiId())) {
                mNeedDownData.add(giftBean);
            } else {
                //判断该表情是否在sd卡中存在
                if (Environment.getExternalStorageState().equals(Environment.MEDIA_MOUNTED)) {
                    if (TextUtils.isEmpty(oldBean.getEmojiSourcePath())) {
                        mNeedDownData.add(giftBean);
                    } else {
                        File file = new File(oldBean.getEmojiSourcePath());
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
     * 下载礼物
     *
     * @param list
     */
    public void downloadGift(List<HnEmojiDownBean> list) {
        if (list.size() == 0) {
            return;
        }
        List<HnEmojiDownBean> result = addDownloadListData(list);
        if (result != null && result.size() > 0) {
            Observable.fromIterable(result)
                    .subscribeOn(Schedulers.io())
                    .observeOn(Schedulers.io())
//                    .observeOn(AndroidSchedulers.mainThread())
                    .map((Function<HnEmojiDownBean, Boolean>) data -> downLoadBigLift(data, false))
                    .subscribe(new Consumer<Boolean>() {
                        @Override
                        public void accept(Boolean aVoid) throws Exception {

                        }
                    });
        }
    }

    /**
     * 添加下载列表中的元素
     *
     * @param list
     */
    private List<HnEmojiDownBean> addDownloadListData(List<HnEmojiDownBean> list) {
        for (int i = 0; i < list.size(); i++) {
            List<String> giftIdList = getGiftIdList();
            if (!giftIdList.contains(list.get(i).getEmojiId())) {
                mDownloadingEmojiData.add(list.get(i));
            }
        }
        return mDownloadingEmojiData;
    }

    /**
     * 获取需要下载的礼物列表id集合
     *
     * @return
     */
    public List<String> getGiftIdList() {
        List<String> ids = new ArrayList<>();
        for (int i = 0; i < mDownloadingEmojiData.size(); i++) {
            ids.add(mDownloadingEmojiData.get(i).getEmojiId());
        }
        return ids;
    }


    /**
     * 下载大礼物
     *
     * @param bean 礼物数据
     * @return
     */
    public boolean downLoadBigLift(HnEmojiDownBean bean, boolean isOnLive) {
        if (bean == null || TextUtils.isEmpty(bean.getEmojiSourceUrl())) {
            return false;
        }
        try {
            HnLogUtils.i(TAG, "文件包下载的地址:" + bean.getEmojiSourceUrl());
            int firstIndex = bean.getEmojiSourceUrl().lastIndexOf("/");
            String fileName = bean.getEmojiSourceUrl().substring(firstIndex + 1, bean.getEmojiSourceUrl().length());
            String dir = HnUiUtils.getContext().getExternalFilesDir(null) + "/micemoji/";
            String path = dir + fileName;
            File downloadFile = null;
            //主目录
            File mainFile = new File(dir);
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

                HnDownloadFileControl.down(bean.getEmojiSourceUrl(), path, new HnDownloadFileControl.DownStutaListener() {
                    @Override
                    public void downloadSuccess(String url, final String path) {
                        //更新数据
                        bean.setEmojiSourcePath(path);
                        Hawk.put(HnEmojiDownBean.EMOJI_ID + bean.getEmojiId(), bean);
                        HnLogUtils.i(TAG, "emoji文件下载完成" + path);
                        if (listener != null) {
                            listener.downloadEmojiSuccess(false, bean, null);
                        }
                        removeDownloadListData(bean);
                    }

                    @Override
                    public void downloadError(final int code, final String msg) {
                        if (listener != null) {
                            listener.downloadEmojiFail(code, msg, bean);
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

    public void removeDownloadListData(HnEmojiDownBean bean) {
        if (bean != null) {
            HnLogUtils.i(TAG, "移除需要下载元素之前的集合长度：" + mDownloadingEmojiData.size());
            for (int i = 0; i < mDownloadingEmojiData.size(); i++) {
                if (mDownloadingEmojiData.get(i).getEmojiId().equals(bean.getEmojiId())) {
                    mDownloadingEmojiData.remove(bean);
                }
            }
            HnLogUtils.i(TAG, "移除需要下载元素之后的集合长度：" + mDownloadingEmojiData.size());
        }
    }


    /**
     * 是否需要下载大礼物
     *
     * @param mEmoji
     * @return
     */
    public boolean isNeedDownloadEmoji(HnEmojiEvent mEmoji) {
        if (!TextUtils.isEmpty(mEmoji.getEmojiSource())) {
            HnEmojiDownBean downBean = Hawk.get(HnEmojiDownBean.EMOJI_ID + mEmoji.getEmojiId());
            if (downBean == null || TextUtils.isEmpty(downBean.getEmojiId())) {
                downLoadBigLift(new HnEmojiDownBean(mEmoji.getEmojiId(), mEmoji.getEmojiSource()), true);
                return true;
            } else if (Environment.getExternalStorageState().equals(Environment.MEDIA_MOUNTED)) {
                //判断该大礼物是否在sd卡中存在
                if (TextUtils.isEmpty(downBean.getEmojiSourcePath())) {
                    downLoadBigLift(new HnEmojiDownBean(mEmoji.getEmojiId(), mEmoji.getEmojiSource()), true);
                    return true;
                } else {
                    File file = new File(downBean.getEmojiSourcePath());
                    if (file == null || !file.exists()) {
                        downLoadBigLift(new HnEmojiDownBean(mEmoji.getEmojiId(), mEmoji.getEmojiSource()), true);
                        return true;
                    }
                }
            }

        }
        return false;
    }

    public interface HnDownloadEmojiListener {


        /**
         * 礼物下载成功
         *
         * @param data   礼物数据
         * @param isShow 下载完成后是否显示
         * @param obj    数据
         */
        void downloadEmojiSuccess(boolean isShow, HnEmojiDownBean data, Object obj);

        /**
         * 礼物下载失败
         *
         * @param code 错误码
         * @param msg  原因
         * @param data 礼物数据
         */
        void downloadEmojiFail(int code, String msg, HnEmojiDownBean data);
    }
}
