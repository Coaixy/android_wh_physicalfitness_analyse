package com.vivo.push.h;

import android.content.Context;
import com.vivo.push.sdk.PushMessageCallback;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class n implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f11660a;
    final /* synthetic */ List b;
    final /* synthetic */ List c;
    final /* synthetic */ String d;
    final /* synthetic */ l e;

    public n(l lVar, int i, List list, List list2, String str) {
        this.e = lVar;
        this.f11660a = i;
        this.b = list;
        this.c = list2;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        l lVar = this.e;
        PushMessageCallback pushMessageCallback = ((ab) lVar).b;
        context = ((com.vivo.push.s) lVar).f11701a;
        pushMessageCallback.onDelAlias(context, this.f11660a, this.b, this.c, this.d);
    }
}
