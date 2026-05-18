package com.cdo.oaps.ad;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class h {
    private static MessageDigest a() {
        return a("MD5");
    }

    public static String b(byte[] bArr) {
        return new String(g.a(a(bArr)));
    }

    public static String c(String str) {
        return new String(g.a(b(str)));
    }

    public static String d(byte[] bArr) {
        return new String(g.a(c(bArr)));
    }

    public static String e(String str) {
        return new String(g.a(d(str)));
    }

    public static MessageDigest a(String str) {
        try {
            return MessageDigest.getInstance(str);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    private static MessageDigest b() {
        return a("SHA");
    }

    public static byte[] c(byte[] bArr) {
        return b().digest(bArr);
    }

    public static byte[] d(String str) {
        return c(str.getBytes());
    }

    public static byte[] a(byte[] bArr) {
        return a().digest(bArr);
    }

    public static byte[] b(String str) {
        return a(str.getBytes());
    }
}
