package com.xiaomi.onetrack.d;

import android.os.Build;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.util.p;
import ijiami_1011.s.s.s;
import java.security.KeyFactory;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;
import kotlin.io.encoding.Base64;
import okio.Utf8;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class e {
    private static final String b = s.d(new byte[]{98, Ascii.SYN, 4, 48, 77, 12, 13, Ascii.SYN}, "0eee9e");

    /* renamed from: a, reason: collision with root package name */
    public static final String f11956a = s.d(new byte[]{120, 40, 34, 84, 47, 117, 81, 34, 113, 99, 70, 33, 102, 40, 7, 1, 38, 101, 36, 39, 115, 97, 98, 39, 116, 85, 34, 124, 35, 112, 34, 39, 91, 97, 124, 36, 82, 48, 38, 91, 42, 4, 19, 84, 10, 88, 5, 33, Ascii.RS, 13, 42, 72, 56, 78, 81, 8, 97, 106, 99, 95, 89, 8, Utf8.REPLACEMENT_BYTE, 107, 111, 2, 8, 7, 101, 101, 65, 73, 87, 8, 36, 91, 13, 80, Ascii.DC4, 3, 2, 74, 66, 52, 87, 54, 48, 107, 37, 86, 82, Ascii.NAK, 122, 95, 85, Ascii.US, 118, 46, 4, 69, 80, 120, 17, 51, 92, 92, 81, 94, 118, 4, 38, 107, Ascii.SYN, 86, 51, 47, 90, 72, 123, 95, 70, 10, 42, 75, 13, 97, 80, 52, 83, Base64.padSymbol, SignedBytes.MAX_POWER_OF_TWO, 33, 65, 14, 47, 72, Ascii.DC4, 98, 51, 81, 117, 82, 116, 9, 4, 44, 39, 102, 15, 110, 89, Base64.padSymbol, 102, 88, 122, Ascii.SYN, 71, 19, 85, 71, 12, 102, 7, Ascii.US, 65, 69, 14, 33, 123, 55, 81, Ascii.EM, Ascii.SYN, 67, 2, 12, 125, 84, 100, 84, 86, 47, 47, 112, 85, 125, 47, 6, 69, 113, 110, 36, 115, 48, 104, 11, Ascii.DC4, Byte.MAX_VALUE, 17, 2, 106, 118, 88, 35, 95, 54, 55, 90, 43, 83, Ascii.SYN, 40, 69, 121, 115, 39, 100, 32, 39, Utf8.REPLACEMENT_BYTE}, "5ae2b4");
    private static final String c = s.d(new byte[]{98, 55, 118, 75, 116, 119, 35, 74, 98, 123, 116, 53, 1, 52, 86, 0, 85, 93, 15, 2}, "0d7d14");
    private static final String d = s.d(new byte[]{116, 113}, "62af67");
    private static final String e = s.d(new byte[]{49, 97, 37}, "c2dd31");

    private static RSAPublicKey a(String str) {
        return (RSAPublicKey) (Build.VERSION.SDK_INT >= 28 ? KeyFactory.getInstance(e) : KeyFactory.getInstance(e, d)).generatePublic(new X509EncodedKeySpec(c.a(str)));
    }

    private static RSAPublicKey b(byte[] bArr) {
        return (RSAPublicKey) KeyFactory.getInstance(e).generatePublic(new X509EncodedKeySpec(bArr));
    }

    public static byte[] a(byte[] bArr) {
        try {
            RSAPublicKey a2 = a(f11956a);
            Cipher cipher = Cipher.getInstance(c, d);
            cipher.init(1, a2);
            return cipher.doFinal(bArr);
        } catch (Exception e2) {
            p.b(p.a(b), s.d(new byte[]{99, 65, 3, 101, 70, 8, 13, Ascii.SYN, Ascii.DC2, 85, 89, 5, 67, 75, Ascii.DC2, 68, Ascii.DC2, 4, Ascii.EM, 6, 87, SignedBytes.MAX_POWER_OF_TWO, 67, 15, 94, 92, 88}, "12b02a"), e2);
            return null;
        }
    }

    public static byte[] a(byte[] bArr, byte[] bArr2) {
        try {
            RSAPublicKey b2 = b(bArr);
            Cipher cipher = Cipher.getInstance(c);
            cipher.init(1, b2);
            return cipher.doFinal(bArr2);
        } catch (Exception e2) {
            p.b(b, s.d(new byte[]{100, 17, 85, 55, 66, 11, 13, 69, 87, 94, 84, Ascii.DC4, 79, Ascii.DC2, SignedBytes.MAX_POWER_OF_TWO, 66, 83, 26, 2, 0, 66, 68, 94, 9, 88, 88}, "6b4b6b"), e2);
            return null;
        }
    }
}
