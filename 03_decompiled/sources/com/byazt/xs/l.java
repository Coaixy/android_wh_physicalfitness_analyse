package com.byazt.xs;

import android.content.Context;

@com.byazt.od.st(st = {0, 1, 1923, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public static volatile Context st;

    public static Context getContext() {
        return st;
    }

    public static void st(Context context) {
        if (st == null && context != null) {
            st = context.getApplicationContext();
        }
    }
}
