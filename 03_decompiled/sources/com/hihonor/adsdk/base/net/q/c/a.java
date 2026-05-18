package com.hihonor.adsdk.base.net.q.c;

import android.content.Context;
import com.hihonor.adsdk.common.b.b;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class a {
    private static final String hnadsa = "PackageUtil";

    public static int hnadsa(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (Exception e) {
            b.hnadsb(hnadsa, "getVersionCode, Exception: " + e.getMessage(), new Object[0]);
            return 0;
        }
    }
}
