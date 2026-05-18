package com.tencent.smtt.utils;

import java.io.InputStream;
import java.security.MessageDigest;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class Md5Utils {
    /* JADX WARN: Removed duplicated region for block: B:24:0x0054 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0049 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x003e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String getMD5(java.io.File r5) {
        /*
            r0 = 0
            java.lang.String r1 = "MD5"
            java.security.MessageDigest r1 = java.security.MessageDigest.getInstance(r1)     // Catch: java.lang.Throwable -> L8 java.io.IOException -> La java.io.FileNotFoundException -> Lc java.security.NoSuchAlgorithmException -> Le
            goto L13
        L8:
            r5 = move-exception
            goto L3c
        La:
            r2 = r0
            goto L47
        Lc:
            r2 = r0
            goto L52
        Le:
            r1 = move-exception
            r1.printStackTrace()     // Catch: java.lang.Throwable -> L8 java.io.IOException -> La java.io.FileNotFoundException -> Lc
            r1 = r0
        L13:
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L8 java.io.IOException -> La java.io.FileNotFoundException -> Lc
            r2.<init>(r5)     // Catch: java.lang.Throwable -> L8 java.io.IOException -> La java.io.FileNotFoundException -> Lc
            r5 = 8192(0x2000, float:1.148E-41)
            byte[] r5 = new byte[r5]     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L47 java.io.FileNotFoundException -> L52
        L1c:
            int r3 = r2.read(r5)     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L47 java.io.FileNotFoundException -> L52
            r4 = -1
            if (r3 == r4) goto L2b
            r4 = 0
            r1.update(r5, r4, r3)     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L47 java.io.FileNotFoundException -> L52
            goto L1c
        L28:
            r5 = move-exception
            r0 = r2
            goto L3c
        L2b:
            byte[] r5 = r1.digest()     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L47 java.io.FileNotFoundException -> L52
            java.lang.String r5 = com.tencent.smtt.utils.ByteUtils.a(r5)     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L47 java.io.FileNotFoundException -> L52
            r2.close()     // Catch: java.io.IOException -> L37
            goto L3b
        L37:
            r0 = move-exception
            r0.printStackTrace()
        L3b:
            return r5
        L3c:
            if (r0 == 0) goto L46
            r0.close()     // Catch: java.io.IOException -> L42
            goto L46
        L42:
            r0 = move-exception
            r0.printStackTrace()
        L46:
            throw r5
        L47:
            if (r2 == 0) goto L51
            r2.close()     // Catch: java.io.IOException -> L4d
            goto L51
        L4d:
            r5 = move-exception
            r5.printStackTrace()
        L51:
            return r0
        L52:
            if (r2 == 0) goto L5c
            r2.close()     // Catch: java.io.IOException -> L58
            goto L5c
        L58:
            r5 = move-exception
            r5.printStackTrace()
        L5c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.Md5Utils.getMD5(java.io.File):java.lang.String");
    }

    public static String getMD5(String str) {
        if (str == null) {
            return null;
        }
        try {
            byte[] bytes = str.getBytes();
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bytes);
            return ByteUtils.a(messageDigest.digest());
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] getMD5(InputStream inputStream) {
        if (inputStream != null) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                if (messageDigest == null) {
                    return null;
                }
                byte[] bArr = new byte[8192];
                while (true) {
                    int read = inputStream.read(bArr);
                    if (read == -1) {
                        return messageDigest.digest();
                    }
                    messageDigest.update(bArr, 0, read);
                }
            } catch (Throwable unused) {
                return null;
            }
        } else {
            return null;
        }
    }

    public static byte[] getMD5(byte[] bArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bArr);
            return messageDigest.digest();
        } catch (Exception unused) {
            return null;
        }
    }
}
