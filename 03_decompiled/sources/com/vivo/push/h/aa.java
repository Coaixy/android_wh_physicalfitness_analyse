package com.vivo.push.h;

import android.content.Context;
import com.vivo.push.sdk.PushMessageCallback;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class aa implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.vivo.push.b.s f11652a;
    final /* synthetic */ z b;

    public aa(z zVar, com.vivo.push.b.s sVar) {
        this.b = zVar;
        this.f11652a = sVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        z zVar = this.b;
        PushMessageCallback pushMessageCallback = ((ab) zVar).b;
        context = ((com.vivo.push.s) zVar).f11701a;
        pushMessageCallback.onPublish(context, this.f11652a.j(), this.f11652a.i());
    }
}
