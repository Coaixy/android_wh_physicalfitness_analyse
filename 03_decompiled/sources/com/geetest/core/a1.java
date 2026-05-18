package com.geetest.core;

import java.io.IOException;
import java.util.Arrays;
import okio.Utf8;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public abstract class a1 extends o0 {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f4271a;

    public a1(byte[] bArr, boolean z) {
        this.f4271a = z ? c.a(bArr) : bArr;
    }

    @Override // com.geetest.core.o0
    public final boolean a(o0 o0Var) {
        if (o0Var instanceof a1) {
            return Arrays.equals(this.f4271a, ((a1) o0Var).f4271a);
        }
        return false;
    }

    @Override // com.geetest.core.o0
    public final boolean g() {
        return false;
    }

    @Override // com.geetest.core.h0
    public final int hashCode() {
        return c.c(this.f4271a);
    }

    public String toString() {
        byte[] bArr = this.f4271a;
        int i = i3.f4319a;
        int length = bArr.length;
        char[] cArr = new char[length];
        short[] sArr = m3.f4344a;
        int length2 = bArr.length;
        int i2 = 0;
        int i3 = 0;
        loop0: while (i2 < length2) {
            int i4 = i2 + 1;
            byte b = bArr[i2];
            if (b < 0) {
                short s = m3.f4344a[b & Byte.MAX_VALUE];
                int i5 = s >>> 8;
                byte b2 = (byte) s;
                while (true) {
                    if (b2 >= 0) {
                        if (i4 >= length2) {
                            break loop0;
                        }
                        int i6 = i4 + 1;
                        byte b3 = bArr[i4];
                        i5 = (i5 << 6) | (b3 & Utf8.REPLACEMENT_BYTE);
                        b2 = m3.b[b2 + ((b3 & 255) >>> 4)];
                        i4 = i6;
                    } else if (b2 != -2) {
                        if (i5 <= 65535) {
                            if (i3 < length) {
                                cArr[i3] = (char) i5;
                                i3++;
                                i2 = i4;
                            }
                        } else if (i3 < length - 1) {
                            int i7 = i3 + 1;
                            cArr[i3] = (char) ((i5 >>> 10) + Utf8.HIGH_SURROGATE_HEADER);
                            i3 += 2;
                            cArr[i7] = (char) ((i5 & 1023) | 56320);
                            i2 = i4;
                        }
                    }
                }
                i3 = -1;
                break;
            }
            if (i3 >= length) {
                i3 = -1;
                break;
            }
            cArr[i3] = (char) b;
            i2 = i4;
            i3++;
        }
        if (i3 >= 0) {
            return new String(cArr, 0, i3);
        }
        throw new IllegalArgumentException("Invalid UTF-8 input");
    }

    @Override // com.geetest.core.o0
    public final int a(boolean z) {
        return m0.a(z, this.f4271a.length);
    }

    @Override // com.geetest.core.o0
    public final void a(m0 m0Var, boolean z) throws IOException {
        m0Var.a(z, 12, this.f4271a);
    }
}
