package com.geetest.core;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.geetest.core.r, reason: case insensitive filesystem */
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public abstract class AbstractC1259r extends o0 implements s {
    public static final c1 b = new a(AbstractC1259r.class, 3);
    public static final char[] c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f4365a;

    /* renamed from: com.geetest.core.r$a */
    public class a extends c1 {
        public a(Class cls, int i) {
            super(cls, i);
        }

        @Override // com.geetest.core.c1
        public o0 a(r0 r0Var) {
            return r0Var.n();
        }

        @Override // com.geetest.core.c1
        public o0 a(c2 c2Var) {
            return AbstractC1259r.a(c2Var.f4331a);
        }
    }

    public AbstractC1259r(byte[] bArr, int i) {
        if (bArr == null) {
            throw new NullPointerException("'data' cannot be null");
        }
        if (bArr.length == 0 && i != 0) {
            throw new IllegalArgumentException("zero length data with non-zero pad bits");
        }
        if (i > 7 || i < 0) {
            throw new IllegalArgumentException("pad bits cannot be greater than 7 or less than 0");
        }
        this.f4365a = c.a(bArr, (byte) i);
    }

    @Override // com.geetest.core.s
    public InputStream a() throws IOException {
        byte[] bArr = this.f4365a;
        return new ByteArrayInputStream(bArr, 1, bArr.length - 1);
    }

    @Override // com.geetest.core.a3
    public o0 b() {
        return this;
    }

    @Override // com.geetest.core.s
    public int e() {
        return this.f4365a[0] & 255;
    }

    @Override // com.geetest.core.o0
    public o0 h() {
        return new t1(this.f4365a, false);
    }

    @Override // com.geetest.core.h0
    public int hashCode() {
        byte[] bArr = this.f4365a;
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

    @Override // com.geetest.core.o0
    public o0 i() {
        return new o2(this.f4365a, false);
    }

    public String toString() {
        try {
            byte[] f = f();
            StringBuffer stringBuffer = new StringBuffer((f.length * 2) + 1);
            stringBuffer.append('#');
            for (int i = 0; i != f.length; i++) {
                byte b2 = f[i];
                char[] cArr = c;
                stringBuffer.append(cArr[(b2 >>> 4) & 15]);
                stringBuffer.append(cArr[b2 & 15]);
            }
            return stringBuffer.toString();
        } catch (IOException e) {
            throw new n0("Internal error encoding BitString: " + e.getMessage(), e);
        }
    }

    @Override // com.geetest.core.o0
    public boolean a(o0 o0Var) {
        if (!(o0Var instanceof AbstractC1259r)) {
            return false;
        }
        byte[] bArr = this.f4365a;
        byte[] bArr2 = ((AbstractC1259r) o0Var).f4365a;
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

    public AbstractC1259r(byte[] bArr, boolean z) {
        if (z) {
            if (bArr != null) {
                if (bArr.length >= 1) {
                    int i = bArr[0] & 255;
                    if (i > 0) {
                        if (bArr.length < 2) {
                            throw new IllegalArgumentException("zero length data with non-zero pad bits");
                        }
                        if (i > 7) {
                            throw new IllegalArgumentException("pad bits cannot be greater than 7 or less than 0");
                        }
                    }
                } else {
                    throw new IllegalArgumentException("'contents' cannot be empty");
                }
            } else {
                throw new NullPointerException("'contents' cannot be null");
            }
        }
        this.f4365a = bArr;
    }

    public static AbstractC1259r a(byte[] bArr) {
        int length = bArr.length;
        if (length >= 1) {
            int i = bArr[0] & 255;
            if (i > 0) {
                if (i <= 7 && length >= 2) {
                    byte b2 = bArr[length - 1];
                    if (b2 != ((byte) ((255 << i) & b2))) {
                        return new o2(bArr, false);
                    }
                } else {
                    throw new IllegalArgumentException("invalid pad bits detected");
                }
            }
            return new t1(bArr, false);
        }
        throw new IllegalArgumentException("truncated BIT STRING detected");
    }
}
