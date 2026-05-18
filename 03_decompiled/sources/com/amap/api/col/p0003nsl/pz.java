package com.amap.api.col.p0003nsl;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class pz extends py {

    /* renamed from: a, reason: collision with root package name */
    private Context f3104a;
    private boolean b;

    public pz(Context context, boolean z) {
        this.f3104a = context;
        this.b = z;
    }

    @Override // com.amap.api.col.p0003nsl.py
    public final boolean c() {
        return mj.j(this.f3104a) == 1 || this.b;
    }
}
