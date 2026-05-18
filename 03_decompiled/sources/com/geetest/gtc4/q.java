package com.geetest.gtc4;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class q extends w {
    public static final ConcurrentHashMap c = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f4503a;
    public String b = null;

    public q(byte[] bArr) {
        this.f4503a = bArr;
    }

    @Override // com.geetest.gtc4.w
    public final int a(boolean z) {
        int length = this.f4503a.length;
        return d.a(length, z ? 1 : 0, length);
    }

    @Override // com.geetest.gtc4.w
    public final boolean f() {
        return false;
    }

    @Override // com.geetest.gtc4.w
    public final int hashCode() {
        return o0.b(this.f4503a);
    }

    public final String toString() {
        String str;
        synchronized (this) {
            try {
                if (this.b == null) {
                    byte[] bArr = this.f4503a;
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

    @Override // com.geetest.gtc4.w
    public final void a(u uVar, boolean z) {
        uVar.a(z, 6, this.f4503a);
    }

    @Override // com.geetest.gtc4.w
    public final boolean a(w wVar) {
        if (this == wVar) {
            return true;
        }
        if (wVar instanceof q) {
            return Arrays.equals(this.f4503a, ((q) wVar).f4503a);
        }
        return false;
    }
}
