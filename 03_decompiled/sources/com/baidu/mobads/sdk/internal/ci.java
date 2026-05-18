package com.baidu.mobads.sdk.internal;

import com.baidu.mobads.sdk.internal.ao;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class ci implements ao.a {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ cb f3568a;

    public ci(cb cbVar) {
        this.f3568a = cbVar;
    }

    @Override // com.baidu.mobads.sdk.internal.ao.a
    public void a() {
        boolean z;
        z = this.f3568a.A;
        if (z) {
            this.f3568a.A = false;
            this.f3568a.a(false, "remote update Network access failed");
        }
    }
}
