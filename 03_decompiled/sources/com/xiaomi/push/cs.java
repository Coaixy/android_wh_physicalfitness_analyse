package com.xiaomi.push;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class cs implements fe {

    /* renamed from: a, reason: collision with root package name */
    private Context f12117a;

    public cs(Context context) {
        this.f12117a = context;
    }

    @Override // com.xiaomi.push.fe
    public void a(fb fbVar) {
    }

    @Override // com.xiaomi.push.fe
    public void b(fb fbVar) {
        co.m324a(this.f12117a);
    }

    @Override // com.xiaomi.push.fe
    public void a(fb fbVar, int i, Exception exc) {
        co.a(this.f12117a, fbVar.mo497a(), i);
    }

    @Override // com.xiaomi.push.fe
    public void a(fb fbVar, Exception exc) {
    }
}
