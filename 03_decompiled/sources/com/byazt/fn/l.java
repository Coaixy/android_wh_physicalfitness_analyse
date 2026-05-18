package com.byazt.fn;

@com.byazt.od.st(st = {0, 1, 503, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l {
    private static float ix(float f) {
        return f <= 0.04045f ? f / 12.92f : (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    private static float st(float f) {
        return f <= 0.0031308f ? f * 12.92f : (float) ((Math.pow(f, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    public static int st(float f, int i, int i2) {
        if (i == i2) {
            return i;
        }
        float f2 = ((i >> 24) & 255) / 255.0f;
        float ix = ix(((i >> 16) & 255) / 255.0f);
        float ix2 = ix(((i >> 8) & 255) / 255.0f);
        float ix3 = ix((i & 255) / 255.0f);
        float ix4 = ix(((i2 >> 16) & 255) / 255.0f);
        float f3 = f2 + (((((i2 >> 24) & 255) / 255.0f) - f2) * f);
        float ix5 = ix2 + ((ix(((i2 >> 8) & 255) / 255.0f) - ix2) * f);
        float ix6 = ix3 + (f * (ix((i2 & 255) / 255.0f) - ix3));
        return (Math.round(st(ix + ((ix4 - ix) * f)) * 255.0f) << 16) | (Math.round(f3 * 255.0f) << 24) | (Math.round(st(ix5) * 255.0f) << 8) | Math.round(st(ix6) * 255.0f);
    }
}
