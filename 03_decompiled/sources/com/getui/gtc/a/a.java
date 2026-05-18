package com.getui.gtc.a;

import android.content.Intent;
import android.text.TextUtils;
import com.getui.gtc.base.util.ScheduleQueue;
import com.getui.gtc.dim.Caller;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private static final AtomicBoolean f4622a = new AtomicBoolean(false);

    public static String a(String str) {
        return TextUtils.isEmpty(str) ? "" : str.contains(HiAnalyticsConstant.REPORT_VAL_SEPARATOR) ? str.replace(HiAnalyticsConstant.REPORT_VAL_SEPARATOR, "$") : str;
    }

    public static void a() {
        if (f4622a.getAndSet(true)) {
            return;
        }
        ScheduleQueue.getInstance().addSchedule(new h(null), 0L, 300000L);
        ScheduleQueue.getInstance().addSchedule(new i(), 0L, 300000L);
        b[] bVarArr = {new d(), new e(), new f(), new g()};
        for (int i = 0; i < 4; i++) {
            ScheduleQueue.getInstance().addSchedule(bVarArr[i], 10000L);
        }
    }

    public static void a(int i) {
        if (i == 256) {
            c.a();
        }
    }

    public static void a(Intent intent) {
        ScheduleQueue.getInstance().addSchedule(new h(intent));
    }

    public static void a(Caller caller, String str, String str2) {
        ScheduleQueue.getInstance().addSchedule(new i(caller, str, str2));
    }
}
