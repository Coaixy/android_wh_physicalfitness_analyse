package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.xiaomi.push.gg;
import com.xiaomi.push.gq;
import com.xiaomi.push.hc;
import com.xiaomi.push.hf;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    private static volatile j f11823a;

    /* renamed from: a, reason: collision with other field name */
    private final Context f96a;

    private j(Context context) {
        this.f96a = context.getApplicationContext();
    }

    private static j a(Context context) {
        if (f11823a == null) {
            synchronized (j.class) {
                try {
                    if (f11823a == null) {
                        f11823a = new j(context);
                    }
                } finally {
                }
            }
        }
        return f11823a;
    }

    public static void b(Context context, hc hcVar, Intent intent, boolean z) {
        a(context).a(hcVar, intent, 2, z);
    }

    public static void c(Context context, hc hcVar, Intent intent, boolean z) {
        a(context).a(hcVar, intent, 3, z);
    }

    public static void d(Context context, hc hcVar, Intent intent, boolean z) {
        a(context).a(hcVar, intent, 4, z);
    }

    public static void e(Context context, hc hcVar, Intent intent, boolean z) {
        a(context).a(hcVar, intent, 8, z);
    }

    public static void f(Context context, hc hcVar, Intent intent, boolean z) {
        j a2;
        int i;
        b m158a = b.m158a(context);
        if (TextUtils.isEmpty(m158a.m166c()) || TextUtils.isEmpty(m158a.d())) {
            a2 = a(context);
            i = 6;
        } else {
            boolean m170f = m158a.m170f();
            a2 = a(context);
            i = m170f ? 7 : 5;
        }
        a2.a(hcVar, intent, i, z);
    }

    public static void a(Context context, hc hcVar, Intent intent, long j) {
        a(context).a(hcVar, intent, 0, true, j);
    }

    public static void a(Context context, hc hcVar, Intent intent, boolean z) {
        a(context).a(hcVar, intent, 1, z);
    }

    private void a(hc hcVar, Intent intent, int i, boolean z) {
        a(hcVar, intent, i, z, System.currentTimeMillis());
    }

    private void a(hc hcVar, Intent intent, int i, boolean z, long j) {
        if (com.xiaomi.push.j.m708a(this.f96a) || !com.xiaomi.push.j.m707a() || hcVar == null || hcVar.f689a != gg.SendMessage || hcVar.m611a() == null || !z) {
            return;
        }
        com.xiaomi.channel.commonutils.logger.b.m131a("click to start activity result:" + String.valueOf(i));
        hf hfVar = new hf(hcVar.m611a().m577a(), false);
        hfVar.c(gq.SDK_START_ACTIVITY.f569a);
        hfVar.b(hcVar.m612a());
        hfVar.d(hcVar.f696b);
        HashMap hashMap = new HashMap();
        hfVar.f708a = hashMap;
        hashMap.put("result", String.valueOf(i));
        hfVar.f708a.put(CrashHianalyticsData.TIME, String.valueOf(j));
        hfVar.f708a.put("sdk_vc", "60001");
        if (intent != null) {
            long longExtra = intent.getLongExtra("nca_create_time", 0L);
            if (longExtra > 0) {
                hfVar.f708a.put("nca_create_time", String.valueOf(longExtra));
            }
            long longExtra2 = intent.getLongExtra("nca_resume_time", 0L);
            if (longExtra2 > 0) {
                hfVar.f708a.put("nca_resume_time", String.valueOf(longExtra2));
            }
            long longExtra3 = intent.getLongExtra("pmh_handle_time", 0L);
            if (longExtra3 > 0) {
                hfVar.f708a.put("pmh_handle_time", String.valueOf(longExtra3));
            }
        }
        u.a(this.f96a).a(hfVar, gg.Notification, false, false, null, true, hcVar.f696b, hcVar.f692a, true, false);
    }
}
