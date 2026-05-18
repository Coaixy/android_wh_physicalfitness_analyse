package com.byazt.hd;

import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.Collections;

@com.byazt.od.st(st = {0, 1, 874, 98})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class v {
    public static final byte[] eb;
    public static final byte[] ix;
    public static final byte[] k;
    public static final byte[] l;
    public static final int mi;
    public static final byte[] re;
    public static final byte[] st;

    static {
        byte[] bArr = {-1, -40, -1};
        st = bArr;
        byte[] bArr2 = {-119, 80, 78, 71, 13, 10, 26, 10};
        ix = bArr2;
        byte[] bArr3 = {0, 0, 1, 0};
        l = bArr3;
        byte[] st2 = st("BM");
        k = st2;
        eb = st("GIF87a");
        re = st("GIF89a");
        mi = ((Integer) Collections.max(Arrays.asList(Integer.valueOf(bArr.length), Integer.valueOf(bArr2.length), Integer.valueOf(bArr3.length), Integer.valueOf(st2.length), 6))).intValue();
    }

    private static boolean eb(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = k;
        return length >= bArr2.length && st(bArr, bArr2);
    }

    private static boolean ix(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = st;
        return length >= bArr2.length && st(bArr, bArr2);
    }

    private static boolean k(byte[] bArr) {
        return (bArr.length >= 6 && st(bArr, eb)) || st(bArr, re);
    }

    private static boolean l(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = ix;
        return length >= bArr2.length && st(bArr, bArr2);
    }

    private static boolean re(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = l;
        return length >= bArr2.length && st(bArr, bArr2);
    }

    public static int st() {
        return mi;
    }

    public static final String st(byte[] bArr) {
        return ix(bArr) ? "jpeg" : l(bArr) ? "png" : k(bArr) ? "gif" : eb(bArr) ? "bmp" : re(bArr) ? "ico" : "other";
    }

    private static boolean st(byte[] bArr, byte[] bArr2) {
        return st(bArr, bArr2, 0);
    }

    private static boolean st(byte[] bArr, byte[] bArr2, int i) {
        if (bArr2.length + i > bArr.length) {
            return false;
        }
        for (int i2 = 0; i2 < bArr2.length; i2++) {
            if (bArr[i + i2] != bArr2[i2]) {
                return false;
            }
        }
        return true;
    }

    private static byte[] st(String str) {
        try {
            return str.getBytes("ASCII");
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("ASCII not found!", e);
        }
    }
}
