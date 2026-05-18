package com.xiaomi.push;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import com.vivo.push.PushClientConstants;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class r {

    /* renamed from: a, reason: collision with root package name */
    private static int f12296a;

    /* renamed from: a, reason: collision with other field name */
    private static long f891a;

    public static int a(Context context) {
        Bundle bundle;
        if (context != null) {
            long currentTimeMillis = System.currentTimeMillis();
            if (Math.abs(currentTimeMillis - f891a) > 86400000) {
                try {
                    ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(PushClientConstants.COM_ANDROID_SYSTEMUI, 128);
                    if (applicationInfo != null && (bundle = applicationInfo.metaData) != null) {
                        f12296a = bundle.getInt("SupportForPushVersionCode");
                        f891a = currentTimeMillis;
                    }
                } catch (Throwable th) {
                    com.xiaomi.channel.commonutils.logger.b.d("exception occurred in getting systemui support version, exception: ".concat(String.valueOf(th)));
                }
            }
        }
        return f12296a;
    }

    public static boolean b(Context context) {
        return a(context) >= 3;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m719a(Context context) {
        return a(context) >= 2;
    }
}
