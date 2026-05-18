package com.vivo.push.h;

import android.content.Context;
import com.vivo.push.sdk.PushMessageCallback;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class q implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.vivo.push.b.m f11661a;
    final /* synthetic */ p b;

    public q(p pVar, com.vivo.push.b.m mVar) {
        this.b = pVar;
        this.f11661a = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        p pVar = this.b;
        PushMessageCallback pushMessageCallback = ((ab) pVar).b;
        context = ((com.vivo.push.s) pVar).f11701a;
        pushMessageCallback.onListTags(context, this.f11661a.j(), this.f11661a.e(), this.f11661a.i());
    }
}
