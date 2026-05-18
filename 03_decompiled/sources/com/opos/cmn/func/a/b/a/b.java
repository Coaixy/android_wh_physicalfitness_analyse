package com.opos.cmn.func.a.b.a;

import com.heytap.nearx.okhttp.extension.HeyConfig;
import com.heytap.okhttp.extension.HeyConfig;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b {
    public static com.opos.cmn.func.a.b.f a() {
        com.opos.cmn.func.a.b.f fVar;
        try {
            com.opos.cmn.an.f.a.a("HttpImplUtils", new HeyConfig.Builder().toString());
            fVar = new com.opos.cmn.func.a.b.c();
        } catch (Throwable unused) {
            fVar = null;
        }
        if (fVar == null) {
            try {
                com.opos.cmn.an.f.a.a("HttpImplUtils", new HeyConfig.Builder().toString());
                fVar = new com.opos.cmn.func.a.b.b();
            } catch (Throwable unused2) {
            }
        }
        return fVar == null ? new com.opos.cmn.func.a.b.a() : fVar;
    }
}
