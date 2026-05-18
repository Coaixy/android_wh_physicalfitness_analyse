package com.umeng.analytics.pro;

import android.util.Log;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class bl {

    /* renamed from: a, reason: collision with root package name */
    private static final String f11228a = "OpenId";
    private static boolean b = false;

    public static void a(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("setDebug:");
        sb.append(z);
        b = z;
    }

    public static void b(String str, Object... objArr) {
        if (b) {
            e(str, objArr);
        }
    }

    public static void c(String str, Object... objArr) {
        if (b) {
            e(str, objArr);
        }
    }

    public static void d(String str, Object... objArr) {
        if (b) {
            Log.e(f11228a, e(str, objArr));
        }
    }

    private static String e(String str, Object... objArr) {
        if (str == null && objArr == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            str = "-";
        }
        sb.append(String.format("[%s] ", str));
        if (objArr != null) {
            int length = objArr.length;
            int i = 0;
            while (true) {
                int i2 = i + 1;
                if (i2 >= objArr.length) {
                    break;
                }
                sb.append(a(objArr[i], objArr[i2]));
                if (i2 < length - 1) {
                    sb.append(",");
                }
                i += 2;
            }
            if (i == objArr.length - 1) {
                sb.append(objArr[i]);
            }
        }
        return sb.toString();
    }

    public static void a(String str, Object... objArr) {
        if (b) {
            e(str, objArr);
        }
    }

    private static String a(Object obj, Object obj2) {
        if (obj == null) {
            obj = "";
        }
        if (obj2 == null) {
            obj2 = "";
        }
        return String.format("%s:%s", obj, obj2);
    }
}
