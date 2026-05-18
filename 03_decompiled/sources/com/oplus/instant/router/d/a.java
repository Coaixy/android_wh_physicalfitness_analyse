package com.oplus.instant.router.d;

import com.oplus.instant.router.Instant;
import com.oplus.instant.router.callback.Callback;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class a extends Instant.Req {

    /* renamed from: a, reason: collision with root package name */
    Map<String, String> f7102a;
    Map<String, String> b;
    Map<String, String> c;
    Map<String, String> d;
    Callback e;
    String f;

    public a(b bVar) {
        this.f7102a = bVar.f7103a;
        this.b = bVar.b;
        this.c = bVar.c;
        this.d = bVar.d;
        this.e = bVar.e;
        this.f = bVar.f;
    }
}
