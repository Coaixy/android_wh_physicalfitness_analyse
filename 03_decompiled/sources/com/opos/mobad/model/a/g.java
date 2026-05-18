package com.opos.mobad.model.a;

import android.os.SystemClock;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class g extends i {

    /* renamed from: a, reason: collision with root package name */
    private String f8487a;
    private String b;
    private long c = SystemClock.elapsedRealtime();
    private boolean d;

    public g(String str, String str2, boolean z) {
        this.b = str;
        this.f8487a = str2;
        this.d = z;
    }

    public void a(com.opos.mobad.b bVar) {
        com.opos.mobad.cmn.func.b.e.a(bVar, this.b, this.f8487a, "6", g(), SystemClock.elapsedRealtime() - this.c, f(), this.d);
    }

    public void b(com.opos.mobad.b bVar) {
        com.opos.mobad.cmn.func.b.e.a(bVar, this.b, this.f8487a, "1", g(), SystemClock.elapsedRealtime() - this.c, f(), this.d);
    }

    public void c(com.opos.mobad.b bVar) {
        com.opos.mobad.cmn.func.b.e.a(bVar, this.b, this.f8487a, "1", g(), SystemClock.elapsedRealtime() - this.c, f(), this.d, true);
    }

    public void a(com.opos.mobad.b bVar, int i) {
        com.opos.mobad.cmn.func.b.e.a(bVar, this.b, this.f8487a, i, g(), SystemClock.elapsedRealtime() - this.c, f(), this.d);
    }

    public void b(com.opos.mobad.b bVar, int i) {
        com.opos.mobad.cmn.func.b.e.a(bVar, this.b, this.f8487a, i, g(), SystemClock.elapsedRealtime() - this.c, f(), this.d, true);
    }
}
