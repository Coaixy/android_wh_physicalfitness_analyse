package com.alipay.android.phone.mrpc.core;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
final class i implements g {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ aa f2316a;
    final /* synthetic */ h b;

    public i(h hVar, aa aaVar) {
        this.b = hVar;
        this.f2316a = aaVar;
    }

    @Override // com.alipay.android.phone.mrpc.core.g
    public final String a() {
        return this.f2316a.a();
    }

    @Override // com.alipay.android.phone.mrpc.core.g
    public final ab b() {
        Context context;
        context = this.b.f2315a;
        return l.a(context.getApplicationContext());
    }

    @Override // com.alipay.android.phone.mrpc.core.g
    public final aa c() {
        return this.f2316a;
    }

    @Override // com.alipay.android.phone.mrpc.core.g
    public final boolean d() {
        return this.f2316a.c();
    }
}
