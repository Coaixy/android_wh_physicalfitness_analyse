package com.tianmu.biz.utils;

import java.security.SecureRandom;
import java.util.UUID;
import javax.crypto.KeyGenerator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class f1 {
    public static String a() {
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
            keyGenerator.init(128, SecureRandom.getInstance("SHA1PRNG"));
            return a(keyGenerator.generateKey().getEncoded());
        } catch (Exception unused) {
            return a(32);
        }
    }

    public static String a(int i) {
        String replace = UUID.randomUUID().toString().replace("-", "");
        if (i < 0) {
            i = 0;
        } else if (i > replace.length()) {
            i = replace.length();
        }
        return replace.substring(0, i);
    }

    private static String a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            sb.append(String.format("%02x", Byte.valueOf(b)));
        }
        return sb.toString();
    }
}
