package com.geetest.gtc4;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class m extends FilterInputStream {

    /* renamed from: a, reason: collision with root package name */
    public final int f4484a;
    public final boolean b;
    public final byte[][] c;

    public m(byte[] bArr) {
        this(new ByteArrayInputStream(bArr), bArr.length, false);
    }

    public static char[] a(h3 h3Var) {
        int i = h3Var.d;
        if ((i & 1) != 0) {
            throw new IOException("malformed BMPString encoding encountered");
        }
        int i2 = i / 2;
        char[] cArr = new char[i2];
        byte[] bArr = new byte[8];
        int i3 = 0;
        int i4 = 0;
        while (i >= 8) {
            if (l7.a(h3Var, bArr, 8) != 8) {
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
            if (l7.a(h3Var, bArr, i) != i) {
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
        if (h3Var.d == 0 && i2 == i4) {
            return cArr;
        }
        throw new IllegalStateException();
    }

    public final g b(h3 h3Var) {
        m mVar;
        w a2;
        int i = h3Var.d;
        if (i >= 1 && (a2 = (mVar = new m(h3Var, i, this.b, this.c)).a()) != null) {
            g gVar = new g(10);
            do {
                gVar.a(a2);
                a2 = mVar.a();
            } while (a2 != null);
            return gVar;
        }
        return new g(0);
    }

    public m(ByteArrayInputStream byteArrayInputStream, int i, boolean z) {
        super(byteArrayInputStream);
        this.f4484a = i;
        this.b = z;
        this.c = new byte[11][];
    }

    public m(h3 h3Var, int i, boolean z, byte[][] bArr) {
        super(h3Var);
        this.f4484a = i;
        this.b = z;
        this.c = bArr;
    }

    public static byte[] a(h3 h3Var, byte[][] bArr) {
        int i = h3Var.d;
        if (i >= bArr.length) {
            return h3Var.b();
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
            int i2 = h3Var.b;
            if (i < i2) {
                int a2 = i - l7.a(h3Var.f4496a, bArr2, bArr2.length);
                h3Var.d = a2;
                if (a2 == 0) {
                    h3Var.a();
                } else {
                    throw new EOFException("DEF length " + h3Var.c + " object truncated by " + h3Var.d);
                }
            } else {
                throw new IOException("corrupted stream - out of bounds length found: " + h3Var.d + " >= " + i2);
            }
        }
        return bArr2;
    }

    public final w a(int i, int i2, int i3) {
        h3 h3Var = new h3(this, i3, this.f4484a);
        if ((i & 224) == 0) {
            return a(i2, h3Var, this.c);
        }
        int i4 = i & 192;
        int i5 = 0;
        if (i4 != 0) {
            if ((i & 32) != 0) {
                g b = b(h3Var);
                int i6 = b.b;
                if (i6 == 1) {
                    return new d3(3, i4, i2, b.a(0));
                }
                z2 z2Var = x2.f4540a;
                if (i6 >= 1) {
                    z2Var = new z2(b);
                }
                return new d3(4, i4, i2, z2Var);
            }
            return new d3(4, i4, i2, new i2(h3Var.b()));
        }
        if (i2 == 3) {
            g b2 = b(h3Var);
            int i7 = b2.b;
            b[] bVarArr = new b[i7];
            while (i5 != i7) {
                f a2 = b2.a(i5);
                if (a2 instanceof b) {
                    bVarArr[i5] = (b) a2;
                    i5++;
                } else {
                    throw new i("unknown object encountered in constructed BIT STRING: " + a2.getClass());
                }
            }
            return new b1(bVarArr);
        }
        if (i2 == 4) {
            g b3 = b(h3Var);
            int i8 = b3.b;
            s[] sVarArr = new s[i8];
            while (i5 != i8) {
                f a3 = b3.a(i5);
                if (a3 instanceof s) {
                    sVarArr[i5] = (s) a3;
                    i5++;
                } else {
                    throw new i("unknown object encountered in constructed OCTET STRING: " + a3.getClass());
                }
            }
            return new e1(sVarArr);
        }
        if (i2 == 8) {
            g b4 = b(h3Var);
            z2 z2Var2 = x2.f4540a;
            if (b4.b >= 1) {
                z2Var2 = new z2(b4);
            }
            return new w2(z2Var2);
        }
        if (i2 != 16) {
            if (i2 == 17) {
                return x2.a(b(h3Var));
            }
            throw new IOException("unknown tag " + i2 + " encountered");
        }
        if (h3Var.d < 1) {
            return x2.f4540a;
        }
        if (this.b) {
            return new l5(h3Var.b());
        }
        g b5 = b(h3Var);
        return b5.b < 1 ? x2.f4540a : new z2(b5);
    }

    public final w a() {
        int read = read();
        if (read <= 0) {
            if (read != 0) {
                return null;
            }
            throw new IOException("unexpected end-of-contents marker");
        }
        int a2 = a(this, read);
        int a3 = a((InputStream) this, this.f4484a, false);
        if (a3 >= 0) {
            try {
                return a(read, a2, a3);
            } catch (IllegalArgumentException e) {
                throw new i("corrupted stream detected", e);
            }
        }
        if ((read & 32) != 0) {
            c0 c0Var = new c0(new j5(this, this.f4484a), this.f4484a, this.c);
            int i = read & 192;
            if (i != 0) {
                return c0Var.a(i, a2);
            }
            if (a2 == 3) {
                t1 t1Var = new t1(c0Var);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[4096];
                while (true) {
                    int read2 = t1Var.read(bArr, 0, 4096);
                    if (read2 >= 0) {
                        byteArrayOutputStream.write(bArr, 0, read2);
                    } else {
                        return new b1(byteArrayOutputStream.toByteArray(), t1Var.c);
                    }
                }
            } else {
                if (a2 != 4) {
                    if (a2 == 8) {
                        try {
                            return new w2(new z2(c0Var.a()));
                        } catch (IllegalArgumentException e2) {
                            throw new i(e2.getMessage(), e2);
                        }
                    }
                    if (a2 == 16) {
                        return new g1(c0Var.a());
                    }
                    if (a2 == 17) {
                        return new i1(c0Var.a());
                    }
                    throw new IOException("unknown BER object encountered");
                }
                u1 u1Var = new u1(c0Var);
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                byte[] bArr2 = new byte[4096];
                while (true) {
                    int read3 = u1Var.read(bArr2, 0, 4096);
                    if (read3 >= 0) {
                        byteArrayOutputStream2.write(bArr2, 0, read3);
                    } else {
                        return new e1(byteArrayOutputStream2.toByteArray());
                    }
                }
            }
        } else {
            throw new IOException("indefinite-length primitive encoding encountered");
        }
    }

    public static int a(InputStream inputStream, int i) {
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

    public static int a(InputStream inputStream, int i, boolean z) {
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

    public static w a(int i, h3 h3Var, byte[][] bArr) {
        e eVar;
        try {
            switch (i) {
                case 1:
                    byte[] a2 = a(h3Var, bArr);
                    if (a2.length == 1) {
                        byte b = a2[0];
                        if (b == -1) {
                            eVar = e.c;
                        } else {
                            if (b != 0) {
                                return new e(b);
                            }
                            eVar = e.b;
                        }
                        return eVar;
                    }
                    throw new IllegalArgumentException("BOOLEAN value should have 1 byte in it");
                case 2:
                    return new n(h3Var.b());
                case 3:
                    return b.a(h3Var.b());
                case 4:
                    return new i2(h3Var.b());
                case 5:
                    if (h3Var.b().length == 0) {
                        return g2.f4459a;
                    }
                    throw new IllegalStateException("malformed NULL encoding encountered");
                case 6:
                    int i2 = h3Var.d;
                    ConcurrentHashMap concurrentHashMap = q.c;
                    if (i2 <= 4096) {
                        byte[] a3 = a(h3Var, bArr);
                        if (a3.length <= 4096) {
                            q qVar = (q) concurrentHashMap.get(new p(a3));
                            if (qVar != null) {
                                return qVar;
                            }
                            if (x.a(a3)) {
                                return new q(o0.a(a3));
                            }
                            throw new IllegalArgumentException("invalid OID contents");
                        }
                        throw new IllegalArgumentException("exceeded OID contents length limit");
                    }
                    throw new IllegalArgumentException("exceeded OID contents length limit");
                case 7:
                    return new o(new e2(h3Var.b()));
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
                    return h.a(a(h3Var, bArr), true);
                case 12:
                    return new q2(h3Var.b());
                case 13:
                    int i3 = h3Var.d;
                    ConcurrentHashMap concurrentHashMap2 = x.c;
                    if (i3 <= 4096) {
                        byte[] a4 = a(h3Var, bArr);
                        if (a4.length <= 4096) {
                            x xVar = (x) concurrentHashMap2.get(new p(a4));
                            if (xVar != null) {
                                return xVar;
                            }
                            if (x.a(a4)) {
                                return new x(o0.a(a4));
                            }
                            throw new IllegalArgumentException("invalid relative OID contents");
                        }
                        throw new IllegalArgumentException("exceeded relative OID contents length limit");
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
                    return new h2(h3Var.b());
                case 19:
                    return new l2(h3Var.b());
                case 20:
                    return new o2(h3Var.b());
                case 21:
                    return new s2(h3Var.b());
                case 22:
                    return new f2(h3Var.b());
                case 23:
                    return new e0(h3Var.b());
                case 24:
                    return new k(h3Var.b());
                case 25:
                    return new e2(h3Var.b());
                case 26:
                    return new t2(h3Var.b());
                case 27:
                    return new c2(h3Var.b());
                case 28:
                    return new r2(h3Var.b());
                case 30:
                    return new y1(a(h3Var));
            }
        } catch (IllegalArgumentException e) {
            throw new i(e.getMessage(), e);
        } catch (IllegalStateException e2) {
            throw new i(e2.getMessage(), e2);
        }
    }
}
