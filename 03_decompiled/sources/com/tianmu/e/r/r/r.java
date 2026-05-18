package com.tianmu.e.r.r;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Pools;
import com.tianmu.e.r.p.d;
import com.tianmu.e.r.r.o;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class r<Model, Data> implements o<Model, Data> {

    /* renamed from: a, reason: collision with root package name */
    private final List<o<Model, Data>> f11003a;
    private final Pools.Pool<List<Throwable>> b;

    public static class a<Data> implements com.tianmu.e.r.p.d<Data>, d.a<Data> {

        /* renamed from: a, reason: collision with root package name */
        private final List<com.tianmu.e.r.p.d<Data>> f11004a;
        private final Pools.Pool<List<Throwable>> b;
        private int c;
        private com.tianmu.e.i d;
        private d.a<? super Data> e;

        @Nullable
        private List<Throwable> f;
        private boolean g;

        public a(@NonNull List<com.tianmu.e.r.p.d<Data>> list, @NonNull Pools.Pool<List<Throwable>> pool) {
            this.b = pool;
            com.tianmu.e.w.k.a(list);
            this.f11004a = list;
            this.c = 0;
        }

        private void d() {
            if (this.g) {
                return;
            }
            if (this.c < this.f11004a.size() - 1) {
                this.c++;
                a(this.d, this.e);
            } else {
                com.tianmu.e.w.k.a(this.f);
                this.e.a((Exception) new com.tianmu.e.r.q.q("Fetch failed", new ArrayList(this.f)));
            }
        }

        @Override // com.tianmu.e.r.p.d
        @NonNull
        public Class<Data> a() {
            return this.f11004a.get(0).a();
        }

        @Override // com.tianmu.e.r.p.d
        public void b() {
            List<Throwable> list = this.f;
            if (list != null) {
                this.b.release(list);
            }
            this.f = null;
            Iterator<com.tianmu.e.r.p.d<Data>> it = this.f11004a.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }

        @Override // com.tianmu.e.r.p.d
        @NonNull
        public com.tianmu.e.r.a c() {
            return this.f11004a.get(0).c();
        }

        @Override // com.tianmu.e.r.p.d
        public void cancel() {
            this.g = true;
            Iterator<com.tianmu.e.r.p.d<Data>> it = this.f11004a.iterator();
            while (it.hasNext()) {
                it.next().cancel();
            }
        }

        @Override // com.tianmu.e.r.p.d
        public void a(@NonNull com.tianmu.e.i iVar, @NonNull d.a<? super Data> aVar) {
            this.d = iVar;
            this.e = aVar;
            this.f = this.b.acquire();
            this.f11004a.get(this.c).a(iVar, this);
            if (this.g) {
                cancel();
            }
        }

        @Override // com.tianmu.e.r.p.d.a
        public void a(@NonNull Exception exc) {
            ((List) com.tianmu.e.w.k.a(this.f)).add(exc);
            d();
        }

        @Override // com.tianmu.e.r.p.d.a
        public void a(@Nullable Data data) {
            if (data != null) {
                this.e.a((d.a<? super Data>) data);
            } else {
                d();
            }
        }
    }

    public r(@NonNull List<o<Model, Data>> list, @NonNull Pools.Pool<List<Throwable>> pool) {
        this.f11003a = list;
        this.b = pool;
    }

    @Override // com.tianmu.e.r.r.o
    public o.a<Data> a(@NonNull Model model, int i, int i2, @NonNull com.tianmu.e.r.k kVar) {
        o.a<Data> a2;
        int size = this.f11003a.size();
        ArrayList arrayList = new ArrayList(size);
        com.tianmu.e.r.h hVar = null;
        for (int i3 = 0; i3 < size; i3++) {
            o<Model, Data> oVar = this.f11003a.get(i3);
            if (oVar.a(model) && (a2 = oVar.a(model, i, i2, kVar)) != null) {
                hVar = a2.f10999a;
                arrayList.add(a2.c);
            }
        }
        if (arrayList.isEmpty() || hVar == null) {
            return null;
        }
        return new o.a<>(hVar, new a(arrayList, this.b));
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.f11003a.toArray()) + '}';
    }

    @Override // com.tianmu.e.r.r.o
    public boolean a(@NonNull Model model) {
        Iterator<o<Model, Data>> it = this.f11003a.iterator();
        while (it.hasNext()) {
            if (it.next().a(model)) {
                return true;
            }
        }
        return false;
    }
}
