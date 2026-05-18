package com.opos.cmn.func.dl.base.a.a;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private static final Object f7434a = new Object();
    private a b;
    private int c;

    public final a a() {
        synchronized (f7434a) {
            try {
                a aVar = this.b;
                if (aVar == null) {
                    return new a();
                }
                this.b = aVar.f;
                aVar.f = null;
                this.c--;
                return aVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a(a aVar) {
        if (aVar == null) {
            return;
        }
        aVar.d = 0L;
        aVar.f7433a = 0;
        aVar.b = 0;
        aVar.c = 0;
        aVar.f = null;
        synchronized (f7434a) {
            try {
                int i = this.c;
                if (i < 100) {
                    aVar.f = this.b;
                    this.b = aVar;
                    this.c = i + 1;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
