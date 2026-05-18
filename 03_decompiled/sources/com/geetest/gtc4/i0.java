package com.geetest.gtc4;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public abstract class i0 {

    /* renamed from: a, reason: collision with root package name */
    public final InputStream f4467a;
    public final p1 b;

    public i0(p1 p1Var, InputStream inputStream) {
        this.b = p1Var;
        this.f4467a = inputStream;
    }

    public final int a() {
        try {
            int read = this.f4467a.read();
            if (read != -1) {
                return read;
            }
            throw new IOException("Unexpected end of stream");
        } catch (IOException e) {
            throw new q1(e);
        }
    }

    public final BigInteger b(int i) {
        switch (h0.f4463a[k0.ofByte(i).ordinal()]) {
            case 1:
                return BigInteger.valueOf(i & 31);
            case 2:
                return BigInteger.valueOf(a());
            case 3:
                byte[] c = c(2);
                return BigInteger.valueOf(((c[0] & 255) << 8) | (c[1] & 255));
            case 4:
                byte[] c2 = c(4);
                return BigInteger.valueOf(((c2[1] & 255) << 16) | ((c2[0] & 255) << 24) | ((c2[2] & 255) << 8) | (c2[3] & 255));
            case 5:
                BigInteger bigInteger = BigInteger.ZERO;
                byte[] c3 = c(8);
                return bigInteger.or(BigInteger.valueOf(c3[0] & 255).shiftLeft(56)).or(BigInteger.valueOf(c3[1] & 255).shiftLeft(48)).or(BigInteger.valueOf(c3[2] & 255).shiftLeft(40)).or(BigInteger.valueOf(c3[3] & 255).shiftLeft(32)).or(BigInteger.valueOf(c3[4] & 255).shiftLeft(24)).or(BigInteger.valueOf(c3[5] & 255).shiftLeft(16)).or(BigInteger.valueOf(c3[6] & 255).shiftLeft(8)).or(BigInteger.valueOf(c3[7] & 255).shiftLeft(0));
            case 6:
                return BigInteger.valueOf(-1L);
            default:
                throw new q1("Reserved additional information");
        }
    }

    public final byte[] c(int i) {
        try {
            byte[] bArr = new byte[i];
            int read = this.f4467a.read(bArr);
            if (read == i) {
                return bArr;
            }
            if (read == -1) {
                throw new IOException("Unexpected end of stream");
            }
            int i2 = i - read;
            while (i2 > 0) {
                int read2 = this.f4467a.read(bArr, i - i2, i2);
                if (read2 == -1) {
                    throw new IOException("Unexpected end of stream");
                }
                i2 -= read2;
            }
            return bArr;
        } catch (IOException e) {
            throw new q1(e);
        }
    }

    public final byte[] a(long j) {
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
                    int read = this.f4467a.read(bArr, 0, i > i2 ? i2 : i);
                    if (read != -1) {
                        byteArrayOutputStream.write(bArr, 0, read);
                        i -= read;
                    } else {
                        throw new IOException("Unexpected end of stream");
                    }
                } catch (IOException e) {
                    throw new q1(e);
                }
            }
            return byteArrayOutputStream.toByteArray();
        }
        throw new q1("Decoding fixed size items is limited to INTMAX");
    }

    public final long a(int i) {
        switch (h0.f4463a[k0.ofByte(i).ordinal()]) {
            case 1:
                return i & 31;
            case 2:
                return a();
            case 3:
                byte[] c = c(2);
                return ((c[0] & 255) << 8) | (c[1] & 255);
            case 4:
                byte[] c2 = c(4);
                return ((c2[1] & 255) << 16) | ((c2[0] & 255) << 24) | ((c2[2] & 255) << 8) | (c2[3] & 255);
            case 5:
                byte[] c3 = c(8);
                return ((c3[5] & 255) << 16) | ((c3[4] & 255) << 24) | ((c3[1] & 255) << 48) | ((c3[0] & 255) << 56) | ((c3[2] & 255) << 40) | ((c3[3] & 255) << 32) | ((c3[6] & 255) << 8) | (c3[7] & 255);
            case 6:
                return -1L;
            default:
                throw new q1("Reserved additional information");
        }
    }
}
