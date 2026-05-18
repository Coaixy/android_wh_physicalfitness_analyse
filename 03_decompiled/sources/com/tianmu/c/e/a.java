package com.tianmu.c.e;

import android.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a {
    private static String a(String str) {
        if (str == null) {
            return null;
        }
        while (str.length() % 16 != 0) {
            str = str + "\n";
        }
        return str;
    }

    public static String b(String str, String str2) {
        try {
            String a2 = a(str);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
            cipher.init(1, new SecretKeySpec(str2.getBytes(), "AES"), new IvParameterSpec(str2.getBytes(), 0, 16));
            return Base64.encodeToString(cipher.doFinal(a2.getBytes("UTF-8")), 2);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String c(String str, String str2) {
        try {
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            cipher.init(1, new SecretKeySpec(str2.getBytes(), "AES"));
            return Base64.encodeToString(cipher.doFinal(str.getBytes()), 2);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String d(String str, String str2) {
        SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(), "AES/CBC/PKCS5PADDING");
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(2, secretKeySpec);
        return new String(cipher.doFinal(Base64.decode(str, 2)), "UTF-8");
    }

    public static String a(String str, String str2) {
        try {
            String a2 = a(str);
            byte[] bytes = str2.getBytes("UTF-8");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
            cipher.init(2, new SecretKeySpec(bytes, "AES"), new IvParameterSpec(bytes, 0, 16));
            return new String(cipher.doFinal(Base64.decode(a2, 2)), "UTF-8").trim();
        } catch (Exception unused) {
            return null;
        }
    }
}
