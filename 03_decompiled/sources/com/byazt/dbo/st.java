package com.byazt.dbo;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.byazt.oeb.t;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;

@com.byazt.od.st(st = {0, 1, 986, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public final SharedPreferences.Editor k;
    public final SharedPreferences l;
    public final ReentrantReadWriteLock st = new ReentrantReadWriteLock();
    public final Map<String, String> ix = new HashMap();

    public st(Context context) {
        SharedPreferences ix = t.ix(context);
        this.l = ix;
        this.k = ix.edit();
    }

    public void ix(String str, String str2) {
        try {
            this.k.putString(str, str2);
            this.k.commit();
        } catch (Exception e) {
            com.byazt.ae.st.ix("__kiteupdateDiskCache# error " + e.getMessage());
        }
    }

    public void st(String str, String str2) {
        this.st.writeLock().lock();
        try {
            this.ix.put(str, str2);
            com.byazt.ae.st.st("__kite", "updateMemoryCacheBySync# update mem success, key: ".concat(String.valueOf(str)));
        } finally {
            this.st.writeLock().unlock();
        }
    }

    public String st(String str) {
        String str2 = this.ix.get(str);
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        this.st.readLock().lock();
        try {
            String str3 = this.ix.get(str);
            if (TextUtils.isEmpty(str3)) {
                str3 = this.l.getString(str, "");
                if (!TextUtils.isEmpty(str3)) {
                    this.ix.put(str, str3);
                    if (com.byazt.ae.st.ix()) {
                        com.byazt.ae.st.st("__kitegetCacheOrFromDisk# check cache: " + str + " is empty, read from sp and update cache.");
                    }
                }
            }
            return str3 != null ? str3 : "";
        } finally {
            this.st.readLock().unlock();
        }
    }
}
