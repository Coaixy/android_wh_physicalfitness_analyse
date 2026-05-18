package com.byazt.k;

import android.text.TextUtils;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

@com.byazt.od.st(st = {0, 1, 44, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static final MessageDigest st = st();
    public static final char[] ix = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    private ix() {
    }

    private static MessageDigest st() {
        try {
            return MessageDigest.getInstance("md5");
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    public static boolean st(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.equalsIgnoreCase(str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0067 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String st(java.io.File r8) {
        /*
            r0 = 0
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L55
            r1.<init>(r8)     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L55
            java.security.DigestInputStream r8 = new java.security.DigestInputStream     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L55
            java.security.MessageDigest r2 = com.byazt.k.ix.st     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L55
            r8.<init>(r1, r2)     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L55
            r1 = 8192(0x2000, float:1.148E-41)
            byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
        L11:
            int r2 = r8.read(r1)     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            r3 = -1
            if (r2 != r3) goto L11
            java.security.MessageDigest r1 = r8.getMessageDigest()     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            byte[] r1 = r1.digest()     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            r2.<init>()     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            int r3 = r1.length     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            r4 = 0
        L27:
            if (r4 >= r3) goto L43
            r5 = r1[r4]     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            java.lang.String r6 = "%02x"
            java.lang.Byte r5 = java.lang.Byte.valueOf(r5)     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            java.lang.Object[] r5 = new java.lang.Object[]{r5}     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            java.lang.String r5 = java.lang.String.format(r6, r5)     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            r2.append(r5)     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            int r4 = r4 + 1
            goto L27
        L3f:
            r0 = move-exception
            goto L65
        L41:
            r1 = move-exception
            goto L57
        L43:
            java.lang.String r0 = r2.toString()     // Catch: java.lang.Throwable -> L3f java.lang.Exception -> L41
            r8.close()     // Catch: java.lang.Exception -> L4b
            goto L4f
        L4b:
            r8 = move-exception
            com.byazt.hd.ax.st(r8)
        L4f:
            return r0
        L50:
            r8 = move-exception
            r7 = r0
            r0 = r8
            r8 = r7
            goto L65
        L55:
            r1 = move-exception
            r8 = r0
        L57:
            r1.getMessage()     // Catch: java.lang.Throwable -> L3f
            if (r8 == 0) goto L64
            r8.close()     // Catch: java.lang.Exception -> L60
            goto L64
        L60:
            r8 = move-exception
            com.byazt.hd.ax.st(r8)
        L64:
            return r0
        L65:
            if (r8 == 0) goto L6f
            r8.close()     // Catch: java.lang.Exception -> L6b
            goto L6f
        L6b:
            r8 = move-exception
            com.byazt.hd.ax.st(r8)
        L6f:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.k.ix.st(java.io.File):java.lang.String");
    }

    public static String st(String str) {
        byte[] digest;
        MessageDigest messageDigest = st;
        if (messageDigest != null && !TextUtils.isEmpty(str)) {
            byte[] bytes = str.getBytes(Charset.forName("UTF-8"));
            synchronized (ix.class) {
                digest = messageDigest.digest(bytes);
            }
            return st(digest);
        }
        return "";
    }

    public static String st(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        char[] cArr = new char[bArr.length << 1];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            char[] cArr2 = ix;
            cArr[i] = cArr2[(b & 240) >> 4];
            i += 2;
            cArr[i2] = cArr2[b & 15];
        }
        return new String(cArr);
    }
}
