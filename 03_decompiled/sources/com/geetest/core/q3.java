package com.geetest.core;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public abstract class q3<T> {

    /* renamed from: a, reason: collision with root package name */
    public final InputStream f4361a;
    public final o3 b;

    public q3(o3 o3Var, InputStream inputStream) {
        this.b = o3Var;
        this.f4361a = inputStream;
    }

    public int a() throws p3 {
        try {
            int read = this.f4361a.read();
            if (read != -1) {
                return read;
            }
            throw new IOException("Unexpected end of stream");
        } catch (IOException e) {
            throw new p3(e);
        }
    }

    public BigInteger b(int i) throws p3 {
        int ordinal = d4.ofByte(i).ordinal();
        if (ordinal == 0) {
            return BigInteger.valueOf(i & 31);
        }
        if (ordinal == 1) {
            return BigInteger.valueOf(a());
        }
        if (ordinal == 2) {
            byte[] c = c(2);
            return BigInteger.valueOf(((c[0] & 255) << 8) | (c[1] & 255));
        }
        if (ordinal == 3) {
            byte[] c2 = c(4);
            return BigInteger.valueOf(((c2[2] & 255) << 8) | ((c2[0] & 255) << 24) | ((c2[1] & 255) << 16) | (c2[3] & 255));
        }
        if (ordinal != 4) {
            if (ordinal == 6) {
                return BigInteger.valueOf(-1L);
            }
            throw new p3("Reserved additional information");
        }
        BigInteger bigInteger = BigInteger.ZERO;
        byte[] c3 = c(8);
        return bigInteger.or(BigInteger.valueOf(c3[0] & 255).shiftLeft(56)).or(BigInteger.valueOf(c3[1] & 255).shiftLeft(48)).or(BigInteger.valueOf(c3[2] & 255).shiftLeft(40)).or(BigInteger.valueOf(c3[3] & 255).shiftLeft(32)).or(BigInteger.valueOf(c3[4] & 255).shiftLeft(24)).or(BigInteger.valueOf(c3[5] & 255).shiftLeft(16)).or(BigInteger.valueOf(c3[6] & 255).shiftLeft(8)).or(BigInteger.valueOf(c3[7] & 255).shiftLeft(0));
    }

    public byte[] c(int i) throws p3 {
        try {
            byte[] bArr = new byte[i];
            int read = this.f4361a.read(bArr);
            if (read == i) {
                return bArr;
            }
            if (read == -1) {
                throw new IOException("Unexpected end of stream");
            }
            int i2 = i - read;
            while (i2 > 0) {
                int read2 = this.f4361a.read(bArr, i - i2, i2);
                if (read2 == -1) {
                    throw new IOException("Unexpected end of stream");
                }
                i2 -= read2;
            }
            return bArr;
        } catch (IOException e) {
            throw new p3(e);
        }
    }

    public byte[] a(long j) throws p3 {
        if (j <= 2147483647L) {
            int i = (int) j;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.abs(i));
            if (j > 4096) {
                j = 4096;
            }
            int i2 = (int) j;
            byte[] bArr = new byte[i2];
            while (i > 0) {
                try {
                    int read = this.f4361a.read(bArr, 0, i > i2 ? i2 : i);
                    if (read != -1) {
                        byteArrayOutputStream.write(bArr, 0, read);
                        i -= read;
                    } else {
                        throw new IOException("Unexpected end of stream");
                    }
                } catch (IOException e) {
                    throw new p3(e);
                }
            }
            return byteArrayOutputStream.toByteArray();
        }
        throw new p3("Decoding fixed size items is limited to INTMAX");
    }

    public long a(int i) throws p3 {
        int ordinal = d4.ofByte(i).ordinal();
        if (ordinal == 0) {
            return i & 31;
        }
        if (ordinal == 1) {
            return a();
        }
        if (ordinal == 2) {
            byte[] c = c(2);
            return ((c[0] & 255) << 8) | (c[1] & 255);
        }
        if (ordinal == 3) {
            byte[] c2 = c(4);
            return ((c2[2] & 255) << 8) | ((c2[0] & 255) << 24) | ((c2[1] & 255) << 16) | (c2[3] & 255);
        }
        if (ordinal != 4) {
            if (ordinal == 6) {
                return -1L;
            }
            throw new p3("Reserved additional information");
        }
        byte[] c3 = c(8);
        return ((c3[6] & 255) << 8) | ((c3[5] & 255) << 16) | ((c3[4] & 255) << 24) | ((c3[0] & 255) << 56) | ((c3[1] & 255) << 48) | ((c3[2] & 255) << 40) | ((c3[3] & 255) << 32) | (c3[7] & 255);
    }
}
