package com.opos.cmn.f;

import android.content.Context;
import com.opos.acs.st.STManager;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a implements b {
    private static volatile STManager b;

    /* renamed from: a, reason: collision with root package name */
    private static final byte[] f7388a = new byte[0];
    private static final String c = com.opos.cmn.an.b.b.a("Y29tLm9wcG8udW5pb24=");

    private static STManager b() {
        STManager sTManager = b;
        if (sTManager == null) {
            synchronized (f7388a) {
                try {
                    sTManager = b;
                    if (sTManager == null) {
                        sTManager = STManager.getInstance();
                        b = sTManager;
                    }
                } finally {
                }
            }
        }
        return sTManager;
    }

    private void c() {
        try {
            b().enableDebugLog();
        } catch (Exception e) {
            com.opos.cmn.an.f.a.a("STool", "", (Throwable) e);
        }
    }

    @Override // com.opos.cmn.f.b
    public int a() {
        return b().getSdkVerCode();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005c A[Catch: all -> 0x0021, TRY_LEAVE, TryCatch #0 {all -> 0x0021, blocks: (B:3:0x0002, B:5:0x0008, B:7:0x0010, B:9:0x0018, B:12:0x0025, B:14:0x005c, B:19:0x0023), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    @Override // com.opos.cmn.f.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(android.content.Context r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, boolean r7) {
        /*
            r2 = this;
            if (r3 == 0) goto L67
            boolean r4 = com.opos.cmn.an.d.a.a(r5)     // Catch: java.lang.Throwable -> L21
            if (r4 != 0) goto L23
            java.lang.String r4 = com.opos.acs.st.STManager.BRAND_OF_O     // Catch: java.lang.Throwable -> L21
            boolean r4 = r4.equalsIgnoreCase(r5)     // Catch: java.lang.Throwable -> L21
            if (r4 != 0) goto L25
            java.lang.String r4 = com.opos.acs.st.STManager.BRAND_OF_P     // Catch: java.lang.Throwable -> L21
            boolean r4 = r4.equalsIgnoreCase(r5)     // Catch: java.lang.Throwable -> L21
            if (r4 != 0) goto L25
            java.lang.String r4 = com.opos.acs.st.STManager.BRAND_OF_R     // Catch: java.lang.Throwable -> L21
            boolean r4 = r4.equalsIgnoreCase(r5)     // Catch: java.lang.Throwable -> L21
            if (r4 != 0) goto L25
            goto L23
        L21:
            r3 = move-exception
            goto L60
        L23:
            java.lang.String r5 = com.opos.acs.st.STManager.BRAND_OF_O     // Catch: java.lang.Throwable -> L21
        L25:
            com.opos.acs.st.InitParams$Builder r4 = new com.opos.acs.st.InitParams$Builder     // Catch: java.lang.Throwable -> L21
            r4.<init>()     // Catch: java.lang.Throwable -> L21
            java.lang.String r0 = com.opos.cmn.f.a.c     // Catch: java.lang.Throwable -> L21
            com.opos.acs.st.InitParams$Builder r4 = r4.setPkgName(r0)     // Catch: java.lang.Throwable -> L21
            r0 = 0
            com.opos.acs.st.InitParams$Builder r4 = r4.setIsLoganInit(r0)     // Catch: java.lang.Throwable -> L21
            com.opos.acs.st.InitParams r4 = r4.build()     // Catch: java.lang.Throwable -> L21
            com.opos.acs.st.STManager r1 = b()     // Catch: java.lang.Throwable -> L21
            r1.init(r3, r5, r6, r4)     // Catch: java.lang.Throwable -> L21
            com.opos.acs.st.InitParams$Builder r4 = new com.opos.acs.st.InitParams$Builder     // Catch: java.lang.Throwable -> L21
            r4.<init>()     // Catch: java.lang.Throwable -> L21
            java.lang.String r1 = "com.opos.dy.mat"
            com.opos.acs.st.InitParams$Builder r4 = r4.setPkgName(r1)     // Catch: java.lang.Throwable -> L21
            com.opos.acs.st.InitParams$Builder r4 = r4.setIsLoganInit(r0)     // Catch: java.lang.Throwable -> L21
            com.opos.acs.st.InitParams r4 = r4.build()     // Catch: java.lang.Throwable -> L21
            com.opos.acs.st.STManager r0 = b()     // Catch: java.lang.Throwable -> L21
            r0.init(r3, r5, r6, r4)     // Catch: java.lang.Throwable -> L21
            if (r7 == 0) goto L67
            r2.c()     // Catch: java.lang.Throwable -> L21
            goto L67
        L60:
            java.lang.String r4 = "STool"
            java.lang.String r5 = ""
            com.opos.cmn.an.f.a.a(r4, r5, r3)
        L67:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.cmn.f.a.a(android.content.Context, java.lang.String, java.lang.String, java.lang.String, boolean):void");
    }

    @Override // com.opos.cmn.f.b
    public void a(Context context, String str, Map<String, String> map) {
        if (context == null || map == null || map.size() <= 0) {
            return;
        }
        try {
            b().onEvent(context, str, map);
        } catch (Throwable th) {
            com.opos.cmn.an.f.a.a("STool", "", th);
        }
    }
}
