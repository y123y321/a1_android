package com.yuyin.live.ui.web;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;

import com.hn.library.config.NetConstant;
import com.hn.library.utils.HnPrefUtils;

import java.util.Map;

/**
 * Provides the main process's current user credentials to the isolated H5 process.
 */
public class HnUserAuthProvider extends ContentProvider {

    private static final String TAG = "HnUserAuthProvider";
    private static final String AUTHORITY_SUFFIX = ".user_auth";
    private static final String METHOD_GET_USER_AUTH = "get_user_auth";
    private static final String RESULT_USER_ID = "user_id";
    private static final String RESULT_USER_TOKEN = "user_token";

    @Override
    public boolean onCreate() {
        return true;
    }

    @Override
    public Bundle call(String method, String arg, Bundle extras) {
        if (METHOD_GET_USER_AUTH.equals(method)) {
            return readUserAuth(getContext());
        }
        return super.call(method, arg, extras);
    }

    static String getUserId(Context context) {
        return getUserAuth(context).getString(RESULT_USER_ID, "0");
    }

    static String getUserToken(Context context) {
        return getUserAuth(context).getString(RESULT_USER_TOKEN, "");
    }

    private static Bundle getUserAuth(Context context) {
        try {
            Bundle userAuth = context.getContentResolver().call(
                    Uri.parse("content://" + context.getPackageName() + AUTHORITY_SUFFIX),
                    METHOD_GET_USER_AUTH,
                    null,
                    null
            );
            if (userAuth != null) {
                return userAuth;
            }
        } catch (RuntimeException exception) {
            Log.e(TAG, "Unable to read user auth from the main process", exception);
        }
        return readUserAuth(context);
    }

    private static Bundle readUserAuth(Context context) {
        Bundle userAuth = new Bundle();
        if (context == null) {
            userAuth.putString(RESULT_USER_ID, "0");
            userAuth.putString(RESULT_USER_TOKEN, "");
            return userAuth;
        }

        SharedPreferences preferences = context.getSharedPreferences(
                HnPrefUtils.PREF_NAME,
                Context.MODE_PRIVATE
        );
        Map<String, ?> values = preferences.getAll();
        userAuth.putString(RESULT_USER_ID, getString(values, NetConstant.User.UID, "0"));
        userAuth.putString(RESULT_USER_TOKEN, getString(values, NetConstant.User.TOKEN, ""));
        return userAuth;
    }

    private static String getString(Map<String, ?> values, String key, String defaultValue) {
        Object value = values.get(key);
        return value instanceof String ? (String) value : defaultValue;
    }

    @Override
    public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs,
                        String sortOrder) {
        return null;
    }

    @Override
    public String getType(Uri uri) {
        return null;
    }

    @Override
    public Uri insert(Uri uri, ContentValues values) {
        return null;
    }

    @Override
    public int delete(Uri uri, String selection, String[] selectionArgs) {
        return 0;
    }

    @Override
    public int update(Uri uri, ContentValues values, String selection, String[] selectionArgs) {
        return 0;
    }
}
