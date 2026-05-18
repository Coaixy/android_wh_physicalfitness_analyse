package com.vivo.push.d;

import android.app.Activity;
import com.vivo.push.IPushActionListener;
import com.vivo.push.util.v;
import com.vivo.push.util.w;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Activity f11635a;
    final /* synthetic */ IPushActionListener b;
    final /* synthetic */ long c;
    final /* synthetic */ b d;

    public e(b bVar, Activity activity, IPushActionListener iPushActionListener, long j) {
        this.d = bVar;
        this.f11635a = activity;
        this.b = iPushActionListener;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int a2 = b.a(this.f11635a);
        if (a2 != 0) {
            this.b.onStateChanged(a2);
            return;
        }
        com.vivo.push.restructure.request.d.a().a(new com.vivo.push.restructure.request.b(new a(new g(this.c, v.a(), w.a(this.f11635a))), new f(this), 3000L));
    }
}
