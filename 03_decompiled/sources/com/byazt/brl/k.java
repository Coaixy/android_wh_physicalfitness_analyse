package com.byazt.brl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;

@com.byazt.od.st(st = {0, 1, 1352, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class k {
    public static Resources ix;

    @SuppressLint({"StaticFieldLeak"})
    public static Context l;
    public static String st;

    public static int ix(Context context, String str) {
        return st(context, str, "drawable");
    }

    public static int l(Context context, String str) {
        return st(context, str, "id");
    }

    private static String st(Context context) {
        if (st == null) {
            st = context.getPackageName();
        }
        return st;
    }

    private static int st(Context context, String str, String str2) {
        if (ix == null) {
            ix = context.getResources();
        }
        return ix.getIdentifier(str, str2, st(context));
    }

    public static int st(Context context, String str) {
        return st(context, str, "raw");
    }
}
