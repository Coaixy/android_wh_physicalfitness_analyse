package com.geetest.gtc4;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public abstract class b extends w implements c {
    public static final a b = new a();
    public static final char[] c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f4430a;

    public b(byte[] bArr, int i) {
        if (bArr == null) {
            throw new NullPointerException("'data' cannot be null");
        }
        if (bArr.length == 0 && i != 0) {
            throw new IllegalArgumentException("zero length data with non-zero pad bits");
        }
        if (i > 7 || i < 0) {
            throw new IllegalArgumentException("pad bits cannot be greater than 7 or less than 0");
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[length + 1];
        System.arraycopy(bArr, 0, bArr2, 1, length);
        bArr2[0] = (byte) i;
        this.f4430a = bArr2;
    }

    @Override // com.geetest.gtc4.c
    public final InputStream a() {
        byte[] bArr = this.f4430a;
        return new ByteArrayInputStream(bArr, 1, bArr.length - 1);
    }

    @Override // com.geetest.gtc4.i5
    public final w b() {
        return this;
    }

    @Override // com.geetest.gtc4.c
    public final int e() {
        return this.f4430a[0] & 255;
    }

    @Override // com.geetest.gtc4.w
    public w g() {
        return new z1(this.f4430a);
    }

    @Override // com.geetest.gtc4.w
    public w h() {
        return new u2(this.f4430a);
    }

    @Override // com.geetest.gtc4.w
    public final int hashCode() {
        byte[] bArr = this.f4430a;
        if (bArr.length < 2) {
            return 1;
        }
        int i = bArr[0] & 255;
        int length = bArr.length;
        int i2 = length - 1;
        byte b2 = (byte) ((255 << i) & bArr[i2]);
        while (true) {
            i2--;
            if (i2 < 0) {
                return (length * 257) ^ b2;
            }
            length = (length * 257) ^ bArr[i2];
        }
    }

    public final String toString() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            a(new u(byteArrayOutputStream), true);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            StringBuffer stringBuffer = new StringBuffer((byteArray.length * 2) + 1);
            stringBuffer.append('#');
            for (int i = 0; i != byteArray.length; i++) {
                byte b2 = byteArray[i];
                char[] cArr = c;
                stringBuffer.append(cArr[(b2 >>> 4) & 15]);
                stringBuffer.append(cArr[b2 & 15]);
            }
            return stringBuffer.toString();
        } catch (IOException e) {
            throw new v("Internal error encoding BitString: " + e.getMessage(), e);
        }
    }

    @Override // com.geetest.gtc4.w
    public final boolean a(w wVar) {
        if (!(wVar instanceof b)) {
            return false;
        }
        byte[] bArr = this.f4430a;
        byte[] bArr2 = ((b) wVar).f4430a;
        int length = bArr.length;
        if (bArr2.length != length) {
            return false;
        }
        if (length == 1) {
            return true;
        }
        int i = length - 1;
        for (int i2 = 0; i2 < i; i2++) {
            if (bArr[i2] != bArr2[i2]) {
                return false;
            }
        }
        int i3 = 255 << (bArr[0] & 255);
        return ((byte) (bArr[i] & i3)) == ((byte) (bArr2[i] & i3));
    }

    public b(byte[] bArr) {
        this.f4430a = bArr;
    }

    public static b a(byte[] bArr) {
        int length = bArr.length;
        if (length >= 1) {
            int i = bArr[0] & 255;
            if (i > 0) {
                if (i <= 7 && length >= 2) {
                    byte b2 = bArr[length - 1];
                    if (b2 != ((byte) ((255 << i) & b2))) {
                        return new u2(bArr);
                    }
                } else {
                    throw new IllegalArgumentException("invalid pad bits detected");
                }
            }
            return new z1(bArr);
        }
        throw new IllegalArgumentException("truncated BIT STRING detected");
    }
}
