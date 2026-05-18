package com.vivo.push.h;

import android.content.Context;
import com.vivo.push.sdk.PushMessageCallback;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class s implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.vivo.push.b.n f11662a;
    final /* synthetic */ r b;

    public s(r rVar, com.vivo.push.b.n nVar) {
        this.b = rVar;
        this.f11662a = nVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        r rVar = this.b;
        PushMessageCallback pushMessageCallback = ((ab) rVar).b;
        context = ((com.vivo.push.s) rVar).f11701a;
        pushMessageCallback.onLog(context, this.f11662a.e(), this.f11662a.f(), this.f11662a.g());
    }
}
