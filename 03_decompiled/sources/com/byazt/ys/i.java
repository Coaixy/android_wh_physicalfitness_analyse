package com.byazt.ys;

import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

@com.byazt.od.st(st = {0, 1, 999, 171})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class i {
    public static final MessageDigest ix = st();
    public static final Charset st = Charset.forName("UTF-8");
    public static final char[] l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    private i() {
    }

    private static MessageDigest st() {
        try {
            return MessageDigest.getInstance("md5");
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    public static String st(String str) {
        byte[] digest;
        MessageDigest messageDigest = ix;
        if (str == null) {
            return "";
        }
        byte[] bytes = str.getBytes(st);
        synchronized (i.class) {
            digest = messageDigest.digest(bytes);
        }
        return st(digest);
    }

    public static String st(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        char[] cArr = new char[bArr.length << 1];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            char[] cArr2 = l;
            cArr[i] = cArr2[(b & 240) >> 4];
            i += 2;
            cArr[i2] = cArr2[b & 15];
        }
        return new String(cArr);
    }
}
