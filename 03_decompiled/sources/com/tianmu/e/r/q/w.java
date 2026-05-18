package com.tianmu.e.r.q;

import androidx.annotation.NonNull;
import com.tianmu.e.r.p.d;
import com.tianmu.e.r.q.f;
import com.tianmu.e.r.r.o;
import java.io.File;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class w implements f, d.a<Object> {

    /* renamed from: a, reason: collision with root package name */
    private final f.a f10960a;
    private final g<?> b;
    private int c;
    private int d = -1;
    private com.tianmu.e.r.h e;
    private List<com.tianmu.e.r.r.o<File, ?>> f;
    private int g;
    private volatile o.a<?> h;
    private File i;
    private x j;

    public w(g<?> gVar, f.a aVar) {
        this.b = gVar;
        this.f10960a = aVar;
    }

    private boolean b() {
        return this.g < this.f.size();
    }

    @Override // com.tianmu.e.r.p.d.a
    public void a(@NonNull Exception exc) {
        this.f10960a.a(this.j, exc, this.h.c, com.tianmu.e.r.a.RESOURCE_DISK_CACHE);
    }

    @Override // com.tianmu.e.r.q.f
    public void cancel() {
        o.a<?> aVar = this.h;
        if (aVar != null) {
            aVar.c.cancel();
        }
    }

    @Override // com.tianmu.e.r.p.d.a
    public void a(Object obj) {
        this.f10960a.a(this.e, obj, this.h.c, com.tianmu.e.r.a.RESOURCE_DISK_CACHE, this.j);
    }

    /* JADX WARN: Finally extract failed */
    @Override // com.tianmu.e.r.q.f
    public boolean a() {
        com.tianmu.e.w.m.b.a("ResourceCacheGenerator.startNext");
        try {
            List<com.tianmu.e.r.h> c = this.b.c();
            boolean z = false;
            if (!c.isEmpty()) {
                List<Class<?>> k = this.b.k();
                if (!k.isEmpty()) {
                    while (true) {
                        if (this.f == null || !b()) {
                            int i = this.d + 1;
                            this.d = i;
                            if (i >= k.size()) {
                                int i2 = this.c + 1;
                                this.c = i2;
                                if (i2 >= c.size()) {
                                    break;
                                }
                                this.d = 0;
                            }
                            com.tianmu.e.r.h hVar = c.get(this.c);
                            Class<?> cls = k.get(this.d);
                            this.j = new x(this.b.b(), hVar, this.b.l(), this.b.n(), this.b.f(), this.b.b((Class) cls), cls, this.b.i());
                            File a2 = this.b.d().a(this.j);
                            this.i = a2;
                            if (a2 != null) {
                                this.e = hVar;
                                this.f = this.b.a(a2);
                                this.g = 0;
                            }
                        } else {
                            this.h = null;
                            while (!z && b()) {
                                List<com.tianmu.e.r.r.o<File, ?>> list = this.f;
                                int i3 = this.g;
                                this.g = i3 + 1;
                                this.h = list.get(i3).a(this.i, this.b.n(), this.b.f(), this.b.i());
                                if (this.h != null && this.b.c(this.h.c.a())) {
                                    this.h.c.a(this.b.j(), this);
                                    z = true;
                                }
                            }
                        }
                    }
                } else if (!File.class.equals(this.b.m())) {
                    throw new IllegalStateException("Failed to find any load path from " + this.b.h() + " to " + this.b.m());
                }
            }
            com.tianmu.e.w.m.b.a();
            return z;
        } catch (Throwable th) {
            com.tianmu.e.w.m.b.a();
            throw th;
        }
    }
}
