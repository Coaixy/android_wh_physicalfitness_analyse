package com.opos.exoplayer.core;

import android.util.Pair;
import com.opos.exoplayer.core.e.a.a;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class z {

    /* renamed from: a, reason: collision with root package name */
    public static final z f7899a = new c();

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public Object f7900a;
        public Object b;
        public int c;
        public long d;
        private long e;
        private com.opos.exoplayer.core.e.a.a f;

        public int a(int i, int i2) {
            return this.f.d[i].a(i2);
        }

        public int b(int i) {
            return this.f.d[i].a();
        }

        public long c() {
            return this.e;
        }

        public int d() {
            return this.f.b;
        }

        public long e() {
            return this.f.e;
        }

        public int a(long j) {
            return this.f.a(j);
        }

        public int b(long j) {
            return this.f.b(j);
        }

        public long c(int i, int i2) {
            a.C0892a c0892a = this.f.d[i];
            if (c0892a.f7718a != -1) {
                return c0892a.d[i2];
            }
            return -9223372036854775807L;
        }

        public int d(int i) {
            return this.f.d[i].f7718a;
        }

        public long a() {
            return this.d;
        }

        public long b() {
            return com.opos.exoplayer.core.b.a(this.e);
        }

        public boolean c(int i) {
            return !this.f.d[i].b();
        }

        public long a(int i) {
            return this.f.c[i];
        }

        public boolean b(int i, int i2) {
            a.C0892a c0892a = this.f.d[i];
            return (c0892a.f7718a == -1 || c0892a.c[i2] == 0) ? false : true;
        }

        public a a(Object obj, Object obj2, int i, long j, long j2) {
            return a(obj, obj2, i, j, j2, com.opos.exoplayer.core.e.a.a.f7716a);
        }

        public a a(Object obj, Object obj2, int i, long j, long j2, com.opos.exoplayer.core.e.a.a aVar) {
            this.f7900a = obj;
            this.b = obj2;
            this.c = i;
            this.d = j;
            this.e = j2;
            this.f = aVar;
            return this;
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public Object f7901a;
        public long b;
        public long c;
        public boolean d;
        public boolean e;
        public int f;
        public int g;
        public long h;
        public long i;
        public long j;

        public long a() {
            return this.h;
        }

        public long b() {
            return com.opos.exoplayer.core.b.a(this.i);
        }

        public long c() {
            return this.j;
        }

        public b a(Object obj, long j, long j2, boolean z, boolean z2, long j3, long j4, int i, int i2, long j5) {
            this.f7901a = obj;
            this.b = j;
            this.c = j2;
            this.d = z;
            this.e = z2;
            this.h = j3;
            this.i = j4;
            this.f = i;
            this.g = i2;
            this.j = j5;
            return this;
        }
    }

    public static class c extends z {
        @Override // com.opos.exoplayer.core.z
        public int a(Object obj) {
            return -1;
        }

        @Override // com.opos.exoplayer.core.z
        public int b() {
            return 0;
        }

        @Override // com.opos.exoplayer.core.z
        public int c() {
            return 0;
        }

        @Override // com.opos.exoplayer.core.z
        public a a(int i, a aVar, boolean z) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.opos.exoplayer.core.z
        public b a(int i, b bVar, boolean z, long j) {
            throw new IndexOutOfBoundsException();
        }
    }

    public int a(int i, int i2, boolean z) {
        if (i2 == 0) {
            if (i == a(z)) {
                return -1;
            }
            return i + 1;
        }
        if (i2 == 1) {
            return i;
        }
        if (i2 == 2) {
            return i == a(z) ? b(z) : i + 1;
        }
        throw new IllegalStateException();
    }

    public abstract int a(Object obj);

    public abstract a a(int i, a aVar, boolean z);

    public abstract b a(int i, b bVar, boolean z, long j);

    public abstract int b();

    public int b(int i, int i2, boolean z) {
        if (i2 == 0) {
            if (i == b(z)) {
                return -1;
            }
            return i - 1;
        }
        if (i2 == 1) {
            return i;
        }
        if (i2 == 2) {
            return i == b(z) ? a(z) : i - 1;
        }
        throw new IllegalStateException();
    }

    public abstract int c();

    public final int a(int i, a aVar, b bVar, int i2, boolean z) {
        int i3 = a(i, aVar).c;
        if (a(i3, bVar).g != i) {
            return i + 1;
        }
        int a2 = a(i3, i2, z);
        if (a2 == -1) {
            return -1;
        }
        return a(a2, bVar).f;
    }

    public int b(boolean z) {
        return a() ? -1 : 0;
    }

    public int a(boolean z) {
        if (a()) {
            return -1;
        }
        return b() - 1;
    }

    public final boolean b(int i, a aVar, b bVar, int i2, boolean z) {
        return a(i, aVar, bVar, i2, z) == -1;
    }

    public final Pair<Integer, Long> a(b bVar, a aVar, int i, long j) {
        return a(bVar, aVar, i, j, 0L);
    }

    public final Pair<Integer, Long> a(b bVar, a aVar, int i, long j, long j2) {
        com.opos.exoplayer.core.i.a.a(i, 0, b());
        a(i, bVar, false, j2);
        if (j == -9223372036854775807L) {
            j = bVar.a();
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = bVar.f;
        long c2 = bVar.c() + j;
        while (true) {
            long a2 = a(i2, aVar).a();
            if (a2 == -9223372036854775807L || c2 < a2 || i2 >= bVar.g) {
                break;
            }
            c2 -= a2;
            i2++;
        }
        return Pair.create(Integer.valueOf(i2), Long.valueOf(c2));
    }

    public final a a(int i, a aVar) {
        return a(i, aVar, false);
    }

    public final b a(int i, b bVar) {
        return a(i, bVar, false);
    }

    public final b a(int i, b bVar, boolean z) {
        return a(i, bVar, z, 0L);
    }

    public final boolean a() {
        return b() == 0;
    }
}
