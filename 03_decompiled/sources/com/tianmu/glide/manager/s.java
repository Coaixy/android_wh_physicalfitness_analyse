package com.tianmu.glide.manager;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class s implements l {

    /* renamed from: a, reason: collision with root package name */
    private final Set<com.tianmu.e.u.k.j<?>> f11154a = Collections.newSetFromMap(new WeakHashMap());

    @Override // com.tianmu.glide.manager.l
    public void a() {
        Iterator it = com.tianmu.e.w.l.a(this.f11154a).iterator();
        while (it.hasNext()) {
            ((com.tianmu.e.u.k.j) it.next()).a();
        }
    }

    @Override // com.tianmu.glide.manager.l
    public void b() {
        Iterator it = com.tianmu.e.w.l.a(this.f11154a).iterator();
        while (it.hasNext()) {
            ((com.tianmu.e.u.k.j) it.next()).b();
        }
    }

    @Override // com.tianmu.glide.manager.l
    public void c() {
        Iterator it = com.tianmu.e.w.l.a(this.f11154a).iterator();
        while (it.hasNext()) {
            ((com.tianmu.e.u.k.j) it.next()).c();
        }
    }

    public void e() {
        this.f11154a.clear();
    }

    @NonNull
    public List<com.tianmu.e.u.k.j<?>> f() {
        return com.tianmu.e.w.l.a(this.f11154a);
    }

    public void a(@NonNull com.tianmu.e.u.k.j<?> jVar) {
        this.f11154a.add(jVar);
    }

    public void b(@NonNull com.tianmu.e.u.k.j<?> jVar) {
        this.f11154a.remove(jVar);
    }
}
