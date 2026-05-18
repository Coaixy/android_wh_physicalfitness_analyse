package com.tianmu.apilib.utils;

import com.tianmu.nis.sdkwrapper.Utils;
import java.security.Key;
import java.security.PublicKey;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c {
    public static String a(String str) {
        Object[] objArr = new Object[4];
        objArr[1] = str;
        objArr[2] = 16;
        objArr[3] = 1774515193267L;
        return (String) Utils.rL(objArr);
    }

    private static PublicKey b(String str) {
        Object[] objArr = new Object[4];
        objArr[1] = str;
        objArr[2] = 18;
        objArr[3] = 1774515193269L;
        return (PublicKey) Utils.rL(objArr);
    }

    private static String a(byte[] bArr, Key key, int i) {
        Object[] objArr = new Object[6];
        objArr[1] = bArr;
        objArr[2] = key;
        objArr[3] = Integer.valueOf(i);
        objArr[4] = 17;
        objArr[5] = 1774515193268L;
        return (String) Utils.rL(objArr);
    }
}
