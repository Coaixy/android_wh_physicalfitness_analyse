package com.cmic.data.sdk.log;

import android.content.Context;
import android.content.SharedPreferences;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class s {
    private static s c;

    /* renamed from: a, reason: collision with root package name */
    private SharedPreferences f3999a;
    private final Object b = new Object();

    public s(Context context) {
        if (context != null) {
            this.f3999a = context.getSharedPreferences("mm_sdk_config_nm_cmcc_tracking_android_1.0.1", 0);
        }
    }

    public static synchronized s a(Context context) {
        s sVar;
        synchronized (s.class) {
            try {
                if (c == null) {
                    c = new s(context);
                }
                sVar = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return sVar;
    }

    public void b(String str, Object obj) {
        SharedPreferences.Editor edit = this.f3999a.edit();
        if (obj instanceof Long) {
            edit.putLong(str, ((Long) obj).longValue());
        } else if (obj instanceof String) {
            edit.putString(str, (String) obj);
        } else if (obj instanceof Boolean) {
            edit.putBoolean(str, ((Boolean) obj).booleanValue());
        } else if (obj instanceof Integer) {
            edit.putInt(str, ((Integer) obj).intValue());
        } else if (obj instanceof Float) {
            edit.putFloat(str, ((Float) obj).floatValue());
        }
        edit.apply();
    }

    public Object a(String str, Object obj) {
        if (obj instanceof Long) {
            return Long.valueOf(this.f3999a.getLong(str, ((Long) obj).longValue()));
        }
        if (obj instanceof String) {
            return this.f3999a.getString(str, (String) obj);
        }
        if (obj instanceof Boolean) {
            return Boolean.valueOf(this.f3999a.getBoolean(str, ((Boolean) obj).booleanValue()));
        }
        if (obj instanceof Integer) {
            return Integer.valueOf(this.f3999a.getInt(str, ((Integer) obj).intValue()));
        }
        if (obj instanceof Float) {
            return Float.valueOf(this.f3999a.getFloat(str, ((Float) obj).floatValue()));
        }
        return null;
    }
}
