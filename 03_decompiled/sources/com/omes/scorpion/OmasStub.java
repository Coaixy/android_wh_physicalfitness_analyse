package com.omes.scorpion;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class OmasStub {
    static {
        System.loadLibrary("scorpion");
    }

    public static native boolean omasBoolean(int i, Object[] objArr);

    public static native byte omasByte(int i, Object[] objArr);

    public static native char omasChar(int i, Object[] objArr);

    public static native double omasDouble(int i, Object[] objArr);

    public static native float omasFloat(int i, Object[] objArr);

    public static native int omasInt(int i, Object[] objArr);

    public static native long omasLong(int i, Object[] objArr);

    public static native Object omasObject(int i, Object[] objArr);

    public static native short omasShort(int i, Object[] objArr);

    public static native void omasVoid(int i, Object[] objArr);

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003d, code lost:
    
        r4.read(r0, r1, r5 - r1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] testUnzip(java.lang.String r4, java.lang.String r5) {
        /*
            java.util.zip.ZipFile r0 = new java.util.zip.ZipFile     // Catch: java.io.IOException -> L42
            java.io.File r1 = new java.io.File     // Catch: java.io.IOException -> L42
            r1.<init>(r4)     // Catch: java.io.IOException -> L42
            r0.<init>(r1)     // Catch: java.io.IOException -> L42
            java.util.Enumeration r4 = r0.entries()     // Catch: java.io.IOException -> L42
        Le:
            boolean r1 = r4.hasMoreElements()     // Catch: java.io.IOException -> L42
            if (r1 == 0) goto L48
            java.lang.Object r1 = r4.nextElement()     // Catch: java.io.IOException -> L42
            java.util.zip.ZipEntry r1 = (java.util.zip.ZipEntry) r1     // Catch: java.io.IOException -> L42
            java.lang.String r2 = r1.getName()     // Catch: java.io.IOException -> L42
            boolean r2 = r2.contains(r5)     // Catch: java.io.IOException -> L42
            if (r2 == 0) goto Le
            java.io.InputStream r4 = r0.getInputStream(r1)     // Catch: java.io.IOException -> L42
            int r5 = r4.available()     // Catch: java.io.IOException -> L42
            byte[] r0 = new byte[r5]     // Catch: java.io.IOException -> L42
            r1 = 0
        L2f:
            r2 = 10240(0x2800, float:1.4349E-41)
            int r2 = r4.read(r0, r1, r2)     // Catch: java.io.IOException -> L42
            r3 = -1
            if (r2 == r3) goto L44
            int r1 = r1 + r2
            int r2 = r1 + 10240
            if (r2 <= r5) goto L2f
            int r5 = r5 - r1
            r4.read(r0, r1, r5)     // Catch: java.io.IOException -> L42
            goto L44
        L42:
            r4 = move-exception
            goto L45
        L44:
            return r0
        L45:
            r4.printStackTrace()
        L48:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.omes.scorpion.OmasStub.testUnzip(java.lang.String, java.lang.String):byte[]");
    }
}
