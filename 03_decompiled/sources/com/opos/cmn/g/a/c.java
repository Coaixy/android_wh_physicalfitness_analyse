package com.opos.cmn.g.a;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c {
    public static String a(Context context) {
        String a2;
        long currentTimeMillis = System.currentTimeMillis();
        if (context != null) {
            try {
                a2 = com.opos.cmn.an.a.a.a.a(context);
            } catch (Throwable th) {
                com.opos.cmn.an.f.a.c("ImeiTool", "getImei", th);
            }
            com.opos.cmn.an.f.a.a("ImeiTool", "getImei result:" + a2 + " costTime:" + (System.currentTimeMillis() - currentTimeMillis));
            return a2;
        }
        com.opos.cmn.an.f.a.c("ImeiTool", "getImei failed, context is null");
        a2 = "";
        com.opos.cmn.an.f.a.a("ImeiTool", "getImei result:" + a2 + " costTime:" + (System.currentTimeMillis() - currentTimeMillis));
        return a2;
    }

    @Deprecated
    public static String b(Context context) {
        return "";
    }
}
