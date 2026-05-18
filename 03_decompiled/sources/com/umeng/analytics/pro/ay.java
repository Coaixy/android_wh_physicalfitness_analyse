package com.umeng.analytics.pro;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.umeng.commonsdk.debug.UMRTLog;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ay {

    /* renamed from: a, reason: collision with root package name */
    private static ax f11212a = null;
    private static boolean b = false;
    private static String c = null;
    private static ax d = null;
    private static boolean e = false;
    private static String f;

    public static synchronized String a(Context context) {
        synchronized (ay.class) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>>*** real call OpenDeviceId.getOaid()");
            if (context == null) {
                return null;
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                return null;
            }
            a();
            ax axVar = f11212a;
            if (axVar != null) {
                try {
                    String a2 = axVar.a(context);
                    c = a2;
                    return a2;
                } catch (Throwable unused) {
                }
            }
            return null;
        }
    }

    public static synchronized String b(Context context) {
        synchronized (ay.class) {
            String str = c;
            if (str != null && !TextUtils.isEmpty(str)) {
                return c;
            }
            return a(context);
        }
    }

    public static synchronized String c(Context context) {
        synchronized (ay.class) {
            if (context == null) {
                return null;
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                return null;
            }
            if (bk.c()) {
                b();
                ax axVar = d;
                if (axVar != null) {
                    try {
                        String a2 = axVar.a(context);
                        f = a2;
                        return a2;
                    } catch (Throwable unused) {
                    }
                }
            }
            return null;
        }
    }

    public static synchronized String d(Context context) {
        synchronized (ay.class) {
            String str = f;
            if (str != null && !TextUtils.isEmpty(str)) {
                return f;
            }
            return c(context);
        }
    }

    private static void b() {
        if (d != null || e) {
            return;
        }
        synchronized (ay.class) {
            try {
                if (d == null && !e) {
                    d = ba.b();
                    e = true;
                }
            } finally {
            }
        }
    }

    private static void a() {
        if (f11212a != null || b) {
            return;
        }
        synchronized (ay.class) {
            try {
                if (f11212a == null && !b) {
                    f11212a = ba.a();
                    b = true;
                }
            } finally {
            }
        }
    }
}
