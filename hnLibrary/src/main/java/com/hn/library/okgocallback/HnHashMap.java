package com.hn.library.okgocallback;

import java.util.HashMap;

import okhttp3.MediaType;
import okhttp3.RequestBody;

/**
 */

public class HnHashMap extends HashMap<String, String> {

    @Override
    public String put(String key, String value) {
        if(value==null)value="";
        return super.put(key, value);
    }


}
