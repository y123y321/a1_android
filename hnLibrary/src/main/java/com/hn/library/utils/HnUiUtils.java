package com.hn.library.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build;
import androidx.core.view.ViewCompat;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.hn.library.HnBaseApplication;
import com.hn.library.R;
import com.hn.library.loadstate.HnLoadingLayout;
import com.hn.library.refresh.PtrClassicFrameLayout;

import java.lang.reflect.Method;

import static com.hn.library.utils.HnUtils.checkConnectionOk;

/**
 * 项目名称：
 * 类描述：UI工具类
 * 修改备注：
 * Version: 1.0.0
 */
public class HnUiUtils {

    /**
     * 设置全屏
     *
     * @param activity
     */
    public static void setFullScreen(Activity activity) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            Window window = activity.getWindow();
            //全屏显示
            window.getDecorView().setSystemUiVisibility(
                    View.SYSTEM_UI_FLAG_LAYOUT_STABLE | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN);
            window.setStatusBarColor(Color.TRANSPARENT);
        }
        Window window = activity.getWindow();
        //设置透明状态栏,这样才能让 ContentView 向上
        window.addFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);

        //需要设置这个 flag 才能调用 setStatusBarColor 来设置状态栏颜色
        window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);

        ViewGroup mContentView = (ViewGroup) activity.findViewById(Window.ID_ANDROID_CONTENT);
        View mChildView = mContentView.getChildAt(0);
        if (mChildView != null) {
            //注意不是设置 ContentView 的 FitsSystemWindows, 而是设置 ContentView 的第一个子 View . 使其不为系统 View 预留空间.
            ViewCompat.setFitsSystemWindows(mChildView, false);
        }
    }

    /**
     * 设置标题栏的padding,避免全屏显示后内容显示在状态栏中
     */
    public static void setTitlePadding(Activity activity, LinearLayout llTitle) {
        //当系统版本为5.0以上版本时采用全屏显示 ,通过在Fragment中动态设置标题栏的padding和height来调整显示
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            int statusHeight = HnUtils.getStatusBarHeight(activity);
            LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) llTitle.getLayoutParams();
            params.height = statusHeight + HnDimenUtil.dp2px(activity, 48.0f);
            llTitle.setLayoutParams(params);
            llTitle.setPadding(0, statusHeight, 0, 0);
        }
    }

    /**
     * 获得状态栏高度
     */
    public static int getStatusBarHeight(Context context) {
        int resourceId = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        return context.getResources().getDimensionPixelSize(resourceId);
    }

    /**
     * 设置banner的高度
     *
     * @param context
     * @param view
     */
    public static void setBannerHeight(Context context, View view) {
        if (context == null || view == null) return;
        WindowManager wm = (WindowManager) context.getSystemService(Context.WINDOW_SERVICE);
        int width = wm.getDefaultDisplay().getWidth();
        int height = 250 * width / 750;
        ViewGroup.LayoutParams params = (ViewGroup.LayoutParams) view.getLayoutParams();
        params.height = height;//设置当前控件布局的高度
        view.setLayoutParams(params);//将设置好的布局参数应用到控件中
    }


    /**
     * 根据传入的类(class)打开指定的activity
     *
     * @param pClass
     */
    public static void openActivity(Context context, Class<?> pClass) {
        Intent itent = new Intent();
        itent.setClass(context, pClass);
        context.startActivity(itent);
    }

    /**
     * 得到上下文
     */
    public static Context getContext() {
        return HnBaseApplication.getContext();
    }

    /**
     * 得到Resource对象
     */
    public static Resources getResources() {
        return getContext().getResources();
    }

    /**
     * 得到string.xml中的字符
     */
    public static String getString(int resId) {
        return getResources().getString(resId);
    }


    /**
     * 判断是否有虚拟键
     *
     * @return
     */
    public static boolean checkDeviceHasNavigationBar() {
        boolean hasNavigationBar = false;
        Resources rs = getResources();
        int id = rs.getIdentifier("config_showNavigationBar", "bool", "android");
        if (id > 0) {
            hasNavigationBar = rs.getBoolean(id);
        }
        try {
            Class systemPropertiesClass = Class.forName("android.os.SystemProperties");
            Method m = systemPropertiesClass.getMethod("get", String.class);
            String navBarOverride = (String) m.invoke(systemPropertiesClass, "qemu.hw.mainkeys");
            if ("1".equals(navBarOverride)) {
                hasNavigationBar = false;
            } else if ("0".equals(navBarOverride)) {
                hasNavigationBar = true;
            }
        } catch (Exception e) {
        }
        return hasNavigationBar;
    }

    /**
     * 去掉虚拟键
     *
     * @param window
     */
    public static void solveNavigationBar(Window window) {

        //保持布局状态
        int uiOptions = View.SYSTEM_UI_FLAG_LAYOUT_STABLE |
                //布局位于状态栏下方
                View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION |
                //全屏
                View.SYSTEM_UI_FLAG_FULLSCREEN |
                //隐藏导航栏
                View.SYSTEM_UI_FLAG_HIDE_NAVIGATION |
                View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN;
        if (Build.VERSION.SDK_INT >= 19) {
            uiOptions |= 0x00001000;
        } else {
            uiOptions |= View.SYSTEM_UI_FLAG_LOW_PROFILE;
        }
        window.getDecorView().setSystemUiVisibility(uiOptions);
    }




    public static void setRefreshMode(BaseQuickAdapter mAdapter, int mPage, int pageSize, int dataSize) {
        try {
            if (mAdapter == null) return;
            if (dataSize < (pageSize * mPage)) {
                mAdapter.getLoadMoreModule().loadMoreEnd(false);
            } else {
                mAdapter.getLoadMoreModule().loadMoreComplete();
            }
        } catch (Exception e) {
        }
    }
    public static void setRefreshMode(BaseQuickAdapter mAdapter) {
        try {
            if (mAdapter == null) return;
                mAdapter.getLoadMoreModule().loadMoreEnd(false);
        } catch (Exception e) {
        }
    }

    public static String getAppMetaData() {
        String resultData = null;
        try {
            PackageManager packageManager = getContext().getPackageManager();
            if (packageManager != null) {
                ApplicationInfo applicationInfo = packageManager.getApplicationInfo(getContext().getPackageName(), PackageManager.GET_META_DATA);
                if (applicationInfo != null) {
                    if (applicationInfo.metaData != null) {
                        resultData = applicationInfo.metaData.getString("MTA_CHANNEL");
                    }
                }
            }
            if (TextUtils.isEmpty(resultData)) resultData = HnBaseApplication.APP_CNANNEL;
            return resultData;
        } catch (Exception e) {
            return HnBaseApplication.APP_CNANNEL;
        }
    }
    public static boolean isOtherChannel(){
      return !getAppMetaData().startsWith("BPOUR");
    }



    /**
     * 关闭刷新 需要手动触发
     */
    public static void closeRefresh(PtrClassicFrameLayout mRefreshView) {
        if (mRefreshView != null) {
            mRefreshView.refreshComplete();
        }
    }
    /**
     * 没有列表数据时调用
     */
    public static synchronized void showEmptyView(HnLoadingLayout mLoadLayout, int size, BaseQuickAdapter mAdapter, View mEmptyLayout) {
        if (mLoadLayout == null) return;
        if (HnLoadingLayout.Success != mLoadLayout.getStatus()) {
            mLoadLayout.setStatus(HnLoadingLayout.Success);
        }
        if (size < 1) {
            showSetEmptyView(mAdapter, mEmptyLayout);
        }
        if (mLoadLayout != null && !checkConnectionOk(HnBaseApplication.getContext())) {
            mLoadLayout.setEmptyText("努力连不上网线，请检查后重试哦～");
            if (HnLoadingLayout.No_Network != mLoadLayout.getStatus()) {
                mLoadLayout.setStatus(HnLoadingLayout.No_Network);
            }
        }
    }

    private static synchronized void showSetEmptyView(BaseQuickAdapter mAdapter, View mEmptyLayout) {
        if (mAdapter != null && mEmptyLayout != null) {
            if ((ViewGroup) (mEmptyLayout.getParent()) != null)
                ((ViewGroup) (mEmptyLayout.getParent())).removeView(mEmptyLayout);
            mAdapter.setEmptyView(mEmptyLayout);
        }
    }

    public static synchronized void showSetEmptyView(BaseQuickAdapter mAdapter, View mEmptyLayout, int size) {
        if (size < 1)
            if (mAdapter != null && mEmptyLayout != null) {
                if ( (mEmptyLayout.getParent()) != null)
                    ((ViewGroup) (mEmptyLayout.getParent())).removeView(mEmptyLayout);
                mAdapter.setEmptyView(mEmptyLayout);
            }
    }

    /**
     * 设置无网络状态
     *
     * @param mLoading
     */
    public static synchronized void setNetwork(HnLoadingLayout mLoading) {
        if (mLoading != null && !checkConnectionOk(HnBaseApplication.getContext())) {
            mLoading.setEmptyText("请检查网络是否正常");
            if (HnLoadingLayout.No_Network != mLoading.getStatus()) {
                mLoading.setStatus(HnLoadingLayout.No_Network);
            }
        }
    }

    public static boolean isSurePhoneLogin(String phone){
//        if(phone==null)return false;
//        if(phone.startsWith("170")
//                ||phone.startsWith("171")
//                ||phone.startsWith("162")
//                ||phone.startsWith("167")
//                ||phone.startsWith("165")
//        ){
//            return false;
//
//        }
        return true;

    }

}
