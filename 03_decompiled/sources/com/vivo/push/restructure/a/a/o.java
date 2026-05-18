package com.vivo.push.restructure.a.a;

import android.text.TextUtils;
import com.vivo.push.util.t;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class o implements n {

    /* renamed from: a, reason: collision with root package name */
    private Map<String, m> f11686a = new ConcurrentHashMap();

    @Override // com.vivo.push.restructure.a.a.n
    public final void a(com.vivo.push.restructure.a.a aVar, a aVar2) {
        String str;
        if (aVar == null) {
            str = "addToCache error. msg is null";
        } else if (TextUtils.isEmpty(aVar.a())) {
            str = "addToCache error. messageID is null";
        } else if (aVar2 != null) {
            return;
        } else {
            str = "addToCache error. firstNode is null";
        }
        t.a(str);
    }
}
