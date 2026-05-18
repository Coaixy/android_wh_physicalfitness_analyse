package com.tianmu.e.r.q;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import com.tianmu.e.j;
import com.tianmu.e.r.q.f;
import com.tianmu.e.r.q.i;
import com.tianmu.e.w.m.a;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class h<R> implements f.a, Runnable, Comparable<h<?>>, a.f {
    private boolean A;
    private final com.tianmu.e.r.q.g<R> B = new com.tianmu.e.r.q.g<>();
    private final List<Throwable> C = new ArrayList();
    private final com.tianmu.e.w.m.c D = com.tianmu.e.w.m.c.b();
    private final d<?> E = new d<>();
    private final f F = new f();

    /* renamed from: a, reason: collision with root package name */
    private final e f10933a;
    private final Pools.Pool<h<?>> b;
    private com.tianmu.e.e c;
    private com.tianmu.e.r.h d;
    private com.tianmu.e.i e;
    private n f;
    private int g;
    private int h;
    private j i;
    private com.tianmu.e.r.k j;
    private b<R> k;
    private int l;
    private EnumC1115h m;
    private g n;
    private long o;
    private boolean p;
    private Object q;
    private Thread r;
    private com.tianmu.e.r.h s;
    private com.tianmu.e.r.h t;
    private Object u;
    private com.tianmu.e.r.a v;
    private com.tianmu.e.r.p.d<?> w;
    private volatile com.tianmu.e.r.q.f x;
    private volatile boolean y;
    private volatile boolean z;

    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final int[] f10934a;
        static final int[] b;
        static final int[] c;

        static {
            int[] iArr = new int[com.tianmu.e.r.c.values().length];
            c = iArr;
            try {
                iArr[com.tianmu.e.r.c.SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                c[com.tianmu.e.r.c.TRANSFORMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[EnumC1115h.values().length];
            b = iArr2;
            try {
                iArr2[EnumC1115h.RESOURCE_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[EnumC1115h.DATA_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[EnumC1115h.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                b[EnumC1115h.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                b[EnumC1115h.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[g.values().length];
            f10934a = iArr3;
            try {
                iArr3[g.INITIALIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f10934a[g.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f10934a[g.DECODE_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    public interface b<R> {
        void a(h<?> hVar);

        void a(q qVar);

        void a(v<R> vVar, com.tianmu.e.r.a aVar, boolean z);
    }

    public final class c<Z> implements i.a<Z> {

        /* renamed from: a, reason: collision with root package name */
        private final com.tianmu.e.r.a f10935a;
        final h b;

        public c(h hVar, com.tianmu.e.r.a aVar) {
            this.b = hVar;
            this.f10935a = aVar;
        }

        @Override // com.tianmu.e.r.q.i.a
        @NonNull
        public v<Z> a(@NonNull v<Z> vVar) {
            return this.b.a(this.f10935a, vVar);
        }
    }

    public static class d<Z> {

        /* renamed from: a, reason: collision with root package name */
        private com.tianmu.e.r.h f10936a;
        private com.tianmu.e.r.n<Z> b;
        private u<Z> c;

        public void a() {
            this.f10936a = null;
            this.b = null;
            this.c = null;
        }

        public boolean b() {
            return this.c != null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public <X> void a(com.tianmu.e.r.h hVar, com.tianmu.e.r.n<X> nVar, u<X> uVar) {
            this.f10936a = hVar;
            this.b = nVar;
            this.c = uVar;
        }

        public void a(e eVar, com.tianmu.e.r.k kVar) {
            com.tianmu.e.w.m.b.a("DecodeJob.encode");
            try {
                eVar.a().a(this.f10936a, new com.tianmu.e.r.q.e(this.b, this.c, kVar));
            } finally {
                this.c.f();
                com.tianmu.e.w.m.b.a();
            }
        }
    }

    public interface e {
        com.tianmu.e.r.q.b0.a a();
    }

    public static class f {

        /* renamed from: a, reason: collision with root package name */
        private boolean f10937a;
        private boolean b;
        private boolean c;

        public boolean a() {
            boolean b;
            synchronized (this) {
                this.b = true;
                b = b(false);
            }
            return b;
        }

        public boolean b() {
            boolean b;
            synchronized (this) {
                this.c = true;
                b = b(false);
            }
            return b;
        }

        public void c() {
            synchronized (this) {
                this.b = false;
                this.f10937a = false;
                this.c = false;
            }
        }

        private boolean b(boolean z) {
            return (this.c || z || this.b) && this.f10937a;
        }

        public boolean a(boolean z) {
            boolean b;
            synchronized (this) {
                this.f10937a = true;
                b = b(z);
            }
            return b;
        }
    }

    public enum g {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    /* renamed from: com.tianmu.e.r.q.h$h, reason: collision with other inner class name */
    public enum EnumC1115h {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    public h(e eVar, Pools.Pool<h<?>> pool) {
        this.f10933a = eVar;
        this.b = pool;
    }

    private void d() {
        v<R> vVar;
        if (Log.isLoggable("DecodeJob", 2)) {
            a("Retrieved data", this.o, "data: " + this.u + ", cache key: " + this.s + ", fetcher: " + this.w);
        }
        try {
            vVar = a(this.w, (com.tianmu.e.r.p.d<?>) this.u, this.v);
        } catch (q e2) {
            e2.a(this.t, this.v);
            this.C.add(e2);
            vVar = null;
        }
        if (vVar != null) {
            b(vVar, this.v, this.A);
        } else {
            l();
        }
    }

    private com.tianmu.e.r.q.f f() {
        int i = a.b[this.m.ordinal()];
        if (i == 1) {
            return new w(this.B, this);
        }
        if (i == 2) {
            return new com.tianmu.e.r.q.c(this.B, this);
        }
        if (i == 3) {
            return new z(this.B, this);
        }
        if (i == 4) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: " + this.m);
    }

    private int g() {
        return this.e.ordinal();
    }

    private void h() {
        n();
        this.k.a(new q("Failed to load resource", new ArrayList(this.C)));
        j();
    }

    private void i() {
        if (this.F.a()) {
            k();
        }
    }

    private void j() {
        if (this.F.b()) {
            k();
        }
    }

    private void k() {
        this.F.c();
        this.E.a();
        this.B.a();
        this.y = false;
        this.c = null;
        this.d = null;
        this.j = null;
        this.e = null;
        this.f = null;
        this.k = null;
        this.m = null;
        this.x = null;
        this.r = null;
        this.s = null;
        this.u = null;
        this.v = null;
        this.w = null;
        this.o = 0L;
        this.z = false;
        this.q = null;
        this.C.clear();
        this.b.release(this);
    }

    private void l() {
        this.r = Thread.currentThread();
        this.o = com.tianmu.e.w.g.a();
        boolean z = false;
        while (!this.z && this.x != null && !(z = this.x.a())) {
            this.m = a(this.m);
            this.x = f();
            if (this.m == EnumC1115h.SOURCE) {
                a(g.SWITCH_TO_SOURCE_SERVICE);
                return;
            }
        }
        if ((this.m == EnumC1115h.FINISHED || this.z) && !z) {
            h();
        }
    }

    private void m() {
        int i = a.f10934a[this.n.ordinal()];
        if (i == 1) {
            this.m = a(EnumC1115h.INITIALIZE);
            this.x = f();
        } else if (i != 2) {
            if (i == 3) {
                d();
                return;
            }
            throw new IllegalStateException("Unrecognized run reason: " + this.n);
        }
        l();
    }

    private void n() {
        Throwable th;
        this.D.a();
        if (!this.y) {
            this.y = true;
            return;
        }
        if (this.C.isEmpty()) {
            th = null;
        } else {
            List<Throwable> list = this.C;
            th = list.get(list.size() - 1);
        }
        throw new IllegalStateException("Already notified", th);
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NonNull h<?> hVar) {
        int g2 = g() - hVar.g();
        return g2 == 0 ? this.l - hVar.l : g2;
    }

    @Override // com.tianmu.e.r.q.f.a
    public void b() {
        a(g.SWITCH_TO_SOURCE_SERVICE);
    }

    public boolean c() {
        EnumC1115h a2 = a(EnumC1115h.INITIALIZE);
        return a2 == EnumC1115h.RESOURCE_CACHE || a2 == EnumC1115h.DATA_CACHE;
    }

    @Override // com.tianmu.e.w.m.a.f
    @NonNull
    public com.tianmu.e.w.m.c e() {
        return this.D;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tianmu.e.w.m.b.a("DecodeJob#run(reason=%s, model=%s)", this.n, this.q);
        com.tianmu.e.r.p.d<?> dVar = this.w;
        try {
            try {
                if (this.z) {
                    h();
                    if (dVar != null) {
                        dVar.b();
                    }
                } else {
                    m();
                    if (dVar != null) {
                        dVar.b();
                    }
                }
                com.tianmu.e.w.m.b.a();
            } finally {
                if (dVar != null) {
                    dVar.b();
                }
                com.tianmu.e.w.m.b.a();
            }
        } catch (com.tianmu.e.r.q.b e2) {
            throw e2;
        } catch (Throwable th) {
            if (Log.isLoggable("DecodeJob", 3)) {
                StringBuilder sb = new StringBuilder();
                sb.append("DecodeJob threw unexpectedly, isCancelled: ");
                sb.append(this.z);
                sb.append(", stage: ");
                sb.append(this.m);
            }
            if (this.m != EnumC1115h.ENCODE) {
                this.C.add(th);
                h();
            }
            if (!this.z) {
                throw th;
            }
            throw th;
        }
    }

    @NonNull
    private com.tianmu.e.r.k a(com.tianmu.e.r.a aVar) {
        com.tianmu.e.r.k kVar = this.j;
        boolean z = aVar == com.tianmu.e.r.a.RESOURCE_DISK_CACHE || this.B.o();
        com.tianmu.e.r.j<Boolean> jVar = com.tianmu.e.r.s.d.m.i;
        Boolean bool = (Boolean) kVar.a(jVar);
        if (bool != null && (!bool.booleanValue() || z)) {
            return kVar;
        }
        com.tianmu.e.r.k kVar2 = new com.tianmu.e.r.k();
        kVar2.a(this.j);
        kVar2.a(jVar, Boolean.valueOf(z));
        return kVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void b(v<R> vVar, com.tianmu.e.r.a aVar, boolean z) {
        u uVar;
        com.tianmu.e.w.m.b.a("DecodeJob.notifyEncodeAndRelease");
        try {
            if (vVar instanceof r) {
                ((r) vVar).e();
            }
            if (this.E.b()) {
                vVar = u.b(vVar);
                uVar = vVar;
            } else {
                uVar = 0;
            }
            a(vVar, aVar, z);
            this.m = EnumC1115h.ENCODE;
            try {
                if (this.E.b()) {
                    this.E.a(this.f10933a, this.j);
                }
                if (uVar != 0) {
                    uVar.f();
                }
                i();
                com.tianmu.e.w.m.b.a();
            } catch (Throwable th) {
                if (uVar != 0) {
                    uVar.f();
                }
                throw th;
            }
        } catch (Throwable th2) {
            com.tianmu.e.w.m.b.a();
            throw th2;
        }
    }

    private EnumC1115h a(EnumC1115h enumC1115h) {
        EnumC1115h enumC1115h2;
        int i = a.b[enumC1115h.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3 && i != 4) {
                    if (i != 5) {
                        throw new IllegalArgumentException("Unrecognized stage: " + enumC1115h);
                    }
                    if (this.i.b()) {
                        return EnumC1115h.RESOURCE_CACHE;
                    }
                    enumC1115h2 = EnumC1115h.RESOURCE_CACHE;
                }
            } else if (!this.p) {
                return EnumC1115h.SOURCE;
            }
            return EnumC1115h.FINISHED;
        }
        if (this.i.a()) {
            return EnumC1115h.DATA_CACHE;
        }
        enumC1115h2 = EnumC1115h.DATA_CACHE;
        return a(enumC1115h2);
    }

    public h<R> a(com.tianmu.e.e eVar, Object obj, n nVar, com.tianmu.e.r.h hVar, int i, int i2, Class<?> cls, Class<R> cls2, com.tianmu.e.i iVar, j jVar, Map<Class<?>, com.tianmu.e.r.o<?>> map, boolean z, boolean z2, boolean z3, com.tianmu.e.r.k kVar, b<R> bVar, int i3) {
        this.B.a(eVar, obj, hVar, i, i2, jVar, cls, cls2, iVar, kVar, map, z, z2, this.f10933a);
        this.c = eVar;
        this.d = hVar;
        this.e = iVar;
        this.f = nVar;
        this.g = i;
        this.h = i2;
        this.i = jVar;
        this.p = z3;
        this.j = kVar;
        this.k = bVar;
        this.l = i3;
        this.n = g.INITIALIZE;
        this.q = obj;
        return this;
    }

    @NonNull
    public <Z> v<Z> a(com.tianmu.e.r.a aVar, @NonNull v<Z> vVar) {
        v<Z> vVar2;
        com.tianmu.e.r.o<Z> oVar;
        com.tianmu.e.r.c cVar;
        com.tianmu.e.r.h dVar;
        Class<?> cls = vVar.a().getClass();
        com.tianmu.e.r.n<Z> nVar = null;
        if (aVar != com.tianmu.e.r.a.RESOURCE_DISK_CACHE) {
            com.tianmu.e.r.o<Z> b2 = this.B.b((Class) cls);
            oVar = b2;
            vVar2 = b2.a(this.c, vVar, this.g, this.h);
        } else {
            vVar2 = vVar;
            oVar = null;
        }
        if (!vVar.equals(vVar2)) {
            vVar.d();
        }
        if (this.B.b((v<?>) vVar2)) {
            nVar = this.B.a((v) vVar2);
            cVar = nVar.a(this.j);
        } else {
            cVar = com.tianmu.e.r.c.NONE;
        }
        com.tianmu.e.r.n nVar2 = nVar;
        if (!this.i.a(!this.B.a(this.s), aVar, cVar)) {
            return vVar2;
        }
        if (nVar2 == null) {
            throw new j.d(vVar2.a().getClass());
        }
        int i = a.c[cVar.ordinal()];
        if (i == 1) {
            dVar = new com.tianmu.e.r.q.d(this.s, this.d);
        } else {
            if (i != 2) {
                throw new IllegalArgumentException("Unknown strategy: " + cVar);
            }
            dVar = new x(this.B.b(), this.s, this.d, this.g, this.h, oVar, cls, this.j);
        }
        u b3 = u.b(vVar2);
        this.E.a(dVar, nVar2, b3);
        return b3;
    }

    private <Data> v<R> a(com.tianmu.e.r.p.d<?> dVar, Data data, com.tianmu.e.r.a aVar) {
        if (data == null) {
            return null;
        }
        try {
            long a2 = com.tianmu.e.w.g.a();
            v<R> a3 = a((h<R>) data, aVar);
            if (Log.isLoggable("DecodeJob", 2)) {
                a("Decoded result " + a3, a2);
            }
            dVar.b();
            dVar.b();
            return a3;
        } catch (Throwable th) {
            dVar.b();
            throw th;
        }
    }

    private <Data> v<R> a(Data data, com.tianmu.e.r.a aVar) {
        return a((h<R>) data, aVar, (t<h<R>, ResourceType, R>) this.B.a((Class) data.getClass()));
    }

    private <Data, ResourceType> v<R> a(Data data, com.tianmu.e.r.a aVar, t<Data, ResourceType, R> tVar) {
        com.tianmu.e.r.k a2 = a(aVar);
        com.tianmu.e.r.p.e<Data> b2 = this.c.g().b((com.tianmu.e.j) data);
        try {
            return tVar.a(b2, a2, this.g, this.h, new c(this, aVar));
        } finally {
            b2.b();
        }
    }

    public void a() {
        this.z = true;
        com.tianmu.e.r.q.f fVar = this.x;
        if (fVar != null) {
            fVar.cancel();
        }
    }

    @Override // com.tianmu.e.r.q.f.a
    public void a(com.tianmu.e.r.h hVar, Exception exc, com.tianmu.e.r.p.d<?> dVar, com.tianmu.e.r.a aVar) {
        dVar.b();
        q qVar = new q("Fetching data failed", exc);
        qVar.a(hVar, aVar, dVar.a());
        this.C.add(qVar);
        if (Thread.currentThread() != this.r) {
            a(g.SWITCH_TO_SOURCE_SERVICE);
        } else {
            l();
        }
    }

    @Override // com.tianmu.e.r.q.f.a
    public void a(com.tianmu.e.r.h hVar, Object obj, com.tianmu.e.r.p.d<?> dVar, com.tianmu.e.r.a aVar, com.tianmu.e.r.h hVar2) {
        this.s = hVar;
        this.u = obj;
        this.w = dVar;
        this.v = aVar;
        this.t = hVar2;
        this.A = hVar != this.B.c().get(0);
        if (Thread.currentThread() != this.r) {
            a(g.DECODE_DATA);
            return;
        }
        com.tianmu.e.w.m.b.a("DecodeJob.decodeFromRetrievedData");
        try {
            d();
        } finally {
            com.tianmu.e.w.m.b.a();
        }
    }

    private void a(g gVar) {
        this.n = gVar;
        this.k.a((h<?>) this);
    }

    private void a(v<R> vVar, com.tianmu.e.r.a aVar, boolean z) {
        n();
        this.k.a(vVar, aVar, z);
    }

    private void a(String str, long j) {
        a(str, j, (String) null);
    }

    private void a(String str, long j, String str2) {
        String str3;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" in ");
        sb.append(com.tianmu.e.w.g.a(j));
        sb.append(", load key: ");
        sb.append(this.f);
        if (str2 != null) {
            str3 = ", " + str2;
        } else {
            str3 = "";
        }
        sb.append(str3);
        sb.append(", thread: ");
        sb.append(Thread.currentThread().getName());
    }

    public void a(boolean z) {
        if (this.F.a(z)) {
            k();
        }
    }
}
