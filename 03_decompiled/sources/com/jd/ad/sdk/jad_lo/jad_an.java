package com.jd.ad.sdk.jad_lo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class jad_an {
    /* JADX WARN: Code restructure failed: missing block: B:10:0x003f, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003c, code lost:
    
        r1.destroy();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003a, code lost:
    
        if (r1 != null) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0037, code lost:
    
        if (r1 != null) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String jad_an(java.lang.String r5) {
        /*
            java.lang.String r0 = ""
            r1 = 0
            android.os.Looper r2 = android.os.Looper.myLooper()     // Catch: java.lang.Throwable -> L3a
            android.os.Looper r3 = android.os.Looper.getMainLooper()     // Catch: java.lang.Throwable -> L3a
            if (r2 == r3) goto L37
            java.lang.Runtime r2 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L3a
            java.lang.Process r1 = r2.exec(r5)     // Catch: java.lang.Throwable -> L3a
            java.io.OutputStream r5 = r1.getOutputStream()     // Catch: java.lang.Throwable -> L3a
            r5.close()     // Catch: java.lang.Throwable -> L3a
            com.jd.ad.sdk.jad_lo.jad_jt r5 = new com.jd.ad.sdk.jad_lo.jad_jt     // Catch: java.lang.Throwable -> L3a
            java.io.InputStream r2 = r1.getInputStream()     // Catch: java.lang.Throwable -> L3a
            r3 = 0
            r5.<init>(r2, r3)     // Catch: java.lang.Throwable -> L3a
            r5.start()     // Catch: java.lang.Throwable -> L3a
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.SECONDS     // Catch: java.lang.Throwable -> L3a
            r3 = 2
            boolean r2 = r1.waitFor(r3, r2)     // Catch: java.lang.Throwable -> L3a
            if (r2 == 0) goto L37
            java.lang.String r0 = r5.jad_an()     // Catch: java.lang.Throwable -> L3a
        L37:
            if (r1 == 0) goto L3f
            goto L3c
        L3a:
            if (r1 == 0) goto L3f
        L3c:
            r1.destroy()
        L3f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jd.ad.sdk.jad_lo.jad_an.jad_an(java.lang.String):java.lang.String");
    }
}
