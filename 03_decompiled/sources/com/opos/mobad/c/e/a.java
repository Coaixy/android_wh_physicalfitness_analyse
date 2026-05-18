package com.opos.mobad.c.e;

import com.opos.mobad.c.e.c;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class a<T, F extends c<T>> implements b<T> {

    /* renamed from: a, reason: collision with root package name */
    private F f8045a;
    private d<F> b;
    private b<F> c;

    public a(F f, d<F> dVar, b<F> bVar) {
        this.f8045a = f;
        this.b = dVar;
        this.c = bVar;
    }

    private void a(F f) {
        this.c.a(f);
        f.a();
    }

    @Override // com.opos.mobad.c.e.b
    public void a(T t) {
        this.f8045a.a(t);
        if (this.b.a(this.f8045a)) {
            a((a<T, F>) this.f8045a);
        }
    }
}
