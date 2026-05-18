package com.opos.mobad.c.e;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class g<T> implements d<T> {

    /* renamed from: a, reason: collision with root package name */
    private d<T> f8049a;
    private boolean b = false;

    public g(d<T> dVar) {
        this.f8049a = dVar;
    }

    @Override // com.opos.mobad.c.e.d
    public boolean a(T t) {
        if (this.b) {
            return false;
        }
        boolean a2 = this.f8049a.a(t);
        this.b = a2;
        return a2;
    }
}
