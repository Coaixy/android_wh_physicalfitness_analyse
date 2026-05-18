package com.geetest.mobinfo;

import java.io.BufferedInputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class k {

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private static final k f4551a = new k();
    }

    public static k a() {
        return b.f4551a;
    }

    private k() {
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0068 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0063 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0055 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0050 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String a(java.lang.String r6) {
        /*
            r5 = this;
            r0 = 0
            java.lang.Runtime r1 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L5e
            java.lang.String r2 = "sh"
            java.lang.Process r1 = r1.exec(r2)     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L5e
            java.io.BufferedOutputStream r2 = new java.io.BufferedOutputStream     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L5f
            java.io.OutputStream r3 = r1.getOutputStream()     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L5f
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L5f
            java.io.BufferedInputStream r3 = new java.io.BufferedInputStream     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L47
            java.io.InputStream r4 = r1.getInputStream()     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L47
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L47
            byte[] r6 = r6.getBytes()     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L61
            r2.write(r6)     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L61
            r6 = 10
            r2.write(r6)     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L61
            r2.flush()     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L61
            r2.close()     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L61
            r1.waitFor()     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L61
            java.lang.String r6 = a(r3)     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L61
            r2.close()     // Catch: java.io.IOException -> L3a
        L3a:
            r3.close()     // Catch: java.io.IOException -> L3d
        L3d:
            r1.destroy()
            return r6
        L41:
            r6 = move-exception
        L42:
            r0 = r2
            goto L4e
        L44:
            r6 = move-exception
            r3 = r0
            goto L42
        L47:
            r3 = r0
            goto L61
        L49:
            r6 = move-exception
            goto L4d
        L4b:
            r6 = move-exception
            r1 = r0
        L4d:
            r3 = r0
        L4e:
            if (r0 == 0) goto L53
            r0.close()     // Catch: java.io.IOException -> L53
        L53:
            if (r3 == 0) goto L58
            r3.close()     // Catch: java.io.IOException -> L58
        L58:
            if (r1 == 0) goto L5d
            r1.destroy()
        L5d:
            throw r6
        L5e:
            r1 = r0
        L5f:
            r2 = r0
            r3 = r2
        L61:
            if (r2 == 0) goto L66
            r2.close()     // Catch: java.io.IOException -> L66
        L66:
            if (r3 == 0) goto L6b
            r3.close()     // Catch: java.io.IOException -> L6b
        L6b:
            if (r1 == 0) goto L70
            r1.destroy()
        L70:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geetest.mobinfo.k.a(java.lang.String):java.lang.String");
    }

    private static String a(BufferedInputStream bufferedInputStream) {
        int read;
        if (bufferedInputStream == null) {
            return "";
        }
        byte[] bArr = new byte[512];
        StringBuilder sb = new StringBuilder();
        do {
            try {
                read = bufferedInputStream.read(bArr);
                if (read > 0) {
                    sb.append(new String(bArr, 0, read));
                }
            } catch (Exception unused) {
            }
        } while (read >= 512);
        return sb.toString();
    }
}
