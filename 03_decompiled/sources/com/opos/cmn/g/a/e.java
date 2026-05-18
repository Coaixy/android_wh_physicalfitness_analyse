package com.opos.cmn.g.a;

import android.content.Context;
import android.text.TextUtils;
import com.opos.cmn.g.a.f;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private static final byte[] f7484a = new byte[0];
    private static volatile boolean b = false;
    private static volatile f.b c;

    public static class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f7485a;

        public a(Context context) {
            this.f7485a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                synchronized (e.f7484a) {
                    try {
                        f.b a2 = f.a(this.f7485a);
                        if (a2 != null) {
                            f.b unused = e.c = a2;
                            StringBuilder sb = new StringBuilder();
                            sb.append("updateGAID gaid:");
                            sb.append(e.c.a());
                            sb.append(" gaidStatus:");
                            sb.append(!e.c.b());
                            com.opos.cmn.an.f.a.a("GAIDUtils", sb.toString());
                        }
                        if (e.c != null) {
                            if (!TextUtils.isEmpty(e.c.a())) {
                                i.c(this.f7485a, e.c.a());
                            }
                            i.b(this.f7485a, !a2.b());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Exception e) {
                com.opos.cmn.an.f.a.c("GAIDUtils", "", e);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0028, code lost:
    
        r1 = "";
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(android.content.Context r3) {
        /*
            java.lang.String r0 = ""
            com.opos.cmn.g.a.f$b r1 = com.opos.cmn.g.a.e.c     // Catch: java.lang.Exception -> L19
            if (r1 == 0) goto L1b
            com.opos.cmn.g.a.f$b r1 = com.opos.cmn.g.a.e.c     // Catch: java.lang.Exception -> L19
            java.lang.String r1 = r1.a()     // Catch: java.lang.Exception -> L19
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Exception -> L19
            if (r1 != 0) goto L1b
            com.opos.cmn.g.a.f$b r1 = com.opos.cmn.g.a.e.c     // Catch: java.lang.Exception -> L19
            java.lang.String r1 = r1.a()     // Catch: java.lang.Exception -> L19
            goto L28
        L19:
            r1 = move-exception
            goto L22
        L1b:
            if (r3 == 0) goto L27
            java.lang.String r1 = com.opos.cmn.g.a.i.c(r3)     // Catch: java.lang.Exception -> L19
            goto L28
        L22:
            java.lang.String r2 = "GAIDUtils"
            com.opos.cmn.an.f.a.c(r2, r0, r1)
        L27:
            r1 = r0
        L28:
            boolean r2 = com.opos.cmn.g.a.e.b
            if (r2 != 0) goto L2f
            b(r3)
        L2f:
            if (r1 == 0) goto L32
            r0 = r1
        L32:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.cmn.g.a.e.a(android.content.Context):java.lang.String");
    }

    public static synchronized void b(Context context) {
        synchronized (e.class) {
            if (context != null) {
                try {
                    Context applicationContext = context.getApplicationContext();
                    b = true;
                    new Thread(new a(applicationContext)).start();
                } catch (Exception e) {
                    com.opos.cmn.an.f.a.c("GAIDUtils", "", e);
                }
            }
        }
    }
}
