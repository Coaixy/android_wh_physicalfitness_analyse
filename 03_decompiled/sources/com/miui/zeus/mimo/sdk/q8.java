package com.miui.zeus.mimo.sdk;

import java.math.BigInteger;
import java.security.MessageDigest;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class q8 {
    public static String a(String str) {
        String str2 = "";
        if (str == null) {
            str = "";
        }
        byte[] bytes = str.getBytes();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(ijiami_1011.s.s.s.d(new byte[]{46, 32, 12}, "cd923a"));
            messageDigest.update(bytes);
            str2 = String.format(ijiami_1011.s.s.s.d(new byte[]{65, 84, 65, 3, 10, 83, 57}, "dee39a"), new BigInteger(1, messageDigest.digest()));
        } catch (Exception unused) {
        }
        return str2.toLowerCase();
    }
}
