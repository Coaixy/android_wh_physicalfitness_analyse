package com.heytap.msp.opos.sv.a.b;

import android.content.Context;
import android.os.Bundle;
import com.heytap.mspsdk.constants.Constants;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static volatile Integer f4887a;
    private static Object b = new Object();

    public static int a(Context context) {
        synchronized (b) {
            if (f4887a != null) {
                return f4887a.intValue();
            }
            try {
                Bundle bundle = context.getPackageManager().getApplicationInfo("com.heytap.htms", 128).metaData;
                if (bundle != null) {
                    f4887a = Integer.valueOf(bundle.getInt("opos_sv_kit_ver_code"));
                }
            } catch (Throwable th) {
                com.opos.cmn.an.f.a.c("KitUtils", "", th);
            }
            if (f4887a == null) {
                f4887a = 0;
            }
            com.opos.cmn.an.f.a.a("KitUtils", "getKitVersion:" + f4887a);
            return f4887a.intValue();
        }
    }

    public static void a(Bundle bundle) {
        bundle.putInt(Constants.BUNDLE_KEY_APP_MIN_VERSIONCODE, 1);
        bundle.putString(Constants.BUNDLE_KEY_MSP_SDK_KIT_NAME, "opos_sv");
    }
}
