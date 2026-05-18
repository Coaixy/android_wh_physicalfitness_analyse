package com.opos.cmn.b.c;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    private static void a(Closeable closeable) {
        try {
            closeable.close();
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c("GZipTool", "safeClose", e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean b(java.io.InputStream r6, java.io.OutputStream r7) {
        /*
            r0 = 0
            if (r6 == 0) goto L52
            if (r7 == 0) goto L52
            r1 = 0
            java.util.zip.GZIPInputStream r2 = new java.util.zip.GZIPInputStream     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            r2.<init>(r6)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L2f
            r1 = 4096(0x1000, float:5.74E-42)
            byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1d
        Lf:
            int r3 = r2.read(r1)     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1d
            r4 = -1
            if (r4 == r3) goto L1f
            r7.write(r1, r0, r3)     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1d
            goto Lf
        L1a:
            r0 = move-exception
            r1 = r2
            goto L46
        L1d:
            r1 = move-exception
            goto L33
        L1f:
            r7.flush()     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1d
            a(r2)
            a(r6)
            a(r7)
            r0 = 1
            goto L52
        L2d:
            r0 = move-exception
            goto L46
        L2f:
            r2 = move-exception
            r5 = r2
            r2 = r1
            r1 = r5
        L33:
            java.lang.String r3 = "GZipTool"
            java.lang.String r4 = "decompress"
            com.opos.cmn.an.f.a.c(r3, r4, r1)     // Catch: java.lang.Throwable -> L1a
            if (r2 == 0) goto L3f
            a(r2)
        L3f:
            a(r6)
            a(r7)
            goto L52
        L46:
            if (r1 == 0) goto L4b
            a(r1)
        L4b:
            a(r6)
            a(r7)
            throw r0
        L52:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.cmn.b.c.a.b(java.io.InputStream, java.io.OutputStream):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean a(java.io.InputStream r6, java.io.OutputStream r7) {
        /*
            r0 = 0
            if (r6 == 0) goto L55
            if (r7 == 0) goto L55
            r1 = 0
            java.util.zip.GZIPOutputStream r2 = new java.util.zip.GZIPOutputStream     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L32
            r2.<init>(r7, r0)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L32
            r1 = 4096(0x1000, float:5.74E-42)
            byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1d
        Lf:
            int r3 = r6.read(r1)     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1d
            r4 = -1
            if (r4 == r3) goto L1f
            r2.write(r1, r0, r3)     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1d
            goto Lf
        L1a:
            r0 = move-exception
            r1 = r2
            goto L49
        L1d:
            r1 = move-exception
            goto L36
        L1f:
            r2.finish()     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1d
            r2.flush()     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1d
            a(r2)
            a(r6)
            a(r7)
            r0 = 1
            goto L55
        L30:
            r0 = move-exception
            goto L49
        L32:
            r2 = move-exception
            r5 = r2
            r2 = r1
            r1 = r5
        L36:
            java.lang.String r3 = "GZipTool"
            java.lang.String r4 = "compress"
            com.opos.cmn.an.f.a.c(r3, r4, r1)     // Catch: java.lang.Throwable -> L1a
            if (r2 == 0) goto L42
            a(r2)
        L42:
            a(r6)
            a(r7)
            goto L55
        L49:
            if (r1 == 0) goto L4e
            a(r1)
        L4e:
            a(r6)
            a(r7)
            throw r0
        L55:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.cmn.b.c.a.a(java.io.InputStream, java.io.OutputStream):boolean");
    }

    public static byte[] b(byte[] bArr) {
        if (bArr != null) {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            if (b(byteArrayInputStream, byteArrayOutputStream)) {
                return byteArrayOutputStream.toByteArray();
            }
        }
        return null;
    }

    public static byte[] a(byte[] bArr) {
        if (bArr != null) {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            if (a(byteArrayInputStream, byteArrayOutputStream)) {
                return byteArrayOutputStream.toByteArray();
            }
        }
        return null;
    }
}
