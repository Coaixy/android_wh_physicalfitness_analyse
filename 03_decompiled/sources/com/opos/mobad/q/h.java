package com.opos.mobad.q;

import android.app.Activity;
import java.util.concurrent.Callable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class h extends k implements com.opos.mobad.ad.e.a {

    /* renamed from: a, reason: collision with root package name */
    private com.opos.mobad.ad.e.b f8620a;

    public h(com.opos.mobad.ad.e.b bVar) {
        super(bVar);
        this.f8620a = bVar;
    }

    public final void a(long j) {
        com.opos.mobad.ad.e.b bVar;
        if (c() == 5 || (bVar = this.f8620a) == null) {
            return;
        }
        bVar.a(j);
    }

    public final void b(long j) {
        com.opos.mobad.ad.e.b bVar;
        if (c() == 5 || (bVar = this.f8620a) == null) {
            return;
        }
        bVar.b(j);
    }

    public abstract boolean b(boolean z);

    public final void e(String str) {
        com.opos.mobad.ad.e.b bVar;
        if (c() == 5 || (bVar = this.f8620a) == null) {
            return;
        }
        bVar.b(str);
    }

    public void g() {
    }

    public final void h() {
        com.opos.mobad.ad.e.b bVar;
        if (c() == 5 || (bVar = this.f8620a) == null) {
            return;
        }
        bVar.c();
    }

    public final void i() {
        com.opos.mobad.ad.e.b bVar;
        if (c() == 5 || (bVar = this.f8620a) == null) {
            return;
        }
        bVar.d();
    }

    public final void j() {
        com.opos.mobad.ad.e.b bVar;
        if (c() == 5 || (bVar = this.f8620a) == null) {
            return;
        }
        bVar.e();
    }

    public final void l() {
        com.opos.mobad.ad.e.b bVar;
        if (c() == 5 || (bVar = this.f8620a) == null) {
            return;
        }
        bVar.f();
    }

    @Override // com.opos.mobad.ad.e.a
    public void a(final boolean z) {
        d(new Callable<Boolean>() { // from class: com.opos.mobad.q.h.1
            @Override // java.util.concurrent.Callable
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean call() throws Exception {
                return Boolean.valueOf(h.this.b(z));
            }
        });
    }

    @Override // com.opos.mobad.q.k
    public boolean b(Activity activity) {
        return b(false);
    }

    public final void a(Object... objArr) {
        com.opos.mobad.ad.e.b bVar;
        if (c() == 5 || (bVar = this.f8620a) == null) {
            return;
        }
        bVar.a(objArr);
    }
}
