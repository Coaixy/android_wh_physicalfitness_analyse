package com.vivo.push;

import com.vivo.push.m;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class n implements IPushActionListener {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ m.a f11673a;
    final /* synthetic */ String b;
    final /* synthetic */ String c;
    final /* synthetic */ m d;

    public n(m mVar, m.a aVar, String str, String str2) {
        this.d = mVar;
        this.f11673a = aVar;
        this.b = str;
        this.c = str2;
    }

    @Override // com.vivo.push.IPushActionListener
    public final void onStateChanged(int i) {
        if (i != 0) {
            com.vivo.push.restructure.a.a().h().a("");
            return;
        }
        Object[] b = this.f11673a.b();
        if (b == null || b.length == 0) {
            com.vivo.push.util.t.a("PushClientManager", "bind app result is null");
        } else {
            com.vivo.push.restructure.a.a().h().a((String) this.f11673a.b()[0], this.b, this.c);
        }
    }
}
