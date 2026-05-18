package com.jd.ad.sdk.jad_lo;

import com.acse.ottn.p3;
import com.jd.android.sdk.coreinfo.util.Logger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class jad_hu {
    public static String jad_an(String str, String str2) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod(p3.f, String.class, String.class).invoke(null, str, str2);
        } catch (Throwable th) {
            Logger.w("CoreInfo.SystemPropertyUtil", "An exception happends when call get(), key='" + str + "':\n" + th.toString());
            return str2;
        }
    }
}
