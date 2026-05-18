package com.vivo.push.h;

import android.content.Context;
import android.text.TextUtils;
import com.vivo.push.sdk.PushMessageCallback;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class i implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f11658a;
    final /* synthetic */ com.vivo.push.b.i b;
    final /* synthetic */ h c;

    public i(h hVar, String str, com.vivo.push.b.i iVar) {
        this.c = hVar;
        this.f11658a = str;
        this.b = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        Context context2;
        if (!TextUtils.isEmpty(this.f11658a)) {
            h hVar = this.c;
            PushMessageCallback pushMessageCallback = ((ab) hVar).b;
            context2 = ((com.vivo.push.s) hVar).f11701a;
            pushMessageCallback.onReceiveRegId(context2, this.f11658a);
        }
        h hVar2 = this.c;
        PushMessageCallback pushMessageCallback2 = ((ab) hVar2).b;
        context = ((com.vivo.push.s) hVar2).f11701a;
        pushMessageCallback2.onBind(context, this.b.j(), this.b.e());
    }
}
