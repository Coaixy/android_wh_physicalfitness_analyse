package com.geetest.gtc4;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.Arrays;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public abstract class s extends w implements t {
    public static final r b = new r();
    public static final byte[] c = new byte[0];

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f4509a;

    public s(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("'string' cannot be null");
        }
        this.f4509a = bArr;
    }

    @Override // com.geetest.gtc4.w
    public final boolean a(w wVar) {
        if (wVar instanceof s) {
            return Arrays.equals(this.f4509a, ((s) wVar).f4509a);
        }
        return false;
    }

    @Override // com.geetest.gtc4.i5
    public final w b() {
        return this;
    }

    @Override // com.geetest.gtc4.t
    public final InputStream c() {
        return new ByteArrayInputStream(this.f4509a);
    }

    @Override // com.geetest.gtc4.w
    public w g() {
        return new i2(this.f4509a);
    }

    @Override // com.geetest.gtc4.w
    public w h() {
        return new i2(this.f4509a);
    }

    @Override // com.geetest.gtc4.w
    public final int hashCode() {
        return o0.b(this.f4509a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("#");
        byte[] bArr = this.f4509a;
        c4 c4Var = b4.f4433a;
        int length = bArr.length;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            c4Var.getClass();
            if (length >= 0) {
                byte[] bArr2 = new byte[72];
                int i = 0;
                while (length > 0) {
                    int min = Math.min(36, length);
                    int i2 = i + min;
                    int i3 = 0;
                    while (i < i2) {
                        int i4 = i + 1;
                        byte b2 = bArr[i];
                        int i5 = i3 + 1;
                        byte[] bArr3 = c4Var.f4440a;
                        bArr2[i3] = bArr3[(b2 & 255) >>> 4];
                        i3 += 2;
                        bArr2[i5] = bArr3[b2 & 15];
                        i = i4;
                    }
                    byteArrayOutputStream.write(bArr2, 0, i3);
                    length -= min;
                    i = i2;
                }
            }
            sb.append(n7.a(byteArrayOutputStream.toByteArray()));
            return sb.toString();
        } catch (Exception e) {
            throw new m3("exception encoding Hex string: " + e.getMessage(), e);
        }
    }
}
