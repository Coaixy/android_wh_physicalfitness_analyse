package com.geetest.gtc4;

import java.util.Arrays;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class r2 extends w {
    public static final char[] b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f4506a;

    public r2(byte[] bArr) {
        this.f4506a = bArr;
    }

    @Override // com.geetest.gtc4.w
    public final int a(boolean z) {
        int length = this.f4506a.length;
        return d.a(length, z ? 1 : 0, length);
    }

    @Override // com.geetest.gtc4.w
    public final boolean f() {
        return false;
    }

    @Override // com.geetest.gtc4.w
    public final int hashCode() {
        return o0.b(this.f4506a);
    }

    public final String toString() {
        int i;
        int length = this.f4506a.length;
        StringBuffer stringBuffer = new StringBuffer(((u.a(length) + length) * 2) + 3);
        stringBuffer.append("#1C");
        if (length < 128) {
            char[] cArr = b;
            stringBuffer.append(cArr[(length >>> 4) & 15]);
            stringBuffer.append(cArr[length & 15]);
        } else {
            byte[] bArr = new byte[5];
            int i2 = length;
            int i3 = 5;
            while (true) {
                i = i3 - 1;
                bArr[i] = (byte) i2;
                i2 >>>= 8;
                if (i2 == 0) {
                    break;
                }
                i3 = i;
            }
            int i4 = i3 - 2;
            bArr[i4] = (byte) (128 | (5 - i));
            while (true) {
                int i5 = i4 + 1;
                byte b2 = bArr[i4];
                char[] cArr2 = b;
                stringBuffer.append(cArr2[(b2 >>> 4) & 15]);
                stringBuffer.append(cArr2[b2 & 15]);
                if (i5 >= 5) {
                    break;
                }
                i4 = i5;
            }
        }
        for (int i6 = 0; i6 < length; i6++) {
            byte b3 = this.f4506a[i6];
            char[] cArr3 = b;
            stringBuffer.append(cArr3[(b3 >>> 4) & 15]);
            stringBuffer.append(cArr3[b3 & 15]);
        }
        return stringBuffer.toString();
    }

    @Override // com.geetest.gtc4.w
    public final void a(u uVar, boolean z) {
        uVar.a(z, 28, this.f4506a);
    }

    @Override // com.geetest.gtc4.w
    public final boolean a(w wVar) {
        if (wVar instanceof r2) {
            return Arrays.equals(this.f4506a, ((r2) wVar).f4506a);
        }
        return false;
    }
}
