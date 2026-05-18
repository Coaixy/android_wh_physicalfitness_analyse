package com.huawei.secure.android.common.ssl.util;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class ContextUtil {

    /* renamed from: a, reason: collision with root package name */
    private static Context f5886a;

    public static Context getInstance() {
        return f5886a;
    }

    public static void setContext(Context context) {
        if (context == null || f5886a != null) {
            return;
        }
        f5886a = context.getApplicationContext();
    }
}
