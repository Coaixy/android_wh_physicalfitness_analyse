package com.vivo.push.h;

import android.content.Context;
import com.vivo.push.sdk.PushMessageCallback;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class ag implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.vivo.push.b.i f11655a;
    final /* synthetic */ af b;

    public ag(af afVar, com.vivo.push.b.i iVar) {
        this.b = afVar;
        this.f11655a = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        af afVar = this.b;
        PushMessageCallback pushMessageCallback = ((ab) afVar).b;
        context = ((com.vivo.push.s) afVar).f11701a;
        pushMessageCallback.onUnBind(context, this.f11655a.j(), this.f11655a.e());
    }
}
