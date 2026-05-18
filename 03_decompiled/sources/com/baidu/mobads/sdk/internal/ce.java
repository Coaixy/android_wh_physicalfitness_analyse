package com.baidu.mobads.sdk.internal;

import com.baidu.mobads.sdk.internal.cp;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class ce implements cp.a {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ cb f3566a;

    public ce(cb cbVar) {
        this.f3566a = cbVar;
    }

    @Override // com.baidu.mobads.sdk.internal.cp.a
    public void a(String str) {
        try {
            this.f3566a.b();
            this.f3566a.a(str);
        } catch (Throwable th) {
            bv.a().a(th);
        }
    }
}
