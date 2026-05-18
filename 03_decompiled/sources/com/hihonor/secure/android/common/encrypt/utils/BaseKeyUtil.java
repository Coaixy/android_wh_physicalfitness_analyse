package com.hihonor.secure.android.common.encrypt.utils;

import android.annotation.SuppressLint;
import com.hihonor.secure.android.common.encrypt.hash.PBKDF2;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class BaseKeyUtil {
    private static final int M = 16;
    private static final int N = 16;
    private static final int O = 10000;
    private static final String TAG = "BaseKeyUtil";

    private static int a(int i, int i2, int i3) {
        if (i2 < i) {
            i = i2;
        }
        return i3 < i ? i3 : i;
    }

    private static boolean e(byte[] bArr) {
        return bArr.length >= 16;
    }

    public static String exportHexRootKey(String str, String str2, String str3, byte[] bArr, int i, boolean z) {
        return HexUtil.byteArray2HexStr(exportRootKey(str, str2, str3, bArr, i, z));
    }

    @SuppressLint({"NewApi"})
    public static byte[] exportRootKey(String str, String str2, String str3, byte[] bArr, boolean z) {
        return exportRootKey(str, str2, str3, bArr, 16, z);
    }

    private static boolean a(int i) {
        return i >= 16;
    }

    @SuppressLint({"NewApi"})
    public static byte[] exportRootKey(String str, String str2, String str3, byte[] bArr, int i, boolean z) {
        byte[] hexStr2ByteArray = HexUtil.hexStr2ByteArray(str);
        byte[] hexStr2ByteArray2 = HexUtil.hexStr2ByteArray(str2);
        byte[] hexStr2ByteArray3 = HexUtil.hexStr2ByteArray(str3);
        int a2 = a(hexStr2ByteArray.length, hexStr2ByteArray2.length, hexStr2ByteArray3.length);
        if (!a(a2, bArr)) {
            throw new IllegalArgumentException("key length must be more than 128bit.");
        }
        char[] cArr = new char[a2];
        for (int i2 = 0; i2 < a2; i2++) {
            cArr[i2] = (char) ((hexStr2ByteArray[i2] ^ hexStr2ByteArray2[i2]) ^ hexStr2ByteArray3[i2]);
        }
        if (z) {
            b.d(TAG, "exportRootKey: sha256");
            return PBKDF2.pbkdf2SHA256(cArr, bArr, 10000, i * 8);
        }
        b.d(TAG, "exportRootKey: sha1");
        return PBKDF2.pbkdf2(cArr, bArr, 10000, i * 8);
    }

    private static boolean a(int i, byte[] bArr) {
        return a(i) & e(bArr);
    }

    public static byte[] exportRootKey(String str, String str2, String str3, String str4, int i, boolean z) {
        return exportRootKey(str, str2, str3, HexUtil.hexStr2ByteArray(str4), i, z);
    }
}
