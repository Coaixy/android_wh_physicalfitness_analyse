package com.tianmu.c.m.a.g;

import android.app.Application;
import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    private static com.tianmu.c.m.a.c f10719a;

    public static com.tianmu.c.m.a.c a(Context context) {
        if (context != null && !(context instanceof Application)) {
            context = context.getApplicationContext();
        }
        com.tianmu.c.m.a.c cVar = f10719a;
        if (cVar != null) {
            return cVar;
        }
        com.tianmu.c.m.a.c b = b(context);
        f10719a = b;
        if (b != null && b.a()) {
            return f10719a;
        }
        com.tianmu.c.m.a.c c = c(context);
        f10719a = c;
        return c;
    }

    private static com.tianmu.c.m.a.c b(Context context) {
        if (com.tianmu.c.m.a.f.p() || com.tianmu.c.m.a.f.o()) {
            o oVar = new o(context);
            return oVar.a() ? oVar : new n(context);
        }
        if (com.tianmu.c.m.a.f.r()) {
            return new r(context);
        }
        if (com.tianmu.c.m.a.f.s() || com.tianmu.c.m.a.f.l() || com.tianmu.c.m.a.f.c()) {
            return new s(context);
        }
        if (com.tianmu.c.m.a.f.h()) {
            return new f(context);
        }
        if (com.tianmu.c.m.a.f.i() || com.tianmu.c.m.a.f.e()) {
            return new g(context);
        }
        if (com.tianmu.c.m.a.f.j() || com.tianmu.c.m.a.f.m()) {
            return new h(context);
        }
        if (com.tianmu.c.m.a.f.k()) {
            return new i(context);
        }
        if (com.tianmu.c.m.a.f.n()) {
            return new k(context);
        }
        if (com.tianmu.c.m.a.f.q()) {
            return new q(context);
        }
        if (com.tianmu.c.m.a.f.b()) {
            return new a(context);
        }
        if (com.tianmu.c.m.a.f.a(context)) {
            return new b(context);
        }
        if (com.tianmu.c.m.a.f.d()) {
            return new c(context);
        }
        if (com.tianmu.c.m.a.f.f()) {
            return new e(context);
        }
        if (com.tianmu.c.m.a.f.a()) {
            return new p(context);
        }
        return null;
    }

    private static com.tianmu.c.m.a.c c(Context context) {
        j jVar = new j(context);
        return jVar.a() ? jVar : new d();
    }
}
