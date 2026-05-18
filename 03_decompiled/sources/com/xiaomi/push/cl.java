package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class cl {

    /* renamed from: a, reason: collision with other field name */
    private static final List<String> f241a = Arrays.asList("001", "002", "003", "004", "005");

    /* renamed from: a, reason: collision with root package name */
    private static Boolean f12108a = null;

    public static void a(String str) {
        a("Push-ConnectionQualityStatsHelper", str);
    }

    public static void a(String str, String str2) {
    }

    public static boolean a(Context context) {
        Boolean bool;
        if (f12108a == null) {
            try {
                if (!j.m708a(context)) {
                    f12108a = Boolean.FALSE;
                }
                String m826a = com.xiaomi.push.service.q.m826a(context);
                if (TextUtils.isEmpty(m826a) || m826a.length() < 3) {
                    bool = Boolean.FALSE;
                } else {
                    bool = Boolean.valueOf(f241a.contains(m826a.substring(m826a.length() - 3)));
                }
                f12108a = bool;
                a("Sampling statistical connection quality: " + f12108a);
            } catch (Throwable th) {
                f12108a = Boolean.FALSE;
                com.xiaomi.channel.commonutils.logger.b.c("Push-ConnectionQualityStatsHelper", "Determine sampling switch error: ".concat(String.valueOf(th)));
            }
        }
        return f12108a.booleanValue();
    }
}
