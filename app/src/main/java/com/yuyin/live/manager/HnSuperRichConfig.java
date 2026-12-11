package com.yuyin.live.manager;

import android.text.TextUtils;

import com.hn.library.config.HnUrl;
import com.hn.library.config.NetConstant;
import com.hn.library.okgocallback.JsonCallback;
import com.lzy.okgo.OkGo;
import com.reslibrarytwo.bean.HnUserBubbleGifListBean;
import com.reslibrarytwo.model.HnSuperRichConfigModel;

public class HnSuperRichConfig {

    private static HnSuperRichConfig INSTANCE;

    private HnSuperRichConfigModel.DBean bean;

    public static HnSuperRichConfig getInstance() {
        if (INSTANCE == null) {
            synchronized (HnSuperRichConfig.class) {
                if (INSTANCE == null) {
                    INSTANCE = new HnSuperRichConfig();
                }
            }
        }
        return INSTANCE;
    }
    /**
     * 获取装饰资源网络地址前缀
     */
    public String getOrnamentSourcePrefix() {
        if (bean == null) {
            return "";
        }
        return bean.getOrnament_source_prefix();
    }

    public String getOnlineSvga() {
        if (bean == null) {
            return null;
        }
        return bean.getOnline_svga();
    }

    public String getH5Url() {
        if (bean == null) {
            return "";
        }
        return bean.getH5_url();
    }

    public String getAnchorCenterUrl() {
        if (bean == null) {
            return "";
        }
        return bean.getAnchor_center_url();
    }
    public boolean isLastMonthSuperUser() {
        if (bean == null) {
            return false;
        }
        if (!TextUtils.isEmpty(bean.getIs_last_month_super_user()) && "Y".equalsIgnoreCase(bean.getIs_last_month_super_user())) {
            return true;
        }
        return false;
    }

    public String getProfileSvga() {
        if (bean == null || bean.getProfile_svga() == null) {
            return null;
        }
        return bean.getProfile_svga();
    }

    public String get9patch() {
        if (bean == null || bean.getBubble_info() == null) {
            return null;
        }
        return bean.getBubble_info().getUser_bubble_9patch();
    }

    public HnUserBubbleGifListBean bindBubbleGifData() {
        try {
            if (bean == null || bean.getBubble_info() == null || bean.getBubble_info().getUser_bubble_gif_list() == null) {
                return null;
            }
            HnUserBubbleGifListBean listBean = new HnUserBubbleGifListBean();
            listBean.setLeft_bottom(bean.getBubble_info().getUser_bubble_gif_list().getLeft_bottom());
            listBean.setLeft_top(bean.getBubble_info().getUser_bubble_gif_list().getLeft_top());
            listBean.setRight_bottom(bean.getBubble_info().getUser_bubble_gif_list().getRight_bottom());
            listBean.setRight_top(bean.getBubble_info().getUser_bubble_gif_list().getRight_top());
            listBean.setLeft_bottom_2(bean.getBubble_info().getUser_bubble_gif_list().getLeft_bottom_2());
            listBean.setRight_bottom_2(bean.getBubble_info().getUser_bubble_gif_list().getRight_bottom_2());
            return listBean;
        } catch (Exception e) {
            return null;
        }
    }

    public void getSuperRichConfig() {
        OkGo.<HnSuperRichConfigModel>post(NetConstant.setHttpUrl(HnUrl.SUPER_RICH_CONFIG))
                .isMultipart(true)
                .execute(new JsonCallback<HnSuperRichConfigModel>() {
                    @Override
                    public void onRequestSuccess(HnSuperRichConfigModel model, String response) {
                        if (model != null) {
                            bean = model.getD();
                        }
                    }

                    @Override
                    public void onRequestFailure(int errCode, String msg) {

                    }
                });
    }

    public String getOptionQuestionUrl() {
        if (bean == null || bean.getOpinion_collection_url() == null) {
            return null;
        }
        return bean.getOpinion_collection_url();
    }
}
