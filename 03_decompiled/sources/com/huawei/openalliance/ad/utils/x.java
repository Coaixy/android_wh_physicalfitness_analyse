package com.huawei.openalliance.ad.utils;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.ads.fh;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class x {
    private static final String Code = "HarmonyUtils";
    private static final int V = 1048576;

    private static boolean Code(int i) {
        return (i & 1048576) != 0;
    }

    public static boolean Code(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            boolean Code2 = Code(new s().Code(h.C(context.getApplicationContext(), str), context));
            fh.V(Code, "isHarmonyApp: %s", Boolean.valueOf(Code2));
            return Code2;
        } catch (Throwable unused) {
            fh.I(Code, "isHarmonyApp exception");
            return false;
        }
    }
}
