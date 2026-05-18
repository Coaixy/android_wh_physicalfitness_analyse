package com.efs.sdk.base.core.c;

import androidx.annotation.NonNull;
import com.cdo.oaps.ad.OapsKey;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.http.HttpResponse;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class a implements c {
    @Override // com.efs.sdk.base.core.c.c
    @NonNull
    public final HttpResponse a(com.efs.sdk.base.core.d.b bVar, boolean z) {
        HttpResponse a2;
        com.efs.sdk.base.core.a.c a3 = com.efs.sdk.base.core.a.c.a();
        com.efs.sdk.base.core.d.a aVar = bVar.f4080a;
        a3.d = aVar.d;
        a3.e = aVar.e;
        a3.g = aVar.b;
        a3.h = aVar.f4079a;
        a3.m = bVar.a();
        String a4 = com.efs.sdk.base.core.config.a.c.a().a(false);
        int i = bVar.f4080a.c;
        if (i == 0) {
            com.efs.sdk.base.core.a.a a5 = com.efs.sdk.base.core.a.a.a();
            byte[] bArr = bVar.c;
            boolean z2 = bVar.b.b;
            String b = a3.b();
            String a6 = com.efs.sdk.base.core.a.a.a(a4, a3);
            if (a5.f4046a) {
                Log.i("efs.px.api", "upload buffer file, url is ".concat(String.valueOf(a6)));
            }
            HashMap hashMap = new HashMap(1);
            hashMap.put("wpk-header", b);
            com.efs.sdk.base.core.util.a.d a7 = new com.efs.sdk.base.core.util.a.d(a6).a(hashMap);
            com.efs.sdk.base.core.util.a.b bVar2 = a7.f4098a;
            bVar2.c = bArr;
            bVar2.g = true;
            com.efs.sdk.base.core.util.a.d a8 = a7.a("type", a3.h);
            StringBuilder sb = new StringBuilder();
            sb.append(a3.m);
            a2 = a8.a(OapsKey.KEY_SIZE, sb.toString()).a("flow_limit", Boolean.toString(z2)).a(com.efs.sdk.base.core.a.d.a()).a().b();
        } else {
            a2 = 1 == i ? com.efs.sdk.base.core.a.a.a().a(a4, a3, bVar.d, bVar.b.b) : new HttpResponse();
        }
        if (a2.succ && z) {
            com.efs.sdk.base.core.util.b.b(bVar.d);
        }
        return a2;
    }
}
