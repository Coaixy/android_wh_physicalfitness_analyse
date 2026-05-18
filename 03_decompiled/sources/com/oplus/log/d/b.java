package com.oplus.log.d;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import com.acse.ottn.p3;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static volatile String f7146a = "";
    private static final Object b = new Object();
    private static int c = -1;
    private static String d = "";
    private static Context e;
    private static String f;

    public static Context a() {
        return e;
    }

    public static String b(Context context) {
        return context != null ? context.getPackageName() : "";
    }

    public static String c(Context context) {
        if (TextUtils.isEmpty(d) && context != null) {
            try {
                d = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            } catch (Exception e2) {
                if (com.oplus.log.b.c()) {
                    e2.printStackTrace();
                }
            }
        }
        return d;
    }

    public static int d(Context context) {
        if (-1 == c && context != null) {
            try {
                c = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
            } catch (Exception e2) {
                if (com.oplus.log.b.c()) {
                    e2.printStackTrace();
                }
            }
        }
        return c;
    }

    public static String e(Context context) {
        if (f7146a != null) {
            return f7146a;
        }
        synchronized (b) {
            try {
                if (f7146a != null) {
                    return f7146a;
                }
                List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
                String str = null;
                Iterator<ActivityManager.RunningAppProcessInfo> it = (runningAppProcesses == null || runningAppProcesses.isEmpty()) ? null : runningAppProcesses.iterator();
                if (it != null) {
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        ActivityManager.RunningAppProcessInfo next = it.next();
                        if (next != null && next.pid == Process.myPid()) {
                            str = next.processName;
                            break;
                        }
                    }
                }
                f7146a = str;
                return str;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static String a(String str, String str2) {
        return (String) j.a(j.a("android.os.SystemProperties"), p3.f, new Class[]{String.class, String.class}, new Object[]{str, str2});
    }

    public static boolean b() {
        return !"cn".equalsIgnoreCase(d());
    }

    public static boolean c() {
        return "in".equalsIgnoreCase(d());
    }

    private static String d() {
        if (f == null) {
            e();
        }
        return f;
    }

    private static void e() {
        String b2 = f.b();
        if (!TextUtils.isEmpty(b2) && b2.trim().equalsIgnoreCase(g.g)) {
            String a2 = a("persist.sys.oem.region", "CN");
            f = a2;
            if ("OverSeas".equalsIgnoreCase(a2)) {
                String country = e.getResources().getConfiguration().locale.getCountry();
                if ("CN".equalsIgnoreCase(country)) {
                    f = "OC";
                    return;
                } else {
                    f = country;
                    return;
                }
            }
            return;
        }
        StringBuilder sb = new StringBuilder("persist.sys.");
        String str = g.b;
        sb.append(str);
        sb.append(".region");
        String a3 = a(sb.toString(), "CN");
        f = a3;
        if ("oc".equalsIgnoreCase(a3)) {
            if (e.getPackageManager().hasSystemFeature(str + ".version.exp")) {
                return;
            }
            f = "CN";
        }
    }

    public static void a(Context context) {
        if (context != null) {
            e = context.getApplicationContext();
        }
    }
}
