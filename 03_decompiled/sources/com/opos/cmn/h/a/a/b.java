package com.opos.cmn.h.a.a;

import com.tencent.mm.opensdk.openapi.IWXAPI;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b {
    public static boolean a() {
        try {
            com.opos.cmn.an.f.a.b("Utils", "wx openSdk check class:" + IWXAPI.class.getCanonicalName());
            return true;
        } catch (Throwable th) {
            com.opos.cmn.an.f.a.c("Utils", "Not find wx openSdk!", th);
            return false;
        }
    }
}
