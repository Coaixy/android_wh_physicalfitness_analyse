package com.opos.exoplayer.core.c.c;

import com.opos.exoplayer.core.Format;
import com.opos.exoplayer.core.c.e;
import com.opos.exoplayer.core.c.f;
import com.opos.exoplayer.core.c.g;
import com.opos.exoplayer.core.c.h;
import com.opos.exoplayer.core.c.i;
import com.opos.exoplayer.core.c.j;
import com.opos.exoplayer.core.c.k;
import com.opos.exoplayer.core.c.l;
import com.opos.exoplayer.core.c.n;
import com.opos.exoplayer.core.drm.DrmInitData;
import com.opos.exoplayer.core.i.p;
import com.opos.exoplayer.core.i.y;
import com.opos.exoplayer.core.metadata.Metadata;
import com.opos.exoplayer.core.o;
import java.io.EOFException;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a implements e {

    /* renamed from: a, reason: collision with root package name */
    public static final h f7622a = new C0882a();
    private static final int b = y.f("Xing");
    private static final int c = y.f("Info");
    private static final int d = y.f("VBRI");
    private final int e;
    private final long f;
    private final p g;
    private final j h;
    private final i i;
    private g j;
    private n k;
    private int l;
    private Metadata m;
    private b n;
    private long o;
    private long p;
    private int q;

    /* renamed from: com.opos.exoplayer.core.c.c.a$a, reason: collision with other inner class name */
    public static class C0882a implements h {
        @Override // com.opos.exoplayer.core.c.h
        public e[] a() {
            return new e[]{new a()};
        }
    }

    public interface b extends l {
        long a(long j);
    }

    public a() {
        this(0);
    }

    private int b(f fVar) {
        if (this.q == 0) {
            fVar.a();
            if (!fVar.b(this.g.f7840a, 0, 4, true)) {
                return -1;
            }
            this.g.c(0);
            int o = this.g.o();
            if (!a(o, this.l) || j.a(o) == -1) {
                fVar.b(1);
                this.l = 0;
                return 0;
            }
            j.a(o, this.h);
            if (this.o == -9223372036854775807L) {
                this.o = this.n.a(fVar.c());
                if (this.f != -9223372036854775807L) {
                    this.o += this.f - this.n.a(0L);
                }
            }
            this.q = this.h.c;
        }
        int a2 = this.k.a(fVar, this.q, true);
        if (a2 == -1) {
            return -1;
        }
        int i = this.q - a2;
        this.q = i;
        if (i > 0) {
            return 0;
        }
        this.k.a(this.o + ((this.p * 1000000) / r14.d), 1, this.h.c, 0, null);
        this.p += this.h.g;
        this.q = 0;
        return 0;
    }

    private b d(f fVar) {
        int i;
        p pVar = new p(this.h.c);
        fVar.c(pVar.f7840a, 0, this.h.c);
        j jVar = this.h;
        int i2 = jVar.f7698a & 1;
        int i3 = jVar.e;
        if (i2 != 0) {
            if (i3 != 1) {
                i = 36;
            }
            i = 21;
        } else {
            if (i3 == 1) {
                i = 13;
            }
            i = 21;
        }
        int i4 = i;
        int a2 = a(pVar, i4);
        if (a2 != b && a2 != c) {
            if (a2 != d) {
                fVar.a();
                return null;
            }
            c a3 = c.a(fVar.d(), fVar.c(), this.h, pVar);
            fVar.b(this.h.c);
            return a3;
        }
        d a4 = d.a(fVar.d(), fVar.c(), this.h, pVar);
        if (a4 != null && !this.i.a()) {
            fVar.a();
            fVar.c(i4 + 141);
            fVar.c(this.g.f7840a, 0, 3);
            this.g.c(0);
            this.i.a(this.g.k());
        }
        fVar.b(this.h.c);
        return (a4 == null || a4.a() || a2 != c) ? a4 : e(fVar);
    }

    private b e(f fVar) {
        fVar.c(this.g.f7840a, 0, 4);
        this.g.c(0);
        j.a(this.g.o(), this.h);
        return new com.opos.exoplayer.core.c.c.b(fVar.d(), fVar.c(), this.h);
    }

    @Override // com.opos.exoplayer.core.c.e
    public int a(f fVar, k kVar) {
        if (this.l == 0) {
            try {
                a(fVar, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.n == null) {
            b d2 = d(fVar);
            this.n = d2;
            if (d2 == null || (!d2.a() && (this.e & 1) != 0)) {
                this.n = e(fVar);
            }
            this.j.a(this.n);
            n nVar = this.k;
            j jVar = this.h;
            String str = jVar.b;
            int i = jVar.e;
            int i2 = jVar.d;
            i iVar = this.i;
            nVar.a(Format.a((String) null, str, (String) null, -1, 4096, i, i2, -1, iVar.b, iVar.c, (List<byte[]>) null, (DrmInitData) null, 0, (String) null, (this.e & 2) != 0 ? null : this.m));
        }
        return b(fVar);
    }

    @Override // com.opos.exoplayer.core.c.e
    public void c() {
    }

    public a(int i) {
        this(i, -9223372036854775807L);
    }

    private static int a(p pVar, int i) {
        if (pVar.c() >= i + 4) {
            pVar.c(i);
            int o = pVar.o();
            if (o == b || o == c) {
                return o;
            }
        }
        if (pVar.c() < 40) {
            return 0;
        }
        pVar.c(36);
        int o2 = pVar.o();
        int i2 = d;
        if (o2 == i2) {
            return i2;
        }
        return 0;
    }

    private void c(f fVar) {
        int i = 0;
        while (true) {
            fVar.c(this.g.f7840a, 0, 10);
            this.g.c(0);
            if (this.g.k() != com.opos.exoplayer.core.metadata.id3.a.f7865a) {
                fVar.a();
                fVar.c(i);
                return;
            }
            this.g.d(3);
            int t = this.g.t();
            int i2 = t + 10;
            if (this.m == null) {
                byte[] bArr = new byte[i2];
                System.arraycopy(this.g.f7840a, 0, bArr, 0, 10);
                fVar.c(bArr, 10, t);
                Metadata a2 = new com.opos.exoplayer.core.metadata.id3.a((this.e & 2) != 0 ? i.f7697a : null).a(bArr, i2);
                this.m = a2;
                if (a2 != null) {
                    this.i.a(a2);
                }
            } else {
                fVar.c(t);
            }
            i += i2;
        }
    }

    public a(int i, long j) {
        this.e = i;
        this.f = j;
        this.g = new p(10);
        this.h = new j();
        this.i = new i();
        this.o = -9223372036854775807L;
    }

    @Override // com.opos.exoplayer.core.c.e
    public void a(long j, long j2) {
        this.l = 0;
        this.o = -9223372036854775807L;
        this.p = 0L;
        this.q = 0;
    }

    @Override // com.opos.exoplayer.core.c.e
    public void a(g gVar) {
        this.j = gVar;
        this.k = gVar.a(0, 1);
        this.j.a();
    }

    private static boolean a(int i, long j) {
        return ((long) (i & (-128000))) == (j & (-128000));
    }

    @Override // com.opos.exoplayer.core.c.e
    public boolean a(f fVar) {
        return a(fVar, true);
    }

    private boolean a(f fVar, boolean z) {
        int i;
        int i2;
        int a2;
        int i3 = z ? 16384 : 131072;
        fVar.a();
        if (fVar.c() == 0) {
            c(fVar);
            i = (int) fVar.b();
            if (!z) {
                fVar.b(i);
            }
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int i4 = i2;
        int i5 = i4;
        while (true) {
            if (!fVar.b(this.g.f7840a, 0, 4, i2 > 0)) {
                break;
            }
            this.g.c(0);
            int o = this.g.o();
            if ((i4 == 0 || a(o, i4)) && (a2 = j.a(o)) != -1) {
                i2++;
                if (i2 != 1) {
                    if (i2 == 4) {
                        break;
                    }
                } else {
                    j.a(o, this.h);
                    i4 = o;
                }
                fVar.c(a2 - 4);
            } else {
                int i6 = i5 + 1;
                if (i5 == i3) {
                    if (z) {
                        return false;
                    }
                    throw new o("Searched too many bytes.");
                }
                if (z) {
                    fVar.a();
                    fVar.c(i + i6);
                } else {
                    fVar.b(1);
                }
                i4 = 0;
                i5 = i6;
                i2 = 0;
            }
        }
        if (z) {
            fVar.b(i + i5);
        } else {
            fVar.a();
        }
        this.l = i4;
        return true;
    }
}
