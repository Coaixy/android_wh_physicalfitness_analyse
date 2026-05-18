package com.geetest.core;

import com.geetest.core.j0;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.ConcurrentMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class d0 extends FilterInputStream {

    /* renamed from: a, reason: collision with root package name */
    public final int f4282a;
    public final boolean b;
    public final byte[][] c;

    public d0(byte[] bArr) {
        this(new ByteArrayInputStream(bArr), bArr.length);
    }

    public static char[] a(z2 z2Var) throws IOException {
        int i = z2Var.d;
        if ((i & 1) != 0) {
            throw new IOException("malformed BMPString encoding encountered");
        }
        int i2 = i / 2;
        char[] cArr = new char[i2];
        byte[] bArr = new byte[8];
        int i3 = 0;
        int i4 = 0;
        while (i >= 8) {
            if (n3.a(z2Var, bArr, 0, 8) != 8) {
                throw new EOFException("EOF encountered in middle of BMPString");
            }
            cArr[i4] = (char) ((bArr[0] << 8) | (bArr[1] & 255));
            cArr[i4 + 1] = (char) ((bArr[2] << 8) | (bArr[3] & 255));
            cArr[i4 + 2] = (char) ((bArr[4] << 8) | (bArr[5] & 255));
            cArr[i4 + 3] = (char) ((bArr[6] << 8) | (bArr[7] & 255));
            i4 += 4;
            i -= 8;
        }
        if (i > 0) {
            if (n3.a(z2Var, bArr, 0, i) != i) {
                throw new EOFException("EOF encountered in middle of BMPString");
            }
            do {
                int i5 = i3 + 1;
                int i6 = bArr[i3] << 8;
                i3 += 2;
                cArr[i4] = (char) ((bArr[i5] & 255) | i6);
                i4++;
            } while (i3 < i);
        }
        if (z2Var.d == 0 && i2 == i4) {
            return cArr;
        }
        throw new IllegalStateException();
    }

    public v b(z2 z2Var) throws IOException {
        int i = z2Var.d;
        return i < 1 ? new v(0) : new d0(z2Var, i, this.b, this.c).b();
    }

    public d0(InputStream inputStream, int i) {
        this(inputStream, i, false);
    }

    public d0(InputStream inputStream, int i, boolean z) {
        this(inputStream, i, z, new byte[11][]);
    }

    public d0(InputStream inputStream, int i, boolean z, byte[][] bArr) {
        super(inputStream);
        this.f4282a = i;
        this.b = z;
        this.c = bArr;
    }

    public v b() throws IOException {
        o0 a2 = a();
        if (a2 == null) {
            return new v(0);
        }
        v vVar = new v(10);
        do {
            vVar.a(a2);
            a2 = a();
        } while (a2 != null);
        return vVar;
    }

    public static byte[] a(z2 z2Var, byte[][] bArr) throws IOException {
        int i = z2Var.d;
        if (i >= bArr.length) {
            return z2Var.a();
        }
        byte[] bArr2 = bArr[i];
        if (bArr2 == null) {
            bArr2 = new byte[i];
            bArr[i] = bArr2;
        }
        if (i != bArr2.length) {
            throw new IllegalArgumentException("buffer length not right for data");
        }
        if (i != 0) {
            int i2 = z2Var.b;
            if (i < i2) {
                int a2 = i - n3.a(z2Var.f4285a, bArr2, 0, bArr2.length);
                z2Var.d = a2;
                if (a2 == 0) {
                    z2Var.a(true);
                } else {
                    throw new EOFException("DEF length " + z2Var.c + " object truncated by " + z2Var.d);
                }
            } else {
                throw new IOException("corrupted stream - out of bounds length found: " + z2Var.d + " >= " + i2);
            }
        }
        return bArr2;
    }

    public o0 a(int i, int i2, int i3) throws IOException {
        z2 z2Var = new z2(this, i3, this.f4282a);
        if ((i & 224) == 0) {
            return a(i2, z2Var, this.c);
        }
        int i4 = i & 192;
        if (i4 != 0) {
            if ((i & 32) != 0) {
                return y0.a(i4, i2, b(z2Var));
            }
            return new x2(4, i4, i2, new c2(z2Var.a()));
        }
        int i5 = 0;
        if (i2 == 3) {
            v b = b(z2Var);
            int i6 = b.b;
            AbstractC1259r[] abstractC1259rArr = new AbstractC1259r[i6];
            while (i5 != i6) {
                u a2 = b.a(i5);
                if (a2 instanceof AbstractC1259r) {
                    abstractC1259rArr[i5] = (AbstractC1259r) a2;
                    i5++;
                } else {
                    throw new x("unknown object encountered in constructed BIT STRING: " + a2.getClass());
                }
            }
            return new f1(abstractC1259rArr, 1000);
        }
        if (i2 == 4) {
            v b2 = b(z2Var);
            int i7 = b2.b;
            k0[] k0VarArr = new k0[i7];
            while (i5 != i7) {
                u a3 = b2.a(i5);
                if (a3 instanceof k0) {
                    k0VarArr[i5] = (k0) a3;
                    i5++;
                } else {
                    throw new x("unknown object encountered in constructed OCTET STRING: " + a3.getClass());
                }
            }
            return new i1(k0VarArr, 1000);
        }
        if (i2 == 8) {
            t2 a4 = r2.a(b(z2Var));
            a4.getClass();
            return new q2(a4);
        }
        if (i2 == 16) {
            if (z2Var.d < 1) {
                return r2.f4369a;
            }
            if (this.b) {
                return new c3(z2Var.a());
            }
            return r2.a(b(z2Var));
        }
        if (i2 == 17) {
            v b3 = b(z2Var);
            t2 t2Var = r2.f4369a;
            if (b3.b < 1) {
                return r2.b;
            }
            return new v2(b3);
        }
        throw new IOException("unknown tag " + i2 + " encountered");
    }

    public o0 a() throws IOException {
        int read = read();
        if (read <= 0) {
            if (read != 0) {
                return null;
            }
            throw new IOException("unexpected end-of-contents marker");
        }
        int a2 = a(this, read);
        int a3 = a((InputStream) this, this.f4282a, false);
        if (a3 >= 0) {
            try {
                return a(read, a2, a3);
            } catch (IllegalArgumentException e) {
                throw new x("corrupted stream detected", e);
            }
        }
        if ((read & 32) != 0) {
            w0 w0Var = new w0(new b3(this, this.f4282a), this.f4282a, this.c);
            int i = read & 192;
            if (i != 0) {
                return w0Var.a(i, a2);
            }
            if (a2 == 3) {
                q1 q1Var = new q1(w0Var, false);
                return new f1(n3.a(q1Var), q1Var.d, 1000);
            }
            if (a2 == 4) {
                return new i1(n3.a(new r1(w0Var)), null, 1000);
            }
            if (a2 == 8) {
                try {
                    return new q2(new t2(w0Var.b()));
                } catch (IllegalArgumentException e2) {
                    throw new x(e2.getMessage(), e2);
                }
            }
            if (a2 == 16) {
                return new k1(w0Var.b());
            }
            if (a2 == 17) {
                return new m1(w0Var.b());
            }
            throw new IOException("unknown BER object encountered");
        }
        throw new IOException("indefinite-length primitive encoding encountered");
    }

    public static int a(InputStream inputStream, int i) throws IOException {
        int i2 = i & 31;
        if (i2 != 31) {
            return i2;
        }
        int read = inputStream.read();
        if (read < 31) {
            if (read < 0) {
                throw new EOFException("EOF found inside tag value.");
            }
            throw new IOException("corrupted stream - high tag number < 31 found");
        }
        int i3 = read & 127;
        if (i3 == 0) {
            throw new IOException("corrupted stream - invalid high tag number found");
        }
        while ((read & 128) != 0) {
            if ((i3 >>> 24) == 0) {
                int i4 = i3 << 7;
                int read2 = inputStream.read();
                if (read2 < 0) {
                    throw new EOFException("EOF found inside tag value.");
                }
                i3 = i4 | (read2 & 127);
                read = read2;
            } else {
                throw new IOException("Tag number more than 31 bits");
            }
        }
        return i3;
    }

    public static int a(InputStream inputStream, int i, boolean z) throws IOException {
        int read = inputStream.read();
        if ((read >>> 7) == 0) {
            return read;
        }
        if (128 == read) {
            return -1;
        }
        if (read < 0) {
            throw new EOFException("EOF found when length expected");
        }
        if (255 == read) {
            throw new IOException("invalid long form definite-length 0xFF");
        }
        int i2 = read & 127;
        int i3 = 0;
        int i4 = 0;
        do {
            int read2 = inputStream.read();
            if (read2 < 0) {
                throw new EOFException("EOF found reading length");
            }
            if ((i3 >>> 23) != 0) {
                throw new IOException("long form definite-length more than 31 bits");
            }
            i3 = (i3 << 8) + read2;
            i4++;
        } while (i4 < i2);
        if (i3 < i || z) {
            return i3;
        }
        throw new IOException("corrupted stream - out of bounds length found: " + i3 + " >= " + i);
    }

    public static o0 a(int i, z2 z2Var, byte[][] bArr) throws IOException {
        try {
            switch (i) {
                case 1:
                    return t.a(a(z2Var, bArr));
                case 2:
                    return new e0(z2Var.a(), false);
                case 3:
                    return AbstractC1259r.a(z2Var.a());
                case 4:
                    return new c2(z2Var.a());
                case 5:
                    if (z2Var.a().length == 0) {
                        return a2.f4272a;
                    }
                    throw new IllegalStateException("malformed NULL encoding encountered");
                case 6:
                    int i2 = z2Var.d;
                    ConcurrentMap<j0.a, j0> concurrentMap = j0.c;
                    if (i2 <= 4096) {
                        return j0.a(a(z2Var, bArr), true);
                    }
                    throw new IllegalArgumentException("exceeded OID contents length limit");
                case 7:
                    return new i0(new y1(z2Var.a(), false));
                case 8:
                case 9:
                case 11:
                case 15:
                case 16:
                case 17:
                case 29:
                default:
                    throw new IOException("unknown tag " + i + " encountered");
                case 10:
                    return w.a(a(z2Var, bArr), true);
                case 12:
                    return new k2(z2Var.a(), false);
                case 13:
                    int i3 = z2Var.d;
                    ConcurrentMap<j0.a, q0> concurrentMap2 = q0.c;
                    if (i3 <= 4096) {
                        return q0.a(a(z2Var, bArr), true);
                    }
                    throw new IllegalArgumentException("exceeded relative OID contents length limit");
                case 14:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                    throw new IOException("unsupported tag " + i + " encountered");
                case 18:
                    return new b2(z2Var.a(), false);
                case 19:
                    return new f2(z2Var.a(), false);
                case 20:
                    return new i2(z2Var.a(), false);
                case 21:
                    return new m2(z2Var.a(), false);
                case 22:
                    return new z1(z2Var.a(), false);
                case 23:
                    return new z0(z2Var.a());
                case 24:
                    return new a0(z2Var.a());
                case 25:
                    return new y1(z2Var.a(), false);
                case 26:
                    return new n2(z2Var.a(), false);
                case 27:
                    return new w1(z2Var.a(), false);
                case 28:
                    return new l2(z2Var.a(), false);
                case 30:
                    return new s1(a(z2Var));
            }
        } catch (IllegalArgumentException e) {
            throw new x(e.getMessage(), e);
        } catch (IllegalStateException e2) {
            throw new x(e2.getMessage(), e2);
        }
    }
}
