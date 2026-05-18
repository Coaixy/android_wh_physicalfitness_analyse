package com.opos.exoplayer.core.c;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface l {

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final m f7700a;
        public final m b;

        public a(m mVar) {
            this(mVar, mVar);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f7700a.equals(aVar.f7700a) && this.b.equals(aVar.b);
        }

        public int hashCode() {
            return (this.f7700a.hashCode() * 31) + this.b.hashCode();
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("[");
            sb.append(this.f7700a);
            if (this.f7700a.equals(this.b)) {
                str = "";
            } else {
                str = ", " + this.b;
            }
            sb.append(str);
            sb.append("]");
            return sb.toString();
        }

        public a(m mVar, m mVar2) {
            this.f7700a = (m) com.opos.exoplayer.core.i.a.a(mVar);
            this.b = (m) com.opos.exoplayer.core.i.a.a(mVar2);
        }
    }

    public static final class b implements l {

        /* renamed from: a, reason: collision with root package name */
        private final long f7701a;
        private final a b;

        public b(long j) {
            this(j, 0L);
        }

        @Override // com.opos.exoplayer.core.c.l
        public boolean a() {
            return false;
        }

        @Override // com.opos.exoplayer.core.c.l
        public long b() {
            return this.f7701a;
        }

        public b(long j, long j2) {
            this.f7701a = j;
            this.b = new a(j2 == 0 ? m.f7702a : new m(0L, j2));
        }

        @Override // com.opos.exoplayer.core.c.l
        public a b(long j) {
            return this.b;
        }
    }

    boolean a();

    long b();

    a b(long j);
}
