package com.xiaomi.onetrack.d;

import android.util.Base64;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.util.m;
import com.xiaomi.onetrack.util.p;
import ijiami_1011.s.s.s;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static final String f11952a = s.d(new byte[]{119, 39, 54}, "6be640");
    private static final String b = s.d(new byte[]{113, 113, 103, Ascii.EM, 116, 37, 35, 74, 98, 123, 116, 53, 5, 100, 85, 82, 85, 15, 15, 2}, "04461f");
    private static final String c = s.d(new byte[]{116, 125, 103}, "584094");
    private static KeyGenerator d;

    static {
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance(s.d(new byte[]{112, 116, 50}, "11a88e"));
            d = keyGenerator;
            keyGenerator.init(128);
        } catch (Exception e) {
            p.b(p.a(s.d(new byte[]{39, 125, 49}, "f8b073")), s.d(new byte[]{39, 4, Ascii.NAK, 99, Ascii.DC2, 95, 13, 69, 87}, "faf6f6"), e);
        }
    }

    public static String a(String str) {
        try {
            char[] charArray = (str + b.f11953a).toCharArray();
            for (int i = 0; i < charArray.length; i++) {
                for (int i2 = 0; i2 < charArray.length - 1; i2++) {
                    char c2 = charArray[i];
                    char c3 = charArray[i2];
                    if (c2 < c3) {
                        charArray[i] = c3;
                        charArray[i2] = c2;
                    }
                }
            }
            return d.h(new String(charArray));
        } catch (Exception unused) {
            p.b(f11952a, s.d(new byte[]{92, 87, 2, 90, 80, 92, 39, Ascii.ETB, 93, 93, 100, 7, 85, 77, 65}, "99a549") + "");
            return "";
        }
    }

    public static String b(String str, String str2) {
        return Base64.encodeToString(e(str, str2), 10);
    }

    public static String c(String str, String str2) {
        return new String(a(c(str), str2));
    }

    public static String d(String str, String str2) {
        return new String(a(Base64.decode(str, 10), str2));
    }

    private static byte[] e(String str, String str2) {
        return a(str.getBytes(), str2.getBytes());
    }

    public static String a(String str, String str2) {
        return m.a(e(str, str2));
    }

    private static byte[] b(String str) {
        if (str != null) {
            return str.getBytes();
        }
        return null;
    }

    private static byte[] c(String str) {
        if (str == null || str.length() < 1) {
            return null;
        }
        byte[] bArr = new byte[str.length() / 2];
        for (int i = 0; i < str.length() / 2; i++) {
            int i2 = i * 2;
            int i3 = i2 + 1;
            bArr[i] = (byte) ((Integer.parseInt(str.substring(i2, i3), 16) * 16) + Integer.parseInt(str.substring(i3, i2 + 2), 16));
        }
        return bArr;
    }

    public static byte[] a() {
        return d.generateKey().getEncoded();
    }

    public static byte[] b(byte[] bArr, byte[] bArr2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, f11952a);
            Cipher cipher = Cipher.getInstance(b);
            cipher.init(2, secretKeySpec);
            return cipher.doFinal(bArr);
        } catch (Exception e) {
            String str = f11952a;
            p.b(str, s.d(new byte[]{0, 3, 82, SignedBytes.MAX_POWER_OF_TWO, 65, SignedBytes.MAX_POWER_OF_TWO, Ascii.NAK, 69, 87, 72, 84, 3, Ascii.DC4, Ascii.DC2, 88, 93, 86, 10}, "df1280"), e);
            p.b(str, s.d(new byte[]{82, 14, 93, Ascii.SYN, 7, 12, Ascii.NAK, 69, 94, 85, 89, 91}, "1a3bbb") + bArr.length + s.d(new byte[]{Ascii.CAN, Ascii.NAK, 73, 2, 17, 70, Ascii.SYN, 1, Ascii.DC2, 92, 82, 8, 9}, "459cb5") + bArr2.length);
            return null;
        }
    }

    private static byte[] a(byte[] bArr, String str) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(b(str), f11952a);
            Cipher cipher = Cipher.getInstance(b);
            cipher.init(2, secretKeySpec);
            return cipher.doFinal(bArr);
        } catch (Exception e) {
            p.b(p.a(f11952a), s.d(new byte[]{6, 92, 86, 74, Ascii.CAN, 65, Ascii.NAK, 69, 87, 72, 84, 3, Ascii.DC2, 77, 92, 87, 15, 11}, "b958a1"), e);
            return null;
        }
    }

    public static byte[] a(byte[] bArr, byte[] bArr2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, f11952a);
            Cipher cipher = Cipher.getInstance(b);
            cipher.init(1, secretKeySpec);
            return cipher.doFinal(bArr);
        } catch (Exception e) {
            p.b(p.a(f11952a), s.d(new byte[]{85, 12, 85, Ascii.DC4, Ascii.CAN, SignedBytes.MAX_POWER_OF_TWO, Ascii.NAK, 69, 87, 72, 84, 3, SignedBytes.MAX_POWER_OF_TWO, Ascii.SYN, 95, 9, 15, 10}, "0b6fa0"), e);
            return null;
        }
    }
}
