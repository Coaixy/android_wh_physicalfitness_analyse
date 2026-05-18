package com.vivo.push.restructure.c;

import android.text.TextUtils;
import com.vivo.push.b.y;
import com.vivo.push.m;
import com.vivo.push.util.t;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class b implements a {

    /* renamed from: a, reason: collision with root package name */
    private com.vivo.push.restructure.b.a f11691a;

    public b(com.vivo.push.restructure.b.a aVar) {
        this.f11691a = aVar;
    }

    @Override // com.vivo.push.restructure.c.a
    public final void a(int i, String str) {
        t.d("ReportImpl", "reportIntercepted() , msgID = " + str + ", code = " + i);
        if (i <= 0 || TextUtils.isEmpty(str)) {
            return;
        }
        y yVar = new y(i);
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put(com.heytap.mcssdk.constant.b.c, str);
        com.vivo.push.restructure.b.a aVar = this.f11691a;
        if (aVar != null) {
            String a2 = aVar.a();
            if (!TextUtils.isEmpty(a2)) {
                hashMap.put("remoteAppId", a2);
            }
        }
        yVar.a(hashMap);
        m.a().a(yVar);
    }
}
