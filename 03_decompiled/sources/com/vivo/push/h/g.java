package com.vivo.push.h;

import android.content.Context;
import com.vivo.push.model.UPSNotificationMessage;
import com.vivo.push.sdk.PushMessageCallback;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class g implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ UPSNotificationMessage f11657a;
    final /* synthetic */ e b;

    public g(e eVar, UPSNotificationMessage uPSNotificationMessage) {
        this.b = eVar;
        this.f11657a = uPSNotificationMessage;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        e eVar = this.b;
        PushMessageCallback pushMessageCallback = ((ab) eVar).b;
        context = ((com.vivo.push.s) eVar).f11701a;
        pushMessageCallback.onNotificationMessageClicked(context, this.f11657a);
    }
}
