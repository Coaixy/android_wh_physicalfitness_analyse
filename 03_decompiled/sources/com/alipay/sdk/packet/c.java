package com.alipay.sdk.packet;

import com.alipay.sdk.util.k;
import java.io.ByteArrayInputStream;
import java.util.Locale;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private boolean f2385a;
    private String b = k.a(24);

    public c(boolean z) {
        this.f2385a = z;
    }

    private static byte[] b(String str, byte[] bArr, String str2) {
        return com.alipay.sdk.encrypt.e.b(str, bArr, str2);
    }

    public d a(b bVar, boolean z, String str) {
        if (bVar == null) {
            return null;
        }
        byte[] bytes = bVar.a().getBytes();
        byte[] bytes2 = bVar.b().getBytes();
        if (z) {
            try {
                bytes2 = com.alipay.sdk.encrypt.b.a(bytes2);
            } catch (Exception unused) {
                z = false;
            }
        }
        return new d(z, this.f2385a ? a(bytes, a(this.b, com.alipay.sdk.cons.a.e), a(this.b, bytes2, str)) : a(bytes, bytes2));
    }

    public b a(d dVar, String str) {
        ByteArrayInputStream byteArrayInputStream;
        String str2;
        String str3;
        ByteArrayInputStream byteArrayInputStream2 = null;
        try {
            byteArrayInputStream = new ByteArrayInputStream(dVar.b());
            try {
                try {
                    byte[] bArr = new byte[5];
                    byteArrayInputStream.read(bArr);
                    byte[] bArr2 = new byte[a(new String(bArr))];
                    byteArrayInputStream.read(bArr2);
                    str2 = new String(bArr2);
                } catch (Exception e) {
                    e = e;
                    str2 = null;
                }
                try {
                    byte[] bArr3 = new byte[5];
                    byteArrayInputStream.read(bArr3);
                    int a2 = a(new String(bArr3));
                    if (a2 > 0) {
                        byte[] bArr4 = new byte[a2];
                        byteArrayInputStream.read(bArr4);
                        if (this.f2385a) {
                            bArr4 = b(this.b, bArr4, str);
                        }
                        if (dVar.a()) {
                            bArr4 = com.alipay.sdk.encrypt.b.b(bArr4);
                        }
                        str3 = new String(bArr4);
                    } else {
                        str3 = null;
                    }
                    try {
                        byteArrayInputStream.close();
                    } catch (Exception unused) {
                    }
                } catch (Exception e2) {
                    e = e2;
                    com.alipay.sdk.util.c.a(e);
                    if (byteArrayInputStream != null) {
                        try {
                            byteArrayInputStream.close();
                        } catch (Exception unused2) {
                        }
                    }
                    str3 = null;
                    if (str2 == null) {
                    }
                    return new b(str2, str3);
                }
            } catch (Throwable th) {
                th = th;
                byteArrayInputStream2 = byteArrayInputStream;
                if (byteArrayInputStream2 != null) {
                    try {
                        byteArrayInputStream2.close();
                    } catch (Exception unused3) {
                    }
                }
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            byteArrayInputStream = null;
            str2 = null;
        } catch (Throwable th2) {
            th = th2;
        }
        if (str2 == null || str3 != null) {
            return new b(str2, str3);
        }
        return null;
    }

    private static byte[] a(String str, String str2) {
        return com.alipay.sdk.encrypt.d.a(str, str2);
    }

    private static byte[] a(String str, byte[] bArr, String str2) {
        return com.alipay.sdk.encrypt.e.a(str, bArr, str2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0050, code lost:
    
        if (r2 == null) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0056 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static byte[] a(byte[]... r7) {
        /*
            r0 = 0
            if (r7 == 0) goto L5f
            int r1 = r7.length
            if (r1 != 0) goto L7
            goto L5f
        L7:
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L45
            r1.<init>()     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L45
            java.io.DataOutputStream r2 = new java.io.DataOutputStream     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3f
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L3c java.lang.Exception -> L3f
            int r3 = r7.length     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2c
            r4 = 0
        L13:
            if (r4 >= r3) goto L2e
            r5 = r7[r4]     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2c
            int r6 = r5.length     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2c
            java.lang.String r6 = a(r6)     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2c
            byte[] r6 = r6.getBytes()     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2c
            r2.write(r6)     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2c
            r2.write(r5)     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2c
            int r4 = r4 + 1
            goto L13
        L29:
            r7 = move-exception
        L2a:
            r0 = r1
            goto L54
        L2c:
            r7 = move-exception
            goto L48
        L2e:
            r2.flush()     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2c
            byte[] r0 = r1.toByteArray()     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2c
            r1.close()     // Catch: java.lang.Exception -> L38
        L38:
            r2.close()     // Catch: java.lang.Exception -> L53
            goto L53
        L3c:
            r7 = move-exception
            r2 = r0
            goto L2a
        L3f:
            r7 = move-exception
            r2 = r0
            goto L48
        L42:
            r7 = move-exception
            r2 = r0
            goto L54
        L45:
            r7 = move-exception
            r1 = r0
            r2 = r1
        L48:
            com.alipay.sdk.util.c.a(r7)     // Catch: java.lang.Throwable -> L29
            if (r1 == 0) goto L50
            r1.close()     // Catch: java.lang.Exception -> L50
        L50:
            if (r2 == 0) goto L53
            goto L38
        L53:
            return r0
        L54:
            if (r0 == 0) goto L59
            r0.close()     // Catch: java.lang.Exception -> L59
        L59:
            if (r2 == 0) goto L5e
            r2.close()     // Catch: java.lang.Exception -> L5e
        L5e:
            throw r7
        L5f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.packet.c.a(byte[][]):byte[]");
    }

    private static String a(int i) {
        return String.format(Locale.getDefault(), "%05d", Integer.valueOf(i));
    }

    private static int a(String str) {
        return Integer.parseInt(str);
    }
}
