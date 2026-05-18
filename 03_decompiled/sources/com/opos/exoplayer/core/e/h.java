package com.opos.exoplayer.core.e;

import androidx.annotation.Nullable;
import com.opos.exoplayer.core.Format;
import com.opos.exoplayer.core.c.n;
import com.opos.exoplayer.core.e.g;
import com.opos.exoplayer.core.i.p;
import java.io.EOFException;
import java.nio.ByteBuffer;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class h implements com.opos.exoplayer.core.c.n {

    /* renamed from: a, reason: collision with root package name */
    private final com.opos.exoplayer.core.h.b f7730a;
    private final int b;
    private final g c;
    private final g.a d;
    private final p e;
    private b f;
    private b g;
    private b h;
    private Format i;
    private boolean j;
    private Format k;
    private long l;
    private long m;
    private boolean n;
    private a o;

    public interface a {
        void a(Format format);
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final long f7731a;
        public final long b;
        public boolean c;

        @Nullable
        public com.opos.exoplayer.core.h.a d;

        @Nullable
        public b e;

        public b(long j, int i) {
            this.f7731a = j;
            this.b = j + i;
        }

        public int a(long j) {
            return ((int) (j - this.f7731a)) + this.d.b;
        }

        public b a() {
            this.d = null;
            b bVar = this.e;
            this.e = null;
            return bVar;
        }

        public void a(com.opos.exoplayer.core.h.a aVar, b bVar) {
            this.d = aVar;
            this.e = bVar;
            this.c = true;
        }
    }

    public h(com.opos.exoplayer.core.h.b bVar) {
        this.f7730a = bVar;
        int c = bVar.c();
        this.b = c;
        this.c = new g();
        this.d = new g.a();
        this.e = new p(32);
        b bVar2 = new b(0L, c);
        this.f = bVar2;
        this.g = bVar2;
        this.h = bVar2;
    }

    private int a(int i) {
        b bVar = this.h;
        if (!bVar.c) {
            bVar.a(this.f7730a.a(), new b(this.h.b, this.b));
        }
        return Math.min(i, (int) (this.h.b - this.m));
    }

    public int b() {
        return this.c.a();
    }

    public boolean c() {
        return this.c.c();
    }

    public int d() {
        return this.c.b();
    }

    public Format e() {
        return this.c.d();
    }

    public long f() {
        return this.c.e();
    }

    public void g() {
        this.c.f();
        this.g = this.f;
    }

    public void h() {
        b(this.c.h());
    }

    public int i() {
        return this.c.g();
    }

    @Override // com.opos.exoplayer.core.c.n
    public int a(com.opos.exoplayer.core.c.f fVar, int i, boolean z) {
        int a2 = a(i);
        b bVar = this.h;
        int a3 = fVar.a(bVar.d.f7808a, bVar.a(this.m), a2);
        if (a3 != -1) {
            b(a3);
            return a3;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    public int b(long j, boolean z, boolean z2) {
        return this.c.a(j, z, z2);
    }

    private void b(int i) {
        long j = this.m + i;
        this.m = j;
        b bVar = this.h;
        if (j == bVar.b) {
            this.h = bVar.e;
        }
    }

    public int a(com.opos.exoplayer.core.l lVar, com.opos.exoplayer.core.b.e eVar, boolean z, boolean z2, long j) {
        int a2 = this.c.a(lVar, eVar, z, z2, this.i, this.d);
        if (a2 == -5) {
            this.i = lVar.f7850a;
            return -5;
        }
        if (a2 != -4) {
            if (a2 == -3) {
                return -3;
            }
            throw new IllegalStateException();
        }
        if (!eVar.c()) {
            if (eVar.c < j) {
                eVar.b(Integer.MIN_VALUE);
            }
            if (eVar.g()) {
                a(eVar, this.d);
            }
            eVar.e(this.d.f7729a);
            g.a aVar = this.d;
            a(aVar.b, eVar.b, aVar.f7729a);
        }
        return -4;
    }

    private static Format a(Format format, long j) {
        if (format == null) {
            return null;
        }
        if (j == 0) {
            return format;
        }
        long j2 = format.w;
        return j2 != Long.MAX_VALUE ? format.a(j2 + j) : format;
    }

    private void b(long j) {
        b bVar;
        if (j == -1) {
            return;
        }
        while (true) {
            bVar = this.f;
            if (j < bVar.b) {
                break;
            }
            this.f7730a.a(bVar.d);
            this.f = this.f.a();
        }
        if (this.g.f7731a < bVar.f7731a) {
            this.g = bVar;
        }
    }

    public void a() {
        a(false);
    }

    private void a(long j) {
        while (true) {
            b bVar = this.g;
            if (j < bVar.b) {
                return;
            } else {
                this.g = bVar.e;
            }
        }
    }

    @Override // com.opos.exoplayer.core.c.n
    public void a(long j, int i, int i2, int i3, n.a aVar) {
        if (this.j) {
            a(this.k);
        }
        if (this.n) {
            if ((i & 1) == 0 || !this.c.b(j)) {
                return;
            } else {
                this.n = false;
            }
        }
        this.c.a(j + this.l, i, (this.m - i2) - i3, i2, aVar);
    }

    private void a(long j, ByteBuffer byteBuffer, int i) {
        a(j);
        while (i > 0) {
            int min = Math.min(i, (int) (this.g.b - j));
            b bVar = this.g;
            byteBuffer.put(bVar.d.f7808a, bVar.a(j), min);
            i -= min;
            j += min;
            b bVar2 = this.g;
            if (j == bVar2.b) {
                this.g = bVar2.e;
            }
        }
    }

    public void a(long j, boolean z, boolean z2) {
        b(this.c.b(j, z, z2));
    }

    private void a(long j, byte[] bArr, int i) {
        a(j);
        int i2 = i;
        while (i2 > 0) {
            int min = Math.min(i2, (int) (this.g.b - j));
            b bVar = this.g;
            System.arraycopy(bVar.d.f7808a, bVar.a(j), bArr, i - i2, min);
            i2 -= min;
            j += min;
            b bVar2 = this.g;
            if (j == bVar2.b) {
                this.g = bVar2.e;
            }
        }
    }

    @Override // com.opos.exoplayer.core.c.n
    public void a(Format format) {
        Format a2 = a(format, this.l);
        boolean a3 = this.c.a(a2);
        this.k = format;
        this.j = false;
        a aVar = this.o;
        if (aVar == null || !a3) {
            return;
        }
        aVar.a(a2);
    }

    private void a(com.opos.exoplayer.core.b.e eVar, g.a aVar) {
        long j = aVar.b;
        int i = 1;
        this.e.a(1);
        a(j, this.e.f7840a, 1);
        long j2 = j + 1;
        byte b2 = this.e.f7840a[0];
        boolean z = (b2 & 128) != 0;
        int i2 = b2 & Byte.MAX_VALUE;
        com.opos.exoplayer.core.b.b bVar = eVar.f7605a;
        if (bVar.f7602a == null) {
            bVar.f7602a = new byte[16];
        }
        a(j2, bVar.f7602a, i2);
        long j3 = j2 + i2;
        if (z) {
            this.e.a(2);
            a(j3, this.e.f7840a, 2);
            j3 += 2;
            i = this.e.h();
        }
        int i3 = i;
        com.opos.exoplayer.core.b.b bVar2 = eVar.f7605a;
        int[] iArr = bVar2.d;
        if (iArr == null || iArr.length < i3) {
            iArr = new int[i3];
        }
        int[] iArr2 = iArr;
        int[] iArr3 = bVar2.e;
        if (iArr3 == null || iArr3.length < i3) {
            iArr3 = new int[i3];
        }
        int[] iArr4 = iArr3;
        if (z) {
            int i4 = i3 * 6;
            this.e.a(i4);
            a(j3, this.e.f7840a, i4);
            j3 += i4;
            this.e.c(0);
            for (int i5 = 0; i5 < i3; i5++) {
                iArr2[i5] = this.e.h();
                iArr4[i5] = this.e.u();
            }
        } else {
            iArr2[0] = 0;
            iArr4[0] = aVar.f7729a - ((int) (j3 - aVar.b));
        }
        n.a aVar2 = aVar.c;
        com.opos.exoplayer.core.b.b bVar3 = eVar.f7605a;
        bVar3.a(i3, iArr2, iArr4, aVar2.b, bVar3.f7602a, aVar2.f7703a, aVar2.c, aVar2.d);
        long j4 = aVar.b;
        int i6 = (int) (j3 - j4);
        aVar.b = j4 + i6;
        aVar.f7729a -= i6;
    }

    public void a(a aVar) {
        this.o = aVar;
    }

    private void a(b bVar) {
        if (bVar.c) {
            b bVar2 = this.h;
            boolean z = bVar2.c;
            int i = (z ? 1 : 0) + (((int) (bVar2.f7731a - bVar.f7731a)) / this.b);
            com.opos.exoplayer.core.h.a[] aVarArr = new com.opos.exoplayer.core.h.a[i];
            for (int i2 = 0; i2 < i; i2++) {
                aVarArr[i2] = bVar.d;
                bVar = bVar.a();
            }
            this.f7730a.a(aVarArr);
        }
    }

    @Override // com.opos.exoplayer.core.c.n
    public void a(p pVar, int i) {
        while (i > 0) {
            int a2 = a(i);
            b bVar = this.h;
            pVar.a(bVar.d.f7808a, bVar.a(this.m), a2);
            i -= a2;
            b(a2);
        }
    }

    public void a(boolean z) {
        this.c.a(z);
        a(this.f);
        b bVar = new b(0L, this.b);
        this.f = bVar;
        this.g = bVar;
        this.h = bVar;
        this.m = 0L;
        this.f7730a.b();
    }
}
