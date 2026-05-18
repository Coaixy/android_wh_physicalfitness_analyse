package com.geetest.core;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.Arrays;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public abstract class k0 extends o0 implements l0 {
    public static final c1 b = new a(k0.class, 4);
    public static final byte[] c = new byte[0];

    /* renamed from: a, reason: collision with root package name */
    public byte[] f4331a;

    public class a extends c1 {
        public a(Class cls, int i) {
            super(cls, i);
        }

        @Override // com.geetest.core.c1
        public o0 a(c2 c2Var) {
            return c2Var;
        }

        @Override // com.geetest.core.c1
        public o0 a(r0 r0Var) {
            return r0Var.o();
        }
    }

    public k0(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("'string' cannot be null");
        }
        this.f4331a = bArr;
    }

    @Override // com.geetest.core.o0
    public boolean a(o0 o0Var) {
        if (o0Var instanceof k0) {
            return Arrays.equals(this.f4331a, ((k0) o0Var).f4331a);
        }
        return false;
    }

    @Override // com.geetest.core.a3
    public o0 b() {
        return this;
    }

    @Override // com.geetest.core.l0
    public InputStream c() {
        return new ByteArrayInputStream(this.f4331a);
    }

    @Override // com.geetest.core.o0
    public o0 h() {
        return new c2(this.f4331a);
    }

    @Override // com.geetest.core.h0
    public int hashCode() {
        return c.c(this.f4331a);
    }

    @Override // com.geetest.core.o0
    public o0 i() {
        return new c2(this.f4331a);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("#");
        byte[] bArr = this.f4331a;
        l3 l3Var = k3.f4332a;
        int length = bArr.length;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            l3Var.getClass();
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
                        byte[] bArr3 = l3Var.f4337a;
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
            sb.append(i3.a(byteArrayOutputStream.toByteArray()));
            return sb.toString();
        } catch (Exception e) {
            throw new j3("exception encoding Hex string: " + e.getMessage(), e);
        }
    }
}
