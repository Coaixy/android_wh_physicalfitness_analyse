package com.tianmu.glide.manager;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class q {

    /* renamed from: a, reason: collision with root package name */
    private final Set<com.tianmu.e.u.d> f11141a = Collections.newSetFromMap(new WeakHashMap());
    private final Set<com.tianmu.e.u.d> b = new HashSet();
    private boolean c;

    public void a() {
        Iterator it = com.tianmu.e.w.l.a(this.f11141a).iterator();
        while (it.hasNext()) {
            a((com.tianmu.e.u.d) it.next());
        }
        this.b.clear();
    }

    public void b() {
        this.c = true;
        for (com.tianmu.e.u.d dVar : com.tianmu.e.w.l.a(this.f11141a)) {
            if (dVar.isRunning() || dVar.b()) {
                dVar.clear();
                this.b.add(dVar);
            }
        }
    }

    public void c() {
        this.c = true;
        for (com.tianmu.e.u.d dVar : com.tianmu.e.w.l.a(this.f11141a)) {
            if (dVar.isRunning()) {
                dVar.c();
                this.b.add(dVar);
            }
        }
    }

    public void d() {
        for (com.tianmu.e.u.d dVar : com.tianmu.e.w.l.a(this.f11141a)) {
            if (!dVar.b() && !dVar.d()) {
                dVar.clear();
                if (this.c) {
                    this.b.add(dVar);
                } else {
                    dVar.e();
                }
            }
        }
    }

    public void e() {
        this.c = false;
        for (com.tianmu.e.u.d dVar : com.tianmu.e.w.l.a(this.f11141a)) {
            if (!dVar.b() && !dVar.isRunning()) {
                dVar.e();
            }
        }
        this.b.clear();
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.f11141a.size() + ", isPaused=" + this.c + com.alipay.sdk.util.f.d;
    }

    public boolean a(@Nullable com.tianmu.e.u.d dVar) {
        boolean z = true;
        if (dVar != null) {
            if (!this.b.remove(dVar) && !this.f11141a.remove(dVar)) {
                z = false;
            }
            if (z) {
                dVar.clear();
            }
        }
        return z;
    }

    public void b(@NonNull com.tianmu.e.u.d dVar) {
        this.f11141a.add(dVar);
        if (!this.c) {
            dVar.e();
        } else {
            dVar.clear();
            this.b.add(dVar);
        }
    }
}
