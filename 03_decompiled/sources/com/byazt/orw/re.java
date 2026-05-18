package com.byazt.orw;

import android.content.Context;
import android.util.DisplayMetrics;

@com.byazt.od.st(st = {0, 1, 1150, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re {
    public static int eb = -1;
    public static int ix = -1;
    public static int k = -1;
    public static float l = -1.0f;
    public static float st = -1.0f;

    static {
        st(com.byazt.cm.ix.getContext());
    }

    public static int eb(Context context) {
        st(context);
        return ix;
    }

    public static int ix(Context context) {
        st(context);
        return k;
    }

    public static float k(Context context) {
        st(context);
        return st;
    }

    public static int l(Context context) {
        st(context);
        return eb;
    }

    public static void st(Context context) {
        Context context2 = context == null ? com.byazt.cm.ix.getContext() : context;
        if (context2 == null) {
            return;
        }
        DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
        st = displayMetrics.density;
        ix = displayMetrics.densityDpi;
        l = displayMetrics.scaledDensity;
        k = displayMetrics.widthPixels;
        eb = displayMetrics.heightPixels;
        if (context == null || context.getResources() == null || context.getResources().getConfiguration() == null) {
            return;
        }
        if (context.getResources().getConfiguration().orientation == 1) {
            int i = k;
            int i2 = eb;
            if (i > i2) {
                k = i2;
                eb = i;
                return;
            }
            return;
        }
        int i3 = k;
        int i4 = eb;
        if (i3 < i4) {
            k = i4;
            eb = i3;
        }
    }

    public static int ix(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static int st(Context context, float f) {
        st(context);
        float k2 = k(context);
        if (k2 <= 0.0f) {
            k2 = 1.0f;
        }
        return (int) ((f / k2) + 0.5f);
    }
}
