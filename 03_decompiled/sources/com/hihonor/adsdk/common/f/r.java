package com.hihonor.adsdk.common.f;

import android.content.Context;
import androidx.core.content.ContextCompat;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class r {
    private static final String hnadsa = "PermissionUtil";

    public static boolean hnadsa(Context context, String str) {
        if (context == null) {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsa, "checkPermission context is null", new Object[0]);
            return false;
        }
        try {
            return ContextCompat.checkSelfPermission(context, str) == 0;
        } catch (Throwable th) {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsa, "checkPermission fail msg = " + th.getMessage(), new Object[0]);
            return false;
        }
    }
}
