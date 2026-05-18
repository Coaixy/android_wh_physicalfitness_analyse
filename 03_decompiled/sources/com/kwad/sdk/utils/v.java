package com.kwad.sdk.utils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class v {
    public static int a(long j, long j2, boolean z, int i) {
        com.kwad.sdk.core.d.c.d("DownloadProgressTransformUtil", "soFarBytes:" + j + " totalBytes:" + j2 + " isShowOptimizedProgress: " + z + " optimizeMethod: " + i);
        double d = j2 > 0 ? (j * 100.0d) / j2 : 0.0d;
        if (!z) {
            return (int) d;
        }
        if (i == 1) {
            d = n(d);
        } else if (i == 2) {
            d = o(d);
        }
        return (int) d;
    }

    private static double n(double d) {
        if (d <= 6.0d) {
            return d * 5.0d;
        }
        if (d <= 15.0d) {
            return ((d - 6.0d) * 2.0d) + 30.0d;
        }
        if (d <= 30.0d) {
            return d + 33.0d;
        }
        if (d < 100.0d) {
            return Math.min((((d - 30.0d) * 0.37d) / 0.7d) + 63.0d, 99.0d);
        }
        return 100.0d;
    }

    private static double o(double d) {
        return Math.sqrt(d) * 10.0d;
    }
}
