package com.xiaomi.onetrack.d;

import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.util.p;
import ijiami_1011.s.s.s;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private static final String f11955a = s.d(new byte[]{114, 81, 1, 82, 70, 77, 52, 17, 91, 92}, "68f759");
    private static final char[] b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    private static final char[] c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public static String a(byte[] bArr, boolean z) {
        return new String(a(bArr, z ? b : c));
    }

    public static String b(byte[] bArr) {
        return a(a(bArr), true);
    }

    public static String c(String str) {
        return a(b(str), true);
    }

    public static String d(String str) {
        return a(g(str), true);
    }

    public static String e(String str) {
        return a(f(str), true);
    }

    public static byte[] f(String str) {
        return c(a(str, s.d(new byte[]{54, 50, 39, 76, 14}, "cfaa63")));
    }

    public static byte[] g(String str) {
        return c().digest(a(str, s.d(new byte[]{51, 97, 117, Ascii.DC4, 0}, "f53981")));
    }

    public static String h(String str) {
        return TextUtils.isEmpty(str) ? "" : e(str.getBytes());
    }

    private static MessageDigest a() {
        return a(s.d(new byte[]{44, 125, 1}, "a94e55"));
    }

    private static MessageDigest b() {
        return a(s.d(new byte[]{96, 124, 120, Ascii.NAK, 4, 80, 87}, "34986e"));
    }

    private static MessageDigest c() {
        return a(s.d(new byte[]{97, Byte.MAX_VALUE, 119, 84}, "276e63"));
    }

    public static String d(byte[] bArr) {
        return a(c(bArr), true);
    }

    public static String e(byte[] bArr) {
        String format;
        if (bArr != null) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(s.d(new byte[]{43, 125, 12}, "f99fd1"));
                messageDigest.update(bArr);
                format = String.format(s.d(new byte[]{SignedBytes.MAX_POWER_OF_TWO, 84, 65, 7, 0, 86, 57}, "eee73d"), new BigInteger(1, messageDigest.digest()));
            } catch (Exception e) {
                p.b(f11955a, s.d(new byte[]{87, 3, 68, 121, 32, 7, 65, 0, 74, 83, 82, Ascii.SYN, 68, 15, 95, 90, 94, Ascii.DC2}, "0f04d2") + e);
            }
            return format.toLowerCase();
        }
        format = "";
        return format.toLowerCase();
    }

    public static MessageDigest a(String str) {
        try {
            return MessageDigest.getInstance(str);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public static byte[] b(String str) {
        return a(a(str, s.d(new byte[]{54, 53, 118, 26, 91}, "ca07cc")));
    }

    public static byte[] c(byte[] bArr) {
        return b().digest(bArr);
    }

    private static byte[] a(String str, String str2) {
        if (str == null) {
            return null;
        }
        try {
            return str.getBytes(str2);
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    public static byte[] a(byte[] bArr) {
        return a().digest(bArr);
    }

    private static char[] a(byte[] bArr, char[] cArr) {
        char[] cArr2 = new char[bArr.length << 1];
        int i = 0;
        for (byte b2 : bArr) {
            int i2 = i + 1;
            cArr2[i] = cArr[(b2 & 240) >>> 4];
            i += 2;
            cArr2[i2] = cArr[b2 & 15];
        }
        return cArr2;
    }
}
