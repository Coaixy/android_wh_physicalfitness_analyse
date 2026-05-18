package com.xiaomi.push;

import android.content.Context;
import android.os.Build;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class dj {
    private static void a(byte[] bArr) {
        if (bArr.length >= 2) {
            bArr[0] = 99;
            bArr[1] = 100;
        }
    }

    public static byte[] b(String str, byte[] bArr) {
        byte[] m244a = az.m244a(str);
        try {
            a(m244a);
            return h.b(m244a, bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean a(Context context, String str, long j) {
        return com.xiaomi.push.service.ah.a(context).a(gl.DCJobMutualSwitch.a(), false) && (Build.VERSION.SDK_INT < 29 || context.getApplicationInfo().targetSdkVersion < 29) && !ad.a(context, str, j);
    }

    public static byte[] a(String str, byte[] bArr) {
        byte[] m244a = az.m244a(str);
        try {
            a(m244a);
            return h.a(m244a, bArr);
        } catch (Exception unused) {
            return null;
        }
    }
}
