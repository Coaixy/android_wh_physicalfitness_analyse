package com.geetest.core;

import com.geetest.core.j0;
import java.io.IOException;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class q0 extends o0 {
    public static final ConcurrentMap<j0.a, q0> c = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f4359a;
    public String b = null;

    public q0(byte[] bArr, String str) {
        this.f4359a = bArr;
    }

    @Override // com.geetest.core.o0
    public boolean a(o0 o0Var) {
        if (this == o0Var) {
            return true;
        }
        if (o0Var instanceof q0) {
            return Arrays.equals(this.f4359a, ((q0) o0Var).f4359a);
        }
        return false;
    }

    @Override // com.geetest.core.o0
    public boolean g() {
        return false;
    }

    @Override // com.geetest.core.h0
    public int hashCode() {
        return c.c(this.f4359a);
    }

    public String toString() {
        String str;
        synchronized (this) {
            try {
                if (this.b == null) {
                    byte[] bArr = this.f4359a;
                    StringBuffer stringBuffer = new StringBuffer();
                    boolean z = true;
                    long j = 0;
                    BigInteger bigInteger = null;
                    for (int i = 0; i != bArr.length; i++) {
                        byte b = bArr[i];
                        if (j <= 72057594037927808L) {
                            long j2 = j + (b & Byte.MAX_VALUE);
                            if ((b & 128) == 0) {
                                if (z) {
                                    z = false;
                                } else {
                                    stringBuffer.append('.');
                                }
                                stringBuffer.append(j2);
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
                                    z = false;
                                } else {
                                    stringBuffer.append('.');
                                }
                                stringBuffer.append(or);
                                j = 0;
                                bigInteger = null;
                            } else {
                                bigInteger = or.shiftLeft(7);
                            }
                        }
                    }
                    this.b = stringBuffer.toString();
                }
                str = this.b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    @Override // com.geetest.core.o0
    public int a(boolean z) {
        return m0.a(z, this.f4359a.length);
    }

    @Override // com.geetest.core.o0
    public void a(m0 m0Var, boolean z) throws IOException {
        m0Var.a(z, 13, this.f4359a);
    }

    public static q0 a(byte[] bArr, boolean z) {
        if (bArr.length <= 4096) {
            q0 q0Var = c.get(new j0.a(bArr));
            if (q0Var != null) {
                return q0Var;
            }
            if (a(bArr)) {
                if (z) {
                    bArr = c.a(bArr);
                }
                return new q0(bArr, null);
            }
            throw new IllegalArgumentException("invalid relative OID contents");
        }
        throw new IllegalArgumentException("exceeded relative OID contents length limit");
    }

    public static boolean a(byte[] bArr) {
        if (bArr.length < 1) {
            return false;
        }
        boolean z = true;
        for (int i = 0; i < bArr.length; i++) {
            if (z && (bArr[i] & 255) == 128) {
                return false;
            }
            z = (bArr[i] & 128) == 0;
        }
        return z;
    }
}
