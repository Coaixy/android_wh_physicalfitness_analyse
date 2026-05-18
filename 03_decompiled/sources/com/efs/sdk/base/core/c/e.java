package com.efs.sdk.base.core.c;

import com.efs.sdk.base.http.HttpResponse;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private com.efs.sdk.base.core.d.b f4062a;
    private c b;
    private String c;

    public e(com.efs.sdk.base.core.d.b bVar, c cVar, String str) {
        this.f4062a = bVar;
        this.b = cVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c cVar;
        com.efs.sdk.base.core.d.b bVar = this.f4062a;
        HttpResponse httpResponse = (bVar == null || (cVar = this.b) == null) ? new HttpResponse() : cVar.a(bVar, true);
        d.a().a(this.c, httpResponse.succ ? 0 : httpResponse.getHttpCode());
        this.c = null;
        this.b = null;
    }
}
