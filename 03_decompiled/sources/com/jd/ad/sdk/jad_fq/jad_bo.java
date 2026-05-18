package com.jd.ad.sdk.jad_fq;

import android.app.Application;
import android.content.pm.PackageInfo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class jad_bo {
    public static boolean jad_an(String str) {
        PackageInfo packageInfo;
        Application jad_an;
        try {
            jad_an = jad_cp.jad_an();
        } catch (Throwable unused) {
            packageInfo = null;
        }
        if (jad_an == null) {
            return false;
        }
        packageInfo = jad_an.getPackageManager().getPackageInfo(str, 0);
        return packageInfo != null;
    }
}
