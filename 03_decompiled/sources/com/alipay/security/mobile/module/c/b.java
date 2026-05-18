package com.alipay.security.mobile.module.c;

import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class b {
    public static String a(String str) {
        String str2;
        try {
            str2 = f.a(str);
        } catch (Throwable unused) {
            str2 = "";
        }
        if (!com.alipay.security.mobile.module.a.a.a(str2)) {
            return str2;
        }
        return c.a(".SystemConfig" + File.separator + str);
    }
}
