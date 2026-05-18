package com.baidu.passbqt.common;

import com.baidu.passbqt.NoProguard;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class Log implements NoProguard {

    /* renamed from: a, reason: collision with root package name */
    public static final String f3717a = "PASSPORT";
    public static boolean b = false;

    private Log() {
    }

    public static void a(boolean z) {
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
            android.util.Log.e(str, e(str, objArr));
        }
    }

    private static String e(String str, Object[] objArr) {
        if (objArr == null) {
            return "";
        }
        try {
            if (objArr.length == 0) {
                return "";
            }
            StringBuffer stringBuffer = new StringBuffer();
            int length = objArr.length;
            for (int i = 0; i < length; i++) {
                Object obj = objArr[i];
                if (obj != null) {
                    if (i != 0) {
                        stringBuffer.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                    }
                    try {
                        if (obj instanceof Throwable) {
                            stringBuffer.append(android.util.Log.getStackTraceString((Throwable) obj));
                        } else {
                            stringBuffer.append(obj.toString());
                        }
                    } catch (Exception unused) {
                    }
                }
            }
            str = stringBuffer.toString();
            return str;
        } catch (Throwable th) {
            android.util.Log.e(str, "converArrayToString t: " + th.toString());
            return "converArrayToString null";
        }
    }

    public static void a(String str, Object... objArr) {
        if (b) {
            e(str, objArr);
        }
    }

    public static void b(Object... objArr) {
        b(f3717a, objArr);
    }

    public static void c(Object... objArr) {
        c(f3717a, objArr);
    }

    public static void a(Object... objArr) {
        a(f3717a, objArr);
    }

    public static void a(Throwable th) {
        a(f3717a, th);
    }

    public static void a(String str, Throwable th) {
        d(str, th);
    }
}
