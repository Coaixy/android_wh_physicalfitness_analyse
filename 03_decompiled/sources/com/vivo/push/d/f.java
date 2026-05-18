package com.vivo.push.d;

import com.vivo.push.util.t;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class f implements com.vivo.push.restructure.request.c<i> {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ e f11636a;

    public f(e eVar) {
        this.f11636a = eVar;
    }

    @Override // com.vivo.push.restructure.request.c
    public final void a(int i) {
        t.d("NotifyGuideDialogManage", "onError:".concat(String.valueOf(i)));
        this.f11636a.b.onStateChanged(i);
    }

    @Override // com.vivo.push.restructure.request.c
    public final /* synthetic */ void a(i iVar) {
        i iVar2 = iVar;
        if (iVar2 == null) {
            this.f11636a.b.onStateChanged(10000);
            return;
        }
        t.d("NotifyGuideDialogManage", "onReceiveAck:" + iVar2.a());
        this.f11636a.b.onStateChanged(iVar2.a());
    }
}
