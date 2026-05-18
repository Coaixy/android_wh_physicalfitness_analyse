package com.alipay.sdk.encrypt;

import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private static final String f2378a = "RSA";

    /* JADX WARN: Removed duplicated region for block: B:33:0x0056 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] a(java.lang.String r5, java.lang.String r6) {
        /*
            r0 = 0
            java.lang.String r1 = "RSA"
            java.security.PublicKey r6 = b(r1, r6)     // Catch: java.lang.Throwable -> L47 java.lang.Exception -> L49
            java.lang.String r1 = "RSA/ECB/PKCS1Padding"
            javax.crypto.Cipher r1 = javax.crypto.Cipher.getInstance(r1)     // Catch: java.lang.Throwable -> L47 java.lang.Exception -> L49
            r2 = 1
            r1.init(r2, r6)     // Catch: java.lang.Throwable -> L47 java.lang.Exception -> L49
            java.lang.String r6 = "UTF-8"
            byte[] r5 = r5.getBytes(r6)     // Catch: java.lang.Throwable -> L47 java.lang.Exception -> L49
            int r6 = r1.getBlockSize()     // Catch: java.lang.Throwable -> L47 java.lang.Exception -> L49
            java.io.ByteArrayOutputStream r2 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L47 java.lang.Exception -> L49
            r2.<init>()     // Catch: java.lang.Throwable -> L47 java.lang.Exception -> L49
            r3 = 0
        L21:
            int r4 = r5.length     // Catch: java.lang.Throwable -> L2b java.lang.Exception -> L2e
            if (r3 >= r4) goto L3a
            int r4 = r5.length     // Catch: java.lang.Throwable -> L2b java.lang.Exception -> L2e
            int r4 = r4 - r3
            if (r4 >= r6) goto L30
            int r4 = r5.length     // Catch: java.lang.Throwable -> L2b java.lang.Exception -> L2e
            int r4 = r4 - r3
            goto L31
        L2b:
            r5 = move-exception
            r0 = r2
            goto L54
        L2e:
            r5 = move-exception
            goto L4b
        L30:
            r4 = r6
        L31:
            byte[] r4 = r1.doFinal(r5, r3, r4)     // Catch: java.lang.Throwable -> L2b java.lang.Exception -> L2e
            r2.write(r4)     // Catch: java.lang.Throwable -> L2b java.lang.Exception -> L2e
            int r3 = r3 + r6
            goto L21
        L3a:
            byte[] r0 = r2.toByteArray()     // Catch: java.lang.Throwable -> L2b java.lang.Exception -> L2e
            r2.close()     // Catch: java.io.IOException -> L42
            goto L53
        L42:
            r5 = move-exception
            com.alipay.sdk.util.c.a(r5)
            goto L53
        L47:
            r5 = move-exception
            goto L54
        L49:
            r5 = move-exception
            r2 = r0
        L4b:
            com.alipay.sdk.util.c.a(r5)     // Catch: java.lang.Throwable -> L2b
            if (r2 == 0) goto L53
            r2.close()     // Catch: java.io.IOException -> L42
        L53:
            return r0
        L54:
            if (r0 == 0) goto L5e
            r0.close()     // Catch: java.io.IOException -> L5a
            goto L5e
        L5a:
            r6 = move-exception
            com.alipay.sdk.util.c.a(r6)
        L5e:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.encrypt.d.a(java.lang.String, java.lang.String):byte[]");
    }

    private static PublicKey b(String str, String str2) throws NoSuchAlgorithmException, Exception {
        return KeyFactory.getInstance(str).generatePublic(new X509EncodedKeySpec(a.a(str2)));
    }
}
