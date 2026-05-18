package com.oplus.instant.router.callback;

import com.oplus.instant.router.callback.Callback;
import com.oplus.instant.router.g.d;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a extends Callback {

    /* renamed from: a, reason: collision with root package name */
    private Callback f7100a;

    public void a(Callback callback) {
        if (callback == null) {
            callback = new b();
        }
        this.f7100a = callback;
    }

    @Override // com.oplus.instant.router.callback.Callback
    public void onResponse(Callback.Response response) {
        if (1 != response.getCode()) {
            HashMap hashMap = new HashMap();
            hashMap.put("failMsg", response.getMsg());
            com.oplus.instant.router.f.a.a().b().onStat(hashMap);
        }
        d.b("router_response", response.toString());
        Callback callback = this.f7100a;
        if (callback != null) {
            callback.onResponse(response);
            this.f7100a = null;
        }
    }
}
