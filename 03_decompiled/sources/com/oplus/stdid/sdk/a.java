package com.oplus.stdid.sdk;

import android.content.Context;
import android.util.Log;
import com.yfanads.android.model.YFAdError;
import java.util.HashMap;
import s_a.s_a.s_a.c.h;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a {
    public static Context a(Context context) {
        return (context == null || context.getApplicationContext() == null) ? context : context.getApplicationContext();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void b(android.content.Context r7) {
        /*
            Method dump skipped, instructions count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.stdid.sdk.a.b(android.content.Context):void");
    }

    @Deprecated
    public static boolean c(Context context) {
        h.a("2002");
        if (!d.f7174a) {
            Log.e("IDHelper", YFAdError.ERROR_NET_ERROR);
            return false;
        }
        if (d.c) {
            return false;
        }
        HashMap<String, String> a2 = s_a.s_a.s_a.c.d.a(32);
        return "TRUE".equalsIgnoreCase(a2.get("OUID_STATUS") == null ? "FALSE" : a2.get("OUID_STATUS"));
    }

    @Deprecated
    public static String d(Context context) {
        h.a("2003");
        return d.a(8, "OUID");
    }

    @Deprecated
    public static String e(Context context) {
        h.a("2004");
        return d.a(4, "DUID");
    }

    public static boolean a() {
        return d.a();
    }
}
