package com.oplus.log.d;

import java.io.File;
import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class h {
    public static File a(String str) {
        File file = new File(str);
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        return null;
    }

    public static File b(String str) {
        File file = new File(str);
        if (file.exists()) {
            return file;
        }
        try {
            file.createNewFile();
            return file;
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0037, code lost:
    
        if (com.oplus.log.b.c() == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002f, code lost:
    
        r4.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x002d, code lost:
    
        if (com.oplus.log.b.c() == false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] a(java.io.File r4) {
        /*
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch: java.io.IOException -> L1a java.io.FileNotFoundException -> L1c
            r0.<init>(r4)     // Catch: java.io.IOException -> L1a java.io.FileNotFoundException -> L1c
            java.io.ByteArrayOutputStream r4 = new java.io.ByteArrayOutputStream     // Catch: java.io.IOException -> L1a java.io.FileNotFoundException -> L1c
            r4.<init>()     // Catch: java.io.IOException -> L1a java.io.FileNotFoundException -> L1c
            r1 = 1024(0x400, float:1.435E-42)
            byte[] r1 = new byte[r1]     // Catch: java.io.IOException -> L1a java.io.FileNotFoundException -> L1c
        Le:
            int r2 = r0.read(r1)     // Catch: java.io.IOException -> L1a java.io.FileNotFoundException -> L1c
            r3 = -1
            if (r2 == r3) goto L1e
            r3 = 0
            r4.write(r1, r3, r2)     // Catch: java.io.IOException -> L1a java.io.FileNotFoundException -> L1c
            goto Le
        L1a:
            r4 = move-exception
            goto L29
        L1c:
            r4 = move-exception
            goto L33
        L1e:
            r0.close()     // Catch: java.io.IOException -> L1a java.io.FileNotFoundException -> L1c
            r4.close()     // Catch: java.io.IOException -> L1a java.io.FileNotFoundException -> L1c
            byte[] r4 = r4.toByteArray()     // Catch: java.io.IOException -> L1a java.io.FileNotFoundException -> L1c
            goto L3b
        L29:
            boolean r0 = com.oplus.log.b.c()
            if (r0 == 0) goto L3a
        L2f:
            r4.printStackTrace()
            goto L3a
        L33:
            boolean r0 = com.oplus.log.b.c()
            if (r0 == 0) goto L3a
            goto L2f
        L3a:
            r4 = 0
        L3b:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.log.d.h.a(java.io.File):byte[]");
    }
}
