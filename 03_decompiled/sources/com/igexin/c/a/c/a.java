package com.igexin.c.a.c;

import com.getui.gtc.base.GtcProvider;
import com.getui.gtc.base.log.Logger;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.igexin.c.a.d.g;
import com.igexin.push.config.e;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class a {
    private static volatile a b;
    private static final List<String> c = new ArrayList();

    /* renamed from: a, reason: collision with root package name */
    public volatile Logger f5971a;

    private a() {
        try {
            this.f5971a = new Logger(GtcProvider.context());
            this.f5971a.setGlobalTag("gtsdk");
            this.f5971a.setLogcatEnable(false);
            this.f5971a.setLogFileNameSuffix("GTSDK");
            this.f5971a.setStackOffset(1);
            this.f5971a.setFileEnableProperty("sdk.debug");
            List<String> list = c;
            list.add(g.h);
            list.add("ScheduleQueue");
        } catch (Throwable unused) {
        }
    }

    public static a a() {
        if (b == null) {
            synchronized (a.class) {
                try {
                    if (b == null) {
                        b = new a();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    private static Logger b() {
        return a().f5971a;
    }

    private static void c(String str, String str2) {
        try {
            if (a().f5971a == null || str == null || c.contains(str)) {
                return;
            }
            a().f5971a.logcat(2, null, str2, null);
        } catch (Throwable unused) {
        }
    }

    private static void d(String str, String str2) {
        try {
            if (a().f5971a == null || str == null || c.contains(str)) {
                return;
            }
            a().f5971a.logcat(3, null, str2, null);
        } catch (Throwable unused) {
        }
    }

    private static void e(String str, String str2) {
        try {
            if (a().f5971a == null || str == null || c.contains(str)) {
                return;
            }
            a().f5971a.logcat(4, null, str2, null);
        } catch (Throwable unused) {
        }
    }

    public static void a(String str, String str2) {
        try {
            if (a().f5971a == null || str == null || c.contains(str)) {
                return;
            }
            a().f5971a.e(str + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + str2);
        } catch (Throwable unused) {
        }
    }

    public static void b(String str, String str2) {
        try {
            if (a().f5971a == null || str == null || c.contains(str)) {
                return;
            }
            a().f5971a.d(str + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + str2);
        } catch (Throwable unused) {
        }
    }

    public static void a(String str, Object... objArr) {
        try {
            if (a().f5971a != null) {
                if (objArr.length > 0) {
                    str = String.format(str, objArr);
                }
                a().f5971a.filelog(1, null, str, null);
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(Throwable th) {
        try {
            if (a().f5971a != null) {
                a().f5971a.e(th);
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(boolean z) {
        try {
            e.a(Boolean.valueOf(z));
            if (a().f5971a != null) {
                a().f5971a.setLogcatEnable(false);
                a().f5971a.setFileEnableProperty("sdk.debug");
            }
        } catch (Throwable unused) {
        }
    }
}
