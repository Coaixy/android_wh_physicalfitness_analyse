package com.cdo.oaps.ad;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import okio.Utf8;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    static final int f3968a = 255;
    static final int c = 76;
    static final int d = 8;
    static final int e = 4;
    static final int f = 64;
    static final byte g = 61;
    static final int h = -128;
    static final int i = 16;
    static final int j = 24;
    private static byte[] k = new byte[255];
    static final byte[] b = "\r\n".getBytes();
    private static byte[] l = new byte[64];

    static {
        int i2 = 0;
        for (int i3 = 0; i3 < 255; i3++) {
            k[i3] = -1;
        }
        for (int i4 = 90; i4 >= 65; i4--) {
            k[i4] = (byte) (i4 - 65);
        }
        for (int i5 = 122; i5 >= 97; i5--) {
            k[i5] = (byte) (i5 - 71);
        }
        for (int i6 = 57; i6 >= 48; i6--) {
            k[i6] = (byte) (i6 + 4);
        }
        byte[] bArr = k;
        bArr[43] = 62;
        bArr[47] = Utf8.REPLACEMENT_BYTE;
        for (int i7 = 0; i7 <= 25; i7++) {
            l[i7] = (byte) (i7 + 65);
        }
        int i8 = 26;
        int i9 = 0;
        while (i8 <= 51) {
            l[i8] = (byte) (i9 + 97);
            i8++;
            i9++;
        }
        int i10 = 52;
        while (i10 <= 61) {
            l[i10] = (byte) (i2 + 48);
            i10++;
            i2++;
        }
        byte[] bArr2 = l;
        bArr2[62] = 43;
        bArr2[63] = 47;
    }

    public static byte[] c(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length];
        int i2 = 0;
        for (byte b2 : bArr) {
            if (b2 != 9 && b2 != 10 && b2 != 13 && b2 != 32) {
                bArr2[i2] = b2;
                i2++;
            }
        }
        byte[] bArr3 = new byte[i2];
        System.arraycopy(bArr2, 0, bArr3, 0, i2);
        return bArr3;
    }

    public static byte[] d(byte[] bArr) {
        return a(bArr, false);
    }

    public static byte[] e(byte[] bArr) {
        return a(bArr, true);
    }

    public static boolean f(byte[] bArr) {
        byte[] c2 = c(bArr);
        if (c2.length == 0) {
            return true;
        }
        for (byte b2 : c2) {
            if (!a(b2)) {
                return false;
            }
        }
        return true;
    }

    public Object a(Object obj) {
        if (obj instanceof byte[]) {
            return g((byte[]) obj);
        }
        throw new d("Parameter supplied to Base64 decode is not a byte[]");
    }

    public Object b(Object obj) {
        if (obj instanceof byte[]) {
            return h((byte[]) obj);
        }
        throw new e("Parameter supplied to Base64 encode is not a byte[]");
    }

    public byte[] g(byte[] bArr) {
        return a(bArr);
    }

    public byte[] h(byte[] bArr) {
        return a(bArr, false);
    }

    private static boolean a(byte b2) {
        return b2 == 61 || k[b2] != -1;
    }

    public static byte[] b(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length];
        int i2 = 0;
        for (int i3 = 0; i3 < bArr.length; i3++) {
            if (a(bArr[i3])) {
                bArr2[i2] = bArr[i3];
                i2++;
            }
        }
        byte[] bArr3 = new byte[i2];
        System.arraycopy(bArr2, 0, bArr3, 0, i2);
        return bArr3;
    }

    public static byte[] a(byte[] bArr) {
        byte[] b2 = b(bArr);
        if (b2.length == 0) {
            return new byte[0];
        }
        int length = b2.length / 4;
        int length2 = b2.length;
        while (b2[length2 - 1] == 61) {
            length2--;
            if (length2 == 0) {
                return new byte[0];
            }
        }
        byte[] bArr2 = new byte[length2 - length];
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = i3 * 4;
            byte b3 = b2[i4 + 2];
            byte b4 = b2[i4 + 3];
            byte[] bArr3 = k;
            byte b5 = bArr3[b2[i4]];
            byte b6 = bArr3[b2[i4 + 1]];
            if (b3 != 61 && b4 != 61) {
                byte b7 = bArr3[b3];
                byte b8 = bArr3[b4];
                bArr2[i2] = (byte) ((b5 << 2) | (b6 >> 4));
                bArr2[i2 + 1] = (byte) (((b6 & 15) << 4) | ((b7 >> 2) & 15));
                bArr2[i2 + 2] = (byte) ((b7 << 6) | b8);
            } else if (b3 == 61) {
                bArr2[i2] = (byte) ((b6 >> 4) | (b5 << 2));
            } else if (b4 == 61) {
                byte b9 = bArr3[b3];
                bArr2[i2] = (byte) ((b5 << 2) | (b6 >> 4));
                bArr2[i2 + 1] = (byte) (((b6 & 15) << 4) | ((b9 >> 2) & 15));
            }
            i2 += 3;
        }
        return bArr2;
    }

    public static byte[] a(byte[] bArr, boolean z) {
        int i2;
        int length = bArr.length * 8;
        int i3 = length % 24;
        int i4 = length / 24;
        int i5 = i3 != 0 ? (i4 + 1) * 4 : i4 * 4;
        if (z) {
            byte[] bArr2 = b;
            i2 = bArr2.length == 0 ? 0 : (int) Math.ceil(i5 / 76.0f);
            i5 += bArr2.length * i2;
        } else {
            i2 = 0;
        }
        byte[] bArr3 = new byte[i5];
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 76;
        while (i6 < i4) {
            int i10 = i6 * 3;
            byte b2 = bArr[i10];
            byte b3 = bArr[i10 + 1];
            byte b4 = bArr[i10 + 2];
            byte b5 = (byte) (b3 & 15);
            byte b6 = (byte) (b2 & 3);
            int i11 = b2 & Byte.MIN_VALUE;
            int i12 = b2 >> 2;
            if (i11 != 0) {
                i12 ^= 192;
            }
            byte b7 = (byte) i12;
            int i13 = b3 & Byte.MIN_VALUE;
            int i14 = b3 >> 4;
            if (i13 != 0) {
                i14 ^= 240;
            }
            byte b8 = (byte) i14;
            int i15 = b4 >> 6;
            if ((b4 & Byte.MIN_VALUE) != 0) {
                i15 ^= MediaPlayer.MEDIA_PLAYER_OPTION_HW_DEC_DROP_NON_REF;
            }
            byte b9 = (byte) i15;
            byte[] bArr4 = l;
            bArr3[i7] = bArr4[b7];
            bArr3[i7 + 1] = bArr4[(b6 << 4) | b8];
            bArr3[i7 + 2] = bArr4[(b5 << 2) | b9];
            bArr3[i7 + 3] = bArr4[b4 & Utf8.REPLACEMENT_BYTE];
            i7 += 4;
            if (z && i7 == i9) {
                byte[] bArr5 = b;
                System.arraycopy(bArr5, 0, bArr3, i7, bArr5.length);
                int i16 = i8 + 1;
                i9 = (bArr5.length * i16) + ((i8 + 2) * 76);
                i7 += bArr5.length;
                i8 = i16;
            }
            i6++;
        }
        int i17 = i6 * 3;
        if (i3 == 8) {
            byte b10 = bArr[i17];
            byte b11 = (byte) (b10 & 3);
            int i18 = b10 & Byte.MIN_VALUE;
            int i19 = b10 >> 2;
            if (i18 != 0) {
                i19 ^= 192;
            }
            byte b12 = (byte) i19;
            byte[] bArr6 = l;
            bArr3[i7] = bArr6[b12];
            bArr3[i7 + 1] = bArr6[b11 << 4];
            bArr3[i7 + 2] = 61;
            bArr3[i7 + 3] = 61;
        } else if (i3 == 16) {
            byte b13 = bArr[i17];
            byte b14 = bArr[i17 + 1];
            byte b15 = (byte) (b14 & 15);
            byte b16 = (byte) (b13 & 3);
            int i20 = b13 & Byte.MIN_VALUE;
            int i21 = b13 >> 2;
            if (i20 != 0) {
                i21 ^= 192;
            }
            byte b17 = (byte) i21;
            int i22 = b14 & Byte.MIN_VALUE;
            int i23 = b14 >> 4;
            if (i22 != 0) {
                i23 ^= 240;
            }
            byte b18 = (byte) i23;
            byte[] bArr7 = l;
            bArr3[i7] = bArr7[b17];
            bArr3[i7 + 1] = bArr7[b18 | (b16 << 4)];
            bArr3[i7 + 2] = bArr7[b15 << 2];
            bArr3[i7 + 3] = 61;
        }
        if (z && i8 < i2) {
            byte[] bArr8 = b;
            System.arraycopy(bArr8, 0, bArr3, i5 - bArr8.length, bArr8.length);
        }
        return bArr3;
    }
}
