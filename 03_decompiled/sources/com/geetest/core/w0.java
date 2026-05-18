package com.geetest.core;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class w0 {

    /* renamed from: a, reason: collision with root package name */
    public final InputStream f4387a;
    public final int b;
    public final byte[][] c;

    public w0(InputStream inputStream, int i, byte[][] bArr) {
        this.f4387a = inputStream;
        this.b = i;
        this.c = bArr;
    }

    public u a() throws IOException {
        int read = this.f4387a.read();
        if (read < 0) {
            return null;
        }
        return a(read);
    }

    public v b() throws IOException {
        int read = this.f4387a.read();
        if (read < 0) {
            return new v(0);
        }
        v vVar = new v(10);
        do {
            u a2 = a(read);
            if (a2 instanceof a3) {
                vVar.a(((a3) a2).b());
            } else {
                vVar.a(a2.d());
            }
            read = this.f4387a.read();
        } while (read >= 0);
        return vVar;
    }

    public o0 a(int i, int i2) throws IOException {
        v b = b();
        int i3 = b.b;
        if (i3 == 1) {
            return new o1(3, i, i2, b.a(0));
        }
        k1 k1Var = h1.f4311a;
        if (i3 >= 1) {
            k1Var = new k1(b);
        }
        return new o1(4, i, i2, k1Var);
    }

    public u a(int i) throws IOException {
        InputStream inputStream = this.f4387a;
        if (inputStream instanceof b3) {
            b3 b3Var = (b3) inputStream;
            b3Var.f = false;
            b3Var.a();
        }
        int a2 = d0.a(this.f4387a, i);
        int a3 = d0.a(this.f4387a, this.b, a2 == 3 || a2 == 4 || a2 == 16 || a2 == 17 || a2 == 8);
        if (a3 < 0) {
            if ((i & 32) != 0) {
                w0 w0Var = new w0(new b3(this.f4387a, this.b), this.b, this.c);
                int i2 = i & 192;
                if (i2 != 0) {
                    return new p1(i2, a2, w0Var);
                }
                if (a2 == 3) {
                    return new g1(w0Var);
                }
                if (a2 == 4) {
                    return new j1(w0Var);
                }
                if (a2 == 8) {
                    return new v1(w0Var);
                }
                if (a2 == 16) {
                    return new l1(w0Var);
                }
                if (a2 == 17) {
                    return new n1(w0Var);
                }
                throw new x("unknown BER object encountered: 0x" + Integer.toHexString(a2));
            }
            throw new IOException("indefinite-length primitive encoding encountered");
        }
        z2 z2Var = new z2(this.f4387a, a3, this.b);
        if ((i & 224) == 0) {
            if (a2 == 3) {
                return new p2(z2Var);
            }
            if (a2 == 4) {
                return new d2(z2Var);
            }
            if (a2 == 8) {
                throw new x("externals must use constructed encoding (see X.690 8.18)");
            }
            if (a2 == 16) {
                throw new x("sets must use constructed encoding (see X.690 8.11.1/8.12.1)");
            }
            if (a2 != 17) {
                try {
                    return d0.a(a2, z2Var, this.c);
                } catch (IllegalArgumentException e) {
                    throw new x("corrupted stream detected", e);
                }
            }
            throw new x("sequences must use constructed encoding (see X.690 8.9.1/8.10.1)");
        }
        w0 w0Var2 = new w0(z2Var, z2Var.b, this.c);
        int i3 = i & 192;
        if (i3 != 0) {
            return new y2(i3, a2, (i & 32) != 0, w0Var2);
        }
        if (a2 == 3) {
            return new g1(w0Var2);
        }
        if (a2 == 4) {
            return new j1(w0Var2);
        }
        if (a2 == 8) {
            return new v1(w0Var2);
        }
        if (a2 == 16) {
            return new u2(w0Var2);
        }
        if (a2 == 17) {
            return new w2(w0Var2);
        }
        throw new x("unknown DL object encountered: 0x" + Integer.toHexString(a2));
    }
}
