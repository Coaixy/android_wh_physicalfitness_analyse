package com.hihonor.hianalytics.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.hihonor.hianalytics.hnha.j2;
import com.huawei.hms.framework.common.BundleUtil;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class p {
    public static long a(String str, String str2, long j) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            SharedPreferences c = c(str);
            return c != null ? c.getLong(str2, j) : j;
        }
        j2.b("SharedPreUtils", "getLong illegal spKey=" + str2 + ",spName=" + str);
        return j;
    }

    public static File b(Context context, String str) {
        String str2 = a(context, str) + ".xml";
        return new File(context.getFilesDir(), "../shared_prefs/" + str2);
    }

    public static long c(Context context, String str) {
        return b(context, str).length();
    }

    public static String a(Context context, String str) {
        String h = com.hihonor.hianalytics.hnha.g.h();
        if (TextUtils.isEmpty(h)) {
            h = context.getPackageName();
        }
        return "hianalytics_" + str + BundleUtil.UNDERLINE_TAG + h;
    }

    public static Map<String, String> b(SharedPreferences sharedPreferences) {
        Set<String> a2 = a(sharedPreferences);
        HashMap hashMap = new HashMap(a2.size());
        a(sharedPreferences, a2, hashMap);
        return hashMap;
    }

    public static SharedPreferences c(String str) {
        Context context = SystemUtils.getContext();
        if (context != null) {
            return context.getSharedPreferences(a(context, str), 0);
        }
        j2.b("SharedPreUtils", "getSPName : context is null");
        return null;
    }

    public static String a(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            SharedPreferences c = c(str);
            return c != null ? c.getString(str2, str3) : str3;
        }
        j2.b("SharedPreUtils", "getString illegal spKey=" + str2 + ",spName=" + str);
        return str3;
    }

    public static void b(String str) {
        if (TextUtils.isEmpty(str)) {
            j2.g("SharedPreUtils", "clearTypeDataByTag() eventTag is null or empty!");
            return;
        }
        if (!"_default_config_tag".equals(str)) {
            String str2 = str + "-oper";
            String str3 = str + "-maint";
            str = str + "-diffprivacy";
            a(str2, false);
            a(str3, false);
        }
        a(str, false);
    }

    public static Set<String> a(SharedPreferences sharedPreferences) {
        return sharedPreferences.getAll().keySet();
    }

    public static void b(String str, String str2, long j) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            j2.b("SharedPreUtils", "putLong illegal spKey=" + str2 + ",spName=" + str);
            return;
        }
        SharedPreferences c = c(str);
        if (c != null) {
            SharedPreferences.Editor edit = c.edit();
            edit.putLong(str2, j);
            edit.commit();
        }
    }

    private static void a(SharedPreferences sharedPreferences, Set<String> set, Map<String, String> map) {
        for (String str : set) {
            map.put(str, sharedPreferences.getString(str, ""));
        }
    }

    public static void b(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            j2.b("SharedPreUtils", "putString illegal spKey=" + str2 + ",spName=" + str);
            return;
        }
        SharedPreferences c = c(str);
        if (c != null) {
            SharedPreferences.Editor edit = c.edit();
            edit.putString(str2, str3);
            edit.commit();
        }
    }

    public static void a(String str) {
        SharedPreferences c = c(str);
        if (c != null) {
            j2.c("SharedPreUtils", "begin clear data,type=" + str);
            SharedPreferences.Editor edit = c.edit();
            edit.clear();
            edit.commit();
        }
    }

    public static void b(String str, String str2, boolean z) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            j2.b("SharedPreUtils", "putBoolean illegal spKey=" + str2 + ",spName=" + str);
            return;
        }
        SharedPreferences c = c(str);
        if (c != null) {
            SharedPreferences.Editor edit = c.edit();
            edit.putBoolean(str2, z);
            edit.commit();
        }
    }

    @SuppressLint({"ApplySharedPref"})
    public static synchronized void a(String str, boolean z) {
        synchronized (p.class) {
            try {
                j2.a("SharedPreUtils", "clearDataFile tag=" + str + ",isClearAll=" + z);
                SharedPreferences c = c("stat_v2_1");
                if (c != null) {
                    SharedPreferences.Editor edit = c.edit();
                    if (z) {
                        edit.clear();
                    } else {
                        edit.remove(str);
                    }
                    edit.commit();
                }
                SharedPreferences c2 = c("cached_v2_1");
                if (c2 != null) {
                    SharedPreferences.Editor edit2 = c2.edit();
                    if (z) {
                        edit2.clear();
                    } else {
                        edit2.remove(str);
                    }
                    edit2.commit();
                }
                SharedPreferences c3 = c("common_nc");
                if (c3 != null) {
                    SharedPreferences.Editor edit3 = c3.edit();
                    if (z) {
                        edit3.clear();
                    }
                    edit3.commit();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean a(String str, String str2, boolean z) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            SharedPreferences c = c(str);
            return c != null ? c.getBoolean(str2, z) : z;
        }
        j2.b("SharedPreUtils", "getBoolean illegal spKey=" + str2 + ",spName=" + str);
        return z;
    }
}
