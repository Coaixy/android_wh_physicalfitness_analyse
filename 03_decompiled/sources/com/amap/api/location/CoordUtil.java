package com.amap.api.location;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class CoordUtil {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f3178a = false;

    public static native int convertToGcj(double[] dArr, double[] dArr2);

    public static boolean isLoadedSo() {
        return f3178a;
    }

    public static void setLoadedSo(boolean z) {
        f3178a = z;
    }
}
