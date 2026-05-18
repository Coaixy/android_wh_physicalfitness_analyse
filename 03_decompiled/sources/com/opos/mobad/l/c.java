package com.opos.mobad.l;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private static volatile d f8452a;
    private static final byte[] b = new byte[0];

    public static b a(Context context, a aVar) {
        b bVar;
        if (context != null && aVar != null) {
            a();
            try {
                bVar = f8452a.a(context.getApplicationContext(), aVar);
            } catch (Exception e) {
                com.opos.cmn.an.f.a.a("DownloadTool", "download", (Throwable) e);
            }
            com.opos.cmn.an.f.a.b("DownloadTool", "download request=", aVar, "response=", bVar);
            return bVar;
        }
        bVar = null;
        com.opos.cmn.an.f.a.b("DownloadTool", "download request=", aVar, "response=", bVar);
        return bVar;
    }

    private static void a() {
        if (f8452a == null) {
            synchronized (b) {
                try {
                    if (f8452a == null) {
                        f8452a = new com.opos.mobad.l.a.a();
                    }
                } finally {
                }
            }
        }
    }
}
