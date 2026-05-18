package com.byazt.uy;

import android.content.Context;
import com.byazt.iv.tp;
import com.byazt.iv.v;

@com.byazt.od.st(st = {0, 1, 1456, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class ix {
    public static float[] st(Context context, float f, int i) {
        float min;
        float max;
        float k = tp.k(context, tp.lg(context));
        float k2 = tp.k(context, tp.m(context));
        if (i == 2) {
            min = Math.max(k, k2);
            max = Math.min(k, k2);
        } else {
            min = Math.min(k, k2);
            max = Math.max(k, k2);
        }
        int k3 = tp.k(context, tp.v(context));
        if (tp.ix() || f != 100.0f) {
            if (i != 2) {
                max -= k3;
            } else {
                if ("SM-A207F".equals(v.ix())) {
                    k3 *= 2;
                }
                min -= k3;
            }
        }
        return new float[]{min, max};
    }

    public static int[] st(Context context, float f, float f2, int i) {
        int i2;
        float[] st = st(context, f, i);
        float f3 = st[0];
        float f4 = st[1];
        int min = (int) (Math.min(f3, f4) * f2);
        if (i != 2) {
            float f5 = min;
            i2 = (int) Math.max((f4 - (((f3 - f5) - f5) / f)) / 2.0f, 0.0f);
        } else {
            float f6 = min;
            min = (int) Math.max((f3 - (((f4 - f6) - f6) * f)) / 2.0f, 0.0f);
            i2 = min;
        }
        return new int[]{min, i2, min, i2};
    }
}
