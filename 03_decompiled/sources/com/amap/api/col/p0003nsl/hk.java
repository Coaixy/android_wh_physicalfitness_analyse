package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.hardware.SensorManager;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class hk {

    /* renamed from: a, reason: collision with root package name */
    private static Boolean f2715a;
    private static Boolean b;

    public static boolean a(Context context) {
        Boolean bool = f2715a;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z = !hi.a(context.getApplicationContext(), 3);
        f2715a = Boolean.valueOf(z);
        return z;
    }

    public static boolean b(Context context) {
        Boolean bool = b;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (a(context)) {
            b = Boolean.valueOf(hi.a(context.getApplicationContext(), 2) && hi.a(context.getApplicationContext(), 1));
        } else {
            b = Boolean.valueOf(hi.a(context.getApplicationContext(), 3));
        }
        return b.booleanValue();
    }

    public static float a(float[] fArr, float[] fArr2) {
        float[] fArr3 = new float[9];
        SensorManager.getRotationMatrix(fArr3, null, fArr, fArr2);
        SensorManager.getOrientation(fArr3, new float[3]);
        float degrees = (float) Math.toDegrees(r0[0]);
        return degrees < 0.0f ? degrees + 360.0f : degrees;
    }
}
