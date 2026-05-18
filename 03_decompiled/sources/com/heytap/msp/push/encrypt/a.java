package com.heytap.msp.push.encrypt;

import com.google.common.base.Ascii;
import java.math.BigInteger;
import kotlin.io.encoding.Base64;
import okio.Utf8;
import org.apache.commons.codec.binary.StringUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class a extends b {
    private static final int m = 6;
    private static final int n = 3;
    private static final int o = 4;
    private static final int s = 63;
    private final byte[] t;
    private final byte[] u;
    private final byte[] v;
    private final int w;
    private final int x;
    private int y;

    /* renamed from: a, reason: collision with root package name */
    static final byte[] f4890a = {13, 10};
    private static final byte[] p = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
    private static final byte[] q = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};
    private static final byte[] r = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, 62, -1, Utf8.REPLACEMENT_BYTE, 52, 53, 54, 55, 56, 57, 58, 59, 60, Base64.padSymbol, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, Ascii.DC2, 19, Ascii.DC4, Ascii.NAK, Ascii.SYN, Ascii.ETB, Ascii.CAN, Ascii.EM, -1, -1, -1, -1, Utf8.REPLACEMENT_BYTE, -1, 26, Ascii.ESC, Ascii.FS, Ascii.GS, Ascii.RS, Ascii.US, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51};

    public a() {
        this(0);
    }

    public static byte[] c(byte[] bArr) {
        return a(bArr, false);
    }

    public static String d(byte[] bArr) {
        return StringUtils.newStringUtf8(a(bArr, false));
    }

    public static byte[] e(byte[] bArr) {
        return a(bArr, false, true);
    }

    public static String f(byte[] bArr) {
        return StringUtils.newStringUtf8(a(bArr, false, true));
    }

    public static byte[] g(byte[] bArr) {
        return a(bArr, true);
    }

    public static byte[] h(byte[] bArr) {
        return new a().decode(bArr);
    }

    public static BigInteger i(byte[] bArr) {
        return new BigInteger(1, h(bArr));
    }

    @Override // com.heytap.msp.push.encrypt.b
    public void a(byte[] bArr, int i, int i2) {
        if (this.j) {
            return;
        }
        if (i2 >= 0) {
            int i3 = 0;
            while (i3 < i2) {
                a(this.x);
                int i4 = (this.l + 1) % 3;
                this.l = i4;
                int i5 = i + 1;
                int i6 = bArr[i];
                if (i6 < 0) {
                    i6 += 256;
                }
                int i7 = (this.y << 8) + i6;
                this.y = i7;
                if (i4 == 0) {
                    byte[] bArr2 = this.h;
                    int i8 = this.i;
                    byte[] bArr3 = this.t;
                    bArr2[i8] = bArr3[(i7 >> 18) & 63];
                    bArr2[i8 + 1] = bArr3[(i7 >> 12) & 63];
                    int i9 = i8 + 3;
                    bArr2[i8 + 2] = bArr3[(i7 >> 6) & 63];
                    int i10 = i8 + 4;
                    this.i = i10;
                    bArr2[i9] = bArr3[i7 & 63];
                    int i11 = this.k + 4;
                    this.k = i11;
                    int i12 = this.g;
                    if (i12 > 0 && i12 <= i11) {
                        byte[] bArr4 = this.v;
                        System.arraycopy(bArr4, 0, bArr2, i10, bArr4.length);
                        this.i += this.v.length;
                        this.k = 0;
                    }
                }
                i3++;
                i = i5;
            }
            return;
        }
        this.j = true;
        if (this.l == 0 && this.g == 0) {
            return;
        }
        a(this.x);
        int i13 = this.i;
        int i14 = this.l;
        if (i14 == 1) {
            byte[] bArr5 = this.h;
            byte[] bArr6 = this.t;
            int i15 = this.y;
            bArr5[i13] = bArr6[(i15 >> 2) & 63];
            int i16 = i13 + 2;
            this.i = i16;
            bArr5[i13 + 1] = bArr6[(i15 << 4) & 63];
            if (bArr6 == p) {
                bArr5[i16] = Base64.padSymbol;
                this.i = i13 + 4;
                bArr5[i13 + 3] = Base64.padSymbol;
            }
        } else if (i14 == 2) {
            byte[] bArr7 = this.h;
            byte[] bArr8 = this.t;
            int i17 = this.y;
            bArr7[i13] = bArr8[(i17 >> 10) & 63];
            bArr7[i13 + 1] = bArr8[(i17 >> 4) & 63];
            int i18 = i13 + 3;
            this.i = i18;
            bArr7[i13 + 2] = bArr8[(i17 << 2) & 63];
            if (bArr8 == p) {
                this.i = i13 + 4;
                bArr7[i18] = Base64.padSymbol;
            }
        }
        int i19 = this.k;
        int i20 = this.i;
        int i21 = i19 + (i20 - i13);
        this.k = i21;
        if (this.g <= 0 || i21 <= 0) {
            return;
        }
        byte[] bArr9 = this.v;
        System.arraycopy(bArr9, 0, this.h, i20, bArr9.length);
        this.i += this.v.length;
    }

    @Override // com.heytap.msp.push.encrypt.b
    public void b(byte[] bArr, int i, int i2) {
        byte b;
        if (this.j) {
            return;
        }
        if (i2 < 0) {
            this.j = true;
        }
        int i3 = 0;
        while (true) {
            if (i3 >= i2) {
                break;
            }
            a(this.w);
            int i4 = i + 1;
            byte b2 = bArr[i];
            if (b2 == 61) {
                this.j = true;
                break;
            }
            if (b2 >= 0) {
                byte[] bArr2 = r;
                if (b2 < bArr2.length && (b = bArr2[b2]) >= 0) {
                    int i5 = (this.l + 1) % 4;
                    this.l = i5;
                    int i6 = (this.y << 6) + b;
                    this.y = i6;
                    if (i5 == 0) {
                        byte[] bArr3 = this.h;
                        int i7 = this.i;
                        bArr3[i7] = (byte) ((i6 >> 16) & 255);
                        bArr3[i7 + 1] = (byte) ((i6 >> 8) & 255);
                        this.i = i7 + 3;
                        bArr3[i7 + 2] = (byte) (i6 & 255);
                    }
                }
            }
            i3++;
            i = i4;
        }
        if (!this.j || this.l == 0) {
            return;
        }
        a(this.w);
        int i8 = this.l;
        if (i8 == 2) {
            int i9 = this.y >> 4;
            this.y = i9;
            byte[] bArr4 = this.h;
            int i10 = this.i;
            this.i = i10 + 1;
            bArr4[i10] = (byte) (i9 & 255);
            return;
        }
        if (i8 != 3) {
            return;
        }
        int i11 = this.y;
        int i12 = i11 >> 2;
        this.y = i12;
        byte[] bArr5 = this.h;
        int i13 = this.i;
        bArr5[i13] = (byte) ((i11 >> 10) & 255);
        this.i = i13 + 2;
        bArr5[i13 + 1] = (byte) (i12 & 255);
    }

    public a(int i) {
        this(i, f4890a);
    }

    public boolean a() {
        return this.t == q;
    }

    @Override // com.heytap.msp.push.encrypt.b
    public boolean b(byte b) {
        if (b < 0) {
            return false;
        }
        byte[] bArr = this.u;
        return b < bArr.length && bArr[b] != -1;
    }

    public a(int i, byte[] bArr) {
        this(i, bArr, false);
    }

    public static boolean a(byte b) {
        if (b == 61) {
            return true;
        }
        if (b < 0) {
            return false;
        }
        byte[] bArr = r;
        return b < bArr.length && bArr[b] != -1;
    }

    public static boolean b(byte[] bArr) {
        for (int i = 0; i < bArr.length; i++) {
            if (!a(bArr[i]) && !b.c(bArr[i])) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public a(int r5, byte[] r6, boolean r7) {
        /*
            r4 = this;
            r0 = 0
            if (r6 != 0) goto L5
            r1 = r0
            goto L6
        L5:
            int r1 = r6.length
        L6:
            r2 = 3
            r3 = 4
            r4.<init>(r2, r3, r5, r1)
            byte[] r1 = com.heytap.msp.push.encrypt.a.r
            r4.u = r1
            r1 = 0
            if (r6 == 0) goto L28
            boolean r2 = r4.l(r6)
            if (r2 != 0) goto L2d
            if (r5 <= 0) goto L28
            int r5 = r6.length
            int r5 = r5 + r3
            r4.x = r5
            int r5 = r6.length
            byte[] r5 = new byte[r5]
            r4.v = r5
            int r1 = r6.length
            java.lang.System.arraycopy(r6, r0, r5, r0, r1)
            goto L4a
        L28:
            r4.x = r3
            r4.v = r1
            goto L4a
        L2d:
            java.lang.String r5 = org.apache.commons.codec.binary.StringUtils.newStringUtf8(r6)
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "lineSeparator must not contain base64 characters: ["
            r7.<init>(r0)
            r7.append(r5)
            java.lang.String r5 = "]"
            r7.append(r5)
            java.lang.String r5 = r7.toString()
            r6.<init>(r5)
            throw r6
        L4a:
            int r5 = r4.x
            int r5 = r5 + (-1)
            r4.w = r5
            if (r7 == 0) goto L55
            byte[] r5 = com.heytap.msp.push.encrypt.a.q
            goto L57
        L55:
            byte[] r5 = com.heytap.msp.push.encrypt.a.p
        L57:
            r4.t = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.msp.push.encrypt.a.<init>(int, byte[], boolean):void");
    }

    public static boolean a(String str) {
        return b(StringUtils.getBytesUtf8(str));
    }

    public static byte[] b(String str) {
        return new a().c(str);
    }

    public a(boolean z) {
        this(76, f4890a, z);
    }

    public static boolean a(byte[] bArr) {
        return b(bArr);
    }

    public static byte[] b(BigInteger bigInteger) {
        int bitLength = ((bigInteger.bitLength() + 7) >> 3) << 3;
        byte[] byteArray = bigInteger.toByteArray();
        int i = 1;
        if (bigInteger.bitLength() % 8 != 0 && (bigInteger.bitLength() / 8) + 1 == bitLength / 8) {
            return byteArray;
        }
        int length = byteArray.length;
        if (bigInteger.bitLength() % 8 == 0) {
            length--;
        } else {
            i = 0;
        }
        int i2 = bitLength / 8;
        int i3 = i2 - length;
        byte[] bArr = new byte[i2];
        System.arraycopy(byteArray, i, bArr, i3, length);
        return bArr;
    }

    public static byte[] a(BigInteger bigInteger) {
        if (bigInteger != null) {
            return a(b(bigInteger), false);
        }
        throw new NullPointerException("encodeInteger called with null parameter");
    }

    public static byte[] a(byte[] bArr, boolean z) {
        return a(bArr, z, false);
    }

    public static byte[] a(byte[] bArr, boolean z, boolean z2) {
        return a(bArr, z, z2, Integer.MAX_VALUE);
    }

    public static byte[] a(byte[] bArr, boolean z, boolean z2, int i) {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        a aVar = z ? new a(z2) : new a(0, f4890a, z2);
        long m2 = aVar.m(bArr);
        if (m2 <= i) {
            return aVar.encode(bArr);
        }
        throw new IllegalArgumentException("Input array too big, the output array would be bigger (" + m2 + ") than the specified maximum size of " + i);
    }
}
