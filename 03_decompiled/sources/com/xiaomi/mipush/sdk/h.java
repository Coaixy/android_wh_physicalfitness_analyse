package com.xiaomi.mipush.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.text.TextUtils;
import com.acse.ottn.p3;
import com.xiaomi.push.ax;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private static int f11821a = -1;

    public static q a(Context context) {
        return m186a(context) ? q.HUAWEI : c(context) ? q.OPPO : d(context) ? q.VIVO : q.OTHER;
    }

    public static boolean b(Context context) {
        Object a2 = ax.a(ax.a("com.google.android.gms.common.GoogleApiAvailability", "getInstance", new Object[0]), "isGooglePlayServicesAvailable", context);
        Object a3 = ax.a("com.google.android.gms.common.ConnectionResult", com.alipay.security.mobile.module.http.model.c.g);
        if (a3 == null || !(a3 instanceof Integer)) {
            com.xiaomi.channel.commonutils.logger.b.c("google service is not avaliable");
            f11821a = 0;
            return false;
        }
        int intValue = ((Integer) Integer.class.cast(a3)).intValue();
        if (a2 != null) {
            if (a2 instanceof Integer) {
                f11821a = ((Integer) Integer.class.cast(a2)).intValue() == intValue ? 1 : 0;
            } else {
                f11821a = 0;
                com.xiaomi.channel.commonutils.logger.b.c("google service is not avaliable");
            }
        }
        StringBuilder sb = new StringBuilder("is google service can be used");
        sb.append(f11821a > 0);
        com.xiaomi.channel.commonutils.logger.b.c(sb.toString());
        return f11821a > 0;
    }

    public static boolean c(Context context) {
        Object a2 = ax.a("com.xiaomi.assemble.control.COSPushManager", "isSupportPush", context);
        boolean booleanValue = (a2 == null || !(a2 instanceof Boolean)) ? false : ((Boolean) Boolean.class.cast(a2)).booleanValue();
        com.xiaomi.channel.commonutils.logger.b.c("color os push  is avaliable ? :".concat(String.valueOf(booleanValue)));
        return booleanValue;
    }

    public static boolean d(Context context) {
        Object a2 = ax.a("com.xiaomi.assemble.control.FTOSPushManager", "isSupportPush", context);
        boolean booleanValue = (a2 == null || !(a2 instanceof Boolean)) ? false : ((Boolean) Boolean.class.cast(a2)).booleanValue();
        com.xiaomi.channel.commonutils.logger.b.c("fun touch os push  is avaliable ? :".concat(String.valueOf(booleanValue)));
        return booleanValue;
    }

    private static boolean a() {
        try {
            String str = (String) ax.a("android.os.SystemProperties", p3.f, "ro.build.hw_emui_api_level", "");
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return Integer.parseInt(str) >= 9;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            return false;
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m186a(Context context) {
        try {
            if (context.getPackageManager().getServiceInfo(new ComponentName("com.huawei.hwid", "com.huawei.hms.core.service.HMSCoreService"), 128) != null) {
                if (a()) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }
}
