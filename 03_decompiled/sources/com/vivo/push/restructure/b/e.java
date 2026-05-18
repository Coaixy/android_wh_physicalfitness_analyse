package com.vivo.push.restructure.b;

import android.content.Context;
import com.vivo.push.PushConfig;
import com.vivo.push.util.ah;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f11690a;
    final /* synthetic */ PushConfig b;
    final /* synthetic */ d c;

    public e(d dVar, Context context, PushConfig pushConfig) {
        this.c = dVar;
        this.f11690a = context;
        this.b = pushConfig;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f11690a;
        ah.a(context, context.getPackageName(), this.b.isAgreePrivacyStatement());
    }
}
