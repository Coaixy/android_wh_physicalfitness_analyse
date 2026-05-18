package com.tianmu.e.r.q;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tianmu.e.r.p.d;
import com.tianmu.e.r.q.f;
import com.tianmu.e.r.r.o;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class z implements f, f.a {

    /* renamed from: a, reason: collision with root package name */
    private final g<?> f10962a;
    private final f.a b;
    private volatile int c;
    private volatile c d;
    private volatile Object e;
    private volatile o.a<?> f;
    private volatile d g;

    public class a implements d.a<Object> {

        /* renamed from: a, reason: collision with root package name */
        final o.a f10963a;
        final z b;

        public a(z zVar, o.a aVar) {
            this.b = zVar;
            this.f10963a = aVar;
        }

        @Override // com.tianmu.e.r.p.d.a
        public void a(@NonNull Exception exc) {
            if (this.b.a(this.f10963a)) {
                this.b.a(this.f10963a, exc);
            }
        }

        @Override // com.tianmu.e.r.p.d.a
        public void a(@Nullable Object obj) {
            if (this.b.a(this.f10963a)) {
                this.b.a(this.f10963a, obj);
            }
        }
    }

    public z(g<?> gVar, f.a aVar) {
        this.f10962a = gVar;
        this.b = aVar;
    }

    private boolean c() {
        return this.c < this.f10962a.g().size();
    }

    @Override // com.tianmu.e.r.q.f.a
    public void a(com.tianmu.e.r.h hVar, Exception exc, com.tianmu.e.r.p.d<?> dVar, com.tianmu.e.r.a aVar) {
        this.b.a(hVar, exc, dVar, this.f.c.c());
    }

    @Override // com.tianmu.e.r.q.f.a
    public void b() {
        throw new UnsupportedOperationException();
    }

    @Override // com.tianmu.e.r.q.f
    public void cancel() {
        o.a<?> aVar = this.f;
        if (aVar != null) {
            aVar.c.cancel();
        }
    }

    private void b(o.a<?> aVar) {
        this.f.c.a(this.f10962a.j(), new a(this, aVar));
    }

    @Override // com.tianmu.e.r.q.f.a
    public void a(com.tianmu.e.r.h hVar, Object obj, com.tianmu.e.r.p.d<?> dVar, com.tianmu.e.r.a aVar, com.tianmu.e.r.h hVar2) {
        this.b.a(hVar, obj, dVar, this.f.c.c(), hVar);
    }

    public void a(o.a<?> aVar, @NonNull Exception exc) {
        f.a aVar2 = this.b;
        d dVar = this.g;
        com.tianmu.e.r.p.d<?> dVar2 = aVar.c;
        aVar2.a(dVar, exc, dVar2, dVar2.c());
    }

    public void a(o.a<?> aVar, Object obj) {
        j e = this.f10962a.e();
        if (obj != null && e.a(aVar.c.c())) {
            this.e = obj;
            this.b.b();
        } else {
            f.a aVar2 = this.b;
            com.tianmu.e.r.h hVar = aVar.f10999a;
            com.tianmu.e.r.p.d<?> dVar = aVar.c;
            aVar2.a(hVar, obj, dVar, dVar.c(), this.g);
        }
    }

    @Override // com.tianmu.e.r.q.f
    public boolean a() {
        if (this.e != null) {
            Object obj = this.e;
            this.e = null;
            try {
                if (!a(obj)) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        if (this.d != null && this.d.a()) {
            return true;
        }
        this.d = null;
        this.f = null;
        boolean z = false;
        while (!z && c()) {
            List<o.a<?>> g = this.f10962a.g();
            int i = this.c;
            this.c = i + 1;
            this.f = g.get(i);
            if (this.f != null && (this.f10962a.e().a(this.f.c.c()) || this.f10962a.c(this.f.c.a()))) {
                b(this.f);
                z = true;
            }
        }
        return z;
    }

    public boolean a(o.a<?> aVar) {
        o.a<?> aVar2 = this.f;
        return aVar2 != null && aVar2 == aVar;
    }

    private boolean a(Object obj) {
        long a2 = com.tianmu.e.w.g.a();
        try {
            com.tianmu.e.r.p.e<T> a3 = this.f10962a.a((g<?>) obj);
            Object a4 = a3.a();
            com.tianmu.e.r.d<X> b = this.f10962a.b((g<?>) a4);
            e eVar = new e(b, a4, this.f10962a.i());
            d dVar = new d(this.f.f10999a, this.f10962a.l());
            com.tianmu.e.r.q.b0.a d = this.f10962a.d();
            d.a(dVar, eVar);
            if (Log.isLoggable("SourceGenerator", 2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Finished encoding source to cache, key: ");
                sb.append(dVar);
                sb.append(", data: ");
                sb.append(obj);
                sb.append(", encoder: ");
                sb.append(b);
                sb.append(", duration: ");
                sb.append(com.tianmu.e.w.g.a(a2));
            }
            if (d.a(dVar) != null) {
                this.g = dVar;
                this.d = new c(Collections.singletonList(this.f.f10999a), this.f10962a, this);
                this.f.c.b();
                return true;
            }
            if (Log.isLoggable("SourceGenerator", 3)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Attempt to write: ");
                sb2.append(this.g);
                sb2.append(", data: ");
                sb2.append(obj);
                sb2.append(" to the disk cache failed, maybe the disk cache is disabled? Trying to decode the data directly...");
            }
            this.b.a(this.f.f10999a, a3.a(), this.f.c, this.f.c.c(), this.f.f10999a);
            return false;
        } catch (Throwable th) {
            this.f.c.b();
            throw th;
        }
    }
}
