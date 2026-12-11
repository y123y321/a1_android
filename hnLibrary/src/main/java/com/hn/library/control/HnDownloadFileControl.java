package com.hn.library.control;


import com.hn.library.R;
import com.hn.library.utils.HnUiUtils;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

import okhttp3.OkHttpClient;
import okhttp3.Request;


/**
 * Copyright (C) 2016,  All rights reserved.
 * 类描述：上传图片
 * 创建人：刘勇
 * 创建时间：2017/2/22 16:22
 * 修改人：刘勇
 * 修改时间：2017/2/22 16:34
 * 修改备注：
 * Version:  1.0.0
 */

public class HnDownloadFileControl {

    public interface DownStutaListener {
        void downloadSuccess(String url, String path);

        void downloadError(int code, String msg);
    }


    public static void down(final String downloadURl, final String savePath, final DownStutaListener mListener) {
//        String mBaseUrl = "", mEndUrl = "";
//        if (!TextUtils.isEmpty(downloadURl)) {
//            String[] split = downloadURl.split(".com");
//            if (split.length > 1) {
//                mBaseUrl = split[0] + ".com";
//                mEndUrl = split[1];
//            }
//        }
//        if (TextUtils.isEmpty(mBaseUrl)) {
//            if (mListener != null)
//                mListener.downloadError(1001, HnUiUtils.getString(R.string.the_file_not_exite));
//            return;
//        }
//
//        Retrofit.Builder retrofitBuilder = new Retrofit.Builder()
//                .addCallAdapterFactory(RxJava2CallAdapterFactory.create())
//                .addConverterFactory(GsonConverterFactory.create())
//                .baseUrl(mBaseUrl);
//        OkHttpClient.Builder builder = new OkHttpClient.Builder();
//        DownloadApi retrofit = retrofitBuilder
//                .client(builder.build())
//                .build().create(DownloadApi.class);
//
//        Call<ResponseBody> call = retrofit.retrofitDownload(mEndUrl);
//        call.enqueue(new Callback<ResponseBody>() {
//            @Override
//            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
//                try {
//                    if (200 != response.code()) {
//                        if (mListener != null)
//                            mListener.downloadError(1001, HnUiUtils.getString(R.string.the_file_not_exite));
//                        return;
//                    }
//                    InputStream is = response.body().byteStream();
//                    File file = new File(savePath);
//                    FileOutputStream fos = new FileOutputStream(file);
//                    BufferedInputStream bis = new BufferedInputStream(is);
//                    byte[] buffer = new byte[1024];
//                    int len;
//                    while ((len = bis.read(buffer)) != -1) {
//                        fos.write(buffer, 0, len);
//                        fos.flush();
//                    }
//                    fos.close();
//                    bis.close();
//                    is.close();
//                    if (mListener != null) mListener.downloadSuccess(downloadURl, savePath);
//                } catch (Exception e) {
//                    if (mListener != null) mListener.downloadError(1001, e.getMessage());
//                }
//            }
//
//            @Override
//            public void onFailure(Call<ResponseBody> call, Throwable t) {
//                if (mListener != null) mListener.downloadError(1001, t.getMessage());
//            }
//
//        });


        Request request = new Request.Builder().url(downloadURl).build();
        okhttp3.Call call = new OkHttpClient.Builder().build().newCall(request);
        call.enqueue(new okhttp3.Callback() {

            @Override
            public void onFailure(okhttp3.Call call, IOException e) {
                if (mListener != null) mListener.downloadError(1001, e.getMessage());
            }

            @Override
            public void onResponse(okhttp3.Call call, okhttp3.Response response) throws IOException {
                try {
                    if (200 != response.code()) {
                        if (mListener != null)
                            mListener.downloadError(1001, HnUiUtils.getString(R.string.the_file_not_exite));
                        return;
                    }
                    InputStream is = response.body().byteStream();
                    File file = new File(savePath);
                    FileOutputStream fos = new FileOutputStream(file);
                    BufferedInputStream bis = new BufferedInputStream(is);
                    byte[] buffer = new byte[1024];
                    int len;
                    while ((len = bis.read(buffer)) != -1) {
                        fos.write(buffer, 0, len);
                        fos.flush();
                    }
                    fos.close();
                    bis.close();
                    is.close();
                    if (mListener != null) mListener.downloadSuccess(downloadURl, savePath);
                } catch (Exception e) {
                    if (mListener != null) mListener.downloadError(1001, e.getMessage());
                }
            }
        });
    }

//    public interface DownloadApi {
//        @GET
//        Call<ResponseBody> retrofitDownload(@Url String url);
//    }
}
