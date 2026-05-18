package com.vivo.push.b;

import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class u extends t {

    /* renamed from: a, reason: collision with root package name */
    private ArrayList<String> f11622a;
    private ArrayList<String> b;

    public u(int i) {
        super(i);
        this.f11622a = null;
        this.b = null;
    }

    @Override // com.vivo.push.b.t, com.vivo.push.v
    public final void c(com.vivo.push.d dVar) {
        super.c(dVar);
        dVar.a("content", this.f11622a);
        dVar.a(com.hihonor.adsdk.base.g.j.e.a.hnadst, this.b);
    }

    @Override // com.vivo.push.b.t, com.vivo.push.v
    public final void d(com.vivo.push.d dVar) {
        super.d(dVar);
        this.f11622a = dVar.c("content");
        this.b = dVar.c(com.hihonor.adsdk.base.g.j.e.a.hnadst);
    }

    public final ArrayList<String> e() {
        return this.f11622a;
    }

    public final List<String> f() {
        return this.b;
    }

    @Override // com.vivo.push.b.t, com.vivo.push.v
    public final String toString() {
        return "OnSetTagsCommand";
    }
}
