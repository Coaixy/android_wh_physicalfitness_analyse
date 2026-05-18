package com.geetest.core;

import java.io.IOException;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class j0 extends o0 {
    public static final ConcurrentMap<a, j0> c = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f4327a;
    public String b = null;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f4328a;
        public final byte[] b;

        public a(byte[] bArr) {
            this.f4328a = c.c(bArr);
            this.b = bArr;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                return Arrays.equals(this.b, ((a) obj).b);
            }
            return false;
        }

        public int hashCode() {
            return this.f4328a;
        }
    }

    public j0(byte[] bArr, String str) {
        this.f4327a = bArr;
    }

    @Override // com.geetest.core.o0
    public int a(boolean z) {
        return m0.a(z, this.f4327a.length);
    }

    @Override // com.geetest.core.o0
    public boolean g() {
        return false;
    }

    @Override // com.geetest.core.h0
    public int hashCode() {
        return c.c(this.f4327a);
    }

    public String toString() {
        String str;
        synchronized (this) {
            try {
                if (this.b == null) {
                    byte[] bArr = this.f4327a;
                    StringBuilder sb = new StringBuilder();
                    boolean z = true;
                    long j = 0;
                    BigInteger bigInteger = null;
                    for (int i = 0; i != bArr.length; i++) {
                        byte b = bArr[i];
                        if (j <= 72057594037927808L) {
                            long j2 = j + (b & Byte.MAX_VALUE);
                            if ((b & 128) == 0) {
                                if (z) {
                                    if (j2 < 40) {
                                        sb.append('0');
                                    } else if (j2 < 80) {
                                        sb.append('1');
                                        j2 -= 40;
                                    } else {
                                        sb.append('2');
                                        j2 -= 80;
                                    }
                                    z = false;
                                }
                                sb.append('.');
                                sb.append(j2);
                                j = 0;
                            } else {
                                j = j2 << 7;
                            }
                        } else {
                            if (bigInteger == null) {
                                bigInteger = BigInteger.valueOf(j);
                            }
                            BigInteger or = bigInteger.or(BigInteger.valueOf(b & Byte.MAX_VALUE));
                            if ((b & 128) == 0) {
                                if (z) {
                                    sb.append('2');
                                    or = or.subtract(BigInteger.valueOf(80L));
                                    z = false;
                                }
                                sb.append('.');
                                sb.append(or);
                                j = 0;
                                bigInteger = null;
                            } else {
                                bigInteger = or.shiftLeft(7);
                            }
                        }
                    }
                    this.b = sb.toString();
                }
                str = this.b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    @Override // com.geetest.core.o0
    public void a(m0 m0Var, boolean z) throws IOException {
        m0Var.a(z, 6, this.f4327a);
    }

    @Override // com.geetest.core.o0
    public boolean a(o0 o0Var) {
        if (this == o0Var) {
            return true;
        }
        if (o0Var instanceof j0) {
            return Arrays.equals(this.f4327a, ((j0) o0Var).f4327a);
        }
        return false;
    }

    public static j0 a(byte[] bArr, boolean z) {
        if (bArr.length <= 4096) {
            j0 j0Var = c.get(new a(bArr));
            if (j0Var != null) {
                return j0Var;
            }
            if (q0.a(bArr)) {
                if (z) {
                    bArr = c.a(bArr);
                }
                return new j0(bArr, null);
            }
            throw new IllegalArgumentException("invalid OID contents");
        }
        throw new IllegalArgumentException("exceeded OID contents length limit");
    }
}
