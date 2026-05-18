package com.geetest.gtc4;

import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    public final o5 f4436a;
    public final int b;
    public final byte[][] c;

    public c0(o5 o5Var, int i, byte[][] bArr) {
        this.f4436a = o5Var;
        this.b = i;
        this.c = bArr;
    }

    public final k1 a(int i, int i2) {
        g a2 = a();
        int i3 = a2.b;
        if (i3 == 1) {
            return new k1(3, i, i2, a2.a(0));
        }
        g1 g1Var = d1.f4443a;
        if (i3 >= 1) {
            g1Var = new g1(a2);
        }
        return new k1(4, i, i2, g1Var);
    }

    public final g a() {
        int read = this.f4436a.read();
        if (read < 0) {
            return new g(0);
        }
        g gVar = new g(10);
        do {
            f a2 = a(read);
            if (a2 instanceof i5) {
                gVar.a(((i5) a2).b());
            } else {
                gVar.a(a2.d());
            }
            read = this.f4436a.read();
        } while (read >= 0);
        return gVar;
    }

    public final f a(int i) {
        o5 o5Var = this.f4436a;
        if (o5Var instanceof j5) {
            j5 j5Var = (j5) o5Var;
            j5Var.f = false;
            j5Var.b();
        }
        int a2 = m.a(this.f4436a, i);
        int a3 = m.a(this.f4436a, this.b, a2 == 3 || a2 == 4 || a2 == 16 || a2 == 17 || a2 == 8);
        if (a3 < 0) {
            if ((i & 32) != 0) {
                c0 c0Var = new c0(new j5(this.f4436a, this.b), this.b, this.c);
                int i2 = i & 192;
                if (i2 != 0) {
                    return new l1(i2, a2, c0Var);
                }
                if (a2 == 3) {
                    return new c1(c0Var);
                }
                if (a2 == 4) {
                    return new f1(c0Var);
                }
                if (a2 == 8) {
                    return new b2(c0Var);
                }
                if (a2 == 16) {
                    return new h1(c0Var);
                }
                if (a2 == 17) {
                    return new j1(c0Var);
                }
                throw new i("unknown BER object encountered: 0x" + Integer.toHexString(a2));
            }
            throw new IOException("indefinite-length primitive encoding encountered");
        }
        h3 h3Var = new h3(this.f4436a, a3, this.b);
        if ((i & 224) == 0) {
            if (a2 == 3) {
                return new v2(h3Var);
            }
            if (a2 == 4) {
                return new j2(h3Var);
            }
            if (a2 == 8) {
                throw new i("externals must use constructed encoding (see X.690 8.18)");
            }
            if (a2 == 16) {
                throw new i("sets must use constructed encoding (see X.690 8.11.1/8.12.1)");
            }
            if (a2 != 17) {
                try {
                    return m.a(a2, h3Var, this.c);
                } catch (IllegalArgumentException e) {
                    throw new i("corrupted stream detected", e);
                }
            }
            throw new i("sequences must use constructed encoding (see X.690 8.9.1/8.10.1)");
        }
        c0 c0Var2 = new c0(h3Var, h3Var.b, this.c);
        int i3 = i & 192;
        if (i3 != 0) {
            return new e3(i3, a2, (i & 32) != 0, c0Var2);
        }
        if (a2 == 3) {
            return new c1(c0Var2);
        }
        if (a2 == 4) {
            return new f1(c0Var2);
        }
        if (a2 == 8) {
            return new b2(c0Var2);
        }
        if (a2 == 16) {
            return new a3(c0Var2);
        }
        if (a2 == 17) {
            return new c3(c0Var2);
        }
        throw new i("unknown DL object encountered: 0x" + Integer.toHexString(a2));
    }
}
