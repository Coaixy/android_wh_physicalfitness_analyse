package com.jd.ad.sdk.jad_lo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class jad_cp {
    /* JADX WARN: Code restructure failed: missing block: B:29:0x003c, code lost:
    
        if (r1 == null) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String jad_an(java.lang.String r4, boolean r5) {
        /*
            java.lang.StringBuffer r0 = new java.lang.StringBuffer
            r0.<init>()
            java.io.File r1 = new java.io.File
            r1.<init>(r4)
            boolean r4 = r1.exists()
            java.lang.String r2 = "\n"
            if (r4 == 0) goto L3f
            java.io.FileReader r4 = new java.io.FileReader     // Catch: java.lang.Throwable -> L3b
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L3b
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L3b
            r1.<init>(r4)     // Catch: java.lang.Throwable -> L3b
        L1c:
            java.lang.String r4 = r1.readLine()     // Catch: java.lang.Throwable -> L3c
            if (r4 == 0) goto L37
            if (r5 == 0) goto L33
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3c
            r3.<init>()     // Catch: java.lang.Throwable -> L3c
            r3.append(r4)     // Catch: java.lang.Throwable -> L3c
            r3.append(r2)     // Catch: java.lang.Throwable -> L3c
            java.lang.String r4 = r3.toString()     // Catch: java.lang.Throwable -> L3c
        L33:
            r0.append(r4)     // Catch: java.lang.Throwable -> L3c
            goto L1c
        L37:
            r1.close()     // Catch: java.io.IOException -> L3f
            goto L3f
        L3b:
            r1 = 0
        L3c:
            if (r1 == 0) goto L3f
            goto L37
        L3f:
            java.lang.String r4 = r0.toString()
            java.lang.String r4 = r4.trim()
            if (r5 == 0) goto L5a
            boolean r5 = r4.endsWith(r2)
            if (r5 == 0) goto L5a
            int r5 = r4.length()
            int r5 = r5 + (-2)
            r0 = 0
            java.lang.String r4 = r4.substring(r0, r5)
        L5a:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jd.ad.sdk.jad_lo.jad_cp.jad_an(java.lang.String, boolean):java.lang.String");
    }
}
