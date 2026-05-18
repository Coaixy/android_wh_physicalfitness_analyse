package com.xiaomi.onetrack.d;

import com.fasterxml.jackson.core.JsonPointer;
import com.google.common.base.Ascii;
import com.xiaomi.onetrack.util.p;
import ijiami_1011.s.s.s;
import java.io.UnsupportedEncodingException;
import kotlin.io.encoding.Base64;
import okio.Utf8;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static final String f11954a = s.d(new byte[]{114, 2, Ascii.NAK, 1, 87, 5, 52, 17, 91, 92}, "0cfda1");
    private static char[] b = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', JsonPointer.SEPARATOR};
    private static byte[] c = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, Utf8.REPLACEMENT_BYTE, 52, 53, 54, 55, 56, 57, 58, 59, 60, Base64.padSymbol, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, Ascii.DC2, 19, Ascii.DC4, Ascii.NAK, Ascii.SYN, Ascii.ETB, Ascii.CAN, Ascii.EM, -1, -1, -1, -1, -1, -1, 26, Ascii.ESC, Ascii.FS, Ascii.GS, Ascii.RS, Ascii.US, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1};

    public static String a(byte[] bArr) {
        String d;
        StringBuffer stringBuffer = new StringBuffer();
        int length = bArr.length;
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            byte b2 = bArr[i];
            int i3 = b2 & 255;
            if (i2 == length) {
                stringBuffer.append(b[i3 >>> 2]);
                stringBuffer.append(b[(b2 & 3) << 4]);
                d = s.d(new byte[]{10, 15}, "72278c");
            } else {
                int i4 = i + 2;
                byte b3 = bArr[i2];
                if (i4 == length) {
                    stringBuffer.append(b[i3 >>> 2]);
                    stringBuffer.append(b[((b2 & 3) << 4) | ((b3 & 240) >>> 4)]);
                    stringBuffer.append(b[(b3 & 15) << 2]);
                    d = s.d(new byte[]{9}, "442541");
                } else {
                    i += 3;
                    byte b4 = bArr[i4];
                    stringBuffer.append(b[i3 >>> 2]);
                    stringBuffer.append(b[((b2 & 3) << 4) | ((b3 & 240) >>> 4)]);
                    stringBuffer.append(b[((b3 & 15) << 2) | ((b4 & 192) >>> 6)]);
                    stringBuffer.append(b[b4 & Utf8.REPLACEMENT_BYTE]);
                }
            }
            stringBuffer.append(d);
            break;
        }
        return stringBuffer.toString();
    }

    private static byte[] b(String str) {
        String str2;
        String str3;
        int i;
        byte b2;
        int i2;
        byte b3;
        int i3;
        byte b4;
        int i4;
        byte b5;
        StringBuffer stringBuffer = new StringBuffer();
        byte[] bytes = str.getBytes(s.d(new byte[]{101, 53, 72, 35, 101, 118, 40, 44}, "0feb65"));
        int length = bytes.length;
        int i5 = 0;
        loop0: while (i5 < length) {
            while (true) {
                i = i5 + 1;
                b2 = c[bytes[i5]];
                if (i >= length || b2 != -1) {
                    break;
                }
                i5 = i;
            }
            if (b2 == -1) {
                break;
            }
            while (true) {
                i2 = i + 1;
                b3 = c[bytes[i]];
                if (i2 >= length || b3 != -1) {
                    break;
                }
                i = i2;
            }
            if (b3 == -1) {
                break;
            }
            stringBuffer.append((char) ((b2 << 2) | ((b3 & 48) >>> 4)));
            while (true) {
                i3 = i2 + 1;
                byte b6 = bytes[i2];
                if (b6 == 61) {
                    str2 = stringBuffer.toString();
                    str3 = s.d(new byte[]{11, 68, 87, 0, 89, 80, 88, 72, 3}, "b788ae");
                    break loop0;
                }
                b4 = c[b6];
                if (i3 >= length || b4 != -1) {
                    break;
                }
                i2 = i3;
            }
            if (b4 == -1) {
                break;
            }
            stringBuffer.append((char) (((b3 & 15) << 4) | ((b4 & 60) >>> 2)));
            while (true) {
                i4 = i3 + 1;
                byte b7 = bytes[i3];
                if (b7 == 61) {
                    str2 = stringBuffer.toString();
                    str3 = s.d(new byte[]{92, 70, 10, 91, 93, 80, 88, 72, 3}, "55ecee");
                    break loop0;
                }
                b5 = c[b7];
                if (i4 >= length || b5 != -1) {
                    break;
                }
                i3 = i4;
            }
            if (b5 == -1) {
                break;
            }
            stringBuffer.append((char) (b5 | ((b4 & 3) << 6)));
            i5 = i4;
        }
        str2 = stringBuffer.toString();
        str3 = s.d(new byte[]{12, 66, 88, 10, 8, 83, 88, 72, 3}, "e1720f");
        return str2.getBytes(str3);
    }

    public static byte[] a() {
        return new byte[]{84, 123, 100, 101, 118, 33, 80, 100, 101, 116, 116, 37, 94, 52, 77, 73};
    }

    public static byte[] a(String str) {
        try {
            return b(str);
        } catch (UnsupportedEncodingException e) {
            p.b(p.a(f11954a), s.d(new byte[]{87, 82, 90, 86, 1, 87, 65, 0}, "3799e2"), e);
            return new byte[0];
        }
    }
}
