package com.amap.api.col.p0003nsl;

import android.content.Context;
import com.huawei.hms.framework.common.ContainerUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class de {

    /* renamed from: a, reason: collision with root package name */
    static String f2533a;

    static {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 80; i++) {
            sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
        }
        f2533a = sb.toString();
    }

    public static void a() {
    }

    public static void b() {
    }

    public static void a(Context context) {
        if (context != null) {
            a("key:" + mf.f(context));
        }
    }

    private static void a(String str) {
        if (str.length() < 78) {
            for (int i = 0; i < 78 - str.length(); i++) {
            }
        } else {
            str.substring(0, 78);
            a(str.substring(78));
        }
    }
}
