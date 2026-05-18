package com.opos.exoplayer.core.e;

import androidx.annotation.Nullable;
import com.opos.exoplayer.core.z;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface e {

    public interface a {
        void a(e eVar, z zVar, @Nullable Object obj);
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final int f7721a;
        public final int b;
        public final int c;
        public final long d;

        public b(int i) {
            this(i, -1L);
        }

        public b a(int i) {
            return this.f7721a == i ? this : new b(i, this.b, this.c, this.d);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            return this.f7721a == bVar.f7721a && this.b == bVar.b && this.c == bVar.c && this.d == bVar.d;
        }

        public int hashCode() {
            return ((((((this.f7721a + 527) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d);
        }

        public b(int i, int i2, int i3, long j) {
            this.f7721a = i;
            this.b = i2;
            this.c = i3;
            this.d = j;
        }

        public boolean a() {
            return this.b != -1;
        }

        public b(int i, long j) {
            this(i, -1, -1, j);
        }
    }

    d a(b bVar, com.opos.exoplayer.core.h.b bVar2);

    void a();

    void a(d dVar);

    void a(com.opos.exoplayer.core.i iVar, boolean z, a aVar);

    void b();
}
