package com.baidu.oauth.sdkbqt.auth;

import android.app.Activity;
import com.baidu.oauth.sdkbqt.auth.i;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class q implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ i f3686a;

    public q(i iVar) {
        this.f3686a = iVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        i.g gVar;
        i.g gVar2;
        gVar = this.f3686a.p;
        if (gVar != null) {
            com.baidu.oauth.sdkbqt.a.h.a((Activity) this.f3686a.getContext());
            gVar2 = this.f3686a.p;
            gVar2.a();
        }
    }
}
