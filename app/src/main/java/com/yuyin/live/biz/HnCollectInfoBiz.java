package com.yuyin.live.biz;

import android.text.TextUtils;

import com.hn.library.base.BaseActivity;
import com.hn.library.base.BaseRequestStateListener;
import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.HnHashMap;
import com.hn.library.okgocallback.JsonCallback;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.model.HnCollectInfoCategoryModel;
import com.reslibrarytwo.model.HnCollectInfoListModel;

/**
 * 创建日期：2022/5/9 11:04 上午
 *
 * @author lixiaodong
 * @version 1.0
 * 类说明：
 */
public class HnCollectInfoBiz {
    public static final String REQUEST_COLLECT_INFO_CATEGORY = "collect_info_category";//收集信息类目
    public static final String REQUEST_COLLECT_INFO_LIST = "collect_info_list"; //个人信息收集清单

    private BaseActivity context;
    private BaseRequestStateListener listener;

    public HnCollectInfoBiz(BaseActivity context) {
        this.context = context;
    }

    public void setListener(BaseRequestStateListener listener) {
        this.listener = listener;
    }


    /**
     * 收集信息类目
     */
    public void getCollectInfoCategory() {
        if (listener != null) listener.requesting();
        OkGo.<HnCollectInfoCategoryModel>post(NetConstant.setHttpUrl(HnUrl.COLLECT_INFO_CATEGORY))
                .isMultipart(true)
                .execute(new JsonCallback<HnCollectInfoCategoryModel>() {
                    @Override
                    public void onRequestSuccess(HnCollectInfoCategoryModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(REQUEST_COLLECT_INFO_CATEGORY, "", model);
                        }

                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(REQUEST_COLLECT_INFO_CATEGORY, code, msg);
                        }
                    }
                });
    }

    /**
     * 个人信息收集清单
     *
     * @param id        类目ID
     * @param timeRange 筛选范围（不传默认为7天）
     */
    public void getCollectInfoList(String id, String timeRange) {
        if (listener != null) listener.requesting();
        HnHashMap param = new HnHashMap();
        param.put("category_id", id);
        if (!TextUtils.isEmpty(timeRange)) {
            param.put("time_range", timeRange);
        }
        OkGo.<HnCollectInfoListModel>post(NetConstant.setHttpUrl(HnUrl.COLLECT_INFO_LISTING))
                .params(param)
                .isMultipart(true)
                .execute(new JsonCallback<HnCollectInfoListModel>() {
                    @Override
                    public void onRequestSuccess(HnCollectInfoListModel model, String response) {
                        if (listener != null) {
                            listener.requestSuccess(REQUEST_COLLECT_INFO_LIST, "", model);
                        }
                    }

                    @Override
                    public void onRequestFailure(int code, String msg) {
                        if (listener != null) {
                            listener.requestFail(REQUEST_COLLECT_INFO_LIST, code, msg);
                        }
                    }
                });
    }
}
