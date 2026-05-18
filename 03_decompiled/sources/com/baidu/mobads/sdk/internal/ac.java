package com.baidu.mobads.sdk.internal;

import com.baidu.mobads.sdk.api.IXAdContainerFactory;
import com.baidu.mobads.sdk.internal.cb;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class ac implements cb.c {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ aa f3509a;

    public ac(aa aaVar) {
        this.f3509a = aaVar;
    }

    @Override // com.baidu.mobads.sdk.internal.cb.c
    public void a(boolean z) {
        IXAdContainerFactory iXAdContainerFactory;
        if (z) {
            try {
                cb cbVar = h.f3610a;
                if (cbVar != null) {
                    this.f3509a.b = cbVar.i();
                    iXAdContainerFactory = this.f3509a.b;
                    if (iXAdContainerFactory != null) {
                        this.f3509a.k();
                        return;
                    }
                }
            } catch (Exception unused) {
                this.f3509a.a("加载dex异常");
                return;
            }
        }
        h.f3610a = null;
        this.f3509a.a("加载dex失败");
    }
}
