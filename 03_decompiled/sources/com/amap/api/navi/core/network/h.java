package com.amap.api.navi.core.network;

import android.content.Context;
import com.amap.api.col.p0003nsl.mf;
import com.amap.api.col.p0003nsl.mi;
import com.amap.api.col.p0003nsl.mq;
import com.amap.api.col.p0003nsl.ms;
import com.amap.api.col.p0003nsl.pb;
import com.amap.api.col.p0003nsl.qd;
import com.igexin.push.g.s;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class h extends qd {

    /* renamed from: a, reason: collision with root package name */
    private Context f3254a;
    private int b;
    private e c;

    public h(Context context, int i, e eVar) {
        this.f3254a = context;
        this.b = i;
        this.c = eVar;
    }

    @Override // com.amap.api.col.p0003nsl.qd
    public final void runTask() {
        try {
            HashMap hashMap = new HashMap();
            hashMap.put("key", mf.f(this.f3254a));
            hashMap.put("basecount", String.valueOf(this.b));
            String a2 = mi.a();
            String a3 = mi.a(this.f3254a, a2, ms.b(hashMap));
            hashMap.put("ts", a2);
            hashMap.put("scode", a3);
            c cVar = new c(this.f3254a, "http://restsdk.amap.com/v4/stats/alitts", null, null, hashMap);
            cVar.setProxy(mq.a(this.f3254a));
            pb a4 = b.a(true, cVar);
            JSONObject jSONObject = new JSONObject(new String(a4 != null ? a4.f3083a : null, s.b));
            int i = jSONObject.has("errcode") ? jSONObject.getInt("errcode") : 0;
            e eVar = this.c;
            if (eVar != null) {
                eVar.a(i);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
