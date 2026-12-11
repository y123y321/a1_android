package com.rance.chatui.util;

import android.content.Context;
import android.os.Environment;

import com.hn.library.utils.HnUiUtils;

import java.io.File;

/**
 */

public class PathUtil {

    public static String pathPrefix;
    private static File storageDir = null;
    private static PathUtil instance = null;
    private File imagePath = null;

    private PathUtil() {
    }

    public static PathUtil getInstance() {
        if(instance == null) {
            instance = new PathUtil();
        }

        return instance;
    }

    public void initDirs(String var1, String var2, Context var3) {
        String var4 = var3.getPackageName();
        pathPrefix = "/Android/data/" + var4 + "/";

        this.imagePath = generateImagePath(var1, var2, var3);
        if(!this.imagePath.exists()) {
            this.imagePath.mkdirs();
        }



    }
    public String getPath() {
        String path =/* Environment.getExternalStorageDirectory() */HnUiUtils.getContext().getExternalFilesDir(null) + "/TTLuban/image/";
        File file = new File(path);
        if (file.mkdirs()) {
            return path;
        }
        return path;
    }
    public File getImagePath() {
        return this.imagePath;
    }


    private static File getStorageDir(Context var0) {
        if(storageDir == null) {
            File var1 = Environment.getExternalStorageDirectory();
            if(var1.exists()) {
                return var1;
            }

            storageDir = var0.getFilesDir();
        }

        return storageDir;
    }

    private static File generateImagePath(String var0, String var1, Context var2) {
        String var3 = null;
        if(var0 == null) {
            var3 = pathPrefix + var1 + "/image/";
        } else {
            var3 = pathPrefix + var0 + "/" + var1 + "/image/";
        }

        return new File(getStorageDir(var2), var3);
    }





}
