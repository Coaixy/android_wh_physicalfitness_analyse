package com.alipay.android.phone.mrpc.core;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class h extends w {

    /* renamed from: a, reason: collision with root package name */
    private Context f2315a;

    public h(Context context) {
        this.f2315a = context;
    }

    @Override // com.alipay.android.phone.mrpc.core.w
    public final <T> T a(Class<T> cls, aa aaVar) {
        return (T) new x(new i(this, aaVar)).a(cls);
    }
}
