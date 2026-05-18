package com.vivo.push.h;

import android.content.Context;
import com.vivo.push.sdk.PushMessageCallback;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class ad implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f11653a;
    final /* synthetic */ List b;
    final /* synthetic */ List c;
    final /* synthetic */ String d;
    final /* synthetic */ ac e;

    public ad(ac acVar, int i, List list, List list2, String str) {
        this.e = acVar;
        this.f11653a = i;
        this.b = list;
        this.c = list2;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        ac acVar = this.e;
        PushMessageCallback pushMessageCallback = ((ab) acVar).b;
        context = ((com.vivo.push.s) acVar).f11701a;
        pushMessageCallback.onSetTags(context, this.f11653a, this.b, this.c, this.d);
    }
}
