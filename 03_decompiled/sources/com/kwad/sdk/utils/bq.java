package com.kwad.sdk.utils;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.kwad.sdk.service.ServiceProvider;
import java.util.Map;
import java.util.Set;

@Deprecated
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class bq {
    static final String TAG = "bq";

    public static void a(String str, String str2, int i) {
        SharedPreferences ie = ie(str);
        if (ie == null) {
            return;
        }
        ie.edit().putInt(str2, i).apply();
    }

    public static void ay(String str, String str2) {
        SharedPreferences ie = ie(str);
        if (ie == null) {
            return;
        }
        ie.edit().remove(str2).apply();
    }

    public static int b(String str, String str2, int i) {
        SharedPreferences ie = ie(str);
        return ie == null ? i : ie.getInt(str2, i);
    }

    public static void h(String str, String str2, String str3) {
        a(str, str2, str3, false);
    }

    public static String i(String str, String str2, String str3) {
        String string;
        try {
            SharedPreferences ie = ie(str);
            if (ie != null && (string = ie.getString(str2, str3)) != null && !TextUtils.isEmpty(string)) {
                return (TextUtils.equals(string, str3) || !com.kwad.sdk.core.a.c.isEncodeKsSdk(string)) ? string : com.kwad.sdk.core.a.c.decodeKsSdk(string);
            }
            return str3;
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
            return "";
        }
    }

    @Nullable
    public static SharedPreferences ie(String str) {
        try {
            return ServiceProvider.TU().getSharedPreferences(str, 0);
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(th);
            return null;
        }
    }

    public static void j(String str, String str2, String str3) {
        if (com.kwad.sdk.core.a.c.isEncodeKsSdk(str)) {
            return;
        }
        h(str2, str3, com.kwad.sdk.core.a.c.encodeKsSdk(str));
    }

    public static void l(String str, String str2, boolean z) {
        SharedPreferences ie = ie(str);
        if (ie == null) {
            return;
        }
        ie.edit().putBoolean(str2, z).apply();
    }

    public static boolean m(String str, String str2, boolean z) {
        SharedPreferences ie = ie(str);
        return ie == null ? z : ie.getBoolean(str2, z);
    }

    public static void a(String str, String str2, long j) {
        SharedPreferences ie = ie(str);
        if (ie == null) {
            return;
        }
        ie.edit().putLong(str2, j).apply();
    }

    public static long b(String str, String str2, long j) {
        SharedPreferences ie = ie(str);
        return ie == null ? j : ie.getLong(str2, j);
    }

    public static void a(String str, String str2, String str3, boolean z) {
        try {
            SharedPreferences ie = ie(str);
            if (ie == null) {
                return;
            }
            if (z && !com.kwad.sdk.core.a.c.isEncodeKsSdk(str3)) {
                ie.edit().putString(str2, com.kwad.sdk.core.a.c.encodeKsSdk(str3)).apply();
            } else {
                ie.edit().putString(str2, str3).apply();
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static <T> void a(String str, Map<String, T> map) {
        SharedPreferences ie = ie(str);
        if (ie == null) {
            return;
        }
        SharedPreferences.Editor edit = ie.edit();
        for (Map.Entry<String, T> entry : map.entrySet()) {
            try {
                a(edit, entry.getKey(), entry.getValue());
            } catch (Throwable th) {
                com.kwad.sdk.core.d.c.e(TAG, Log.getStackTraceString(th));
            }
        }
        edit.apply();
    }

    private static void a(SharedPreferences.Editor editor, String str, Object obj) {
        if (str != null) {
            if (obj instanceof Integer) {
                editor.putInt(str, ((Integer) obj).intValue());
                return;
            }
            if (obj instanceof Long) {
                editor.putLong(str, ((Long) obj).longValue());
                return;
            }
            if (obj instanceof Boolean) {
                editor.putBoolean(str, ((Boolean) obj).booleanValue());
                return;
            }
            if (obj instanceof Float) {
                editor.putFloat(str, ((Float) obj).floatValue());
            } else if (obj instanceof Set) {
                editor.putStringSet(str, (Set) obj);
            } else if (obj instanceof String) {
                editor.putString(str, String.valueOf(obj));
            }
        }
    }
}
