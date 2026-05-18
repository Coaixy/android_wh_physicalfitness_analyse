package com.xiaomi.push;

import com.acse.ottn.p3;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class q {
    public static String a(String str, String str2) {
        try {
            return (String) s.a(null, "android.os.SystemProperties").getMethod(p3.f, String.class, String.class).invoke(null, str, str2);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m131a("SystemProperties.get: ".concat(String.valueOf(e)));
            return str2;
        }
    }
}
