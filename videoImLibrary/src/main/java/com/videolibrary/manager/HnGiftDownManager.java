package com.videolibrary.manager;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;

import com.hn.library.control.HnDownloadFileControl;
import com.hn.library.utils.HnFileUtils;
import com.hn.library.utils.HnLogUtils;
import com.hn.library.utils.HnUiUtils;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.model.Progress;
import com.lzy.okgo.request.GetRequest;
import com.lzy.okserver.OkDownload;
import com.lzy.okserver.download.DownloadListener;
import com.orhanobut.hawk.Hawk;
import com.reslibrarytwo.bean.HnGiftDownBean;
import com.reslibrarytwo.event.HnGiftEvent;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.Serializable;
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

public class HnGiftDownManager {
    private String TAG = "HnGiftDownManager";
    private static HnGiftDownManager instance;
    /**
     * 正在下载中的礼物
     */
    private List<HnGiftDownBean> mDownloadingGiftData = new ArrayList<>();

    /**
     * 下载监听器
     */
    private HnDownloadGiftListener listener;

    public static HnGiftDownManager getInstance() {
        if (instance == null) instance = new HnGiftDownManager();
        return instance;
    }

    /**
     * 检查哪些礼物需要下载
     */
    public void checkNeedDown(List<HnGiftDownBean> mBigGiftBean) {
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
    private List<HnGiftDownBean> getDownloadZipList(List<HnGiftDownBean> mBigGiftData) {
        List<HnGiftDownBean> mNeedDownData = new ArrayList<>();

        for (HnGiftDownBean giftBean : mBigGiftData) {
            HnGiftDownBean oldBean = Hawk.get(HnGiftDownBean.GIFT_ID + giftBean.getGiftId());
            if (oldBean == null || TextUtils.isEmpty(oldBean.getGiftId())) {
                mNeedDownData.add(giftBean);
            } else {
                //判断该大礼物是否在sd卡中存在
                if (Environment.getExternalStorageState().equals(Environment.MEDIA_MOUNTED)) {
                    if (TextUtils.isEmpty(oldBean.getGiftSourcePath())) {
                        mNeedDownData.add(giftBean);
                    } else {
                        File file = new File(oldBean.getGiftSourcePath());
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
    public void downloadGift(List<HnGiftDownBean> list) {
        if (list.size() == 0) {
            return;
        }
        List<HnGiftDownBean> result = addDownloadListData(list);
        if (result != null && result.size() > 0) {
            Observable.fromIterable(result)
                    .subscribeOn(Schedulers.io())
                    .observeOn(Schedulers.io())
//                    .observeOn(AndroidSchedulers.mainThread())
                    .map((Function<HnGiftDownBean, Boolean>) data -> downLoadBigLift(data, false))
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
    private List<HnGiftDownBean> addDownloadListData(List<HnGiftDownBean> list) {
        for (int i = 0; i < list.size(); i++) {
            List<String> giftIdList = getGiftIdList();
            if (!giftIdList.contains(list.get(i).getGiftId())) {
                mDownloadingGiftData.add(list.get(i));
            }
        }
        return mDownloadingGiftData;
    }

    /**
     * 获取需要下载的礼物列表id集合
     *
     * @return
     */
    public List<String> getGiftIdList() {
        List<String> ids = new ArrayList<>();
        for (int i = 0; i < mDownloadingGiftData.size(); i++) {
            ids.add(mDownloadingGiftData.get(i).getGiftId());
        }
        return ids;
    }


    /**
     * 下载大礼物
     *
     * @param bean 礼物数据
     * @return
     */
    public boolean downLoadBigLift(HnGiftDownBean bean, boolean isOnLive) {
        if (bean == null || TextUtils.isEmpty(bean.getGiftSourceUrl())) {
            return false;
        }
        if (!Environment.getExternalStorageState().equals(Environment.MEDIA_MOUNTED))return false;
        try {
            String zipUrl = bean.getGiftSourceUrl();
            HnLogUtils.i(TAG, "文件包下载的地址:" + zipUrl);
            int firstIndex = zipUrl.lastIndexOf("/");
            String fileName = zipUrl.substring(firstIndex + 1, zipUrl.length());
            String dir = HnUiUtils.getContext().getExternalFilesDir(null) + "/zip/";
            int lastIndex = fileName.lastIndexOf(".");
            String zipdir = HnUiUtils.getContext().getExternalFilesDir(null) + "/zip/" + fileName.substring(0, lastIndex);
            String pathSave = dir + fileName;
            HnLogUtils.i(TAG, "文件包本地存储的地址:" + pathSave + "--->" + zipdir);
            File downloadFile = null;
            //主目录
            File mainFile = new File(dir);
            if (!mainFile.exists()) {
                mainFile.mkdirs();
            }
            File zipFile = new File(zipdir);
            if (!zipFile.exists()) {
                zipFile.mkdirs();
            }
            if (mainFile != null && mainFile.exists()) {
                downloadFile = new File(pathSave);
                if (downloadFile.exists()) {
                    downloadFile.delete();
                }
                downloadFile.createNewFile();
                HnLogUtils.i(TAG, "文件是否创建成功：" + downloadFile.exists());




                GetRequest<File> request = OkGo.<File>get(bean.getGiftSourceUrl());
                //这里第一个参数是tag，代表下载任务的唯一标识，传任意字符串都行，需要保证唯一,我这里用url作为了tag
                OkDownload.request(bean.getGiftId(), request)//
                        .priority(1)//
                        .extra1(bean)//
                        .save()//
                        .register(new DownloadListener(bean.getGiftId()) {
                            @Override
                            public void onStart(Progress progress) {

                            }

                            @Override
                            public void onProgress(Progress progress) {

                            }

                            @Override
                            public void onError(Progress progress) {
                                if (listener != null) {
                                    listener.downloadGiftFail(1, progress.exception.getMessage(), bean);
                                }
//                                        file.delete();
                                HnLogUtils.i(TAG, "礼物id:"+bean.getGiftId()+" 下载失败:");

                            }

                            @Override
                            public void onFinish(File file, Progress progress) {
                                //更新数据
                                try {
                                    if (file.getAbsolutePath().endsWith(".svga")) {
                                        bean.setGiftSourcePath(file.getAbsolutePath());
                                        Hawk.put(HnGiftDownBean.GIFT_ID + bean.getGiftId(), bean);
                                        HnLogUtils.i(TAG,"礼物id:"+bean.getGiftId()+"svga文件下载完成" + file.getAbsolutePath());
                                        if (listener != null) {
                                            listener.downloadGiftSuccess(false, bean, null);
                                        }
                                    } else if (unZip(file.getAbsolutePath(), zipdir)) {
                                        bean.setGiftSourcePath(zipdir);
                                        Hawk.put(HnGiftDownBean.GIFT_ID + bean.getGiftId(), bean);
                                        HnLogUtils.i(TAG, "礼物id:"+bean.getGiftId()+" zip文件下载完成" + zipdir);
                                        if (listener != null) {
                                            listener.downloadGiftSuccess(false, bean, null);
                                        }
                                        HnFileUtils.deleteFile(file);
                                    } else {
                                        if (listener != null) {
                                            listener.downloadGiftFail(1, "礼物id:"+bean.getGiftId()+" 解压失败", bean);
                                        }
                                    }
                                } catch (Exception e) {
                                }
                                removeDownloadListData(bean);

                            }

                            @Override
                            public void onRemove(Progress progress) {

                            }
                        })
                        .start();
            }
        } catch (Exception e) {
            HnLogUtils.i(TAG, "下载出现异常：" + e.getMessage());
        }
        return true;

    }

    public void removeDownloadListData(HnGiftDownBean bean) {
        if (bean != null) {
            HnLogUtils.i(TAG, "移除需要下载元素之前的集合长度：" + mDownloadingGiftData.size());
            for (int i = 0; i < mDownloadingGiftData.size(); i++) {
                if (mDownloadingGiftData.get(i).getGiftId().equals(bean.getGiftId())) {
                    mDownloadingGiftData.remove(bean);
                }
            }
            HnLogUtils.i(TAG, "移除需要下载元素之后的集合长度：" + mDownloadingGiftData.size());
        }
    }

    /**
     * 解压
     *
     * @param zipFile
     * @param targetDir
     */
    private boolean unZip(String zipFile, String targetDir) {
        int BUFFER = 4096; //这里缓冲区我们使用4KB，
        String strEntry; //保存每个zip的条目名称
        try {
            BufferedOutputStream dest = null; //缓冲输出流
            FileInputStream fis = new FileInputStream(zipFile);
            ZipInputStream zis = new ZipInputStream(new BufferedInputStream(fis));
            ZipEntry entry; //每个zip条目的实例
            while ((entry = zis.getNextEntry()) != null) {
                try {
                    HnLogUtils.i("Unzip: ", "=" + entry);
                    int count;
                    byte data[] = new byte[BUFFER];
                    strEntry = entry.getName();
                    File entryFile = new File(targetDir, strEntry);
                    File entryDir = new File(targetDir);
                    if (!entryDir.exists()) {
                        entryDir.mkdirs();
                    }
                    FileOutputStream fos = new FileOutputStream(entryFile);
                    dest = new BufferedOutputStream(fos, BUFFER);
                    while ((count = zis.read(data, 0, BUFFER)) != -1) {
                        dest.write(data, 0, count);
                    }
                    dest.flush();
                    dest.close();

                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
            zis.close();
            HnLogUtils.i(TAG, "解析成功");
        } catch (Exception cwj) {
            HnLogUtils.i(TAG, "解压失败:" + cwj.getMessage());
            return false;
        }

        return true;
    }


    /**
     * 是否需要下载大礼物
     *
     * @param mGift
     * @return
     */
//    public boolean isNeedDownloadBigGift(HnGiftEvent mGift) {
//        if (!TextUtils.isEmpty(mGift.getGiftSource())) {
//            HnGiftDownBean downBean = Hawk.get(HnGiftDownBean.GIFT_ID + mGift.getGiftId());
//            if (downBean == null || TextUtils.isEmpty(downBean.getGiftId())) {
//                downLoadBigLift(new HnGiftDownBean(mGift.getGiftId(), mGift.getGiftSource()), true);
//                return true;
//            } else {
//                //判断该大礼物是否在sd卡中存在
//                if (Environment.getExternalStorageState().equals(Environment.MEDIA_MOUNTED)) {
//                    if (TextUtils.isEmpty(downBean.getGiftSourcePath())) {
//                        downLoadBigLift(new HnGiftDownBean(mGift.getGiftId(), mGift.getGiftSource()), true);
//                        return true;
//                    } else {
//                        File file = new File(downBean.getGiftSourcePath());
//                        if (file == null || !file.exists()) {
//                            downLoadBigLift(new HnGiftDownBean(mGift.getGiftId(), mGift.getGiftSource()), true);
//                            return true;
//                        }
//                    }
//                }
//            }
//        }
//        return false;
//    }

    public boolean isNeedDownloadBigGift(HnGiftEvent mGift) {
        if (!TextUtils.isEmpty(mGift.getGiftSource())&&!mGift.getGiftSource().toLowerCase().endsWith(".svga")) {
            HnGiftDownBean downBean = Hawk.get(HnGiftDownBean.GIFT_ID + mGift.getGiftId());
            if (downBean == null || TextUtils.isEmpty(downBean.getGiftId())) {
                downLoadBigLift(new HnGiftDownBean(mGift.getGiftId(), mGift.getGiftSource()), true);
                return true;
            } else {
                //判断该大礼物是否在sd卡中存在
                if (Environment.getExternalStorageState().equals(Environment.MEDIA_MOUNTED)) {
                    if (TextUtils.isEmpty(downBean.getGiftSourcePath())) {
                        downLoadBigLift(new HnGiftDownBean(mGift.getGiftId(), mGift.getGiftSource()), true);
                        return true;
                    } else {
                        File file = new File(downBean.getGiftSourcePath());
                        if (file == null || !file.exists()) {
                            downLoadBigLift(new HnGiftDownBean(mGift.getGiftId(), mGift.getGiftSource()), true);
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public interface HnDownloadGiftListener {


        /**
         * 礼物下载成功
         *
         * @param data   礼物数据
         * @param isShow 下载完成后是否显示
         * @param obj    数据
         */
        void downloadGiftSuccess(boolean isShow, HnGiftDownBean data, Object obj);

        /**
         * 礼物下载失败
         *
         * @param code 错误码
         * @param msg  原因
         * @param data 礼物数据
         */
        void downloadGiftFail(int code, String msg, HnGiftDownBean data);
    }
}
