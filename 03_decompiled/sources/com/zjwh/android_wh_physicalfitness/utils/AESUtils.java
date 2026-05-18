package com.zjwh.android_wh_physicalfitness.utils;

import Decoder.BASE64Decoder;
import Decoder.BASE64Encoder;
import com.igexin.push.g.s;
import java.nio.charset.StandardCharsets;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class AESUtils {
    private static AESUtils instance;
    private String sKey = "smkldospdosldaaa";

    public static AESUtils getInstance() {
        if (instance == null) {
            instance = new AESUtils();
        }
        return instance;
    }

    public String decrypt(String sSrc) throws Exception {
        try {
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(2, new SecretKeySpec(this.sKey.getBytes(), "AES"));
            return new String(cipher.doFinal(new BASE64Decoder().decodeBuffer(sSrc)));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public String encrypt(String sSrc) throws Exception {
        try {
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(1, new SecretKeySpec(this.sKey.getBytes(), "AES"));
            return new BASE64Encoder().encode(cipher.doFinal(sSrc.getBytes(s.b)));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public String encryptCbc(String sSrc, String sKey) throws Exception {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(1, new SecretKeySpec(sKey.getBytes(), "AES"), new IvParameterSpec("0123456789abcdef".getBytes()));
            return new BASE64Encoder().encode(cipher.doFinal(sSrc.getBytes(StandardCharsets.UTF_8)));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public String encrypt(String sSrc, String sKey) throws Exception {
        try {
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(1, new SecretKeySpec(sKey.getBytes(), "AES"));
            return new BASE64Encoder().encode(cipher.doFinal(sSrc.getBytes(s.b)));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public String decrypt(String sSrc, String sKey) throws Exception {
        try {
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(2, new SecretKeySpec(sKey.getBytes(), "AES"));
            return new String(cipher.doFinal(new BASE64Decoder().decodeBuffer(sSrc)));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
