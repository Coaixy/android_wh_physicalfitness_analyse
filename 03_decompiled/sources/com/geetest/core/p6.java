package com.geetest.core;

import com.geetest.core.m6;
import com.geetest.core.p6;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class p6 {

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public static final p6 f4357a = new p6();
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a2, code lost:
    
        if (0 == 0) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void b(com.geetest.core.m6 r9, com.geetest.core.s6 r10) {
        /*
            java.lang.String r0 = " Url: "
            r9.getClass()
            r1 = 0
            org.json.JSONObject r2 = r9.c()     // Catch: java.lang.Exception -> L11
            if (r2 == 0) goto L13
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Exception -> L11
            goto L17
        L11:
            r2 = move-exception
            goto L1c
        L13:
            java.lang.String r2 = r9.d()     // Catch: java.lang.Exception -> L11
        L17:
            byte[] r2 = r2.getBytes()     // Catch: java.lang.Exception -> L11
            goto L20
        L1c:
            r2.printStackTrace()
            r2 = r1
        L20:
            java.lang.String r3 = r9.f4346a
            boolean r4 = r9.b()
            java.util.Map r5 = r9.a()
            android.net.Network r6 = r9.b
            int r7 = r9.c
            java.lang.StringBuffer r8 = new java.lang.StringBuffer     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L42
            r8.<init>()     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L42
            java.net.HttpURLConnection r1 = com.geetest.core.c.a(r3, r6, r8)     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L42
            if (r1 != 0) goto L44
            java.lang.String r0 = r8.toString()     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L42
            if (r1 == 0) goto La7
            goto La4
        L40:
            r9 = move-exception
            goto Lab
        L42:
            r2 = move-exception
            goto L87
        L44:
            com.geetest.core.c.a(r1, r4, r5, r7)     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L42
            if (r4 == 0) goto L5b
            if (r2 == 0) goto L5b
            int r4 = r2.length     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L42
            if (r4 <= 0) goto L5b
            java.io.OutputStream r4 = r1.getOutputStream()     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L42
            r4.write(r2)     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L42
            r4.flush()     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L42
            r4.close()     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L42
        L5b:
            int r2 = r1.getResponseCode()     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L42
            r4 = 200(0xc8, float:2.8E-43)
            if (r2 != r4) goto L6c
            java.io.InputStream r2 = r1.getInputStream()     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L42
            java.lang.String r0 = com.geetest.core.c.a(r2)     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L42
            goto L83
        L6c:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L42
            r4.<init>()     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L42
            r4.append(r0)     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L42
            r4.append(r3)     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L42
            java.lang.String r5 = ", ResponseCode: "
            r4.append(r5)     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L42
            r4.append(r2)     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L42
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L42
        L83:
            r1.disconnect()
            goto La7
        L87:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L40
            r4.<init>()     // Catch: java.lang.Throwable -> L40
            r4.append(r0)     // Catch: java.lang.Throwable -> L40
            r4.append(r3)     // Catch: java.lang.Throwable -> L40
            java.lang.String r0 = ", Error: "
            r4.append(r0)     // Catch: java.lang.Throwable -> L40
            java.lang.String r0 = r2.toString()     // Catch: java.lang.Throwable -> L40
            r4.append(r0)     // Catch: java.lang.Throwable -> L40
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Throwable -> L40
            if (r1 == 0) goto La7
        La4:
            r1.disconnect()
        La7:
            r9.a(r0, r10)
            return
        Lab:
            if (r1 == 0) goto Lb0
            r1.disconnect()
        Lb0:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geetest.core.p6.b(com.geetest.core.m6, com.geetest.core.s6):void");
    }

    public <T> void a(final m6<T> m6Var, final s6<T> s6Var) {
        if (x6.b == null) {
            synchronized (x6.class) {
                try {
                    if (x6.b == null) {
                        x6.b = new x6();
                    }
                } finally {
                }
            }
        }
        x6 x6Var = x6.b;
        x6Var.f4393a.execute(new Runnable() { // from class: ws1
            @Override // java.lang.Runnable
            public final void run() {
                p6.b(m6.this, s6Var);
            }
        });
    }
}
