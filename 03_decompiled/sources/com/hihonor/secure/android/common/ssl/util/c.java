package com.hihonor.secure.android.common.ssl.util;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class c {
    private static Context k;

    public static Context k() {
        return k;
    }

    public static void setContext(Context context) {
        if (context == null || k != null) {
            return;
        }
        k = context.getApplicationContext();
    }
}
