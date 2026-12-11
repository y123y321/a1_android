package com.yuramax.module_debug.dialog;

import android.app.Activity;
import android.app.Application;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Environment;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.DisplayMetrics;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.hjq.permissions.OnPermission;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.hjq.xtoast.OnClickListener;
import com.hjq.xtoast.XToast;
import com.hjq.xtoast.draggable.BaseDraggable;
import com.hjq.xtoast.draggable.SpringDraggable;
import com.yuramax.module_debug.DebugWindowManager;
import com.yuramax.module_debug.R;
import com.yuramax.module_debug.TrackWindowManager;
import com.yuramax.module_debug.adapter.ChooseAdapter;
import com.yuramax.module_debug.adapter.LogcatAdapter;
import com.yuramax.module_debug.bean.LogcatConfig;
import com.yuramax.module_debug.bean.LogcatInfo;
import com.yuramax.module_debug.manager.LogcatManager;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * author : weijun
 * e-mail : 1301892339@qq.com
 * time   : 2020/10/25
 * desc   :
 * version: 1.0
 */
public class DebugWindow extends XToast implements TextWatcher, View.OnLongClickListener, View.OnClickListener,
        CompoundButton.OnCheckedChangeListener, LogcatManager.Listener,
        AdapterView.OnItemLongClickListener, AdapterView.OnItemClickListener  {

    private final static String[] ARRAY_LOG_LEVEL = {"Verbose", "Debug", "Info", "Warn", "Error"};

    private final static File LOG_DIRECTORY = new File(Environment.getExternalStorageDirectory(), "Logcat");
    private final static String LOGCAT_TAG_FILTER_FILE = "logcat_tag_filter.txt";

    private List<LogcatInfo> mLogData = new ArrayList<>();

    private CheckBox mSwitchView;
    private View mSaveView;
    private TextView mLevelView;
    private EditText mSearchView;
    private View mEmptyView;
    private View mCleanView;
    private View mCloseView;
    private ListView mListView;
    private View mDownView;

    private LogcatAdapter mAdapter;

    private String mLogLevel = "V";

    /** Tag 过滤规则 */
    private List<String> mTagFilter = new ArrayList<>();

    private Activity activity;

    public DebugWindow(Activity activity) {
        super(activity.getApplication());
        this.activity = activity;
        setView(R.layout.toast_debug_window);
        setGravity(Gravity.CENTER);
//        addWindowFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
        initView();
        initData();
    }

    private void initData() {
        // 开始捕获
        LogcatManager.start(this);

        mListView.postDelayed(new Runnable() {
            @Override
            public void run() {
                mListView.setSelection(mAdapter.getCount() - 1);
            }
        }, 1000);

        if (!LOG_DIRECTORY.isDirectory()) {
            LOG_DIRECTORY.delete();
        }
        if (!LOG_DIRECTORY.exists()) {
            LOG_DIRECTORY.mkdirs();
        }
        initFilter();
    }

    /**
     * 初始化 Tag 过滤器
     */
    private void initFilter() {
        File file = new File(LOG_DIRECTORY, LOGCAT_TAG_FILTER_FILE);
        if (file.exists() && file.isFile() && XXPermissions.isHasPermission(getContext(), getStoragePermission())) {
            BufferedReader reader = null;
            try {
                reader = new BufferedReader(new InputStreamReader(new FileInputStream(file),
                        Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT ? StandardCharsets.UTF_8 : Charset.forName("UTF-8")));
                String tag;
                while ((tag = reader.readLine()) != null) {
                    mTagFilter.add(tag);
                }
            } catch (IOException e) {
                Toast.makeText(activity.getApplicationContext(),"读取屏蔽配置失败",Toast.LENGTH_SHORT).show();
            } finally {
                if (reader != null) {
                    try {
                        reader.close();
                    } catch (IOException ignored) {}
                }
            }
        }
    }

    private void initView() {
        mSwitchView = (CheckBox) findViewById(R.id.iv_log_switch);
        mSaveView = findViewById(R.id.iv_log_save);
        mLevelView = (TextView) findViewById(R.id.tv_log_level);
        mSearchView = (EditText) findViewById(R.id.et_log_search);
        mEmptyView = findViewById(R.id.iv_log_empty);
        mCleanView = findViewById(R.id.iv_log_clean);
        mCloseView = findViewById(R.id.iv_log_close);
        mListView = (ListView) findViewById(R.id.rv_log_list);
        mDownView = findViewById(R.id.ib_log_down);

        mAdapter = new LogcatAdapter();
        mListView.setAdapter(mAdapter);
        mListView.setOnItemClickListener(this);
        mListView.setOnItemLongClickListener(this);
        mSwitchView.setOnCheckedChangeListener(this);
        mSearchView.addTextChangedListener(this);

        mSearchView.setText(LogcatConfig.getLogcatText());
        setLogLevel("E");//LogcatConfig.getLogcatLevel()

        mSaveView.setOnClickListener(this);
        mLevelView.setOnClickListener(this);
        mEmptyView.setOnClickListener(this);
        mCleanView.setOnClickListener(this);
        mCloseView.setOnClickListener(this);
        mDownView.setOnClickListener(this);

        mSaveView.setOnLongClickListener(this);
        mSwitchView.setOnLongClickListener(this);
        mLevelView.setOnLongClickListener(this);
        mCleanView.setOnLongClickListener(this);
        mCloseView.setOnLongClickListener(this);
    }

    /**
     * 获取存储权限
     */
    private String[] getStoragePermission() {
        return Permission.Group.STORAGE;
    }

    @Override
    public void onReceiveLog(LogcatInfo info) {
        // 这个 Tag 必须不在过滤列表中，并且这个日志是当前应用打印的
        if (Integer.parseInt(info.getPid()) == android.os.Process.myPid()) {
            if (!mTagFilter.contains(info.getTag())) {
                mListView.post(new LogRunnable(info));
            }
        }
    }

    @Override
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        mAdapter.onItemClick(position);
    }

    @Override
    public boolean onItemLongClick(AdapterView<?> parent, View view, final int position, long id) {
        return true;
    }

    @Override
    public boolean onLongClick(View v) {
        if (v == mSwitchView) {
            Toast.makeText(activity.getApplicationContext(),"日志捕获开关",Toast.LENGTH_SHORT).show();
        } else if (v == mSaveView) {
            Toast.makeText(activity.getApplicationContext(),"关闭窗口",Toast.LENGTH_SHORT).show();
        }else if (v == mLevelView) {
            Toast.makeText(activity.getApplicationContext(),"日志等级过滤",Toast.LENGTH_SHORT).show();
        } else if (v == mCleanView) {
            Toast.makeText(activity.getApplicationContext(),"清空日志",Toast.LENGTH_SHORT).show();
        } else if (v == mCloseView) {
            Toast.makeText(activity.getApplicationContext(),"关闭显示",Toast.LENGTH_SHORT).show();
        }
        return true;
    }

    @Override
    public void onClick(View v) {
        if (v == mSaveView) {
            TrackWindowManager.cancel();
//            XXPermissions.with(activity)
//                    .permission(getStoragePermission())
//                    .request(new OnPermission() {
//                        @Override
//                        public void hasPermission(List<String> granted, boolean all) {
//                            if (all) {
//                                saveLogToFile();
//                            }
//                        }
//
//                        @Override
//                        public void noPermission(List<String> denied, boolean never) {
//                            if (never) {
//                                XXPermissions.gotoPermissionSettings(activity, false);
//                                Toast.makeText(activity.getApplicationContext(),"请授予存储权限之后再操作",Toast.LENGTH_SHORT).show();
//                            }
//                        }
//                    });
        } else if (v == mLevelView) {

        } else if (v == mEmptyView) {
            mSearchView.setText("");
        }else if (v == mCleanView) {
            LogcatManager.clear();
            mAdapter.clearData();
        } else if (v == mCloseView) {
            cancel();
            LogcatManager.destroy();
        } else if (v == mDownView) {
            // 滚动到列表最底部
            mListView.smoothScrollToPosition(mAdapter.getCount() - 1);
        }
    }

    @Override
    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
        if (isChecked) {
            Toast.makeText(activity.getApplicationContext(),"日志捕捉已暂停",Toast.LENGTH_SHORT).show();
            LogcatManager.pause();
        } else {
            LogcatManager.resume();
        }
    }

    @Override
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

    @Override
    public void onTextChanged(CharSequence s, int start, int before, int count) {}

    @Override
    public void afterTextChanged(Editable s) {
        String keyword = s.toString().trim();
        LogcatConfig.setLogcatText(keyword);
        mAdapter.setKeyword(keyword);
        mAdapter.clearData();
        for (LogcatInfo info : mLogData) {
            if ("V".equals(mLogLevel) || info.getLevel().equals(mLogLevel)) {
                if (!"".equals(keyword)) {
                    if (info.getLog().contains(keyword) || info.getTag().contains(keyword)) {
                        mAdapter.addItem(info);
                    }
                } else {
                    mAdapter.addItem(info);
                }
            }
        }
        mListView.setSelection(mAdapter.getCount() - 1);
        mEmptyView.setVisibility("".equals(keyword) ? View.GONE : View.VISIBLE);
    }

    private void setLogLevel(String level) {
        if (!level.equals(mLogLevel)) {
            mLogLevel = level;
            LogcatConfig.setLogcatLevel(level);
            afterTextChanged(mSearchView.getText());
            switch (level) {
                case "V":
                    mLevelView.setText(ARRAY_LOG_LEVEL[0]);
                    break;
                case "D":
                    mLevelView.setText(ARRAY_LOG_LEVEL[1]);
                    break;
                case "I":
                    mLevelView.setText(ARRAY_LOG_LEVEL[2]);
                    break;
                case "W":
                    mLevelView.setText(ARRAY_LOG_LEVEL[3]);
                    break;
                case "E":
                    mLevelView.setText(ARRAY_LOG_LEVEL[4]);
                    break;
                default:
                    break;
            }
        }
    }

    /**
     * 添加过滤的 TAG
     */
    private void addFilter(String tag) {
        mTagFilter.add(tag);
        BufferedWriter writer = null;
        try {
            File file = new File(LOG_DIRECTORY, LOGCAT_TAG_FILTER_FILE);
            if (!file.isFile()) {
                file.delete();
            }
            if (!file.exists()) {
                file.createNewFile();
            }
            writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file, false),
                    Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT ? StandardCharsets.UTF_8 : Charset.forName("UTF-8")));
            for (String temp : mTagFilter) {
                writer.write(temp + "\r\n");
            }
            writer.flush();

            // 从列表中删除关于这个 Tag 的日志
            ArrayList<LogcatInfo> removeData = new ArrayList<>();
            List<LogcatInfo> allData = mAdapter.getData();
            for (LogcatInfo info : allData) {
                if (info.getTag().equals(tag)) {
                    removeData.add(info);
                }
            }

            for (LogcatInfo info : removeData) {
                allData.remove(info);
                mAdapter.notifyDataSetChanged();
            }
            Toast.makeText(activity.getApplicationContext(),"添加屏蔽成功：" + file.getPath(),Toast.LENGTH_SHORT).show();
        } catch (IOException e) {
            Toast.makeText(activity.getApplicationContext(),"添加屏蔽失败",Toast.LENGTH_SHORT).show();
        } finally {
            if (writer != null) {
                try {
                    writer.close();
                } catch (IOException ignored) {}
            }
        }
    }

    /**
     * 保存日志到本地
     */
    private void saveLogToFile() {
//        BufferedWriter writer = null;
//        try {
////            }
//            File file = new File(AppConfig.INSTANCE.appSavePath(activity), new SimpleDateFormat("yyyyMMdd_kkmmss", Locale.getDefault()).format(new Date()) + ".txt");
//            if (!file.isFile()) {
//                file.delete();
//            }
//            if (!file.exists()) {
//                file.createNewFile();
//            }
//            writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file, false), Charset.forName("UTF-8")));
//            List<LogcatInfo> data = mAdapter.getData();
//            for (LogcatInfo info : data) {
//                writer.write(info.toString().replace("\n", "\r\n") + "\r\n\r\n");
//            }
//            writer.flush();

//            ToastUtils.show("保存成功：" + file.getPath());
//        } catch (IOException e) {
//            ToastUtils.show("保存失败");
//        } finally {
//            if (writer != null) {
//                try {
//                    writer.close();
//                } catch (IOException ignored) {}
//            }
//        }
    }

    public static int getScreenHeight(Context context) {
        DisplayMetrics localDisplayMetrics = new DisplayMetrics();
        ((Activity) context).getWindowManager().getDefaultDisplay().getMetrics(localDisplayMetrics);
        return localDisplayMetrics.heightPixels - getStatusBarHeight(context);
    }

    public static int getStatusBarHeight(Context context) {
        int statusBarHeight = 0;
        try {
            Class<?> c = Class.forName("com.android.internal.R$dimen");
            Object o = c.newInstance();
            Field field = c.getField("status_bar_height");
            int x = (Integer) field.get(o);
            statusBarHeight = context.getApplicationContext().getResources().getDimensionPixelSize(x);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return statusBarHeight == 0 ? dip2px(context, 25) : statusBarHeight;
    }

    public static int dip2px(Context context, float dpValue) {
        final float scale = context.getApplicationContext().getResources().getDisplayMetrics().density;
        return (int) (dpValue * scale + 0.5f);
    }

    @Override
    public XToast setHeight(int height) {
        return super.setHeight(getScreenHeight(activity) / 2);
    }

    private class LogRunnable implements Runnable {

        private LogcatInfo info;

        private LogRunnable(LogcatInfo info) {
            this.info = info;
        }

        @Override
        public void run() {
            if (mLogData.size() > 0) {
                LogcatInfo lastInfo = mLogData.get(mLogData.size() - 1);
                if (info.getLevel().equals(lastInfo.getLevel()) && info.getTag().equals(lastInfo.getTag())) {
                    lastInfo.addLog(info.getLog());
                    mAdapter.notifyDataSetChanged();
                    return;
                }
            }
            mLogData.add(info);
            String content = "HnTracking";
            if ("".equals(content) && "V".equals(mLogLevel)) {
                mAdapter.addItem(info);
            } else {
                if (info.getLevel().equals(mLogLevel)) {
                    if (info.getLog().contains(content) || info.getTag().contains(content)) {
                        mAdapter.addItem(info);
                        mListView.smoothScrollToPosition(mAdapter.getCount() - 1);
                    }
                }
            }
//            mListView.smoothScrollToPosition(mAdapter.getCount() - 1);
        }
    }
}