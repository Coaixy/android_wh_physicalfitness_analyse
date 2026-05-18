package com.umeng.socialize.utils;

import android.text.TextUtils;
import android.util.Base64;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class UMAuthUtils {
    public static String decrypt(String str, String str2) throws Exception {
        int i;
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            return "";
        }
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        byte[] bytes = str2.getBytes();
        if (bytes.length < 16) {
            bytes = new byte[16];
            Arrays.fill(bytes, (byte) 1);
            System.arraycopy(bytes, 0, str2.getBytes(), 0, str2.length());
            i = 16;
        } else {
            i = 32;
            if (bytes.length <= 32) {
                i = bytes.length % 8 != 0 ? bytes.length - (bytes.length % 8) : bytes.length;
            }
        }
        cipher.init(2, new SecretKeySpec(bytes, 0, i, "AES"), new IvParameterSpec(Arrays.copyOfRange(bytes, 0, 16)));
        return new String(cipher.doFinal(Base64.decode(str, 0)));
    }

    public static String encrypt(String str, String str2) throws Exception {
        int i;
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            return "";
        }
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        byte[] bytes = str2.getBytes();
        if (bytes.length < 16) {
            bytes = new byte[16];
            Arrays.fill(bytes, (byte) 1);
            System.arraycopy(bytes, 0, str2.getBytes(), 0, str2.length());
            i = 16;
        } else {
            i = 32;
            if (bytes.length <= 32) {
                i = bytes.length % 8 != 0 ? bytes.length - (bytes.length % 8) : bytes.length;
            }
        }
        cipher.init(1, new SecretKeySpec(bytes, 0, i, "AES"), new IvParameterSpec(Arrays.copyOfRange(bytes, 0, 16)));
        return Base64.encodeToString(cipher.doFinal(str.getBytes()), 0);
    }
}
