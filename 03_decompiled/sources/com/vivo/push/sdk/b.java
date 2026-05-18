package com.vivo.push.sdk;

import android.content.Context;
import com.vivo.push.ab;
import com.vivo.push.m;
import com.vivo.push.util.t;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.vivo.push.restructure.a.a f11702a;
    final /* synthetic */ a b;

    public b(a aVar, com.vivo.push.restructure.a.b bVar) {
        this.b = aVar;
        this.f11702a = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        Context context2;
        com.vivo.push.restructure.a a2 = com.vivo.push.restructure.a.a();
        context = ((ab) this.b).f11604a;
        a2.a(context);
        t.d("CommandWorker", " handleMessage type: ".concat(String.valueOf(this.f11702a.j())));
        m a3 = m.a();
        context2 = ((ab) this.b).f11604a;
        a3.a(context2);
        com.vivo.push.restructure.a.a().d().a(this.f11702a);
    }
}
