package com.amap.api.col.p0003nsl;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class hv {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:66:0x008c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0082 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] a(android.content.Context r5, java.lang.String r6) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            android.content.res.AssetManager r5 = r5.getAssets()     // Catch: java.lang.Throwable -> L4a java.lang.OutOfMemoryError -> L4d java.lang.Exception -> L51
            java.io.InputStream r5 = r5.open(r6)     // Catch: java.lang.Throwable -> L4a java.lang.OutOfMemoryError -> L4d java.lang.Exception -> L51
            java.io.ByteArrayOutputStream r6 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L41 java.lang.OutOfMemoryError -> L44 java.lang.Exception -> L47
            r6.<init>()     // Catch: java.lang.Throwable -> L41 java.lang.OutOfMemoryError -> L44 java.lang.Exception -> L47
            r0 = 1024(0x400, float:1.435E-42)
            byte[] r2 = new byte[r0]     // Catch: java.lang.Throwable -> L24 java.lang.OutOfMemoryError -> L28 java.lang.Exception -> L2a
        L19:
            r3 = 0
            int r4 = r5.read(r2, r3, r0)     // Catch: java.lang.Throwable -> L24 java.lang.OutOfMemoryError -> L28 java.lang.Exception -> L2a
            if (r4 <= 0) goto L2c
            r6.write(r2, r3, r4)     // Catch: java.lang.Throwable -> L24 java.lang.OutOfMemoryError -> L28 java.lang.Exception -> L2a
            goto L19
        L24:
            r0 = move-exception
        L25:
            r1 = r5
            goto L80
        L28:
            r0 = move-exception
            goto L55
        L2a:
            r0 = move-exception
            goto L6d
        L2c:
            byte[] r0 = r6.toByteArray()     // Catch: java.lang.Throwable -> L24 java.lang.OutOfMemoryError -> L28 java.lang.Exception -> L2a
            r5.close()     // Catch: java.io.IOException -> L34
            goto L38
        L34:
            r5 = move-exception
            r5.printStackTrace()
        L38:
            r6.close()     // Catch: java.io.IOException -> L3c
            goto L40
        L3c:
            r5 = move-exception
            r5.printStackTrace()
        L40:
            return r0
        L41:
            r0 = move-exception
            r6 = r1
            goto L25
        L44:
            r0 = move-exception
            r6 = r1
            goto L55
        L47:
            r0 = move-exception
            r6 = r1
            goto L6d
        L4a:
            r0 = move-exception
            r6 = r1
            goto L80
        L4d:
            r0 = move-exception
            r5 = r1
            r6 = r5
            goto L55
        L51:
            r0 = move-exception
            r5 = r1
            r6 = r5
            goto L6d
        L55:
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L24
            if (r5 == 0) goto L62
            r5.close()     // Catch: java.io.IOException -> L5e
            goto L62
        L5e:
            r5 = move-exception
            r5.printStackTrace()
        L62:
            if (r6 == 0) goto L7f
            r6.close()     // Catch: java.io.IOException -> L68
            goto L7f
        L68:
            r5 = move-exception
            r5.printStackTrace()
            goto L7f
        L6d:
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L24
            if (r5 == 0) goto L7a
            r5.close()     // Catch: java.io.IOException -> L76
            goto L7a
        L76:
            r5 = move-exception
            r5.printStackTrace()
        L7a:
            if (r6 == 0) goto L7f
            r6.close()     // Catch: java.io.IOException -> L68
        L7f:
            return r1
        L80:
            if (r1 == 0) goto L8a
            r1.close()     // Catch: java.io.IOException -> L86
            goto L8a
        L86:
            r5 = move-exception
            r5.printStackTrace()
        L8a:
            if (r6 == 0) goto L94
            r6.close()     // Catch: java.io.IOException -> L90
            goto L94
        L90:
            r5 = move-exception
            r5.printStackTrace()
        L94:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.p0003nsl.hv.a(android.content.Context, java.lang.String):byte[]");
    }
}
